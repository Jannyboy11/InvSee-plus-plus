package com.janboerman.invsee.translations;

public enum MessageKey {

    // /invsee command
    INVSEE_CAN_ONLY_BE_EXECUTED_BY_PLAYERS("invsee.canonlybeexecutedbyplayers", "This command can only be used by players!"),
    INVSEE_ERROR_OCCURRED("invsee.erroroccurred", "An error occurred while trying to open {playerNameOrUUID}'s inventory."),

    INVSEE_NOT_CREATED_TARGET_DOES_NOT_EXIST("invsee.notcreated.targetdoesnotexist", "Player {playerNameOrUUID} does not exist."),
    INVSEE_NOT_CREATED_UNKNOWN_TARGET("invsee.notcreated.unknowntarget", "Player {playerNameOrUUID} has not logged onto the server yet."),
    INVSEE_NOT_CREATED_TARGET_IS_EXEMPTED("invsee.notcreated.targetexempted", "Player {playerNameOrUUID} is exempted from being spectated."),
    INVSEE_NOT_CREATED_OFFLINE_SUPPORT_DISABLED("invsee.notcreated.offlinesupportdisabled", "Spectating offline players' inventories is disabled."),
    INVSEE_NOT_CREATED_OTHER("invsee.notcreated.other", "Could not create {playerNameOrUUID}'s inventory for an unknown reason."),

    INVSEE_NOT_OPENED_EVENT_CANCELLED("invsee.notopened.eventcancelled", "Another plugin prevented you from spectating {playerNameOrUUID}'s inventory."),
    INVSEE_NOT_OPENED_OTHER("invsee.notopened.other", "Could not open {playerNameOrUUID}'s inventory for an unknown reason."),

    // /endersee command
    ENDERSEE_CAN_ONLY_BE_EXECUTED_BY_PLAYERS("endersee.canonlybeexecutedbyplayers", "This command can only be used by players!"),
    ENDERSEE_ERROR_OCCURRED("endersee.erroroccurred", "An error occurred while trying to open {playerNameOrUUID}'s enderchest."),

    ENDERSEE_NOT_CREATED_TARGET_DOES_NOT_EXIST("endersee.notcreated.targetdoesnotexist", "Player {playerNameOrUUID} does not exist."),
    ENDERSEE_NOT_CREATED_UNKNOWN_TARGET("endersee.notcreated.unknowntarget", "Player {playerNameOrUUID} has not logged onto the server yet."),
    ENDERSEE_NOT_CREATED_TARGET_IS_EXEMPTED("endersee.notcreated.targetexempted", "Player {playerNameOrUUID} is exempted from being spectated."),
    ENDERSEE_NOT_CREATED_OFFLINE_SUPPORT_DISABLED("endersee.notcreated.offlinesupportdisabled", "Spectating offline players' enderchests is disabled."),
    ENDERSEE_NOT_CREATED_OTHER("endersee.notcreated.other", "Could not create {playerNameOrUUID}'s enderchest for an unknown reason."),

    ENDERSEE_NOT_OPENED_EVENT_CANCELLED("endersee.notopened.eventcancelled", "Another plugin prevented you from spectating {playerNameOrUUID}'s enderchest."),
    ENDERSEE_NOT_OPENED_OTHER("endersee.notopened.other", "Could not open {playerNameOrUUID}'s enderchest for an unknown reason."),


    ;

    final String key;
    final String defaultValue;

    MessageKey(String key, String defaultValue) {
        this.key = key;
        this.defaultValue = defaultValue;
    }

    @Override
    public String toString() {
        return key;
    }
}
