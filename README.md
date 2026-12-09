## Design Patterns and SOLID principles

## SOLID Corrections
| Class | Problem | Solution |
| --- | --- | --- |
| DriverFactory | Single responsibility and open/closed principles weren't fully followed, also browser selection and creation logic were combined in one class. | 3 classes, ChromeDriverFactory, FirefoxDriverFactory and EdgeDriverFactory were created, and browser factory selection was moved to DriverFactoryProvider. |
| ComputerService | Single responsibility principle wasn't followed fully, computer configuration and service-level logging were handled by the same class. | ComputerService interface was introduced, configuration logic was moved to DefaultComputerService, additional logging was moved to LoggingComputerServiceDecorator. |
| BaseTest | Single responsibility principle wasn't followed fully, the class was responsible for both browser lifecycle management and test result processing. | TestResultHandler class was created to handle test results, result logging and screenshot capture on failure. |
| ShoppingCartTest | Single responsibility principle wasn't followed fully, the test class contained reuseable price conversion logic in addition to the test scenario. | parsePrice() method was moved to a dedicated PriceUtils utility class, now it's reusable by other tests. |