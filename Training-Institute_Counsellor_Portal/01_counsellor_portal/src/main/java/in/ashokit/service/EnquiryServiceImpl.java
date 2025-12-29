package in.ashokit.service;

import java.util.List;

import org.springframework.stereotype.Service;

import ch.qos.logback.core.util.StringUtil;

import org.springframework.data.domain.Example;

import in.ashokit.entities.Counsellor;
import in.ashokit.entities.Enquiry;
import in.ashokit.repos.CounsellorRepo;
import in.ashokit.repos.EnquiryRepo;
import in.ashokit.repos.ViewEnqsFilterRequest;

@Service
public class EnquiryServiceImpl implements EnquiryService {

    private final EnquiryRepo enqRepo;
    private final CounsellorRepo counsellRepo;

    // Constructor injection
    public EnquiryServiceImpl(EnquiryRepo enqRepo, CounsellorRepo counsellRepo) {
        this.enqRepo = enqRepo;
        this.counsellRepo = counsellRepo;
    }

    @Override
    public boolean addEnquiry(Enquiry enq, Integer counsellorId) throws Exception {
        if (counsellorId == null) throw new Exception("CounsellorId missing");

        Counsellor counsellor = counsellRepo.findById(counsellorId).orElse(null);
        if (counsellor == null) throw new Exception("No counsellor found for id: " + counsellorId);

        // IMPORTANT: Counsellor object set karo before saving!
        enq.setCounsellor(counsellor);

        Enquiry saved = enqRepo.save(enq);
        return saved != null && saved.getEnquiryId() != null;
    }

    @Override
    public List<Enquiry> getAllEnquiries(Integer counsellorId) {
        return enqRepo.getEnquiriesByCounsellorId(counsellorId);
    }

    @Override
    public Enquiry getEnquiryById(Integer enqId) {
        return enqRepo.findById(enqId).orElse(null);
    }

    @Override
    public List<Enquiry> getEnquiriesWithFilter(ViewEnqsFilterRequest filterReq, Integer counsellorId) {
    	
    	// QBE implementation  (Dynamic Query Preparation) 
    	
        Enquiry probe = new Enquiry();
        
        

        if (filterReq != null) {
            if (filterReq.getClassMode() != null && !filterReq.getClassMode().isEmpty()) {
                probe.setClassMode(filterReq.getClassMode());
            }
            if (filterReq.getCourseName() != null && !filterReq.getCourseName().isEmpty()) {
                probe.setCourseName(filterReq.getCourseName());
            }
            if (filterReq.getEnqStatus() != null && !filterReq.getEnqStatus().isEmpty()) {
                probe.setEnqStatus(filterReq.getEnqStatus());
            }
        }

        // Yahin bhi (agar filter by counsellor chahiye)...
        Counsellor c = counsellRepo.findById(counsellorId).orElse(null);
        probe.setCounsellor(c);

        Example<Enquiry> example = Example.of(probe);
        return enqRepo.findAll(example);
    }
}
