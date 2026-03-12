package br.com.fiap.winery;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService(
        endpointInterface="br.com.fiap.winery.WineStockService",
        serviceName = "WineStockService"
)
public class WineStockServiceImplementation implements WineStockService {

    @Override
    public String getMenu() {
        return """
                Menu
                * Casillerhi del Diablo Cabernet Sauvignon - Cabernet Sauvignon
                * Trapche Oak Cask Malbec - Malbec
                * Concha y Toro Reservado Merlot - Merlot
                * Jacob's Creek Shiraz - Syrah
                * Montes Classic Series Chardonnay - Chardonnay
                * Bractt Estate Sauvignon Blanc - Sauvignon Blanc
                * Louis Jadot Bourgogne Pinot Noir - Pinot Noir
                * Antinori Peppoli Chianti Classico - Sangiovese
                * Marqués de Cáceres Crianza - Tempranillo
                * Dr. Loosen Blue Slate Riesling - Riesling
                """;
    }

    @Override
    public String placeOrder(String name, int quantity) {
        return "Pedido Confirmardo: "+name+" - "+quantity+"x";
    }
}
