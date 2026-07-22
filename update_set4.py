import re

raw_questions = """
Duties and responsibilities of the ship security officer shall include, but are not limited to:
a) proposing modifications to the ship security plan
b) reporting all security incidents
c) enhancing security awareness and vigilance on board
d) All the above
Correct Answer: d) All the above

Which are the other intermodal transportation
a) Rail
b) Road
c) Air
d) all of them
Correct Answer: d) all of them

SSO of the ship is
a) Accountable to Master
b) Designated by Company
c) Responsible for ship security
d) All the above
Correct Answer: d) All the above

Search team and controller shall
a) maintain Communication
b) keep safe distance
c) recognize suspicious items
d) All the above
Correct Answer: d) All the above

Ship monitoring capabilities include
a) use of lighting
b) use of watch-keepers, security guards and deck watches including patrols
c) automatic intrusion detection devices
d) All of them
Correct Answer: d) All of them

All ships crew must have been trained for security assigned duties
a) only deck crew
b) all crew
c) only officers
d) only sso
Correct Answer: b) all crew

Every seafarer who is designated to perform security duties, including anti piracy and anti armed robbery related activities, shall undergo _______________
a) STSDSD
b) CSO
c) PFSO
d) All the above
Correct Answer: a) STSDSD

General cabin search areas
a) Under wash basin
b) Inside heater units
c) Ventilator ducts
d) All the above
Correct Answer: d) All the above

Responsibility of the Contracting Government is to
a) set security levels
b) provide guidance for protection from security incidents
c) appropriate instructions and shall provide security related information
d) All the above
Correct Answer: d) All the above

Security awareness includes and not limited to
a) understanding the security requirements when joining a ship
b) participating in ship security exercises when onboard a ship
c) A & B
d) A or B
Correct Answer: c) A & B

A citadel shall have
a) Sufficient food and water
b) Toilet facility
c) Means to communicate outside the ship
d) All of the above
Correct Answer: d) All of the above

Who sets the security level of the port facility
a) Class
b) CSO
c) Contracting government
d) SSO
Correct Answer: c) Contracting government

Basic equipments used during search ops
a) Flashlights
b) Dog leg Mirrors
c) PPE
d) All of the above
Correct Answer: d) All of the above

For how many ships CSO can be appointed
a) one
b) two
c) for company
d) Any of the above
Correct Answer: d) Any of the above

Role of the master is in exercising his professional judgement over Decisions necessary to maintain the security...
a) No
b) Yes
c) All of the above
d) None of the above
Correct Answer: b) Yes

Security Level 3
a) the level at which ships normally operate
b) The level applied as long heightened risk of a security incident.
c) The level applied for a period of time when there is probable imminent risk of a security incident
d) None of the above
Correct Answer: c) The level applied for a period of time when there is probable imminent risk of a security incident

The Term Ship includes
a) Master
b) Company
c) Flag State
d) IMO
Correct Answer: a) Master

Who is responsible to carryout ship security assessment
a) SSO
b) Master
c) Administration
d) CSO
Correct Answer: d) CSO

Security level 2
a) the level at which ships normally operate
b) the level applied as long heightened risk of a security incident
c) the level applied for a period of time when there is probable imminent risk of a security incident
d) None of the above
Correct Answer: b) the level applied as long heightened risk of a security incident

Who will decide when a DoS is required for the ship/port interface or ship to ship activity
a) CG
b) IMO
c) Company
d) Ships Security Plan
Correct Answer: d) Ships Security Plan

the security measures relating to cargo handling should be once on board the ship, cargo should be capable of being _______________
a) yes
b) No
c) to refuse cargo acceptance
d) To check/restrict cargo
Correct Answer: d) To check/restrict cargo

SSPs are made on basis of ships
a) size
b) type
c) owner
d) and other factors
Correct Answer: d) and other factors

BMP - Ship protection measures includes
a) Private maritime security companies
b) Privately contracted armed security personnel
c) Master's overriding authority
d) all of them
Correct Answer: d) all of them

Indication for Concealment of Suspicious Objects are
a) Signs of prying or screwdriver marks
b) Partially open doors or cabinets
c) Missing locks, screws or bolts on hatches, covers or vents
d) all of them
Correct Answer: d) all of them

A plan developed to ensure measures designed to protect the port facility and ships, persons, cargo, cargo transport... the port facility from the risks of a security incident is called _______________
a) Port Facility Security Plan
b) Company security Plan
c) Ships Security Plan
d) Ships Security Manual
Correct Answer: a) Port Facility Security Plan

The records shall be kept in the working language(s) of the ship.
a) Yes
b) No
c) All of the above
d) None of the above
Correct Answer: a) Yes

All the ships in a company must have a single CSO
a) FALSE
b) TRUE
c) at times
d) never
Correct Answer: a) FALSE

Arrange the below statements in the right order
A) Some hostages will want to discuss their experiences while others will not. Their reactions are normal and should be respected.
B) Hospital, medical and dental treatment should be available.
C) On arrival at home should be provided, taking into account the weather upon arrival in the home countries.
D) The Company should ensure that payment arrangements. Seafarers may have been deprived of control over their own destiny and lack trust in...
a) D - C - B - A
b) A - B - C - D
c) C - A - B - D
d) D - A - B - C
Correct Answer: a) D - C - B - A

Methods used by pirates and armed robbers for attacks against ships:
a) Anti-ship missiles
b) Sea mines
c) WBIED attack
d) all of them
Correct Answer: d) all of them

Company security Officer is responsible for
a) One ship
b) One type of ship
c) As deems fit by the company
d) None of the above
Correct Answer: c) As deems fit by the company
"""

