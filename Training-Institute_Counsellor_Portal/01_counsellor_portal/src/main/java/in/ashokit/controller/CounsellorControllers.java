package in.ashokit.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import in.ashokit.dto.DashboardResponse;
import in.ashokit.entities.Counsellor;
import in.ashokit.service.CounsellorService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class CounsellorControllers {

    private final CounsellorService counsellorService;

    // Constructor Injection
    public CounsellorControllers(CounsellorService counsellorService) {
        this.counsellorService = counsellorService;
    }

    // ------------------ LOGIN PAGE ------------------
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("counsellor", new Counsellor());
        return "index"; // login page
    }

    // ------------------ HANDLE LOGIN ------------------
    @PostMapping("/login")
    public String handleLoginBtn(Counsellor counsellor, HttpServletRequest request, Model model) {
        Counsellor c = counsellorService.login(counsellor.getEmail(), counsellor.getPwd());

        if (c == null) {
            model.addAttribute("emsg", "Invalid Credentials");
            return "index";
        } else {
            HttpSession session = request.getSession(true);
            session.setAttribute("counsellorId", c.getCounsellorId());
            session.setAttribute("user", c); // Optional: store full counsellor object for display

            return "redirect:/dashboard";
        }
    }

    // ------------------ DASHBOARD ------------------
    @GetMapping("/dashboard")
    public String showDashboard(Model model, HttpSession session) {
        Integer counsellorId = (Integer) session.getAttribute("counsellorId");
        if (counsellorId == null) {
            return "redirect:/"; // not logged in redirect to login page
        }

        DashboardResponse dashboardInfo = counsellorService.getDashboardInfo(counsellorId);
        model.addAttribute("dashboardInfo", dashboardInfo);

        Counsellor counsellor = (Counsellor) session.getAttribute("user");
        if (counsellor != null) {
            model.addAttribute("userName", counsellor.getName());
        }

        return "dashboard"; // Thymeleaf template
    }

    // ------------------ REGISTER PAGE ------------------
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("counsellor", new Counsellor());
        return "register";
    }

    // ------------------ HANDLE REGISTRATION ------------------
    @PostMapping("/register")
    public String handleRegistration(Counsellor counsellor, Model model) {
        Counsellor byEmail = counsellorService.findByEmail(counsellor.getEmail());
        if (byEmail != null) {
            model.addAttribute("emsg", "Duplicate Email");
            return "register";
        }

        boolean isRegistered = counsellorService.register(counsellor);

        if (isRegistered) {
            model.addAttribute("smsg", "Registration Success!");
        } else {
            model.addAttribute("emsg", "Registration Failed");
        }

        model.addAttribute("counsellor", new Counsellor());
        return "register";
    }

    // ------------------ LOGOUT ------------------
    @GetMapping("/logout")
    public String logout(HttpServletRequest req) {
        HttpSession session = req.getSession(false);
        if (session != null) {
            session.invalidate();
        }
        return "redirect:/"; // go back to login
    }
}
