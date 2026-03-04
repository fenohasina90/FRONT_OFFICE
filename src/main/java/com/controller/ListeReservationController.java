package main.java.com.controller;

import main.java.com.annote.Controllera;
import main.java.com.annote.GETY;
import main.java.com.annote.RequestMapping;
import main.java.com.framework.ModelyAndView;

@Controllera
@RequestMapping("/reservations")
public class ListeReservationController {

    @GETY("/")
    public ModelyAndView index() {
        ModelyAndView mv = new ModelyAndView("reservations-index");
        return mv;
    }

    @GETY("/liste")
    public ModelyAndView listePage() {
        ModelyAndView mv = new ModelyAndView("reservations-liste");
        return mv;
    }
}
