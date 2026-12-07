package no.novari.flyt.fskyss.gateway.instance

import no.novari.flyt.gateway.instance.HistoryClient
import no.novari.flyt.security.SourceApplication
import org.springframework.stereotype.Service

@Service
class CaseStatusService(
    private val historyClient: HistoryClient,
) {
    fun getCaseStatus(sourceApplicationInstanceId: String): CaseStatus? =
        historyClient
            .getArchiveInstanceId(SourceApplication.FSKYSS.id, sourceApplicationInstanceId)
            ?.let { CaseStatus(archiveCaseId = it) }
}
