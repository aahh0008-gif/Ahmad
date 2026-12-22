package sa.ahmed.avalon

enum class DiagnosticVerificationStatus(val labelAr: String) {
    VERIFIED("موثق ومختبر على السيارة"),
    FACTORY_DOCUMENTED("موثق في مرجع المصنع"),
    PROTOCOL_SUPPORTED("الخدمة معروفة في البروتوكول فقط"),
    UNSUPPORTED("غير مدعوم"),
    UNKNOWN("غير مؤكد")
}

enum class DiagnosticOperationType {
    READ_ONLY,
    CLEAR,
    SESSION,
    RESET,
    SECURITY,
    COMMUNICATION_CONTROL,
    WRITE,
    ACTUATION,
    ROUTINE
}

enum class DiagnosticFeatureType(val labelAr: String) {
    ECU_DIAGNOSTICS("تشخيص الوحدات"),
    LIVE_DATA("بيانات حية"),
    ACTIVE_TEST("اختبار مشغّل"),
    MAINTENANCE("وظيفة صيانة")
}

data class ToyotaFeatureCandidate(
    val id: String,
    val ecuName: String,
    val nameAr: String,
    val type: DiagnosticFeatureType,
    val requiresSafetyProcedure: Boolean = false,
    val verificationStatus: DiagnosticVerificationStatus =
        DiagnosticVerificationStatus.UNKNOWN
)

data class DiagnosticServiceDefinition(
    val serviceId: Int,
    val nameAr: String,
    val nameEn: String,
    val operationType: DiagnosticOperationType,
    val verificationStatus: DiagnosticVerificationStatus,
    val protocol: String,
    val subFunctions: List<String> = emptyList(),
    val parameters: List<String> = emptyList()
) {
    val serviceHex: String
        get() = serviceId.toString(16).uppercase().padStart(2, '0')

    init {
        require(serviceId in 0x00..0xFF)
    }
}

object ToyotaDiagnosticsCatalog {
    val requiredDatasetIds = listOf(
        "DTC_DATABASE",
        "TOYOTA_DTC_DATABASE",
        "SAE_GENERIC_DTC",
        "ECU_ADDRESS_DATABASE",
        "CAN_ID_DATABASE",
        "ACTIVE_TEST_DATABASE",
        "UDS_SERVICE_DATABASE",
        "ROUTINE_ID_DATABASE",
        "DID_DATABASE",
        "LIVE_DATA_PID_DATABASE",
        "VEHICLE_COMPATIBILITY_DATABASE",
        "FACTORY_REFERENCE_DATABASE"
    )

