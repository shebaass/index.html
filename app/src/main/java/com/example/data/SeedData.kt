package com.example.data

import com.example.model.CityId
import com.example.model.CityMetadata
import com.example.model.CommunityEvent
import com.example.model.HomeyProfile
import com.example.model.LocalLifeline
import com.example.model.ResourceCategory
import com.example.model.ResourceSpot
import com.example.model.UpliftQuote

object SeedData {

  val upliftQuotes: List<UpliftQuote> =
    listOf(
      UpliftQuote(
        textEn =
          "You have survived 100% of your hardest days so far. Take it one hour, one breath, one step at a time.",
        authorEn = "— Community Affirmation",
        textEs =
          "Has sobrevivido al 100% de tus días más difíciles hasta hoy. Ve hora por hora, respiro por respiro, paso a paso.",
        authorEs = "— Afirmación Comunitaria",
      ),
      UpliftQuote(
        textEn =
          "Hope is being able to see that there is light despite all of the darkness.",
        authorEn = "— Desmond Tutu",
        textEs = "La esperanza es poder ver que hay luz a pesar de toda la oscuridad.",
        authorEs = "— Desmond Tutu",
      ),
      UpliftQuote(
        textEn =
          "You are worthy of warmth, safety, dignity, and people who truly have your back.",
        authorEn = "— Hook Me Up Homey",
        textEs =
          "Mereces calor, seguridad, dignidad y personas que realmente te respalden.",
        authorEs = "— Hook Me Up Homey",
      ),
      UpliftQuote(
        textEn = "Nothing can dim the light that shines from within.",
        authorEn = "— Maya Angelou",
        textEs = "Nada puede apagar la luz que brilla desde tu interior.",
        authorEs = "— Maya Angelou",
      ),
      UpliftQuote(
        textEn = "Every storm runs out of rain. Better chapters are still ahead of you.",
        authorEn = "— Maya Angelou",
        textEs = "Toda tormenta se queda sin lluvia. Mejores capítulos aún están por venir.",
        authorEs = "— Maya Angelou",
      ),
    )

  val cityMetadata: Map<CityId, CityMetadata> =
    mapOf(
      CityId.SF to
        CityMetadata(
          cityId = CityId.SF,
          sosPromptEn = "Need shelter or urgent help in SF?",
          sosPromptEs = "¿Necesitas refugio o ayuda en SF?",
          sosNumber = "311",
          sosActionEn = "Call 311",
          sosActionEs = "Llama 311",
          localLifelines =
            listOf(
              LocalLifeline(
                "SF Shelter & Homeless Services (311)",
                "311",
                "24/7 shelter bed requests & navigation",
              ),
              LocalLifeline(
                "SF Shelter Crisis Line",
                "628-652-8000",
                "Direct line for SF shelter reservations",
              ),
            ),
        ),
      CityId.LA to
        CityMetadata(
          cityId = CityId.LA,
          sosPromptEn = "Need shelter or outreach in LA?",
          sosPromptEs = "¿Necesitas refugio o ayuda en LA?",
          sosNumber = "211",
          sosActionEn = "Call 211 LA",
          sosActionEs = "Llama 211 LA",
          localLifelines =
            listOf(
              LocalLifeline("211 LA County", "211", "24/7 shelter, food & Access Centers"),
              LocalLifeline(
                "211 LA Toll-Free",
                "800-399-6993",
                "Direct 24/7 LA County helpline (EN/ES)",
              ),
            ),
        ),
      CityId.LV to
        CityMetadata(
          cityId = CityId.LV,
          sosPromptEn = "Need cooling, shelter, or food in Vegas?",
          sosPromptEs = "¿Necesitas refugio, agua o comida en Vegas?",
          sosNumber = "211",
          sosActionEn = "Call NV 211",
          sosActionEs = "Llama NV 211",
          localLifelines =
            listOf(
              LocalLifeline(
                "Courtyard Homeless Resource Center",
                "702-229-6117",
                "24/7 navigation center & pet kennel",
              ),
              LocalLifeline("NPHY Youth Crisis Line", "702-383-1332", "Unhoused youth support"),
            ),
        ),
      CityId.SEA to
        CityMetadata(
          cityId = CityId.SEA,
          sosPromptEn = "Need shelter or family help in Seattle?",
          sosPromptEs = "¿Necesitas refugio o ayuda en Seattle?",
          sosNumber = "211",
          sosActionEn = "Call WA 211",
          sosActionEs = "Llama WA 211",
          localLifelines =
            listOf(
              LocalLifeline(
                "Mary's Place 24/7 Family Intake",
                "206-245-1026",
                "Emergency shelter for families & kids",
              ),
              LocalLifeline("King County 211", "211", "24/7 shelter & food banks"),
            ),
        ),
      CityId.DEN to
        CityMetadata(
          cityId = CityId.DEN,
          sosPromptEn = "Need shelter or warming help in Denver?",
          sosPromptEs = "¿Necesitas refugio o calor en Denver?",
          sosNumber = "303-295-3366",
          sosActionEn = "Connection Ctr",
          sosActionEs = "Centro Conexión",
          localLifelines =
            listOf(
              LocalLifeline(
                "Denver Connection Center",
                "303-295-3366",
                "Shelter & cold-weather access (or text INDOORS to 67283)",
              ),
              LocalLifeline("Colorado 211", "211", "24/7 statewide resources"),
            ),
        ),
      CityId.CHI to
        CityMetadata(
          cityId = CityId.CHI,
          sosPromptEn = "Need shelter or warming in Chicago?",
          sosPromptEs = "¿Necesitas refugio o calor en Chicago?",
          sosNumber = "311",
          sosActionEn = "Call Chi 311",
          sosActionEs = "Llama 311",
          localLifelines =
            listOf(
              LocalLifeline("Chicago 311", "311", "24/7 shelter & warming centers"),
              LocalLifeline(
                "Night Ministry Youth Line",
                "877-286-2523",
                "24/7 shelter line for youth 18–25",
              ),
            ),
        ),
      CityId.HOU to
        CityMetadata(
          cityId = CityId.HOU,
          sosPromptEn = "Need showers, meals, or shelter in Houston?",
          sosPromptEs = "¿Necesitas duchas, comida o refugio en Houston?",
          sosNumber = "211",
          sosActionEn = "Call TX 211",
          sosActionEs = "Llama TX 211",
          localLifelines =
            listOf(
              LocalLifeline(
                "Texas 211 (Houston)",
                "211",
                "24/7 shelter & The Way Home referrals",
              ),
              LocalLifeline(
                "Montrose 24-Hr LGBT Helpline",
                "713-529-3211",
                "24/7 crisis & survivor support",
              ),
            ),
        ),
      CityId.ATL to
        CityMetadata(
          cityId = CityId.ATL,
          sosPromptEn = "Need shelter or clinic help in Atlanta?",
          sosPromptEs = "¿Necesitas refugio o clínica en Atlanta?",
          sosNumber = "211",
          sosActionEn = "Call GA 211",
          sosActionEs = "Llama GA 211",
          localLifelines =
            listOf(
              LocalLifeline("United Way Atlanta 211", "211", "24/7 shelter & food referrals"),
              LocalLifeline(
                "Lost-n-Found Youth 24/7",
                "678-856-7824",
                "Dial ext. 201 (ages 18–25)",
              ),
            ),
        ),
      CityId.MIA to
        CityMetadata(
          cityId = CityId.MIA,
          sosPromptEn = "Need emergency shelter in Miami-Dade?",
          sosPromptEs = "¿Necesitas refugio de emergencia en Miami-Dade?",
          sosNumber = "877-994-4357",
          sosActionEn = "Homeless Line",
          sosActionEs = "Línea Ayuda",
          localLifelines =
            listOf(
              LocalLifeline(
                "Miami-Dade Homeless Helpline",
                "877-994-4357",
                "24/7 county shelter & outreach (EN/ES)",
              ),
              LocalLifeline("Pridelines LGBTQ+ Youth", "305-571-9601", "Youth shelter & drop-in"),
            ),
        ),
      CityId.NYC to
        CityMetadata(
          cityId = CityId.NYC,
          sosPromptEn = "Need shelter or legal help in NYC?",
          sosPromptEs = "¿Necesitas refugio o ayuda en NYC?",
          sosNumber = "311",
          sosActionEn = "Call NYC 311",
          sosActionEs = "Llama NYC 311",
          localLifelines =
            listOf(
              LocalLifeline("NYC 311 (24/7 Shelter)", "311", "Adult, women's & family shelter intake"),
              LocalLifeline(
                "Coalition for the Homeless Crisis Line",
                "888-358-2384",
                "Help if denied shelter",
              ),
            ),
        ),
    )

