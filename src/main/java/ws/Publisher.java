package ws;

import javax.xml.ws.Endpoint;
public class Publisher {
    public static void main(String[] args) {
        Endpoint.publish("http://localhost:8080/ws/EmployeeService", new EmployeeService());
        System.out.println("EmployeeService is published at http://localhost:8080/ws/EmployeeService");
    }
}
