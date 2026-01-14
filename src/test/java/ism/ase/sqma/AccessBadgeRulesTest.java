package ism.ase.sqma;

import org.junit.Test;

import static org.junit.Assert.*;

public class AccessBadgeRulesTest {

    @Test
    public void testCanEnterBuilding_DeniedOutsideWorkingHours(){
        AccessBadgeService s = new AccessBadgeService();
        assertFalse(s.canEnterBuilding(true, 8));
        assertFalse(s.canEnterBuilding(true, 18));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCanEnterBuilding_InvalidHourThrows(){
        AccessBadgeService s = new AccessBadgeService();
        s.canEnterBuilding(true, 99);
    }

    @Test
    public void testIsBlockedRule(){
        AccessBadgeService s = new AccessBadgeService();
        assertFalse(s.isBlocked(0));
        assertFalse(s.isBlocked(2));
        assertTrue(s.isBlocked(3));
        assertTrue(s.isBlocked(10));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testIsBlocked_NegativeThrows() {
        AccessBadgeService s = new AccessBadgeService();
        s.isBlocked(-1);
    }
}
