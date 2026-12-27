package demo;
import java.sql.*;
import java.time.LocalDate;
import java.util.*;
public class Repository {
 private final Connection db; public Repository(Connection db){this.db=db;}
 public long save(String customer,long price,long down,List<Schedule.Payment> payments)throws SQLException{
  boolean old=db.getAutoCommit();db.setAutoCommit(false);
  try(var insert=db.prepareStatement("INSERT INTO contracts(customer,price_cents,down_cents) VALUES (?,?,?)",Statement.RETURN_GENERATED_KEYS)){
   insert.setString(1,customer);insert.setLong(2,price);insert.setLong(3,down);insert.executeUpdate();long id;
   try(var keys=insert.getGeneratedKeys()){if(!keys.next())throw new SQLException("No ID");id=keys.getLong(1);}
   try(var statement=db.prepareStatement("INSERT INTO installments(contract_id,number,due,cents) VALUES(?,?,?,?)")){
    for(var p:payments){statement.setLong(1,id);statement.setInt(2,p.number());statement.setDate(3,java.sql.Date.valueOf(p.due()));statement.setLong(4,p.cents());statement.addBatch();}statement.executeBatch();
   }db.commit();return id;
  }catch(SQLException e){db.rollback();throw e;}finally{db.setAutoCommit(old);}
 }
 public boolean markPaid(long id,int number)throws SQLException{try(var s=db.prepareStatement("UPDATE installments SET paid_at=CURRENT_TIMESTAMP WHERE contract_id=? AND number=? AND paid_at IS NULL")){s.setLong(1,id);s.setInt(2,number);return s.executeUpdate()==1;}}
 public long outstanding(long id)throws SQLException{try(var s=db.prepareStatement("SELECT COALESCE(SUM(cents),0) FROM installments WHERE contract_id=? AND paid_at IS NULL")){s.setLong(1,id);try(var rs=s.executeQuery()){rs.next();return rs.getLong(1);}}}
}
