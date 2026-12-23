package no.novari.flyt.fskyss.gateway.instance

/** A complete, valid FSkyss instance for tests. */
fun fskyssInstance(): FskyssInstance =
    FskyssInstance(
        version = "1",
        instanceId = "123456789",
        document =
            Document(
                fileName = "legeerklaering-ola-nordmann.pdf",
                title = "Legeerklaering - 2024/2025",
                mimeType = "application/pdf",
                direction = "inbound",
                category = "document",
                contentBase64 = "Zm9v",
            ),
        order =
            Order(
                orderId = "112617",
                schoolYear = "2024",
                fromDate = "2024-08-19",
                toDate = "2025-06-20",
                status = "Approved",
                decisionReason = "Avstand over 4 km",
                caseReference = null,
                isCountyDecision = "true",
                isMunicipalDecision = "false",
                isSharedCustody = "false",
                isUrgentTemporary = "false",
                requirements = listOf("Rullestol"),
            ),
        orderParts =
            listOf(
                OrderPart(
                    origin =
                        Address(
                            streetAddress = "Storgata 1",
                            postalCode = "5003",
                            city = "Bergen",
                        ),
                    originAlias = null,
                    originType = "primary",
                    destinationName = "Bergen katedralskole - Hovedinngang",
                    fromDate = "2024-08-19",
                    toDate = "2025-06-20",
                    approvalStatus = "approved",
                    decisionType = "county",
                    transport =
                        Transport(
                            usesMassTransit = "false",
                            usesTaxi = "true",
                            usesSelf = "false",
                            usesBoat = "false",
                            usesFerry = "false",
                            usesTrain = "false",
                            usesTaxiShuttle = "false",
                            usesSelfShuttle = "false",
                        ),
                ),
            ),
        student =
            Student(
                studentId = "87891",
                ssn = "12345678901",
                firstName = "Ola",
                middleName = null,
                lastName = "Nordmann",
                fullName = "Ola Nordmann",
                birthDate = "190784",
                address =
                    Address(
                        streetAddress = "Storgata 1",
                        postalCode = "5003",
                        city = "Bergen",
                    ),
                email = null,
                phone = null,
                municipalityNumber = "4601",
            ),
        schoolClass =
            SchoolClass(
                className = "VG2B",
                gradeLevel = "12",
            ),
        guardians =
            listOf(
                Guardian(
                    role = "guardian1",
                    ssn = "12345678902",
                    firstName = "Kari",
                    middleName = null,
                    lastName = "Nordmann",
                    fullName = "Kari Nordmann",
                    birthDate = "170384",
                    address =
                        Address(
                            streetAddress = "Storgata 1",
                            postalCode = "5003",
                            city = "Bergen",
                        ),
                    email = "kari.nordmann@example.com",
                    phone = "99887766",
                ),
                Guardian(
                    role = "guardian2",
                    ssn = "12345678903",
                    firstName = "Per",
                    middleName = null,
                    lastName = "Nordmann",
                    fullName = "Per Nordmann",
                    birthDate = "190784",
                    address =
                        Address(
                            streetAddress = "Lillegata 5B",
                            postalCode = "5004",
                            city = "Bergen",
                        ),
                    email = "per.nordmann@example.com",
                    phone = "99887755",
                ),
            ),
        correspondenceParties =
            listOf(
                CorrespondenceParty(
                    name = "Vestland fylkeskommune",
                    orgNumber = "821311632",
                    ssn = null,
                    type = "organization",
                ),
                CorrespondenceParty(
                    name = "Kari Nordmann",
                    orgNumber = null,
                    ssn = "12345678902",
                    type = "person",
                ),
            ),
        school =
            School(
                name = "Bergen katedralskole",
                schoolNumber = "12345",
                schoolType = "VGS",
                isPrivate = "false",
                isSpecial = "false",
                vigoId = "1201019",
                municipality =
                    Municipality(
                        name = "Bergen",
                        municipalityNumber = "4601",
                        countyNumber = "46",
                    ),
                organisationName = "Vestland fylkeskommune",
            ),
        upload =
            Upload(
                uploadedAt = "2024-11-15T09:32:00Z",
                uploadedBy = "saksbehandler@vestlandfk.no",
                uploadedByIdentifier = "OLNO",
                documentType = "Legeerklaering",
                storeInSecureZone = "true",
                duplicateHandling = "reject_if_duplicate",
            ),
    )
