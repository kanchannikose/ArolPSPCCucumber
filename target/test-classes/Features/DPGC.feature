Feature: Login to DPGC

  Scenario Outline: <department> DPGC successful login and PSPC reports access
    Given the DPGC user is on the login page
    When the user enters a valid "<email>" and "<password>"
    And Click on Sign me in button of a page
    Then the DPGC user should be redirected to the dashboard
    Then Click on PSPC
    Then Successful logout from user

    Examples:
       | email                    | password  | department                                      |
       | dpgcee@iiti.ac.in               | iiti@1234 | EE                                                         |
       | dpgcme@iiti.ac.in               | iiti@1234 | Mechanical Engineering                              |
    #    | dpgcastronomy@iiti.ac.in | iiti@1234 | 	Astronomy, Astrophysics and Space Engineering                  | #Page not found
        | dpgcbsbe@iiti.ac.in             | iiti@1234 | Biosciences and Biomedical Engineering              |
      | dpgcphy@iiti.ac.in              | iiti@1234 | Physics                                                     |
      | dpgcmaths@iiti.ac.in            | iiti@1234 | MATHS                                                      |
     | ce_dpgcc@iiti.ac.in             | iiti@1234 | Civil Engineering                                      	                |
    #   | dpgcce@iiti.ac.in        | iiti@1234 | CEDPGC                                                              | #Page not found
       | dpgccse@iiti.ac.in              | iiti@1234 | Computer Science and Engineering                                                     |
    #   | cpgc-cevits@iiti.ac.in          | iiti@1234 | Center for Electric Vehicles and Intelligent Transport Systems |
     #   | cpgc-crdt@iiti.ac.in            | iiti@1234 | Center for Rural Development and Technology                    |
     #  | cpgc-jpn@iiti.ac.in             | iiti@1234 | JP Narayan National Center of Excellence in the Humanities |
   #     | dpgchss@iiti.ac.in              | iiti@1234 | Humanities & Social Sciences                               |
   #    | dpgcchem@iiti.ac.in             | iiti@1234 | Chemistry                                                  |
   #     | dpgcconvenor_chemeng@iiti.ac.in | iiti@1234 | Chemical Engineering                                       |
    #   | dpgccae-cae@iiti.ac.in          | iiti@1234 | Centre for Advanced Electronics                            |# Credential do not match our record
   #     | cpgc-cfdst@iiti.ac.in           | iiti@1234 | Center of Futuristic Defence and Space Technology          |
      | dpgcmems@iiti.ac.in       | iiti@1234 | Metallurgical Engineering and Materials Science |
     #  | convenercpce@iiti.ac.in       | iiti@1234 | Center for Pedagogy and Curricular Excellence (CPCE) |     #Error
     
     
