package in.ashokit.service;

import java.util.List;
import in.ashokit.entities.Enquiry;
import in.ashokit.repos.ViewEnqsFilterRequest;

public interface EnquiryService {

    boolean addEnquiry(Enquiry enq, Integer counsellorId) throws Exception;

    List<Enquiry> getAllEnquiries(Integer counsellorId);

    List<Enquiry> getEnquiriesWithFilter(ViewEnqsFilterRequest filterReq, Integer counsellorId);

    Enquiry getEnquiryById(Integer enqId);
}
