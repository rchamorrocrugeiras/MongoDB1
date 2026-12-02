package java.repository;
import model.Adestrador;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public class AdestradorRepository extends MongoRepository<Adestrador, String>{

}