package com.example

data class Question(
    val id: Int,
    val text: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val category: String = "ISPS Security Module"
)

val maritimeQuestions = listOf(
    Question(
        id = 1,
        text = "The security of the port is the responsibility of",
        options = listOf("ship agents", "local govt", "terminal managers", "PFSO"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 2,
        text = "Documents shall be maintained pertaining to security -",
        options = listOf("training", "drill", "exercises", "All of the above"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 3,
        text = "SSO the duties and responsibilities include to head ships Security Team",
        options = listOf("No", "YES", "CSO Task", "Master task"),
        correctAnswerIndex = 1
    ),
    Question(
        id = 4,
        text = "CSR contains which of the following information",
        options = listOf("Ship's identification number", "Date of ships registry", "Name registered owners", "All of the above"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 5,
        text = "Vessel Personnel with Specific Security Duties shall",
        options = listOf("supervising the handling of cargo and the delivery of vessel stores;", "personal effects and baggage whether accompanied or unaccompanied", "ensuring the performance of all security duties", "All the above"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 6,
        text = "How many levels of security are there",
        options = listOf("3", "2", "4", "nil"),
        correctAnswerIndex = 0
    ),
    Question(
        id = 7,
        text = "CSO, on security related issues - liaise with",
        options = listOf("sso", "Master", "PFSO", "All the above"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 8,
        text = "Terrorism usually involves ___________ by extremist groups seeking to gain political objectives by malicious means.",
        options = listOf("violence", "threat of violence", "A & B", "A or B"),
        correctAnswerIndex = 2
    ),
    Question(
        id = 9,
        text = "who will designate a Company Security Officer",
        options = listOf("IMO", "Flag State", "RSO", "Company"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 10,
        text = "SSO the duties and responsibilities include that security equipment is properly operated, tested, calibrated and maintained.",
        options = listOf("No", "YES", "CSO Task", "Master task"),
        correctAnswerIndex = 1
    ),
    Question(
        id = 11,
        text = "Competency to be achieved from this course is to provide adequate knowledge to perform the duties and responsibilities of a ----",
        options = listOf("cso", "SDSD", "SSO", "All of them"),
        correctAnswerIndex = 1
    ),
    Question(
        id = 12,
        text = "SSO the duties and responsibilities include reporting all security incidents",
        options = listOf("to IMO", "to Flag State", "to CSO", "1 and 2"),
        correctAnswerIndex = 2
    ),
    Question(
        id = 13,
        text = "Search team and controller shall",
        options = listOf("maintain Communication", "keep safe distance", "recognize suspicious items", "All the above"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 14,
        text = "Security drills and exercises should cover these security situations like",
        options = listOf("Bomb threat at port / at sea", "Change in security level", "Stowaway or Bomb search", "All the above"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 15,
        text = "Hiding places aboard a vessel include:",
        options = listOf("Inside rescue boats", "Inside lifeboats", "Inside the engine room", "All the above"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 16,
        text = "Seafarers have right to shore leave",
        options = listOf("sometimes", "yes", "if port agrees", "depending port stay"),
        correctAnswerIndex = 1
    ),
    Question(
        id = 17,
        text = "General cabin search areas",
        options = listOf("Back sides and underneath drawers", "Between bottom drawer and deck", "Above or behind light fixtures", "All the above"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 18,
        text = "Company is obligated to provide Master",
        options = listOf("parties responsible for appointing shipboard personnel", "parties responsible for deciding the employment of ship", "contact details of time or voyage charterers", "All of them"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 19,
        text = "ISSC cease to be valid if",
        options = listOf("Change of Flag", "Change of Operator", "verification audits not completed in time", "All of the above"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 20,
        text = "What is included in the SSP",
        options = listOf("Identification of restricted areas", "Security duties of shipboard personnel", "procedure for evacuation", "All of the above"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 21,
        text = "ISPS cert is not required by",
        options = listOf("passenger vessels", "ships plying in European waters", "chemical tankers", "ships plying in inland waters"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 22,
        text = "Understand the worries and concerns of family members about piracy",
        options = listOf("The company should monitor the health, both physical and mental, of those exposed to piracy", "There is a range of humanitarian programmes aimed at assisting seafarers and their families effected by piracy", "Families have difficulty in expressing the need for assistance", "All of them"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 23,
        text = "Important steps / actions to be taken during an attack",
        options = listOf("Keep calm and advise all others to do the same.", "Ensure the safety of the ship", "Offer reasonable co-operation.", "All of them"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 24,
        text = "Prior to transiting the High Risk Area, ship operators and Masters should carry out ____________________ to the vessel,",
        options = listOf("out a thorough Risk Assessment", "assess the likelihood and consequences of piracy attacks", "Act only based on the latest available information", "all of them"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 25,
        text = "At security level 1, the ship activities include",
        options = listOf("supervise the handling of cargo;", "supervise the handling ship's stores", "ensuring that security communication is readily available.", "All of them"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 26,
        text = "At security level 3, cargo handling, may include suspension of the loading or unloading of cargo",
        options = listOf("Yes", "No", "Only when master Orders", "only when CSO orders"),
        correctAnswerIndex = 0
    ),
    Question(
        id = 27,
        text = "Vessel search is always done",
        options = listOf("Alone", "as a entire team", "after office permission", "in pairs"),
        correctAnswerIndex = 3
    ),
    Question(
        id = 28,
        text = "Before entering VRA check max speed available",
        options = listOf("Important", "if required by SSP", "masters discretion", "not required"),
        correctAnswerIndex = 0
    ),
    Question(
        id = 29,
        text = "Restricted areas in Security Level 3 requires",
        options = listOf("searching of restricted areas as part of a search of the ship", "do not allow any one in Restricted area", "1 and 2", "none of them"),
        correctAnswerIndex = 2
    ),
    Question(
        id = 30,
        text = "loading/discharging cargo needs monitoring",
        options = listOf("at all levels", "no need", "ports job", "only check ID"),
        correctAnswerIndex = 0
    ),
    Question(
        id = 31,
        text = "General search areas in Engine room",
        options = listOf("Under deck plates", "Cofferdams, machinery pedestals, bilges", "Escape ladders and ascending area", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 32,
        text = "Where do you find identification and contact details of CSO",
        options = listOf("ISPS code", "SSP", "SOLAS", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 2"
    ),
    Question(
        id = 33,
        text = "SSP shall be written in working language or language of the ship",
        options = listOf("YES", "NO", "Muster duties", "Muster list"),
        correctAnswerIndex = 0,
        category = "SET 2"
    ),
    Question(
        id = 34,
        text = "RO undertakes these aspects of SSP",
        options = listOf("Review", "Approval", "amendments", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 35,
        text = "SSP deals with for all three levels access to the ship by ship's personnel, passengers, visitors, etc;",
        options = listOf("NO", "Only level 1", "only First 2 levels", "Yes"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 36,
        text = "who will designate a Company Security Officer",
        options = listOf("IMO", "Flag State", "RSO", "Company"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 37,
        text = "Basic equipments kept prepared for vessel search",
        options = listOf("Flash light", "Screw drivers", "Wrenches", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 38,
        text = "SSPs must be displayed",
        options = listOf("bridge", "mess room", "ccr", "no where"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 39,
        text = "Security Level 1",
        options = listOf("The level at which ships normally operate", "The level applied as long heightened risk of a security incident", "The level applied for a period of time when there is probable imminent risk of a security incident", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 2"
    ),
    Question(
        id = 40,
        text = "SSO, on security related issues - liaise with",
        options = listOf("CSO", "Master", "PFSO", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 41,
        text = "SSO the duties and responsibilities include to head ships Security Team",
        options = listOf("No", "YES", "CSO Task", "Master task"),
        correctAnswerIndex = 1,
        category = "SET 2"
    ),
    Question(
        id = 42,
        text = "The SSA shall address",
        options = listOf("Particulars of the ship", "Its Crew & cargo", "Locations of operation", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 43,
        text = "CSO, on security related issues - liaise with",
        options = listOf("sso", "Master", "PFSO", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 44,
        text = "Duties and responsibilities of the ship security officer shall include, but are not limited to:",
        options = listOf("proposing modifications to the ship security plan", "reporting all security incidents", "enhancing security awareness and vigilance on board", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 45,
        text = "Responsibility of the Contracting Government is to",
        options = listOf("set security levels", "provide guidance for protection from security incidents", "appropriate instructions and shall provide security related information", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 46,
        text = "How many parts Ch XI 2 contains",
        options = listOf("One", "Two", "Three", "Four"),
        correctAnswerIndex = 1,
        category = "SET 2"
    ),
    Question(
        id = 47,
        text = "Every candidate, certified to perform on board designated security duties shall",
        options = listOf("anti-armed-robbery-related activities", "anti-piracy related activities", "A & B", "A or B"),
        correctAnswerIndex = 2,
        category = "SET 2"
    ),
    Question(
        id = 48,
        text = "Basic equipments used during search ops",
        options = listOf("Flashlights", "Dog leg Mirrors", "PPE", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 49,
        text = "Which of these are ship security equipments",
        options = listOf("SSAS", "Metal detectors", "Lighting", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 50,
        text = "SSO the duties and responsibilities include co-ordinating implementation of the ship security plan",
        options = listOf("with the CSO", "with relevant port facility security officer", "1 and 2", "None of them"),
        correctAnswerIndex = 2,
        category = "SET 2"
    ),
    Question(
        id = 51,
        text = "Ship will provide to Foreign port any Declarations of Security that were entered into with port facilities or other ships",
        options = listOf("No", "Yes", "All of the above", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 2"
    ),
    Question(
        id = 52,
        text = "Security Equipment Consists",
        options = listOf("Dog Leg Mirrors", "Special High Beam Flashlights", "Walkie Talkies", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 53,
        text = "A Declaration of Security (Dos) should be completed when a ship deems it necessary",
        options = listOf("No", "Yes", "as per Ship Requirement", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 54,
        text = "Following activities to be considered by SST as Unusual activity",
        options = listOf("visitors found loitering in places they are not supposed to visit, etc", "unauthorized removal of the Ship's equipment and stores", "The Access control ladders not properly lashed and secured", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 55,
        text = "Security Equipment Consists",
        options = listOf("SSAS", "AIS", "SART", "Radar"),
        correctAnswerIndex = 0,
        category = "SET 2"
    ),
    Question(
        id = 56,
        text = "A ship will request DoS when a ship has a higher security level than the port facility or another ship for reasons specific to that ship,",
        options = listOf("No", "Yes", "on flag state orders only", "All of the above"),
        correctAnswerIndex = 1,
        category = "SET 2"
    ),
    Question(
        id = 57,
        text = "Soft targets for pirate attack",
        options = listOf("loaded bulkers", "loaded tankers", "passenger ships", "slow ships"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 58,
        text = "At security level 3,",
        options = listOf("switching on of all lighting on, or illuminating the vicinity of, the ship", "switching on of all on board surveillance equipment", "prepare for underwater inspection of the hull of the ship", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 59,
        text = "Night vision binoculars can be used",
        options = listOf("day and night", "day time", "night only", "pitch dark only"),
        correctAnswerIndex = 0,
        category = "SET 2"
    ),
    Question(
        id = 60,
        text = "What are types of Threats to maritime transportation industry",
        options = listOf("PILFERAGE & THEFT", "PIRACY", "ROBBERIES", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 2"
    ),
    Question(
        id = 61,
        text = "SSO, on security related issues - liaise with",
        options = listOf("cso", "Master", "PFSO", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 62,
        text = "What is full form of SSAS",
        options = listOf("ship security assessment", "ship security and safety", "ship security alert system", "sister ship alert systems"),
        correctAnswerIndex = 2,
        category = "SET 3"
    ),
    Question(
        id = 63,
        text = "Threats to maritime transport industry are:",
        options = listOf("Piracy and armed attacks", "Terrorism", "Contraband smuggling", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 64,
        text = "Items generally smuggled through ships",
        options = listOf("Weapons", "Drugs", "Contraband", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 65,
        text = "The duties and responsibilities of the company security officer shall include, but are not limited to:",
        options = listOf("ensuring that ship security assessments are carried out", "enhancing security awareness and vigilance", "arranging for internal audits and reviews of security activities", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 66,
        text = "The contract between the Contracting government and specific ship pertaining to security is called as",
        options = listOf("PFSO", "cso", "sso", "DOS"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 67,
        text = "SSO of the ship is",
        options = listOf("Accountable to Master", "Designated by Company", "Responsible for ship security", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 68,
        text = "A ship is required to act upon the security levels set by Contracting Governments as set out below",
        options = listOf("monitoring of deck areas and areas surrounding the ship", "supervising the handling of cargo and ships stores", "ensuring that security communication is readily available", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 69,
        text = "what does SSP stands for",
        options = listOf("ship Security Plan", "ship safety plan", "ship security procedure", "ship safety procedure"),
        correctAnswerIndex = 0,
        category = "SET 3"
    ),
    Question(
        id = 70,
        text = "Access Points :",
        options = listOf("Access ladder, gangways, ramps, doors", "mooring lines and anchor chains", "cranes and hoisting gear", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 71,
        text = "Basic equipments used during search ops",
        options = listOf("Flashlights", "Dog leg Mirrors", "PPE", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 72,
        text = "The security drills should test individual elements of the plan such as:",
        options = listOf("unauthorized access or use, including presence of stowaways", "sabotage or vandalism", "hijacking or seizure of the vessel or of persons on board", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 73,
        text = "Plan developed to ensure the application of security measures on board the ship is called",
        options = listOf("Ship security plan", "Contingency plan", "Rigging plan", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 3"
    ),
    Question(
        id = 74,
        text = "Who can also approve SSP on behalf of Administration",
        options = listOf("RSO", "Class", "Charterer", "Owner"),
        correctAnswerIndex = 0,
        category = "SET 3"
    ),
    Question(
        id = 75,
        text = "PFSO, on security related issues - liaise with",
        options = listOf("sso", "cso", "Master", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 76,
        text = "General companionways search areas",
        options = listOf("Ducts", "Railings", "Fire extinguishers and FFA items", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 77,
        text = "Ship monitoring include At security level 1, combination of lighting, watch keepers, security guards or use of security and surveillance equipment",
        options = listOf("Yes", "No", "All of the above", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 3"
    ),
    Question(
        id = 78,
        text = "As per ISPS code, highest level of security is level",
        options = listOf("One", "Two", "Three", "Four"),
        correctAnswerIndex = 2,
        category = "SET 3"
    ),
    Question(
        id = 79,
        text = "Who is responsible for security procedures in a port facility",
        options = listOf("cso", "pfso", "sso", "shipowner"),
        correctAnswerIndex = 1,
        category = "SET 3"
    ),
    Question(
        id = 80,
        text = "Which of these is not vulnerable access point",
        options = listOf("hawse pipe", "gangway", "emery escape from E/R", "master's office door"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 81,
        text = "SSAS internal testing procedure is initiated as explained by",
        options = listOf("Flag state", "Manufacturer instruction", "DPA", "Ship Owner"),
        correctAnswerIndex = 1,
        category = "SET 3"
    ),
    Question(
        id = 82,
        text = "On Board Who will maintain maintenance, provided on board including testing of the ship security alert system.",
        options = listOf("Master", "sso", "SST", "OOW"),
        correctAnswerIndex = 1,
        category = "SET 3"
    ),
    Question(
        id = 83,
        text = "The on-scene security survey should evaluate procedures and operations for:",
        options = listOf("Availability of ship security communication, information,", "controlling the embarkation of unaccompanied baggage", "Availability of ship security equipment", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 84,
        text = "What is CSR",
        options = listOf("Continuous Safety record", "Continuous synopsis record", "Continuous Security record", "Ships Continuous Security record"),
        correctAnswerIndex = 1,
        category = "SET 3"
    ),
    Question(
        id = 85,
        text = "PFSO Duties Include",
        options = listOf("Updating PFSP", "Providing Adequate Training", "Enhancing Security awareness", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 3"
    ),
    Question(
        id = 86,
        text = "Prior to entering a port within the territory of a That ( Foreign ) C G that has set security level 2 or 3, the ship shall acknowledge receipt of this instruction",
        options = listOf("No", "Yes", "CSO to acknowledge", "Own CG will decide"),
        correctAnswerIndex = 1,
        category = "SET 3"
    ),
    Question(
        id = 87,
        text = "Security actives can be reviewed by",
        options = listOf("sso", "cso", "master", "flag state"),
        correctAnswerIndex = 1,
        category = "SET 3"
    ),
    Question(
        id = 88,
        text = "person responsible for supervising cargo operations",
        options = listOf("Pfso", "oow", "sso", "harbour master"),
        correctAnswerIndex = 1,
        category = "SET 3"
    ),
    Question(
        id = 89,
        text = "At security level 3, the ship should comply with the instructions issued",
        options = listOf("Yes", "No", "Only when Master Orders", "only when CSO orders"),
        correctAnswerIndex = 0,
        category = "SET 3"
    ),
    Question(
        id = 90,
        text = "At security level 3, ;",
        options = listOf("maximizing length of time surveillance equipment use", "prepare for slow revolution of the ship's propellers", "1 and 2", "act as per CSO orders"),
        correctAnswerIndex = 0,
        category = "SET 3"
    ),
    Question(
        id = 91,
        text = "Duties and responsibilities of the ship security officer shall include, but are not limited to:",
        options = listOf("proposing modifications to the ship security plan", "reporting all security incidents", "enhancing security awareness and vigilance on board", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 92,
        text = "Which are the other intermodal transportation",
        options = listOf("Rail", "Road", "Air", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 93,
        text = "SSO of the ship is",
        options = listOf("Accountable to Master", "Designated by Company", "Responsible for ship security", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 94,
        text = "Search team and controller shall",
        options = listOf("maintain Communication", "keep safe distance", "recognize suspicious items", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 95,
        text = "Ship monitoring capabilities include",
        options = listOf("use of lighting", "use of watch-keepers, security guards and deck watches including patrols", "automatic intrusion detection devices", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 96,
        text = "All ships crew must have been trained for security assigned duties",
        options = listOf("only deck crew", "all crew", "only officers", "only sso"),
        correctAnswerIndex = 1,
        category = "SET 4"
    ),
    Question(
        id = 97,
        text = "Every seafarer who is designated to perform security duties, including anti piracy and anti armed robbery related activities, shall undergo _______________",
        options = listOf("STSDSD", "CSO", "PFSO", "All the above"),
        correctAnswerIndex = 0,
        category = "SET 4"
    ),
    Question(
        id = 98,
        text = "General cabin search areas",
        options = listOf("Under wash basin", "Inside heater units", "Ventilator ducts", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 99,
        text = "Responsibility of the Contracting Government is to",
        options = listOf("set security levels", "provide guidance for protection from security incidents", "appropriate instructions and shall provide security related information", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 100,
        text = "Security awareness includes and not limited to",
        options = listOf("understanding the security requirements when joining a ship", "participating in ship security exercises when onboard a ship", "A & B", "A or B"),
        correctAnswerIndex = 2,
        category = "SET 4"
    ),
    Question(
        id = 101,
        text = "A citadel shall have",
        options = listOf("Sufficient food and water", "Toilet facility", "Means to communicate outside the ship", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 102,
        text = "Who sets the security level of the port facility",
        options = listOf("Class", "CSO", "Contracting government", "SSO"),
        correctAnswerIndex = 2,
        category = "SET 4"
    ),
    Question(
        id = 103,
        text = "Basic equipments used during search ops",
        options = listOf("Flashlights", "Dog leg Mirrors", "PPE", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 104,
        text = "For how many ships CSO can be appointed",
        options = listOf("one", "two", "for company", "Any of the above"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 105,
        text = "Role of the master is in exercising his professional judgement over Decisions necessary to maintain the security...",
        options = listOf("No", "Yes", "All of the above", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 4"
    ),
    Question(
        id = 106,
        text = "Security Level 3",
        options = listOf("the level at which ships normally operate", "The level applied as long heightened risk of a security incident.", "The level applied for a period of time when there is probable imminent risk of a security incident", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 4"
    ),
    Question(
        id = 107,
        text = "The Term Ship includes",
        options = listOf("Master", "Company", "Flag State", "IMO"),
        correctAnswerIndex = 0,
        category = "SET 4"
    ),
    Question(
        id = 108,
        text = "Who is responsible to carryout ship security assessment",
        options = listOf("SSO", "Master", "Administration", "CSO"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 109,
        text = "Security level 2",
        options = listOf("the level at which ships normally operate", "the level applied as long heightened risk of a security incident", "the level applied for a period of time when there is probable imminent risk of a security incident", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 4"
    ),
    Question(
        id = 110,
        text = "Who will decide when a DoS is required for the ship/port interface or ship to ship activity",
        options = listOf("CG", "IMO", "Company", "Ships Security Plan"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 111,
        text = "the security measures relating to cargo handling should be once on board the ship, cargo should be capable of being _______________",
        options = listOf("yes", "No", "to refuse cargo acceptance", "To check/restrict cargo"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 112,
        text = "SSPs are made on basis of ships",
        options = listOf("size", "type", "owner", "and other factors"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 113,
        text = "BMP - Ship protection measures includes",
        options = listOf("Private maritime security companies", "Privately contracted armed security personnel", "Master's overriding authority", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 114,
        text = "Indication for Concealment of Suspicious Objects are",
        options = listOf("Signs of prying or screwdriver marks", "Partially open doors or cabinets", "Missing locks, screws or bolts on hatches, covers or vents", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 115,
        text = "A plan developed to ensure measures designed to protect the port facility and ships, persons, cargo, cargo transport... the port facility from the risks of a security incident is called _______________",
        options = listOf("Port Facility Security Plan", "Company security Plan", "Ships Security Plan", "Ships Security Manual"),
        correctAnswerIndex = 0,
        category = "SET 4"
    ),
    Question(
        id = 116,
        text = "The records shall be kept in the working language(s) of the ship.",
        options = listOf("Yes", "No", "All of the above", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 4"
    ),
    Question(
        id = 117,
        text = "All the ships in a company must have a single CSO",
        options = listOf("FALSE", "TRUE", "at times", "never"),
        correctAnswerIndex = 0,
        category = "SET 4"
    ),
    Question(
        id = 118,
        text = "Arrange the below statements in the right order A) Some hostages will want to discuss their experiences while others will not. Their reactions are normal and should be respected. B) Hospital, medical and dental treatment should be available. C) On arrival at home should be provided, taking into account the weather upon arrival in the home countries. D) The Company should ensure that payment arrangements. Seafarers may have been deprived of control over their own destiny and lack trust in...",
        options = listOf("D - C - B - A", "A - B - C - D", "C - A - B - D", "D - A - B - C"),
        correctAnswerIndex = 0,
        category = "SET 4"
    ),
    Question(
        id = 119,
        text = "Methods used by pirates and armed robbers for attacks against ships:",
        options = listOf("Anti-ship missiles", "Sea mines", "WBIED attack", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 4"
    ),
    Question(
        id = 120,
        text = "Company security Officer is responsible for",
        options = listOf("One ship", "One type of ship", "As deems fit by the company", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 4"
    ),
    Question(
        id = 121,
        text = "ISSC cease to be valid if",
        options = listOf("Change of Flag", "Change of Operator", "verification audits not completed in time", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 122,
        text = "At sea pirates preferred boarding point is",
        options = listOf("hawse pipe", "ships side", "stbd or port quarter", "bridge wings"),
        correctAnswerIndex = 2,
        category = "SET 5"
    ),
    Question(
        id = 123,
        text = "A ship is required to act upon the security levels set by Contracting Governments as set out below",
        options = listOf("ensuring the performance of all ship security duties", "monitoring restricted areas to ensure that only authorized persons have access", "controlling the embarkation of persons and their effects", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 124,
        text = "what does SSP stands for",
        options = listOf("Ship Security Plan", "Ship safety plan", "Ship security procedure", "Ship safety procedure"),
        correctAnswerIndex = 0,
        category = "SET 5"
    ),
    Question(
        id = 125,
        text = "Company is obligated to provide Master",
        options = listOf("parties responsible for appointing shipboard personnel", "parties responsible for deciding the employment of ship", "contact details of time or voyage charterers", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 126,
        text = "Who is responsible to carryout ship security assessment",
        options = listOf("SSO", "Master", "Administration", "CSO"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 127,
        text = "CSR contains which of following information",
        options = listOf("Name of ships flag state", "Name of the ship", "port of registry of ship", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 128,
        text = "Incident report should have following details",
        options = listOf("Type of Operation", "Date time place", "Reporting Officer", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 129,
        text = "You have the rights to sign off with full repatriation benefits in case you refuse to sail to pirated waters",
        options = listOf("Information available in Contract", "Information available in Article of agreement", "Verbal Information available with agents", "All the above"),
        correctAnswerIndex = 1,
        category = "SET 5"
    ),
    Question(
        id = 130,
        text = "Transfer of goods or persons from ship to Offshore installation is known as",
        options = listOf("Vessel-to-vessel activity", "Vessel-to-port interface", "Vessel-to-facility interface", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 5"
    ),
    Question(
        id = 131,
        text = "The security drills should test individual elements of the plan such as:",
        options = listOf("unauthorized access or use, including presence of stowaways", "sabotage or vandalism", "hijacking or seizure of the vessel or of persons on board", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 132,
        text = "Biggest mental dis order of hostage seafarer",
        options = listOf("hyper vigilance and hyper arousal,", "fear and anxiety,", "helplessness and hopelessness,", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 133,
        text = "Who ensures security equipments are properly operated, tested, calibrated and maintained",
        options = listOf("CSO", "DPA", "SSO", "Class"),
        correctAnswerIndex = 2,
        category = "SET 5"
    ),
    Question(
        id = 134,
        text = "Hiding places aboard a vessel include:",
        options = listOf("Inside rescue boats", "Inside lifeboats", "Inside the engine room", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 135,
        text = "How many levels of security exists",
        options = listOf("two", "one", "three", "five"),
        correctAnswerIndex = 2,
        category = "SET 5"
    ),
    Question(
        id = 136,
        text = "A citadel shall have",
        options = listOf("Sufficient food and water", "Toilet facility", "Means to communicate outside the ship", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 137,
        text = "Upon receiving the Security Alarm - all crew must rush to",
        options = listOf("Cabins", "Citadel", "Muster station", "Bridge"),
        correctAnswerIndex = 1,
        category = "SET 5"
    ),
    Question(
        id = 138,
        text = "Metal detectors uses these technologies:",
        options = listOf("Very low frequency (VLF)", "Pulse induction (PI)", "Beat-frequency oscillation (BFO)", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 139,
        text = "Basic equipments kept prepared for vessel search",
        options = listOf("Flash light", "Screw drivers", "Wrenches", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 140,
        text = "Security incidents actions includes",
        options = listOf("Recognition and detection of weapons", "by explosive devices, arson, sabotage or vandalism;", "dangerous substances and devices", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 141,
        text = "BMP 5 applies only in marked areas",
        options = listOf("International waters", "sometimes", "Identified areas", "In ports"),
        correctAnswerIndex = 2,
        category = "SET 5"
    ),
    Question(
        id = 142,
        text = "Self-protecting measures to detract, deter or delay a piracy attack.",
        options = listOf("Enhanced bridge protection", "Safe muster points", "Citadels", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 5"
    ),
    Question(
        id = 143,
        text = "DoS is signed when",
        options = listOf("ship enters port first time", "ships are in lay up berth", "security level of ship and port is different", "New master takes command"),
        correctAnswerIndex = 2,
        category = "SET 5"
    ),
    Question(
        id = 144,
        text = "The ship security alert system shall be capable of being activated from the navigation bridge",
        options = listOf("No", "Yes", "All of the above", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 5"
    ),
    Question(
        id = 145,
        text = "port security personnel with weapons can be allowed on board",
        options = listOf("master permits", "sso permits", "consult SSP", "never"),
        correctAnswerIndex = 0,
        category = "SET 5"
    ),
    Question(
        id = 146,
        text = "What is 28 SEPTEMBER 2001 UN SECURITY COUNCIL RESOLUTION 1373",
        options = listOf("States to implement Anti terrorism act", "States can wage war against terrorist country", "States can stop ships for inspection", "None of them"),
        correctAnswerIndex = 0,
        category = "SET 5"
    ),
    Question(
        id = 147,
        text = "Politically motivated and is aimed at raising political awareness or achieving political goals",
        options = listOf("Patriotism", "Terrorism", "Smuggling", "Piracy"),
        correctAnswerIndex = 1,
        category = "SET 5"
    ),
    Question(
        id = 148,
        text = "Under ISPS records required of",
        options = listOf("vts reports", "ports of call", "master change", "bunker barge"),
        correctAnswerIndex = 1,
        category = "SET 5"
    ),
    Question(
        id = 149,
        text = "Any new access point noticed if not in SSP ,must be",
        options = listOf("ignored", "hard fenced", "reported to CSO", "reported to port"),
        correctAnswerIndex = 2,
        category = "SET 5"
    ),
    Question(
        id = 150,
        text = "All ships crew must have been trained for security assigned duties:",
        options = listOf("only deck crew", "all crew", "only officers", "only sso"),
        correctAnswerIndex = 1,
        category = "SET 6"
    ),
    Question(
        id = 151,
        text = "General search areas in Galley and mess area:",
        options = listOf("Inside fish or sides of beef in freezers", "Flour bins and dry stores", "Inside and behind cabinets", "all the above"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 152,
        text = "What is full form of SSAS:",
        options = listOf("ship security assessment", "ship security and safety", "ship security alert system", "sister ship alert systems"),
        correctAnswerIndex = 2,
        category = "SET 6"
    ),
    Question(
        id = 153,
        text = "Metal detectors uses these technologies:",
        options = listOf("Very low frequency (VLF)", "Pulse induction (PI)", "Beat-frequency oscillation (BFO)", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 154,
        text = "Threats to maritime transport industry are:",
        options = listOf("Piracy and armed attacks", "Terrorism", "Contraband smuggling", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 155,
        text = "General companionways search areas:",
        options = listOf("Ducts", "Railings", "Fire extinguishers and FFA items", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 156,
        text = "The step by step sweep should start from ----",
        options = listOf("the floor to the waist.", "waist to shoulder height", "shoulder height to the ceiling", "1,2 and 3"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 157,
        text = "The ship security assessment is an essential and integral part of SSP",
        options = listOf("No", "Yes", "All of the above", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 6"
    ),
    Question(
        id = 158,
        text = "The duties and responsibilities of the company security officer shall include, but are not limited to:",
        options = listOf("ensuring that ship security assessments are carried out", "enhancing security awareness and vigilance", "arranging for internal audits and reviews of security activities", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 159,
        text = "PFSO is responsible in terms of PFSP for:",
        options = listOf("Development", "Submission for approval", "Implemented and maintained", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 160,
        text = "A Ship board Security Team shall be formed to respond to any security incident or threat.",
        options = listOf("No", "Yes", "All of the above", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 6"
    ),
    Question(
        id = 161,
        text = "Plan developed to ensure the application of security measures on board the ship is called",
        options = listOf("Ship security plan", "Contingency plan", "Rigging plan", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 6"
    ),
    Question(
        id = 162,
        text = "After the room has been divided horizontally for search it should be divided vertically in to two parts.",
        options = listOf("No", "Yes", "All of the above", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 6"
    ),
    Question(
        id = 163,
        text = "Who is responsible to carryout ship security assessment",
        options = listOf("SSO", "Master", "Administration", "CSO"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 164,
        text = "Which are the other intermodal transportation",
        options = listOf("Rail", "Road", "Air", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 165,
        text = "SSP shall have provision for how many security levels",
        options = listOf("One", "two", "three", "Four"),
        correctAnswerIndex = 2,
        category = "SET 6"
    ),
    Question(
        id = 166,
        text = "Sea conditions that restricts / avoids piracy attack",
        options = listOf("Rough weather", "Moderate weather conditions", "Calm weather", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 6"
    ),
    Question(
        id = 167,
        text = "Aim of security awareness course is",
        options = listOf("Basic knowledge of security reporting procedures", "Basic knowledge of security-related contingency plans", "Basic knowledge of techniques used to circumvent security measures", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 168,
        text = "A person may be designated as the Port Facility Security Officer for one or more port facilities",
        options = listOf("No", "Yes"),
        correctAnswerIndex = 1,
        category = "SET 6"
    ),
    Question(
        id = 169,
        text = "The person on board the ship, designated by the company as responsible for the security of the ship",
        options = listOf("Company security officer", "Ship security officer", "Port facility security officer", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 6"
    ),
    Question(
        id = 170,
        text = "When there is a conflict between Safety and Security of Ship Master Shall se",
        options = listOf("Security", "Safety", "Compromise between both", "as per CSO order"),
        correctAnswerIndex = 1,
        category = "SET 6"
    ),
    Question(
        id = 171,
        text = "A citadel is similar to",
        options = listOf("City center", "jail", "locked place", "fortress"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 172,
        text = "Ensuring drill are carried out is duty of",
        options = listOf("sso", "chief officer", "safety officer", "cso"),
        correctAnswerIndex = 0,
        category = "SET 6"
    ),
    Question(
        id = 173,
        text = "How often are Ship - Shore exercise carried out",
        options = listOf("Once every month", "at least once every 3 months", "Once every calendar year", "Once every 6 months"),
        correctAnswerIndex = 2,
        category = "SET 6"
    ),
    Question(
        id = 174,
        text = "BMP - Ship protection measures includes",
        options = listOf("Enhanced bridge protection", "Safe muster points", "Citadels", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 175,
        text = "Same RSO must prepare and approve SSPs",
        options = listOf("Always", "Flag state approval", "Solas requirement", "Never"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 176,
        text = "What is 28 SEPTEMBER 2001 UN SECURITY COUNCIL RESOLU",
        options = listOf("States to implement Anti terrorism act", "States can wage war against terrorist country", "States can stop ships for inspection", "None of them"),
        correctAnswerIndex = 0,
        category = "SET 6"
    ),
    Question(
        id = 177,
        text = "Those unwilling or unable to establish their identity and/or to confirm the purpose of their visit; when requested to do so should be denied access to the ship",
        options = listOf("YES", "allow with Escort", "SSO to Decide", "Master to decide"),
        correctAnswerIndex = 0,
        category = "SET 6"
    ),
    Question(
        id = 178,
        text = "At security level 3, the ship should comply with the instructions issued by the Authority",
        options = listOf("Yes", "No", "Only when Master Orders", "only when CSO orders"),
        correctAnswerIndex = 0,
        category = "SET 6"
    ),
    Question(
        id = 179,
        text = "Methods used by pirates and armed robbers for attacks against ships",
        options = listOf("Illegal boarding", "Hijack", "military intervention", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 6"
    ),
    Question(
        id = 180,
        text = "The Term Ship includes",
        options = listOf("Master", "Company", "Flag State", "IMO"),
        correctAnswerIndex = 0,
        category = "SET 7"
    ),
    Question(
        id = 181,
        text = "Who ensures security equipments are properly operated, tested, calibrated and maintained",
        options = listOf("CSO", "DPA", "SSO", "Class"),
        correctAnswerIndex = 2,
        category = "SET 7"
    ),
    Question(
        id = 182,
        text = "The default level at which ships, port and offshore facilities normally operate",
        options = listOf("Security level 1", "Security level 2", "Security level 3", "Security level 4"),
        correctAnswerIndex = 0,
        category = "SET 7"
    ),
    Question(
        id = 183,
        text = "Official languages for SSP – If not in this language, additional translation into any one of them is required.",
        options = listOf("English", "French", "Spanish", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 7"
    ),
    Question(
        id = 184,
        text = "Terrorism usually involves _________ by extremist groups seeking to gain political objectives by malicious means.",
        options = listOf("violence", "threat of violence", "A & B", "A or B"),
        correctAnswerIndex = 3,
        category = "SET 7"
    ),
    Question(
        id = 185,
        text = "Upon receiving the Security Alarm – all crew must rush to",
        options = listOf("Cabins", "Citadel", "Muster station", "Bridge"),
        correctAnswerIndex = 2,
        category = "SET 7"
    ),
    Question(
        id = 186,
        text = "Ship security officer responsible for liaison with the",
        options = listOf("Implementation", "Maintenance", "1 and 2", "Neither of them"),
        correctAnswerIndex = 2,
        category = "SET 7"
    ),
    Question(
        id = 187,
        text = "Ship security officer, designated by the",
        options = listOf("Company", "Flag state", "Master", "IMO"),
        correctAnswerIndex = 0,
        category = "SET 7"
    ),
    Question(
        id = 188,
        text = "In Security level 2 – What level of protective security measures maintained as a result of risk incident, which is",
        options = listOf("Heightened", "Specific", "maximum", "Normal"),
        correctAnswerIndex = 0,
        category = "SET 7"
    ),
    Question(
        id = 189,
        text = "Metal detectors can be used for scanning stores or cargo",
        options = listOf("sometimes", "yes", "no", "always"),
        correctAnswerIndex = 2,
        category = "SET 7"
    ),
    Question(
        id = 190,
        text = "Security Level 1",
        options = listOf("The level at which ships normally operate", "The level applied as long heightened risk of a security incident", "The level applied for a period of time when there is probable imminent risk of a security incident", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 7"
    ),
    Question(
        id = 191,
        text = "Metal detectors uses these technologies:",
        options = listOf("Very low frequency (VLF)", "Pulse induction (PI)", "Beat-frequency oscillation (BFO)", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 7"
    ),
    Question(
        id = 192,
        text = "Breach of security can be ignored if",
        options = listOf("never", "minor nature", "corrective action done", "cso decides"),
        correctAnswerIndex = 0,
        category = "SET 7"
    ),
    Question(
        id = 193,
        text = "The contract between the Contracting government and specific ship pertaining to security is called as",
        options = listOf("PFSO", "CSO", "SSO", "DOS"),
        correctAnswerIndex = 3,
        category = "SET 7"
    ),
    Question(
        id = 194,
        text = "Who is responsible for security procedures in a port facility",
        options = listOf("cso", "pfso", "sso", "shipowner"),
        correctAnswerIndex = 1,
        category = "SET 7"
    ),
    Question(
        id = 195,
        text = "The Administration may entrust the review and approval of ship security plans, or of amendments to a previously approved plan",
        options = listOf("Recognized security organization", "Master", "CSO", "SSO"),
        correctAnswerIndex = 0,
        category = "SET 7"
    ),
    Question(
        id = 196,
        text = "Company security officer means the person designated by the",
        options = listOf("Flag State", "IMO", "Company", "Ship"),
        correctAnswerIndex = 2,
        category = "SET 7"
    ),
    Question(
        id = 197,
        text = "Who will decide when a DoS is required for the ship/port interface or ship to ship activity",
        options = listOf("CG", "IMO", "Company", "Ships Security Plan"),
        correctAnswerIndex = 3,
        category = "SET 7"
    ),
    Question(
        id = 198,
        text = "The purpose of restricted areas are to protect",
        options = listOf("sensitive security areas within the ship;", "cargo and ship's stores from tampering", "unauthorized access", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 7"
    ),
    Question(
        id = 199,
        text = "SSAS should be activated only after",
        options = listOf("pirate boarding", "hijacking", "piracy attack", "entering HRA"),
        correctAnswerIndex = 2,
        category = "SET 7"
    ),
    Question(
        id = 200,
        text = "Master shall carry all ------------- Certificates and Document at all times on board",
        options = listOf("Certified copies from Flag state", "photo copies", "Original only", "No documents on board except crew doc"),
        correctAnswerIndex = 2,
        category = "SET 7"
    ),
    Question(
        id = 201,
        text = "Words associated with Security level ____ - limited period of time, probable or imminent",
        options = listOf("One", "Two", "Three", "Four"),
        correctAnswerIndex = 2,
        category = "SET 7"
    ),
    Question(
        id = 202,
        text = "The security measures relating to cargo handling should prevent tampering;",
        options = listOf("Yes", "No", "to refuse cargo acceptance", "To Repack cargo"),
        correctAnswerIndex = 0,
        category = "SET 7"
    ),
    Question(
        id = 203,
        text = "Ensuring drill are carried out is duty of",
        options = listOf("sso", "chief officer", "safety officer", "cso"),
        correctAnswerIndex = 0,
        category = "SET 7"
    ),
    Question(
        id = 204,
        text = "CSO ensures SSA is carried out",
        options = listOf("No", "Yes", "SSO carries out", "None of the three"),
        correctAnswerIndex = 1,
        category = "SET 7"
    ),
    Question(
        id = 205,
        text = "What is 28 SEPTEMBER 2001 UN SECURITY COUNCIL RESOLUTION 1373",
        options = listOf("States to implement Anti terrorism act", "States can wage war against terrorist country", "States can stop ships for inspection", "None of them"),
        correctAnswerIndex = 0,
        category = "SET 7"
    ),
    Question(
        id = 206,
        text = "IMO guidance on preventing and suppressing acts of piracy and armed robbery is known as",
        options = listOf("1988 - SUA convention", "1986 - MSC / Circ 443 To prevent Unlawful acts", "1996 : MSC/CIRC.754 \"PASSENGER FERRY SECURITY\"", "none of them"),
        correctAnswerIndex = 3,
        category = "SET 7"
    ),
    Question(
        id = 207,
        text = "What does SSAS stands for",
        options = listOf("Ship safety activation system", "Ship security alert system", "Ship security activation system", "Ship safety Alert system"),
        correctAnswerIndex = 1,
        category = "SET 7"
    ),
    Question(
        id = 208,
        text = "Additional areas can be included in DOS",
        options = listOf("no", "yes", "if CSO permits", "if port permits"),
        correctAnswerIndex = 1,
        category = "SET 7"
    ),
    Question(
        id = 209,
        text = "Company security officer is responsible for",
        options = listOf("One ship", "One type of ship", "As deems fit by the company", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 7"
    ),
    Question(
        id = 210,
        text = "Upon receiving the Security Alarm - all crew must rush to",
        options = listOf("Cabins", "Citadel", "Muster station", "Bridge"),
        correctAnswerIndex = 2,
        category = "SET 8"
    ),
    Question(
        id = 211,
        text = "Incident report should have following details",
        options = listOf("Type of Operation", "Date time place", "Reporting Officer", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 212,
        text = "All ships crew must have been trained for security assigned duties",
        options = listOf("only deck crew", "all crew", "only officers", "only sso"),
        correctAnswerIndex = 1,
        category = "SET 8"
    ),
    Question(
        id = 213,
        text = "In ports, entry restriction apply to gangway alone",
        options = listOf("correct", "no restriction", "all vulnerable points", "port regulations"),
        correctAnswerIndex = 2,
        category = "SET 8"
    ),
    Question(
        id = 214,
        text = "SSO is responsible for",
        options = listOf("His Company", "His Fleet", "His ship", "All the above"),
        correctAnswerIndex = 2,
        category = "SET 8"
    ),
    Question(
        id = 215,
        text = "Vessel Personnel with Specific Security Duties shall practice including inspection, control and monitoring",
        options = listOf("Alarms", "Lighting", "Access control", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 216,
        text = "Disadvantages in working for bad ship owner / ship manager",
        options = listOf("Unsafe or unseaworthy ships.", "Unhealthy or inadequate Food", "Not obliged to many rules and regulations", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 217,
        text = "What does PFSO stands for",
        options = listOf("Port facility security office", "Port facility safety officer", "Port facility security officer", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 8"
    ),
    Question(
        id = 218,
        text = "While underway, ships should use the maximum lighting available consistent with safe navigation",
        options = listOf("Yes", "No", "All of the above", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 8"
    ),
    Question(
        id = 219,
        text = "CSR contains which of following information",
        options = listOf("Name of ships flag state", "Name of the ship", "port of registry of ship", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 220,
        text = "Basic equipments kept prepared for vessel search",
        options = listOf("Flash light", "Screw drivers", "Wrenches", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 221,
        text = "ISPS stand for",
        options = listOf("Indian Ship and Port Facility Security", "International Shore and Port Facility Security", "Indian Sea and Port Facility Security", "International Ship and Port Facility Security"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 222,
        text = "Breach of security can be ignored if",
        options = listOf("never", "minor nature", "corrective action done", "cso decides"),
        correctAnswerIndex = 0,
        category = "SET 8"
    ),
    Question(
        id = 223,
        text = "Access to the ship should include",
        options = listOf("access ladders;", "access gangways", "access ramps;", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 224,
        text = "CSO, on security related issues - liaise with",
        options = listOf("SSO", "Master", "PFSO", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 225,
        text = "Port Facility Security Officer shall be designated for each port facility by",
        options = listOf("the Port", "by IMO", "By CG", "by IPA"),
        correctAnswerIndex = 0,
        category = "SET 8"
    ),
    Question(
        id = 226,
        text = "General search areas in Toilets and showers",
        options = listOf("Behind and under sinks", "Behind toilets", "In ventilation ducts and heaters", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 227,
        text = "Prior entering area of risk",
        options = listOf("Check vessel lighting / illumination", "Use Physical Barriers if Available", "Keep addition look out", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 228,
        text = "SSO, on security related issues - liaise with",
        options = listOf("CSO", "Master", "PFSO", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 229,
        text = "RO undertakes these aspects of SSP",
        options = listOf("Review", "Approval", "amendments", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 230,
        text = "The expected technician for radar has 2 people with a large box, is this a security threat?",
        options = listOf("yes", "no", "maybe", "inform master"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 231,
        text = "SSAS Stands for",
        options = listOf("Ship safety alert system", "Ship security alert system", "Ship safety alert call system", "A and B"),
        correctAnswerIndex = 1,
        category = "SET 8"
    ),
    Question(
        id = 232,
        text = "Contingency plans require for:",
        options = listOf("damage to, the ship or of a port facility,", "unauthorized access or use, including presence of stowaways;", "smuggling weapons or equipment, including weapons of mass destruction;", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 233,
        text = "Ships Vulnerability includes",
        options = listOf("Size and Speed", "Freeboard", "Sea State", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 234,
        text = "What is the meaning of Citadel",
        options = listOf("citadel is a method in ships to protect the ship's crew against maritime piracy", "a citadel refers to a room where the crew of the ship can hide in case there is a pirate attack on the ship", "pre-planned area in the ship, in the event of imminent boarding by pirates, all crew to seek protection", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 235,
        text = "pirate attacks are done by persons who are",
        options = listOf("Suicidal", "refugees", "unemployed", "political"),
        correctAnswerIndex = 2,
        category = "SET 8"
    ),
    Question(
        id = 236,
        text = "A ship will request DoS, when a ship has a higher security level than the port facility, or another ship for reasons specific to that ship,",
        options = listOf("No", "Yes", "on flag state orders only", "All of the above"),
        correctAnswerIndex = 1,
        category = "SET 8"
    ),
    Question(
        id = 237,
        text = "Shipping Company loops interlock between ____________ & ____________ to keep the holistic mechanism of Security intact",
        options = listOf("PFSO–CSO–SSO", "Flag state Administration–Master–SSO", "PFSO–MIP–PSPSO", "Master–SSO–CSO"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 238,
        text = "Person involved in search job shall",
        options = listOf("Do Racial profiling", "Recognise suspicious patterns", "Recognise suspicious behaviors", "B & C"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 239,
        text = "Thorough frisking of visitors is done",
        options = listOf("suspicions characters", "security level 3", "any security level", "follow SSP"),
        correctAnswerIndex = 3,
        category = "SET 8"
    ),
    Question(
        id = 240,
        text = "In Security level 2 – What level of protective security measures are maintained as a result of a risk incident, which is ....................",
        options = listOf("Heightened", "Specific", "Maximum", "Normal"),
        correctAnswerIndex = 0,
        category = "SET 9"
    ),
    Question(
        id = 241,
        text = "Smuggling is often done on board through",
        options = listOf("Cargo space, stores", "personal body, luggages", "electronic equipments", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 242,
        text = "At sea pirates preferred boarding point is",
        options = listOf("hawse pipe", "ships side", "stbd or port quarter", "bridge wings"),
        correctAnswerIndex = 2,
        category = "SET 9"
    ),
    Question(
        id = 243,
        text = "Thing to do before signing the agreement",
        options = listOf("Never agree for a telephonic job agreement", "do not commit unless you have secured all necessary information", "Never join without undergoing a proper medical examination", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 244,
        text = "General cabin search areas",
        options = listOf("Under wash basin", "Inside heater units", "Ventilator ducts", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 245,
        text = "Breach of security can be ignored if",
        options = listOf("never", "minor nature", "corrective action done", "cso decides"),
        correctAnswerIndex = 0,
        category = "SET 9"
    ),
    Question(
        id = 246,
        text = "Access Points :",
        options = listOf("Access ladder, gangways, ramps, doors", "mooring lines and anchor chains", "cranes and hoisting gear", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 247,
        text = "SSO the duties and responsibilities include reporting all security incidents",
        options = listOf("to IMO", "to Flag State", "to CSO", "1 and 2"),
        correctAnswerIndex = 2,
        category = "SET 9"
    ),
    Question(
        id = 248,
        text = "Person responsible Ship security assessment",
        options = listOf("SSO", "Master", "PFSO", "CSO"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 249,
        text = "SSPs must be displayed",
        options = listOf("bridge", "mess room", "ccr", "no where"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 250,
        text = "ISPS stand for",
        options = listOf("Indian Ship and Port Facility Security", "International Shore and Port Facility Security", "Indian Sea and Port Facility Security", "International Ship and Port Facility Security"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 251,
        text = "Who proposes modification to the SSP",
        options = listOf("Company", "sso", "Administration", "CSO"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 252,
        text = "Who coordinates between SSO and PFSO",
        options = listOf("Company", "CSO", "Class", "Administration"),
        correctAnswerIndex = 1,
        category = "SET 9"
    ),
    Question(
        id = 253,
        text = "Regular security inspections shall be carry out by --------------",
        options = listOf("CSO", "sso", "SDSD personnel", "PFSO"),
        correctAnswerIndex = 1,
        category = "SET 9"
    ),
    Question(
        id = 254,
        text = "Where do you find identification of SSO",
        options = listOf("ISPS code", "SOLAS", "SSP", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 9"
    ),
    Question(
        id = 255,
        text = "Metal detectors uses those technologies:",
        options = listOf("Very low frequency (VLF)", "Pulse induction (PI)", "Beat-frequency oscillation (BFO)", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 256,
        text = "Access to the ship should include",
        options = listOf("access ladders;", "access gangways", "access ramps;", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 257,
        text = "ISPS cert is required SOLAS under which chapter",
        options = listOf("chapter I", "chapter XI", "chapter5", "chapter19"),
        correctAnswerIndex = 1,
        category = "SET 9"
    ),
    Question(
        id = 258,
        text = "SSP deals with for all three levels",
        options = listOf("handling of cargo;", "delivery of ship's stores;", "handling unaccompanied baggage", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 259,
        text = "The SSA shall address",
        options = listOf("Particulars of the ship", "Its Crew & cargo", "Locations of operation", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 260,
        text = "Systematic vessel search shall be conducted as per",
        options = listOf("Cargo plan", "Fire plan", "Search plan", "All the above"),
        correctAnswerIndex = 2,
        category = "SET 9"
    ),
    Question(
        id = 261,
        text = "The on-scene security survey should divide the survey in to",
        options = listOf("Physical Security", "Structural Integrity", "Procedural Policies", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 262,
        text = "How many security levels defined in ISPS Code",
        options = listOf("One", "Two", "Three", "Four"),
        correctAnswerIndex = 2,
        category = "SET 9"
    ),
    Question(
        id = 263,
        text = "PFSO Duties include",
        options = listOf("Updating PFSP", "Providing Adequate Training", "Enhancing Security awareness", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 9"
    ),
    Question(
        id = 264,
        text = "Who is responsible for periodic recalibration of security eqpt",
        options = listOf("owner", "cso", "class or RO", "sso"),
        correctAnswerIndex = 0,
        category = "SET 9"
    ),
    Question(
        id = 265,
        text = "DOS is required if double banked ships have different levels of security",
        options = listOf("No", "yes", "only if security level 2/3 of any ship", "no, if belongs to port"),
        correctAnswerIndex = 1,
        category = "SET 9"
    ),
    Question(
        id = 266,
        text = "Plan developed to ensure the application of measures on board the ship designed to protect the persons, cargo and ship",
        options = listOf("Ship security plan", "Port facility security plan", "Contingency plan", "All the above"),
        correctAnswerIndex = 0,
        category = "SET 9"
    ),
    Question(
        id = 267,
        text = "Restricted areas in Security Level 3 requires",
        options = listOf("searching of restricted areas as part of a search of the ship", "do not allow any one in Restricted area", "1 and 2", "none of them"),
        correctAnswerIndex = 2,
        category = "SET 9"
    ),
    Question(
        id = 268,
        text = "Equipment good for detecting weapons made of metal, plastic, ceramics etc.",
        options = listOf("X-Ray screening", "Radars in low range", "Walk through detectors", "Screening containers"),
        correctAnswerIndex = 0,
        category = "SET 9"
    ),
    Question(
        id = 269,
        text = "Security actives can be reviewed by",
        options = listOf("sso", "cso", "master", "flag state"),
        correctAnswerIndex = 1,
        category = "SET 9"
    ),
    Question(
        id = 270,
        text = "The duties and responsibilities of the Port Facility Security Officer shall include, but are not limited to:",
        options = listOf("Co-ordination with security services, as appropriate", "Ensuring that security equipment is properly operated, tested, calibrated and maintained", "Enhancing security awareness and vigilance of the port facility personnel", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 271,
        text = "Metal detectors use these technologies:",
        options = listOf("Very low frequency (VLF)", "Pulse induction (PI)", "Beat frequency oscillation (BFO)", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 272,
        text = "Who is responsible to carry out Ship Security Assessment?",
        options = listOf("SSO", "CSO", "Administration", "PFSO"),
        correctAnswerIndex = 1,
        category = "SET 10"
    ),
    Question(
        id = 273,
        text = "Following can be considered as a suspicious behavior",
        options = listOf("Unknown person loitering", "Unknown person attempting to gain access to ship", "Unknown bags with personnel in close proximity", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 274,
        text = "Where do you find identification of SSO?",
        options = listOf("SSA", "SOPEP", "ISPS Code", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 10"
    ),
    Question(
        id = 275,
        text = "Who is responsible to provide security training to shipboard personnel?",
        options = listOf("CSO", "SSO", "Administration", "DPA"),
        correctAnswerIndex = 0,
        category = "SET 10"
    ),
    Question(
        id = 276,
        text = "How many levels of security are there?",
        options = listOf("3", "2", "1", "Nil"),
        correctAnswerIndex = 0,
        category = "SET 10"
    ),
    Question(
        id = 277,
        text = "Security personnel shall ensure the ready availability of",
        options = listOf("Security information", "Security equipments", "Security documentation", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 278,
        text = "Port Facility Security Officer is responsible for",
        options = listOf("One port", "One country", "One state", "One pier"),
        correctAnswerIndex = 0,
        category = "SET 10"
    ),
    Question(
        id = 279,
        text = "List of security equipment and systems",
        options = listOf("CCTV Television", "Burglar alarms", "Security barriers", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 280,
        text = "Security of the Port is responsibility of",
        options = listOf("Ships agents", "Customs", "Terminal managers", "PFSO"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 281,
        text = "Who carries out review of SSP?",
        options = listOf("CSO", "PSA", "DPA", "Class"),
        correctAnswerIndex = 0,
        category = "SET 10"
    ),
    Question(
        id = 282,
        text = "A ship is required to act upon the security levels set by Contracting Governments as set out below:",
        options = listOf("Ensuring the performance of all ship security duties", "Monitoring restricted areas to ensure that only authorized persons have access", "Supervising the embarkation of persons and their effects", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 283,
        text = "On scene security survey shall consist of",
        options = listOf("Identification of existing security measures", "Identification of key shipboard operations", "Identification of possible threats and likelihood of occurrence", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 284,
        text = "SSO of the ship is",
        options = listOf("Designated by Master", "Designated by Company", "Responsible for ship security", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 285,
        text = "Correct companionways, search areas",
        options = listOf("Hatch covers", "Railings", "Both hatch covers and railings", "All the above"),
        correctAnswerIndex = 2,
        category = "SET 10"
    ),
    Question(
        id = 286,
        text = "The Ship Security Plan shall be protected from",
        options = listOf("Unauthorized access", "Disclosure", "Tampering", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 287,
        text = "Vessel security level 1, stevedores entry in restricted area",
        options = listOf("No", "After body check", "With permission", "Permitted"),
        correctAnswerIndex = 2,
        category = "SET 10"
    ),
    Question(
        id = 288,
        text = "Who is responsible for security procedures in Port Facility?",
        options = listOf("SSO", "PFSO", "Ship owner", "Master"),
        correctAnswerIndex = 1,
        category = "SET 10"
    ),
    Question(
        id = 289,
        text = "The types of security zones that may be employed are",
        options = listOf("Shoreboard Security Zones", "Offshore Security Zones", "Shipboard Security Zones", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 290,
        text = "Vessel Security Plan is prepared by",
        options = listOf("Master", "CSO", "SSO", "IMO"),
        correctAnswerIndex = 1,
        category = "SET 10"
    ),
    Question(
        id = 291,
        text = "Self-protective measures to detect, deter or delay a piracy attack",
        options = listOf("Control of access to accommodation", "Security circuit television", "Lighting", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 292,
        text = "CSO Duties: ensuring that any alternative or equivalent arrangements approved for a particular ship or group of ships are",
        options = listOf("Monitored", "Implemented and maintained", "Used only for training", "None of them"),
        correctAnswerIndex = 1,
        category = "SET 10"
    ),
    Question(
        id = 293,
        text = "Ship should comply as per SSP security level requirement when set",
        options = listOf("No", "Yes", "As per company orders", "As per PFSO orders"),
        correctAnswerIndex = 1,
        category = "SET 10"
    ),
    Question(
        id = 294,
        text = "Somali pirates usually",
        options = listOf("Hijack crew for ransom", "Hijack ship for ransom", "Hijack for illegal activity", "1 and 2"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 295,
        text = "Night vision binoculars can be used",
        options = listOf("During night", "Day time", "Either only", "Patrol task only"),
        correctAnswerIndex = 0,
        category = "SET 10"
    ),
    Question(
        id = 296,
        text = "Whenever Security Level 2 or 3 is set by any Contracting Government, the ship shall acknowledge receipt of the instructions on the ______.",
        options = listOf("No", "Master", "CSO to acknowledge", "All of them"),
        correctAnswerIndex = 2,
        category = "SET 10"
    ),
    Question(
        id = 297,
        text = "The records shall be kept in the working language(s) of the ship.",
        options = listOf("Yes", "No", "All of the above", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 10"
    ),
    Question(
        id = 298,
        text = "At Security Level 3, the ship should comply with the instructions issued by the Authority.",
        options = listOf("Yes", "No", "Only when Master orders", "Only when CSO orders"),
        correctAnswerIndex = 0,
        category = "SET 10"
    ),
    Question(
        id = 299,
        text = "Soft targets for pirate attack",
        options = listOf("Tankers", "Loaded tankers", "Passenger ships", "Slow ships"),
        correctAnswerIndex = 3,
        category = "SET 10"
    ),
    Question(
        id = 300,
        text = "Which of them is not part of Ship security equipment",
        options = listOf("Explosive detectors", "Baggage screening equipment", "General alarm", "Echo sounder"),
        correctAnswerIndex = 3,
        category = "SET 11"
    ),
    Question(
        id = 301,
        text = "The Administration may entrust the review and approval or of amendments to a previously approved plan",
        options = listOf("Recognized security organization", "Master", "CSO", "SSO"),
        correctAnswerIndex = 0,
        category = "SET 11"
    ),
    Question(
        id = 302,
        text = "General companionways search areas",
        options = listOf("Ducts", "Railings", "Fire extinguishers and FFA items", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 11"
    ),
    Question(
        id = 303,
        text = "Company is obligated to provide Master",
        options = listOf("parties responsible for appointing shipboard personnel", "parties responsible for deciding the employment of ship", "contact details of time or voyage charterers", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 11"
    ),
    Question(
        id = 304,
        text = "Sensitive security- related information should",
        options = listOf("Not shared with third person", "Shared with all person", "Be leaked", "Communicated to third person"),
        correctAnswerIndex = 0,
        category = "SET 11"
    ),
    Question(
        id = 305,
        text = "Biggest mental dis order of hostage seafarer",
        options = listOf("hyper vigilance and hyper arousal,", "fear and anxiety,", "helplessness and hopelessness,", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 11"
    ),
    Question(
        id = 306,
        text = "What is included in the SSP",
        options = listOf("Identification of restricted areas", "Security duties of shipboard personnel", "procedure for evacuation", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 11"
    ),
    Question(
        id = 307,
        text = "SSP shall have provision for how many security levels",
        options = listOf("One", "two", "three", "Four"),
        correctAnswerIndex = 2,
        category = "SET 11"
    ),
    Question(
        id = 308,
        text = "In the absence of CSO, who takes over his responsibility",
        options = listOf("DCSO", "DPA", "Master", "SSO"),
        correctAnswerIndex = 0,
        category = "SET 11"
    ),
    Question(
        id = 309,
        text = "Seafarers have right to shore leave",
        options = listOf("sometimes", "yes", "if port agrees", "depending port stay"),
        correctAnswerIndex = 1,
        category = "SET 11"
    ),
    Question(
        id = 310,
        text = "CSO ensures a ship security plan is developed, submitted for",
        options = listOf("No", "Yes", "SSO carries out", "None of the three"),
        correctAnswerIndex = 1,
        category = "SET 11"
    ),
    Question(
        id = 311,
        text = "The DoS Form shall be completed by on board by",
        options = listOf("The SSO", "The Master", "1 or 2", "oow"),
        correctAnswerIndex = 2,
        category = "SET 11"
    ),
    Question(
        id = 312,
        text = "SSO is appointed by",
        options = listOf("master", "company", "flag state", "CSO"),
        correctAnswerIndex = 1,
        category = "SET 11"
    ),
    Question(
        id = 313,
        text = "One of the factor for Risk Assesment is location of ship",
        options = listOf("TRUE.", "At sea", "only in port", "FALSE."),
        correctAnswerIndex = 0,
        category = "SET 11"
    ),
    Question(
        id = 314,
        text = "PSC inspection may cover isps compliance",
        options = listOf("no", "yes", "at security level 2&3", "partly"),
        correctAnswerIndex = 1,
        category = "SET 11"
    ),
    Question(
        id = 315,
        text = "Who keeps the original copy of CSR",
        options = listOf("Owner", "Class", "Vessel", "Charterer"),
        correctAnswerIndex = 2,
        category = "SET 11"
    ),
    Question(
        id = 316,
        text = "Those unwilling or unable to establish their identity and/or to purpose of their visit when requested to do so should be denied a",
        options = listOf("YES", "Allow with Escort", "SSO to Decide", "Master to decide"),
        correctAnswerIndex = 0,
        category = "SET 11"
    ),
    Question(
        id = 317,
        text = "Effective method to check Containers with chemical, biologi nuclear cargo",
        options = listOf("Screening containers", "Radars in low range", "Walk through detectors", "X-Ray screening"),
        correctAnswerIndex = 3,
        category = "SET 11"
    ),
    Question(
        id = 318,
        text = "Threats to the maritime transportation industry are",
        options = listOf("piracy and armed robbery", "Geo-political War", "terrorism", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 11"
    ),
    Question(
        id = 319,
        text = "CSR contains which of following information",
        options = listOf("Ship's identification number", "Date of ships registry", "Name registered owners", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 320,
        text = "As per ISPS code, highest level of security is level",
        options = listOf("One", "Two", "Three", "Four"),
        correctAnswerIndex = 2,
        category = "SET 12"
    ),
    Question(
        id = 321,
        text = "The purpose of restricted areas are to protect passengers, ship's personnel, agencies",
        options = listOf("Yes", "No", "All of the above", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 12"
    ),
    Question(
        id = 322,
        text = "What are the interfaces between ships and other modes",
        options = listOf("Port Terminals", "Railway Station", "Airport", "none of them"),
        correctAnswerIndex = 0,
        category = "SET 12"
    ),
    Question(
        id = 323,
        text = "Identification of potential security threats",
        options = listOf("Unauthorised persons observing security reaction drills or procedures", "Drop off of a suspicious package", "Unknown person photographing facilities", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 324,
        text = "Incident report should have following details",
        options = listOf("Description of incident", "number of people involved", "Local authority", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 325,
        text = "Ship security officer is available on board the ship, accountable to the",
        options = listOf("CSO only", "PFSO only", "1 and 2", "Neither of them"),
        correctAnswerIndex = 0,
        category = "SET 12"
    ),
    Question(
        id = 326,
        text = "List of Security equipment typically include",
        options = listOf("Closed circuit television", "Burglar alarm", "Metal detectors", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 327,
        text = "Metal detectors uses these technologies",
        options = listOf("Very low frequency (VLF)", "Pulse induction (PI)", "Beat-frequency oscillator (BFO)", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 328,
        text = "SSO has duties and responsibilities include reporting to the CSO",
        options = listOf("any security deficiencies", "non-conformities identified during internal audits", "any deficiencies identified in security inspections", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 329,
        text = "Each ship must have a SSO",
        options = listOf("No", "Yes", "Group of Ships", "For Company one SSO"),
        correctAnswerIndex = 1,
        category = "SET 12"
    ),
    Question(
        id = 330,
        text = "Who ensures security equipments are properly operated, tested, calibrated and maintained",
        options = listOf("CSO", "DPA", "SSO", "Class"),
        correctAnswerIndex = 2,
        category = "SET 12"
    ),
    Question(
        id = 331,
        text = "Vessel security level 1, should no entry in restricted area",
        options = listOf("denied", "after body check", "master permission", "permitted"),
        correctAnswerIndex = 0,
        category = "SET 12"
    ),
    Question(
        id = 332,
        text = "What is included in the SSP",
        options = listOf("Identification of restricted areas", "Security duties of shipboard personnel", "Procedure for evacuation", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 333,
        text = "General search areas in Engine room",
        options = listOf("Under floor plates", "Cofferdams, machinery pedestals, bilges", "Escape ladders and ascending area", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 334,
        text = "ISSC cease to be valid if",
        options = listOf("Change of Flag", "Change of Operator", "verification audits not completed in time", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 335,
        text = "Who is responsible to carryout ship security assessment",
        options = listOf("SSO", "Master", "Administration", "CSO"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 336,
        text = "Company is obligated to provide Master",
        options = listOf("parties responsible for appointing shipboard personnel", "parties responsible for deciding the employment of ship", "contact details of time or voyage charterers", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 337,
        text = "Company security officer means the person designated by the",
        options = listOf("Flag State", "IMO", "Company", "Ship"),
        correctAnswerIndex = 2,
        category = "SET 12"
    ),
    Question(
        id = 338,
        text = "Who has the responsibility to designates SSO for a ship",
        options = listOf("Administration", "Class", "Company", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 12"
    ),
    Question(
        id = 339,
        text = "Who decides the security levels on board?",
        options = listOf("Flag state Administration", "S.S.O", "P.F.S.O", "Master"),
        correctAnswerIndex = 0,
        category = "SET 12"
    ),
    Question(
        id = 340,
        text = "What does AIS stands for",
        options = listOf("Automatic identification system", "Automatic integrated system", "Automatic identification sensor", "Automatic integrated sensor"),
        correctAnswerIndex = 0,
        category = "SET 12"
    ),
    Question(
        id = 341,
        text = "Indication for Concealment of Dangerous Objects are",
        options = listOf("Signs of prying or scratching items", "Partially open doors or cabinets", "Missing locks, screws or bolts on hatches, Covers or vents", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 342,
        text = "SSP need review if after approval by Flag state",
        options = listOf("never", "ordered by psc", "yes", "change of crew"),
        correctAnswerIndex = 2,
        category = "SET 12"
    ),
    Question(
        id = 343,
        text = "At Security level 2",
        options = listOf("assignment of additional personnel as security lookouts", "ensure coordination with water-side boat patrols,", "Only when Master Orders", "1 and 2"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 344,
        text = "All the ships in a company must have a single CSO",
        options = listOf("FALSE", "TRUE", "at times", "never"),
        correctAnswerIndex = 0,
        category = "SET 12"
    ),
    Question(
        id = 345,
        text = "When a ship changes owner, what happens to the old CSR",
        options = listOf("Taken by the old Owner", "submitted to the Flag", "Submitted to the Class", "Retained on board"),
        correctAnswerIndex = 3,
        category = "SET 12"
    ),
    Question(
        id = 346,
        text = "Practical needs of seafarers arriving in their own country A) Full r freely through immigration and customs with ease and without delay members D) Company update on payments and introduction to supp",
        options = listOf("A-B-C-D", "B-A-D-A", "D-C-B-A", "D-A-B-C"),
        correctAnswerIndex = 0,
        category = "SET 12"
    ),
    Question(
        id = 347,
        text = "At security level 2, the additional measures to Security level Plan 1 out in Level 1.",
        options = listOf("No", "YES", "Only level 2 activity", "CSO will advise"),
        correctAnswerIndex = 1,
        category = "SET 12"
    ),
    Question(
        id = 348,
        text = "Politically motivated and is aimed at raising political awareness or achi",
        options = listOf("Patriotism", "Terrorism", "Smuggling", "Piracy"),
        correctAnswerIndex = 1,
        category = "SET 12"
    ),
    Question(
        id = 349,
        text = "Each ship will have a SSO.",
        options = listOf("No", "YES", "Group of Ships", "For Company one SSO"),
        correctAnswerIndex = 1,
        category = "SET 13"
    ),
    Question(
        id = 350,
        text = "Who ensures security equipment are properly operated, tested, calibrated and maintained?",
        options = listOf("CSO", "DPA", "SSO", "Class"),
        correctAnswerIndex = 2,
        category = "SET 13"
    ),
    Question(
        id = 351,
        text = "Which of them is not part of Ship security equipment?",
        options = listOf("Gyro compass", "AIS", "SSAS", "Locks"),
        correctAnswerIndex = 0,
        category = "SET 13"
    ),
    Question(
        id = 352,
        text = "PFSO, on security related issues, liaises with:",
        options = listOf("SSO", "CSO", "Master", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 13"
    ),
    Question(
        id = 353,
        text = "SSPs must be displayed:",
        options = listOf("Bridge", "Mess room", "CCR", "Nowhere"),
        correctAnswerIndex = 3,
        category = "SET 13"
    ),
    Question(
        id = 354,
        text = "In Security Level 2 – What level of protective security measures are maintained as a result of risk incident?",
        options = listOf("Heightened", "Specific", "Maximum", "Normal"),
        correctAnswerIndex = 0,
        category = "SET 13"
    ),
    Question(
        id = 355,
        text = "For how many ships can a CSO be appointed?",
        options = listOf("One", "Two", "For company", "Any of the above"),
        correctAnswerIndex = 3,
        category = "SET 13"
    ),
    Question(
        id = 356,
        text = "How many levels of security are there?",
        options = listOf("3", "2", "4", "Nil"),
        correctAnswerIndex = 0,
        category = "SET 13"
    ),
    Question(
        id = 357,
        text = "Port Facility Security Officer is responsible for:",
        options = listOf("One ship", "One country", "One port", "One pier"),
        correctAnswerIndex = 2,
        category = "SET 13"
    ),
    Question(
        id = 358,
        text = "Incident report should have following details:",
        options = listOf("Name of Ship", "Flag", "Lat and Long", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 13"
    ),
    Question(
        id = 359,
        text = "SSO can amend the SSP whenever he wants.",
        options = listOf("No", "Yes", "IMO Permission required", "CSO Permission required"),
        correctAnswerIndex = 0,
        category = "SET 13"
    ),
    Question(
        id = 360,
        text = "Who is responsible to carry out Ship Security Assessment?",
        options = listOf("SSO", "Master", "Administration", "CSO"),
        correctAnswerIndex = 3,
        category = "SET 13"
    ),
    Question(
        id = 361,
        text = "General search areas in Engine Room:",
        options = listOf("Equipment boxes, emergency steering rooms, storage spaces", "Inside and behind cabinets", "Fire extinguishers and FFA items", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 13"
    ),
    Question(
        id = 362,
        text = "CSR contains which of the following information?",
        options = listOf("Name of ship's Flag State", "Name of the ship", "Port of Registry of ship", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 13"
    ),
    Question(
        id = 363,
        text = "HRA stands for:",
        options = listOf("High Risk Areas", "Heavy Arms", "Hold Risk Assessment", "Ready and Armed"),
        correctAnswerIndex = 0,
        category = "SET 13"
    ),
    Question(
        id = 364,
        text = "Ship monitoring capabilities include:",
        options = listOf("Use of lighting", "Use of watch-keepers, security guards and deck watches including patrols", "Automatic intrusion detection devices", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 13"
    ),
    Question(
        id = 365,
        text = "Transfer of goods or persons from ship to Port or Anchorage is known as:",
        options = listOf("Vessel-to-vessel activity", "Vessel-to-port interface", "Vessel-to-facility interface", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 13"
    ),
    Question(
        id = 366,
        text = "Security Level 1:",
        options = listOf("The level at which ships normally operate", "The level applied as long as heightened risk of a security incident.", "The level applied for a period of time when there is probable or imminent risk of a security incident.", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 13"
    ),
    Question(
        id = 367,
        text = "Torches need to be carried when searching:",
        options = listOf("Only night time", "Only daytime", "Day and night", "If required"),
        correctAnswerIndex = 2,
        category = "SET 13"
    ),
    Question(
        id = 368,
        text = "As per ISPS Code, highest level of security is Level:",
        options = listOf("One", "Two", "Three", "Four"),
        correctAnswerIndex = 2,
        category = "SET 13"
    ),
    Question(
        id = 369,
        text = "What are the anti-piracy measures that can be adopted to make the ship less vulnerable to pirates boarding it?",
        options = listOf("Check Ship's Freeboard", "Check Fire Pumps and Engines", "Keep Non-lethal Weapons Ready", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 13"
    ),
    Question(
        id = 370,
        text = "In case of any changes in the required entries in CSR how is it carried out?",
        options = listOf("Master amends it onboard", "Owner makes necessary changes", "Administration issues new CSR with required changes", "Class makes necessary changes"),
        correctAnswerIndex = 2,
        category = "SET 13"
    ),
    Question(
        id = 371,
        text = "A Ship is required to act upon the security levels set by Flag State.",
        options = listOf("YES", "No", "CSO to Confirm", "Master to Decide"),
        correctAnswerIndex = 0,
        category = "SET 13"
    ),
    Question(
        id = 372,
        text = "Pirates and armed robbers hijacking or seizure of the ship or of person on board. Action to be taken:",
        options = listOf("Broadcast a distress message", "Initiate SSAS", "Record events / ship's monitoring systems", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 13"
    ),
    Question(
        id = 373,
        text = "Master shall carry all __________ Certificates and Documents at all times on board.",
        options = listOf("Certified copies from Flag State", "Photocopies", "Original only", "No documents on board except crew documents"),
        correctAnswerIndex = 2,
        category = "SET 13"
    ),
    Question(
        id = 374,
        text = "What is 28 September 2001 UN Security Council Resolution 1373?",
        options = listOf("States to implement Anti-terrorism Act", "States can wage war against terrorist country", "States can stop ships for inspection", "None of them"),
        correctAnswerIndex = 0,
        category = "SET 13"
    ),
    Question(
        id = 375,
        text = "Same RSO must prepare and approve SSPs.",
        options = listOf("Always", "Flag State approval", "SOLAS requirement", "Never"),
        correctAnswerIndex = 3,
        category = "SET 13"
    ),
    Question(
        id = 376,
        text = "Only hard copies of SSPs are acceptable.",
        options = listOf("TRUE", "FALSE", "Both required", "Also accepted"),
        correctAnswerIndex = 1,
        category = "SET 13"
    ),
    Question(
        id = 377,
        text = "The SSAS shall be operable from:",
        options = listOf("Bridge", "Master's cabin", "CCR", "Bridge and one more location"),
        correctAnswerIndex = 3,
        category = "SET 13"
    ),
    Question(
        id = 378,
        text = "Access control in Security Level 3 requires:",
        options = listOf("The ship should comply with the instructions issued.", "Limiting access to a single, controlled access point.", "1 and 2", "None of them"),
        correctAnswerIndex = 0,
        category = "SET 13"
    ),
    Question(
        id = 379,
        text = "The person on Port, designated by the Port as responsible for the security of the port facility is:",
        options = listOf("Company Security Officer", "Ship Security Officer", "Port Facility Security Officer", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 14"
    ),
    Question(
        id = 380,
        text = "Which of these is not a vulnerable access point?",
        options = listOf("Hawse pipe", "Gangway", "Emergency escape from E/R", "Master's office door"),
        correctAnswerIndex = 3,
        category = "SET 14"
    ),
    Question(
        id = 381,
        text = "Who proposes modification to the SSP?",
        options = listOf("Company", "SSO", "Administration", "CSO"),
        correctAnswerIndex = 3,
        category = "SET 14"
    ),
    Question(
        id = 382,
        text = "Port Facility Security Officer shall be designated for each port facility by:",
        options = listOf("The Port", "IMO", "Coast Guard", "IPA"),
        correctAnswerIndex = 0,
        category = "SET 14"
    ),
    Question(
        id = 383,
        text = "Security Level 3:",
        options = listOf("The level at which ships normally operate", "The level applied as long as there is a heightened risk of a security incident", "The level applied for a period of time when there is probable or imminent risk of a security incident", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 14"
    ),
    Question(
        id = 384,
        text = "ISPS does not apply to Single Buoy Moorings:",
        options = listOf("Incorrect", "Only when within port limits", "Correct", "Depends on the flag of the ship"),
        correctAnswerIndex = 0,
        category = "SET 14"
    ),
    Question(
        id = 385,
        text = "Amendments to the SSP are approved by:",
        options = listOf("CSO", "SSO", "Administration", "Class"),
        correctAnswerIndex = 2,
        category = "SET 14"
    ),
    Question(
        id = 386,
        text = "HRA stands for:",
        options = listOf("High Risk Areas", "Heavy Arms", "Hold Risk Assessment", "Ready and Armed"),
        correctAnswerIndex = 0,
        category = "SET 14"
    ),
    Question(
        id = 387,
        text = "The duties and responsibilities of the Company Security Officer shall include, but are not limited to:",
        options = listOf("Ensuring that Ship Security Assessments are carried out", "Enhancing security awareness and vigilance", "Arranging for internal audits and reviews of security activities", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 14"
    ),
    Question(
        id = 388,
        text = "Disadvantages in working for a bad ship owner/Ship manager:",
        options = listOf("Unsafe or unseaworthy ships", "Unhealthy or inadequate food", "Not obliged to many rules and regulations", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 14"
    ),
    Question(
        id = 389,
        text = "SSPs must be displayed:",
        options = listOf("Bridge", "Mess room", "CCR", "Nowhere"),
        correctAnswerIndex = 3,
        category = "SET 14"
    ),
    Question(
        id = 390,
        text = "Which of these are ship security equipment?",
        options = listOf("SSAS", "Metal detectors", "Lighting", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 14"
    ),
    Question(
        id = 391,
        text = "Who has the responsibility to designate a CSO?",
        options = listOf("SSO", "Company", "Master", "Administration"),
        correctAnswerIndex = 1,
        category = "SET 14"
    ),
    Question(
        id = 392,
        text = "CSO is responsible in terms of SSP for:",
        options = listOf("Development", "Submission for approval", "Implementation and maintenance", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 14"
    ),
    Question(
        id = 393,
        text = "Vessel Security Level 1 – Stevedores entry in restricted area:",
        options = listOf("Barred", "After body check", "Master's permission", "Permitted"),
        correctAnswerIndex = 3,
        category = "SET 14"
    ),
    Question(
        id = 394,
        text = "Incident report should have the following details:",
        options = listOf("Name of Ship", "Flag", "Latitude and Longitude", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 14"
    ),
    Question(
        id = 395,
        text = "For a vessel, DOS is completed by:",
        options = listOf("Master or SSO", "CSO", "PFSO", "Class"),
        correctAnswerIndex = 0,
        category = "SET 14"
    ),
    Question(
        id = 396,
        text = "Security awareness includes, and is not limited to:",
        options = listOf("Understanding the security requirements when joining a ship", "Participating in ship security exercises when onboard a ship", "A & B", "A or B"),
        correctAnswerIndex = 2,
        category = "SET 14"
    ),
    Question(
        id = 397,
        text = "Person responsible for Ship Security Assessment:",
        options = listOf("SSO", "Master", "PFSO", "CSO"),
        correctAnswerIndex = 3,
        category = "SET 14"
    ),
    Question(
        id = 398,
        text = "Role of the Master is in exercising his professional judgement over necessary decisions.",
        options = listOf("No", "Yes", "All of the above", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 14"
    ),
    Question(
        id = 399,
        text = "What is the full form of ISPS?",
        options = listOf("Indian Ship Port Security", "International State Ports", "International Ship and Port Facility Security Code", "Indian Ships and Ports Society"),
        correctAnswerIndex = 2,
        category = "SET 14"
    ),
    Question(
        id = 400,
        text = "Exercises should test:",
        options = listOf("Prevention of piracy and armed robbery", "Suppression of piracy and armed robbery", "To assess the lapses", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 14"
    ),
    Question(
        id = 401,
        text = "What is the meaning of Citadel?",
        options = listOf("A method in ships to protect the ship's crew against maritime piracy", "A room where the crew of the ship can hide in case there is piracy", "A pre-planned area in the ship where all crew assemble in the event of imminent boarding by pirates", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 14"
    ),
    Question(
        id = 402,
        text = "What is IMB PRC?",
        options = listOf("International Maritime Bureau Piracy Reporting Centre", "Indian Maritime Bureau Piracy Reporting Centre", "International Maritime Bureau for Personal Reporting Cases", "Indian Maritime Bureau for Personal Reporting Cases"),
        correctAnswerIndex = 0,
        category = "SET 14"
    ),
    Question(
        id = 403,
        text = "DOS is required if double-banked ships have different levels of security.",
        options = listOf("No", "Yes", "Only if Security Level 2/3 of any ship", "No, if belongs to port"),
        correctAnswerIndex = 1,
        category = "SET 14"
    ),
    Question(
        id = 404,
        text = "Designated Authority means:",
        options = listOf("Organisation responsible for implementing the ISPS Code in ports", "Person authorised by shipowner", "Officer authorised by Master", "Charterer of the ship"),
        correctAnswerIndex = 0,
        category = "SET 14"
    ),
    Question(
        id = 405,
        text = "Contracting Governments may delegate to a ______ certain of their responsibilities.",
        options = listOf("Company", "Classification Society", "Recognized Security Organization (RSO)", "No delegation"),
        correctAnswerIndex = 2,
        category = "SET 14"
    ),
    Question(
        id = 406,
        text = "Procedures for evacuation are:",
        options = listOf("Only in ports", "Not required", "Required", "Passenger ships only"),
        correctAnswerIndex = 2,
        category = "SET 14"
    ),
    Question(
        id = 407,
        text = "SSAS switches cannot exceed 2 in number.",
        options = listOf("Correct", "With conditions", "Incorrect", "Permitted at Level 3"),
        correctAnswerIndex = 0,
        category = "SET 14"
    ),
    Question(
        id = 408,
        text = "SSAS switches cannot exceed 2 in number.",
        options = listOf("Correct", "With conditions", "Incorrect", "Permitted at Level 3"),
        correctAnswerIndex = 2,
        category = "SET 14"
    ),
    Question(
        id = 409,
        text = "General search areas in Engine Room:",
        options = listOf("Under deck plates", "Cofferdams, machinery pedestals, bilges", "Escape ladders and ascending area", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 410,
        text = "HRA stands for:",
        options = listOf("High Risk Areas", "Heavy Arms", "Hold Risk Assessment", "Ready and Armed"),
        correctAnswerIndex = 0,
        category = "SET 15"
    ),
    Question(
        id = 411,
        text = "Who issues the ISPS Certificate?",
        options = listOf("Classification Society", "IMO", "DPA", "Flag State"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 412,
        text = "As per ISPS Code, the highest level of security is:",
        options = listOf("One", "Two", "Three", "Four"),
        correctAnswerIndex = 2,
        category = "SET 15"
    ),
    Question(
        id = 413,
        text = "SSO duties and responsibilities include coordinating implementation of the Ship Security Plan:",
        options = listOf("With the CSO", "With the relevant Port Facility Security Officer", "1 and 2", "None of them"),
        correctAnswerIndex = 2,
        category = "SET 15"
    ),
    Question(
        id = 414,
        text = "Port Facility Security Officer is responsible for:",
        options = listOf("One ship", "One country", "One port", "One pier"),
        correctAnswerIndex = 2,
        category = "SET 15"
    ),
    Question(
        id = 415,
        text = "List of security equipment and systems:",
        options = listOf("Closed Circuit Television (CCTV)", "Burglar alarms", "Metal detectors", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 416,
        text = "Who is responsible to carry out Ship Security Assessment?",
        options = listOf("SSO", "Master", "Administration", "CSO"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 417,
        text = "The term \"ship\", when used in the ISPS Code, includes:",
        options = listOf("Mobile offshore drilling units", "High-speed craft", "Vessels at high sea", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 418,
        text = "Access to the ship should include:",
        options = listOf("Access doors, side scuttles, windows and ports", "Mooring lines and anchor chains", "Cranes and hoisting gear", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 419,
        text = "Seafarers have the right to shore leave.",
        options = listOf("Sometimes", "Yes", "If port agrees", "Depending on port stay"),
        correctAnswerIndex = 1,
        category = "SET 15"
    ),
    Question(
        id = 420,
        text = "The following activities shall be carried out through appropriate measures in all port facilities:",
        options = listOf("Monitoring restricted areas to ensure that only authorized persons have access", "Supervising the handling of cargo", "Ensuring that security communication is readily available", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 421,
        text = "SSO duties and responsibilities include enhancing security awareness and vigilance onboard.",
        options = listOf("No", "Yes", "CSO Task", "Master Task"),
        correctAnswerIndex = 1,
        category = "SET 15"
    ),
    Question(
        id = 422,
        text = "Company is obligated to provide the Master with:",
        options = listOf("Parties responsible for appointing shipboard personnel", "Parties responsible for deciding the employment of ship", "Contact details of time or voyage charterers", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 423,
        text = "Which of these is not a vulnerable access point?",
        options = listOf("Hawse pipe", "Gangway", "Emergency escape from E/R", "Master's office door"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 424,
        text = "Incident report should have the following details:",
        options = listOf("Name of Ship", "Flag", "Latitude and Longitude", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 425,
        text = "What does PFSO stand for?",
        options = listOf("Port Facility Security Office", "Port Facility Safety Officer", "Port Facility Security Officer", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 15"
    ),
    Question(
        id = 426,
        text = "Vessel Personnel with Specific Security Duties shall:",
        options = listOf("Supervise the handling of cargo and the delivery of vessel stores", "Supervise personal effects and baggage whether accompanied or unaccompanied", "Ensure the performance of all security duties", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 427,
        text = "SSAS operation should be known to:",
        options = listOf("Master and SSO", "CSO and Master", "SSO and Officers", "All crew"),
        correctAnswerIndex = 0,
        category = "SET 15"
    ),
    Question(
        id = 428,
        text = "Security of the port is the responsibility of:",
        options = listOf("Ship's agents", "Local Government", "Terminal Managers", "PFSO"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 429,
        text = "Self-protecting measures to detract, deter or delay a piracy attack:",
        options = listOf("Razor wire / Barbed tape", "Physical barriers", "Water spray and foam monitors", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 430,
        text = "The SSAS will raise an alarm to the designated authority.",
        options = listOf("No", "Yes", "All of the above", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 15"
    ),
    Question(
        id = 431,
        text = "Important steps/actions to be taken during an attack:",
        options = listOf("Encourage direct negotiation channel with the authorities", "Abuse or aggression should not be returned", "Do not resist armed boarders", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 432,
        text = "What are the additional dangers associated with the release of pirates?",
        options = listOf("Well-resourced pirate action group may reattack", "Likely operating from mother-ship vessels", "Knows full details of the vessel for reattack", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 15"
    ),
    Question(
        id = 433,
        text = "CSO ensures SSA is carried out.",
        options = listOf("No", "Yes", "SSO carries out", "None of the three"),
        correctAnswerIndex = 1,
        category = "SET 15"
    ),
    Question(
        id = 434,
        text = "Whenever Security Level 2 or 3 is set by own Contracting Government, the ship shall acknowledge receipt of the instructions on change of the security level.",
        options = listOf("No", "Yes", "CSO to acknowledge", "All of them"),
        correctAnswerIndex = 1,
        category = "SET 15"
    ),
    Question(
        id = 435,
        text = "The need for DOS will be mentioned in the:",
        options = listOf("Document of Compliance", "Port Facility Security Plan (PFSP)", "BMP", "Port Regulation"),
        correctAnswerIndex = 1,
        category = "SET 15"
    ),
    Question(
        id = 436,
        text = "Who keeps the original copy of CSR?",
        options = listOf("Owner", "Class", "Vessel", "Charterer"),
        correctAnswerIndex = 2,
        category = "SET 15"
    ),
    Question(
        id = 437,
        text = "At Security Level 3, cargo handling may include verifying the inventory of dangerous goods and hazardous substances carried onboard.",
        options = listOf("Yes", "No", "Only when Master orders", "Only when CSO orders"),
        correctAnswerIndex = 0,
        category = "SET 15"
    ),
    Question(
        id = 438,
        text = "Any new access point noticed, if not in SSP, must be:",
        options = listOf("Ignored", "Hard fenced", "Reported to CSO", "Reported to Port"),
        correctAnswerIndex = 2,
        category = "SET 15"
    ),
    Question(
        id = 439,
        text = "Basic equipments used during search ops",
        options = listOf("Flashlights", "Dog leg Mirrors", "PPE", "All of the above"),
        correctAnswerIndex = 3,
        category = "SET 16"
    ),
    Question(
        id = 440,
        text = "Who sets the security level of the port facility",
        options = listOf("Class", "CSO", "Contracting government", "SSO"),
        correctAnswerIndex = 2,
        category = "SET 16"
    ),
    Question(
        id = 441,
        text = "Incident report Should have following details",
        options = listOf("Type of Operation", "Date time place", "Reporting Officer", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 16"
    ),
    Question(
        id = 442,
        text = "CSR contains which of following information",
        options = listOf("Ship's Identification number", "Date of ships registry", "Name registered owners", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 16"
    ),
    Question(
        id = 443,
        text = "Seafarers have right to shore leave",
        options = listOf("sometimes", "yes", "if port agrees", "depending port stay"),
        correctAnswerIndex = 1,
        category = "SET 16"
    ),
    Question(
        id = 444,
        text = "Security duties of Seafarers with designated Security duties.",
        options = listOf("Operation of security equipments and systems.", "Inspection, control ,monitoring and methods of persons, personal effects, baggage, cargo etc", "Knowledge of current security threats and patterns.", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 16"
    ),
    Question(
        id = 445,
        text = "SSO can amendment the SSP when ever he wants",
        options = listOf("No", "YES", "IMO Permission required", "CSO Permission required"),
        correctAnswerIndex = 0,
        category = "SET 16"
    ),
    Question(
        id = 446,
        text = "The person on board the ship, designated by the company as responsible for the security of the ship",
        options = listOf("Company security officer", "Ship security officer", "Port facility security officer", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 16"
    ),
    Question(
        id = 447,
        text = "Each ship will have a SSO",
        options = listOf("No", "YES", "Group of Ships", "For Company one SSO"),
        correctAnswerIndex = 1,
        category = "SET 16"
    ),
    Question(
        id = 448,
        text = "SSP shall be written in working language or language of the ship",
        options = listOf("YES", "NO", "Muster duties", "Muster list"),
        correctAnswerIndex = 0,
        category = "SET 16"
    ),
    Question(
        id = 449,
        text = "Code established to Detect security threats and take preventative measures against security incidents affecting ships or port facilities used in international trade",
        options = listOf("ISPS Code", "LSA Code", "FFA Code", "Polar Code"),
        correctAnswerIndex = 0,
        category = "SET 16"
    ),
    Question(
        id = 450,
        text = "SSO's duties and responsibilities include,",
        options = listOf("proposing modifications to SSP", "carrying out amendments to SSP when ordered", "1 and 2", "None of them"),
        correctAnswerIndex = 2,
        category = "SET 16"
    ),
    Question(
        id = 451,
        text = "Who specifies the duration for which records to be kept onboard",
        options = listOf("Class", "Owner", "Administration", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 16"
    ),
    Question(
        id = 452,
        text = "Who is responsible for security procedures in a port facility",
        options = listOf("cso", "pfso", "sso", "shipowner"),
        correctAnswerIndex = 1,
        category = "SET 16"
    ),
    Question(
        id = 453,
        text = "General search areas in Galley and mess area",
        options = listOf("Inside fish or sides of beef in freezers", "Flour bins and dry stores", "Inside and behind cabinets", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 16"
    ),
    Question(
        id = 454,
        text = "Sensitive security- related information should",
        options = listOf("Not shared with third person", "Shared with all person", "Be leaked", "Communicated to third person"),
        correctAnswerIndex = 0,
        category = "SET 16"
    ),
    Question(
        id = 455,
        text = "Who establishes requirement for a Declaration of security",
        options = listOf("Contracting government", "Class", "CSO", "SSO"),
        correctAnswerIndex = 0,
        category = "SET 16"
    ),
    Question(
        id = 456,
        text = "Security personnel shall ensure the ready availability of",
        options = listOf("Security communication", "security information", "security equipments", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 16"
    ),
    Question(
        id = 457,
        text = "Identification of potential security threats",
        options = listOf("Unauthorised persons observing security reaction drills or procedures", "Drop off of a suspicious package", "Unknown person photographing facilities", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 16"
    ),
    Question(
        id = 458,
        text = "Factors to be considered in setting the appropriate security level include:",
        options = listOf("the degree that the threat information is credible", "the degree that the threat information is corroborated", "Both A & B", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 16"
    ),
    Question(
        id = 459,
        text = "A risk based analysis of security-related hazards or threats for each ship the Company operates.",
        options = listOf("SSA", "SSP", "PFSP", "MSP"),
        correctAnswerIndex = 0,
        category = "SET 16"
    ),
    Question(
        id = 460,
        text = "What does ISSC stands for",
        options = listOf("International ship station certificate", "International Ship Security certificate", "International Ship safety certificate", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 16"
    ),
    Question(
        id = 461,
        text = "The High Risk Area defines as",
        options = listOf("where pirate activity have taken place", "Attacks have taken place at most extremities", "where pirate attacks have taken place", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 16"
    ),
    Question(
        id = 462,
        text = "Vessel Employment documents should be with",
        options = listOf("CSO", "SSO", "Master", "Flag State"),
        correctAnswerIndex = 2,
        category = "SET 16"
    ),
    Question(
        id = 463,
        text = "Individuals engaging in unlawful activities to gain advantage or benefit for themselves such as theft, sabotage or other unlawful behavior.",
        options = listOf("Patriotism", "Terrorism", "Organised crime", "Piracy"),
        correctAnswerIndex = 2,
        category = "SET 16"
    ),
    Question(
        id = 464,
        text = "SSAS switches cannot exceed 2 in number",
        options = listOf("correct", "with conditions", "incorrect", "permitted at level 3"),
        correctAnswerIndex = 2,
        category = "SET 16"
    ),
    Question(
        id = 465,
        text = "ship's crew other than ______ will be having designated security duties",
        options = listOf("SSO", "Chief Officer", "Chief Engr", "Radio officer"),
        correctAnswerIndex = 0,
        category = "SET 16"
    ),
    Question(
        id = 466,
        text = "Shipping companies decided for Citadels use when ships pass through",
        options = listOf("Piracy waters", "Foreign waters", "when in Anchorages", "Not required t all"),
        correctAnswerIndex = 0,
        category = "SET 16"
    ),
    Question(
        id = 467,
        text = "Threats to the maritime transportation industry are",
        options = listOf("piracy and armed robbery", "Geo-political War", "terrorism", "all of them"),
        correctAnswerIndex = 3,
        category = "SET 16"
    ),
    Question(
        id = 468,
        text = "Responsibility of the Contracting Government is to",
        options = listOf("Set security levels", "Provide guidance for protection from security incidents", "Give appropriate instructions and provide security-related information", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 469,
        text = "Company is obligated to provide Master",
        options = listOf("Particulars responsible for appointing shipboard personnel", "Particulars responsible for deciding the employment of ship", "Contact details of firms or companies contracted", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 470,
        text = "General compartment/search areas",
        options = listOf("Ducts", "Holdings", "Fire extinguishers and FFA items", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 471,
        text = "Security personnel shall ensure the ready availability of",
        options = listOf("Security communication", "Security information", "Security equipment", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 472,
        text = "How many levels of security are there?",
        options = listOf("3", "2", "4", "Nil"),
        correctAnswerIndex = 0,
        category = "SET 17"
    ),
    Question(
        id = 473,
        text = "Which of these is not a vulnerable access point?",
        options = listOf("Hawse pipe", "Gangway", "Emergency escape from L/E", "Master's office door"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 474,
        text = "Port Facility Security Officer is responsible for",
        options = listOf("One ship", "One country", "One port", "One pilot"),
        correctAnswerIndex = 2,
        category = "SET 17"
    ),
    Question(
        id = 475,
        text = "The person on port, designated by the Port, responsible for the security of the ship and port",
        options = listOf("Company Security Officer", "Ship Security Officer", "Port Facility Security Officer", "None of the above"),
        correctAnswerIndex = 2,
        category = "SET 17"
    ),
    Question(
        id = 476,
        text = "Who has the responsibility to designate a CSO?",
        options = listOf("SSO", "Company", "Master", "Administration"),
        correctAnswerIndex = 1,
        category = "SET 17"
    ),
    Question(
        id = 477,
        text = "The Ship Security Plan shall be protected from",
        options = listOf("Unauthorized access", "Disclosure", "Destruction", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 478,
        text = "Breach of security can be triggered at",
        options = listOf("Incur nature", "Terror nature", "Correction action done", "Sea decides"),
        correctAnswerIndex = 1,
        category = "SET 17"
    ),
    Question(
        id = 479,
        text = "The term ship, when used in ISPS Code, includes",
        options = listOf("Mobile offshore drilling units", "High-speed craft", "Vessel on hydrofoils", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 480,
        text = "Code established to detect security threats and take preventive measures against security incidents affecting ships or port facilities engaged in international trade",
        options = listOf("STS Code", "ISM Code", "IFA Code", "ISPS Code"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 481,
        text = "As per ISPS regulations all ship staff shall have",
        options = listOf("Identity card", "Muster card", "Lifeboat card", "Telephone card"),
        correctAnswerIndex = 0,
        category = "SET 17"
    ),
    Question(
        id = 482,
        text = "The duties and responsibilities of the Port Facility Security Officer are not limited to",
        options = listOf("Consultation with security services, as appropriate", "Informing and coordinating the Port Facility Security Plan", "Anchoring security awareness and vigilance of the port facility personnel", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 483,
        text = "Transfer of goods or persons from ship to Port facility is known as",
        options = listOf("Vessel-to-vessel activity", "Vessel-to-port interface", "Vessel-to-country interface", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 17"
    ),
    Question(
        id = 484,
        text = "A ship is required to act upon the security threats set by Contracting Government as set out below",
        options = listOf("Ensuring the performance of all ship security duties", "Monitoring restricted access to ensure that only authorized persons have access", "Controlling the embarkation of persons and their effects", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 485,
        text = "SSO is to advise and report activities including the security inspection, testing, operational, audited, calibrated and maintained.",
        options = listOf("No", "Yes", "CSO Task", "Master task"),
        correctAnswerIndex = 1,
        category = "SET 17"
    ),
    Question(
        id = 486,
        text = "Techniques used to circumvent security measures",
        options = listOf("Sabotaging of alarm systems", "Hijacking of boats", "Jamming of radio signals", "All the above"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 487,
        text = "What does ISSC stand for",
        options = listOf("International Ship Station Certificate", "International Ship Security Certificate", "International Ship Safety Certificate", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 17"
    ),
    Question(
        id = 488,
        text = "What is the objective of ISPS Code",
        options = listOf("To enhance maritime safety", "To enhance maritime trade", "To enhance maritime security", "To enhance maritime laws"),
        correctAnswerIndex = 2,
        category = "SET 17"
    ),
    Question(
        id = 489,
        text = "Drills shall be carried out at intervals taking into account",
        options = listOf("The ship type", "Ship personnel changes", "Port facilities to be visited", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 490,
        text = "At Security Level 2 increase",
        options = listOf("The frequency and detail of security patrols", "The screening of baggage and persons", "The surveillance and equipment", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 491,
        text = "CSO name should be kept for each ship",
        options = listOf("No", "Yes", "All the above", "None of the above"),
        correctAnswerIndex = 1,
        category = "SET 17"
    ),
    Question(
        id = 492,
        text = "Only hard copies of SSP are acceptable",
        options = listOf("TRUE", "FALSE", "Both required", "Also accepted"),
        correctAnswerIndex = 1,
        category = "SET 17"
    ),
    Question(
        id = 493,
        text = "The records shall be kept in the working language(s) of the ship",
        options = listOf("Yes", "No", "All of the above", "None of the above"),
        correctAnswerIndex = 0,
        category = "SET 17"
    ),
    Question(
        id = 494,
        text = "Access control in Security Level 3 requires",
        options = listOf("Suspension of embarkation or disembarkation", "Suspension of cargo handling operations, deliveries, etc.", "Evacuation of the ship", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 495,
        text = "Methods used by pirates and armed robbers for attacking ships",
        options = listOf("Illegal boarding", "Hijack", "Military intervention", "All of them"),
        correctAnswerIndex = 3,
        category = "SET 17"
    ),
    Question(
        id = 496,
        text = "Politically motivated act is defined as meeting political, economic or social goals",
        options = listOf("Vandalism", "Terrorism", "Smuggling", "Piracy"),
        correctAnswerIndex = 1,
        category = "SET 17"
    ),
    Question(
        id = 497,
        text = "Politically motivated act is defined as meeting political, economic or social goals",
        options = listOf("Vandalism", "Terrorism", "Smuggling", "Piracy"),
        correctAnswerIndex = 1,
        category = "SET 17"
    )
)
