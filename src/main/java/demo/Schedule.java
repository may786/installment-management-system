package demo;
import java.time.LocalDate;
import java.util.*;
public class Schedule {
 public record Payment(int number,LocalDate due,long cents){}
 public static List<Payment> plan(long price,long down,int months,LocalDate first){
  if(price<=0||down<0||down>=price||months<1||months>120||first==null)throw new IllegalArgumentException("Invalid plan");
  long balance=price-down;if(balance<months)throw new IllegalArgumentException("Each installment must be positive");long base=balance/months,extra=balance%months;
  var out=new ArrayList<Payment>();for(int i=0;i<months;i++)out.add(new Payment(i+1,first.plusMonths(i),base+(i<extra?1:0)));return List.copyOf(out);
 }
 public static long outstanding(List<Payment> payments,Set<Integer> paid){return payments.stream().filter(p->!paid.contains(p.number())).mapToLong(Payment::cents).sum();}
}
