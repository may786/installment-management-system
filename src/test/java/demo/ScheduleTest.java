package demo;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;
class ScheduleTest{
 @Test void exactTotal(){var rows=Schedule.plan(1000,100,7,LocalDate.of(2027,1,31));assertEquals(900,rows.stream().mapToLong(Schedule.Payment::cents).sum());assertEquals(LocalDate.of(2027,2,28),rows.get(1).due());}
 @Test void rejectsInvalid(){assertThrows(IllegalArgumentException.class,()->Schedule.plan(100,100,2,LocalDate.now()));assertThrows(IllegalArgumentException.class,()->Schedule.plan(100,0,0,LocalDate.now()));}
 @Test void outstanding(){var rows=Schedule.plan(1000,0,4,LocalDate.now());assertEquals(750,Schedule.outstanding(rows,Set.of(1)));}
}
