package ism.ase.sqma;

import org.junit.Test;
import static org.junit.Assert.*;

public class AccessBadgeBasicTest {

    @Test
    public void testValidBadgeId(){
        AccessBadgeService s = new AccessBadgeService();
        assertTrue(s.isBadgeIdValid("AB-1234"));
        assertFalse(s.isBadgeIdValid("AB-12"));
        assertFalse(s.isBadgeIdValid("XY-1234"));
    }

    @Test
    public void testCanEnterBuilding_Allowed(){
        AccessBadgeService s = new AccessBadgeService();
        assertTrue(s.canEnterBuilding(true, 9));
        assertTrue(s.canEnterBuilding(true, 12));
        assertTrue(s.canEnterBuilding(true, 17));
    }

    @Test
    public void testCanEnterBuilding_DeniedIfInactive(){
        AccessBadgeService s = new AccessBadgeService();
        assertFalse(s.canEnterBuilding(false, 10));
    }
}