blocks = raw_questions.strip().split('\n\n')
questions = []

for block in blocks:
    lines = [l.strip() for l in block.split('\n') if l.strip()]
    if not lines:
        continue
    q_text = ""
    options = []
    correct_idx = 0
    for line in lines:
        if line.startswith("a)") or line.startswith("b)") or line.startswith("c)") or line.startswith("d)"):
            opt_val = re.sub(r'^[a-d]\)\s*', '', line)
            options.append(opt_val)
        elif line.startswith("Correct Answer:"):
            ans_str = line.split("Correct Answer:")[1].strip()
            match = re.match(r'^([a-d])\)', ans_str)
            if match:
                char = match.group(1)
                correct_idx = ord(char) - ord('a')
        else:
            if q_text:
                q_text += " " + line
            else:
                q_text = line
    questions.append({
        'text': q_text,
        'options': options,
        'correctAnswerIndex': correct_idx
    })

print(f"Parsed {len(questions)} questions")

kotlin_code = ""
start_id = 91
for q in questions:
    options_formatted = []
    for opt in q['options']:
        options_formatted.append(f'"{opt.replace(chr(34), chr(92) + chr(34))}"')
    
    options_str = ", ".join(options_formatted)
    text = q['text'].replace(chr(34), chr(92) + chr(34))
    kotlin_code += f"""    ),
    Question(
        id = {start_id},
        text = "{text}",
        options = listOf({options_str}),
        correctAnswerIndex = {q['correctAnswerIndex']},
        category = "SET 4"
"""
    start_id += 1

# Read existing QuestionData.kt
with open('app/src/main/java/com/example/QuestionData.kt', 'r') as f:
    content = f.read()

content = content.replace('    )\n)', kotlin_code + '    )\n)')

with open('app/src/main/java/com/example/QuestionData.kt', 'w') as f:
    f.write(content)

# Now update QuizRepository.kt
with open('app/src/main/java/com/example/QuizRepository.kt', 'r') as f:
    repo_content = f.read()

repo_content = repo_content.replace('getSetCount() < 3', 'getSetCount() < 4')
repo_content = repo_content.replace(
    'val set3 = QuestionSetEntity("SET_3", "SET 3")',
    'val set3 = QuestionSetEntity("SET_3", "SET 3")\n            val set4 = QuestionSetEntity("SET_4", "SET 4")'
)
repo_content = repo_content.replace(
    'quizDao.insertSets(listOf(set1, set2, set3))',
    'quizDao.insertSets(listOf(set1, set2, set3, set4))'
)
repo_content = repo_content.replace(
    '"SET 3" -> "SET_3"',
    '"SET 3" -> "SET_3"\n                    "SET 4" -> "SET_4"'
)

with open('app/src/main/java/com/example/QuizRepository.kt', 'w') as f:
    f.write(repo_content)

print("Updated QuestionData.kt and QuizRepository.kt successfully.")
