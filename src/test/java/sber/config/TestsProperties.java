package sber.config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({"system:properties",
        "system:env",
        "file:src/test/resources/config.properties"})

public interface TestsProperties extends Config {
    @Config.Key("sber.url")
    String sberUrl();
}
