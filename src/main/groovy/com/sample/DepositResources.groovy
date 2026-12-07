package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api")
class DepositResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(DepositResources)

    @Path("/deposit")
    static void deposit() {
        logger.info("Service deposit called")
    }
}
