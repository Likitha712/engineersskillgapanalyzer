-- ===================== CSE / IT =====================
INSERT INTO roles (role_name, branch, required_skills) VALUES
('Software Developer', 'CSE/IT', 'Java, C++, Python, DSA, OOP'),
('Frontend Developer', 'CSE/IT', 'HTML, CSS, JavaScript, React'),
('Backend Developer', 'CSE/IT', 'Java, Spring Boot, Node.js, SQL'),
('Full Stack Developer', 'CSE/IT', 'React, Node.js, Java, SQL, APIs'),
('Mobile App Developer', 'CSE/IT', 'Kotlin, Java, Flutter, Firebase'),
('Data Analyst', 'CSE/IT', 'Excel, SQL, Python, Power BI'),
('Data Scientist', 'CSE/IT', 'Python, Machine Learning, Statistics, Pandas'),
('ML Engineer', 'CSE/IT', 'Python, TensorFlow, Scikit-learn'),
('AI Engineer', 'CSE/IT', 'Deep Learning, NLP, Python'),
('Cloud Engineer', 'CSE/IT', 'AWS, Azure, Linux, Networking'),
('DevOps Engineer', 'CSE/IT', 'Linux, Docker, Kubernetes, Jenkins'),
('Cybersecurity Analyst', 'CSE/IT', 'Networking, Linux, Security Tools'),
('Ethical Hacker', 'CSE/IT', 'Penetration Testing, Kali Linux'),
('QA/Test Engineer', 'CSE/IT', 'Testing, Selenium, Test Cases'),
('Database Administrator', 'CSE/IT', 'SQL, Oracle, MySQL'),
('Business Analyst', 'CSE/IT', 'SQL, Excel, Communication'),
('UI/UX Designer', 'CSE/IT', 'Figma, Wireframing, Design'),
('Blockchain Developer', 'CSE/IT', 'Solidity, Ethereum, Smart Contracts'),
('Game Developer', 'CSE/IT', 'Unity, Unreal, C#'),
('SRE', 'CSE/IT', 'Linux, Cloud, Monitoring');

-- ===================== ECE =====================
INSERT INTO roles (role_name, branch, required_skills) VALUES
('Embedded Systems Engineer', 'ECE', 'C, C++, Microcontrollers'),
('VLSI Design Engineer', 'ECE', 'Verilog, VHDL, Digital Design'),
('FPGA Engineer', 'ECE', 'Verilog, FPGA Tools'),
('PCB Design Engineer', 'ECE', 'Altium, KiCad, Circuit Design'),
('RF Engineer', 'ECE', 'RF Design, Antennas'),
('Telecom Engineer', 'ECE', '5G, Networking, Communication'),
('IoT Engineer', 'ECE', 'Arduino, ESP32, Sensors'),
('Firmware Engineer', 'ECE', 'C, RTOS, Embedded Debugging'),
('Electronics Design Engineer', 'ECE', 'Analog Circuits, Digital Circuits'),
('Signal Processing Engineer', 'ECE', 'MATLAB, DSP, Filters');

-- ===================== EEE =====================
INSERT INTO roles (role_name, branch, required_skills) VALUES
('Power Systems Engineer', 'EEE', 'Power Systems, ETAP'),
('Electrical Design Engineer', 'EEE', 'AutoCAD Electrical, Protection Systems'),
('Control Systems Engineer', 'EEE', 'MATLAB, PID Control'),
('Renewable Energy Engineer', 'EEE', 'Solar, Wind, Power Electronics'),
('Substation Engineer', 'EEE', 'Relay Protection, SCADA'),
('Instrumentation Engineer', 'EEE', 'Sensors, PLC, SCADA'),
('Automation Engineer', 'EEE', 'PLC, HMI, Industrial Networks'),
('Motor Design Engineer', 'EEE', 'Electric Machines, Simulation');

-- ===================== Mechanical =====================
INSERT INTO roles (role_name, branch, required_skills) VALUES
('Mechanical Design Engineer', 'Mechanical', 'SolidWorks, AutoCAD, GD&T'),
('Manufacturing Engineer', 'Mechanical', 'Production, Lean, CNC'),
('Quality Engineer', 'Mechanical', 'Six Sigma, SPC, QA Tools'),
('Maintenance Engineer', 'Mechanical', 'Hydraulics, Pneumatics'),
('CAD Engineer', 'Mechanical', 'CATIA, Creo, SolidWorks'),
('CAE Analyst', 'Mechanical', 'ANSYS, FEA'),
('Thermal Engineer', 'Mechanical', 'Heat Transfer, CFD'),
('HVAC Engineer', 'Mechanical', 'HVAC Design, Load Calculations'),
('Automotive Engineer', 'Mechanical', 'Vehicle Systems, CAD'),
('Production Engineer', 'Mechanical', 'Manufacturing, Process Planning');