    val featureCandidates = listOf(
        ToyotaFeatureCandidate("ENGINE_DIAGNOSTICS", "ECM", "تشخيص المحرك", DiagnosticFeatureType.ECU_DIAGNOSTICS),
        ToyotaFeatureCandidate("ENGINE_LIVE_DATA", "ECM", "بيانات المحرك الحية", DiagnosticFeatureType.LIVE_DATA),
        ToyotaFeatureCandidate("TRANSMISSION_LIVE_DATA", "ECT", "بيانات ناقل الحركة الحية", DiagnosticFeatureType.LIVE_DATA),
        ToyotaFeatureCandidate("SRS_DIAGNOSTICS", "SRS", "تشخيص الوسائد الهوائية", DiagnosticFeatureType.ECU_DIAGNOSTICS, true),
        ToyotaFeatureCandidate("ABS_LIVE_DATA", "ABS", "بيانات ABS الحية", DiagnosticFeatureType.LIVE_DATA, true),
        ToyotaFeatureCandidate("VSC_DIAGNOSTICS", "VSC", "تشخيص الثبات VSC", DiagnosticFeatureType.ECU_DIAGNOSTICS, true),
        ToyotaFeatureCandidate("EPS_DIAGNOSTICS", "EPS", "تشخيص التوجيه الكهربائي", DiagnosticFeatureType.ECU_DIAGNOSTICS, true),
        ToyotaFeatureCandidate("TPMS_DIAGNOSTICS", "TPMS", "تشخيص ضغط الإطارات", DiagnosticFeatureType.ECU_DIAGNOSTICS),
        ToyotaFeatureCandidate("AC_DIAGNOSTICS", "A/C", "تشخيص المكيف", DiagnosticFeatureType.ECU_DIAGNOSTICS),
        ToyotaFeatureCandidate("BODY_DIAGNOSTICS", "Body", "تشخيص أنظمة الهيكل", DiagnosticFeatureType.ECU_DIAGNOSTICS),
        ToyotaFeatureCandidate("SMART_KEY_DIAGNOSTICS", "Smart Key", "تشخيص المفتاح الذكي", DiagnosticFeatureType.ECU_DIAGNOSTICS, true),
        ToyotaFeatureCandidate("IMMOBILIZER_DIAGNOSTICS", "Immobilizer", "تشخيص مانع التشغيل", DiagnosticFeatureType.ECU_DIAGNOSTICS, true),
        ToyotaFeatureCandidate("BODY_ECU_DIAGNOSTICS", "Main Body", "تشخيص وحدة الهيكل", DiagnosticFeatureType.ECU_DIAGNOSTICS),
        ToyotaFeatureCandidate("COMBINATION_METER_DIAGNOSTICS", "Combination Meter", "تشخيص لوحة العدادات", DiagnosticFeatureType.ECU_DIAGNOSTICS),
        ToyotaFeatureCandidate("COOLING_FAN_ACTIVE_TEST", "ECM", "اختبار مروحة التبريد", DiagnosticFeatureType.ACTIVE_TEST, true),
        ToyotaFeatureCandidate("THROTTLE_ACTIVE_TEST", "ECM", "اختبار الخانق", DiagnosticFeatureType.ACTIVE_TEST, true),
        ToyotaFeatureCandidate("VVT_ACTIVE_TEST", "ECM", "اختبار VVT", DiagnosticFeatureType.ACTIVE_TEST, true),
        ToyotaFeatureCandidate("INJECTOR_ACTIVE_TEST", "ECM", "اختبار الحاقنات", DiagnosticFeatureType.ACTIVE_TEST, true),
        ToyotaFeatureCandidate("ABS_PUMP_ACTIVE_TEST", "ABS/VSC", "اختبار مضخة ABS", DiagnosticFeatureType.ACTIVE_TEST, true),
        ToyotaFeatureCandidate("ABS_SOLENOID_ACTIVE_TEST", "ABS/VSC", "اختبار صمامات ABS", DiagnosticFeatureType.ACTIVE_TEST, true),
        ToyotaFeatureCandidate("AC_SERVO_ACTIVE_TEST", "A/C", "اختبار محرك بوابة المكيف", DiagnosticFeatureType.ACTIVE_TEST, true),
        ToyotaFeatureCandidate("DOOR_LOCK_ACTIVE_TEST", "Main Body", "اختبار قفل الأبواب", DiagnosticFeatureType.ACTIVE_TEST, true),
        ToyotaFeatureCandidate("WINDOW_ACTIVE_TEST", "Main Body", "اختبار النوافذ", DiagnosticFeatureType.ACTIVE_TEST, true),
        ToyotaFeatureCandidate("LIGHTING_ACTIVE_TEST", "Main Body", "اختبار الإضاءة", DiagnosticFeatureType.ACTIVE_TEST, true),
        ToyotaFeatureCandidate("THROTTLE_INITIALIZATION", "ECM", "تهيئة الخانق", DiagnosticFeatureType.MAINTENANCE, true),
        ToyotaFeatureCandidate("STEERING_ANGLE_CALIBRATION", "ABS/VSC", "معايرة زاوية المقود", DiagnosticFeatureType.MAINTENANCE, true),
        ToyotaFeatureCandidate("ABS_BLEEDING", "ABS/VSC", "تنفيس ABS", DiagnosticFeatureType.MAINTENANCE, true),
        ToyotaFeatureCandidate("TRANSMISSION_LEARNING", "ECT", "تعلم ناقل الحركة", DiagnosticFeatureType.MAINTENANCE, true),
        ToyotaFeatureCandidate("TPMS_REGISTRATION", "TPMS", "تسجيل حساسات الإطارات", DiagnosticFeatureType.MAINTENANCE, true),
        ToyotaFeatureCandidate("ECU_INITIALIZATION", "ECU", "تهيئة وحدة التحكم", DiagnosticFeatureType.MAINTENANCE, true)
    )

    val obdServices = listOf(
        service(0x01, "البيانات الحالية", "Current Data", DiagnosticOperationType.READ_ONLY, "SAE J1979"),
        service(0x02, "بيانات إطار التجميد", "Freeze Frame", DiagnosticOperationType.READ_ONLY, "SAE J1979"),
        service(0x03, "الأعطال المخزنة", "Stored DTC", DiagnosticOperationType.READ_ONLY, "SAE J1979"),
        service(0x04, "مسح معلومات الأعطال", "Clear DTC", DiagnosticOperationType.CLEAR, "SAE J1979"),
        service(0x06, "نتائج اختبارات المراقبة", "On-board Monitoring", DiagnosticOperationType.READ_ONLY, "SAE J1979"),
        service(0x07, "الأعطال المعلقة", "Pending DTC", DiagnosticOperationType.READ_ONLY, "SAE J1979"),
        service(0x08, "التحكم بالأنظمة المدعومة", "Control On-board System", DiagnosticOperationType.ACTUATION, "SAE J1979"),
        service(0x09, "معلومات المركبة", "Vehicle Information", DiagnosticOperationType.READ_ONLY, "SAE J1979"),
        service(0x0A, "الأعطال الدائمة", "Permanent DTC", DiagnosticOperationType.READ_ONLY, "SAE J1979")
    )

