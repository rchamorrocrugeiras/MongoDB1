package service;
import model.Adestrador;
import repository.AdestradorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AdestradorService {
    @Autowired
    private AdestradorRepository adestradorRepository;

    @Autowired
    public AdestradorService(AdestradorRepository adestradorRepository){
        this.adestradorRepository = adestradorRepository;
    }

    public Adestrador upsert(Adestrador adestrador){
        return adestradorRepository.save(adestrador);
    }

    public List<Adestrador> list(){
        return adestradorRepository.findAll();
    }

    public Optional<Adestrador> getBtId(String id){
        return adestradorRepository.findById(id);
    }
}