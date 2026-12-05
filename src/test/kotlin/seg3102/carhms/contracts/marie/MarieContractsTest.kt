package seg3102.carhms.contracts.marie

import org.junit.platform.suite.api.IncludeEngines
import org.junit.platform.suite.api.SelectClasspathResource
import org.junit.platform.suite.api.SelectClasspathResources
import org.junit.platform.suite.api.Suite

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResources(
    SelectClasspathResource("contracts/register_hiker.feature"),
    SelectClasspathResource("contracts/sign_up_for_hike.feature"),
    SelectClasspathResource("contracts/cancel_sign_up.feature"),
    SelectClasspathResource("contracts/update_hiker_profile.feature"),
    SelectClasspathResource("contracts/update_membership_status.feature"),
    SelectClasspathResource("contracts/approve_hiking_organizer.feature"),
)
class MarieContractsTest
