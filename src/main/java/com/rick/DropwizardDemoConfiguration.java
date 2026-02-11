package com.rick;

import io.dropwizard.core.Configuration;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import ru.vyarus.dropwizard.guice.module.yaml.bind.Config;

import javax.validation.constraints.NotEmpty;

@Setter
@Getter
public class DropwizardDemoConfiguration extends Configuration {
    // TODO: implement service configuration
    @NotEmpty
    @JsonProperty
    private String message = "Hello, default message!";

}
