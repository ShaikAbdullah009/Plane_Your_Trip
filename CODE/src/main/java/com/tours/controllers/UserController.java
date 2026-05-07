package com.tours.controllers;


import com.tours.models.Hotel;
import com.tours.models.User;

import com.tours.models.Flight;
import com.tours.models.User;
import com.tours.services.IFlightService;

import com.tours.services.IHotelService;
import com.tours.services.IUserService;
import com.tours.models.*;
import com.tours.services.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.List;


@Controller
public class UserController {

    private static final String USER_REG = "user/register";
    private static final String USER_HOME = "user/home";
    private static final String ADMIN_HOME = "admin/home";
    @Autowired
    private IUserService userService;

    @Autowired
    private HttpServletRequest req;
    @Autowired
    private IHotelService hotelService;
    @Autowired
    private IPlaceService placeService;

    @Autowired
    private IFlightService flightService;
    @Autowired
    private ITourPackageService packageService;

    // User Login page

    @PostMapping("/login")
    public String login(String email, String password, Model model) {
        try {
            if (email.equals("admin@gmail.com") && password.equals("admin")) {
                return ADMIN_HOME;
            }
            User user = userService.findByEmailAndPassword(email, password);
            if (email.equals("") && password.equals("")) {
                return "login";
            }
            if (user != null) {
                req.getSession().setAttribute("user", user);
                return "redirect:/userHome";
            } else {
                model.addAttribute("error", "Invalid credentials");
                return "login";

            }
        } catch (Exception e) {
            model.addAttribute("error", "Please check your details");
            return "login";
        }
    }

    // user registration page

    @PostMapping("/register")
    private String login(Model model) {
        try {

            String name = req.getParameter("name");
            String email = req.getParameter("email");
            String password = req.getParameter("password");
            String gender = req.getParameter("gender");
            String address = req.getParameter("address");
            String phoneNumber = req.getParameter("phoneNumber");
            String role = req.getParameter("role");
            User user = User.builder()
                    .name(name)
                    .email(email)
                    .password(password)
                    .gender(gender)
                    .address(address)
                    .phoneNumber(phoneNumber)
                    .role(role)
                    .build();
            User u = userService.findByEmailAndPassword(email, password);
            if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
                model.addAttribute("error", "All fields are required");
                return USER_REG;
            }
            if (u != null) {
                model.addAttribute("error", "User already exists");
                return "login";
            } else {
                userService.saveUser(user);

                model.addAttribute("success", "user registered successfully");
                req.getSession().setAttribute("user", user);
                return USER_REG;
            }
        } catch (Exception e) {
            model.addAttribute("error", "invalid credentials");
            return USER_REG;
        }
    }


// user can view the list of places

    @GetMapping("/viewPlaces")
    private String alPlaces(Model model) {
        Place p = (Place) req.getSession().getAttribute("place");
        model.addAttribute("places", placeService.listAll());
        return "user/viewPlaces";
    }

    // user can view the list of hotels

    @GetMapping("/viewHotels")
    private String allHotels(Model model){
        Hotel hotel=(Hotel) req.getSession().getAttribute("hotel");
        model.addAttribute("hotels",hotelService.getAllHotels());
        return "user/viewHotels";
    }

// user can view the list of flights

    @GetMapping("/viewFlights")
    private String allFlights(Model model){
        Flight flight=(Flight) req.getSession().getAttribute("flight");
        model.addAttribute("flights",flightService.getAll());
        return "user/viewFlights";
    }

// user can view the list of packages

    @GetMapping("/viewPackages")
    private String allPackages(Model model){
        TourPackage tourPackage=(TourPackage) req.getSession().getAttribute("tourPackage");
        model.addAttribute("tourPackages",packageService.getAll());
        return "user/viewPackages";
    }

// user can book the required hotel in a list of hotels

    @PostMapping("/bookHotel")
    private String bookingHotel(Model model,Long id) {
            Hotel hotel = (Hotel) req.getSession().getAttribute("hotel");
            int fare=hotelService.getById(id).getFare();
            model.addAttribute("fare",fare);
            return "user/hotelPayment";
    }

    // User can book a flight in the list of flights

    @PostMapping("/bookFlight")
    private String flightBooking(Model model,Long id) {
        Flight flight = (Flight) req.getSession().getAttribute("flight");
        int fare=flightService.getById(id).getFare();
        model.addAttribute("fare",fare);
        return "user/flightPayment";
    }
    // user can book a package in the package list

@PostMapping("/bookPackage")
    private  String packageBooking(Model model,Long pId){
    TourPackage tourPackage=(TourPackage) req.getSession().getAttribute("tourPackage");
    int price=packageService.getById(pId).getPrice();
    model.addAttribute("price",price);
    return "user/tourPackagePayment";
}



}
