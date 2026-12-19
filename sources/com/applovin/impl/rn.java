package com.applovin.impl;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class rn implements SharedPreferences.OnSharedPreferenceChangeListener {
    private final com.applovin.impl.sdk.k a;
    private final SharedPreferences b;
    private Integer c;
    private Integer d;
    private Integer e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private final List k;

    public rn(com.applovin.impl.sdk.k r4) {
        SharedPreferences r0 = PreferenceManager.getDefaultSharedPreferences(com.applovin.impl.sdk.k.k());
        this.b = r0;
        this.k = new ArrayList();
        this.a = r4;
        r0.registerOnSharedPreferenceChangeListener(this);
        this.c = a(qj.p.a());
        this.d = a(qj.q.a());
        this.e = h();
        this.f = (String) sj.a(qj.s, null, r0, false);
        this.g = (String) sj.a(qj.t, null, r0, false);
        this.h = (String) sj.a(qj.u, null, r0, false);
        this.i = (String) sj.a(qj.w, null, r0, false);
        this.j = (String) sj.a(qj.y, null, r0, false);
        c(this.g);
    }

    private Integer a(String r9) {
        if (this.b.contains(r9) == false) goto L24;
        Integer r0 = (Integer) sj.a(r9, null, Integer.class, this.b, false);
        if (r0 == null) goto L7;
        return r0;
    L7:
        Long r1 = (Long) sj.a(r9, null, Long.class, this.b, false);
        if (r1 != null) goto L10;
    L16:
        String r2 = (String) sj.a(r9, null, String.class, this.b, false);
        if (r2 == null) goto L24;
        if (StringUtils.isNumeric(r2) == false) goto L21;
        int r10 = Integer.parseInt(r2);
    L15:
        return Integer.valueOf(r10);
    L21:
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L24;
        this.a.L().b("TcfManager", "String value (" + r2 + ") for " + r9 + " is not numeric - storing value as null");
        goto L24
    L10:
        if (r1.longValue() < (-2147483648L)) goto L16;
        if (r1.longValue() > 2147483647L) goto L16;
        r10 = r1.intValue();
    L24:
        return null;
    }

    private String a(String r3, Object r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("\n");
        r0.append(r3);
        r0.append(" - ");
        if (r4 == null) goto L5;
        String r5 = r4.toString();
    L6:
        r0.append(r5);
        return r0.toString();
    L5:
        r5 = "No value set";
        goto L6
    }

    private void a() {
        this.c = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.h = null;
        Iterator r1 = this.k.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        ((sn) r1.next()).a(null);
        goto L4
    }

    private void b(String r5) {
        Iterator r0 = this.k.iterator();
    L4:
        if (r0.hasNext() == false) goto L10;
        sn r1 = (sn) r0.next();
        if (r1.f() != sn.a.b) goto L4;
        if (r1.d() == null) goto L4;
        r1.a(un.a(r1.d().intValue(), r5));
        goto L4
    }

    private void c(String r5) {
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L5;
        this.a.L().a("TcfManager", "Attempting to update consent from Additional Consent string: " + r5);
    L5:
        Boolean r6 = un.a(1301, r5);
        if (r6 != null) goto L8;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L23;
        this.a.L().a("TcfManager", "AC string is not valid or AppLovin was not listed on the CMP flow - no consent update");
        return;
    L23:
        return;
    L8:
        if (r6.booleanValue() == false) goto L13;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L12;
        this.a.L().a("TcfManager", "Found AppLovin ID in the list of consented ATP IDs - setting user consent to true");
    L12:
        Context r7 = com.applovin.impl.sdk.k.k();
        boolean r0 = true;
    L17:
        y3.b(r0, r7);
        this.a.P0();
        return;
    L13:
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L16;
        this.a.L().a("TcfManager", "Could not find AppLovin ID in the list of consented ATP IDs - setting user consent to false");
    L16:
        r7 = com.applovin.impl.sdk.k.k();
        r0 = false;
        goto L17
    }

    private void d(String r5) {
        if (r5 == null) goto L11;
        Iterator r0 = this.k.iterator();
    L5:
        if (r0.hasNext() == false) goto L15;
        sn r1 = (sn) r0.next();
        if (r1.f() != sn.a.a) goto L5;
        if (r1.d() == null) goto L5;
        r1.a(Boolean.valueOf(un.a(r5, r1.d().intValue() - 1)));
        goto L5
    L15:
        return;
    L11:
        Iterator r6 = this.k.iterator();
    L13:
        if (r6.hasNext() == false) goto L24;
        ((sn) r6.next()).a(null);
        goto L13
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Integer h() {
        String r0 = qj.r.a();
        if (this.b.contains(r0) == false) goto L53;
        Integer r1 = (Integer) sj.a(r0, null, Integer.class, this.b, false);
        if (r1 != null) goto L7;
        Long r2 = (Long) sj.a(r0, null, Long.class, this.b, false);
        if (r2 != null) goto L19;
        Boolean r3 = (Boolean) sj.a(r0, null, Boolean.class, this.b, false);
        if (r3 == null) goto L33;
        int r4 = r3.booleanValue();
    L29:
        return Integer.valueOf(r4);
    L33:
        String r5 = (String) sj.a(r0, null, String.class, this.b, false);
        if (r5 == null) goto L53;
        if ("1".equals(r5) == true) goto L52;
        if ("true".equals(r5) == true) goto L52;
        if ("0".equals(r5) == true) goto L50;
        if ("false".equals(r5) == true) goto L50;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L48;
        this.a.L().b("TcfManager", "String value (" + r5 + ") for " + r0 + " is invalid - setting GDPR Applies to null");
    L48:
        return null;
    L50:
        return 0;
    L52:
        return 1;
    L19:
        if (r2.longValue() != 1) goto L21;
    L27:
        r4 = r2.intValue();
        goto L29
    L21:
        if (r2.longValue() == 0) goto L27;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L26;
        this.a.L().b("TcfManager", "Long value (" + r2 + ") for " + r0 + " is invalid - setting GDPR Applies to null");
    L26:
        return null;
    L7:
        if (r1.intValue() != 1) goto L9;
    L15:
        return r1;
    L9:
        if (r1.intValue() == 0) goto L15;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.a.L().b("TcfManager", "Integer value (" + r1 + ") for " + r0 + " is invalid - setting GDPR Applies to null");
    L14:
        return null;
    L53:
        return null;
    }

    public Boolean a(int r2) {
        return un.a(r2, this.g);
    }

    public void a(List r3) {
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        fe r0 = (fe) r4.next();
        this.k.add(r0.t());
        goto L4
    L6:
        d(this.h);
        b(this.g);
    }

    public Boolean b(int r2) {
        String r0 = this.i;
        if (r0 != null) goto L7;
        return null;
    L7:
        return Boolean.valueOf(un.a(r0, r2 - 1));
    }

    public boolean b() {
        return un.a(this.g);
    }

    public Boolean c(int r2) {
        String r0 = this.j;
        if (r0 != null) goto L7;
        return null;
    L7:
        return Boolean.valueOf(un.a(r0, r2 - 1));
    }

    public String c() {
        return this.g;
    }

    public Boolean d(int r2) {
        String r0 = this.h;
        if (r0 != null) goto L7;
        return null;
    L7:
        return Boolean.valueOf(un.a(r0, r2 - 1));
    }

    public String d() {
        return pn.a(this.c);
    }

    public Integer e() {
        return this.c;
    }

    public Integer f() {
        return this.d;
    }

    public Integer g() {
        return this.e;
    }

    public List i() {
        return this.k;
    }

    public String j() {
        return a("CMP Name", d()) + a("CMP SDK ID", this.c) + a("CMP SDK Version", this.d) + a(qj.r.a(), this.e) + a(qj.s.a(), this.f) + a(qj.t.a(), this.g);
    }

    public String k() {
        return this.f;
    }

    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
    public void onSharedPreferenceChanged(SharedPreferences r7, String r8) {
        if (r8 != null) goto L10;
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.a.L().a("TcfManager", "SharedPreferences are cleared - setting all stored TC data to null");
    L7:
        a();
        return;
    L10:
        if (r8.equals(qj.p.a()) == false) goto L17;
        this.c = a(r8);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L15;
        com.applovin.impl.sdk.t r9 = this.a.L();
        StringBuilder r0 = new StringBuilder();
        r0.append("SharedPreferences entry updated - key: ");
        r0.append(r8);
        r0.append(", value: ");
        r0.append(this.c);
    L14:
        r9.a("TcfManager", r0.toString());
    L15:
        this.a.P0();
        return;
    L17:
        if (r8.equals(qj.q.a()) == false) goto L24;
        this.d = a(r8);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L73;
        com.applovin.impl.sdk.t r10 = this.a.L();
        StringBuilder r1 = new StringBuilder();
        r1.append("SharedPreferences entry updated - key: ");
        r1.append(r8);
        r1.append(", value: ");
        Integer r11 = this.d;
    L21:
        r1.append(r11);
    L22:
        r10.a("TcfManager", r1.toString());
        return;
    L73:
        return;
    L24:
        if (r8.equals(qj.r.a()) == false) goto L29;
        this.e = h();
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L75;
        r10 = this.a.L();
        r1 = new StringBuilder();
        r1.append("SharedPreferences entry updated - key: ");
        r1.append(r8);
        r1.append(", value: ");
        r11 = this.e;
        goto L21
    L75:
        return;
    L29:
        if (r8.equals(qj.s.a()) == false) goto L34;
        this.f = (String) sj.a(r8, null, String.class, r7);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L15;
        r9 = this.a.L();
        r0 = new StringBuilder();
        r0.append("SharedPreferences entry updated - key: ");
        r0.append(r8);
        r0.append(", value: ");
        r0.append(this.f);
        goto L14
    L34:
        if (r8.equals(qj.t.a()) == false) goto L40;
        this.g = (String) sj.a(r8, null, String.class, r7);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L38;
        this.a.L().a("TcfManager", "SharedPreferences entry updated - key: " + r8 + ", value: " + this.g);
    L38:
        c(this.g);
        b(this.g);
        return;
    L40:
        if (r8.equals(qj.u.a()) == false) goto L46;
        this.h = (String) sj.a(r8, null, String.class, r7);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L44;
        this.a.L().a("TcfManager", "SharedPreferences entry updated - key: " + r8 + ", value: " + this.h);
    L44:
        d(this.h);
        return;
    L46:
        if (r8.equals(qj.v.a()) == false) goto L52;
        String r12 = (String) sj.a(r8, null, String.class, r7);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L78;
        com.applovin.impl.sdk.t r2 = this.a.L();
        StringBuilder r3 = new StringBuilder();
    L50:
        r3.append("SharedPreferences entry updated - key: ");
        r3.append(r8);
        r3.append(", value: ");
        r3.append(r12);
        r2.a("TcfManager", r3.toString());
        return;
    L78:
        return;
    L52:
        if (r8.equals(qj.w.a()) == false) goto L58;
        this.i = (String) sj.a(r8, null, String.class, r7);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L80;
        r10 = this.a.L();
        r1 = new StringBuilder();
        r1.append("SharedPreferences entry updated - key: ");
        r1.append(r8);
        r1.append(", value: ");
        String r13 = this.i;
    L56:
        r1.append(r13);
        goto L22
    L80:
        return;
    L58:
        if (r8.equals(qj.x.a()) == false) goto L63;
        r12 = (String) sj.a(r8, null, String.class, r7);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L81;
        r2 = this.a.L();
        r3 = new StringBuilder();
        goto L50
    L81:
        return;
    L63:
        if (r8.equals(qj.y.a()) == false) goto L68;
        this.j = (String) sj.a(r8, null, String.class, r7);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L82;
        r10 = this.a.L();
        r1 = new StringBuilder();
        r1.append("SharedPreferences entry updated - key: ");
        r1.append(r8);
        r1.append(", value: ");
        r13 = this.j;
        goto L56
    L82:
        return;
    L68:
        if (r8.contains("IABTCF_PublisherRestrictions") == false) goto L83;
        r12 = (String) sj.a(r8, null, String.class, r7);
        this.a.L();
        if (com.applovin.impl.sdk.t.a() == false) goto L84;
        r2 = this.a.L();
        r3 = new StringBuilder();
        goto L50
    L84:
        return;
    }
}
