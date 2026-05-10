package com.example.health

data class Scheme(
    val id: String,
    val name: String,
    val description: String,
    val requiredDocuments: List<String>,
    val eligibilityCriteria: (UserProfile) -> Boolean
)

data class Hospital(
    val name: String,
    val district: String,
    val schemes: List<String>,
    val contactInfo: String,
    val location: String,
    val website: String? = null,
    val email: String? = null
)

data class UserProfile(
    val income: Int = 0,
    val occupation: String = "",
    val isBPL: Boolean = false,
    val familySize: Int = 0,
    val district: String = ""
)

val SampleSchemes = listOf(
    Scheme(
        id = "AB-PMJAY",
        name = "Ayushman Bharat (PM-JAY)",
        description = "Provides health cover of Rs. 5 lakhs per family per year for secondary and tertiary care hospitalization.",
        requiredDocuments = listOf("Aadhaar Card", "BPL Card / Ration Card", "Income Certificate"),
        eligibilityCriteria = { profile -> profile.isBPL || profile.income < 100000 }
    ),
    Scheme(
        id = "JSY",
        name = "Janani Suraksha Yojana",
        description = "A safe motherhood intervention under the National Health Mission.",
        requiredDocuments = listOf("Aadhaar Card", "Bank Account Details", "MCH Card"),
        eligibilityCriteria = { profile -> true }
    ),
    Scheme(
        id = "PMSSY",
        name = "PM Swasthya Suraksha Yojana",
        description = "Aims at correcting regional imbalances in the availability of affordable/reliable tertiary healthcare services.",
        requiredDocuments = listOf("Aadhaar Card"),
        eligibilityCriteria = { profile -> true }
    )
)

val SampleHospitals = listOf(
    Hospital(
        name = "Kamareddy Hospital",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "08472256163",
        location = "#9, Vasanth Nagar, Opp. Govt. ITI College, Bus Stand Road Kalaburagi - 585 102",
        website = "http://kamareddyhospitalgulbarga.com"
    ),
    Hospital(
        name = "Medicare Multispeciality Hospital",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY", "JSY"),
        contactInfo = "09141363388",
        location = "Darga Rd, Bapu Nagar, Maktampura, Kalaburagi, Karnataka 585101"
    ),
    Hospital(
        name = "Nishty Heart Centre",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "08472232596",
        location = "#15 & 16, Lahoti Enclave, Aiwan-E-Shahi Road Kalaburagi, Kalaburagi, Karnataka 585102",
        website = "http://www.nistyheartcentre.com"
    ),
    Hospital(
        name = "Rudrawadi Hospital",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "09972222616",
        location = "Old Jewargi Rd, Balaji Nagar, Kalaburagi, Karnataka 585102"
    ),
    Hospital(
        name = "Sangameshwar Hospital",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "08472222435",
        location = "M.S.K. Mill Road, Gulbarga, Kalaburagi, Karnataka 585102"
    ),
    Hospital(
        name = "Sri Jayadeva Institute of Cardiovascular Sciences & Research",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "08472230500",
        location = "GIMS Campus, Sedam Road Kalaburagi, Karnataka, India"
    ),
    Hospital(
        name = "SUNRISE MULTISPECIALITY HOSPITAL",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "08472272777",
        location = "Vasanth Nagar, Nagargum, Kalaburagi, Karnataka 585102"
    ),
    Hospital(
        name = "United Hospital Gulbarga",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "08472225006",
        location = "1-43/A, Opp. Siddarth Law College, Court Road, Near S.V.P Chowk, Kalaburagi, Kalaburagi, Karnataka 585102"
    ),
    Hospital(
        name = "Vaatsalya Hospital",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "08472222299",
        location = "RTO Circle, Road,, SH10, Kalaburagi, Karnataka"
    ),
    Hospital(
        name = "Bahmani Hospital",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "08472221825",
        location = "Khonialawa, Mominpura, Kalaburagi, Karnataka 585104"
    ),
    Hospital(
        name = "Banale Hospital",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "09663418290",
        location = "Ganesh Market, Khuba Plot, Brhampur, Gulburga, Karnataka 585105"
    ),
    Hospital(
        name = "Basaveshwara Hospital",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY", "JSY"),
        contactInfo = "08472247955",
        location = "Basaveshwar Teaching & General Hospital, Rajapur, Sedam Road, Kalaburagi 585105"
    ),
    Hospital(
        name = "Chirayu Hospital Kalaburgi",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "08472241717",
        location = "Court Road, Opp Gescom Office, Kalaburagi, Karnataka 585102",
        email = "chirayugulbarga@gmail.com",
        website = "http://chirayuhealth.com"
    ),
    Hospital(
        name = "Dhanvantri Hospital",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "09980759148",
        location = "New Jewargi Rd, Kotnoor, Kalaburagi, Karnataka 585102"
    ),
    Hospital(
        name = "District Government Hospital",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY", "JSY", "PMSSY"),
        contactInfo = "08472278644",
        location = "Kuvempu Nagar, Kalaburagi, Karnataka 585105"
    ),
    Hospital(
        name = "ESIC hospital, gulbarga",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "08472265548",
        location = "Gulbarga University, Jnana Ganga, Kalnoor, Kalaburagi, Karnataka 585106"
    ),
    Hospital(
        name = "Gulbarga Heart Foundation and Research Centre",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "08472689191",
        location = "STBT Cross, Kalaburagi, Karnataka 585101"
    ),
    Hospital(
        name = "HCG Cancer Center, Gulbarga",
        district = "Kalaburagi",
        schemes = listOf("AB-PMJAY"),
        contactInfo = "08472661000",
        location = "No.1-10/A, 1-10 ,Khuba Plot, Brhampur, Kalaburagi, Karnataka 585105"
    ),
    Hospital(
        name = "Homeocare International | Homeopathy Clinic – Gulbarga",
        district = "Kalaburagi",
        schemes = listOf(),
        contactInfo = "9550003388",
        location = "1st floor, Kandoor Shopping Mall, Timmapuri chowk(Sardar Vallabhai Patel Circle), Station Main Road, Gulbarga-585102, Karnataka, INDIA.",
        website = "http://www.homeocare.in"
    )
)
