package unze.ptf.battlearena.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import unze.ptf.battlearena.model.Guest;
import unze.ptf.battlearena.repository.GuestRepository;

import unze.ptf.battlearena.repository.GuestRepository;
import java.util.List;

@Service
public class GuestService {

    private final GuestRepository repo;

    public GuestService(GuestRepository repo) {
        this.repo = repo;
    }

    public List<Guest> findAll() {
        return repo.findAll();
    }

    public Guest findById(Long id) {
        return (Guest) repo.findById(id).orElse(null);
    }

    public Guest save(Guest c) {
        return repo.save(c);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}
