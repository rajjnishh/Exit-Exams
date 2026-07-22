with open('app/src/main/java/com/example/QuestionData.kt', 'r') as f:
    content = f.read()

new_questions = """    ),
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
    )
)"""

content = content.replace('    )\n)', new_questions)

with open('app/src/main/java/com/example/QuestionData.kt', 'w') as f:
    f.write(content)