  val resources: List<ResourceSpot> =
    listOf(
      // San Francisco
      ResourceSpot(
        id = "sf-tg",
        cityId = CityId.SF,
        name = "TGIJP (Black Trans Cultural Center)",
        categories =
          listOf(
            ResourceCategory.TRANS_LGBTQ,
            ResourceCategory.PAPERWORK,
            ResourceCategory.SHELTER,
          ),
        address = "131 Franklin St, San Francisco, CA 94102",
        phone = "415-554-8491",
        hoursAndInfo = "Mon 10am–6pm, Tue 10am–8pm (info@tgijp.org).",
        tags = listOf("TGI & Black Trans centered", "Housing & Re-Entry", "Name & Gender ID clinics"),
        baseUpvotes = 44,
        baseDownvotes = 0,
      ),
      ResourceSpot(
        id = "sf-tt",
        cityId = CityId.SF,
        name = "Trans:Thrive Drop-In (SF Community Health)",
        categories =
          listOf(
            ResourceCategory.TRANS_LGBTQ,
            ResourceCategory.HYGIENE,
            ResourceCategory.FOOD,
            ResourceCategory.PAPERWORK,
          ),
        address = "1460 Pine St, San Francisco, CA 94109",
        phone = "415-292-3400",
        hoursAndInfo = "Drop-In M–F 2–4:30pm (Medical: 415-292-3420).",
        tags = listOf("Trans & GNC safe space", "Snacks, clothes & computers", "Case mgmt & HRT"),
        baseUpvotes = 49,
        baseDownvotes = 1,
      ),
      ResourceSpot(
        id = "sf-1",
        cityId = CityId.SF,
        name = "GLIDE Daily Free Meals & Walk-In Center",
        categories =
          listOf(ResourceCategory.FOOD, ResourceCategory.HYGIENE, ResourceCategory.PAPERWORK),
        address = "330 Ellis St, San Francisco, CA 94102",
        phone = "415-674-6012",
        hoursAndInfo = "Meals daily: 7:30am, 11:30am, 4pm. Walk-In M–F 8:30am–5pm.",
        tags = listOf("No ID for meals", "DMV ID vouchers", "Hygiene & blankets"),
        baseUpvotes = 42,
        baseDownvotes = 2,
      ),
      ResourceSpot(
        id = "sf-2",
        cityId = CityId.SF,
        name = "St. Anthony's Dining Room & Resource Center",
        categories =
          listOf(ResourceCategory.FOOD, ResourceCategory.PAPERWORK, ResourceCategory.HYGIENE),
        address = "121 Golden Gate Ave, San Francisco, CA 94102",
        phone = "415-592-2855",
        hoursAndInfo = "Meals daily 7am & 10am–1:30pm. Drop-in M/Tu/Th/F.",
        tags = listOf("Hot meals daily", "Free clothes & tech lab", "Benefits & IDs"),
        baseUpvotes = 38,
        baseDownvotes = 1,
      ),
      ResourceSpot(
        id = "sf-3",
        cityId = CityId.SF,
        name = "A Woman's Place (24/7 Drop-In)",
        categories =
          listOf(
            ResourceCategory.SHELTER,
            ResourceCategory.WOMEN_YOUTH,
            ResourceCategory.HYGIENE,
            ResourceCategory.TRANS_LGBTQ,
          ),
        address = "1049 Howard St, San Francisco, CA 94103",
        phone = "415-293-7360",
        hoursAndInfo = "Open 24/7.",
        tags = listOf("Cis & Trans women", "24/7 safe space", "Showers & support"),
        baseUpvotes = 24,
        baseDownvotes = 0,
      ),
      ResourceSpot(
        id = "sf-4",
        cityId = CityId.SF,
        name = "SF Homeless Shelter Helpline (311)",
        categories = listOf(ResourceCategory.SHELTER),
        address = "Citywide Access Points, San Francisco, CA",
        phone = "628-652-8000",
        hoursAndInfo = "24/7 Shelter & Navigation Helpline.",
        tags = listOf("Shelter beds", "Call 311 or 628-652-8000"),
        baseUpvotes = 31,
        baseDownvotes = 4,
      ),
      // Los Angeles
      ResourceSpot(
        id = "la-lg",
        cityId = CityId.LA,
        name = "Los Angeles LGBT Center (Youth & Trans)",
        categories =
          listOf(
            ResourceCategory.TRANS_LGBTQ,
            ResourceCategory.WOMEN_YOUTH,
            ResourceCategory.FOOD,
            ResourceCategory.HYGIENE,
            ResourceCategory.SHELTER,
          ),
        address = "1118 N. McCadden Pl, Los Angeles, CA 90038",
        phone = "323-860-2280",
        hoursAndInfo =
          "Youth (16–24) M–F 8am–7pm, Sat–Sun 8am–2pm. Trans* Lounge: 1125 N. McCadden.",
        tags = listOf("Meals, showers & laundry", "Housing navigation", "Legal & Trans* Lounge"),
        baseUpvotes = 41,
        baseDownvotes = 1,
      ),
      ResourceSpot(
        id = "la-1",
        cityId = CityId.LA,
        name = "The Midnight Mission",
        categories =
          listOf(
            ResourceCategory.FOOD,
            ResourceCategory.SHELTER,
            ResourceCategory.HYGIENE,
            ResourceCategory.WOMEN_YOUTH,
          ),
        address = "601 S. San Pedro St, Los Angeles, CA 90014",
        phone = "213-624-9258",
        hoursAndInfo = "Daily meals; bed line-up 7am (call ahead).",
        tags = listOf("Daily meals", "Public showers", "Women's crisis housing"),
        baseUpvotes = 46,
        baseDownvotes = 3,
      ),
      ResourceSpot(
        id = "la-2",
        cityId = CityId.LA,
        name = "Downtown Women's Center (DWC)",
        categories =
          listOf(
            ResourceCategory.FOOD,
            ResourceCategory.HYGIENE,
            ResourceCategory.WOMEN_YOUTH,
            ResourceCategory.PAPERWORK,
          ),
        address = "442 S. San Pedro St, Los Angeles, CA 90013",
        phone = "213-680-0600",
        hoursAndInfo = "M–F 6am–4pm, Sat–Sun 7am–3pm.",
        tags = listOf("Women & gender-diverse", "Showers & mail", "Health clinic"),
        baseUpvotes = 39,
        baseDownvotes = 1,
      ),
      ResourceSpot(
        id = "la-3",
        cityId = CityId.LA,
        name = "211 LA / LAHSA Access Centers",
        categories = listOf(ResourceCategory.SHELTER, ResourceCategory.PAPERWORK),
        address = "Countywide Access Centers, Los Angeles, CA",
        phone = "800-399-6993",
        hoursAndInfo = "Open 24/7 (English / Español).",
        tags = listOf("24/7 referrals", "Interim housing"),
        baseUpvotes = 35,
        baseDownvotes = 2,
      ),
      // Las Vegas
      ResourceSpot(
        id = "lv-c",
        cityId = CityId.LV,
        name = "The LGBTQ+ Center of Las Vegas",
        categories =
          listOf(
            ResourceCategory.TRANS_LGBTQ,
            ResourceCategory.FOOD,
            ResourceCategory.HYGIENE,
            ResourceCategory.PAPERWORK,
          ),
        address = "401 S. Maryland Pkwy, Las Vegas, NV 89101",
        phone = "702-733-9800",
        hoursAndInfo =
          "M–F 10am–7pm. Wed Pantry 9–11:30am. Switch Closet Fri 12–2 & 3–6pm.",
        tags = listOf("Trans & LGBTQ+ hub", "Wed food pantry", "Gender-affirming clothes"),
        baseUpvotes = 34,
        baseDownvotes = 0,
      ),
      ResourceSpot(
        id = "lv-1",
        cityId = CityId.LV,
        name = "Courtyard Homeless Resource Center",
        categories =
          listOf(
            ResourceCategory.SHELTER,
            ResourceCategory.HYGIENE,
            ResourceCategory.PETS,
            ResourceCategory.PAPERWORK,
          ),
        address = "314 Foremaster Ln, Las Vegas, NV 89101",
        phone = "702-229-6117",
        hoursAndInfo = "Open 24/7.",
        tags = listOf("Low-barrier 24/7", "Pet kennel / Pets OK", "Showers & laundry"),
        baseUpvotes = 51,
        baseDownvotes = 3,
      ),
      ResourceSpot(
        id = "lv-2",
        cityId = CityId.LV,
        name = "The Shade Tree (Women, Kids & Pets)",
        categories =
          listOf(ResourceCategory.SHELTER, ResourceCategory.WOMEN_YOUTH, ResourceCategory.PETS),
        address = "1 W. Owens Ave, North Las Vegas, NV 89030",
        phone = "702-385-0072",
        hoursAndInfo = "24-hour emergency shelter.",
        tags = listOf("Women & children", "Pets allowed", "24/7 shelter"),
        baseUpvotes = 36,
        baseDownvotes = 1,
      ),
      ResourceSpot(
        id = "lv-3",
        cityId = CityId.LV,
        name = "Nevada Partnership for Homeless Youth",
        categories =
          listOf(ResourceCategory.WOMEN_YOUTH, ResourceCategory.FOOD, ResourceCategory.HYGIENE),
        address = "4981 Shirley St, Las Vegas, NV 89119",
        phone = "702-383-1332",
        hoursAndInfo = "Youth Drop-In & Safe Place (12–24).",
        tags = listOf("Youth support", "Showers & food"),
        baseUpvotes = 22,
        baseDownvotes = 0,
      ),
      // Seattle
      ResourceSpot(
        id = "sea-1",
        cityId = CityId.SEA,
        name = "DESC Main Office & Lew Middleton Drop-In",
        categories =
          listOf(
            ResourceCategory.SHELTER,
            ResourceCategory.HYGIENE,
            ResourceCategory.FOOD,
            ResourceCategory.PAPERWORK,
            ResourceCategory.PETS,
          ),
        address = "515 Third Ave, Seattle, WA 98104",
        phone = "206-464-1570",
        hoursAndInfo = "Drop-In M–F 9am–2pm; Walk-in Clinic daily 9am–11pm.",
        tags = listOf("Peer Counselors", "Showers & meals", "Service animals OK"),
        baseUpvotes = 37,
        baseDownvotes = 1,
      ),
      ResourceSpot(
        id = "sea-2",
        cityId = CityId.SEA,
        name = "Mary's Place (Women & Families)",
        categories =
          listOf(
            ResourceCategory.SHELTER,
            ResourceCategory.WOMEN_YOUTH,
            ResourceCategory.FOOD,
            ResourceCategory.PETS,
          ),
        address = "1830 9th Ave, Seattle, WA 98101",
        phone = "206-245-1026",
        hoursAndInfo = "24/7 Family Intake: 206-245-1026.",
        tags = listOf("Women & families", "Pets welcome", "3 meals/day"),
        baseUpvotes = 44,
        baseDownvotes = 2,
      ),
      ResourceSpot(
        id = "sea-3",
        cityId = CityId.SEA,
        name = "Ingersoll Gender Center",
        categories =
          listOf(ResourceCategory.TRANS_LGBTQ, ResourceCategory.PAPERWORK, ResourceCategory.FOOD),
        address = "911 E Pike St #221, Seattle, WA 98122",
        phone = "206-849-7859",
        hoursAndInfo = "Peer support & aid navigation.",
        tags = listOf("By & for Trans/GNC", "Peer groups"),
        baseUpvotes = 32,
        baseDownvotes = 0,
      ),
      ResourceSpot(
        id = "sea-4",
        cityId = CityId.SEA,
        name = "Lambert House (LGBTQ+ Youth 11–22)",
        categories =
          listOf(ResourceCategory.TRANS_LGBTQ, ResourceCategory.WOMEN_YOUTH, ResourceCategory.FOOD),
        address = "1818 15th Ave, Seattle, WA 98122",
        phone = "206-322-2515",
        hoursAndInfo = "Drop-in M–F 4–9:30pm.",
        tags = listOf("LGBTQ+ youth", "Meals & referrals"),
        baseUpvotes = 26,
        baseDownvotes = 1,
      ),
      // Denver
      ResourceSpot(
        id = "den-1",
        cityId = CityId.DEN,
        name = "St. Francis Center (Day Shelter)",
        categories =
          listOf(
            ResourceCategory.HYGIENE,
            ResourceCategory.PAPERWORK,
            ResourceCategory.SHELTER,
            ResourceCategory.FOOD,
          ),
        address = "2323 Curtis St, Denver, CO 80205",
        phone = "303-297-1576",
        hoursAndInfo = "M/Tu/Th/F 7am–3pm, Wed 7am–1pm, Sat–Sun 7am–2pm.",
        tags = listOf("Showers, mail & storage", "Monthly DMV2GO IDs"),
        baseUpvotes = 47,
        baseDownvotes = 1,
      ),
      ResourceSpot(
        id = "den-2",
        cityId = CityId.DEN,
        name = "Urban Peak (Youth 12–24)",
        categories =
          listOf(
            ResourceCategory.SHELTER,
            ResourceCategory.WOMEN_YOUTH,
            ResourceCategory.FOOD,
            ResourceCategory.PAPERWORK,
          ),
        address = "1630 S. Acoma St, Denver, CO 80223",
        phone = "303-974-2900",
        hoursAndInfo = "24/7 youth shelter (303-974-2908).",
        tags = listOf("Youth 12–24", "Meals & medical"),
        baseUpvotes = 31,
        baseDownvotes = 0,
      ),
      ResourceSpot(
        id = "den-3",
        cityId = CityId.DEN,
        name = "The Center on Colfax",
        categories = listOf(ResourceCategory.TRANS_LGBTQ, ResourceCategory.PAPERWORK),
        address = "1301 E. Colfax Ave, Denver, CO 80218",
        phone = "303-733-7743",
        hoursAndInfo = "Lobby M–F 10am–8pm.",
        tags = listOf("LGBTQ+ & Trans support", "Peer groups"),
        baseUpvotes = 28,
        baseDownvotes = 1,
      ),
      ResourceSpot(
        id = "den-4",
        cityId = CityId.DEN,
        name = "The Delores Project (Women/Trans/NB)",
        categories =
          listOf(
            ResourceCategory.SHELTER,
            ResourceCategory.WOMEN_YOUTH,
            ResourceCategory.TRANS_LGBTQ,
          ),
        address = "1299 N. Knox Ct, Denver, CO 80204",
        phone = "303-534-5411",
        hoursAndInfo = "Call daily for bed screen (18+).",
        tags = listOf("Women, trans & nonbinary", "Low-barrier shelter"),
        baseUpvotes = 39,
        baseDownvotes = 1,
      ),
      // Chicago
      ResourceSpot(
        id = "chi-1",
        cityId = CityId.CHI,
        name = "Broadway Youth Center (Howard Brown)",
        categories =
          listOf(
            ResourceCategory.TRANS_LGBTQ,
            ResourceCategory.WOMEN_YOUTH,
            ResourceCategory.FOOD,
            ResourceCategory.HYGIENE,
            ResourceCategory.PAPERWORK,
          ),
        address = "1023 W. Irving Park Rd, Chicago, IL 60613",
        phone = "773-388-1600",
        hoursAndInfo = "Youth Drop-In (12–24) M/Tu/Th/F morning–3pm, Wed 1–5pm.",
        tags = listOf("LGBTQ+ & youth 12–24", "Showers, food & ID vouchers"),
        baseUpvotes = 45,
        baseDownvotes = 1,
      ),
      ResourceSpot(
        id = "chi-2",
        cityId = CityId.CHI,
        name = "Pacific Garden Mission",
        categories =
          listOf(ResourceCategory.SHELTER, ResourceCategory.FOOD, ResourceCategory.HYGIENE),
        address = "1458 S. Canal St, Chicago, IL 60607",
        phone = "312-492-9410",
        hoursAndInfo = "Open 24/7 (Men's intake M–F 7:30am).",
        tags = listOf("Overnight shelter", "Hot meals & showers"),
        baseUpvotes = 34,
        baseDownvotes = 3,
      ),
      ResourceSpot(
        id = "chi-3",
        cityId = CityId.CHI,
        name = "The Night Ministry (Bus & Youth)",
        categories =
          listOf(
            ResourceCategory.FOOD,
            ResourceCategory.WOMEN_YOUTH,
            ResourceCategory.HYGIENE,
            ResourceCategory.TRANS_LGBTQ,
          ),
        address = "1110 N. Noble St & Mobile Bus, Chicago, IL",
        phone = "773-784-9000",
        hoursAndInfo = "Health Bus 6 nights/wk; Youth Shelter (18–25): 877-286-2523.",
        tags = listOf("Hot food & healthcare", "Youth 18–25 shelter"),
        baseUpvotes = 41,
        baseDownvotes = 0,
      ),
      ResourceSpot(
        id = "chi-4",
        cityId = CityId.CHI,
        name = "Chicago 311 Shelter & Warming",
        categories = listOf(ResourceCategory.SHELTER),
        address = "Citywide Warming Centers, Chicago, IL",
        phone = "311",
        hoursAndInfo = "24/7 dispatch.",
        tags = listOf("24/7 shelter", "Warming centers"),
        baseUpvotes = 29,
        baseDownvotes = 2,
      ),
      // Houston
      ResourceSpot(
        id = "hou-1",
        cityId = CityId.HOU,
        name = "The Beacon Day Center",
        categories =
          listOf(ResourceCategory.FOOD, ResourceCategory.HYGIENE, ResourceCategory.PAPERWORK),
        address = "1212 Prairie St, Houston, TX 77002",
        phone = "713-220-9737",
        hoursAndInfo = "Thu–Mon 7am–2pm (Closed Tue–Wed). Beacon Law Fri 7am.",
        tags = listOf("Hot meals", "Showers, laundry & Beacon Law"),
        baseUpvotes = 48,
        baseDownvotes = 1,
      ),
      ResourceSpot(
        id = "hou-2",
        cityId = CityId.HOU,
        name = "The Montrose Center (LGBTQ+)",
        categories =
          listOf(
            ResourceCategory.TRANS_LGBTQ,
            ResourceCategory.WOMEN_YOUTH,
            ResourceCategory.PAPERWORK,
            ResourceCategory.SHELTER,
          ),
        address = "401 Branard St, Houston, TX 77006",
        phone = "713-529-0037",
        hoursAndInfo = "M–Th 8am–6:15pm, Fri 8am–5pm. 24-Hr Helpline: 713-529-3211.",
        tags = listOf("Trans & LGBTQ+ support", "Hatch Youth & housing"),
        baseUpvotes = 37,
        baseDownvotes = 0,
      ),
      ResourceSpot(
        id = "hou-3",
        cityId = CityId.HOU,
        name = "Star of Hope — Women & Family",
        categories =
          listOf(ResourceCategory.SHELTER, ResourceCategory.WOMEN_YOUTH, ResourceCategory.FOOD),
        address = "2575 Reed Rd, Houston, TX 77051",
        phone = "713-222-2220",
        hoursAndInfo = "Intake M–F 8am–3:30pm.",
        tags = listOf("Women & families", "Meals & showers"),
        baseUpvotes = 30,
        baseDownvotes = 2,
      ),
      ResourceSpot(
        id = "hou-4",
        cityId = CityId.HOU,
        name = "Star of Hope — Men's Center",
        categories =
          listOf(ResourceCategory.SHELTER, ResourceCategory.FOOD, ResourceCategory.HYGIENE),
        address = "1811 Ruiz St, Houston, TX 77002",
        phone = "713-226-5414",
        hoursAndInfo = "Intake M–F 8am–2pm.",
        tags = listOf("Men's shelter", "Meals & showers"),
        baseUpvotes = 27,
        baseDownvotes = 2,
      ),
      // Atlanta
      ResourceSpot(
        id = "atl-1",
        cityId = CityId.ATL,
        name = "Gateway Center (Coordinated Entry)",
        categories =
          listOf(
            ResourceCategory.SHELTER,
            ResourceCategory.HYGIENE,
            ResourceCategory.PAPERWORK,
            ResourceCategory.FOOD,
          ),
        address = "275 Pryor St SW, Atlanta, GA 30303",
        phone = "404-215-6600",
        hoursAndInfo = "M–F 9am–4pm (Assessments 7am; Showers/Charging M/W/F 8am–1pm).",
        tags = listOf("Coordinated Entry (25+)", "Showers & charging"),
        baseUpvotes = 40,
        baseDownvotes = 2,
      ),
      ResourceSpot(
        id = "atl-2",
        cityId = CityId.ATL,
        name = "Lost-n-Found Youth (LGBTQ+ 18–25)",
        categories =
          listOf(
            ResourceCategory.TRANS_LGBTQ,
            ResourceCategory.WOMEN_YOUTH,
            ResourceCategory.SHELTER,
            ResourceCategory.HYGIENE,
            ResourceCategory.FOOD,
          ),
        address = "2585 Chantilly Dr NE, Atlanta, GA 30324",
        phone = "678-856-7824",
        hoursAndInfo = "24/7 (ext. 201). Drop-in M–Sat 10am–5pm, Sun 10am–3pm.",
        tags = listOf("LGBTQ+ youth 18–25", "Showers, laundry & meals"),
        baseUpvotes = 43,
        baseDownvotes = 0,
      ),
      ResourceSpot(
        id = "atl-3",
        cityId = CityId.ATL,
        name = "Mercy Care Decatur St (Clinic)",
        categories = listOf(ResourceCategory.HYGIENE, ResourceCategory.PAPERWORK),
        address = "424 Decatur St SE, Atlanta, GA 30312",
        phone = "678-843-8600",
        hoursAndInfo = "M–F 7am–5pm (Walk-ins welcome).",
        tags = listOf("Walk-in medical & dental", "No insurance needed"),
        baseUpvotes = 35,
        baseDownvotes = 1,
      ),
      // Miami
      ResourceSpot(
        id = "mia-1",
        cityId = CityId.MIA,
        name = "Camillus House Day Center",
        categories =
          listOf(
            ResourceCategory.FOOD,
            ResourceCategory.SHELTER,
            ResourceCategory.HYGIENE,
            ResourceCategory.PAPERWORK,
          ),
        address = "1603 NW 7th Ave, Miami, FL 33136",
        phone = "305-374-1065",
        hoursAndInfo = "Day Center M–F 8am–5pm (Beds via 877-994-4357).",
        tags = listOf("Meals, showers & clothes", "Bilingual EN/ES"),
        baseUpvotes = 42,
        baseDownvotes = 2,
      ),
      ResourceSpot(
        id = "mia-2",
        cityId = CityId.MIA,
        name = "Pridelines (LGBTQ+ Center)",
        categories =
          listOf(
            ResourceCategory.TRANS_LGBTQ,
            ResourceCategory.WOMEN_YOUTH,
            ResourceCategory.HYGIENE,
            ResourceCategory.FOOD,
            ResourceCategory.SHELTER,
          ),
        address = "1130 Washington Ave, Miami Beach, FL 33139",
        phone = "305-571-9601",
        hoursAndInfo = "M–F 12pm–8pm (Youth shelter access).",
        tags = listOf("LGBTQ+ homeless youth", "Showers, laundry & food"),
        baseUpvotes = 38,
        baseDownvotes = 0,
      ),
      ResourceSpot(
        id = "mia-3",
        cityId = CityId.MIA,
        name = "Lotus House Women's Shelter",
        categories =
          listOf(ResourceCategory.SHELTER, ResourceCategory.WOMEN_YOUTH, ResourceCategory.FOOD),
        address = "217 NW 15th St, Miami, FL 33136",
        phone = "305-438-0556",
        hoursAndInfo = "Call Helpline 877-994-4357 or Lotus House.",
        tags = listOf("Women, youth & families", "Trauma-informed care"),
        baseUpvotes = 35,
        baseDownvotes = 1,
      ),
      // NYC
      ResourceSpot(
        id = "nyc-1",
        cityId = CityId.NYC,
        name = "The Bowery Mission",
        categories =
          listOf(ResourceCategory.FOOD, ResourceCategory.HYGIENE, ResourceCategory.SHELTER),
        address = "227 Bowery, New York, NY 10002",
        phone = "212-674-3456",
        hoursAndInfo = "Daily meals: 8am, 1pm, 5:30pm (No ID). Pantry M–F 9–11am.",
        tags = listOf("3 hot meals daily", "Showers & clothes"),
        baseUpvotes = 54,
        baseDownvotes = 2,
      ),
      ResourceSpot(
        id = "nyc-2",
        cityId = CityId.NYC,
        name = "Ali Forney Center (LGBTQ+ Youth)",
        categories =
          listOf(
            ResourceCategory.TRANS_LGBTQ,
            ResourceCategory.WOMEN_YOUTH,
            ResourceCategory.FOOD,
            ResourceCategory.HYGIENE,
            ResourceCategory.SHELTER,
          ),
        address = "307 W. 38th St, New York, NY 10018",
        phone = "212-206-0574",
        hoursAndInfo = "M–F 8am–8pm, Sat–Sun 10am–6pm (Also 321 W 125th St).",
        tags = listOf("LGBTQ+ youth drop-in", "Meals, showers & housing"),
        baseUpvotes = 48,
        baseDownvotes = 1,
      ),
      ResourceSpot(
        id = "nyc-3",
        cityId = CityId.NYC,
        name = "Coalition for the Homeless",
        categories =
          listOf(ResourceCategory.PAPERWORK, ResourceCategory.FOOD, ResourceCategory.SHELTER),
        address = "129 Fulton St, New York, NY 10038",
        phone = "212-776-2000",
        hoursAndInfo = "M–F 9am–5pm (Crisis Hotline: 888-358-2384).",
        tags = listOf("Right-to-shelter advocacy", "Crisis hotline"),
        baseUpvotes = 39,
        baseDownvotes = 1,
      ),
      ResourceSpot(
        id = "nyc-4",
        cityId = CityId.NYC,
        name = "NYC 30th St Intake / DHS 311",
        categories = listOf(ResourceCategory.SHELTER),
        address = "400 E. 30th St, New York, NY 10016",
        phone = "311",
        hoursAndInfo = "Open 24/7 (Call 311 for Women/Families).",
        tags = listOf("24/7 NYC intake", "Right to shelter"),
        baseUpvotes = 33,
        baseDownvotes = 4,
      ),
    )

