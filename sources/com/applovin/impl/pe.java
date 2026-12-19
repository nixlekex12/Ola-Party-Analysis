package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxDebuggerActivity;
import com.applovin.sdk.AppLovinSdkUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pe implements b4.e {
    private static WeakReference m;
    private static final AtomicBoolean n = null;
    private final com.applovin.impl.sdk.k a;
    private final com.applovin.impl.sdk.t b;
    private final Context c;
    private final oe d;
    private final Map f;
    private final AtomicBoolean g;
    private boolean h;
    private int i;
    private boolean j;
    private Map k;
    private final x0 l;

    class a extends p {
        final /* synthetic */ pe a;

        a(pe r1) {
            this.a = r1;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity r2, Bundle r3) {
            if ((r2 instanceof MaxDebuggerActivity) == false) goto L11;
            com.applovin.impl.sdk.t.g("AppLovinSdk", "Started mediation debugger");
            if (pe.a(this.a) == true) goto L7;
        L8:
            MaxDebuggerActivity r4 = (MaxDebuggerActivity) r2;
            pe.a(new WeakReference(r4));
            r4.setListAdapter(pe.b(this.a), pe.c(this.a).e());
        L9:
            pe.b().set(false);
            return;
        L7:
            if (pe.a().get() == r2) goto L9;
        }

        @Override // com.applovin.impl.p, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity r2) {
            if ((r2 instanceof MaxDebuggerActivity) == false) goto L6;
            com.applovin.impl.sdk.t.g("AppLovinSdk", "Mediation debugger destroyed");
            pe.a(null);
            return;
        }
    }

    static {
        n = new AtomicBoolean();
    }

    public pe(com.applovin.impl.sdk.k r3) {
        this.f = new HashMap();
        this.g = new AtomicBoolean();
        this.i = 2;
        this.a = r3;
        this.b = r3.L();
        Context r0 = com.applovin.impl.sdk.k.k();
        this.c = r0;
        oe r1 = new oe(r0);
        this.d = r1;
        this.l = new x0(r3, r1);
    }

    static /* synthetic */ WeakReference a() {
        return m;
    }

    static /* synthetic */ WeakReference a(WeakReference r0) {
        m = r0;
        return r0;
    }

    private List a(List r4, com.applovin.impl.sdk.k r5) {
        if (r5.C0().get() == false) goto L6;
        List<String> r6 = r5.g0().getInitializationAdUnitIds();
    L9:
        if (r6 == null) goto L21;
        if (r6.isEmpty() == true) goto L21;
        ArrayList r0 = new ArrayList(r6.size());
        Iterator r7 = r4.iterator();
    L15:
        if (r7.hasNext() == false) goto L19;
        z r1 = (z) r7.next();
        if (r6.contains(r1.c()) == false) goto L15;
        r0.add(r1);
        goto L15
    L19:
        return r0;
    L21:
        return Collections.emptyList();
    L6:
        if (r5.I() == null) goto L8;
        r6 = r5.I().getAdUnitIds();
        goto L9
    L8:
        r6 = null;
        goto L9
    }

    private List a(JSONObject r6) {
        ArrayList r0 = new ArrayList();
        Iterator r7 = JsonUtils.getList(r6, "required_app_ads_txt_entries", new ArrayList()).iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        String r1 = (String) r7.next();
        w0 r2 = new w0(r1);
        if (r2.h() == true) goto L7;
        if (com.applovin.impl.sdk.t.a() == false) goto L4;
        this.b.b("MediationDebuggerService", "app-ads.txt entry passed down for validation is misformatted: " + r1);
        goto L4
    L7:
        r0.add(r2);
        goto L4
    L11:
        return r0;
    }

    private List a(JSONObject r6, com.applovin.impl.sdk.k r7) {
        JSONArray r8 = JsonUtils.getJSONArray(r6, "networks", new JSONArray());
        ArrayList r0 = new ArrayList(r8.length());
        int r1 = 0;
    L4:
        if (r1 >= r8.length()) goto L9;
        JSONObject r2 = JsonUtils.getJSONObject(r8, r1, null);
        if (r2 == null) goto L8;
        fe r3 = new fe(r2, r7);
        r0.add(r3);
        this.f.put(r3.b(), r3);
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        Collections.sort(r0);
        return r0;
    }

    private List a(JSONObject r5, List r6, com.applovin.impl.sdk.k r7) {
        JSONArray r8 = JsonUtils.getJSONArray(r5, "ad_units", new JSONArray());
        ArrayList r9 = new ArrayList(r8.length());
        int r0 = 0;
    L4:
        if (r0 >= r8.length()) goto L9;
        JSONObject r1 = JsonUtils.getJSONObject(r8, r0, null);
        if (r1 == null) goto L8;
        r9.add(new z(r1, this.f, r7));
    L8:
        r0 = r0 + 1;
        goto L4
    L9:
        Collections.sort(r9);
        return r9;
    }

    private /* synthetic */ void a(DialogInterface r1, int r2) {
        h();
    }

    private void a(List r4) {
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L17;
        fe r0 = (fe) r5.next();
        if (r0.y() == false) goto L4;
        if (r0.q() != fe.a.d) goto L4;
        AppLovinSdkUtils.runOnUiThreadDelayed(new p20(this), TimeUnit.SECONDS.toMillis(2));
        return;
    }

    static /* synthetic */ boolean a(pe r0) {
        return r0.c();
    }

    static /* synthetic */ oe b(pe r0) {
        return r0.d;
    }

    static /* synthetic */ AtomicBoolean b() {
        return n;
    }

    static /* synthetic */ com.applovin.impl.sdk.k c(pe r0) {
        return r0.a;
    }

    private boolean c() {
        WeakReference r0 = m;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.get() == null) goto L7;
        return true;
    }

    private /* synthetic */ void d() {
        Activity r0 = this.a.p0();
        if (r0 != null) goto L5;
    L9:
        com.applovin.impl.sdk.t.h("AppLovinSdk", "MAX Mediation Debugger has flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this log will only be shown in your development builds. Live apps will not be affected.");
        return;
    L5:
        if (r0.isFinishing() == true) goto L9;
        new AlertDialog.Builder(r0).setTitle("Review Integration Errors").setMessage("Looks like MAX Mediation Debugger flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this prompt will only be shown in your development builds. Live apps will not be affected.").setPositiveButton("Show Mediation Debugger", new q20(this)).setNegativeButton("DISMISS", null).create().show();
    }

    public static /* synthetic */ void d(pe r0) {
        r0.d();
    }

    public static /* synthetic */ void e(pe r0, DialogInterface r1, int r2) {
        r0.a(r1, r2);
    }

    private void f() {
        this.a.e().a(new a(this));
    }

    public List a(String r2) {
        Map r0 = this.k;
        if (r0 != null) goto L5;
        return null;
    L5:
        if (r0.isEmpty() == false) goto L8;
        return null;
    L8:
        return (List) this.k.get(r2);
    }

    @Override // com.applovin.impl.b4.e
    public /* bridge */ /* synthetic */ void a(String r1, int r2, String r3, Object r4) {
        a(r1, r2, r3, (JSONObject) r4);
    }

    public void a(String r12, int r13, String r14, JSONObject r15) {
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.b.b("MediationDebuggerService", "Unable to fetch mediation debugger info: server returned " + r13);
    L5:
        com.applovin.impl.sdk.t.h("AppLovinSdk", "Unable to show mediation debugger.");
        this.d.a(null, null, null, null, null, null, null, null, false, this.a);
        this.g.set(false);
    }

    @Override // com.applovin.impl.b4.e
    public /* bridge */ /* synthetic */ void a(String r1, Object r2, int r3) {
        a(r1, (JSONObject) r2, r3);
    }

    public void a(String r12, JSONObject r13, int r14) {
        List r15 = a(r13, this.a);
        List r2 = a(r13, r15, this.a);
        List r3 = a(r2, this.a);
        List r16 = a(r13);
        JSONObject r0 = JsonUtils.getJSONObject(r13, "alert", null);
        this.d.a(r15, r2, r3, r16, JsonUtils.getString(r0, "title", null), JsonUtils.getString(r0, CrashHianalyticsData.MESSAGE, null), JsonUtils.getString(r13, "account_id", null), JsonUtils.getBoolean(r13, "complies_with_google_families_policy", null), JsonUtils.getBoolean(r13, "should_display_cmp_details", Boolean.TRUE).booleanValue(), this.a);
        if (r16.isEmpty() == true) goto L6;
        this.l.a();
    L6:
        if (g() == false) goto L8;
        AppLovinSdkUtils.runOnUiThreadDelayed(new o20(this), TimeUnit.SECONDS.toMillis(this.i));
        return;
    L8:
        a(r15);
    }

    public void a(Map r4) {
        this.k = r4;
        e();
        if (c() == false) goto L5;
    L10:
        com.applovin.impl.sdk.t.h("AppLovinSdk", "Mediation debugger is already showing");
        return;
    L5:
        if (n.compareAndSet(false, true) == false) goto L10;
        if (this.j == true) goto L9;
        f();
        this.j = true;
    L9:
        Intent r5 = new Intent(this.c, MaxDebuggerActivity.class);
        r5.setFlags(268435456);
        com.applovin.impl.sdk.t.g("AppLovinSdk", "Starting mediation debugger...");
        this.c.startActivity(r5);
    }

    public void a(boolean r1, int r2) {
        this.h = r1;
        this.i = r2;
    }

    public void e() {
        if (this.g.compareAndSet(false, true) == false) goto L6;
        lm r0 = new lm(this, this.a);
        this.a.l0().a(r0, sm.b.f);
        return;
    }

    public boolean g() {
        return this.h;
    }

    public void h() {
        a(null);
    }

    public String toString() {
        return "MediationDebuggerService{, listAdapter=" + this.d + "}";
    }
}
