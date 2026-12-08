# EthioCareer

Job and Internship managment system for Ethiopians.

#EthioCareer is a software application that connects job seekers and employeers in Ethiopia. Job seekers can create profiles,search for job and internships,apply and track application status. Employeers can post vacancies and review applications, while administrators manage user and monitor posting.
#group 2
name of group member

1. rehima muktar wour/0541/17 (https://github.com/muktarrehima164-design)
2. yusra yehya wour/0705/17 (https://github.com/yusrayahya0544-sys)
3. newaynesh fsha wour/0514/17 (https://github.com/neway24)
4. hikmet abdu wour/1481/17 (https://github.com/Hikmet99Git)
5. bereket wasihun wour/0142/17 (https://github.com/bereket-wasihun)

## How to run the project locally

Requirements: Java 17, Maven 3.9+, PostgreSQL (a database named `ethiocareer`).

```powershell
# 1. create the database once (pgAdmin or psql):  CREATE DATABASE ethiocareer;
# 2. give the app your PostgreSQL password (same PowerShell window):
$env:DB_PASSWORD='your-postgres-password'
# 3. start the app
mvn spring-boot:run
```

Run the unit tests with `mvn test`.

## Team workflow

- Never push directly to `main`.
- Create a branch named after yourself, make small commits with clear messages, and open a Pull Request.
- At least one teammate must review (and run `mvn test`) before the Pull Request is merged.

<<<<<<< HEAD


=======
## How to run the project locally

Requirements: Java 17, Maven 3.9+, PostgreSQL (a database named `ethiocareer`).

```powershell
# 1. create the database once (pgAdmin or psql):  CREATE DATABASE ethiocareer;
# 2. give the app your PostgreSQL password (same PowerShell window):
$env:DB_PASSWORD='your-postgres-password'
# 3. start the app
mvn spring-boot:run
```

Run the unit tests with `mvn test`.

## Team workflow

- Never push directly to `main`.
- Create a branch named after yourself, make small commits with clear messages, and open a Pull Request.
- At least one teammate must review (and run `mvn test`) before the Pull Request is merged.

## Application Features

1. ** Applincation.java **
   Stores and manages job aplication information.
2. ** ApplincationStatus.java **
   Define possible statuses of a job application,such as PENDING,ACCEPTED,and REJECTED.
3. ** ApplincationRepository.java **
   Manages application records and provides database operations.
4. ** ApplincationRequest.java **
   Recievesjob application information from a job seeker.
5. ** StatusUpdateRequest.java **
   Recieves a request to change status of an application.
6. ** ApplincationResponse.java **
   Sends application information back as aresponse.
>>>>>>> 92346c817a75ad6f5a324217becd6634eacaaa9d
