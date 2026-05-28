package re.edu.hackathon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.edu.hackathon.entity.GamingGear;

public interface Gaming_GearRepository extends JpaRepository<GamingGear, Long> {
}