  val homeys: List<HomeyProfile> =
    listOf(
      // SF
      HomeyProfile(
        id = "hsf1",
        cityId = CityId.SF,
        name = "Darnell M.",
        colorHex = 0xFF0F766E,
        initials = "DM",
        badge = "Unhoused 2 yrs • Housed 2023",
        neighborhood = "Tenderloin / Civic Ctr",
        skills = listOf("DMV ID Vouchers", "GLIDE & St. Anthony's", "CalFresh"),
        quote =
          "Message me if you want to know which line to stand in or how I got my CA ID fee waived.",
        replies =
          listOf(
            "Hit GLIDE Room 101 early or St. Anthony's for a DMV ID fee-waiver voucher!",
            "SF Main Library on Larkin is great for daytime charging and water.",
          ),
      ),
      HomeyProfile(
        id = "hsf2",
        cityId = CityId.SF,
        name = "Elena R.",
        colorHex = 0xFFEA580C,
        initials = "ER",
        badge = "Peer Mentor • Women & Trans Support",
        neighborhood = "Mission / Tenderloin",
        skills = listOf("Trans:Thrive", "TGIJP clinics", "Español / English"),
        quote =
          "Happy to share Trans:Thrive drop-in hours, TGIJP ID clinics, or chat in English/Español.",
        replies =
          listOf(
            "Trans:Thrive at 1460 Pine St has drop-in M–F 2–4:30pm with snacks, clothes & computers.",
            "TGIJP at 131 Franklin St (415-554-8491) helps with housing & name/gender ID clinics.",
          ),
      ),
      // LA
      HomeyProfile(
        id = "hla1",
        cityId = CityId.LA,
        name = "Carlos V.",
        colorHex = 0xFF1D4ED8,
        initials = "CV",
        badge = "Skid Row survivor • Bilingual Peer",
        neighborhood = "DTLA / Boyle Heights",
        skills = listOf("Access Centers", "Metro tips", "Español"),
        quote =
          "Hit me up to find the closest LAHSA Access Center without crossing the whole city.",
        replies =
          listOf(
            "Call 211 LA (800-399-6993) to find the nearest Access Center!",
            "LA Central Library on 5th St is solid for AC & charging.",
          ),
      ),
      HomeyProfile(
        id = "hla2",
        cityId = CityId.LA,
        name = "Tasha W.",
        colorHex = 0xFF7C3AED,
        initials = "TW",
        badge = "Formerly unhoused • Women's Advocate",
        neighborhood = "DTLA / South LA",
        skills = listOf("DWC", "Mail & phone", "Job prep"),
        quote =
          "Women & gender-diverse folks can use DWC for mail, showers, and regrouping.",
        replies =
          listOf(
            "DWC (442 S. San Pedro) opens at 6am weekdays for breakfast & showers.",
            "Take it one step at a time—I'm right here.",
          ),
      ),
      // LV
      HomeyProfile(
        id = "hlv1",
        cityId = CityId.LV,
        name = "Ray J.",
        colorHex = 0xFFB45309,
        initials = "RJ",
        badge = "Former Courtyard Guest",
        neighborhood = "Downtown / Foremaster",
        skills = listOf("Courtyard tips", "Pets", "Ticket to Home"),
        quote = "Ask anything about the Courtyard—especially if you have a dog.",
        replies =
          listOf(
            "The Courtyard (314 Foremaster) is 24/7 with a pet kennel, showers & laundry!",
            "Ask Courtyard case managers about Ticket to Home travel help.",
          ),
      ),
      HomeyProfile(
        id = "hlv2",
        cityId = CityId.LV,
        name = "Maya S.",
        colorHex = 0xFF0E7490,
        initials = "MS",
        badge = "Peer Mentor • Heat Survival",
        neighborhood = "Las Vegas",
        skills = listOf("Cooling spots", "Women & pets", "Libraries"),
        quote = "Let's connect on free water, A/C libraries, or pet-friendly shelters.",
        replies =
          listOf(
            "Clark County Libraries are great free A/C spots with charging.",
            "The Shade Tree (702-385-0072) takes women and their pets!",
          ),
      ),
      // SEA
      HomeyProfile(
        id = "hsea1",
        cityId = CityId.SEA,
        name = "Devon K.",
        colorHex = 0xFF0F766E,
        initials = "DK",
        badge = "Pioneer Square survivor",
        neighborhood = "Downtown / Cap Hill",
        skills = listOf("ORCA LIFT", "DESC", "Rain gear"),
        quote = "Hit me up for dry library spots or wool sock drops.",
        replies =
          listOf(
            "Seattle Central Library (1000 4th Ave) is warm, dry, and has free charging.",
            "DESC Downtown Clinic at 515 3rd Ave takes walk-ins daily 9am–11pm.",
          ),
      ),
      HomeyProfile(
        id = "hsea2",
        cityId = CityId.SEA,
        name = "Samira H.",
        colorHex = 0xFF7C3AED,
        initials = "SH",
        badge = "Family Advocate",
        neighborhood = "Belltown / Beacon Hill",
        skills = listOf("Mary's Place", "Family shelters", "WIC"),
        quote = "Don't wait till dark—call Mary's Place family intake early.",
        replies =
          listOf(
            "Mary's Place (206-245-1026) is 24/7 and keeps families & pets together!",
            "Tell me your neighborhood and I'll find the nearest hot meal.",
          ),
      ),
      // DEN
      HomeyProfile(
        id = "hden1",
        cityId = CityId.DEN,
        name = "Jules T.",
        colorHex = 0xFF0E7490,
        initials = "JT",
        badge = "Five Points survivor",
        neighborhood = "Five Points / Cap Hill",
        skills = listOf("St. Francis", "DMV2GO", "Cold weather"),
        quote = "St. Francis Center helped me store my bags and get my CO ID.",
        replies =
          listOf(
            "St. Francis Center (2323 Curtis) has showers, mail, charging & DMV2GO!",
            "Text INDOORS to 67283 or call 303-295-3366 during freezes.",
          ),
      ),
      HomeyProfile(
        id = "hden2",
        cityId = CityId.DEN,
        name = "Brianna L.",
        colorHex = 0xFFEA580C,
        initials = "BL",
        badge = "Women & Trans Peer",
        neighborhood = "West Denver / Colfax",
        skills = listOf("Delores Project", "Community Fridges"),
        quote = "Denver has 24/7 Community Fridges if you're hungry late.",
        replies =
          listOf(
            "Check Denver Community Fridges (like 2758 Welton St) 24/7!",
            "Call The Delores Project (303-534-5411) daily for beds.",
          ),
      ),
      // CHI
      HomeyProfile(
        id = "hchi1",
        cityId = CityId.CHI,
        name = "Andre B.",
        colorHex = 0xFF1D4ED8,
        initials = "AB",
        badge = "West Side survivor",
        neighborhood = "Loop / Uptown",
        skills = listOf("Warming centers", "Night Ministry", "Libraries"),
        quote = "Ask me which warming centers stay open late or where the bus stops.",
        replies =
          listOf(
            "Call 311 for the nearest open bed or 24-hr warming center.",
            "Night Ministry also visits Harold Washington Library (400 S State) 2nd/4th Mon!",
          ),
      ),
      HomeyProfile(
        id = "hchi2",
        cityId = CityId.CHI,
        name = "Nadia P.",
        colorHex = 0xFF7C3AED,
        initials = "NP",
        badge = "LGBTQ+ Youth Peer",
        neighborhood = "Uptown / Lakeview",
        skills = listOf("Broadway Youth Ctr", "ID vouchers"),
        quote = "Broadway Youth Center off Sheridan Red Line saved me.",
        replies =
          listOf(
            "Take the Red Line to Sheridan and walk to 1023 W Irving Park Rd!",
            "Let me know what neighborhood you're in.",
          ),
      ),
      // HOU
      HomeyProfile(
        id = "hhou1",
        cityId = CityId.HOU,
        name = "Terrence G.",
        colorHex = 0xFFB45309,
        initials = "TG",
        badge = "Downtown survivor",
        neighborhood = "Downtown / Midtown",
        skills = listOf("The Beacon", "Beacon Law", "Project Access Bus"),
        quote = "The Beacon on Prairie St was my anchor—lunch, laundry & legal help.",
        replies =
          listOf(
            "Hit The Beacon (1212 Prairie) Thu–Mon early; Fridays 7am for Beacon Law!",
            "Watch for the free Project Access Bus between shelters.",
          ),
      ),
      HomeyProfile(
        id = "hhou2",
        cityId = CityId.HOU,
        name = "Valeria C.",
        colorHex = 0xFF0F766E,
        initials = "VC",
        badge = "Bilingual LGBTQ+ Peer",
        neighborhood = "Montrose / Downtown",
        skills = listOf("Montrose Center", "Español", "Cooling"),
        quote = "The Montrose Center on Branard St is an affirming lifeline (EN/ES).",
        replies =
          listOf(
            "Hola! Montrose Center (401 Branard) has a 24-hr helpline: 713-529-3211.",
            "Central Library downtown has great AC and quiet tables.",
          ),
      ),
      // ATL
      HomeyProfile(
        id = "hatl1",
        cityId = CityId.ATL,
        name = "Malik J.",
        colorHex = 0xFFEA580C,
        initials = "MJ",
        badge = "Downtown ATL survivor",
        neighborhood = "South Downtown",
        skills = listOf("Gateway Center", "MARTA", "Mercy Care"),
        quote = "Show up at Gateway Center right at 7am for Coordinated Entry.",
        replies =
          listOf(
            "Gateway Center (275 Pryor St SW) starts sign-ups at 7am M–F!",
            "Mercy Care (424 Decatur St) takes walk-ins with no insurance.",
          ),
      ),
      HomeyProfile(
        id = "hatl2",
        cityId = CityId.ATL,
        name = "Zoe A.",
        colorHex = 0xFF7C3AED,
        initials = "ZA",
        badge = "LGBTQ+ Youth Advocate",
        neighborhood = "Midtown / Cheshire Bridge",
        skills = listOf("Lost-n-Found Youth", "ID recovery"),
        quote = "Lost-n-Found Youth has showers, washers & folks who care.",
        replies =
          listOf(
            "Call 678-856-7824 ext. 201 anytime—24/7 for youth 18–25!",
            "Let me know if you need MARTA or ID tips.",
          ),
      ),
      // MIA
      HomeyProfile(
        id = "hmia1",
        cityId = CityId.MIA,
        name = "Mateo S.",
        colorHex = 0xFF0E7490,
        initials = "MS",
        badge = "Bilingual Peer",
        neighborhood = "Downtown / Miami Beach",
        skills = listOf("Homeless Helpline", "Camillus", "Español"),
        quote = "In Miami-Dade, calling 877-994-4357 is the fastest way into shelter.",
        replies =
          listOf(
            "Hola! Call 877-994-4357 right away for Homeless Trust shelter placement.",
            "Pridelines (1130 Washington Ave) is great on Miami Beach for showers & youth support.",
          ),
      ),
      HomeyProfile(
        id = "hmia2",
        cityId = CityId.MIA,
        name = "Camila R.",
        colorHex = 0xFFEA580C,
        initials = "CR",
        badge = "Women's Peer",
        neighborhood = "Overtown / Little Havana",
        skills = listOf("Lotus House", "Miami-Dade Libraries"),
        quote = "Public libraries here have social services help (786-988-6816) & great A/C.",
        replies =
          listOf(
            "Miami-Dade Library social services desk (786-988-6816) helps with benefits!",
            "Always carry a poncho and refill water at library fountains.",
          ),
      ),
      // NYC
      HomeyProfile(
        id = "hnyc1",
        cityId = CityId.NYC,
        name = "Keisha D.",
        colorHex = 0xFF0F766E,
        initials = "KD",
        badge = "NYC Shelter Survivor",
        neighborhood = "LES / Harlem",
        skills = listOf("Right to Shelter", "Bowery", "IDNYC"),
        quote = "NYC has a legal Right to Shelter. Ask me about Bowery meal times or IDNYC!",
        replies =
          listOf(
            "Bowery Mission (227 Bowery) serves hot meals at 8am, 1pm & 5:30pm daily, no paperwork!",
            "If denied a bed at DHS, call Coalition for the Homeless at 888-358-2384.",
          ),
      ),
      HomeyProfile(
        id = "hnyc2",
        cityId = CityId.NYC,
        name = "Jordan V.",
        colorHex = 0xFF7C3AED,
        initials = "JV",
        badge = "Trans Youth Peer",
        neighborhood = "Midtown / Harlem",
        skills = listOf("Ali Forney", "NYPL", "Fair Fares"),
        quote = "Ali Forney Center on 38th St gave me hot showers, meals & a safe place to breathe.",
        replies =
          listOf(
            "Call Ali Forney Center at 212-206-0574 or visit 307 W 38th St.",
            "NYPL branches like Stavros Niarchos on 5th Ave are lifesavers for charging.",
          ),
      ),
    )

