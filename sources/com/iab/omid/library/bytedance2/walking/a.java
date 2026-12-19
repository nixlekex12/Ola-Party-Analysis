package com.iab.omid.library.bytedance2.walking;

import android.view.View;
import com.iab.omid.library.bytedance2.internal.e;
import com.iab.omid.library.bytedance2.utils.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private final HashMap<View, String> a;
    private final HashMap<View, C0541a> b;
    private final HashMap<String, View> c;
    private final HashSet<View> d;
    private final HashSet<String> e;
    private final HashSet<String> f;
    private final HashMap<String, String> g;
    private final Map<View, Boolean> h;
    private boolean i;

    /* JADX INFO: renamed from: com.iab.omid.library.bytedance2.walking.a$a, reason: collision with other inner class name */
    public static class C0541a {
        private final e a;
        private final ArrayList<String> b;

        public C0541a(e r2, String r3) {
            this.b = new ArrayList();
            this.a = r2;
            a(r3);
        }

        public e a() {
            return this.a;
        }

        public void a(String r2) {
            this.b.add(r2);
        }

        public ArrayList<String> b() {
            return this.b;
        }
    }

    public a() {
        this.a = new HashMap();
        this.b = new HashMap();
        this.c = new HashMap();
        this.d = new HashSet();
        this.e = new HashSet();
        this.f = new HashSet();
        this.g = new HashMap();
        this.h = new WeakHashMap();
    }

    private String a(View r4) {
        if (r4.isAttachedToWindow() == true) goto L7;
        return "notAttached";
    L7:
        if (b(r4).booleanValue() == false) goto L10;
        return "noWindowFocus";
    L10:
        HashSet r0 = new HashSet();
    L11:
        if (r4 == null) goto L19;
        String r2 = h.a(r4);
        if (r2 != null) goto L14;
        r0.add(r4);
        Object r5 = r4.getParent();
        if ((r5 instanceof View) == true) goto L17;
        r4 = null;
        goto L11
    L17:
        r4 = (View) r5;
        goto L11
    L14:
        return r2;
    L19:
        this.d.addAll(r0);
        return null;
    }

    private void a(com.iab.omid.library.bytedance2.adsession.a r3) {
        Iterator<e> r0 = r3.d().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        a(r0.next(), r3);
        goto L4
    }

    private void a(e r4, com.iab.omid.library.bytedance2.adsession.a r5) {
        View r0 = r4.c().get();
        if (r0 != null) goto L5;
        return;
    L5:
        C0541a r1 = this.b.get(r0);
        if (r1 == null) goto L9;
        r1.a(r5.getAdSessionId());
        return;
    L9:
        this.b.put(r0, new C0541a(r4, r5.getAdSessionId()));
    }

    private Boolean b(View r3) {
        if (r3.hasWindowFocus() == false) goto L7;
        this.h.remove(r3);
        return Boolean.FALSE;
    L7:
        if (this.h.containsKey(r3) == true) goto L9;
        Map<View, Boolean> r0 = this.h;
        Boolean r1 = Boolean.FALSE;
        r0.put(r3, r1);
        return r1;
    L9:
        return this.h.get(r3);
    }

    public View a(String r2) {
        return this.c.get(r2);
    }

    public void a() {
        this.a.clear();
        this.b.clear();
        this.c.clear();
        this.d.clear();
        this.e.clear();
        this.f.clear();
        this.g.clear();
        this.i = false;
    }

    public String b(String r2) {
        return this.g.get(r2);
    }

    public HashSet<String> b() {
        return this.f;
    }

    public C0541a c(View r3) {
        C0541a r0 = this.b.get(r3);
        if (r0 == null) goto L5;
        this.b.remove(r3);
    L5:
        return r0;
    }

    public HashSet<String> c() {
        return this.e;
    }

    public String d(View r3) {
        if (this.a.size() != 0) goto L6;
        return null;
    L6:
        String r0 = this.a.get(r3);
        if (r0 == null) goto L9;
        this.a.remove(r3);
    L9:
        return r0;
    }

    public void d() {
        this.i = true;
    }

    public c e(View r2) {
        if (this.d.contains(r2) == false) goto L7;
        return c.a;
    L7:
        if (this.i == false) goto L11;
        return c.b;
    L11:
        return c.c;
    }

    public void e() {
        com.iab.omid.library.bytedance2.internal.c r0 = com.iab.omid.library.bytedance2.internal.c.c();
        if (r0 == null) goto L18;
        Iterator<com.iab.omid.library.bytedance2.adsession.a> r1 = r0.a().iterator();
    L6:
        if (r1.hasNext() == false) goto L32;
        com.iab.omid.library.bytedance2.adsession.a r2 = r1.next();
        View r3 = r2.c();
        if (r2.f() == false) goto L6;
        String r4 = r2.getAdSessionId();
        if (r3 != null) goto L11;
        this.f.add(r4);
        this.g.put(r4, "noAdView");
        goto L6
    L11:
        String r5 = a(r3);
        if (r5 == null) goto L13;
        if (r5 == "noWindowFocus") goto L6;
        this.f.add(r4);
        this.c.put(r4, r3);
        this.g.put(r4, r5);
        goto L6
    L13:
        this.e.add(r4);
        this.a.put(r3, r4);
        a(r2);
        goto L6
    L32:
        return;
    }

    public boolean f(View r3) {
        if (this.h.containsKey(r3) == false) goto L6;
        this.h.put(r3, Boolean.TRUE);
        return false;
    L6:
        return true;
    }
}
