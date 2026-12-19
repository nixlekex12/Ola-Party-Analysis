package com.inmobi.media;

import androidx.annotation.WorkerThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.Config;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@WorkerThread
public final class z2 {

    @NotNull
    public static final a e = null;

    @NotNull
    public fa a;

    @NotNull
    public TreeMap<String, Config> b;

    @NotNull
    public Map<String, b> c;
    public w2 d;

    public static final class a {
        public a() {
        }

        public static final Pair a(a r6, Map r7) {
            if (r7.isEmpty() == true) goto L12;
            ArrayList r8 = new ArrayList();
            ArrayList r0 = new ArrayList();
            v2 r1 = new v2();
            Iterator r9 = r7.entrySet().iterator();
        L7:
            if (r9.hasNext() == false) goto L10;
            Map.Entry r2 = (Map.Entry) r9.next();
            String r3 = (String) r2.getKey();
            long r4 = r1.a(r3, ((Config) r2.getValue()).getAccountId$media_release());
            r8.add(r3);
            r0.add(Long.valueOf(r4));
            goto L7
        L10:
            return kotlin.o.a(r8, r0);
        L12:
            return kotlin.o.a(kotlin.collections.r.m(), kotlin.collections.r.m());
        }
    }

    public final class b {

        @NotNull
        public Config a;
        public int b;

        @Nullable
        public w2 c;

        public b(z2 r2, @Nullable JSONObject r3, @NotNull Config r4) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            Intrinsics.checkNotNullParameter(r4, "config");
            this.a = r4;
            this.b = -1;
            if (r3 == null) goto L7;
            a(r3);
            return;
        }

