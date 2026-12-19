package com.applovin.impl;

import android.content.Context;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.sdk.AppLovinSdkUtils;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class em extends xl {
    private static JSONObject m;
    private static final Object n = null;
    private static final Map o = null;
    private final String h;
    private final MaxAdFormat i;
    private final Map j;
    private final Context k;
    private final b l;

    static /* synthetic */ class a {
    }

    public interface b {
        void a(JSONArray r1);
    }

    private static class c implements vj.a, Runnable {
        private final b a;
        private final Object b;
        private int c;
        private final AtomicBoolean d;
        private final Collection f;
        private final com.applovin.impl.sdk.k g;
        private final com.applovin.impl.sdk.t h;

        private c(int r1, b r2, com.applovin.impl.sdk.k r3) {
            this.c = r1;
            this.a = r2;
            this.g = r3;
            this.h = r3.L();
            this.b = new Object();
            this.f = new ArrayList(r1);
            this.d = new AtomicBoolean();
        }

        /* synthetic */ c(int r1, b r2, com.applovin.impl.sdk.k r3, a r4) {
            this(r1, r2, r3);
        }

        private void a() {
            Object r0 = this.b;
            monitor-enter(r0);
            ArrayList r1 = new ArrayList(this.f);     // Catch: Throwable -> L25
            monitor-exit(r0);     // Catch: Throwable -> L25
            JSONArray r2 = new JSONArray();
            Iterator r3 = r1.iterator();
        L8:
            if (r3.hasNext() == false) goto L23;
            vj r4 = (vj) r3.next();
            JSONObject r5 = new JSONObject();     // Catch: JSONException -> L18
            wj r6 = r4.f();     // Catch: JSONException -> L18
            r5.put("name", r6.c());     // Catch: JSONException -> L18
            r5.put("class", r6.b());     // Catch: JSONException -> L18
            r5.put("adapter_version", r4.a());     // Catch: JSONException -> L18
            r5.put(HianalyticsBaseData.SDK_VERSION, r4.d());     // Catch: JSONException -> L18
            JSONObject r7 = new JSONObject();     // Catch: JSONException -> L18
            MaxError r8 = r4.c();     // Catch: JSONException -> L18
            if (r8 == null) goto L13;
            r7.put("error_message", r8.getMessage());     // Catch: JSONException -> L18
        L14:
            r7.put("signal_collection_time_ms", r4.b());     // Catch: JSONException -> L18
            r7.put("is_cached", r4.g());     // Catch: JSONException -> L18
            r5.put(RemoteMessageConst.DATA, r7);     // Catch: JSONException -> L18
            r2.put(r5);     // Catch: JSONException -> L18
            if (com.applovin.impl.sdk.t.a() == false) goto L8;
            this.h.a("TaskCollectSignals", "Collected signal from " + r6);     // Catch: JSONException -> L18
            goto L8
        L13:
            r7.put("signal", r4.e());     // Catch: JSONException -> L18
        L18:
            e = move-exception;
            if (com.applovin.impl.sdk.t.a() == false) goto L22;
            this.h.a("TaskCollectSignals", "Failed to create signal data", e);
        L22:
            this.g.B().a("TaskCollectSignals", "createSignalsData", e);
            goto L8
        L23:
            a(r2);
            return;
        L25:
            th = move-exception;
            throw th;
        }

        public static /* synthetic */ void a(c r0) {
            r0.a();
        }

        private void a(JSONArray r2) {
            b r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2);
            return;
        }

        @Override // com.applovin.impl.vj.a
        public void a(vj r4) {
            Object r0 = this.b;
            monitor-enter(r0);
            this.f.add(r4);     // Catch: Throwable -> L19
            int r5 = this.c - 1;     // Catch: Throwable -> L19
            this.c = r5;     // Catch: Throwable -> L19
            if (r5 >= 1) goto L7;
            boolean r6 = true;
        L8:
            monitor-exit(r0);     // Catch: Throwable -> L19
            if (r6 == true) goto L11;
            return;
        L11:
            if (this.d.compareAndSet(false, true) == true) goto L13;
            return;
        L13:
            if (zp.h() == true) goto L15;
        L17:
            a();
            return;
        L15:
            if (((Boolean) this.g.a(oj.Q)).booleanValue() == false) goto L17;
            kn r7 = new kn(this.g, "handleSignalCollectionCompleted", new ow(this));
            this.g.l0().a(r7, sm.b.c);
            return;
        L7:
            r6 = false;
        L19:
            th = move-exception;
            throw th;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.d.compareAndSet(false, true) == false) goto L6;
            a();
            return;
        }
    }

    static {
        n = new Object();
        o = Collections.synchronizedMap(new HashMap());
    }

    public em(String r2, MaxAdFormat r3, Map r4, Context r5, com.applovin.impl.sdk.k r6, b r7) {
        super("TaskCollectSignals", r6);
        this.h = r2;
        this.i = r3;
        this.j = r4;
        this.k = r5;
        this.l = r7;
    }

    private void a(int r6, JSONArray r7, JSONObject r8) {
        c r0 = new c(r6, this.l, this.a, null);
        this.a.l0().a(new kn(this.a, "timeoutCollectSignal", r0), sm.b.d, ((Long) this.a.a(qe.P6)).longValue());
        int r9 = 0;
    L4:
        if (r9 >= r7.length()) goto L6;
        JSONObject r1 = r7.getJSONObject(r9);
        a(new wj(this.j, r1, r8, this.a), r0);
        r9 = r9 + 1;
        goto L4
    }

    private void a(final wj r8, final vj.a r9) {
        if (r8.r() == false) goto L5;
        AppLovinSdkUtils.runOnUiThread(new nw(this, r8, r9));
        return;
    L5:
        this.a.S().collectSignal(this.h, this.i, r8, this.k, r9);
    }

    private void a(String r5, Throwable r6) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.c.a(this.b, "No signals collected: " + r5, r6);
    L5:
        b r7 = this.l;
        if (r7 == null) goto L9;
        r7.a(new JSONArray());
        return;
    }

    private void a(JSONArray r7, JSONObject r8) {
        Set r0 = (Set) o.get(this.h);
        if (r0 != null) goto L5;
    L20:
        a("No signal providers found for ad unit: " + this.h, null);
        return;
    L5:
        if (r0.isEmpty() == true) goto L20;
        JSONArray r2 = new JSONArray();
        int r3 = 0;
    L9:
        if (r3 >= r7.length()) goto L15;
        JSONObject r4 = r7.getJSONObject(r3);
        if (r0.contains(JsonUtils.getString(r4, "name", null)) == false) goto L13;
        r2.put(r4);
    L13:
        r3 = r3 + 1;
        goto L9
    L15:
        if (((Boolean) this.a.a(qe.Q6)).booleanValue() == false) goto L17;
        int r9 = r2.length();
    L18:
        a(r9, r2, r8);
        return;
    L17:
        r9 = r0.size();
        goto L18
    }

    public static void a(JSONObject r1) {
        Object r0 = n;
        monitor-enter(r0);
        m = r1;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public static void a(JSONObject r6, com.applovin.impl.sdk.k r7) {
        JSONObject r0 = JsonUtils.getJSONObject(r6, "ad_unit_signal_providers", null);     // Catch: JSONException -> L9
        if (r0 == null) goto L16;
        Iterator r2 = JsonUtils.toList(r0.names()).iterator();     // Catch: JSONException -> L9
    L6:
        if (r2.hasNext() == false) goto L17;
        String r3 = (String) r2.next();     // Catch: JSONException -> L9
        o.put(r3, new HashSet(JsonUtils.getList(r0, r3, null)));     // Catch: JSONException -> L9
        goto L6
    L17:
        return;
    L16:
        return;
    L9:
        e = move-exception;
        com.applovin.impl.sdk.t.c("TaskCollectSignals", "Failed to parse ad unit signal providers for JSON object: " + r6, e);
        r7.B().a("TaskCollectSignals", "parseAdUnitSignalProvidersJSON", e);
    }

    private /* synthetic */ void b(wj r8, vj.a r9) {
        this.a.S().collectSignal(this.h, this.i, r8, this.k, r9);
    }

    public static /* synthetic */ void e(em r0, wj r1, vj.a r2) {
        r0.b(r1, r2);
    }

    @Override // java.lang.Runnable
    public void run() {
        Object r0 = n;     // Catch: Throwable -> L31 InterruptedException -> L33 JSONException -> L35
        monitor-enter(r0);     // Catch: Throwable -> L31 InterruptedException -> L33 JSONException -> L35
        JSONArray r1 = JsonUtils.getJSONArray(m, "signal_providers", null);     // Catch: Throwable -> L28
        monitor-exit(r0);     // Catch: Throwable -> L28
        if (r1 == null) goto L15;
        if (r1.length() <= 0) goto L15;
        if (o.size() <= 0) goto L12;
        a(r1, m);     // Catch: Throwable -> L31 InterruptedException -> L33 JSONException -> L35
        return;
    L12:
        a(r1.length(), r1, m);     // Catch: Throwable -> L31 InterruptedException -> L33 JSONException -> L35
        return;
    L15:
        if (com.applovin.impl.sdk.t.a() == false) goto L17;
        this.c.k(this.b, "Unable to find cached signal providers, fetching signal providers from SharedPreferences.");     // Catch: Throwable -> L31 InterruptedException -> L33 JSONException -> L35
    L17:
        JSONObject r2 = new JSONObject((String) this.a.a(qj.F, "{}"));     // Catch: Throwable -> L31 InterruptedException -> L33 JSONException -> L35
        JSONArray r3 = JsonUtils.getJSONArray(r2, "signal_providers", null);     // Catch: Throwable -> L31 InterruptedException -> L33 JSONException -> L35
        if (r3 != null) goto L20;
    L26:
        a("No signal providers found", null);     // Catch: Throwable -> L31 InterruptedException -> L33 JSONException -> L35
        return;
    L20:
        if (r3.length() == 0) goto L26;
        if (o.size() <= 0) goto L25;
        a(r3, r2);     // Catch: Throwable -> L31 InterruptedException -> L33 JSONException -> L35
        return;
    L25:
        a(r3.length(), r3, r2);     // Catch: Throwable -> L31 InterruptedException -> L33 JSONException -> L35
        return;
    L28:
        th = move-exception;
        throw th;     // Catch: Throwable -> L31 InterruptedException -> L33 JSONException -> L35
    L33:
        e = e;
        a("Failed to wait for signals", e);
        com.applovin.impl.sdk.o r4 = this.a.B();
        String r5 = "TaskCollectSignals";
        String r6 = "waitForSignals";
    L37:
        r4.a(r5, r6, e);
        return;
    L35:
        e = e;
        a("Failed to parse signals JSON", e);
        r4 = this.a.B();
        r5 = "TaskCollectSignals";
        r6 = "parseSignalsJSON";
    L31:
        e = th;
        a("Failed to collect signals", e);
        r4 = this.a.B();
        r5 = "TaskCollectSignals";
        r6 = "collectSignals";
        goto L37
    }
}