    val udsServices = listOf(
        service(0x10, "التحكم بجلسة التشخيص", "Diagnostic Session Control", DiagnosticOperationType.SESSION, "ISO 14229", subFunctions = listOf("01", "02")),
        service(0x11, "إعادة تشغيل وحدة التحكم", "ECU Reset", DiagnosticOperationType.RESET, "ISO 14229", subFunctions = listOf("01", "03")),
        service(0x14, "مسح معلومات الأعطال", "Clear Diagnostic Information", DiagnosticOperationType.CLEAR, "ISO 14229", parameters = listOf("FF")),
        service(0x19, "قراءة معلومات الأعطال", "Read DTC Information", DiagnosticOperationType.READ_ONLY, "ISO 14229", subFunctions = listOf("02", "04", "06")),
        service(0x22, "قراءة بيانات DID", "Read Data By Identifier", DiagnosticOperationType.READ_ONLY, "ISO 14229", parameters = listOf("F190", "F187")),
        service(0x23, "قراءة الذاكرة", "Read Memory By Address", DiagnosticOperationType.READ_ONLY, "ISO 14229"),
        service(0x27, "المصادقة الأمنية", "Security Access", DiagnosticOperationType.SECURITY, "ISO 14229", subFunctions = listOf("01", "02")),
        service(0x28, "التحكم بالاتصالات", "Communication Control", DiagnosticOperationType.COMMUNICATION_CONTROL, "ISO 14229", subFunctions = listOf("00", "01", "03")),
        service(0x2E, "كتابة بيانات DID", "Write Data By Identifier", DiagnosticOperationType.WRITE, "ISO 14229"),
        service(0x2F, "التحكم بالمداخل والمخارج", "Input Output Control", DiagnosticOperationType.ACTUATION, "ISO 14229"),
        service(0x31, "التحكم بالروتين", "Routine Control", DiagnosticOperationType.ROUTINE, "ISO 14229", subFunctions = listOf("01", "02", "03")),
        service(0x3E, "إبقاء جلسة التشخيص", "Tester Present", DiagnosticOperationType.SESSION, "ISO 14229", subFunctions = listOf("00")),
        service(0x85, "التحكم بتسجيل الأعطال", "Control DTC Setting", DiagnosticOperationType.WRITE, "ISO 14229", subFunctions = listOf("01"))
    )

    val elm327InitializationReference = listOf(
        "ATZ",
        "ATE0",
        "ATS0",
        "ATL0",
        "ATH1",
        "ATSP0",
        "ATDP"
    )

    val routines: List<ToyotaRoutineRecord> = emptyList()

    private fun service(
        id: Int,
        nameAr: String,
        nameEn: String,
        operationType: DiagnosticOperationType,
        protocol: String,
        subFunctions: List<String> = emptyList(),
        parameters: List<String> = emptyList()
    ) = DiagnosticServiceDefinition(
        serviceId = id,
        nameAr = nameAr,
        nameEn = nameEn,
        operationType = operationType,
        verificationStatus = DiagnosticVerificationStatus.PROTOCOL_SUPPORTED,
        protocol = protocol,
        subFunctions = subFunctions,
        parameters = parameters
    )
}

data class ToyotaRoutineRecord(
    val ecuName: String,
    val ecuAddressId: String,
    val requestCanId: String,
    val responseCanId: String,
    val diagnosticProtocol: String,
    val sessionType: String,
    val routineId: String,
    val optionRecord: String,
    val securityLevel: String?,
    val serviceId: Int,
    val subFunction: Int,
    val executionTimeMs: Long?,
    val stopCommand: String?,
    val expectedPositiveResponse: String,
    val expectedNegativeResponse: String?,
    val resultFormat: String,
    val model: String,
    val engine: String,
    val vehicleCompatibility: String,
    val modelYear: Int,
    val market: String,
    val sourceReference: String,
    val verificationStatus: DiagnosticVerificationStatus
) {
    fun isVerifiedFor(
        requestedModel: String,
        requestedEngine: String,
        requestedVehicleCompatibility: String,
        requestedModelYear: Int,
        requestedMarket: String
    ): Boolean =
        verificationStatus == DiagnosticVerificationStatus.VERIFIED &&
            sourceReference.isNotBlank() &&
            model.equals(requestedModel, ignoreCase = true) &&
            engine.equals(requestedEngine, ignoreCase = true) &&
            vehicleCompatibility.isNotBlank() &&
            vehicleCompatibility.equals(requestedVehicleCompatibility, ignoreCase = true) &&
            modelYear == requestedModelYear &&
            market.equals(requestedMarket, ignoreCase = true) &&
            serviceId == 0x31 &&
            subFunction in 0x01..0x03 &&
            ecuAddressId.isNotBlank() &&
            requestCanId.isNotBlank() &&
            responseCanId.isNotBlank() &&
            routineId.isNotBlank() &&
            expectedPositiveResponse.isNotBlank() &&
            resultFormat.isNotBlank()
}