        public final void a(JSONObject r11) {
            a r1 = z2.e;     // Catch: JSONException -> L27
            int r2 = r11.getInt("status");     // Catch: JSONException -> L27
            int r3 = 500;
            if (r2 == 200) goto L11;
            if (r2 == 304) goto L10;
            if (r2 == 404) goto L9;
            if (r2 == 500) goto L12;
            r3 = -1;
        L12:
            this.b = r3;     // Catch: JSONException -> L27
            if (r3 != 200) goto L23;
            JSONObject r6 = r11.getJSONObject(RemoteMessageConst.Notification.CONTENT);     // Catch: JSONException -> L27
            Config.a r4 = Config.Companion;     // Catch: JSONException -> L27
            String r5 = this.a.getType();     // Catch: JSONException -> L27
            Intrinsics.checkNotNullExpressionValue(r6, "contentJson");     // Catch: JSONException -> L27
            Config r12 = r4.a(r5, r6, this.a.getAccountId$media_release(), System.currentTimeMillis());     // Catch: JSONException -> L27
            if (r12 != null) goto L18;
            this.c = new w2((byte) 3, "The received config has failed backend contract.");     // Catch: JSONException -> L27
        L19:
            Intrinsics.checkNotNullExpressionValue("z2", "TAG");     // Catch: JSONException -> L27
            this.a.getType();     // Catch: JSONException -> L27
            this.a.isValid();     // Catch: JSONException -> L27
            if (this.a.isValid() == true) goto L34;
            w2 r13 = new w2((byte) 2, "The received config has failed validation.");     // Catch: JSONException -> L27
            Intrinsics.checkNotNullExpressionValue("z2", "TAG");     // Catch: JSONException -> L27
            this.a.getType();     // Catch: JSONException -> L27
            Unit r7 = Unit.a;     // Catch: JSONException -> L27
        L22:
            this.c = r13;     // Catch: JSONException -> L27
            return;
        L34:
            return;
        L18:
            Intrinsics.checkNotNullParameter(r12, "<set-?>");     // Catch: JSONException -> L27
            this.a = r12;     // Catch: JSONException -> L27
            goto L19
        L23:
            if (r3 != 304) goto L25;
            Intrinsics.checkNotNullExpressionValue("z2", "TAG");     // Catch: JSONException -> L27
            this.a.getType();     // Catch: JSONException -> L27
            return;
        L25:
            r13 = new w2((byte) 1, "Internal error");     // Catch: JSONException -> L27
            Intrinsics.checkNotNullExpressionValue("z2", "TAG");     // Catch: JSONException -> L27
            this.a.getType();     // Catch: JSONException -> L27
            Unit r8 = Unit.a;     // Catch: JSONException -> L27
            goto L22
        L9:
            r3 = 404;
            goto L12
        L10:
            r3 = 304;
            goto L12
        L11:
            r3 = CrashConfig.DEFAULT_MAX_NO_OF_LINES;
        L27:
            e = move-exception;
            String r14 = e.getLocalizedMessage();
            if (r14 != null) goto L31;
            r14 = "Exception in config validation";
        L31:
            w2 r9 = new w2((byte) 2, r14);
            a r15 = z2.e;
            this.a.getType();
            Unit r16 = Unit.a;
            this.c = r9;
        }
    }

    static {
        e = new a();
    }

    public z2(@NotNull y2 r2, @NotNull fa r3) {
        Intrinsics.checkNotNullParameter(r2, "networkRequest");
        Intrinsics.checkNotNullParameter(r3, "mNetworkResponse");
        this.a = r3;
        this.b = new TreeMap(r2.g());
        this.c = new LinkedHashMap();
        c();
    }

    public final w2 a() {
        w2 r0 = this.d;
        if (r0 != null) goto L6;
        Intrinsics.x("mError");
        return null;
    L6:
        return r0;
    }

    public final boolean b() {
        ca r0 = this.a.c;
        g4 r1 = null;
        if (r0 != null) goto L5;
        g4 r2 = null;
    L7:
        if (r2 == g4.k) goto L20;
        if (r0 == null) goto L11;
        r1 = r0.a;
    L11:
        if (r1 != null) goto L13;
        r1 = g4.e;
    L13:
        int r3 = r1.a;
        if (500 <= r3) goto L16;
    L18:
        boolean r4 = false;
    L19:
        if (r4 == true) goto L20;
        return false;
    L16:
        if (r3 >= 600) goto L18;
        r4 = true;
    L20:
        return true;
    L5:
        r2 = r0.a;
        goto L7
    }

    @WorkerThread
    public final void c() {
        ca r0 = this.a.c;
        if (r0 != null) goto L5;
        Unit r1 = null;
    L10:
        if (r1 != null) goto L35;
        JSONObject r2 = new JSONObject(this.a.b());     // Catch: JSONException -> L20
        Iterator<String> r3 = r2.keys();     // Catch: JSONException -> L20
    L13:
        if (r3.hasNext() == false) goto L18;
        String r8 = r3.next();     // Catch: JSONException -> L20
        JSONObject r13 = r2.getJSONObject(r8);     // Catch: JSONException -> L20
        Config r14 = this.b.get(r8);     // Catch: JSONException -> L20
        if (r14 == null) goto L13;
        b r15 = new b(this, r13, r14);     // Catch: JSONException -> L20
        Map<String, b> r16 = this.c;     // Catch: JSONException -> L20
        Intrinsics.checkNotNullExpressionValue(r8, "configType");     // Catch: JSONException -> L20
        r16.put(r8, r15);     // Catch: JSONException -> L20
        goto L13
    L18:
        Pair r4 = a.a(e, this.b);     // Catch: JSONException -> L20
        fd.a("ConfigFetched", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("name", (List) r4.component1()), kotlin.o.a("lts", (List) r4.component2())}), null, 4);     // Catch: JSONException -> L20
        return;
    L20:
        e = move-exception;
        String r5 = e.getLocalizedMessage();
        if (r5 != null) goto L24;
        r5 = "Exception while parsing config";
    L24:
        this.d = new w2((byte) 2, r5);
        byte r6 = a().a;
        String r7 = a().b;
        Pair r9 = a.a(e, this.b);
        fd.a("InvalidConfig", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", (short) 1), kotlin.o.a("name", (List) r9.component1()), kotlin.o.a("lts", (List) r9.component2()), kotlin.o.a("networkType", u3.q())}), null, 4);
        return;
    L35:
        return;
    L5:
        Iterator<Map.Entry<String, Config>> r17 = this.b.entrySet().iterator();
    L7:
        if (r17.hasNext() == false) goto L9;
        Map.Entry<String, Config> r18 = r17.next();
        Config r10 = r18.getValue();
        Intrinsics.checkNotNullExpressionValue(r10, "entry.value");
        b r19 = new b(this, null, r10);
        r19.c = new w2((byte) 0, "Network error in fetching config.");
        Map<String, b> r11 = this.c;
        String r12 = r18.getKey();
        Intrinsics.checkNotNullExpressionValue(r12, "entry.key");
        r11.put(r12, r19);
        goto L7
    L9:
        this.d = new w2((byte) 0, r0.b);
        Intrinsics.checkNotNullExpressionValue("z2", "TAG");
        byte r20 = a().a;
        String r21 = a().b;
        Pair r22 = a.a(e, this.b);
        fd.a("InvalidConfig", kotlin.collections.j0.m(new Pair[]{kotlin.o.a("errorCode", Integer.valueOf(r0.a.a)), kotlin.o.a("name", (List) r22.component1()), kotlin.o.a("lts", (List) r22.component2()), kotlin.o.a("networkType", u3.q())}), null, 4);
        r1 = Unit.a;
        goto L10
    }
}
