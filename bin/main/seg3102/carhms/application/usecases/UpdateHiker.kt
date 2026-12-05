package seg3102.carhms.application.usecases

import seg3102.carhms.application.dtos.queries.*

/** CU07 : opérations distinctes selon le rôle, toutes issues du même cas d'utilisation. */
interface UpdateHiker {
    /** Le randonneur authentifié modifie son propre profil. */
    fun updateHikerProfile(query: UpdateHikerProfileQuery): ProfileUpdated

    /** L'administrateur modifie l'adhésion. */
    fun updateMembershipStatus(query: UpdateMembershipStatusQuery): MembershipStatusUpdated

    /** L'administrateur approuve un organisateur certifié. */
    fun approveHikingOrganizer(query: ApproveHikingOrganizerQuery): OrganizerApproved
}
