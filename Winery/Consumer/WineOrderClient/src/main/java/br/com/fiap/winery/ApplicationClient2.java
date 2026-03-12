package br.com.fiap.winery;

import br.com.fiap.winery.stubclasses.WineStockService;
import br.com.fiap.winery.stubclasses.WineWarningService;
import jakarta.xml.ws.Service;

import javax.xml.namespace.QName;
import java.net.MalformedURLException;
import java.net.URL;

public class ApplicationClient2 {
    public static void main(String[] args) throws MalformedURLException {
        final String WSDL = "http://localhost:8085/WineStockService?wsdl";
        String targetNameSpace = "http://winery.fiap.com.br/";
        String localPart = "WineStockService";

        URL url = new URL(WSDL);
        QName qName = new QName(targetNameSpace, localPart);
        Service service = Service.create(url, qName);
        WineStockService wineStockService = service.getPort(WineStockService.class);

        String name = "Casillerhi del Diablo Cabernet Sauvignon - Cabernet Sauvignon";
        int quantity = 3;
        String order = wineStockService.placeOrder(name, quantity);
        System.out.println(order);

        final String WSDL2 = "http://localhost:8086/WineWarningService?wsdl";
        String localPart2 = "WineWarningService";

        URL url2 = new URL(WSDL2);
        QName qName2 = new QName(targetNameSpace, localPart2);
        Service service2 = Service.create(url2, qName2);
        WineWarningService wineWaarningService = service2.getPort(WineWarningService.class);

        String warn = wineWaarningService.sendWarn();
        System.out.println(warn);
    }
}