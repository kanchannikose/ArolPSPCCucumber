Feature: HOD Login and PSPC Report Navigation
  As a HOD user
  I want to login to AROL dashboard and access PSPC reports
  So that I can review latest and recommended PSPC reports

  Scenario Outline: <department> HOD successful login and PSPC reports access
    Given HOD user is on AROL login page
    When HOD enters credentials "<email>" and "<password>"
    And HOD clicks Sign me in button
    And dashboard window is maximized
    And HOD navigates to PSPC section
    And HOD clicks Latest PSPC Report
    And HOD waits for report to load
    Then HOD can access Recommended PSPC Report
    Then Logout of the application successfully

    Examples:
      | email                         | password  | department                                                     |
       | hodce@iiti.ac.in              | iiti@1234 | Civil Engineering                                              |
       | hosh@iiti.ac.in               | iiti@1234 | Humanities and Social Sciences                                 |
        | hodme@iiti.ac.in              | iiti@1234 | Mechanical Engineering                                         |
  | hodbsbe@iiti.ac.in            | iiti@1234 | Biosciences and Biomedical Engineering                         |
     | hodcse@iiti.ac.in             | iiti@1234 | Computer Science and Engineering                                   |
       | hodmems@iiti.ac.in            | iiti@1234 | Metallurgical Engineering and Materials Science                              |
  #     | hodphysics@iiti.ac.in         | iiti@1234 | Physics                                                        |
  #     | hodee@iiti.ac.in              | iiti@1234 | Electrical Engineering                                         |
 #    | head-cevits@iiti.ac.in        | iiti@1234 | Center for Electric Vehicles and Intelligent Transport Systems |# working perpectly
 #     | hodchemistry@iiti.ac.in       | iiti@1234 | Chemistry                                                      |
 #     | cfi@iiti.ac.in                | iiti@1234 | School of Innovation                                           |# working perpectly
 #    | prof_incharge_crdt@iiti.ac.in | iiti@1234 | Center for Rural Development and Technology                    |
 #      | hodaase@iiti.ac.in            | iiti@1234 | Astronomy, Astrophysics and Space Engineering                  |
  #     | convenerjpn@iiti.ac.in        | iiti@1234 | JP Narayan National Center of Excellence in the Humanities     |
   #   | convener_che@iiti.ac.in       | iiti@1234 | Chemical Engineering                                           |
   #   | head-cae@iiti.ac.in           | iiti@1234 | Centre for Advanced Electronics                                |# working perpectly
   #   | head-cfdst@iiti.ac.in         | iiti@1234 | Center of Futuristic Defence and Space Technology              |
     | hodmaths@iiti.ac.in         | iiti@1234 | 	Mathematics              |
   #  | convenercpce@iiti.ac.in         | iiti@1234 | 	Center for Pedagogy and Curricular Excellence (CPCE)              |
