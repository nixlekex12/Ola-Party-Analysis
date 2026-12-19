package com.applovin.impl.mediation;

import android.text.TextUtils;
import com.applovin.impl.be;
import com.applovin.impl.ke;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.adapter.MaxAdapter;
import com.applovin.mediation.adapters.MediationAdapterBase;
import com.applovin.sdk.AppLovinSdk;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class f {
    private final Map a;
    private final com.applovin.impl.sdk.k b;
    private final com.applovin.impl.sdk.t c;
    private final Object d;
    private final Map e;
    private final Set f;
    private final Object g;
    private final Set h;

    private static class a {
        private final String a;
        private final String b;
        private final MaxAdFormat c;
        private final JSONObject d;

        a(String r2, String r3, be r4, com.applovin.impl.sdk.k r5) {
            this.a = r2;
            this.b = r3;
            JSONObject r6 = new JSONObject();
            this.d = r6;
            JsonUtils.putString(r6, "class", r2);
            JsonUtils.putString(r6, "operation", r3);
            if (r4 == null) goto L5;
            this.c = r4.getFormat();
            JsonUtils.putString(r6, "format", r4.getFormat().getLabel());
            return;
        L5:
            this.c = null;
        }

        JSONObject a() {
            return this.d;
        }

        public boolean equals(Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if (r5 != null) goto L8;
        L24:
            return false;
        L8:
            if (getClass() != r5.getClass()) goto L24;
            a r6 = (a) r5;
            if (this.a.equals(r6.a) == true) goto L14;
            return false;
        L14:
            if (this.b.equals(r6.b) == true) goto L16;
            return false;
        L16:
            MaxAdFormat r2 = this.c;
            MaxAdFormat r7 = r6.c;
            if (r2 != null) goto L19;
            if (r7 == null) goto L23;
        L22:
            return false;
        L23:
            return true;
        L19:
            if (r2.equals(r7) == true) goto L23;
            goto L23
        }

        public int hashCode() {
            int r0 = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
            MaxAdFormat r1 = this.c;
            if (r1 == null) goto L5;
            int r2 = r1.hashCode();
        L7:
            return r0 + r2;
        L5:
            r2 = 0;
            goto L7
        }

        public String toString() {
            return "DisabledAdapterInfo{className='" + this.a + "', operationTag='" + this.b + "', format=" + this.c + '}';
        }
    }

    public f(com.applovin.impl.sdk.k r3) {
        this.a = Collections.synchronizedMap(new HashMap(16));
        this.d = new Object();
        this.e = new HashMap();
        this.f = new HashSet();
        this.g = new Object();
        this.h = new HashSet();
        if (r3 == null) goto L7;
        this.b = r3;
        this.c = r3.L();
        return;
    L7:
        throw new IllegalArgumentException("No sdk specified");
    }

    private g a(ke r5, Class r6, boolean r7) {
        return new g(r5, (MediationAdapterBase) r6.getConstructor(new Class[]{AppLovinSdk.class}).newInstance(new Object[]{this.b.v0()}), r7, this.b);
    L5:
        th = move-exception;
        com.applovin.impl.sdk.t.c("MediationAdapterManager", "Failed to load adapter: " + r5, th);
        return null;
    }

    private Class a(String r4) {
        Class<?> r1 = Class.forName(r4);     // Catch: Throwable -> L10
        if (MaxAdapter.class.isAssignableFrom(r1) == true) goto L6;
        com.applovin.impl.sdk.t.h("MediationAdapterManager", r4 + " error: not an instance of '" + MaxAdapter.class.getName() + "'.");     // Catch: Throwable -> L10
        return null;
    L6:
        return r1.asSubclass(MaxAdapter.class);
    L12:
        return null;
    }

    g a(ke r2) {
        return a(r2, false);
    }

    g a(ke r10, boolean r11) {
        if (r10 == null) goto L56;
        String r0 = r10.c();
        String r1 = r10.b();
        if (TextUtils.isEmpty(r0) == false) goto L10;
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.c.b("MediationAdapterManager", "No adapter name provided for " + r1 + ", not loading the adapter ");
    L8:
        return null;
    L10:
        if (TextUtils.isEmpty(r1) == true) goto L12;
        if (r11 == false) goto L19;
        g r2 = (g) this.a.get(r1);
        if (r2 == null) goto L19;
        return r2;
    L19:
        Object r3 = this.d;
        monitor-enter(r3);
    L52:
        th = move-exception;
        throw th;
    L22:
        if (this.f.contains(r1) == true) goto L48;
        if (this.e.containsKey(r1) == false) goto L26;
        Class r4 = (Class) this.e.get(r1);     // Catch: Throwable -> L52
    L31:
        g r5 = a(r10, r4, r11);     // Catch: Throwable -> L52
        if (r5 == null) goto L42;
        if (com.applovin.impl.sdk.t.a() == false) goto L36;
        this.c.a("MediationAdapterManager", "Loaded " + r0);     // Catch: Throwable -> L52
    L36:
        this.e.put(r1, r4);     // Catch: Throwable -> L52
        if (r11 == false) goto L39;
        this.a.put(r10.b(), r5);     // Catch: Throwable -> L52
    L39:
        monitor-exit(r3);     // Catch: Throwable -> L52
        return r5;
    L42:
        if (com.applovin.impl.sdk.t.a() == false) goto L44;
        this.c.b("MediationAdapterManager", "Failed to load " + r0);     // Catch: Throwable -> L52
    L44:
        this.f.add(r1);     // Catch: Throwable -> L52
        monitor-exit(r3);     // Catch: Throwable -> L52
        return null;
    L26:
        r4 = a(r1);     // Catch: Throwable -> L52
        if (r4 != null) goto L31;
        this.f.add(r1);     // Catch: Throwable -> L52
        monitor-exit(r3);     // Catch: Throwable -> L52
        return null;
    L48:
        if (com.applovin.impl.sdk.t.a() == false) goto L50;
        this.c.a("MediationAdapterManager", "Not attempting to load " + r0 + " due to prior errors");     // Catch: Throwable -> L52
    L50:
        monitor-exit(r3);     // Catch: Throwable -> L52
        return null;
    L12:
        if (com.applovin.impl.sdk.t.a() == false) goto L14;
        this.c.b("MediationAdapterManager", "Unable to find default className for '" + r0 + "'");
    L14:
        return null;
    L56:
        throw new IllegalArgumentException("No adapter spec specified");
    }

    public Collection a() {
        Object r0 = this.g;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList(this.h.size());     // Catch: Throwable -> L10
        Iterator r2 = this.h.iterator();     // Catch: Throwable -> L10
    L6:
        if (r2.hasNext() == false) goto L8;
        r1.add(((a) r2.next()).a());     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r1;
    L10:
        th = move-exception;
        throw th;
    }

    public void a(String r6, String r7, be r8) {
        Object r0 = this.g;
        monitor-enter(r0);
        this.b.L();     // Catch: Throwable -> L10
        if (com.applovin.impl.sdk.t.a() == false) goto L7;
        this.b.L().b("MediationAdapterManager", "Adding " + r6 + " to list of disabled adapters.");     // Catch: Throwable -> L10
    L7:
        this.h.add(new a(r6, r7, r8, this.b));     // Catch: Throwable -> L10
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public Collection b() {
        Object r0 = this.d;
        monitor-enter(r0);
        Set r1 = Collections.unmodifiableSet(this.f);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public Collection c() {
        Object r0 = this.d;
        monitor-enter(r0);
        HashSet r1 = new HashSet(this.e.size());     // Catch: Throwable -> L11
        Iterator r2 = this.e.values().iterator();     // Catch: Throwable -> L11
    L6:
        if (r2.hasNext() == false) goto L8;
        r1.add(((Class) r2.next()).getName());     // Catch: Throwable -> L11
        goto L6
    L8:
        Set r3 = Collections.unmodifiableSet(r1);     // Catch: Throwable -> L11
        monitor-exit(r0);     // Catch: Throwable -> L11
        return r3;
    L11:
        th = move-exception;
        throw th;
    }
}
