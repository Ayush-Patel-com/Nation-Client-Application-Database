Nation Client Application Database

This is a project based on Spring Boot that provides a REST service for Nation and City data with an API that is friendly for clients and can be discovered easily. The application has full support for HATEOAS, which means it provides dynamic links that allow for easy navigation of resources and it also enables pagination through page and size parameters. Users can navigate through results with links or buttons labeled First, Last, Next, and Previous, which makes browsing lists straightforward and consistent across different clients.

The API has advanced sorting features that allow cities to be sorted by ID, name, and country, which assists users in getting data in the order they want without needing extra processing on the client side. The main modeling of the domain is done using City and Country entities that are supported by Spring Data JPA repositories.

The quality and reliability of the application are maintained through thorough testing of the JPARepository which checks the behavior of persistence, queries, and various edge cases. This project serves as a good reference example for creating RESTful services that have discoverability, pagination, and layers for data access that can be tested.

Tech Stack: Java, Spring Boot, Spring Web, Spring HATEOAS, Spring Data JPA, JUnit.
