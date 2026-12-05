package seg3102.carhms.application.dtos.queries

import java.time.LocalDate
import java.time.OffsetDateTime

// Les identifiants d'acteur sont déterminés par le contexte authentifié, non par la requête.
// L'ensemble des DTO ci-dessous représente les données entrantes des opérations prévues.

data class BrowseHikesQuery(
    val trailName: String? = null,
    val onDate: LocalDate? = null,
    val trailDifficulty: String? = null,
)

data class RegisterHikerQuery(
    val invitationCode: String,
    val email: String,
    val password: String,
    val fullName: String,
    val phoneNumber: String,
    val homeAddress: String,
    val dateOfBirth: LocalDate,
    val emergencyContactName: String,
    val emergencyContactPhone: String,
    val skillLevel: String,
    // Pour un mineur, cette acceptation est celle du tuteur nommé ci-dessous.
    val liabilityWaiverAccepted: Boolean,
    val legalGuardianName: String? = null,
)

data class SignUpForHikeQuery(val hikeId: String)
data class CancelSignUpQuery(val registrationId: String)

data class UpdateHikerProfileQuery(
    val fullName: String,
    val phoneNumber: String,
    val homeAddress: String,
    val emergencyContactName: String,
    val emergencyContactPhone: String,
    val skillLevel: String,
)

data class UpdateMembershipStatusQuery(
    val hikerId: String,
    val newStatus: String, // ACTIVE, EXPIRED, SUSPENDED
)

data class ApproveHikingOrganizerQuery(
    val hikerId: String,
    val certificateNumber: String,
    val issuedOn: LocalDate,
    val expiresOn: LocalDate,
    val organizerLevel: String,
)

data class CloseHikeQuery(val hikeId: String)
data class SendHikeReminderQuery(val hikeId: String, val runDate: LocalDate)

data class CreateHikeQuery(
    val title: String,
    val description: String,
    val nccTrailId: String,
    val startsAt: OffsetDateTime,
    val expectedDurationMinutes: Int,
    val signupDeadline: OffsetDateTime,
    val capacity: Int,
)

data class CancelHikeQuery(val hikeId: String, val reason: String)
