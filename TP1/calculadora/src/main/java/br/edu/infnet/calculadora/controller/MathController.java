package br.edu.infnet.calculadora.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class MathController {

    @RequestMapping(value = "/add", method = {RequestMethod.GET, RequestMethod.POST})
    public Map<String, Object> add(@RequestParam double a, @RequestParam double b) {
        return buildResponse("addition", a, b, a + b);
    }

    @RequestMapping(value = "/subtract", method = {RequestMethod.GET, RequestMethod.POST})
    public Map<String, Object> subtract(@RequestParam double a, @RequestParam double b) {
        return buildResponse("subtraction", a, b, a - b);
    }

    @RequestMapping(value = "/multiply", method = {RequestMethod.GET, RequestMethod.POST})
    public Map<String, Object> multiply(@RequestParam double a, @RequestParam double b) {
        return buildResponse("multiplication", a, b, a * b);
    }

    @RequestMapping(value = "/divide", method = {RequestMethod.GET, RequestMethod.POST})
    public Map<String, Object> divide(@RequestParam double a, @RequestParam double b) {
        if (b == 0) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("error", "Division by zero is not allowed.");
            return errorResponse;
        }
        return buildResponse("division", a, b, a / b);
    }

    @RequestMapping(value = "/power", method = {RequestMethod.GET, RequestMethod.POST})
    public Map<String, Object> power(@RequestParam double a, @RequestParam double b) {
        return buildResponse("exponentiation", a, b, Math.pow(a, b));
    }

    private Map<String, Object> buildResponse(String operation, double a, double b, double result) {
        Map<String, Object> response = new HashMap<>();
        response.put("operation", operation);
        response.put("a", a);
        response.put("b", b);
        response.put("result", result);
        return response;
    }
}
