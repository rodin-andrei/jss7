package org.restcomm.protocols.ss7.m3ua.impl;

import static org.testng.Assert.assertEquals;

import org.restcomm.protocols.ss7.mtp.Mtp3StatusCause;
import org.testng.annotations.Test;

/**
 * Checks mapping of M3UA DUPU Unavailability Cause (RFC 4666 3.4.5) to MTP3 status cause
 */
public class DupuCauseMappingTest {

    @Test
    public void testCauseMapping() {
        assertEquals(SignalingNetworkManagementHandler.getMtp3StatusCause(0), Mtp3StatusCause.UserPartUnavailability_Unknown);
        assertEquals(SignalingNetworkManagementHandler.getMtp3StatusCause(1),
                Mtp3StatusCause.UserPartUnavailability_UnequippedRemoteUser);
        assertEquals(SignalingNetworkManagementHandler.getMtp3StatusCause(2),
                Mtp3StatusCause.UserPartUnavailability_InaccessibleRemoteUser);
    }

    @Test
    public void testUndefinedCauseIsNeverNull() {
        assertEquals(SignalingNetworkManagementHandler.getMtp3StatusCause(5), Mtp3StatusCause.UserPartUnavailability_Unknown);
    }
}