  val communityEvents: List<CommunityEvent> =
    listOf(
      CommunityEvent(
        id = "csf1",
        cityId = CityId.SF,
        title = "Peer Coffee & Housing Paperwork Check-In",
        whenAndWhere = "SF Main Library (100 Larkin) • Tue 1pm",
        details = "Casual help with housing lists, IDs, and benefits.",
        baseGoing = 11,
      ),
      CommunityEvent(
        id = "csf2",
        cityId = CityId.SF,
        title = "Warm Blankets & Socks Handout",
        whenAndWhere = "Civic Center / UN Plaza • Fri 3:30pm",
        details = "Clean socks, ponchos, and hygiene kits.",
        baseGoing = 23,
      ),
      CommunityEvent(
        id = "cla1",
        cityId = CityId.LA,
        title = "Echo Park Mutual Aid Meal & Water Drop",
        whenAndWhere = "Echo Park Lake • Sun 12pm",
        details = "Hot lunches, water, sunscreen & community.",
        baseGoing = 34,
      ),
      CommunityEvent(
        id = "cla2",
        cityId = CityId.LA,
        title = "Free Phone/Lifeline & Resume Circle",
        whenAndWhere = "LA Central Library • Thu 2pm",
        details = "Help applying for Lifeline phones, CalFresh & IDs.",
        baseGoing = 16,
      ),
      CommunityEvent(
        id = "clv1",
        cityId = CityId.LV,
        title = "Water & Cooling Kit Meetup",
        whenAndWhere = "Clark County Library Courtyard • Sat 10:30am",
        details = "Cold water, electrolytes & hats.",
        baseGoing = 27,
      ),
      CommunityEvent(
        id = "clv2",
        cityId = CityId.LV,
        title = "Free Haircuts & Hygiene Packs",
        whenAndWhere = "Near 314 Foremaster Ln • Wed 1pm",
        details = "Free trims & fresh socks.",
        baseGoing = 19,
      ),
      CommunityEvent(
        id = "csea1",
        cityId = CityId.SEA,
        title = "Dry Socks & Coffee Check-In",
        whenAndWhere = "Seattle Central Library Plaza • Thu 11am",
        details = "Hot coffee, wool socks & ORCA LIFT tips.",
        baseGoing = 21,
      ),
      CommunityEvent(
        id = "cden1",
        cityId = CityId.DEN,
        title = "Winter Coat & Hand-Warmer Share",
        whenAndWhere = "Civic Center Park Steps • Sat 11am",
        details = "Warm jackets, beanies & hot soup.",
        baseGoing = 29,
      ),
      CommunityEvent(
        id = "cchi1",
        cityId = CityId.CHI,
        title = "Winter Hat, Gloves & Coffee Pop-Up",
        whenAndWhere = "Harold Washington Library • Sat 10:30am",
        details = "Winter gear, Ventra passes & hot drinks.",
        baseGoing = 31,
      ),
      CommunityEvent(
        id = "chou1",
        cityId = CityId.HOU,
        title = "Water & Hygiene Bag Drop",
        whenAndWhere = "Houston Central Library Plaza • Sat 10am",
        details = "Cold water, wipes & Coordinated Entry info.",
        baseGoing = 25,
      ),
      CommunityEvent(
        id = "catl1",
        cityId = CityId.ATL,
        title = "Woodruff Park Hygiene & Meal Share",
        whenAndWhere = "Woodruff Park • Sun 1pm",
        details = "Warm meals, socks & hygiene kits.",
        baseGoing = 28,
      ),
      CommunityEvent(
        id = "cmia1",
        cityId = CityId.MIA,
        title = "Water, Sunscreen & Meal Drop",
        whenAndWhere = "Bayfront Park Plaza • Sat 11am",
        details = "Cold water, hot lunches & EN/ES guides.",
        baseGoing = 24,
      ),
      CommunityEvent(
        id = "cnyc1",
        cityId = CityId.NYC,
        title = "Tompkins Square Mutual Aid Meal",
        whenAndWhere = "Tompkins Square Park • Sun 1pm",
        details = "Hot food, socks, blankets & guides.",
        baseGoing = 38,
      ),
    )
}
