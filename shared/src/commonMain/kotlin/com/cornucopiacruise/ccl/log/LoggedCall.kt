package com.cornucopiacruise.ccl.log

import co.touchlab.kermit.Logger
import kotlin.coroutines.cancellation.CancellationException

suspend inline fun <T> loggedCall(
    logger: Logger,
    operation: String,
    crossinline onError: (Exception) -> T,
    crossinline block: suspend () -> T
): T {
    logger.d { "$operation started" }

    return try {
        block().also {
            logger.i { "$operation successful" }
        }
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        logger.e(e) { "$operation failed" }
        onError(e)
    }
}