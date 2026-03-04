package main.java.com.controller;

import main.java.com.annote.Controllera;
import main.java.com.annote.GETY;
import main.java.com.annote.RequestMapping;
import main.java.com.annote.JSON;
import main.java.com.framework.ModelyAndView;
import main.java.com.util.ConfigReader;

@Controllera
@RequestMapping("/config")
public class ConfigController {
    
    @GETY("/token")
    @JSON
    public ModelyAndView getToken() {
        ModelyAndView mv = new ModelyAndView("api");
        try {
            String token = ConfigReader.getApiToken();
            String baseUrl = ConfigReader.getApiBaseUrl();
            
            mv.addObject("token", token);
            mv.addObject("apiBaseUrl", baseUrl);
            mv.addObject("success", true);
        } catch (Exception e) {
            e.printStackTrace();
            mv.addObject("success", false);
            mv.addObject("error", e.getMessage());
        }
        return mv;
    }
}
