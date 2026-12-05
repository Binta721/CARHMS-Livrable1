package seg3102.carhms.contracts.marie

import io.cucumber.java.fr.Quand
import seg3102.carhms.application.dtos.queries.CancelSignUpQuery
import seg3102.carhms.application.dtos.queries.CancellationOutcome
import seg3102.carhms.application.dtos.queries.HikerRegistered
import seg3102.carhms.application.dtos.queries.ProfileUpdated
import seg3102.carhms.application.dtos.queries.RegisterHikerQuery
import seg3102.carhms.application.dtos.queries.RegistrationOutcome
import seg3102.carhms.application.dtos.queries.SignUpForHikeQuery
import seg3102.carhms.application.dtos.queries.UpdateHikerProfileQuery
import seg3102.carhms.application.usecases.implementation.CancelSignUpImpl
import seg3102.carhms.application.usecases.implementation.RegisterHikerImpl
import seg3102.carhms.application.usecases.implementation.SignUpForHikeImpl
import seg3102.carhms.application.usecases.implementation.UpdateHikerImpl

/**
 * Appels techniques seulement. Cucumber crée une instance par scénario.
 * Les étapes de préparation devront fournir les requêtes à partir des fixtures validées.
 * Aucun état du domaine, identité d'acteur ou résultat attendu n'est fabriqué ici.
 */
class MarieCommandSteps {
    var registerQuery: RegisterHikerQuery? = null
    var signUpQuery: SignUpForHikeQuery? = null
    var cancelQuery: CancelSignUpQuery? = null
    var profileQuery: UpdateHikerProfileQuery? = null

    var registrationResult: Result<HikerRegistered>? = null
        private set
    var signUpResult: Result<RegistrationOutcome>? = null
        private set
    var cancellationResult: Result<CancellationOutcome>? = null
        private set
    var profileResult: Result<ProfileUpdated>? = null
        private set

    @Quand("je soumets une demande d'enregistrement complète")
    fun submitRegistration() {
        val query = requireNotNull(registerQuery) { "Fixture RegisterHikerQuery non préparée." }
        registrationResult = invokeCommand { RegisterHikerImpl().registerHiker(query) }
    }

    @Quand("^(?:je m'inscris à la randonnée|je m'inscris à cette randonnée|je demande une inscription|le randonneur demande une inscription)$")
    fun submitSignUp() {
        val query = requireNotNull(signUpQuery) { "Fixture SignUpForHikeQuery non préparée." }
        signUpResult = invokeCommand { SignUpForHikeImpl().signUpForHike(query) }
    }

    @Quand("^(?:le randonneur confirmé annule son inscription|il annule cette inscription|il tente de l'annuler)$")
    fun submitCancellation() {
        val query = requireNotNull(cancelQuery) { "Fixture CancelSignUpQuery non préparée." }
        cancellationResult = invokeCommand { CancelSignUpImpl().cancelSignUp(query) }
    }

    @Quand("il soumet un nouveau numéro de téléphone et une adresse valides")
    fun submitProfileUpdate() {
        val query = requireNotNull(profileQuery) { "Fixture UpdateHikerProfileQuery non préparée." }
        profileResult = invokeCommand { UpdateHikerImpl().updateHikerProfile(query) }
    }

    // Les exceptions sont conservées pour les futures assertions de refus.
    // Les Error, notamment NotImplementedError produit par TODO(), restent des échecs.
    private fun <T> invokeCommand(command: () -> T): Result<T> = try {
        Result.success(command())
    } catch (error: Exception) {
        Result.failure(error)
    }
}
