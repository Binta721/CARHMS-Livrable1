package seg3102.carhms.application.usecases

import seg3102.carhms.application.dtos.queries.CancelHikeQuery
import seg3102.carhms.application.dtos.queries.HikeCancelled

/** Organisateur responsable ou administrateur avant la randonnée. */
interface CancelHike {
    fun cancelHike(query: CancelHikeQuery): HikeCancelled
}
