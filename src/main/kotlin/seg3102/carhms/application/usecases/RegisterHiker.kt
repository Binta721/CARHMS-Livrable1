package seg3102.carhms.application.usecases

import seg3102.carhms.application.dtos.queries.RegisterHikerQuery
import seg3102.carhms.application.dtos.queries.HikerRegistered

/** Enregistrement sur invitation; aucune gestion d’émission des invitations dans ce livrable. */
interface RegisterHiker {
    fun registerHiker(query: RegisterHikerQuery): HikerRegistered
}
