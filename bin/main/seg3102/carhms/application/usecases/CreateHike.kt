package seg3102.carhms.application.usecases

import seg3102.carhms.application.dtos.queries.CreateHikeQuery
import seg3102.carhms.application.dtos.queries.HikeCreated

/** Respecte permission CCN, saison, difficulté et certification. */
interface CreateHike {
    fun createHike(query: CreateHikeQuery): HikeCreated
}
