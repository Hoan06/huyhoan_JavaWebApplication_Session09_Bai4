package ra.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.support.SessionStatus;
import ra.model.ShopDTO;

@Controller
@SessionAttributes("shopRegistration")
public class ShopRegistrationController {

    @ModelAttribute("shopRegistration")
    public ShopDTO setUpForm() {
        return new ShopDTO();
    }

    @GetMapping("/register/step1")
    public String showStep1(@ModelAttribute("shopRegistration") ShopDTO shopDTO) {
        return "step1-personal";
    }

    @PostMapping("/register/step2")
    public String processStep1(@ModelAttribute("shopRegistration") ShopDTO shopDTO) {
        return "step2-shop-info";
    }

    @PostMapping("/register/finish")
    public String finishRegistration(
            @ModelAttribute("shopRegistration") ShopDTO shopDTO,
            SessionStatus status) {


        System.out.println("Đã lưu Shop: " + shopDTO.getShopName());


        status.setComplete();

        return "registration-success";
    }
}
