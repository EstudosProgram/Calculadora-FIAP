package br.com.fiap3esph.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import jakarta.jws.soap.SOAPBinding;
import jakarta.jws.soap.SOAPBinding.Style;

//Interface seria uma regra para todas as outras classes
@WebService
@SOAPBinding(style = Style.DOCUMENT)
public interface Operation {

    //O WebMethod é para voce escolher qual metodo quer mandar
    @WebMethod
    String showname();

    @WebMethod
    String showoperator();

    @WebMethod
    Double calculate(double a, double b);

    @WebMethod
    String showResult(double a, double b, double r);
}
