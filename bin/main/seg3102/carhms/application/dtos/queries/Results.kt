package seg3102.carhms.application.dtos.queries

import java.time.OffsetDateTime

data class HikeSummary(
    val id: String,
    val title: String,
    val trailName: String,
    val trailDifficulty: String,
    val startsAt: OffsetDateTime,
    val organizerName: String,
    val remainingPlaces: Int,
    val suitableForCurrentHiker: Boolean? = null,
)

data class HikerRegistered(val hikerId: String, val membershipStatus: String)
data class HikeCreated(val hikeId: String, val status: String)
data class HikeClosed(val hikeId: String, val status: String)
data class HikeCancelled(val hikeId: String, val cancelledRegistrations: Int)
data class RegistrationOutcome(
    val registrationId: String,
    val status: String, // CONFIRMED or WAITLISTED
    val waitingListPosition: Int? = null,
)
data class CancellationOutcome(
    val registrationId: String,
    val promotedRegistrationId: String? = null,
)
data class ProfileUpdated(val hikerId: String)
data class MembershipStatusUpdated(val hikerId: String, val newStatus: String)
data class OrganizerApproved(val hikerId: String, val certificateNumber: String)
data class ReminderDispatch(val hikeId: String, val recipientCount: Int)
