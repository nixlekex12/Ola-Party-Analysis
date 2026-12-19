package com.inmobi.media;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class l7 {

    @NotNull
    public static final SimpleDateFormat a = null;

    static {
        a = new SimpleDateFormat("MMM dd, yyyy HH:mm:ss.SSS ZZZZ", Locale.ENGLISH);
    }

    @NotNull
    public static final JSONObject a(@NotNull i7 r3, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r3, "logLevel");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
        JSONObject r1 = new JSONObject();
        r1.put("scope", r3.name());
        r1.put("timestamp", a.format(new Date()));
        r1.put(RemoteMessageConst.Notification.TAG, r4);
        r1.put(RemoteMessageConst.DATA, r5);
        return r1;
    }
}
