
import java.util.ArrayList;
import java.util.Collection;

public class main {

    public static void main(String[] args) {
        ExpertsDB expertsDB = new ExpertsDB();

        Collection<String> topics = new ArrayList<>();
        topics.add("Maths");
        topics.add("Biology");
        expertsDB.addExpert("Javier", topics);

        Collection<String> experts = new ArrayList<>();
        experts.add("Jaume");
        experts.add("Daniel");
        expertsDB.addTopic("Maths", experts);

        Collection<String> topics2 = new ArrayList<>();
        topics2.add("Biology");

        System.out.println(expertsDB.getExperts());
        System.out.println(expertsDB.getTopics());
        System.out.println(expertsDB.getExperts(topics2));

    }

}
