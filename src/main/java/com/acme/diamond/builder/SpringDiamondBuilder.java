package com.acme.diamond.builder;

import com.telamin.fluxtion.builder.compile.config.FluxtionCompilerConfig;
import com.telamin.fluxtion.builder.compile.config.FluxtionGraphBuilder;
import com.telamin.fluxtion.builder.extern.spring.FluxtionSpring;
import com.telamin.fluxtion.builder.generation.config.EventProcessorConfig;
import org.springframework.context.support.FileSystemXmlApplicationContext;

/** Checks the XML definition in the same reusable build as the Java definitions. */
// docs:start example-spring-diamond-builder
public class SpringDiamondBuilder implements FluxtionGraphBuilder {
    @Override
    public void buildGraph(EventProcessorConfig config) {
        try (var context = new FileSystemXmlApplicationContext("src/main/spring/diamond.xml")) {
            FluxtionSpring.applyContext(config, context);
        }
    }

    @Override
    public void configureGeneration(FluxtionCompilerConfig config) {
        config.setPackageName("com.acme.diamond.generated.spring");
        config.setClassName("DiamondSpringProcessor");
        config.setWriteSourceToFile(true);
        config.setWriteGraphMlToFile(true);
        config.setFormatSource(true);
    }
}
// docs:end example-spring-diamond-builder
