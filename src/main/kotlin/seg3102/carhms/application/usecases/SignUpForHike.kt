package seg3102.carhms.application.usecases

import seg3102.carhms.application.dtos.queries.SignUpForHikeQuery
import seg3102.carhms.application.dtos.queries.RegistrationOutcome

/** Gère une place confirmée ou la liste d’attente. */
interface SignUpForHike {
    fun signUpForHike(query: SignUpForHikeQuery): RegistrationOutcome
}
