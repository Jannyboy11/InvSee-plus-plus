package com.janboerman.invsee.translations;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

import static com.janboerman.invsee.translations.MessageKey.*;

public final class Messages {

    private final ConcurrentMap<String/*key*/, String/*template*/> messageTemplatesByKey = new ConcurrentHashMap<>();

    public Messages() {
    }

    // /invsee command

    public String invseeCanOnlyBeExecutedByPlayer() {
        return getMessageTemplate(INVSEE_CAN_ONLY_BE_EXECUTED_BY_PLAYERS);
    }

    public String invseeErrorOccurred(String playerNameOrUUID) {
        return getMessageTemplate(INVSEE_ERROR_OCCURRED)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String invseeNotCreatedTargetPlayerDoesNotExist(String playerNameOrUUID) {
        return getMessageTemplate(INVSEE_NOT_CREATED_TARGET_DOES_NOT_EXIST)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String invseeNotCreatedUnknownTarget(String playerNameOrUUID) {
        return getMessageTemplate(INVSEE_NOT_CREATED_UNKNOWN_TARGET)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String invseeNotCreatedTargetIsExempted(String playerNameOrUUID) {
        return getMessageTemplate(INVSEE_NOT_CREATED_TARGET_IS_EXEMPTED)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String invseeNotCreatedTargetOfflineSupportDisabled(String playerNameOrUUID) {
        return getMessageTemplate(INVSEE_NOT_CREATED_OFFLINE_SUPPORT_DISABLED)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String invseeNotCreatedOther(String playerNameOrUUID) {
        return getMessageTemplate(INVSEE_NOT_CREATED_OTHER)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String invseeNotOpenedEventCancelled(String playerNameOrUUID) {
        return getMessageTemplate(INVSEE_NOT_OPENED_EVENT_CANCELLED)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String invseeNotOpenedOther(String playerNameOrUUID) {
        return getMessageTemplate(INVSEE_NOT_OPENED_OTHER)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    // /endersee command

    public String enderseeCanOnlyBeExecutedByPlayer() {
        return getMessageTemplate(ENDERSEE_CAN_ONLY_BE_EXECUTED_BY_PLAYERS);
    }

    public String enderseeErrorOccurred(String playerNameOrUUID) {
        return getMessageTemplate(ENDERSEE_ERROR_OCCURRED)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String enderseeNotCreatedTargetPlayerDoesNotExist(String playerNameOrUUID) {
        return getMessageTemplate(ENDERSEE_NOT_CREATED_TARGET_DOES_NOT_EXIST)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String enderseeNotCreatedUnknownTarget(String playerNameOrUUID) {
        return getMessageTemplate(ENDERSEE_NOT_CREATED_UNKNOWN_TARGET)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String enderseeNotCreatedTargetIsExempted(String playerNameOrUUID) {
        return getMessageTemplate(ENDERSEE_NOT_CREATED_TARGET_IS_EXEMPTED)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String enderseeNotCreatedTargetOfflineSupportDisabled(String playerNameOrUUID) {
        return getMessageTemplate(ENDERSEE_NOT_CREATED_OFFLINE_SUPPORT_DISABLED)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String enderseeNotCreatedOther(String playerNameOrUUID) {
        return getMessageTemplate(ENDERSEE_NOT_CREATED_OTHER)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String enderseeNotOpenedEventCancelled(String playerNameOrUUID) {
        return getMessageTemplate(ENDERSEE_NOT_OPENED_EVENT_CANCELLED)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }

    public String enderseeNotOpenedOther(String playerNameOrUUID) {
        return getMessageTemplate(ENDERSEE_NOT_OPENED_OTHER)
                .replace("{playerNameOrUUID}", playerNameOrUUID);
    }


    //

    private String getMessageTemplate(MessageKey key) {
        return messageTemplatesByKey.getOrDefault(key.key, key.defaultValue);
    }
}
