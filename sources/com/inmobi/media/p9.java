package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class p9 {

    @NotNull
    public static final a g = null;

    @NotNull
    public final String a;
    public final int b;

    @NotNull
    public final String c;

    @Nullable
    public Map<String, String> d;

    @NotNull
    public String e;

    @Nullable
    public Map<String, ? extends Object> f;

    public static final class a {
        public a() {
        }
    }

    static {
        g = new a();
    }

    public p9(@NotNull String r8, int r9, @NotNull String r10, @Nullable Map<String, String> r11) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r10, "eventType");
        this("url_ping", r8, r9, r10, r11);
    }

    public p9(@NotNull String r4, @NotNull String r5, int r6, @NotNull String r7, @Nullable Map<String, String> r8) {
        Intrinsics.checkNotNullParameter(r4, "trackerType");
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r7, "eventType");
        this.a = r4;
        this.b = r6;
        this.c = r7;
        this.d = r8;
        int r9 = r5.length() - 1;
        int r10 = 0;
        boolean r0 = false;
    L3:
        if (r10 > r9) goto L18;
        if (r0 == true) goto L6;
        int r1 = r10;
    L8:
        if (Intrinsics.h(r5.charAt(r1), 32) > 0) goto L10;
        boolean r2 = true;
    L11:
        if (r0 == false) goto L12;
        if (r2 == false) goto L18;
        r9 = r9 - 1;
        goto L3
    L12:
        if (r2 == false) goto L13;
        r10 = r10 + 1;
        goto L3
    L13:
        r0 = true;
        goto L3
    L10:
        r2 = false;
        goto L11
    L6:
        r1 = r9;
    L18:
        this.e = r5.subSequence(r10, r9 + 1).toString();
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    public final void a(@Nullable Map<String, String> r1) {
        this.d = r1;
    }

    @Nullable
    public final Map<String, String> b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.e;
    }

    @NotNull
    public String toString() {
        JSONObject r0 = new JSONObject();
        r0.put("type", this.a);     // Catch: JSONException -> L9
        r0.put(RemoteMessageConst.Notification.URL, this.e);     // Catch: JSONException -> L9
        r0.put("eventType", this.c);     // Catch: JSONException -> L9
        r0.put("eventId", this.b);     // Catch: JSONException -> L9
        ha r2 = ha.a;     // Catch: JSONException -> L9
        Map<String, String> r3 = this.d;     // Catch: JSONException -> L9
        if (r3 != null) goto L6;
        r3 = new HashMap();     // Catch: JSONException -> L9
    L6:
        r0.put("extras", r2.a(r3, ","));     // Catch: JSONException -> L9
        String r1 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r1, "trackerJson.toString()");
        return r1;
    L9:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("p9", "TAG");
        w5.a.a(new g2(e));
        return "";
    }
}
