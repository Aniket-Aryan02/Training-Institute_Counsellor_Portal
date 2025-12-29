package in.ashokit.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import in.ashokit.entities.Counsellor;

public interface CounsellorRepo extends JpaRepository<Counsellor, Integer> {
	
	//select * from counsellor_tbl where email=:email
	public Counsellor findByEmail(String email);
	
	//select * from counsellore_tbl where email = :email and = :pwd
    public Counsellor findByEmailAndPwd(String email, String pwd);
}