-- ===================== Robotics & Mechatronics =====================
INSERT INTO roles (role_name, branch, required_skills) VALUES
('Robotics Engineer', 'Robotics & Mechatronics', 'ROS, C++, Sensors'),
('Mechatronics Engineer', 'Robotics & Mechatronics', 'Electronics, Mechanics, Control'),
('Robot Programmer', 'Robotics & Mechatronics', 'ROS, Python, Automation'),
('Industrial Automation Engineer', 'Robotics & Mechatronics', 'PLC, SCADA, Robotics'),
('Autonomous Systems Engineer', 'Robotics & Mechatronics', 'SLAM, Computer Vision'),
('Drone Engineer', 'Robotics & Mechatronics', 'Flight Controllers, Sensors'),
('Computer Vision Engineer', 'Robotics & Mechatronics', 'OpenCV, Deep Learning'),
('AI Robotics Engineer', 'Robotics & Mechatronics', 'ROS, Machine Learning, Embedded Systems');

-- ===================== Civil =====================
INSERT INTO roles (role_name, branch, required_skills) VALUES
('Structural Engineer', 'Civil', 'STAAD Pro, RCC Design'),
('Site Engineer', 'Civil', 'Construction, Surveying'),
('Transportation Engineer', 'Civil', 'Highway Design, Traffic Analysis'),
('Geotechnical Engineer', 'Civil', 'Soil Mechanics, Foundation Design'),
('Environmental Engineer', 'Civil', 'Water Treatment, Pollution Control'),
('Survey Engineer', 'Civil', 'Total Station, GIS'),
('BIM Engineer', 'Civil', 'Revit, BIM Modeling'),
('Construction Planning Engineer', 'Civil', 'Primavera, MS Project');

-- ===================== Biotech / Biomedical =====================
INSERT INTO roles (role_name, branch, required_skills) VALUES
('Biotech Research Associate', 'Biotech/Biomedical', 'Molecular Biology, Lab Techniques'),
('Biomedical Engineer', 'Biotech/Biomedical', 'Medical Devices, Electronics'),
('Bioinformatics Engineer', 'Biotech/Biomedical', 'Python, Genomics, Data Analysis'),
('Clinical Data Analyst', 'Biotech/Biomedical', 'Statistics, SQL'),
('Bioprocess Engineer', 'Biotech/Biomedical', 'Fermentation, Bioreactors'),
('Genetic Engineering Associate', 'Biotech/Biomedical', 'DNA Techniques, RNA Techniques'),
('Medical Imaging Engineer', 'Biotech/Biomedical', 'Signal Processing, Imaging'),
('Regulatory Affairs Associate', 'Biotech/Biomedical', 'Documentation, Compliance');

-- ===================== Chemical =====================
INSERT INTO roles (role_name, branch, required_skills) VALUES
('Process Engineer', 'Chemical', 'Process Design, Simulation'),
('Plant Engineer', 'Chemical', 'Operations, Safety'),
('Petrochemical Engineer', 'Chemical', 'Refinery Processes'),
('Safety Engineer', 'Chemical', 'HAZOP, Risk Analysis'),
('Process Control Engineer', 'Chemical', 'Instrumentation, Control'),
('Materials Engineer', 'Chemical', 'Material Testing, Metallurgy');

-- ===================== Aerospace =====================
INSERT INTO roles (role_name, branch, required_skills) VALUES
('Aerospace Design Engineer', 'Aerospace', 'CATIA, Aerodynamics'),
('Aircraft Maintenance Engineer', 'Aerospace', 'Aircraft Systems'),
('Propulsion Engineer', 'Aerospace', 'Thermodynamics, Engines'),
('Avionics Engineer', 'Aerospace', 'Embedded Systems, Communication'),
('Flight Test Engineer', 'Aerospace', 'Data Acquisition, Analysis'),
('Space Systems Engineer', 'Aerospace', 'Orbital Mechanics, Simulation');

-- ===================== Industrial =====================
INSERT INTO roles (role_name, branch, required_skills) VALUES
('Industrial Engineer', 'Industrial', 'Lean, Six Sigma'),
('Supply Chain Analyst', 'Industrial', 'Excel, ERP, Analytics'),
('Operations Engineer', 'Industrial', 'Production Planning'),
('ERP Consultant', 'Industrial', 'SAP, Business Processes'),
('Logistics Engineer', 'Industrial', 'Inventory, Transportation'),
('Procurement Engineer', 'Industrial', 'Vendor Management, Costing');

-- ===================== Emerging / Interdisciplinary =====================
INSERT INTO roles (role_name, branch, required_skills) VALUES
('AR/VR Developer', 'Emerging/Interdisciplinary', 'Unity, C#, 3D'),
('Digital Twin Engineer', 'Emerging/Interdisciplinary', 'Simulation, IoT, Data'),
('Sustainability Engineer', 'Emerging/Interdisciplinary', 'Energy Analysis, ESG'),
('Smart Manufacturing Engineer', 'Emerging/Interdisciplinary', 'IoT, Automation, Analytics'),
('Edge AI Engineer', 'Emerging/Interdisciplinary', 'Embedded AI, TensorFlow Lite'),
('Quantum Computing Researcher', 'Emerging/Interdisciplinary', 'Linear Algebra, Quantum Basics'),
('Digital Transformation Consultant', 'Emerging/Interdisciplinary', 'Cloud, Analytics, Process'),
('Technical Product Engineer', 'Emerging/Interdisciplinary', 'Requirements, APIs, Communication');
