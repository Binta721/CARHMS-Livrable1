package seg3102.carhms.application.usecases

import seg3102.carhms.application.dtos.queries.CloseHikeQuery
import seg3102.carhms.application.dtos.queries.HikeClosed

/** Commande déclenchée automatiquement à l’échéance. */
interface CloseHike {
    fun closeHike(query: CloseHikeQuery): HikeClosed
}
