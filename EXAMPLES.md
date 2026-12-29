# Examples and documentation markers

Markers bracket handwritten runnable classes and graph definitions. Expected output is checked in `src/test/java`. Diamond has six runnable variants sharing two host classes.

| Example or definition | Docs marker | Output checks |
| --- | --- | --- |
| [DiamondBuilder](src/main/java/com/acme/diamond/builder/DiamondBuilder.java) | `example-diamond-builder` | `DiamondTest`, `DomainsTest`, `HostExamplesTest` |
| [SpringDiamondBuilder](src/main/java/com/acme/diamond/builder/SpringDiamondBuilder.java) | `example-spring-diamond-builder` | `DiamondTest`, `DomainsTest`, `HostExamplesTest` |
| [AccountingBuilder](src/main/java/com/acme/diamond/domain/accounting/builder/AccountingBuilder.java) | `example-accounting-builder` | `DiamondTest`, `DomainsTest`, `HostExamplesTest` |
| [LogisticsBuilder](src/main/java/com/acme/diamond/domain/logistics/builder/LogisticsBuilder.java) | `example-logistics-builder` | `DiamondTest`, `DomainsTest`, `HostExamplesTest` |
| [MathematicsBuilder](src/main/java/com/acme/diamond/domain/mathematics/builder/MathematicsBuilder.java) | `example-mathematics-builder` | `DiamondTest`, `DomainsTest`, `HostExamplesTest` |
| [TradingBuilder](src/main/java/com/acme/diamond/domain/trading/builder/TradingBuilder.java) | `example-trading-builder` | `DiamondTest`, `DomainsTest`, `HostExamplesTest` |
| [DomainMain](src/main/java/com/acme/diamond/host/DomainMain.java) | `example-domain-main` | `DiamondTest`, `DomainsTest`, `HostExamplesTest` |
| [Main](src/main/java/com/acme/diamond/host/Main.java) | `example-main` | `DiamondTest`, `DomainsTest`, `HostExamplesTest` |
