package com.heytap.mcssdk;

import android.content.Context;
import com.heytap.mcssdk.callback.PushCallback;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
interface b extends c {
    @Deprecated
    void clearNotificationType();

    void clearNotifications();

    void getAliases();

    void getNotificationStatus();

    void getRegister();

    String getRegisterID();

    void getTags();

    @Deprecated
    void getUserAccounts();

    void openNotificationSettings();

    void pausePush();

    void register(Context r1, String r2, String r3, PushCallback r4);

    void requestNotificationPermission();

    void resumePush();

    void setAliases(List<String> r1);

    @Deprecated
    void setNotificationType(int r1);

    void setPushTime(List<Integer> r1, int r2, int r3, int r4, int r5);

    void setRegisterID(String r1);

    void setTags(List<String> r1);

    @Deprecated
    void setUserAccount(String r1);

    @Deprecated
    void setUserAccounts(List<String> r1);

    void unRegister();

    void unsetAlias(String r1);

    @Deprecated
    void unsetAliases(List<String> r1);

    void unsetTags(List<String> r1);

    @Deprecated
    void unsetUserAccounts(List<String> r1);
}
