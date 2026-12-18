package no.novari.flyt.fskyss.gateway.instance.mapping

import no.novari.flyt.fskyss.gateway.instance.fskyssInstance
import no.novari.flyt.gateway.instance.model.File
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test
import org.springframework.http.MediaType
import java.util.UUID

class FskyssMappingServiceTest {
    private val service = FskyssMappingService()

    @Test
    fun `maps fskyss instance to metadata compatible keys`() {
        val input = fskyssInstance()

        val capturedFiles = mutableListOf<File>()
        val expectedFileId = UUID.fromString("f81d4fae-7dec-11d0-a765-00a0c91e6bf6")

        val result =
            service.map(
                sourceApplicationId = 8L,
                incomingInstance = input,
                persistFile = { file ->
                    capturedFiles += file
                    expectedFileId
                },
            )

        assertEquals(1, capturedFiles.size)
        val capturedFile = capturedFiles.single()
        assertEquals("legeerklaering-ola-nordmann.pdf", capturedFile.name)
        assertEquals(8L, capturedFile.sourceApplicationId)
        assertEquals("123456789", capturedFile.sourceApplicationInstanceId)
        assertEquals(MediaType.APPLICATION_PDF, capturedFile.type)
        assertEquals("UTF-8", capturedFile.encoding)
        assertEquals("Zm9v", capturedFile.base64Contents)

        assertEquals("1", result.valuePerKey["version"])
        assertEquals("123456789", result.valuePerKey["instance_id"])
        assertEquals("87891", result.valuePerKey["student.student_id"])
        assertEquals("Ola", result.valuePerKey["student.first_name"])
        assertEquals("Ola Nordmann", result.valuePerKey["student.full_name"])
        assertEquals("190784", result.valuePerKey["student.birth_date"])
        assertEquals("", result.valuePerKey["student.middle_name"])
        assertEquals("", result.valuePerKey["student.email"])
        assertEquals("", result.valuePerKey["student.phone"])
        assertEquals("VG2B", result.valuePerKey["school_class.class_name"])
        assertEquals("112617", result.valuePerKey["order.order_id"])
        assertEquals("", result.valuePerKey["order.case_reference"])
        assertEquals("Rullestol", result.valuePerKey["order.requirements"])
        assertEquals(expectedFileId.toString(), result.valuePerKey["document.content_base64"])
        assertEquals("Legeerklaering", result.valuePerKey["upload.document_type"])
        assertEquals("OLNO", result.valuePerKey["upload.uploaded_by_identifier"])

        val orderPartObjects = result.objectCollectionPerKey.getValue("order_parts")
        assertEquals(1, orderPartObjects.size)
        val orderPart = orderPartObjects.single()
        assertEquals("Storgata 1", orderPart.valuePerKey["origin.street_address"])
        assertEquals("5003", orderPart.valuePerKey["origin.postal_code"])
        assertEquals("Bergen", orderPart.valuePerKey["origin.city"])
        assertEquals("", orderPart.valuePerKey["origin_alias"])
        assertEquals("primary", orderPart.valuePerKey["origin_type"])
        assertEquals("approved", orderPart.valuePerKey["approval_status"])
        assertEquals("true", orderPart.valuePerKey["transport.uses_taxi"])
        assertTrue(orderPart.objectCollectionPerKey.isEmpty())

        val guardianObjects = result.objectCollectionPerKey.getValue("guardians")
        assertEquals(2, guardianObjects.size)
        val firstGuardian = guardianObjects.first()
        assertEquals("guardian1", firstGuardian.valuePerKey["role"])
        assertEquals("Kari", firstGuardian.valuePerKey["first_name"])
        assertEquals("Kari Nordmann", firstGuardian.valuePerKey["full_name"])
        assertEquals("170384", firstGuardian.valuePerKey["birth_date"])
        assertEquals("", firstGuardian.valuePerKey["middle_name"])
        assertEquals("kari.nordmann@example.com", firstGuardian.valuePerKey["email"])
        assertEquals("99887766", firstGuardian.valuePerKey["phone"])
        assertEquals("Storgata 1", firstGuardian.valuePerKey["address.street_address"])
        assertTrue(firstGuardian.objectCollectionPerKey.isEmpty())

        val secondGuardian = guardianObjects.elementAt(1)
        assertEquals("guardian2", secondGuardian.valuePerKey["role"])
        assertEquals("Per", secondGuardian.valuePerKey["first_name"])
        assertEquals("Per Nordmann", secondGuardian.valuePerKey["full_name"])
        assertEquals("190784", secondGuardian.valuePerKey["birth_date"])
        assertEquals("", secondGuardian.valuePerKey["middle_name"])
        assertEquals("per.nordmann@example.com", secondGuardian.valuePerKey["email"])
        assertEquals("99887755", secondGuardian.valuePerKey["phone"])
        assertEquals("Lillegata 5B", secondGuardian.valuePerKey["address.street_address"])
        assertTrue(secondGuardian.objectCollectionPerKey.isEmpty())

        val correspondencePartyObjects = result.objectCollectionPerKey.getValue("correspondence_parties")
        assertEquals(2, correspondencePartyObjects.size)

        val organizationCorrespondenceParty = correspondencePartyObjects.first()
        assertEquals("Vestland fylkeskommune", organizationCorrespondenceParty.valuePerKey["name"])
        assertEquals("821311632", organizationCorrespondenceParty.valuePerKey["org_number"])
        assertEquals("", organizationCorrespondenceParty.valuePerKey["ssn"])
        assertEquals("organization", organizationCorrespondenceParty.valuePerKey["type"])
        assertTrue(organizationCorrespondenceParty.objectCollectionPerKey.isEmpty())

        val personCorrespondenceParty = correspondencePartyObjects.elementAt(1)
        assertEquals("Kari Nordmann", personCorrespondenceParty.valuePerKey["name"])
        assertEquals("", personCorrespondenceParty.valuePerKey["org_number"])
        assertEquals("12345678902", personCorrespondenceParty.valuePerKey["ssn"])
        assertEquals("person", personCorrespondenceParty.valuePerKey["type"])
        assertTrue(personCorrespondenceParty.objectCollectionPerKey.isEmpty())
    }
}
