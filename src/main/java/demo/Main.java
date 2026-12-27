package demo;
import java.time.LocalDate;
import java.sql.DriverManager;
public class Main{
 public static void main(String[] args)throws Exception{
  var plan=Schedule.plan(120000,20000,6,LocalDate.now().plusMonths(1));plan.forEach(System.out::println);
  String url=System.getenv("DB_URL");if(url==null){System.out.println("Preview mode: no database configured.");return;}
  try(var connection=DriverManager.getConnection(url,System.getenv("DB_USER"),System.getenv("DB_PASSWORD"))){var repo=new Repository(connection);long id=repo.save("Demo Customer",120000,20000,plan);System.out.println("Contract "+id+", balance "+repo.outstanding(id));}
 }
}
