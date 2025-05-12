# COM1008 - Software Engineering


[Lines in square brackets are placeholders or instructions; you should replace them with the appropriate information. Please ensure no placeholder text is left in the final version (including this line, and the Lines below).]

[As this is a markdown file, you should edit it in a IDE or text editor that supports markdown - don't use Microsoft Word or other word processors. For more information on markdown, see: https://www.markdownguide.org/]

[** Before you submit, preview the rendered version of the file to ensure it is formatted correctly. Gitlab will render the markdown file as HTML, so please check the output is correct. Also, you can use an IDE or text editor that supports markdown to preview the file (e.g., VSCode). ** ] 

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

[Insert information about professional aspects of software engineering related to the project.]

## 3. References

[use a know referencing style, for example APA, Harvard, etc.]
