```mermaid
sequenceDiagram
    participant U as User
    participant UA as UseAnimals
    participant D as Dog
    participant C as Cow
    participant S as Snake
    participant CP as CreatePolicies
    participant CIP as CarInsurancePolicy
    participant DTE as DeclareTwoEmployees
    participant E1 as Employee1
    participant E2 as Employee2
    participant EWT as EmployeeWithTerritory
    participant TBD as TestBloodData
    participant BD as BloodData
    participant MR as MainRoot
    participant B as Bus
    participant V as Vehicles
    participant SS as JSammysSeashore
    participant WTM as WhatToEat_Main
    participant MF as MainFrame
    participant RE as RecommendationEngine
    participant FD as FoodData
    participant F as Food

    alt Animal demo
        U->>UA: run main()
        UA->>D: new Dog()
        UA->>C: new Cow()
        UA->>S: new Snake()
        UA->>D: setName("My dog Murphy")
        UA->>C: setName("My cow Elsie")
        UA->>S: setName("My snake Sammy")
        UA->>D: getName()
        D-->>UA: "My dog Murphy"
        UA->>D: speak()
        D-->>UA: "Woof"
        UA->>C: getName()
        C-->>UA: "My cow Elsie"
        UA->>C: speak()
        C-->>UA: "Moo"
        UA->>S: getName()
        S-->>UA: "My snake Sammy"
        UA->>S: speak()
        S-->>UA: "Ssss!"
    end

    alt Car insurance demo
        U->>CP: run main()
        CP->>CIP: new CarInsurancePolicy(123)
        CP->>CIP: new CarInsurancePolicy(456,4)
        CP->>CIP: new CarInsurancePolicy(789,12,"Newcastle")
        CP->>CIP: display()
        CIP-->>U: print policy details
    end

    alt Employee demo
        U->>DTE: run main()
        DTE->>E1: new Employee()
        DTE->>E2: new Employee()
        DTE->>E1: setEmpNum(345)
        DTE->>E2: setEmpNum(567)
        DTE->>E1: getEmpNum()
        E1-->>DTE: 345
        DTE->>E2: getEmpNum()
        E2-->>DTE: 567
        U->>EWT: run main()
        EWT->>EWT: new EmployeeWithTerritory()
        EWT->>EWT: setEmpNum(915)
        EWT->>EWT: setEmpSalary(210.00)
        EWT->>EWT: setEmpTerritory(5)
        EWT->>EWT: getEmpNum()
        EWT-->>U: 915
        EWT->>EWT: getEmpSalary()
        EWT-->>U: 210.00
        EWT->>EWT: getEmpTerritory()
        EWT-->>U: print territory info
    end

    alt Blood data demo
        U->>TBD: run main()
        TBD->>BD: new BloodData()
        BD-->>TBD: default blood type, Rh factor
        TBD->>BD: new BloodData("A","-")
        BD-->>TBD: custom blood data
        TBD->>BD: setBloodType("B")
        TBD->>BD: setRhFactor("-")
        TBD-->>U: print updated blood data
    end

    alt Bus demo
        U->>MR: run main()
        MR->>B: new Bus(101,"Ali",50.5)
        MR->>B: setDriver(102,"Ahmad",60.0)
        B-->>MR: toString()
        MR-->>U: print bus info
    end

    alt Sammy's Seashore UI
        U->>SS: launch GUI
        U->>SS: enter hours, select equipment, click calculate
        SS->>SS: parse hours and selection
        SS->>SS: compute total price
        SS-->>U: display rental summary
    end

    alt WhatToEat GUI recommend
        U->>WTM: run main()
        WTM->>MF: create MainFrame()
        U->>MF: choose weather/time/mood, click Recommend
        MF->>RE: getRecommendation(mood)
        RE->>FD: getFoodsByMood(mood)
        FD->>F: new Food(...)
        FD-->>RE: food list
        RE-->>MF: Food
        MF-->>U: show recommendation dialog
    end

    alt WhatToEat GUI surprise
        U->>MF: click Surprise Me
        MF->>RE: getRecommendation(randomMood)
        RE->>FD: getFoodsByMood(randomMood)
        FD->>F: new Food(...)
        FD-->>RE: food list
        RE-->>MF: Food
        MF-->>U: show surprise dialog
    end
```