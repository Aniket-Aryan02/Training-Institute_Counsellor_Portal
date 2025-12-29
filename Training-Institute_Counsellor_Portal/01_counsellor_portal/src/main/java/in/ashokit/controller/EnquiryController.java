package in.ashokit.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import in.ashokit.dto.DashboardResponse;
import in.ashokit.entities.Enquiry;
import in.ashokit.repos.ViewEnqsFilterRequest;
import in.ashokit.service.EnquiryService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class EnquiryController {

    private final  EnquiryService enqService;

    // ------------------ CONSTRUCTOR INJECTION ------------------
    public EnquiryController(EnquiryService enqService) {
        this.enqService = enqService;
    }
    
    
    
    
    @PostMapping("/filter-enqs")
    public String filterEnquires(ViewEnqsFilterRequest  viewEnqsFilterRequest, HttpServletRequest req, Model model) {
    	
    	//get existing session Id
   	 HttpSession session = req.getSession(false);
        Integer counsellorId  = (Integer) session.getAttribute("counsellorId");
   	
        
        List<Enquiry> enqsList = enqService.getEnquiriesWithFilter(viewEnqsFilterRequest, counsellorId);
        
        model.addAttribute("enquiries", enqsList);
   	
   	return "viewEnqsPage";
        
    }
    

    // -----------------Enquiry Cntroller-----------------
    
    @GetMapping("/view-enquiries")
    public String getEnquries(HttpServletRequest request, Model model) {
    	
    	//get existing session Id
    	 HttpSession session = request.getSession(false);
         Integer counsellorId  = (Integer) session.getAttribute("counsellorId");
    	
         List<Enquiry> enqList =  enqService.getAllEnquiries(counsellorId);
         
         model.addAttribute("enquiries", enqList);
         
         // search form binding object
         ViewEnqsFilterRequest filterReq = new       ViewEnqsFilterRequest();
         model.addAttribute("viewEnqsFilterRequest", filterReq);
    	
    	return "viewEnqsPage";
    }

    // ----------------- ADD ENQUIRY PAGE ------------------
    @GetMapping("/enquiry")
    public String addEnquiryPage(Model model) {
        Enquiry enq = new Enquiry();
        model.addAttribute("enq", enq);
        return "enquiryForm"; // enquiry form page
    }
    
    @GetMapping("/editEnq")
    public String editEnquiry(@RequestParam("enqId") Integer enqId, Model model) {
    	
    	Enquiry enq = enqService.getEnquiryById(enqId);
    	model.addAttribute("enq", enq);
    	
    	return "enquiryForm";
    }
   

    // ------------------ HANDLE ADD ENQUIRY ------------------
    @PostMapping("/addEnq")
    public String handleAddEnquiry(@ModelAttribute ("enq")Enquiry enq, HttpServletRequest req, Model model) throws Exception {
  
        HttpSession session = req.getSession(false);
         Integer counsellorId  = (Integer) session.getAttribute("counsellorId");
  
        boolean isSaved = enqService.addEnquiry(enq, counsellorId);

        if (isSaved) {
            model.addAttribute("smsg", "Enquiry Added Successfully!");
        } else {
            model.addAttribute("emsg", "Failed To Add Enquiry");
        }

        model.addAttribute("enq", new Enquiry());
        return "enquiryForm";
       
    }
}
