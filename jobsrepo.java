package rest.jobs;
import java.util.List;
public interface jobsrepo {
    jobs openCard(jobs jobs);
    List<jobs> findAll();
    jobs FindById(int card);
    boolean discard(int card);
    jobs update(int card,jobs jobs);
    

}
