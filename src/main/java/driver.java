import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class driver {
    public static void main(String[] args) {
        EntityManagerFactory emf =Persistence.createEntityManagerFactory("Girish");
        System.out.println(emf);
        EntityManager manager=emf.createEntityManager();
        System.out.println("manager created");
        EntityTransaction transaction=manager.getTransaction();
        System.out.println("Transcation sucessful");

        Teacher  teacher1=  new Teacher();
        Teacher  teacher2=  new Teacher();
        Teacher  teacher3=  new Teacher();
        // ----------------- CREATE (Multiple Insert) -----------------

        Teacher t1 = new Teacher();
        t1.setId(206);
        t1.setName("RAMAN");
        t1.setAge(45);

        Teacher t2 = new Teacher();
        t2.setId(207);
        t2.setName("SONA");
        t2.setAge(29);

        Teacher t3 = new Teacher();
        t3.setId(208);
        t3.setName("RAJ");
        t3.setAge(38);

        transaction.begin();
        manager.persist(t1);
        manager.persist(t2);
        manager.persist(t3);
        transaction.commit();

        System.out.println("Multiple records inserted ✅");

        // ----------------- READ -----------------

        Teacher teacher = manager.find(Teacher.class, 201);
        System.out.println("Fetched: " + teacher.getName());

        // ----------------- UPDATE -----------------

        transaction.begin();
        teacher.setAge(50);   // change age
        transaction.commit();
        System.out.println("Updated successfully ✅");

        // ----------------- DELETE -----------------

        transaction.begin();
        manager.remove(teacher);
        transaction.commit();
        System.out.println("Deleted successfully ✅");

        manager.close();
        emf.close();












    }
}
