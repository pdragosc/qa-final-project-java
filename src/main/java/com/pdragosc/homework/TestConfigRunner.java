package com.pdragosc.homework;

public class TestConfigRunner {
    public static void main(String[] args) {
        // configuratii folosind cei 3 constructori
        BrowserConfig configFirefox = new BrowserConfig(BrowserType.FIREFOX, "latest", true);
        BrowserConfig configEdge = new BrowserConfig(BrowserType.EDGE, "latest");
        BrowserConfig configChrome = new BrowserConfig(BrowserType.CHROME);
        // configuratie folosind metoda statica
        BrowserConfig configDefault = BrowserConfig.createDefaultChromeConfig();

        // Afisare configuratii
        configFirefox.afiseazaConfig();
        System.out.println("---");
        configEdge.afiseazaConfig();
        System.out.println("---");
        configChrome.afiseazaConfig();
        System.out.println("---");
        configDefault.afiseazaConfig();
    }
}
