package no.novari.flyt.fskyss.gateway.instance

import com.fasterxml.jackson.annotation.JsonIgnoreProperties
import io.swagger.v3.oas.annotations.media.Schema
import jakarta.validation.Valid
import no.novari.flyt.gateway.instance.validation.constraints.ValidBase64
import tools.jackson.databind.PropertyNamingStrategies
import tools.jackson.databind.annotation.JsonNaming

@Schema(description = "FSkyss school transport order with one document that is mapped to a Flyt instance.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class FskyssInstance(
    @field:Schema(description = "Payload version.", example = "1")
    val version: String,
    @field:Schema(
        description = "FSkyss instance id. Used as source application instance id in Flyt.",
        example = "123456789",
    )
    val instanceId: String,
    @field:Schema(description = "The document to archive.")
    @field:Valid
    val document: Document,
    @field:Schema(description = "The school transport order.")
    val order: Order,
    @field:Schema(description = "Order parts, one per transport route.")
    val orderParts: List<OrderPart>,
    @field:Schema(description = "The student the order is for.")
    val student: Student,
    @field:Schema(description = "The student's school class.")
    val schoolClass: SchoolClass,
    @field:Schema(description = "The student's guardians.")
    val guardians: List<Guardian>,
    @field:Schema(description = "Correspondence parties for the archive record.")
    val correspondenceParties: List<CorrespondenceParty>,
    @field:Schema(description = "The student's school.")
    val school: School,
    @field:Schema(description = "Who uploaded the document, and how to archive it.")
    val upload: Upload,
)

@Schema(description = "Document with Base64 content.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class Document(
    @field:Schema(description = "File name.", example = "legeerklaering-ola-nordmann.pdf")
    val fileName: String,
    @field:Schema(description = "Document title.", example = "Legeerklaering - 2024/2025")
    val title: String,
    @field:Schema(description = "Media type of the file.", example = "application/pdf")
    val mimeType: String,
    @field:Schema(description = "Document direction.", example = "inbound")
    val direction: String,
    @field:Schema(description = "Document category.", example = "document")
    val category: String,
    @field:Schema(description = "File content, Base64-encoded.", example = "Zm9v")
    @field:ValidBase64
    val contentBase64: String,
)

@Schema(description = "School transport order.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class Order(
    @field:Schema(description = "Order id in FSkyss.", example = "112617")
    val orderId: String,
    @field:Schema(description = "School year the order starts in.", example = "2024")
    val schoolYear: String,
    @field:Schema(description = "First day of the order.", example = "2024-08-19")
    val fromDate: String,
    @field:Schema(description = "Last day of the order.", example = "2025-06-20")
    val toDate: String,
    @field:Schema(description = "Order status.", example = "Approved")
    val status: String,
    @field:Schema(description = "Reason for the decision.", example = "Avstand over 4 km")
    val decisionReason: String,
    @field:Schema(description = "Reference to an existing case.", example = "2024/1234", nullable = true)
    val caseReference: String?,
    @field:Schema(description = "Whether the county decided the order: `true` or `false`.", example = "true")
    val isCountyDecision: String,
    @field:Schema(description = "Whether the municipality decided the order: `true` or `false`.", example = "false")
    val isMunicipalDecision: String,
    @field:Schema(description = "Whether the guardians share custody: `true` or `false`.", example = "false")
    val isSharedCustody: String,
    @field:Schema(description = "Whether the order is urgent and temporary: `true` or `false`.", example = "false")
    val isUrgentTemporary: String,
    @field:Schema(description = "Special transport requirements.", example = "[\"Rullestol\"]")
    val requirements: List<String>,
)

@Schema(description = "One transport route in an order.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class OrderPart(
    @field:Schema(description = "Where the route starts.")
    val origin: Address,
    @field:Schema(description = "Name of the origin.", example = "Hjemme", nullable = true)
    val originAlias: String?,
    @field:Schema(description = "Origin type.", example = "primary")
    val originType: String,
    @field:Schema(description = "Where the route ends.", example = "Bergen katedralskole - Hovedinngang")
    val destinationName: String,
    @field:Schema(description = "First day of the route.", example = "2024-08-19")
    val fromDate: String,
    @field:Schema(description = "Last day of the route.", example = "2025-06-20")
    val toDate: String,
    @field:Schema(description = "Approval status of the route.", example = "approved")
    val approvalStatus: String,
    @field:Schema(description = "Who decided the route.", example = "county")
    val decisionType: String,
    @field:Schema(description = "Means of transport on the route.")
    val transport: Transport,
)

@Schema(description = "Postal address.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class Address(
    @field:Schema(description = "Street address.", example = "Storgata 1")
    val streetAddress: String,
    @field:Schema(description = "Postal code.", example = "5003")
    val postalCode: String,
    @field:Schema(description = "City.", example = "Bergen")
    val city: String,
)

