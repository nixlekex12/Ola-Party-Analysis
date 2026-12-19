package com.applovin.impl;

import android.os.Bundle;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ke {
    protected final com.applovin.impl.sdk.k a;
    private final JSONObject b;
    private final Object c;
    protected final JSONObject d;
    protected final Object f;
    private final Map g;
    private final ql h;
    protected final ql i;
    private String j;
    private String k;

    public ke(Map r2, JSONObject r3, JSONObject r4, com.applovin.impl.sdk.k r5) {
        this.c = new Object();
        this.f = new Object();
        if (r5 == null) goto L17;
        if (r4 == null) goto L15;
        if (r3 == null) goto L13;
        this.a = r5;
        if (((Boolean) r5.a(oj.q6)).booleanValue() == false) goto L9;
        this.h = new ql(r4);
        this.i = new ql(r3);
        this.b = null;
        this.d = null;
    L10:
        this.g = r2;
        return;
    L9:
        this.b = r4;
        this.d = r3;
        this.h = null;
        this.i = null;
        goto L10
    L13:
        throw new IllegalArgumentException("No ad object specified");
    L15:
        throw new IllegalArgumentException("No full response specified");
    L17:
        throw new IllegalArgumentException("No sdk specified");
    }

    private static /* synthetic */ Bundle a(ql r2) {
        return JsonUtils.toBundle(r2.a("server_parameters", null));
    }

    public static /* synthetic */ Bundle i(ql r0) {
        return a(r0);
    }

    private int j() {
        return a("mute_state", b("mute_state", ((Integer) this.a.a(qe.u7)).intValue()));
    }

    protected double a(String r5, float r6) {
        ql r0 = this.i;
        if (r0 != null) goto L5;
        Object r1 = this.f;
        monitor-enter(r1);
        double r7 = JsonUtils.getDouble(this.d, r5, r6);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r7;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r5, r6);
    }

    protected int a(String r3, int r4) {
        ql r0 = this.i;
        if (r0 != null) goto L5;
        Object r1 = this.f;
        monitor-enter(r1);
        int r5 = JsonUtils.getInt(this.d, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected long a(String r3, long r4) {
        ql r0 = this.i;
        if (r0 != null) goto L5;
        Object r1 = this.f;
        monitor-enter(r1);
        long r5 = JsonUtils.getLong(this.d, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected Boolean a(String r3, Boolean r4) {
        ql r0 = this.i;
        if (r0 != null) goto L5;
        Object r1 = this.f;
        monitor-enter(r1);
        Boolean r5 = JsonUtils.getBoolean(this.d, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    public String a(String r4) {
        String r1 = a(r4, "");
        if (StringUtils.isValidString(r1) == false) goto L6;
        return r1;
    L6:
        return b(r4, "");
    }

    protected String a(String r3, String r4) {
        ql r0 = this.i;
        if (r0 != null) goto L5;
        Object r1 = this.f;
        monitor-enter(r1);
        String r5 = JsonUtils.getString(this.d, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected JSONArray a(String r3, JSONArray r4) {
        ql r0 = this.i;
        if (r0 != null) goto L5;
        Object r1 = this.f;
        monitor-enter(r1);
        JSONArray r5 = JsonUtils.getJSONArray(this.d, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected JSONObject a() {
        ql r0 = this.i;
        if (r0 != null) goto L5;
        Object r1 = this.f;
        monitor-enter(r1);
        JSONObject r2 = this.d;     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a();
    }

    protected JSONObject a(String r3, JSONObject r4) {
        ql r0 = this.i;
        if (r0 != null) goto L5;
        Object r1 = this.f;
        monitor-enter(r1);
        JSONObject r5 = JsonUtils.getJSONObject(this.d, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected void a(String r3, Object r4) {
        ql r0 = this.i;
        if (r0 == null) goto L5;
        r0.a(r3, r4);
        return;
    L5:
        Object r1 = this.f;
        monitor-enter(r1);
        JsonUtils.putObject(this.d, r3, r4);     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected float b(String r3, float r4) {
        ql r0 = this.i;
        if (r0 != null) goto L5;
        Object r1 = this.f;
        monitor-enter(r1);
        float r5 = JsonUtils.getFloat(this.d, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected int b(String r3, int r4) {
        ql r0 = this.h;
        if (r0 != null) goto L5;
        Object r1 = this.c;
        monitor-enter(r1);
        int r5 = JsonUtils.getInt(this.b, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected long b(String r3, long r4) {
        ql r0 = this.h;
        if (r0 != null) goto L5;
        Object r1 = this.c;
        monitor-enter(r1);
        long r5 = JsonUtils.getLong(this.b, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    protected Boolean b(String r3, Boolean r4) {
        ql r0 = this.h;
        if (r0 != null) goto L5;
        Object r1 = this.c;
        monitor-enter(r1);
        Boolean r5 = JsonUtils.getBoolean(this.b, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    public String b() {
        return a("class", null);
    }

    protected String b(String r3, String r4) {
        ql r0 = this.h;
        if (r0 != null) goto L5;
        Object r1 = this.c;
        monitor-enter(r1);
        String r5 = JsonUtils.getString(this.b, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    public List b(String r5) {
        if (r5 == null) goto L14;
        ql r0 = this.h;
        if (r0 == null) goto L6;
        List r1 = r0.b(r5, Collections.emptyList());
    L7:
        ql r2 = this.i;
        if (r2 == null) goto L10;
        List r6 = r2.b(r5, Collections.emptyList());
    L11:
        ArrayList r3 = new ArrayList(r1.size() + r6.size());
        r3.addAll(r1);
        r3.addAll(r6);
        return r3;
    L10:
        r6 = JsonUtils.optList(a(r5, new JSONArray()), Collections.emptyList());
        goto L11
    L6:
        r1 = JsonUtils.optList(b(r5, new JSONArray()), Collections.emptyList());
        goto L7
    L14:
        throw new IllegalArgumentException("No key specified");
    }

    protected JSONArray b(String r3, JSONArray r4) {
        ql r0 = this.h;
        if (r0 != null) goto L5;
        Object r1 = this.c;
        monitor-enter(r1);
        JSONArray r5 = JsonUtils.getJSONArray(this.b, r3, r4);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r5;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3, r4);
    }

    public String c() {
        return a("name", null);
    }

    protected void c(String r3, int r4) {
        ql r0 = this.i;
        if (r0 == null) goto L5;
        r0.b(r3, r4);
        return;
    L5:
        Object r1 = this.f;
        monitor-enter(r1);
        JsonUtils.putInt(this.d, r3, r4);     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected void c(String r3, long r4) {
        ql r0 = this.i;
        if (r0 == null) goto L5;
        r0.b(r3, r4);
        return;
    L5:
        Object r1 = this.f;
        monitor-enter(r1);
        JsonUtils.putLong(this.d, r3, r4);     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected void c(String r3, String r4) {
        ql r0 = this.i;
        if (r0 == null) goto L5;
        r0.b(r3, r4);
        return;
    L5:
        Object r1 = this.f;
        monitor-enter(r1);
        JsonUtils.putString(this.d, r3, r4);     // Catch: Throwable -> L10
        monitor-exit(r1);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    protected boolean c(String r3) {
        ql r0 = this.i;
        if (r0 != null) goto L5;
        Object r1 = this.f;
        monitor-enter(r1);
        boolean r4 = this.d.has(r3);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r4;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3);
    }

    public String d() {
        if (c("consent_string") == false) goto L7;
        return a("consent_string", null);
    L7:
        if (d("consent_string") == false) goto L11;
        return b("consent_string", null);
    L11:
        return this.a.m0().k();
    }

    protected boolean d(String r3) {
        ql r0 = this.h;
        if (r0 != null) goto L5;
        Object r1 = this.c;
        monitor-enter(r1);
        boolean r4 = this.b.has(r3);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r4;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a(r3);
    }

    protected Object e(String r3) {
        ql r0 = this.i;
        if (r0 != null) goto L5;
        Object r1 = this.f;
        monitor-enter(r1);
        Object r4 = this.d.opt(r3);     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r4;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.b(r3);
    }

    public String e() {
        return this.k;
    }

    public Bundle f() {
        return BundleUtils.getBundle("custom_parameters", new Bundle(), l());
    }

    public void f(String r1) {
        this.k = r1;
    }

    public JSONObject g() {
        ql r0 = this.h;
        if (r0 != null) goto L5;
        Object r1 = this.c;
        monitor-enter(r1);
        JSONObject r2 = this.b;     // Catch: Throwable -> L11
        monitor-exit(r1);     // Catch: Throwable -> L11
        return r2;
    L11:
        th = move-exception;
        throw th;
    L5:
        return r0.a();
    }

    public void g(String r1) {
        this.j = r1;
    }

    public String getAdUnitId() {
        return b("ad_unit_id", "");
    }

    public String getPlacement() {
        return this.j;
    }

    public long h() {
        return a("init_completion_delay_ms", -1);
    }

    public Map i() {
        return this.g;
    }

    public String k() {
        return c().split("_")[0];
    }

    public Bundle l() {
        if ((e("server_parameters") instanceof JSONObject) == false) goto L8;
        ql r1 = this.i;
        if (r1 == null) goto L7;
        Bundle r0 = (Bundle) r1.a(new lz());
    L9:
        int r2 = j();
        if (r2 == (-1)) goto L19;
        if (r2 != 2) goto L15;
        boolean r3 = this.a.g0().isMuted();
    L14:
        r0.putBoolean("is_muted", r3);
        goto L19
    L15:
        if (r2 != 0) goto L17;
        r3 = true;
        goto L14
    L17:
        r3 = false;
    L19:
        if (r0.containsKey("amount") == true) goto L22;
        r0.putLong("amount", b("amount", 0));
    L22:
        if (r0.containsKey("currency") == true) goto L24;
        r0.putString("currency", b("currency", ""));
    L24:
        return r0;
    L7:
        r0 = JsonUtils.toBundle(a("server_parameters", null));
        goto L9
    L8:
        r0 = new Bundle();
        goto L9
    }

    public long m() {
        return a("adapter_timeout_ms", ((Long) this.a.a(qe.R6)).longValue());
    }

    public Boolean n() {
        String r0 = this.a.g0().getExtraParameters().get("huc");
        if (StringUtils.isValidString(r0) == false) goto L7;
        return Boolean.valueOf(r0);
    L7:
        if (c("huc") == false) goto L11;
        return a("huc", Boolean.FALSE);
    L11:
        return b("huc", null);
    }

    public Boolean o() {
        String r0 = this.a.g0().getExtraParameters().get("aru");
        if (StringUtils.isValidString(r0) == false) goto L7;
        return Boolean.valueOf(r0);
    L7:
        if (c("aru") == false) goto L11;
        return a("aru", Boolean.FALSE);
    L11:
        return b("aru", null);
    }

    public Boolean p() {
        String r0 = this.a.g0().getExtraParameters().get("dns");
        if (StringUtils.isValidString(r0) == false) goto L7;
        return Boolean.valueOf(r0);
    L7:
        if (c("dns") == false) goto L11;
        return a("dns", Boolean.FALSE);
    L11:
        return b("dns", null);
    }

    public boolean q() {
        return a("is_testing", Boolean.FALSE).booleanValue();
    }

    public boolean r() {
        return a("run_on_ui_thread", Boolean.TRUE).booleanValue();
    }

    public String toString() {
        return "MediationAdapterSpec{adapterClass='" + b() + "', adapterName='" + c() + "', isTesting=" + q() + '}';
    }
}
