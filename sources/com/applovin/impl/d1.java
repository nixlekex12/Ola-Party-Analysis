package com.applovin.impl;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes.dex */
public class d1 extends c1 {
    private final String f;
    private final com.applovin.impl.sdk.ad.b g;
    private final List h;
    private final s2 i;
    private final c j;
    private StringBuffer k;
    private final Object l;
    private final ExecutorService m;
    private List n;

    class a implements e1.a {
        final /* synthetic */ String a;
        final /* synthetic */ d1 b;

        a(d1 r1, String r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // com.applovin.impl.e1.a
        public void a(Uri r6) {
            if (r6 == null) goto L11;
            Object r0 = d1.a(this.b);
            monitor-enter(r0);
            int r1 = d1.b(this.b).indexOf(this.a);     // Catch: Throwable -> L8
            d1.b(this.b).replace(r1, this.a.length() + r1, r6.toString());     // Catch: Throwable -> L8
            monitor-exit(r0);     // Catch: Throwable -> L8
            d1.c(this.b).a(r6);
            d1.d(this.b).b();
            return;
        L8:
            th = move-exception;
            throw th;
        L11:
            com.applovin.impl.sdk.t r7 = this.b.c;
            if (com.applovin.impl.sdk.t.a() == false) goto L15;
            d1 r8 = this.b;
            r8.c.a(r8.b, "Failed to cache JavaScript resource " + this.a);
        L15:
            if (d1.e(this.b) == null) goto L17;
            d1.e(this.b).a(d1.f(this.b), true);
        L17:
            d1.d(this.b).a();
        }
    }

    class b implements e1.a {
        final /* synthetic */ String a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ d1 d;

        b(d1 r1, String r2, String r3, String r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // com.applovin.impl.e1.a
        public void a(Uri r6) {
            if (r6 == null) goto L12;
            Object r0 = d1.a(this.d);
            monitor-enter(r0);
            int r1 = d1.b(this.d).indexOf(this.a);     // Catch: Throwable -> L8
            d1.b(this.d).replace(r1, this.a.length() + r1, r6.toString());     // Catch: Throwable -> L8
            monitor-exit(r0);     // Catch: Throwable -> L8
            d1.c(this.d).a(r6);
            d1.d(this.d).b();
            return;
        L8:
            th = move-exception;
            throw th;
        L12:
            if (d1.c(this.d).W().contains(this.b + this.c) == true) goto L14;
        L16:
            d1.d(this.d).a();
            return;
        L14:
            if (d1.e(this.d) == null) goto L16;
            d1.e(this.d).a(d1.f(this.d), true);
            goto L16
        }
    }

    public interface c {
        void a(String r1, boolean r2);
    }

    public d1(String r2, com.applovin.impl.sdk.ad.b r3, List r4, s2 r5, ExecutorService r6, com.applovin.impl.sdk.k r7, c r8) {
        super("AsyncTaskCacheHTMLResources", r7);
        this.f = r2;
        this.g = r3;
        this.h = r4;
        this.i = r5;
        this.m = r6;
        this.j = r8;
        this.k = new StringBuffer(r2);
        this.l = new Object();
    }

    static /* synthetic */ Object a(d1 r0) {
        return r0.l;
    }

    private void a(String r3) {
        if (this.e.get() == false) goto L5;
        return;
    L5:
        c r0 = this.j;
        if (r0 == null) goto L9;
        r0.a(r3, false);
        return;
    }

    static /* synthetic */ StringBuffer b(d1 r0) {
        return r0.k;
    }

    static /* synthetic */ com.applovin.impl.sdk.ad.b c(d1 r0) {
        return r0.g;
    }

