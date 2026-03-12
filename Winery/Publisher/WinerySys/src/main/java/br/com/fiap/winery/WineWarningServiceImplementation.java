package br.com.fiap.winery;

import jakarta.jws.WebService;

@WebService(
        endpointInterface="br.com.fiap.winery.WineWarningService",
        serviceName = "WineWarningService"
)
public class WineWarningServiceImplementation implements WineWarningService {

    @Override
    public String sendWarn() {
        return "Estoque insuficiente!";
    }
}
