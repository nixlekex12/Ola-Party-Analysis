package com.heytap.mcssdk;

import android.content.Context;
import com.heytap.mcssdk.callback.PushCallback;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
interface c {
    @Deprecated
    void clearNotificationType(JSONObject r1);

    void clearNotifications(JSONObject r1);

    void getAliases(JSONObject r1);

    void getNotificationStatus(JSONObject r1);

    void getRegister(JSONObject r1);

    void getTags(JSONObject r1);

    void getUserAccounts(JSONObject r1);

    void openNotificationSettings(JSONObject r1);

    void pausePush(JSONObject r1);

    void register(Context r1, String r2, String r3, JSONObject r4, PushCallback r5);

    void resumePush(JSONObject r1);

    void setAliases(List<String> r1, JSONObject r2);

    @Deprecated
    void setNotificationType(int r1, JSONObject r2);

    void setPushTime(List<Integer> r1, int r2, int r3, int r4, int r5, JSONObject r6);

    void setTags(List<String> r1, JSONObject r2);

    @Deprecated
    void setUserAccount(String r1, JSONObject r2);

    @Deprecated
    void setUserAccounts(List<String> r1, JSONObject r2);

    void unRegister(JSONObject r1);

    void unsetAlias(String r1, JSONObject r2);

    @Deprecated
    void unsetAliases(List<String> r1, JSONObject r2);

    void unsetTags(List<String> r1, JSONObject r2);

    @Deprecated
    void unsetUserAccounts(List<String> r1, JSONObject r2);
}
