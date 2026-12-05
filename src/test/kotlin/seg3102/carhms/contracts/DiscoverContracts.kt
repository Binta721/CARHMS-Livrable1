package seg3102.carhms.contracts

import org.junit.platform.engine.discovery.DiscoverySelectors.selectClass
import org.junit.platform.launcher.EngineFilter
import org.junit.platform.launcher.core.LauncherDiscoveryRequestBuilder
import org.junit.platform.launcher.core.LauncherFactory

/** Vérification technique du plan JUnit, sans exécution ni définition d'étapes métier. */
object DiscoverContracts {
    @JvmStatic
    fun main(args: Array<String>) {
        val request = LauncherDiscoveryRequestBuilder.request()
            .selectors(selectClass(args.firstOrNull()?.let { Class.forName(it) } ?: ContractsTest::class.java))
            .filters(EngineFilter.includeEngines("junit-platform-suite"))
            .build()
        val plan = LauncherFactory.create().discover(request)
        val identifiers = plan.roots.flatMap { plan.getDescendants(it) }
        val scenarios = identifiers.filter { it.isTest }
        check(scenarios.isNotEmpty()) { "Aucun scénario Cucumber découvert." }
        scenarios.sortedBy { it.uniqueId }.forEach { println(it.displayName) }
        println("Scénarios Cucumber découverts : ${scenarios.size}")
        println("Aucune étape exécutée; les étapes non définies seront signalées par la tâche test.")
    }
}
