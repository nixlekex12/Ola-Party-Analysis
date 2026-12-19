package com.applovin.impl.mediation;

import android.app.Activity;
import com.applovin.impl.ke;
import com.applovin.impl.qj;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.sm;
import com.applovin.impl.zl;
import com.applovin.mediation.adapter.MaxAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class e {
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.t b;
    private final AtomicBoolean c;
    private final JSONArray d;
    private final LinkedHashMap e;
    private final Object f;
    private List g;

    public e(com.applovin.impl.sdk.k r2) {
        this.c = new AtomicBoolean();
        this.d = new JSONArray();
        this.e = new LinkedHashMap();
        this.f = new Object();
        this.a = r2;
        this.b = r2.L();
    }

    private List a(JSONArray r7, JSONObject r8) {
        ArrayList r0 = new ArrayList(r7.length());
        int r1 = 0;
    L4:
        if (r1 >= r7.length()) goto L6;
        JSONObject r2 = JsonUtils.getJSONObject(r7, r1, null);
        r0.add(new ke(Collections.EMPTY_MAP, r2, r8, this.a));
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }

    public LinkedHashMap a() {
        Object r0 = this.f;
        monitor-enter(r0);
        LinkedHashMap r1 = this.e;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(Activity r7) {
        if (this.c.compareAndSet(false, true) == false) goto L25;
        String r0 = (String) this.a.a(qj.G);
        if (StringUtils.isValidString(r0) == true) goto L22;
        return;
    L22:
        JSONObject r1 = new JSONObject(r0);     // Catch: JSONException -> L16
        if (this.a.n0().c() == false) goto L10;
        String r2 = "test_mode_auto_init_adapters";
    L11:
        List r3 = a(JsonUtils.getJSONArray(r1, r2, new JSONArray()), r1);     // Catch: JSONException -> L16
        this.g = r3;     // Catch: JSONException -> L16
        long r4 = StringUtils.parseLong(this.a.g0().getExtraParameters().get("adapter_initialization_delay_ms"), -1);     // Catch: JSONException -> L16
        zl r5 = new zl(r3, r7, this.a);     // Catch: JSONException -> L16
        if (r4 <= 0) goto L14;
        this.a.l0().a(r5, sm.b.c, r4);     // Catch: JSONException -> L16
    L21:
        return;
    L14:
        this.a.l0().a(r5);     // Catch: JSONException -> L16
        goto L21
    L10:
        r2 = "auto_init_adapters";
    L16:
        e = move-exception;
        if (com.applovin.impl.sdk.t.a() == false) goto L26;
        this.b.a("MediationAdapterInitializationManager", "Failed to parse auto-init adapters JSON", e);
        return;
    L26:
        return;
    }

    void a(ke r8, long r9, MaxAdapter.InitializationStatus r11, String r12) {
        if (r11 != null) goto L4;
        return;
    L4:
        if (r11 == MaxAdapter.InitializationStatus.INITIALIZING) goto L22;
        Object r0 = this.f;
        monitor-enter(r0);
        boolean r1 = !a(r8);     // Catch: Throwable -> L15
        if (r1 == false) goto L11;
        this.e.put(r8.b(), Integer.valueOf(r11.getCode()));     // Catch: Throwable -> L15
        JSONObject r2 = new JSONObject();     // Catch: Throwable -> L15
        JsonUtils.putString(r2, "class", r8.b());     // Catch: Throwable -> L15
        JsonUtils.putString(r2, "init_status", String.valueOf(r11.getCode()));     // Catch: Throwable -> L15
        JsonUtils.putLong(r2, "init_time_ms", r9);     // Catch: Throwable -> L15
        JsonUtils.putString(r2, "error_message", JSONObject.quote(r12));     // Catch: Throwable -> L15
        this.d.put(r2);     // Catch: Throwable -> L15
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L15
        if (r1 == false) goto L21;
        this.a.a(r8);
        this.a.S().processAdapterInitializationPostback(r8, r9, r11, r12);
        this.a.o().a(r11, r8.b());
        return;
    L21:
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public void a(ke r2, Activity r3) {
        a(r2, r3, null);
    }

    public void a(ke r5, Activity r6, Runnable r7) {
        if (this.a.n0().c() == false) goto L13;
        List r0 = this.g;
        if (r0 == null) goto L13;
        Iterator r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L12;
        ke r2 = (ke) r1.next();
        if (r2.b().equals(r5.b()) == false) goto L8;
        r5 = r2;
        goto L13
    L12:
        r5 = null;
    L13:
        if (r5 != null) goto L17;
        if (r7 == null) goto L29;
        r7.run();
        return;
    L29:
        return;
    L17:
        g r3 = this.a.O().a(r5);
        if (r3 != null) goto L20;
        if (r7 == null) goto L31;
        r7.run();
        return;
    L31:
        return;
    L20:
        if (com.applovin.impl.sdk.t.a() == false) goto L22;
        this.b.d("MediationAdapterInitializationManager", "Initializing adapter " + r5);
    L22:
        r3.a(MaxAdapterParametersImpl.a(r5), r6, r7);
    }

    public void a(MaxAdapter.InitializationStatus r5) {
        Object r0 = this.f;
        monitor-enter(r0);
        this.e.put("com.applovin.mediation.adapters.AppLovinMediationAdapter", Integer.valueOf(r5.getCode()));     // Catch: Throwable -> L8
        monitor-exit(r0);     // Catch: Throwable -> L8
        this.a.o().a(r5, "com.applovin.mediation.adapters.AppLovinMediationAdapter");
        return;
    L8:
        th = move-exception;
        throw th;
    }

    boolean a(ke r3) {
        Object r0 = this.f;
        monitor-enter(r0);
        boolean r4 = this.e.containsKey(r3.b());     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public JSONArray b() {
        Object r0 = this.f;
        monitor-enter(r0);
        JSONArray r1 = this.d;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean c() {
        return this.c.get();
    }
}