@Schema(description = "Means of transport on a route. Each value is `true` or `false`.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class Transport(
    @field:Schema(description = "Public transport.", example = "false")
    val usesMassTransit: String,
    @field:Schema(description = "Taxi.", example = "true")
    val usesTaxi: String,
    @field:Schema(description = "Own transport.", example = "false")
    val usesSelf: String,
    @field:Schema(description = "Boat.", example = "false")
    val usesBoat: String,
    @field:Schema(description = "Ferry.", example = "false")
    val usesFerry: String,
    @field:Schema(description = "Train.", example = "false")
    val usesTrain: String,
    @field:Schema(description = "Taxi to a connecting transport.", example = "false")
    val usesTaxiShuttle: String,
    @field:Schema(description = "Own transport to a connecting transport.", example = "false")
    val usesSelfShuttle: String,
)

@Schema(description = "Student.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class Student(
    @field:Schema(description = "Student id in FSkyss.", example = "87891")
    val studentId: String,
    @field:Schema(description = "National identity number (fødselsnummer).", example = "12345678901")
    val ssn: String,
    @field:Schema(description = "First name.", example = "Ola")
    val firstName: String,
    @field:Schema(description = "Middle name.", nullable = true)
    val middleName: String?,
    @field:Schema(description = "Last name.", example = "Nordmann")
    val lastName: String,
    @field:Schema(description = "Full name.", example = "Ola Nordmann")
    val fullName: String,
    @field:Schema(description = "Birth date as `ddMMyy`.", example = "190784")
    val birthDate: String,
    @field:Schema(description = "Home address.")
    val address: Address,
    @field:Schema(description = "Email address.", nullable = true)
    val email: String?,
    @field:Schema(description = "Phone number.", nullable = true)
    val phone: String?,
    @field:Schema(description = "Municipality number of the home address.", example = "4601")
    val municipalityNumber: String,
)

@Schema(description = "School class.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class SchoolClass(
    @field:Schema(description = "Class name.", example = "VG2B")
    val className: String,
    @field:Schema(description = "Grade level.", example = "12")
    val gradeLevel: String,
)

@Schema(description = "Guardian of the student.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class Guardian(
    @field:Schema(description = "Guardian role.", example = "guardian1")
    val role: String,
    @field:Schema(description = "National identity number (fødselsnummer).", example = "12345678902")
    val ssn: String,
    @field:Schema(description = "First name.", example = "Kari")
    val firstName: String,
    @field:Schema(description = "Middle name.", nullable = true)
    val middleName: String?,
    @field:Schema(description = "Last name.", example = "Nordmann")
    val lastName: String,
    @field:Schema(description = "Full name.", example = "Kari Nordmann")
    val fullName: String,
    @field:Schema(description = "Birth date as `ddMMyy`.", example = "170384")
    val birthDate: String,
    @field:Schema(description = "Home address.")
    val address: Address,
    @field:Schema(description = "Email address.", example = "kari.nordmann@example.com", nullable = true)
    val email: String?,
    @field:Schema(description = "Phone number.", example = "99887766", nullable = true)
    val phone: String?,
)

@Schema(description = "Correspondence party, a person or an organization.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class CorrespondenceParty(
    @field:Schema(description = "Name.", example = "Vestland fylkeskommune")
    val name: String,
    @field:Schema(description = "Organization number, for an organization.", example = "821311632", nullable = true)
    val orgNumber: String?,
    @field:Schema(description = "National identity number, for a person.", nullable = true)
    val ssn: String?,
    @field:Schema(description = "Party type.", example = "organization")
    val type: String,
)

@Schema(description = "School.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class School(
    @field:Schema(description = "School name.", example = "Bergen katedralskole")
    val name: String,
    @field:Schema(description = "School number.", example = "12345")
    val schoolNumber: String,
    @field:Schema(description = "School type.", example = "VGS")
    val schoolType: String,
    @field:Schema(description = "Whether the school is private: `true` or `false`.", example = "false")
    val isPrivate: String,
    @field:Schema(description = "Whether the school is a special school: `true` or `false`.", example = "false")
    val isSpecial: String,
    @field:Schema(description = "School id in VIGO.", example = "1201019")
    val vigoId: String,
    @field:Schema(description = "Municipality the school is in.")
    val municipality: Municipality,
    @field:Schema(description = "Organization that owns the school.", example = "Vestland fylkeskommune")
    val organisationName: String,
)

@Schema(description = "Municipality.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class Municipality(
    @field:Schema(description = "Municipality name.", example = "Bergen")
    val name: String,
    @field:Schema(description = "Municipality number.", example = "4601")
    val municipalityNumber: String,
    @field:Schema(description = "County number.", example = "46")
    val countyNumber: String,
)

@Schema(description = "Upload details.")
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonNaming(PropertyNamingStrategies.SnakeCaseStrategy::class)
data class Upload(
    @field:Schema(description = "When the document was uploaded.", example = "2024-11-15T09:32:00Z")
    val uploadedAt: String,
    @field:Schema(description = "Who uploaded the document.", example = "saksbehandler@vestlandfk.no")
    val uploadedBy: String,
    @field:Schema(description = "Identifier of the uploader.", example = "OLNO")
    val uploadedByIdentifier: String,
    @field:Schema(description = "Document type.", example = "Legeerklaering")
    val documentType: String,
    @field:Schema(
        description = "Whether to store the document in the secure zone: `true` or `false`.",
        example = "true",
    )
    val storeInSecureZone: String,
    @field:Schema(description = "How to handle a duplicate document.", example = "reject_if_duplicate")
    val duplicateHandling: String,
)
