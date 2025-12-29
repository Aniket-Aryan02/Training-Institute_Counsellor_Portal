package in.ashokit.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.ashokit.dto.DashboardResponse;
import in.ashokit.entities.Counsellor;
import in.ashokit.entities.Enquiry;
import in.ashokit.repos.CounsellorRepo;
import in.ashokit.repos.EnquiryRepo;

@Service
public class CounsellorServiceImpl implements CounsellorService {

    @Autowired
    private CounsellorRepo counsellorRepo;

    @Autowired
    private EnquiryRepo enquiryRepo;

    @Override
    public boolean register(Counsellor counsellor) {
        Counsellor saved = counsellorRepo.save(counsellor);
        return saved != null && saved.getCounsellorId() != null;
    }

    @Override
    public Counsellor login(String email, String pwd) {
        return counsellorRepo.findByEmailAndPwd(email, pwd);
    }

    @Override
    public DashboardResponse getDashboardInfo(Integer counsellorId) {
        DashboardResponse response = new DashboardResponse();

        List<Enquiry> enqList = enquiryRepo.getEnquiriesByCounsellorId(counsellorId);

        int totalEnq = enqList.size();

        int enrolledEnqs = (int) enqList.stream()
                .filter(e -> "Enrolled".equalsIgnoreCase(e.getEnqStatus()))
                .count();

        int lostEnqs = (int) enqList.stream()
                .filter(e -> "Lost".equalsIgnoreCase(e.getEnqStatus()))
                .count();

        int openEnqs = (int) enqList.stream()
                .filter(e -> "Open".equalsIgnoreCase(e.getEnqStatus()))
                .count();

        response.setTotalEnqs(totalEnq);
        response.setEnrolledEnqs(enrolledEnqs);
        response.setLostEnqs(lostEnqs);
        response.setOpenEnqs(openEnqs);

        return response;
    }

    @Override
    public Counsellor findByEmail(String email) {
        return counsellorRepo.findByEmail(email);
    }
}
