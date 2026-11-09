package unze.ptf.battlearena.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import unze.ptf.battlearena.model.Guest;

import java.util.List;

public interface GuestRepository extends JpaRepository<Guest, Long> {
}
