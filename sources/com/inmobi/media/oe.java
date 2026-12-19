package com.inmobi.media;

import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class oe {

    @JvmField
    @NotNull
    public static final List<String> h = null;
    public final int a;
    public final int b;

    @Nullable
    public String c;

    @Nullable
    public final String d;

    @NotNull
    public final List<a> e;

    @NotNull
    public final List<p9> f;
    public boolean g;

    public static final class a {
        public byte a;

        @Nullable
        public String b;

        public a(byte r1, @Nullable String r2) {
            this.a = r1;
            this.b = r2;
        }

        @NotNull
        public String toString() {
            JSONObject r0 = new JSONObject();
            byte r2 = this.a;     // Catch: JSONException -> L19
            String r3 = "unknown";
            if (r2 != 0) goto L8;
        L16:
            r0.put("type", r3);     // Catch: JSONException -> L19
            r0.put(RemoteMessageConst.Notification.CONTENT, this.b);     // Catch: JSONException -> L19
            String r1 = r0.toString();
            Intrinsics.checkNotNullExpressionValue(r1, "resourceJson.toString()");
            return r1;
        L8:
            if (r2 != 1) goto L11;
            r3 = "static";
            goto L16
        L11:
            if (r2 != 2) goto L14;
            r3 = "html";
            goto L16
        L14:
            if (r2 != 3) goto L16;
            r3 = "iframe";
        L19:
            e = move-exception;
            List<String> r4 = oe.h;
            Intrinsics.checkNotNullExpressionValue("oe", "TAG");
            Intrinsics.o("Error serializing resource: ", e.getMessage());
            w5.a.a(new g2(e));
            return "";
        }
    }

    static {
        h = kotlin.collections.r.p(new String[]{"image/jpeg", "image/png", "image/jpg"});
    }

    public oe(int r1, int r2, @Nullable String r3, @Nullable String r4) {
        this.a = r1;
        this.b = r2;
        this.c = null;
        this.d = r4;
        this.e = new ArrayList();
        this.f = new ArrayList();
    }

    @NotNull
    public final List<a> a(int r5) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.e.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        a r2 = (a) r1.next();
        if (r2.a != r5) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    @NotNull
    public final List<p9> a(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "trackerEventType");
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.f.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        p9 r2 = (p9) r1.next();
        if (Intrinsics.c(r2.c, r5) == false) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }

    public final void a(@NotNull a r2) {
        Intrinsics.checkNotNullParameter(r2, "resource");
        this.e.add(r2);
    }

    public final void a(@NotNull p9 r2) {
        Intrinsics.checkNotNullParameter(r2, "tracker");
        this.f.add(r2);
    }

    @NotNull
    public String toString() {
        JSONObject r0 = new JSONObject();
        String r1 = this.d;     // Catch: JSONException -> L17
        if (r1 == null) goto L6;
        r0.put("id", r1);     // Catch: JSONException -> L17
    L6:
        r0.put("width", this.a);     // Catch: JSONException -> L17
        r0.put("height", this.b);     // Catch: JSONException -> L17
        r0.put("clickThroughUrl", this.c);     // Catch: JSONException -> L17
        JSONArray r2 = new JSONArray();     // Catch: JSONException -> L17
        Iterator<T> r3 = this.e.iterator();     // Catch: JSONException -> L17
    L8:
        if (r3.hasNext() == false) goto L10;
        r2.put(((a) r3.next()).toString());     // Catch: JSONException -> L17
        goto L8
    L10:
        r0.put("resources", r2);     // Catch: JSONException -> L17
        JSONArray r4 = new JSONArray();     // Catch: JSONException -> L17
        Iterator<T> r5 = this.f.iterator();     // Catch: JSONException -> L17
    L12:
        if (r5.hasNext() == false) goto L14;
        r4.put(((p9) r5.next()).toString());     // Catch: JSONException -> L17
        goto L12
    L14:
        r0.put("trackers", r4);     // Catch: JSONException -> L17
        String r6 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "companionAdJson.toString()");
        return r6;
    L17:
        e = move-exception;
        Intrinsics.checkNotNullExpressionValue("oe", "TAG");
        w5.a.a(new g2(e));
        return "";
    }
}
