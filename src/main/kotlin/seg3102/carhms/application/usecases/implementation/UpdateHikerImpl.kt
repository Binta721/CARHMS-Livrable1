package seg3102.carhms.application.usecases.implementation

import seg3102.carhms.application.dtos.queries.*
import seg3102.carhms.application.usecases.UpdateHiker

/** Squelette RED : aucune logique metier ni dependance de domaine inventee. */
class UpdateHikerImpl : UpdateHiker {
    override fun updateHikerProfile(query: UpdateHikerProfileQuery): ProfileUpdated =
        TODO("UpdateHiker.updateHikerProfile: implementation metier non commencee")

    override fun updateMembershipStatus(query: UpdateMembershipStatusQuery): MembershipStatusUpdated =
        TODO("UpdateHiker.updateMembershipStatus: implementation metier non commencee")

    override fun approveHikingOrganizer(query: ApproveHikingOrganizerQuery): OrganizerApproved =
        TODO("UpdateHiker.approveHikingOrganizer: implementation metier non commencee")
}
