package com.devarakaadu.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.devarakaadu.database.AppDatabase
import com.devarakaadu.model.Grove
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class GroveViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = AppDatabase.getDatabase(application).groveDao()

    private val _groves = MutableStateFlow<List<Grove>>(emptyList())
    val groves: StateFlow<List<Grove>> = _groves

    init {
        observeGroves()
        preloadGroves()
    }

    // Observe database changes live
    private fun observeGroves() {

        viewModelScope.launch {

            dao.getAllGroves().collectLatest {

                _groves.value = it
            }
        }
    }

    // Insert single grove
    fun insert(grove: Grove) {

        viewModelScope.launch {

            dao.insert(grove)
        }
    }

    // Search groves
    fun search(query: String) {

        viewModelScope.launch {

            dao.searchGroves(query).collectLatest {

                _groves.value = it
            }
        }
    }

    // Preload grove data
    private fun preloadGroves() {

        viewModelScope.launch {

            val count = dao.getCount()

            // Prevent duplicate insertion
            if (count > 0) return@launch

            val groveList = listOf(

                Grove(
                    name = "Kodagu Devara Kaadu",
                    location = "Kodagu, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected by local forest deity.",
                    scientificFact = "Preserves biodiversity and medicinal plants.",
                    rareSpecies = "Wild orchids, sacred figs",
                    waterSource = "Natural spring",
                    conservationStatus = "Protected",
                    description = "Ancient sacred grove preserving ecological balance.",
                    latitude = 12.3375,
                    longitude = 75.8069
                ),

                Grove(
                    name = "Nagavana Sacred Grove",
                    location = "Udupi, Karnataka",
                    groveType = "Nagavana",
                    myth = "Associated with serpent worship traditions.",
                    scientificFact = "Supports groundwater recharge.",
                    rareSpecies = "Medicinal herbs",
                    waterSource = "Temple pond",
                    conservationStatus = "Moderately Protected",
                    description = "Traditional serpent sacred grove.",
                    latitude = 13.3409,
                    longitude = 74.7421
                ),

                Grove(
                    name = "Kaavu Heritage Forest",
                    location = "Kasaragod, Kerala",
                    groveType = "Kaavu",
                    myth = "Believed to house guardian spirits.",
                    scientificFact = "Acts as micro-climate regulator.",
                    rareSpecies = "Rare bamboo species",
                    waterSource = "Sacred well",
                    conservationStatus = "Protected",
                    description = "Traditional sacred grove with ecological significance.",
                    latitude = 12.4996,
                    longitude = 74.9869
                ),

                Grove(
                    name = "Wayanad Sacred Forest",
                    location = "Wayanad, Kerala",
                    groveType = "Devrai",
                    myth = "Protected by tribal communities.",
                    scientificFact = "Rich biodiversity hotspot.",
                    rareSpecies = "Wild pepper vines",
                    waterSource = "Forest stream",
                    conservationStatus = "Highly Protected",
                    description = "Dense forest grove preserving endemic species.",
                    latitude = 11.6854,
                    longitude = 76.1320
                ),

                Grove(
                    name = "Mangalore Bana Grove",
                    location = "Mangalore, Karnataka",
                    groveType = "Bana",
                    myth = "Believed sacred to village deity.",
                    scientificFact = "Supports bird biodiversity.",
                    rareSpecies = "Native fig trees",
                    waterSource = "Rainwater recharge zone",
                    conservationStatus = "Protected",
                    description = "Sacred grove preserving local ecological heritage.",
                    latitude = 12.9141,
                    longitude = 74.8560
                )
                ,

                Grove(
                    name = "Kannur Sacred Grove",
                    location = "Kannur, Kerala",
                    groveType = "Kaavu",
                    myth = "Protected by ancestral spirits.",
                    scientificFact = "Supports medicinal plant diversity.",
                    rareSpecies = "Sacred figs, orchids",
                    waterSource = "Natural pond",
                    conservationStatus = "Protected",
                    description = "Ancient biodiversity conservation grove.",
                    latitude = 11.8745,
                    longitude = 75.3704
                ),

                Grove(
                    name = "Kozhikode Forest Shrine",
                    location = "Kozhikode, Kerala",
                    groveType = "Devrai",
                    myth = "Linked with village deity rituals.",
                    scientificFact = "Acts as micro-climate regulator.",
                    rareSpecies = "Medicinal herbs",
                    waterSource = "Sacred stream",
                    conservationStatus = "Protected",
                    description = "Traditional ecological heritage site.",
                    latitude = 11.2588,
                    longitude = 75.7804
                ),

                Grove(
                    name = "Thrissur Sacred Banyan Grove",
                    location = "Thrissur, Kerala",
                    groveType = "Kaavu",
                    myth = "Believed sacred by temple communities.",
                    scientificFact = "Supports bird biodiversity.",
                    rareSpecies = "Banyan trees",
                    waterSource = "Rainwater recharge zone",
                    conservationStatus = "Moderately Protected",
                    description = "Sacred grove preserving native species.",
                    latitude = 10.5276,
                    longitude = 76.2144
                ),

                Grove(
                    name = "Palakkad Eco Grove",
                    location = "Palakkad, Kerala",
                    groveType = "Bana",
                    myth = "Protected through tribal traditions.",
                    scientificFact = "Maintains ecological balance.",
                    rareSpecies = "Wild bamboo",
                    waterSource = "Forest spring",
                    conservationStatus = "Protected",
                    description = "Ecologically rich sacred forest patch.",
                    latitude = 10.7867,
                    longitude = 76.6548
                ),

                Grove(
                    name = "Kochi Heritage Grove",
                    location = "Kochi, Kerala",
                    groveType = "Kaavu",
                    myth = "Associated with serpent worship.",
                    scientificFact = "Supports endemic flora.",
                    rareSpecies = "Rare orchids",
                    waterSource = "Temple pond",
                    conservationStatus = "Highly Protected",
                    description = "Traditional sacred grove ecosystem.",
                    latitude = 9.9312,
                    longitude = 76.2673
                ),

                Grove(
                    name = "Idukki Forest Sanctuary Grove",
                    location = "Idukki, Kerala",
                    groveType = "Devrai",
                    myth = "Believed to be protected by forest spirits.",
                    scientificFact = "Rich in endemic medicinal plants.",
                    rareSpecies = "Wild pepper vines",
                    waterSource = "Natural waterfalls",
                    conservationStatus = "Highly Protected",
                    description = "Mountain biodiversity hotspot.",
                    latitude = 9.8490,
                    longitude = 76.9720
                ),

                Grove(
                    name = "Mysore Sacred Forest",
                    location = "Mysore, Karnataka",
                    groveType = "Bana",
                    myth = "Linked with royal temple history.",
                    scientificFact = "Supports native tree conservation.",
                    rareSpecies = "Sacred fig trees",
                    waterSource = "Seasonal stream",
                    conservationStatus = "Protected",
                    description = "Traditional sacred ecological reserve.",
                    latitude = 12.2958,
                    longitude = 76.6394
                ),

                Grove(
                    name = "Chikmagalur Biodiversity Grove",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Devrai",
                    myth = "Forest worship traditions preserved here.",
                    scientificFact = "Protects Western Ghats biodiversity.",
                    rareSpecies = "Wild orchids",
                    waterSource = "Hill spring",
                    conservationStatus = "Highly Protected",
                    description = "Western Ghats sacred biodiversity zone.",
                    latitude = 13.3153,
                    longitude = 75.7754
                ),

                Grove(
                    name = "Sirsi Sacred Kaavu",
                    location = "Sirsi, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected by local guardian deity.",
                    scientificFact = "Helps groundwater recharge.",
                    rareSpecies = "Medicinal creepers",
                    waterSource = "Forest spring",
                    conservationStatus = "Protected",
                    description = "Ancient sacred forest ecosystem.",
                    latitude = 14.6197,
                    longitude = 74.8355
                ),

                Grove(
                    name = "Hassan Eco Sacred Grove",
                    location = "Hassan, Karnataka",
                    groveType = "Bana",
                    myth = "Believed spiritually protected.",
                    scientificFact = "Supports pollinator biodiversity.",
                    rareSpecies = "Native flowering plants",
                    waterSource = "Temple tank",
                    conservationStatus = "Moderately Protected",
                    description = "Traditional sacred ecological site.",
                    latitude = 13.0072,
                    longitude = 76.0960
                )
                ,

                Grove(
                    name = "Alappuzha Sacred Grove",
                    location = "Alappuzha, Kerala",
                    groveType = "Kaavu",
                    myth = "Protected by local temple traditions.",
                    scientificFact = "Supports wetland biodiversity.",
                    rareSpecies = "Water lilies",
                    waterSource = "Sacred pond",
                    conservationStatus = "Protected",
                    description = "Sacred wetland grove preserving biodiversity.",
                    latitude = 9.4981,
                    longitude = 76.3388
                ),

                Grove(
                    name = "Kottayam Forest Kaavu",
                    location = "Kottayam, Kerala",
                    groveType = "Kaavu",
                    myth = "Believed sacred by village elders.",
                    scientificFact = "Preserves native medicinal plants.",
                    rareSpecies = "Wild herbs",
                    waterSource = "Forest spring",
                    conservationStatus = "Protected",
                    description = "Traditional sacred biodiversity grove.",
                    latitude = 9.5916,
                    longitude = 76.5222
                ),

                Grove(
                    name = "Pathanamthitta Sacred Forest",
                    location = "Pathanamthitta, Kerala",
                    groveType = "Devrai",
                    myth = "Associated with ancient rituals.",
                    scientificFact = "Supports endemic species conservation.",
                    rareSpecies = "Rare orchids",
                    waterSource = "Natural stream",
                    conservationStatus = "Highly Protected",
                    description = "Sacred ecological forest reserve.",
                    latitude = 9.2648,
                    longitude = 76.7870
                ),

                Grove(
                    name = "Thiruvananthapuram Green Kaavu",
                    location = "Thiruvananthapuram, Kerala",
                    groveType = "Kaavu",
                    myth = "Protected by serpent worship traditions.",
                    scientificFact = "Improves groundwater recharge.",
                    rareSpecies = "Sacred fig trees",
                    waterSource = "Temple pond",
                    conservationStatus = "Protected",
                    description = "Urban sacred grove preserving biodiversity.",
                    latitude = 8.5241,
                    longitude = 76.9366
                ),

                Grove(
                    name = "Bekal Sacred Grove",
                    location = "Kasaragod, Kerala",
                    groveType = "Kaavu",
                    myth = "Guarded by local deity beliefs.",
                    scientificFact = "Supports coastal ecology.",
                    rareSpecies = "Coastal medicinal plants",
                    waterSource = "Rainwater recharge zone",
                    conservationStatus = "Moderately Protected",
                    description = "Coastal sacred biodiversity grove.",
                    latitude = 12.3926,
                    longitude = 75.0345
                ),

                Grove(
                    name = "Bandipur Sacred Forest",
                    location = "Mysore, Karnataka",
                    groveType = "Bana",
                    myth = "Associated with tribal forest worship.",
                    scientificFact = "Supports tiger reserve ecosystem.",
                    rareSpecies = "Sandalwood trees",
                    waterSource = "Forest streams",
                    conservationStatus = "Highly Protected",
                    description = "Sacred forest near Bandipur reserve.",
                    latitude = 11.6545,
                    longitude = 76.6270
                ),

                Grove(
                    name = "Agumbe Rainforest Grove",
                    location = "Shimoga, Karnataka",
                    groveType = "Devrai",
                    myth = "Believed sacred by local tribes.",
                    scientificFact = "One of India’s richest rainforest ecosystems.",
                    rareSpecies = "King cobras",
                    waterSource = "Rainforest streams",
                    conservationStatus = "Highly Protected",
                    description = "Rainforest sacred biodiversity hotspot.",
                    latitude = 13.5072,
                    longitude = 75.0903
                ),

                Grove(
                    name = "Coorg Heritage Grove",
                    location = "Kodagu, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected by Kodava traditions.",
                    scientificFact = "Supports Western Ghats biodiversity.",
                    rareSpecies = "Wild orchids",
                    waterSource = "Hill spring",
                    conservationStatus = "Protected",
                    description = "Traditional Kodagu sacred forest.",
                    latitude = 12.4244,
                    longitude = 75.7382
                ),

                Grove(
                    name = "Uttara Kannada Sacred Grove",
                    location = "Sirsi, Karnataka",
                    groveType = "Bana",
                    myth = "Believed spiritually protected.",
                    scientificFact = "Maintains ecological balance.",
                    rareSpecies = "Medicinal vines",
                    waterSource = "Forest spring",
                    conservationStatus = "Protected",
                    description = "Dense biodiversity-rich sacred grove.",
                    latitude = 14.6197,
                    longitude = 74.8355
                ),

                Grove(
                    name = "Belur Sacred Forest",
                    location = "Hassan, Karnataka",
                    groveType = "Devrai",
                    myth = "Ancient spiritual conservation zone.",
                    scientificFact = "Protects endemic flora.",
                    rareSpecies = "Rare flowering plants",
                    waterSource = "Temple tank",
                    conservationStatus = "Moderately Protected",
                    description = "Historic sacred ecological grove.",
                    latitude = 13.1620,
                    longitude = 75.8650
                ),

                Grove(
                    name = "Chitradurga Sacred Grove",
                    location = "Chitradurga, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected through local traditions.",
                    scientificFact = "Preserves dryland biodiversity.",
                    rareSpecies = "Native shrubs",
                    waterSource = "Seasonal stream",
                    conservationStatus = "Protected",
                    description = "Dry-region sacred conservation grove.",
                    latitude = 14.2250,
                    longitude = 76.3980
                ),

                Grove(
                    name = "Bhadra Forest Grove",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Devrai",
                    myth = "Protected by tribal customs.",
                    scientificFact = "Supports rainforest ecosystems.",
                    rareSpecies = "Hornbill birds",
                    waterSource = "River tributaries",
                    conservationStatus = "Highly Protected",
                    description = "Rainforest sacred biodiversity reserve.",
                    latitude = 13.6990,
                    longitude = 75.6260
                ),

                Grove(
                    name = "Sullia Sacred Grove",
                    location = "Dakshina Kannada, Karnataka",
                    groveType = "Bana",
                    myth = "Associated with local guardian deity.",
                    scientificFact = "Supports pollinator biodiversity.",
                    rareSpecies = "Wild bees",
                    waterSource = "Forest spring",
                    conservationStatus = "Protected",
                    description = "Traditional ecological sacred grove.",
                    latitude = 12.5610,
                    longitude = 75.3870
                ),

                Grove(
                    name = "Kasargod Serpent Grove",
                    location = "Kasaragod, Kerala",
                    groveType = "Nagavana",
                    myth = "Dedicated to serpent worship.",
                    scientificFact = "Supports reptile biodiversity.",
                    rareSpecies = "Sacred snakes",
                    waterSource = "Temple pond",
                    conservationStatus = "Highly Protected",
                    description = "Traditional serpent sacred grove.",
                    latitude = 12.4996,
                    longitude = 74.9869
                ),

                Grove(
                    name = "Malnad Sacred Forest",
                    location = "Shimoga, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected by forest deity.",
                    scientificFact = "Supports dense forest biodiversity.",
                    rareSpecies = "Medicinal climbers",
                    waterSource = "Hill streams",
                    conservationStatus = "Protected",
                    description = "Western Ghats sacred forest ecosystem.",
                    latitude = 13.9299,
                    longitude = 75.5681
                ),

                Grove(
                    name = "Nilambur Sacred Grove",
                    location = "Malappuram, Kerala",
                    groveType = "Devrai",
                    myth = "Linked with tribal forest worship.",
                    scientificFact = "Preserves teak biodiversity.",
                    rareSpecies = "Wild teak",
                    waterSource = "Forest stream",
                    conservationStatus = "Protected",
                    description = "Traditional forest conservation grove.",
                    latitude = 11.2764,
                    longitude = 76.2254
                ),

                Grove(
                    name = "Periyar Sacred Forest",
                    location = "Idukki, Kerala",
                    groveType = "Kaavu",
                    myth = "Protected through temple rituals.",
                    scientificFact = "Supports elephant corridor ecosystem.",
                    rareSpecies = "Wild cardamom",
                    waterSource = "Periyar tributaries",
                    conservationStatus = "Highly Protected",
                    description = "Sacred biodiversity-rich forest patch.",
                    latitude = 9.4627,
                    longitude = 77.2363
                ),

                Grove(
                    name = "Athirappilly Eco Grove",
                    location = "Thrissur, Kerala",
                    groveType = "Devrai",
                    myth = "Protected by local communities.",
                    scientificFact = "Supports rainforest biodiversity.",
                    rareSpecies = "Hornbills",
                    waterSource = "Waterfall ecosystem",
                    conservationStatus = "Protected",
                    description = "Rainforest sacred ecological grove.",
                    latitude = 10.2852,
                    longitude = 76.5698
                ),

                Grove(
                    name = "Talacauvery Sacred Grove",
                    location = "Kodagu, Karnataka",
                    groveType = "Kaavu",
                    myth = "Associated with River Cauvery origin.",
                    scientificFact = "Important watershed ecosystem.",
                    rareSpecies = "Mountain herbs",
                    waterSource = "Cauvery source spring",
                    conservationStatus = "Highly Protected",
                    description = "Sacred watershed biodiversity zone.",
                    latitude = 12.3855,
                    longitude = 75.4920
                ),

                Grove(
                    name = "Nagarhole Sacred Forest",
                    location = "Kodagu, Karnataka",
                    groveType = "Bana",
                    myth = "Protected through tribal customs.",
                    scientificFact = "Supports tiger reserve ecology.",
                    rareSpecies = "Wild sandalwood",
                    waterSource = "Forest streams",
                    conservationStatus = "Highly Protected",
                    description = "Protected sacred wildlife forest.",
                    latitude = 12.1160,
                    longitude = 76.3170
                )
                ,

                Grove(
                    name = "Silent Valley Sacred Grove",
                    location = "Palakkad, Kerala",
                    groveType = "Devrai",
                    myth = "Believed protected by forest spirits.",
                    scientificFact = "One of the richest evergreen forests in India.",
                    rareSpecies = "Lion-tailed macaque",
                    waterSource = "Kunthipuzha River",
                    conservationStatus = "Highly Protected",
                    description = "Evergreen biodiversity hotspot of Western Ghats.",
                    latitude = 11.0720,
                    longitude = 76.5430
                ),

                Grove(
                    name = "Parassinikkadavu Grove",
                    location = "Kannur, Kerala",
                    groveType = "Kaavu",
                    myth = "Sacred serpent worship site.",
                    scientificFact = "Supports wetland ecosystem diversity.",
                    rareSpecies = "Sacred snakes",
                    waterSource = "Temple pond",
                    conservationStatus = "Protected",
                    description = "Traditional serpent sacred biodiversity grove.",
                    latitude = 11.9750,
                    longitude = 75.3170
                ),

                Grove(
                    name = "Marayoor Sacred Forest",
                    location = "Idukki, Kerala",
                    groveType = "Devrai",
                    myth = "Protected by tribal traditions.",
                    scientificFact = "Contains rare sandalwood forests.",
                    rareSpecies = "Wild sandalwood",
                    waterSource = "Hill springs",
                    conservationStatus = "Highly Protected",
                    description = "Rare sandalwood sacred grove ecosystem.",
                    latitude = 10.2760,
                    longitude = 77.1610
                ),

                Grove(
                    name = "Kudremukh Sacred Grove",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Bana",
                    myth = "Protected through forest deity worship.",
                    scientificFact = "Supports shola-grassland ecosystem.",
                    rareSpecies = "Malabar civet",
                    waterSource = "Mountain streams",
                    conservationStatus = "Highly Protected",
                    description = "Western Ghats sacred biodiversity region.",
                    latitude = 13.1320,
                    longitude = 75.2510
                ),

                Grove(
                    name = "Sakleshpur Forest Grove",
                    location = "Hassan, Karnataka",
                    groveType = "Kaavu",
                    myth = "Linked with ancient tribal customs.",
                    scientificFact = "Supports rainforest biodiversity.",
                    rareSpecies = "Wild pepper vines",
                    waterSource = "Forest spring",
                    conservationStatus = "Protected",
                    description = "Rainforest sacred conservation patch.",
                    latitude = 12.9410,
                    longitude = 75.7840
                ),

                Grove(
                    name = "Brahmagiri Sacred Forest",
                    location = "Kodagu, Karnataka",
                    groveType = "Devrai",
                    myth = "Protected by hill deity traditions.",
                    scientificFact = "Important watershed ecosystem.",
                    rareSpecies = "Mountain orchids",
                    waterSource = "Hill streams",
                    conservationStatus = "Highly Protected",
                    description = "Sacred watershed biodiversity reserve.",
                    latitude = 11.9600,
                    longitude = 75.7800
                ),

                Grove(
                    name = "Madikeri Sacred Grove",
                    location = "Kodagu, Karnataka",
                    groveType = "Kaavu",
                    myth = "Believed spiritually protected.",
                    scientificFact = "Maintains forest micro-climate.",
                    rareSpecies = "Native fig trees",
                    waterSource = "Rainwater recharge zone",
                    conservationStatus = "Protected",
                    description = "Traditional Kodagu sacred grove.",
                    latitude = 12.4244,
                    longitude = 75.7382
                ),

                Grove(
                    name = "Nelliampathy Eco Grove",
                    location = "Palakkad, Kerala",
                    groveType = "Bana",
                    myth = "Protected by local forest beliefs.",
                    scientificFact = "Supports hill biodiversity.",
                    rareSpecies = "Rare butterflies",
                    waterSource = "Mountain springs",
                    conservationStatus = "Protected",
                    description = "Hill biodiversity sacred forest.",
                    latitude = 10.5350,
                    longitude = 76.6930
                ),

                Grove(
                    name = "Kakkayam Sacred Forest",
                    location = "Kozhikode, Kerala",
                    groveType = "Devrai",
                    myth = "Protected by tribal worship traditions.",
                    scientificFact = "Supports dense evergreen forest ecology.",
                    rareSpecies = "Medicinal shrubs",
                    waterSource = "Reservoir streams",
                    conservationStatus = "Highly Protected",
                    description = "Evergreen sacred biodiversity reserve.",
                    latitude = 11.5500,
                    longitude = 75.9100
                ),

                Grove(
                    name = "Taliparamba Sacred Grove",
                    location = "Kannur, Kerala",
                    groveType = "Kaavu",
                    myth = "Linked with temple traditions.",
                    scientificFact = "Supports bird biodiversity.",
                    rareSpecies = "Sacred banyan trees",
                    waterSource = "Temple pond",
                    conservationStatus = "Protected",
                    description = "Traditional sacred ecological site.",
                    latitude = 12.0400,
                    longitude = 75.3600
                ),

                Grove(
                    name = "Jog Falls Sacred Forest",
                    location = "Shimoga, Karnataka",
                    groveType = "Bana",
                    myth = "Protected through local deity beliefs.",
                    scientificFact = "Supports rainforest ecosystem.",
                    rareSpecies = "Hornbill birds",
                    waterSource = "Sharavathi River",
                    conservationStatus = "Highly Protected",
                    description = "Waterfall rainforest sacred grove.",
                    latitude = 14.2290,
                    longitude = 74.7880
                ),

                Grove(
                    name = "Bhagamandala Sacred Grove",
                    location = "Kodagu, Karnataka",
                    groveType = "Kaavu",
                    myth = "Sacred confluence worship traditions.",
                    scientificFact = "Important watershed conservation zone.",
                    rareSpecies = "Wild medicinal herbs",
                    waterSource = "River confluence",
                    conservationStatus = "Highly Protected",
                    description = "Sacred watershed biodiversity ecosystem.",
                    latitude = 12.3890,
                    longitude = 75.5220
                ),

                Grove(
                    name = "Valparai Sacred Forest",
                    location = "Palakkad, Kerala",
                    groveType = "Devrai",
                    myth = "Protected through tribal beliefs.",
                    scientificFact = "Supports elephant migration routes.",
                    rareSpecies = "Lion-tailed macaque",
                    waterSource = "Forest streams",
                    conservationStatus = "Highly Protected",
                    description = "Dense rainforest biodiversity grove.",
                    latitude = 10.3200,
                    longitude = 76.9550
                ),

                Grove(
                    name = "Subramanya Sacred Grove",
                    location = "Dakshina Kannada, Karnataka",
                    groveType = "Nagavana",
                    myth = "Associated with serpent deity worship.",
                    scientificFact = "Supports reptile biodiversity.",
                    rareSpecies = "Sacred snakes",
                    waterSource = "Temple spring",
                    conservationStatus = "Protected",
                    description = "Traditional serpent sacred forest.",
                    latitude = 12.6600,
                    longitude = 75.5900
                ),

                Grove(
                    name = "Kemmangundi Forest Grove",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Bana",
                    myth = "Protected by mountain deity traditions.",
                    scientificFact = "Supports shola forest ecology.",
                    rareSpecies = "Rare orchids",
                    waterSource = "Hill waterfalls",
                    conservationStatus = "Protected",
                    description = "Mountain sacred biodiversity grove.",
                    latitude = 13.5600,
                    longitude = 75.7200
                ),

                Grove(
                    name = "Munnar Sacred Forest",
                    location = "Idukki, Kerala",
                    groveType = "Devrai",
                    myth = "Protected through tribal customs.",
                    scientificFact = "Supports montane biodiversity.",
                    rareSpecies = "Nilgiri tahr",
                    waterSource = "Mountain streams",
                    conservationStatus = "Highly Protected",
                    description = "High-altitude sacred biodiversity forest.",
                    latitude = 10.0889,
                    longitude = 77.0595
                ),

                Grove(
                    name = "Kundapura Sacred Grove",
                    location = "Udupi, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected by local spiritual traditions.",
                    scientificFact = "Supports coastal biodiversity.",
                    rareSpecies = "Mangrove plants",
                    waterSource = "Backwater ecosystem",
                    conservationStatus = "Protected",
                    description = "Coastal sacred ecological grove.",
                    latitude = 13.6300,
                    longitude = 74.6900
                ),

                Grove(
                    name = "Anamalai Sacred Forest",
                    location = "Palakkad, Kerala",
                    groveType = "Bana",
                    myth = "Protected through tribal worship.",
                    scientificFact = "Supports rainforest biodiversity.",
                    rareSpecies = "Wild cardamom",
                    waterSource = "Forest rivers",
                    conservationStatus = "Highly Protected",
                    description = "Rainforest sacred biodiversity reserve.",
                    latitude = 10.3700,
                    longitude = 76.9000
                ),

                Grove(
                    name = "Karwar Sacred Grove",
                    location = "Karwar, Karnataka",
                    groveType = "Kaavu",
                    myth = "Linked with sea deity worship.",
                    scientificFact = "Supports coastal ecological stability.",
                    rareSpecies = "Coastal medicinal plants",
                    waterSource = "Coastal streams",
                    conservationStatus = "Protected",
                    description = "Coastal sacred conservation forest.",
                    latitude = 14.8136,
                    longitude = 74.1297
                ),

                Grove(
                    name = "Yellapur Sacred Forest",
                    location = "Uttara Kannada, Karnataka",
                    groveType = "Devrai",
                    myth = "Protected by local guardian deity.",
                    scientificFact = "Supports evergreen forest ecology.",
                    rareSpecies = "Medicinal climbers",
                    waterSource = "Forest springs",
                    conservationStatus = "Protected",
                    description = "Evergreen sacred biodiversity forest.",
                    latitude = 14.9630,
                    longitude = 74.7100
                )
                ,

                Grove(
                    name = "Ranipuram Sacred Grove",
                    location = "Kasaragod, Kerala",
                    groveType = "Kaavu",
                    myth = "Protected by mountain guardian spirits.",
                    scientificFact = "Supports evergreen hill biodiversity.",
                    rareSpecies = "Mountain orchids",
                    waterSource = "Hill streams",
                    conservationStatus = "Protected",
                    description = "High-altitude sacred biodiversity forest.",
                    latitude = 12.3930,
                    longitude = 75.3570
                ),

                Grove(
                    name = "Ponmudi Sacred Forest",
                    location = "Thiruvananthapuram, Kerala",
                    groveType = "Devrai",
                    myth = "Protected through tribal worship traditions.",
                    scientificFact = "Supports montane ecosystem conservation.",
                    rareSpecies = "Medicinal herbs",
                    waterSource = "Mountain springs",
                    conservationStatus = "Highly Protected",
                    description = "Mountain sacred grove preserving biodiversity.",
                    latitude = 8.7590,
                    longitude = 77.1130
                ),

                Grove(
                    name = "Kudajadri Sacred Grove",
                    location = "Shimoga, Karnataka",
                    groveType = "Kaavu",
                    myth = "Associated with goddess worship.",
                    scientificFact = "Important Western Ghats ecosystem.",
                    rareSpecies = "Rare flowering plants",
                    waterSource = "Hill waterfalls",
                    conservationStatus = "Protected",
                    description = "Sacred mountain biodiversity region.",
                    latitude = 13.8580,
                    longitude = 74.8140
                ),

                Grove(
                    name = "Sharavathi Sacred Forest",
                    location = "Shimoga, Karnataka",
                    groveType = "Bana",
                    myth = "Protected by river deity traditions.",
                    scientificFact = "Supports rainforest ecology.",
                    rareSpecies = "Hornbill birds",
                    waterSource = "Sharavathi River",
                    conservationStatus = "Highly Protected",
                    description = "Rainforest sacred ecological reserve.",
                    latitude = 14.1970,
                    longitude = 74.8230
                ),

                Grove(
                    name = "Chalakudy Sacred Grove",
                    location = "Thrissur, Kerala",
                    groveType = "Kaavu",
                    myth = "Protected through temple rituals.",
                    scientificFact = "Supports river ecosystem stability.",
                    rareSpecies = "Sacred fig trees",
                    waterSource = "River tributaries",
                    conservationStatus = "Protected",
                    description = "River-based sacred biodiversity grove.",
                    latitude = 10.3000,
                    longitude = 76.3400
                ),

                Grove(
                    name = "Ponnani Sacred Grove",
                    location = "Malappuram, Kerala",
                    groveType = "Nagavana",
                    myth = "Dedicated to serpent worship.",
                    scientificFact = "Supports coastal wetland biodiversity.",
                    rareSpecies = "Mangrove plants",
                    waterSource = "Wetland ponds",
                    conservationStatus = "Protected",
                    description = "Traditional coastal serpent sacred grove.",
                    latitude = 10.7670,
                    longitude = 75.9250
                ),

                Grove(
                    name = "Karkala Sacred Forest",
                    location = "Udupi, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected by Jain temple traditions.",
                    scientificFact = "Supports dry evergreen biodiversity.",
                    rareSpecies = "Native flowering shrubs",
                    waterSource = "Natural springs",
                    conservationStatus = "Protected",
                    description = "Historic sacred ecological forest.",
                    latitude = 13.2140,
                    longitude = 74.9920
                ),

                Grove(
                    name = "Dandeli Sacred Grove",
                    location = "Uttara Kannada, Karnataka",
                    groveType = "Devrai",
                    myth = "Protected through tribal customs.",
                    scientificFact = "Supports tiger reserve ecology.",
                    rareSpecies = "Black panther",
                    waterSource = "Forest rivers",
                    conservationStatus = "Highly Protected",
                    description = "Dense rainforest sacred biodiversity zone.",
                    latitude = 15.2660,
                    longitude = 74.6180
                ),

                Grove(
                    name = "Kottiyoor Sacred Forest",
                    location = "Kannur, Kerala",
                    groveType = "Kaavu",
                    myth = "Associated with ancient temple rituals.",
                    scientificFact = "Supports rainforest biodiversity.",
                    rareSpecies = "Medicinal climbers",
                    waterSource = "Forest streams",
                    conservationStatus = "Protected",
                    description = "Ancient ritual sacred forest ecosystem.",
                    latitude = 11.9100,
                    longitude = 75.8900
                ),

                Grove(
                    name = "Biligiri Sacred Grove",
                    location = "Chamrajnagar, Karnataka",
                    groveType = "Bana",
                    myth = "Protected by tribal forest traditions.",
                    scientificFact = "Supports elephant migration corridors.",
                    rareSpecies = "Wild sandalwood",
                    waterSource = "Forest streams",
                    conservationStatus = "Highly Protected",
                    description = "Sacred wildlife biodiversity reserve.",
                    latitude = 11.9200,
                    longitude = 77.1300
                ),

                Grove(
                    name = "Peringalkuthu Sacred Grove",
                    location = "Thrissur, Kerala",
                    groveType = "Devrai",
                    myth = "Protected through local deity worship.",
                    scientificFact = "Supports rainforest watershed ecology.",
                    rareSpecies = "Rare butterflies",
                    waterSource = "Dam tributaries",
                    conservationStatus = "Protected",
                    description = "Rainforest watershed sacred grove.",
                    latitude = 10.3160,
                    longitude = 76.6940
                ),

                Grove(
                    name = "Kudlu Sacred Grove",
                    location = "Kasaragod, Kerala",
                    groveType = "Nagavana",
                    myth = "Associated with serpent deity protection.",
                    scientificFact = "Supports reptile biodiversity.",
                    rareSpecies = "Sacred snakes",
                    waterSource = "Temple ponds",
                    conservationStatus = "Protected",
                    description = "Traditional serpent sacred ecological zone.",
                    latitude = 12.5200,
                    longitude = 74.9900
                ),

                Grove(
                    name = "Somwarpet Sacred Forest",
                    location = "Kodagu, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected through Kodava customs.",
                    scientificFact = "Maintains forest micro-climate.",
                    rareSpecies = "Wild orchids",
                    waterSource = "Hill springs",
                    conservationStatus = "Protected",
                    description = "Traditional Kodagu sacred biodiversity grove.",
                    latitude = 12.5960,
                    longitude = 75.8490
                ),

                Grove(
                    name = "Mookambika Sacred Grove",
                    location = "Udupi, Karnataka",
                    groveType = "Kaavu",
                    myth = "Associated with goddess Mookambika.",
                    scientificFact = "Supports dense rainforest biodiversity.",
                    rareSpecies = "Medicinal plants",
                    waterSource = "Forest streams",
                    conservationStatus = "Highly Protected",
                    description = "Sacred rainforest conservation grove.",
                    latitude = 13.8590,
                    longitude = 74.8250
                ),

                Grove(
                    name = "Neriamangalam Sacred Forest",
                    location = "Ernakulam, Kerala",
                    groveType = "Devrai",
                    myth = "Protected by tribal communities.",
                    scientificFact = "Supports evergreen rainforest ecology.",
                    rareSpecies = "Wild pepper vines",
                    waterSource = "River streams",
                    conservationStatus = "Protected",
                    description = "Evergreen sacred biodiversity ecosystem.",
                    latitude = 10.0630,
                    longitude = 76.7550
                ),

                Grove(
                    name = "Horanadu Sacred Grove",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Bana",
                    myth = "Protected through temple traditions.",
                    scientificFact = "Supports mountain biodiversity.",
                    rareSpecies = "Mountain orchids",
                    waterSource = "Hill waterfalls",
                    conservationStatus = "Protected",
                    description = "Mountain sacred ecological grove.",
                    latitude = 13.5450,
                    longitude = 75.7250
                ),

                Grove(
                    name = "Punalur Sacred Forest",
                    location = "Kollam, Kerala",
                    groveType = "Kaavu",
                    myth = "Protected by local guardian spirits.",
                    scientificFact = "Supports wet evergreen forests.",
                    rareSpecies = "Medicinal herbs",
                    waterSource = "Forest streams",
                    conservationStatus = "Protected",
                    description = "Traditional sacred biodiversity forest.",
                    latitude = 9.0190,
                    longitude = 76.9220
                ),

                Grove(
                    name = "Sagara Sacred Grove",
                    location = "Shimoga, Karnataka",
                    groveType = "Devrai",
                    myth = "Protected through local spiritual customs.",
                    scientificFact = "Supports rainforest biodiversity.",
                    rareSpecies = "Hornbill birds",
                    waterSource = "Hill streams",
                    conservationStatus = "Highly Protected",
                    description = "Rainforest sacred ecological reserve.",
                    latitude = 14.1670,
                    longitude = 75.0400
                ),

                Grove(
                    name = "Peppara Sacred Grove",
                    location = "Thiruvananthapuram, Kerala",
                    groveType = "Kaavu",
                    myth = "Protected through forest deity worship.",
                    scientificFact = "Supports watershed conservation.",
                    rareSpecies = "Nilgiri langur",
                    waterSource = "Peppara reservoir",
                    conservationStatus = "Highly Protected",
                    description = "Watershed sacred biodiversity ecosystem.",
                    latitude = 8.6800,
                    longitude = 77.1700
                ),

                Grove(
                    name = "Mudigere Sacred Forest",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Bana",
                    myth = "Protected by ancient tribal beliefs.",
                    scientificFact = "Supports shola forest ecosystems.",
                    rareSpecies = "Rare orchids",
                    waterSource = "Mountain streams",
                    conservationStatus = "Protected",
                    description = "Shola forest sacred biodiversity grove.",
                    latitude = 13.1370,
                    longitude = 75.6410
                )
                ,

                Grove(
                    name = "Sringeri Sacred Grove",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected by Sharada Devi traditions.",
                    scientificFact = "Supports rainforest biodiversity.",
                    rareSpecies = "Medicinal herbs",
                    waterSource = "Tunga River",
                    conservationStatus = "Protected",
                    description = "Ancient sacred rainforest grove near Sringeri.",
                    latitude = 13.4190,
                    longitude = 75.2520
                ),

                Grove(
                    name = "Banavasi Sacred Forest",
                    location = "Uttara Kannada, Karnataka",
                    groveType = "Bana",
                    myth = "Protected by ancient Kadamba traditions.",
                    scientificFact = "Supports evergreen biodiversity.",
                    rareSpecies = "Wild figs",
                    waterSource = "Forest springs",
                    conservationStatus = "Protected",
                    description = "Historic sacred ecological forest reserve.",
                    latitude = 14.5480,
                    longitude = 74.9670
                ),

                Grove(
                    name = "Narasimha Parvatha Grove",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Devrai",
                    myth = "Protected through hill deity worship.",
                    scientificFact = "Supports shola forest ecosystems.",
                    rareSpecies = "Rare orchids",
                    waterSource = "Hill streams",
                    conservationStatus = "Highly Protected",
                    description = "Mountain sacred biodiversity hotspot.",
                    latitude = 13.5080,
                    longitude = 75.1730
                ),

                Grove(
                    name = "Kumta Sacred Grove",
                    location = "Uttara Kannada, Karnataka",
                    groveType = "Kaavu",
                    myth = "Associated with sea deity traditions.",
                    scientificFact = "Supports coastal ecological balance.",
                    rareSpecies = "Mangrove plants",
                    waterSource = "Coastal streams",
                    conservationStatus = "Protected",
                    description = "Coastal sacred biodiversity conservation grove.",
                    latitude = 14.4250,
                    longitude = 74.4200
                ),

                Grove(
                    name = "Balehonnur Sacred Forest",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Bana",
                    myth = "Protected by local spiritual customs.",
                    scientificFact = "Supports rainforest ecology.",
                    rareSpecies = "Medicinal climbers",
                    waterSource = "Forest springs",
                    conservationStatus = "Protected",
                    description = "Traditional rainforest sacred grove.",
                    latitude = 13.3460,
                    longitude = 75.3150
                ),

                Grove(
                    name = "Koppa Sacred Grove",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected by village deity traditions.",
                    scientificFact = "Supports dense Western Ghats biodiversity.",
                    rareSpecies = "Wild orchids",
                    waterSource = "Hill streams",
                    conservationStatus = "Protected",
                    description = "Western Ghats sacred biodiversity grove.",
                    latitude = 13.5310,
                    longitude = 75.3630
                ),

                Grove(
                    name = "Yana Sacred Forest",
                    location = "Uttara Kannada, Karnataka",
                    groveType = "Devrai",
                    myth = "Sacred cave and forest worship traditions.",
                    scientificFact = "Supports limestone forest ecology.",
                    rareSpecies = "Rare medicinal plants",
                    waterSource = "Forest streams",
                    conservationStatus = "Highly Protected",
                    description = "Sacred cave forest biodiversity zone.",
                    latitude = 14.6010,
                    longitude = 74.5820
                ),

                Grove(
                    name = "Mullayanagiri Sacred Grove",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Bana",
                    myth = "Protected through mountain deity beliefs.",
                    scientificFact = "Supports montane biodiversity.",
                    rareSpecies = "Mountain herbs",
                    waterSource = "Hill springs",
                    conservationStatus = "Protected",
                    description = "High-altitude sacred ecological grove.",
                    latitude = 13.3900,
                    longitude = 75.7210
                ),

                Grove(
                    name = "Sorab Sacred Forest",
                    location = "Shimoga, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected by ancestral forest traditions.",
                    scientificFact = "Supports rainforest biodiversity.",
                    rareSpecies = "Hornbill birds",
                    waterSource = "Forest rivers",
                    conservationStatus = "Protected",
                    description = "Rainforest sacred conservation grove.",
                    latitude = 14.3810,
                    longitude = 75.0910
                ),

                Grove(
                    name = "Hulikal Sacred Grove",
                    location = "Shimoga, Karnataka",
                    groveType = "Devrai",
                    myth = "Protected through tribal customs.",
                    scientificFact = "One of Karnataka’s highest rainfall ecosystems.",
                    rareSpecies = "Wild medicinal herbs",
                    waterSource = "Rainforest streams",
                    conservationStatus = "Highly Protected",
                    description = "High-rainfall sacred biodiversity forest.",
                    latitude = 13.7290,
                    longitude = 75.0180
                )
                ,

                Grove(
                    name = "Meghalaya Sacred Forest",
                    location = "Shillong, Meghalaya",
                    groveType = "Sacred Forest",
                    myth = "Protected by Khasi tribal spiritual beliefs.",
                    scientificFact = "Contains hundreds of medicinal plant species.",
                    rareSpecies = "Pitcher plants, medicinal orchids",
                    waterSource = "Forest springs",
                    conservationStatus = "Highly Protected",
                    description = "Ancient tribal sacred forest rich in medicinal biodiversity.",
                    latitude = 25.5788,
                    longitude = 91.8933
                ),

                Grove(
                    name = "Mawphlang Sacred Grove",
                    location = "Meghalaya, India",
                    groveType = "Sacred Grove",
                    myth = "Locals believe removing anything from the forest brings misfortune.",
                    scientificFact = "One of India’s richest medicinal plant ecosystems.",
                    rareSpecies = "Medicinal mosses and orchids",
                    waterSource = "Natural forest streams",
                    conservationStatus = "Highly Protected",
                    description = "World-famous sacred grove preserving tribal ecological knowledge.",
                    latitude = 25.4510,
                    longitude = 91.7360
                ),

                Grove(
                    name = "Araku Sacred Forest",
                    location = "Andhra Pradesh, India",
                    groveType = "Devrai",
                    myth = "Protected through tribal rituals.",
                    scientificFact = "Supports medicinal herbs used in Ayurveda.",
                    rareSpecies = "Wild turmeric",
                    waterSource = "Hill streams",
                    conservationStatus = "Protected",
                    description = "Eastern Ghats medicinal biodiversity grove.",
                    latitude = 18.3270,
                    longitude = 82.8800
                ),

                Grove(
                    name = "Sariska Sacred Grove",
                    location = "Rajasthan, India",
                    groveType = "Oran",
                    myth = "Protected by village deity traditions.",
                    scientificFact = "Supports arid medicinal plant species.",
                    rareSpecies = "Aloe vera, desert herbs",
                    waterSource = "Seasonal streams",
                    conservationStatus = "Protected",
                    description = "Desert sacred grove preserving dryland medicinal flora.",
                    latitude = 27.3290,
                    longitude = 76.4370
                ),

                Grove(
                    name = "Bishnoi Sacred Forest",
                    location = "Jodhpur, Rajasthan",
                    groveType = "Oran",
                    myth = "Protected by Bishnoi conservation traditions.",
                    scientificFact = "Supports desert ecology and medicinal shrubs.",
                    rareSpecies = "Khejri tree",
                    waterSource = "Rainwater ponds",
                    conservationStatus = "Highly Protected",
                    description = "Traditional desert conservation sacred grove.",
                    latitude = 26.2389,
                    longitude = 73.0243
                ),

                Grove(
                    name = "Sundarbans Sacred Grove",
                    location = "West Bengal, India",
                    groveType = "Mangrove Sacred Grove",
                    myth = "Protected through Bonbibi worship traditions.",
                    scientificFact = "Largest mangrove ecosystem with medicinal plants.",
                    rareSpecies = "Mangrove herbs",
                    waterSource = "Delta rivers",
                    conservationStatus = "Highly Protected",
                    description = "Mangrove sacred biodiversity ecosystem.",
                    latitude = 21.9497,
                    longitude = 89.1833
                ),

                Grove(
                    name = "Nilgiri Sacred Forest",
                    location = "Tamil Nadu, India",
                    groveType = "Devrai",
                    myth = "Protected through Toda tribal customs.",
                    scientificFact = "Supports montane medicinal biodiversity.",
                    rareSpecies = "Nilgiri herbs",
                    waterSource = "Mountain springs",
                    conservationStatus = "Highly Protected",
                    description = "High-altitude medicinal biodiversity reserve.",
                    latitude = 11.4102,
                    longitude = 76.6950
                ),

                Grove(
                    name = "Gir Sacred Grove",
                    location = "Gujarat, India",
                    groveType = "Sacred Forest",
                    myth = "Protected by Maldhari communities.",
                    scientificFact = "Supports medicinal dry forest ecology.",
                    rareSpecies = "Indian gooseberry",
                    waterSource = "Seasonal rivers",
                    conservationStatus = "Protected",
                    description = "Dry forest medicinal biodiversity ecosystem.",
                    latitude = 21.1240,
                    longitude = 70.8240
                ),

                Grove(
                    name = "Bastar Sacred Forest",
                    location = "Chhattisgarh, India",
                    groveType = "Devgudi",
                    myth = "Protected through tribal deity worship.",
                    scientificFact = "Rich in indigenous medicinal plants.",
                    rareSpecies = "Sal forest herbs",
                    waterSource = "Forest streams",
                    conservationStatus = "Protected",
                    description = "Central Indian tribal medicinal biodiversity grove.",
                    latitude = 19.1071,
                    longitude = 81.9535
                ),

                Grove(
                    name = "Simlipal Sacred Grove",
                    location = "Odisha, India",
                    groveType = "Sacred Forest",
                    myth = "Protected through indigenous traditions.",
                    scientificFact = "Supports dense medicinal forest ecosystems.",
                    rareSpecies = "Rare medicinal climbers",
                    waterSource = "Forest waterfalls",
                    conservationStatus = "Highly Protected",
                    description = "Eastern India medicinal biodiversity hotspot.",
                    latitude = 21.9497,
                    longitude = 86.3498
                )
                ,

                Grove(
                    name = "Naimisha Sacred Forest",
                    location = "Uttar Pradesh, India",
                    groveType = "Sacred Forest",
                    myth = "Ancient sages performed rituals here.",
                    scientificFact = "Contains traditional medicinal plant species.",
                    rareSpecies = "Neem and tulsi varieties",
                    waterSource = "Sacred ponds",
                    conservationStatus = "Protected",
                    description = "Ancient medicinal sacred forest ecosystem.",
                    latitude = 27.5450,
                    longitude = 80.5000
                ),

                Grove(
                    name = "Pachmarhi Sacred Grove",
                    location = "Madhya Pradesh, India",
                    groveType = "Devrai",
                    myth = "Protected by tribal spiritual traditions.",
                    scientificFact = "Supports central Indian medicinal biodiversity.",
                    rareSpecies = "Wild medicinal herbs",
                    waterSource = "Forest waterfalls",
                    conservationStatus = "Highly Protected",
                    description = "Hill forest medicinal biodiversity hotspot.",
                    latitude = 22.4674,
                    longitude = 78.4346
                ),

                Grove(
                    name = "Dehing Patkai Sacred Forest",
                    location = "Assam, India",
                    groveType = "Rainforest Grove",
                    myth = "Protected by indigenous forest beliefs.",
                    scientificFact = "Contains rare medicinal rainforest species.",
                    rareSpecies = "Medicinal orchids",
                    waterSource = "Rainforest rivers",
                    conservationStatus = "Highly Protected",
                    description = "Northeast rainforest medicinal ecosystem.",
                    latitude = 27.2860,
                    longitude = 95.7000
                ),

                Grove(
                    name = "Kanger Valley Sacred Grove",
                    location = "Chhattisgarh, India",
                    groveType = "Devgudi",
                    myth = "Protected through tribal forest worship.",
                    scientificFact = "Supports rare medicinal cave ecosystems.",
                    rareSpecies = "Wild medicinal creepers",
                    waterSource = "Forest rivers",
                    conservationStatus = "Protected",
                    description = "Tribal sacred medicinal biodiversity grove.",
                    latitude = 18.7790,
                    longitude = 81.9140
                ),

                Grove(
                    name = "Satpura Sacred Forest",
                    location = "Madhya Pradesh, India",
                    groveType = "Sacred Forest",
                    myth = "Associated with tribal guardian spirits.",
                    scientificFact = "Supports dense medicinal forests.",
                    rareSpecies = "Indian medicinal shrubs",
                    waterSource = "Forest streams",
                    conservationStatus = "Protected",
                    description = "Central Indian medicinal sacred ecosystem.",
                    latitude = 22.4870,
                    longitude = 78.3860
                ),

                Grove(
                    name = "Namdapha Sacred Grove",
                    location = "Arunachal Pradesh, India",
                    groveType = "Rainforest Grove",
                    myth = "Protected through tribal ecological traditions.",
                    scientificFact = "One of India’s richest medicinal rainforests.",
                    rareSpecies = "Rare Himalayan orchids",
                    waterSource = "Mountain rivers",
                    conservationStatus = "Highly Protected",
                    description = "Eastern Himalayan medicinal biodiversity reserve.",
                    latitude = 27.5160,
                    longitude = 96.3940
                ),

                Grove(
                    name = "Bhitarkanika Sacred Forest",
                    location = "Odisha, India",
                    groveType = "Mangrove Grove",
                    myth = "Protected through coastal deity worship.",
                    scientificFact = "Supports mangrove medicinal ecology.",
                    rareSpecies = "Mangrove medicinal plants",
                    waterSource = "Delta rivers",
                    conservationStatus = "Highly Protected",
                    description = "Coastal medicinal mangrove biodiversity zone.",
                    latitude = 20.7280,
                    longitude = 86.8990
                ),

                Grove(
                    name = "Dzukou Sacred Valley",
                    location = "Nagaland, India",
                    groveType = "Sacred Valley",
                    myth = "Protected by tribal ancestral traditions.",
                    scientificFact = "Contains rare medicinal mountain flora.",
                    rareSpecies = "Dzukou lilies",
                    waterSource = "Mountain streams",
                    conservationStatus = "Highly Protected",
                    description = "High-altitude medicinal biodiversity valley.",
                    latitude = 25.5560,
                    longitude = 94.1080
                ),

                Grove(
                    name = "Valmiki Sacred Forest",
                    location = "Bihar, India",
                    groveType = "Sacred Forest",
                    myth = "Linked with sage Valmiki traditions.",
                    scientificFact = "Supports medicinal Himalayan foothill plants.",
                    rareSpecies = "Wild medicinal herbs",
                    waterSource = "Forest rivers",
                    conservationStatus = "Protected",
                    description = "Foothill sacred medicinal biodiversity grove.",
                    latitude = 27.4300,
                    longitude = 83.9200
                ),

                Grove(
                    name = "Khangchendzonga Sacred Grove",
                    location = "Sikkim, India",
                    groveType = "Sacred Himalayan Forest",
                    myth = "Protected through Buddhist spiritual beliefs.",
                    scientificFact = "Contains Himalayan medicinal biodiversity.",
                    rareSpecies = "Rare alpine herbs",
                    waterSource = "Glacial streams",
                    conservationStatus = "Highly Protected",
                    description = "Himalayan sacred medicinal biodiversity reserve.",
                    latitude = 27.6670,
                    longitude = 88.1850
                )
                ,

                Grove(
                    name = "Perambikulam Sacred Grove",
                    location = "Kerala, India",
                    groveType = "Devrai",
                    myth = "Protected by tribal forest traditions.",
                    scientificFact = "Rich in medicinal evergreen species.",
                    rareSpecies = "Wild cardamom",
                    waterSource = "Forest reservoirs",
                    conservationStatus = "Highly Protected",
                    description = "Evergreen medicinal biodiversity reserve.",
                    latitude = 10.3910,
                    longitude = 76.7900
                ),

                Grove(
                    name = "Achankovil Sacred Forest",
                    location = "Kerala, India",
                    groveType = "Kaavu",
                    myth = "Associated with Ayyappa worship traditions.",
                    scientificFact = "Supports medicinal rainforest ecology.",
                    rareSpecies = "Medicinal climbers",
                    waterSource = "Forest streams",
                    conservationStatus = "Protected",
                    description = "Sacred rainforest medicinal grove.",
                    latitude = 9.0910,
                    longitude = 77.1600
                ),

                Grove(
                    name = "Pillur Sacred Grove",
                    location = "Tamil Nadu, India",
                    groveType = "Sacred Forest",
                    myth = "Protected through local deity beliefs.",
                    scientificFact = "Supports medicinal hill biodiversity.",
                    rareSpecies = "Rare herbs",
                    waterSource = "Hill rivers",
                    conservationStatus = "Protected",
                    description = "Hill sacred medicinal ecosystem.",
                    latitude = 11.3120,
                    longitude = 76.9120
                ),

                Grove(
                    name = "Anshi Sacred Forest",
                    location = "Karnataka, India",
                    groveType = "Bana",
                    myth = "Protected through tribal worship traditions.",
                    scientificFact = "Supports dense rainforest biodiversity.",
                    rareSpecies = "Medicinal orchids",
                    waterSource = "Rainforest streams",
                    conservationStatus = "Highly Protected",
                    description = "Western Ghats medicinal rainforest grove.",
                    latitude = 15.1000,
                    longitude = 74.4500
                ),

                Grove(
                    name = "Mahendragiri Sacred Grove",
                    location = "Odisha, India",
                    groveType = "Sacred Hill Forest",
                    myth = "Associated with ancient sage traditions.",
                    scientificFact = "Contains medicinal hill flora.",
                    rareSpecies = "Rare medicinal shrubs",
                    waterSource = "Mountain springs",
                    conservationStatus = "Protected",
                    description = "Sacred hill medicinal biodiversity reserve.",
                    latitude = 18.9500,
                    longitude = 84.3500
                ),

                Grove(
                    name = "Kailash Sacred Forest",
                    location = "Himachal Pradesh, India",
                    groveType = "Sacred Himalayan Forest",
                    myth = "Protected through Shiva worship traditions.",
                    scientificFact = "Supports alpine medicinal ecosystems.",
                    rareSpecies = "Himalayan herbs",
                    waterSource = "Glacial streams",
                    conservationStatus = "Highly Protected",
                    description = "Alpine sacred medicinal biodiversity zone.",
                    latitude = 31.1048,
                    longitude = 77.1734
                ),

                Grove(
                    name = "Tawang Sacred Grove",
                    location = "Arunachal Pradesh, India",
                    groveType = "Monastic Sacred Forest",
                    myth = "Protected through Buddhist monastic traditions.",
                    scientificFact = "Contains rare Himalayan medicinal plants.",
                    rareSpecies = "Alpine orchids",
                    waterSource = "Mountain streams",
                    conservationStatus = "Highly Protected",
                    description = "Eastern Himalayan sacred medicinal ecosystem.",
                    latitude = 27.5860,
                    longitude = 91.8590
                ),

                Grove(
                    name = "Bhimashankar Sacred Forest",
                    location = "Maharashtra, India",
                    groveType = "Devrai",
                    myth = "Associated with Shiva temple traditions.",
                    scientificFact = "Supports medicinal Western Ghats biodiversity.",
                    rareSpecies = "Giant squirrel habitat flora",
                    waterSource = "Forest rivers",
                    conservationStatus = "Highly Protected",
                    description = "Western Ghats sacred medicinal biodiversity reserve.",
                    latitude = 19.0710,
                    longitude = 73.5530
                ),

                Grove(
                    name = "Amarkantak Sacred Grove",
                    location = "Madhya Pradesh, India",
                    groveType = "Sacred Forest",
                    myth = "Source region of holy rivers.",
                    scientificFact = "Supports medicinal watershed ecosystems.",
                    rareSpecies = "Medicinal shrubs",
                    waterSource = "River origin springs",
                    conservationStatus = "Protected",
                    description = "Sacred watershed medicinal biodiversity zone.",
                    latitude = 22.6740,
                    longitude = 81.7570
                ),

                Grove(
                    name = "Loktak Sacred Grove",
                    location = "Manipur, India",
                    groveType = "Wetland Sacred Grove",
                    myth = "Protected through indigenous traditions.",
                    scientificFact = "Supports floating medicinal vegetation ecosystems.",
                    rareSpecies = "Wetland medicinal plants",
                    waterSource = "Loktak Lake",
                    conservationStatus = "Highly Protected",
                    description = "Floating wetland medicinal biodiversity grove.",
                    latitude = 24.5000,
                    longitude = 93.8000
                )
                ,

                Grove(
                    name = "Agumbe Rainforest Grove",
                    location = "Shimoga, Karnataka",
                    groveType = "Rainforest Grove",
                    myth = "Protected through ancient forest worship traditions.",
                    scientificFact = "Supports one of India's richest rainforest ecosystems.",
                    rareSpecies = "King Cobra",
                    waterSource = "Rainforest streams",
                    conservationStatus = "Highly Protected",
                    description = "Dense rainforest sacred biodiversity region.",
                    latitude = 13.5072,
                    longitude = 75.0900
                ),

                Grove(
                    name = "Talacauvery Sacred Grove",
                    location = "Kodagu, Karnataka",
                    groveType = "Kaavu",
                    myth = "Sacred origin of River Cauvery.",
                    scientificFact = "Supports watershed biodiversity conservation.",
                    rareSpecies = "Medicinal hill herbs",
                    waterSource = "Cauvery origin spring",
                    conservationStatus = "Protected",
                    description = "Sacred watershed biodiversity ecosystem.",
                    latitude = 12.4030,
                    longitude = 75.4890
                ),

                Grove(
                    name = "Silent Valley Sacred Forest",
                    location = "Palakkad, Kerala",
                    groveType = "Evergreen Forest",
                    myth = "Protected through local ecological beliefs.",
                    scientificFact = "One of India's richest biodiversity hotspots.",
                    rareSpecies = "Lion-tailed macaque",
                    waterSource = "Kunthipuzha River",
                    conservationStatus = "Highly Protected",
                    description = "Ancient evergreen rainforest ecosystem.",
                    latitude = 11.0720,
                    longitude = 76.5430
                ),

                Grove(
                    name = "Parambikulam Sacred Grove",
                    location = "Palakkad, Kerala",
                    groveType = "Devrai",
                    myth = "Protected by tribal forest guardians.",
                    scientificFact = "Supports medicinal rainforest biodiversity.",
                    rareSpecies = "Indian teak",
                    waterSource = "Forest reservoirs",
                    conservationStatus = "Protected",
                    description = "Rainforest conservation sacred grove.",
                    latitude = 10.3932,
                    longitude = 76.7902
                ),

                Grove(
                    name = "Kemmangundi Sacred Forest",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Mountain Grove",
                    myth = "Protected through hill deity worship.",
                    scientificFact = "Supports montane biodiversity ecosystems.",
                    rareSpecies = "Rare orchids",
                    waterSource = "Mountain waterfalls",
                    conservationStatus = "Protected",
                    description = "Mountain biodiversity sacred reserve.",
                    latitude = 13.5580,
                    longitude = 75.7340
                ),

                Grove(
                    name = "Brahmagiri Sacred Grove",
                    location = "Kodagu, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected through ancestral Kodava traditions.",
                    scientificFact = "Supports Western Ghats biodiversity.",
                    rareSpecies = "Wild medicinal vines",
                    waterSource = "Hill streams",
                    conservationStatus = "Highly Protected",
                    description = "Western Ghats sacred forest ecosystem.",
                    latitude = 12.1530,
                    longitude = 75.7800
                ),

                Grove(
                    name = "Chinnar Sacred Forest",
                    location = "Idukki, Kerala",
                    groveType = "Dry Forest Grove",
                    myth = "Protected through tribal ecological customs.",
                    scientificFact = "Supports dry thorn medicinal ecosystems.",
                    rareSpecies = "Star tortoise habitat flora",
                    waterSource = "Seasonal rivers",
                    conservationStatus = "Protected",
                    description = "Dry forest medicinal biodiversity zone.",
                    latitude = 10.3490,
                    longitude = 77.1650
                ),

                Grove(
                    name = "Bhagavathi Sacred Grove",
                    location = "Kannur, Kerala",
                    groveType = "Kaavu",
                    myth = "Associated with Bhagavathi worship traditions.",
                    scientificFact = "Supports medicinal wetland biodiversity.",
                    rareSpecies = "Sacred figs",
                    waterSource = "Temple ponds",
                    conservationStatus = "Protected",
                    description = "Traditional sacred ecological wetland grove.",
                    latitude = 11.8745,
                    longitude = 75.3704
                ),

                Grove(
                    name = "Pushpagiri Sacred Forest",
                    location = "Kodagu, Karnataka",
                    groveType = "Mountain Grove",
                    myth = "Protected through forest spirit beliefs.",
                    scientificFact = "Supports endemic Western Ghats species.",
                    rareSpecies = "Nilgiri flora",
                    waterSource = "Forest waterfalls",
                    conservationStatus = "Highly Protected",
                    description = "Endemic biodiversity sacred ecosystem.",
                    latitude = 12.6730,
                    longitude = 75.6740
                ),

                Grove(
                    name = "Anamudi Sacred Grove",
                    location = "Idukki, Kerala",
                    groveType = "Highland Grove",
                    myth = "Protected through mountain worship traditions.",
                    scientificFact = "Supports alpine medicinal biodiversity.",
                    rareSpecies = "Neelakurinji",
                    waterSource = "Mountain springs",
                    conservationStatus = "Highly Protected",
                    description = "High-altitude sacred biodiversity ecosystem.",
                    latitude = 10.1670,
                    longitude = 77.0610
                )
                ,

                Grove(
                    name = "Kudremukh Sacred Forest",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Mountain Grove",
                    myth = "Protected through ancient hill deity traditions.",
                    scientificFact = "Supports shola-grassland biodiversity ecosystems.",
                    rareSpecies = "Malabar civet",
                    waterSource = "Mountain streams",
                    conservationStatus = "Highly Protected",
                    description = "Western Ghats mountain biodiversity reserve.",
                    latitude = 13.1320,
                    longitude = 75.2510
                ),

                Grove(
                    name = "Chembra Sacred Grove",
                    location = "Wayanad, Kerala",
                    groveType = "Highland Grove",
                    myth = "Protected through tribal ecological customs.",
                    scientificFact = "Supports montane medicinal flora.",
                    rareSpecies = "Kurunji flowers",
                    waterSource = "Hill springs",
                    conservationStatus = "Protected",
                    description = "High-altitude medicinal biodiversity ecosystem.",
                    latitude = 11.5510,
                    longitude = 76.0800
                ),

                Grove(
                    name = "Nagarhole Sacred Grove",
                    location = "Kodagu, Karnataka",
                    groveType = "Forest Grove",
                    myth = "Protected through tribal forest beliefs.",
                    scientificFact = "Supports tiger reserve biodiversity.",
                    rareSpecies = "Indian elephant",
                    waterSource = "Kabini River",
                    conservationStatus = "Highly Protected",
                    description = "Dense wildlife biodiversity sacred forest.",
                    latitude = 12.1520,
                    longitude = 76.1720
                ),

                Grove(
                    name = "Vagamon Sacred Forest",
                    location = "Idukki, Kerala",
                    groveType = "Hill Grove",
                    myth = "Protected through mountain spirit worship.",
                    scientificFact = "Supports grassland ecosystem conservation.",
                    rareSpecies = "Medicinal grass species",
                    waterSource = "Hill reservoirs",
                    conservationStatus = "Protected",
                    description = "Hill ecosystem sacred biodiversity reserve.",
                    latitude = 9.6860,
                    longitude = 76.9050
                ),

                Grove(
                    name = "Bhadra Sacred Grove",
                    location = "Chikmagalur, Karnataka",
                    groveType = "Rainforest Grove",
                    myth = "Protected through river deity traditions.",
                    scientificFact = "Supports rainforest watershed ecology.",
                    rareSpecies = "Great hornbill",
                    waterSource = "Bhadra River",
                    conservationStatus = "Highly Protected",
                    description = "Rainforest watershed sacred biodiversity zone.",
                    latitude = 13.4920,
                    longitude = 75.6220
                ),

                Grove(
                    name = "Periyar Sacred Grove",
                    location = "Thekkady, Kerala",
                    groveType = "Forest Grove",
                    myth = "Protected through tribal conservation customs.",
                    scientificFact = "Supports evergreen biodiversity ecosystems.",
                    rareSpecies = "Nilgiri langur",
                    waterSource = "Periyar Lake",
                    conservationStatus = "Highly Protected",
                    description = "Evergreen sacred wildlife ecosystem.",
                    latitude = 9.4620,
                    longitude = 77.2360
                ),

                Grove(
                    name = "Madikeri Sacred Forest",
                    location = "Kodagu, Karnataka",
                    groveType = "Kaavu",
                    myth = "Protected through Kodava sacred traditions.",
                    scientificFact = "Supports endemic medicinal plants.",
                    rareSpecies = "Wild pepper vines",
                    waterSource = "Forest springs",
                    conservationStatus = "Protected",
                    description = "Traditional Kodagu medicinal grove.",
                    latitude = 12.4240,
                    longitude = 75.7380
                ),

                Grove(
                    name = "Marayoor Sacred Grove",
                    location = "Idukki, Kerala",
                    groveType = "Sandalwood Grove",
                    myth = "Protected through ancient tribal rituals.",
                    scientificFact = "Contains natural sandalwood forests.",
                    rareSpecies = "Indian sandalwood",
                    waterSource = "Mountain streams",
                    conservationStatus = "Highly Protected",
                    description = "Natural sandalwood biodiversity ecosystem.",
                    latitude = 10.2760,
                    longitude = 77.1620
                ),

                Grove(
                    name = "Bisle Sacred Forest",
                    location = "Hassan, Karnataka",
                    groveType = "Rainforest Grove",
                    myth = "Protected through forest guardian beliefs.",
                    scientificFact = "Supports dense Western Ghats rainforests.",
                    rareSpecies = "Malabar giant squirrel",
                    waterSource = "Rainforest streams",
                    conservationStatus = "Highly Protected",
                    description = "Dense rainforest biodiversity corridor.",
                    latitude = 12.6820,
                    longitude = 75.6790
                ),

                Grove(
                    name = "Peechi Sacred Grove",
                    location = "Thrissur, Kerala",
                    groveType = "Watershed Grove",
                    myth = "Protected through temple ecosystem traditions.",
                    scientificFact = "Supports watershed conservation ecology.",
                    rareSpecies = "Medicinal climbers",
                    waterSource = "Peechi Reservoir",
                    conservationStatus = "Protected",
                    description = "Sacred watershed medicinal ecosystem.",
                    latitude = 10.5270,
                    longitude = 76.3700
                )
                ,

                Grove(
                    name = "Jim Corbett Sacred Forest",
                    location = "Uttarakhand, India",
                    groveType = "Sacred Forest",
                    myth = "Protected through local forest traditions.",
                    scientificFact = "India’s oldest national biodiversity reserve.",
                    rareSpecies = "Bengal tiger",
                    waterSource = "Ramganga River",
                    conservationStatus = "Highly Protected",
                    description = "Historic Himalayan biodiversity forest ecosystem.",
                    latitude = 29.5300,
                    longitude = 78.7747
                ),

                Grove(
                    name = "Kaziranga Sacred Grove",
                    location = "Assam, India",
                    groveType = "Wetland Grove",
                    myth = "Protected through indigenous ecological traditions.",
                    scientificFact = "UNESCO biodiversity hotspot.",
                    rareSpecies = "One-horned rhinoceros",
                    waterSource = "Brahmaputra floodplains",
                    conservationStatus = "Highly Protected",
                    description = "World-famous wetland biodiversity ecosystem.",
                    latitude = 26.5775,
                    longitude = 93.1711
                ),

                Grove(
                    name = "Sundarbans Mangrove Grove",
                    location = "West Bengal, India",
                    groveType = "Mangrove Sacred Grove",
                    myth = "Protected through Bonbibi worship traditions.",
                    scientificFact = "Largest mangrove ecosystem in the world.",
                    rareSpecies = "Royal Bengal tiger",
                    waterSource = "Ganga delta",
                    conservationStatus = "Highly Protected",
                    description = "World-famous mangrove biodiversity reserve.",
                    latitude = 21.9497,
                    longitude = 89.1833
                ),

                Grove(
                    name = "Gir Sacred Forest",
                    location = "Gujarat, India",
                    groveType = "Dry Forest Grove",
                    myth = "Protected through Maldhari conservation customs.",
                    scientificFact = "Only habitat of Asiatic lions.",
                    rareSpecies = "Asiatic lion",
                    waterSource = "Seasonal rivers",
                    conservationStatus = "Highly Protected",
                    description = "Globally important lion biodiversity ecosystem.",
                    latitude = 21.1240,
                    longitude = 70.8240
                ),

                Grove(
                    name = "Ranthambore Sacred Grove",
                    location = "Rajasthan, India",
                    groveType = "Dry Forest Grove",
                    myth = "Protected through royal forest traditions.",
                    scientificFact = "Major tiger conservation ecosystem.",
                    rareSpecies = "Royal Bengal tiger",
                    waterSource = "Forest lakes",
                    conservationStatus = "Highly Protected",
                    description = "Historic dry forest tiger ecosystem.",
                    latitude = 26.0173,
                    longitude = 76.5026
                ),

                Grove(
                    name = "Bandipur Sacred Forest",
                    location = "Karnataka, India",
                    groveType = "Wildlife Grove",
                    myth = "Protected through tribal ecological traditions.",
                    scientificFact = "Part of Nilgiri Biosphere Reserve.",
                    rareSpecies = "Indian elephant",
                    waterSource = "Kabini backwaters",
                    conservationStatus = "Highly Protected",
                    description = "Famous wildlife biodiversity corridor.",
                    latitude = 11.6570,
                    longitude = 76.6270
                ),

                Grove(
                    name = "Valley of Flowers Sacred Grove",
                    location = "Uttarakhand, India",
                    groveType = "Alpine Grove",
                    myth = "Believed to be protected by Himalayan spirits.",
                    scientificFact = "UNESCO alpine biodiversity hotspot.",
                    rareSpecies = "Blue poppy",
                    waterSource = "Glacial streams",
                    conservationStatus = "Highly Protected",
                    description = "Famous Himalayan floral ecosystem.",
                    latitude = 30.7280,
                    longitude = 79.6050
                ),

                Grove(
                    name = "Great Himalayan Sacred Forest",
                    location = "Himachal Pradesh, India",
                    groveType = "Himalayan Grove",
                    myth = "Protected through mountain deity worship.",
                    scientificFact = "Supports rare alpine biodiversity.",
                    rareSpecies = "Snow leopard",
                    waterSource = "Mountain rivers",
                    conservationStatus = "Highly Protected",
                    description = "Massive Himalayan biodiversity reserve.",
                    latitude = 31.7780,
                    longitude = 77.3530
                ),

                Grove(
                    name = "Nilgiri Biosphere Sacred Grove",
                    location = "Tamil Nadu, India",
                    groveType = "Biosphere Grove",
                    myth = "Protected through tribal ecological knowledge.",
                    scientificFact = "India’s first biosphere reserve.",
                    rareSpecies = "Nilgiri tahr",
                    waterSource = "Mountain streams",
                    conservationStatus = "Highly Protected",
                    description = "Globally important mountain biodiversity zone.",
                    latitude = 11.4064,
                    longitude = 76.6932
                ),

                Grove(
                    name = "Manas Sacred Forest",
                    location = "Assam, India",
                    groveType = "Riverine Grove",
                    myth = "Protected through indigenous spiritual traditions.",
                    scientificFact = "UNESCO World Heritage biodiversity hotspot.",
                    rareSpecies = "Golden langur",
                    waterSource = "Manas River",
                    conservationStatus = "Highly Protected",
                    description = "Internationally important biodiversity ecosystem.",
                    latitude = 26.6590,
                    longitude = 91.0010
                )

            )

            dao.insertAll(groveList)
        }
    }
}