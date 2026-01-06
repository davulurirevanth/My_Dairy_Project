package controllers;

import business.EntryBusiness;
import business.UserBusinessInterface;
import jakarta.servlet.http.HttpSession;
import models.Entry;
import models.UserDetails;
import org.eclipse.tags.shaded.org.apache.xpath.operations.Mod;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    UserBusinessInterface userBusinessInterface;

    @Autowired
    HttpSession session;
    @Autowired
    EntryBusiness entryBusiness;

    @RequestMapping("/home")
    public ModelAndView homePage(){

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("home");
        modelAndView.addObject("message", "Welcome to the Home Page!");
        return modelAndView;

    }

    @RequestMapping("/register")
    public ModelAndView registerPage() {
        ModelAndView modelAndView = new ModelAndView("registration");
        modelAndView.addObject("message", "Register Here!");
        return modelAndView;
    }

    @RequestMapping("/login")
    public ModelAndView loginPage() {
        ModelAndView modelAndView = new ModelAndView("login");
        modelAndView.addObject("message", "Login Here!");
        return modelAndView;
    }

    @RequestMapping("/saveUser")
    public ModelAndView saveUser(@ModelAttribute("user") UserDetails user) {

        ModelAndView modelAndView = new ModelAndView("registration");
        userBusinessInterface.save(user);
        return modelAndView;
    }

    @RequestMapping("/authenticateUser")
    public ModelAndView authenticateUser(@ModelAttribute("user") UserDetails user) {
        ModelAndView verifiedUser = new ModelAndView("home");
        UserDetails existingUser = userBusinessInterface.findById(user);
        if (existingUser!=null && existingUser.getPassword().equals((user.getPassword()))) {
            verifiedUser.setViewName("registrationConfirmation");
            verifiedUser.addObject("user", existingUser);

            session.setAttribute("user", existingUser);

            List<Entry> userEntries = null;
            try{
                userEntries = entryBusiness.findByUserId(existingUser.getUserId());
            } catch (Exception e){
                e.printStackTrace();
            }
            verifiedUser.addObject("entries", userEntries);
          //  System.out.println("userid:"+userEntries.get);
        }
        return verifiedUser;
    }

    @RequestMapping("/addEntry")
    public ModelAndView addEntry(@ModelAttribute("entry") Entry entry){
        ModelAndView model = new ModelAndView("addentryform");
        return model;
    }

    @RequestMapping("/saveEntry")
    public ModelAndView saveEntry(@ModelAttribute("entry") Entry entry){
        ModelAndView model = new ModelAndView("registrationConfirmation");
        UserDetails userSession = (UserDetails) session.getAttribute("user");
        entry.setUserId(userSession.getUserId());
        entryBusiness.save(entry);
        System.out.println("Date: "+entry.getEntryDate()+ " /n Description: "+entry.getDescription());
            try {
                List<Entry> userEntries = entryBusiness.findByUserId(userSession.getUserId());
                for(Entry u:userEntries) {
                    System.out.println("date:" + u.getEntryDate()+" description in the list: "+u.getDescription()+"UserId from the list: "+u.getUserId());
                }
                model.addObject("entries", userEntries);
            } catch (Exception e) {
                e.printStackTrace();
            }

        return model;
    }

    @RequestMapping("/viewEntry")
    public ModelAndView viewEntry(@RequestParam("id") int id){
        ModelAndView model = new ModelAndView("viewEntry");
        Entry entry = entryBusiness.findById(id);

        return model;
    }

    @RequestMapping("/returnHome")
    public ModelAndView returnHome(){
        ModelAndView model = new ModelAndView("authenticateUser");
        UserDetails userSession = (UserDetails) session.getAttribute("user");
        List<Entry> userEntries = null;
        try {
             userEntries = entryBusiness.findByUserId(userSession.getUserId());
        } catch (Exception e) {
            e.printStackTrace();
        }
        model.addObject("entries", userEntries);

        return model;
    }

}
