package seg3102.carhms.application.usecases

import seg3102.carhms.application.dtos.queries.SendHikeReminderQuery
import seg3102.carhms.application.dtos.queries.ReminderDispatch

/** Commande automatique; consultation météo non bloquante. */
interface SendHikeReminder {
    fun sendHikeReminder(query: SendHikeReminderQuery): ReminderDispatch
}
