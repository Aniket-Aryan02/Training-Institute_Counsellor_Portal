package in.ashokit.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import in.ashokit.entities.Enquiry;
import java.util.List;

public interface EnquiryRepo extends JpaRepository<Enquiry, Integer> {

    @Query("SELECT e FROM Enquiry e WHERE e.counsellor.counsellorId = :counsellorId")
    List<Enquiry> getEnquiriesByCounsellorId(@Param("counsellorId") Integer counsellorId);

    @Query("SELECT COUNT(e) FROM Enquiry e WHERE e.counsellor.counsellorId = :counsellorId")
    int countByCounsellorId(@Param("counsellorId") Integer counsellorId);

    @Query("SELECT COUNT(e) FROM Enquiry e WHERE e.enqStatus = :status AND e.counsellor.counsellorId = :counsellorId")
    int countByStatusAndCounsellorId(@Param("status") String status, @Param("counsellorId") Integer counsellorId);
}