    private HashSet c() {
        HashSet r1 = new HashSet();
        Collection r2 = e();
        Iterator r3 = this.h.iterator();
    L4:
        if (r3.hasNext() == false) goto L40;
        String r4 = (String) r3.next();
        int r6 = 0;
        int r7 = 0;
    L7:
        if (r6 >= this.f.length()) goto L4;
        if (this.e.get() == true) goto L10;
        r6 = this.f.indexOf(r4, r7);
        if (r6 == (-1)) goto L4;
        int r8 = this.f.length();
        int r9 = r6;
    L16:
        if (r2.contains(Character.valueOf(this.f.charAt(r9))) == true) goto L19;
        if (r9 >= r8) goto L19;
        r9 = r9 + 1;
    L19:
        if (r9 <= r6) goto L37;
        if (r9 == r8) goto L37;
        String r10 = this.f.substring(r4.length() + r6, r9);
        if (StringUtils.isValidString(r10) == false) goto L32;
        if (this.g.I0() == true) goto L26;
    L30:
        String r11 = r4 + r10;
        r1.add(new e1(r11, this.g, Arrays.asList(new String[]{r4}), true, this.i, this.a, new b(this, r11, r4, r10)));
    L35:
        r7 = r9;
        goto L7
    L26:
        if (this.g.P().equals(r4 + r10) == false) goto L30;
        if (com.applovin.impl.sdk.t.a() == false) goto L35;
        com.applovin.impl.sdk.t r12 = this.c;
        String r13 = this.b;
        StringBuilder r14 = new StringBuilder();
        r14.append("Postponing caching for \"");
        r14.append(r10);
        r10 = "\" video resource";
    L34:
        r14.append(r10);
        r12.a(r13, r14.toString());
        goto L35
    L32:
        if (com.applovin.impl.sdk.t.a() == false) goto L35;
        r12 = this.c;
        r13 = this.b;
        r14 = new StringBuilder();
        r14.append("Skip caching of non-resource ");
    L37:
        if (com.applovin.impl.sdk.t.a() == false) goto L39;
        this.c.b(this.b, "Unable to cache resource; ad HTML is invalid.");
    L39:
        return null;
    L10:
        return null;
    L40:
        return r1;
    }

    static /* synthetic */ s2 d(d1 r0) {
        return r0.i;
    }

    private HashSet d() {
        HashSet r0 = new HashSet();
        Iterator<String> r1 = StringUtils.getRegexMatches(StringUtils.match(this.f, (String) this.a.a(oj.h5)), 1).iterator();
    L4:
        if (r1.hasNext() == false) goto L15;
        String r4 = r1.next();
        if (this.e.get() == true) goto L7;
        if (StringUtils.isValidString(r4) == false) goto L12;
        r0.add(new e1(r4, this.g, Collections.emptyList(), false, this.i, this.a, new a(this, r4)));
        goto L4
    L12:
        if (com.applovin.impl.sdk.t.a() == false) goto L4;
        this.c.a(this.b, "Skip caching of non-resource " + r4);
        goto L4
    L7:
        return null;
    L15:
        return r0;
    }

    static /* synthetic */ c e(d1 r0) {
        return r0.j;
    }

    private Collection e() {
        HashSet r0 = new HashSet();
        char[] r1 = ((String) this.a.a(oj.X0)).toCharArray();
        int r2 = r1.length;
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L5;
        r0.add(Character.valueOf(r1[r3]));
        r3 = r3 + 1;
        goto L3
    L5:
        r0.add('\"');
        return r0;
    }

    static /* synthetic */ String f(d1 r0) {
        return r0.f;
    }

    public Boolean b() {
        if (this.e.get() == false) goto L7;
        return Boolean.FALSE;
    L7:
        if (TextUtils.isEmpty(this.f) == false) goto L11;
    L8:
        a(this.f);
        return Boolean.FALSE;
    L11:
        if (((Boolean) this.a.a(oj.Y0)).booleanValue() == false) goto L13;
        HashSet r0 = new HashSet();
        HashSet r1 = c();
        if (r1 == null) goto L19;
        r0.addAll(r1);
    L19:
        if (((Boolean) this.a.a(oj.g5)).booleanValue() == false) goto L23;
        HashSet r2 = d();
        if (r2 == null) goto L23;
        r0.addAll(r2);
    L23:
        this.n = new ArrayList(r0);
        if (this.e.get() == true) goto L26;
        List r3 = this.n;
        if (r3 == null) goto L8;
        if (r3.isEmpty() == true) goto L8;
        if (com.applovin.impl.sdk.t.a() == false) goto L35;
        this.c.a(this.b, "Executing " + this.n.size() + " caching operations...");
    L35:
        this.m.invokeAll(this.n);
        Object r4 = this.l;
        monitor-enter(r4);
        a(this.k.toString());     // Catch: Throwable -> L41
        monitor-exit(r4);     // Catch: Throwable -> L41
        return Boolean.TRUE;
    L41:
        th = move-exception;
        throw th;
    L26:
        return Boolean.FALSE;
    L13:
        if (com.applovin.impl.sdk.t.a() == false) goto L8;
        this.c.a(this.b, "Resource caching is disabled, skipping cache...");
        goto L8
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        return b();
    }
}
