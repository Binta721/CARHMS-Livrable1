package seg3102.carhms.application.usecases

import seg3102.carhms.application.dtos.queries.BrowseHikesQuery
import seg3102.carhms.application.dtos.queries.HikeSummary

/** Fonction de lecture : l’énoncé exige une interface pour ce cas d’utilisation, bien qu’il ne modifie pas le domaine. */
interface BrowseHikes {
    fun browseHikes(query: BrowseHikesQuery): List<HikeSummary>
}
