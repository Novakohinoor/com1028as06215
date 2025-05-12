# COM1008 - Software Engineering


# Assignment 1 - Report

**Student Name: [Adit Sharma]**

**Student ID: [6880167]**

## 1.1 Proto Personas

### Persona 1

 **[Kelly Dixon, a student]**

[Kelly Dixon, age 20, is a student in the University of Reading. She was born and raised in Reading. Her father owns a business in textiles and her mother is a doctor. Kelly has got GCSE and A-Level qualifications currently and is pursuing a degree in media and communications.

Kelly is a avid movie watcher and has completed many films, she wants to keep track of the movies she has watched and also wants to find similar other movies as she has trouble searching for it. She is particularly interested in the flick finder app where you can sort movies based on directors and ratings.
]

### Persona 2

** [Benjamin Jones, a consultant]**

[Benjamin Jones, age 32, is a consultant that works in the accounting firm Deloitte in London. He was born and raised in London, his father is a retired accountant manager his mother is a primary school teacher. He has got a degree in Accounting and Finance from the University of Southampton.

Benjamin's job requires him to frequently travel, attend meeting and has a busy schedule, because of this he doesn't want to waste time on searching movies. He is looking forward to flick finder application where he could search for movie by his favourite actor]

## 1.2 Scenario

** [Movie watchlist]**

  [Benjamin works at an accounting firm. He has had a busy day, having travelled to London to attend client meetings. He returns to his flat late in the evening and, with limited time, creates an account on the flick finder app and start searching for horror films by filtering them based on similar actors and ratings. He also wants to find the newest version of the film based on directors, so he can make a list of what movies he can watch over the weekend.]

## 1.3 User Stories

### User Story 1

** [User registration and sign up]**

[As a new User, I want to register my account and login in so that I can start using the app to browse my favourite movies and recommendations.]

### User Story 2

** [Browse New Trending films]**

[As a logged in user, I want to browse through the app to find the new released trending films so I can enlist it to my watchlist to watch then later.]

### User Story 3

** [Search for movies]**

[As a logged in user, I want to search for films based on the genre and actors so that I can find the movies I want to watch. ]

### User Story 4

** [Filter movies based on ratings ]**

[As a logged in user, I want to filter films based on their ratings and votes, so that I can find the best and fan favourite movies]

### User Story 5

** [Search movies based on Actors]**

[As a logged in user, I want to search movies based on my favourite actors, so that I can save time to search for movies independently]

### User Story 6

** [Rate and Review Movies]**

[ As a logged in user, I want to rate and review movies so that I can share my opinions and see what others think]

## 2 Critical Analysis and Reflection

### 2.1 Reflection

[In this project, there were several areas that were successfully addressed, though there are still areas that could  have been improved further. I began by implementing all the 'must-have' requirements, which covered the basic functionality of the application. From there, I started to add additional features to meet the 'should-have' and 'could-have' requirements, utilising the MVC architecture pattern to structure the data more effectively. This included using models, Data Access Objects (DAOs), and controllers to manipulate and organise the data through new methods and fields.

I created models for people and movies to handle separate table data, using Lists to store the data. I also implemented a movie rating model to store information about a movie's rating and votes. To avoid ambiguity with multiple database connections, I made use of the Singleton pattern for the database instance.

I ensured that the routes in the App.config matched the expected structure outlined in the requirements, making sure that changes were only made to the controllers and DAOs. I added more advanced methods to meet the 'could-have' and 'should-have' requirements.I also paid close attention to security apsect by carefully coding the DAOs to prevent SQL injection and promoting encapsulation. Error handling was also implemented with extensive testing to verify the validity of the application along with working functionality.

However, there were areas where the project could have been more efficient. For instance, I had to create and pass additional DAO objects across different controller classes, which led to amendments in test classes and the App.config to introduce new methods. Additionally, I could have handled incorrect inputs more concisely by throwing appropriate exceptions. I could have created additional methods to make the code more cleaner and readable. I also should to worked on dealing with necessary messages for incorrect API routes more precisely.]

### 2.2 Professional Aspects

[Code Maintainability:
The project was developed using the MVC (Model-View-Controller) architecture, promoting modularity. DAO classes handled database operations, controller classes managed communication between components, and the singleton pattern prevented multiple database connections. Consistent naming conventions, clear method responsibilities, and meaningful comments supported maintainability, readability, consistency and professionalism.

System Architecture:
A layered architecture was adopted with a clear division between models, DAOs, controllers, configuration, and the database. This approach improved clarity, simplified debugging, and made future development and testing more manageable.

Legal and Ethical Considerations:
Proper input validation and use of parameterised queries helped protect against SQL injection. The design respected principles aligned with the Data Protection Act 2018, especially in handling and limiting data exposure. Ethical considerations were acknowledged, such as safeguarding user data and providing appropriate data for requests.

Sustainability:
The system was designed to be extensible and efficient. Reusable components like DAOs and flexible data models make it easier to scale or integrate new features. Redundancy was minimised through efficient data handling, contributing to long-term sustainability.

]

## 3. References

[Sommerville, I. (2016). Software engineering. 10th ed. Pearson, chapter 3.

 user: nr.iras.sk, (2012). "Sort a Java collection object based on one field in it". <https://stackoverflow.com/questions/12542185/sort-a-java-collection-object-based-on-one-field-in-it>.
 
user: Random, (2016), "MOCKITO: What is it and how is it different from Junit".
<https://stackoverflow.com/questions/38747779/mockito-what-is-it-and-how-is-it-different-from-junit>.

W3schools, (1998). Java Tutorial, Java Inheritance <https://www.w3schools.com/java/java_inheritance.asp>

Corndel(for Javalin). (2024). Query Params <https://tech-docs.corndel.com/javalin/query-params.html>

 Appleton, J. (2025) Lab-5 and lab-6 support videos. <https://surreylearn.surrey.ac.uk/d2l/le/lessons/267649/topics/3270270> and <https://surreylearn.surrey.ac.uk/d2l/le/lessons/267649/topics/3273067>
 
 Appleton, J (2025). Systems Modelling. <https://surreylearn.surrey.ac.uk/d2l/le/lessons/267649/topics/3226325>
]
