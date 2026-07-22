import re

new_questions_str = """
1. SSO, on security related issues - liaise with
a) cso
b) Master
c) PFSO
d) All the above
Correct Answer: d) All the above
2. What is full form of SSAS
a) ship security assessment
b) ship security and safety
c) ship security alert system
d) sister ship alert systems
Correct Answer: c) ship security alert system
3. Threats to maritime transport industry are:
a) Piracy and armed attacks
b) Terrorism
c) Contraband smuggling
d) All the above
Correct Answer: d) All the above
4. Items generally smuggled through ships
a) Weapons
b) Drugs
c) Contraband
d) All the above
Correct Answer: d) All the above
5. The duties and responsibilities of the company security officer shall include, but are not limited to:
a) ensuring that ship security assessments are carried out
b) enhancing security awareness and vigilance
c) arranging for internal audits and reviews of security activities
d) All the above
Correct Answer: d) All the above
6. The contract between the Contracting government and specific ship pertaining to security is called as
a) PFSO
b) cso
c) sso
d) DOS
Correct Answer: d) DOS (Declaration of Security)
7. SSO of the ship is
a) Accountable to Master
b) Designated by Company
c) Responsible for ship security
d) All the above
Correct Answer: d) All the above
8. A ship is required to act upon the security levels set by Contracting Governments as set out below
a) monitoring of deck areas and areas surrounding the ship
b) supervising the handling of cargo and ships stores
c) ensuring that security communication is readily available
d) All the above
Correct Answer: d) All the above
9. what does SSP stands for
a) ship Security Plan
b) ship safety plan
c) ship security procedure
d) ship safety procedure
Correct Answer: a) ship Security Plan
10. Access Points :
a) Access ladder, gangways, ramps, doors
b) mooring lines and anchor chains
c) cranes and hoisting gear
d) All the above
Correct Answer: d) All the above

11. Basic equipments used during search ops
a) Flashlights
b) Dog leg Mirrors
c) PPE
d) All of the above
Correct Answer: d) All of the above
12. The security drills should test individual elements of the plan such as:
a) unauthorized access or use, including presence of stowaways
b) sabotage or vandalism
c) hijacking or seizure of the vessel or of persons on board
d) All the above
Correct Answer: d) All the above
13. Plan developed to ensure the application of security measures on board the ship is called
a) Ship security plan
b) Contingency plan
c) Rigging plan
d) None of the above
Correct Answer: a) Ship security plan
14. Who can also approve SSP on behalf of Administration
a) RSO
b) Class
c) Charterer
d) Owner
Correct Answer: a) RSO (Recognized Security Organization)
15. PFSO, on security related issues - liaise with
a) sso
b) cso
c) Master
d) All the above
Correct Answer: d) All the above
16. General companionways search areas
a) Ducts
b) Railings
c) Fire extinguishers and FFA items
d) All the above
Correct Answer: d) All the above
17. Ship monitoring include At security level 1, combination of lighting, watch keepers, security guards or use of security and surveillance equipment
a) Yes
b) No
c) All of the above
d) None of the above
Correct Answer: a) Yes
18. As per ISPS code, highest level of security is level
a) One
b) Two
c) Three
d) Four
Correct Answer: c) Three
19. Who is responsible for security procedures in a port facility
a) cso
b) pfso
c) sso
d) shipowner
Correct Answer: b) pfso (Port Facility Security Officer)
20. Which of these is not vulnerable access point
a) hawse pipe
b) gangway
c) emery escape from E/R
d) master's office door
Correct Answer: d) master's office door (Internal door rather than an external entry point)

21. SSAS internal testing procedure is initiated as explained by
a) Flag state
b) Manufacturer instruction
c) DPA
d) Ship Owner
Correct Answer: b) Manufacturer instruction
22. On Board Who will maintain maintenance, provided on board including testing of the ship security alert system.
a) Master
b) sso
c) SST
d) OOW
Correct Answer: b) sso (Ship Security Officer)
23. The on-scene security survey should evaluate procedures and operations for:
a) Availability of ship security communication, information,
b) controlling the embarkation of unaccompanied baggage
c) Availability of ship security equipment
d) All of them
Correct Answer: d) All of them
24. What is CSR
a) Continuous Safety record
b) Continuous synopsis record
c) Continuous Security record
d) Ships Continuous Security record
Correct Answer: b) Continuous synopsis record
25. PFSO Duties Include
a) Updating PFSP
b) Providing Adequate Training
c) Enhancing Security awareness
d) All of them
Correct Answer: d) All of them
26. Prior to entering a port within the territory of a That ( Foreign ) C G that has set security level 2 or 3, the ship shall acknowledge receipt of this instruction
a) No
b) Yes
c) CSO to acknowledge
d) Own CG will decide
Correct Answer: b) Yes
27. Security actives can be reviewed by
a) sso
b) cso
c) master
d) flag state
Correct Answer: b) cso (Company Security Officer ensures independent internal reviews)
28. person responsible for supervising cargo operations
a) Pfso
b) oow
c) sso
d) harbour master
Correct Answer: b) oow (Officer on Watch)
29. At security level 3, the ship should comply with the instructions issued
a) Yes
b) No
c) Only when Master Orders
d) only when CSO orders
Correct Answer: a) Yes
30. At security level 3, ;
a) maximizing length of time surveillance equipment use
b) prepare for slow revolution of the ship's propellers
c) 1 and 2
d) act as per CSO orders
Correct Answer: a) maximizing length of time surveillance equipment use
"""

lines = new_questions_str.strip().split('\n')
questions = []
current_question = None
current_options = []
correct_answer_char = None
correct_answer_index = 0

for line in lines:
    line = line.strip()
    if not line:
        continue
    if re.match(r'^\d+\.', line):
        if current_question:
            questions.append({
                'text': current_question,
                'options': current_options,
                'correctAnswerIndex': correct_answer_index
            })
        current_question = re.sub(r'^\d+\.\s*', '', line)
        current_options = []
        correct_answer_char = None
        correct_answer_index = 0
    elif re.match(r'^[a-d]\)', line):
        opt = re.sub(r'^[a-d]\)\s*', '', line)
        current_options.append(opt)
    elif line.startswith('Correct Answer:'):
        ans_part = line.split('Correct Answer:')[1].strip()
        match = re.match(r'^([a-d])\)', ans_part)
        if match:
            char = match.group(1)
            correct_answer_index = ord(char) - ord('a')

if current_question:
    questions.append({
        'text': current_question,
        'options': current_options,
        'correctAnswerIndex': correct_answer_index
    })

kotlin_code = ""
start_id = 61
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
        category = "SET 3"
"""
    start_id += 1

# Read existing QuestionData.kt
with open('app/src/main/java/com/example/QuestionData.kt', 'r') as f:
    content = f.read()

# Replace the last `    )` with our new code + `    )\n)`
content = content.replace('    )\n)', kotlin_code + '    )\n)')

with open('app/src/main/java/com/example/QuestionData.kt', 'w') as f:
    f.write(content)
