package com.pdragosc.homework;

public class BrowserConfig {
    private BrowserType browser;
    private String version;
    private boolean isHeadless;
    // Constructorul 1: primeste toti cei 3 parametri
    public BrowserConfig(BrowserType browser, String version, boolean isHeadless) {
        this.browser = browser;
        this.version = version;
        this.isHeadless = isHeadless;
    }
    // Constructorul 2: primeste browser si version
    public BrowserConfig(BrowserType browser, String version) {
        this(browser, version, false);
    }
    // Constructorul 3: primeste doar browser
    public BrowserConfig(BrowserType browser) {
        this(browser, "latest");
    }
    // Metoda factory
    public static BrowserConfig createDefaultChromeConfig() {
        return new BrowserConfig(BrowserType.CHROME, "latest", true);
    }

    public void afiseazaConfig() {
        System.out.println("Browser: " + browser + ", Version: " + version + ", Headless: " + isHeadless);
    }
}
