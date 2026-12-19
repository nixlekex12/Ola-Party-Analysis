package com.inmobi.media;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.RootConfig;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@VisibleForTesting
public final class y2 extends ea {

    @NotNull
    public static final a C = null;
    public final int A;

    @NotNull
    public final String B;

    @NotNull
    public final Map<String, Config> y;
    public final int z;

    public static final class a {
        public a() {
        }

        public static final String a(a r0, Map r1, String r2, boolean r3) {
            a r4 = y2.C;
            Object r5 = r1.get("root");
            boolean r6 = true;
            if (r5 == null) goto L5;
            boolean r7 = true;
        L6:
            if (r7 == true) goto L16;
            if (r2 == null) goto L15;
            if (kotlin.text.h.f1(r2).toString().length() == 0) goto L12;
            r6 = false;
        L12:
            if (r6 == true) goto L16;
            return r2;
        L15:
            throw new NullPointerException("null cannot be cast to non-null type kotlin.CharSequence");
        L16:
            return RootConfig.DEFAULT_FALLBACK_URL;
        L5:
            r7 = false;
            goto L6
        }
    }

    static {
        C = new a();
    }

    @JvmOverloads
    public y2(@NotNull Map<String, Config> r13, @NotNull ce r14, @NotNull String r15, int r16, int r17, boolean r18, boolean r19, @NonNull @NotNull String r20) {
        Intrinsics.checkNotNullParameter(r13, "requestedConfigMap");
        Intrinsics.checkNotNullParameter(r14, "uidMap");
        Intrinsics.checkNotNullParameter(r15, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r20, "accountId");
        super("POST", a.a(C, r13, r15, r18), r14, r19, null, "application/x-www-form-urlencoded", false, 64);
        this.y = r13;
        this.z = r16;
        this.A = r17;
        this.B = r20;
    }

    @Override // com.inmobi.media.ea
    @WorkerThread
    public void f() {
        this.u = false;
        super.f();
        Map<String, String> r0 = this.k;
        if (r0 == null) goto L14;
        v2 r1 = new v2();
        JSONArray r2 = new JSONArray();     // Catch: JSONException -> L12
        Iterator<T> r3 = this.y.entrySet().iterator();     // Catch: JSONException -> L12
    L8:
        if (r3.hasNext() == false) goto L10;
        Map.Entry r4 = (Map.Entry) r3.next();     // Catch: JSONException -> L12
        JSONObject r5 = new JSONObject();     // Catch: JSONException -> L12
        r5.put("n", r4.getKey());     // Catch: JSONException -> L12
        r5.put("t", r1.a((String) r4.getKey(), ((Config) r4.getValue()).getAccountId$media_release()));     // Catch: JSONException -> L12
        r2.put(r5);     // Catch: JSONException -> L12
        goto L8
    L10:
        String r6 = r2.toString();     // Catch: JSONException -> L12
        Intrinsics.checkNotNullExpressionValue(r6, "payloadJsonArray.toString()");     // Catch: JSONException -> L12
    L13:
        String r7 = r0.put("p", r6);
    L12:
        r6 = "";
    L14:
        Map<String, String> r8 = this.k;
        if (r8 == null) goto L22;
        String r9 = r8.put("im-accid", this.B);
        return;
    }

    @NotNull
    public final Map<String, Config> g() {
        return this.y;
    }
}
