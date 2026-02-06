package br.com.realizecfi.orbi.steps.commons;

import br.com.realizecfi.orbi.base.AppiumDriverManager;
import br.com.realizecfi.orbi.base.util.MathUtil;
import io.cucumber.java.pt.Dado;
import io.cucumber.java.pt.Quando;

public class GenerateDeviceIdSteps {

    @Dado("gero um novo device Id")
    public void geroUmNovoDeviceId() {
        AppiumDriverManager.shared().setDeviceId("test-" + MathUtil.uuidGenerator());
        System.out.println("SET DEVICE ID: " + AppiumDriverManager.shared().getDeviceId());
    }

    @Quando("insiro o device ID")
    public void inserirDeviceID() {
        AppiumDriverManager.shared().setDeviceId("teste-tri-legal");
    }
}
