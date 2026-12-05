package seg3102.carhms.application.usecases

import seg3102.carhms.application.dtos.queries.CancelSignUpQuery
import seg3102.carhms.application.dtos.queries.CancellationOutcome

/** Peut déclencher une promotion FIFO. */
interface CancelSignUp {
    fun cancelSignUp(query: CancelSignUpQuery): CancellationOutcome
}
