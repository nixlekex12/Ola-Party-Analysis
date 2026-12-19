package com.tencent.tcr.sdk.plugin.utils;

import android.os.Build;
import com.tencent.component.utils.h;
import com.tencent.tcr.sdk.api.TcrSessionConfig;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import org.twebrtc.SessionDescription;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public static String a(String r2) {
        if (r2.contains("\n") == false) goto L6;
        r2 = r2.replace("\n", "\\n");
    L6:
        if (r2.contains("\r") == true) goto L8;
        return r2;
    L8:
        return r2.replace("\r", "\\r");
    }

    public static String a(SessionDescription r6, TcrSessionConfig r7) {
        String r0 = r6.description;
        JSONObject r1 = new JSONObject();
        JSONObject r2 = new JSONObject();
        String r3 = h.a("ro.board.platform", Build.BOARD);
        r2.put("sdkType", "Android");     // Catch: Exception -> L18
        r2.put("type", r6.type);     // Catch: Exception -> L18
        r2.put("sdp", r0);     // Catch: Exception -> L18
        r2.put("sdkVersion", "3.17.0");     // Catch: Exception -> L18
        r1.put("client_cpu", r3);     // Catch: Exception -> L18
        r2.put("deviceInfo", r1);     // Catch: Exception -> L18
        if (r7 == null) goto L17;
        if (r7.preferredCodecList == null) goto L17;
        JSONArray r8 = new JSONArray();     // Catch: Exception -> L18
        Iterator<TcrSessionConfig.VideoCodecType> r9 = r7.preferredCodecList.iterator();     // Catch: Exception -> L18
    L9:
        if (r9.hasNext() == false) goto L14;
        TcrSessionConfig.VideoCodecType r4 = r9.next();     // Catch: Exception -> L18
        if (r4 == null) goto L9;
        r8.put(r4.toString());     // Catch: Exception -> L18
        goto L9
    L14:
        if (r8.length() <= 0) goto L17;
        r2.put("preferredCodecList", r8);     // Catch: Exception -> L18
    L17:
        return r2.toString();
    L18:
        e = move-exception;
        throw new RuntimeException("getClientSession failed:" + e.getMessage());
    }
}
