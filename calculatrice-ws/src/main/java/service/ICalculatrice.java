package service;

import jakarta.jws.WebService;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;

@WebService(name = "CalculatriceWS")
public interface ICalculatrice {
    
    @WebMethod(operationName = "somme")
    double somme(@WebParam(name = "a") double a, 
                 @WebParam(name = "b") double b);
    
    @WebMethod(operationName = "multiplication")
    double multiplication(@WebParam(name = "a") double a, 
                         @WebParam(name = "b") double b);
    
    @WebMethod(operationName = "soustraction")
    double soustraction(@WebParam(name = "a") double a, 
                       @WebParam(name = "b") double b);
    
    @WebMethod(operationName = "division")
    double division(@WebParam(name = "a") double a, 
                   @WebParam(name = "b") double b);
}
