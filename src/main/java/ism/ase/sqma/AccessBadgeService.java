package ism.ase.sqma;

public class AccessBadgeService {

    // badge format is "AB-1234" (it has AB mandatory and then any 4 digits)
    public boolean isBadgeIdValid(String badgeId) {
        if(badgeId == null) return false;
        return badgeId.matches("^AB-\\d{4}$");
    }

    // working hours are 9-17 and hours format are 0-23
    // access only if badge is active
    public boolean canEnterBuilding(boolean badgeActive, int hour) {
        if(hour < 0 || hour > 23){
            throw new IllegalArgumentException("Hour must be between 0 and 23");
        }
        return badgeActive && hour >= 9 && hour <= 17;
    }

    // the badge is blocked after 3 failed attempts
    public boolean isBlocked(int failedAttempts){
        if(failedAttempts < 0){
            throw new IllegalArgumentException("Failed attempts cannot be negative");
        }
        return failedAttempts >= 3;
    }
}

