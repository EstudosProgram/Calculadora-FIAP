package br.com.fiap3esph.service;


import jakarta.jws.WebService;

@WebService(endpointInterface = "br.com.fiap3esph.service.Operation")
public class Sum implements Operation {

    @Override
    public String showname() {
        return "Soma";
    }

    @Override
    public String showoperator() {
        return "+";
    }

    @Override
    public Double calculate(double a, double b) {
        return a + b;
    }

    @Override
    public String showResult(double a, double b, double r) {
        return "O resultado da " + showname() + " (" + a + " " + showoperator() + " " + b + ") É " + r + "." ;
    }
}
