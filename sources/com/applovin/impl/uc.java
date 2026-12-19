package com.applovin.impl;

import com.applovin.mediation.MaxAd;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacerSettings;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes.dex */
public class uc {
    private final sg a;
    private final TreeSet b;
    private final Map c;
    private int d;
    private int e;

    public uc(MaxAdPlacerSettings r2) {
        this.a = new sg();
        this.b = new TreeSet();
        this.c = new HashMap();
        a(r2);
    }

    private int a(int r3, boolean r4) {
        int r0 = this.a.c(Integer.valueOf(r3));
        if (r4 == true) goto L10;
        int r5 = r3 + r0;
    L6:
        if (r0 >= this.a.size()) goto L10;
        if (r5 < ((Integer) this.a.a(r0)).intValue()) goto L10;
        r5 = r5 + 1;
        r0 = r0 + 1;
    L10:
        return r0;
    }

    private void a(int r5, int r6) {
        if (this.c.containsKey(Integer.valueOf(r5)) == false) goto L6;
        this.c.put(Integer.valueOf(r6), (MaxAd) this.c.get(Integer.valueOf(r5)));
        this.b.add(Integer.valueOf(r6));
        this.c.remove(Integer.valueOf(r5));
        this.b.remove(Integer.valueOf(r5));
        return;
    }

    private void a(MaxAdPlacerSettings r5) {
        if (r5.hasValidPositioning() == true) goto L6;
        com.applovin.impl.sdk.t.h("MaxAdPlacerData", "No positioning info was provided with ad placer settings. You must set at least (1) one or more fixed positions or (2) a repeating interval greater than or equal to 2 for the ad placer to determine where to position ads.");
        return;
    L6:
        this.a.addAll(r5.getFixedPositions());
        if (r5.isRepeatingEnabled() == false) goto L15;
        int r0 = r5.getRepeatingInterval();
        if (this.a.isEmpty() == false) goto L11;
        this.a.a(Integer.valueOf(r0 - 1));
    L11:
        int r1 = ((Integer) this.a.a()).intValue();
    L12:
        r1 = r1 + r0;
        if (this.a.size() >= r5.getMaxAdCount()) goto L17;
        this.a.a(Integer.valueOf(r1));
        goto L12
    L17:
        return;
    }

    public MaxAd a(int r2) {
        return (MaxAd) this.c.get(Integer.valueOf(r2));
    }

    public void a() {
        this.c.clear();
        this.b.clear();
    }

    public void a(MaxAd r3, int r4) {
        this.c.put(Integer.valueOf(r4), r3);
        this.b.add(Integer.valueOf(r4));
    }

    public void a(Collection r3) {
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        Integer r0 = (Integer) r4.next();
        this.c.remove(r0);
        this.b.remove(r0);
        goto L4
    }

    public int b(int r3) {
        if (r3 != 0) goto L6;
        return 0;
    L6:
        return r3 + a(r3 - 1, false);
    }

    public Collection b() {
        return new TreeSet(this.b);
    }

    public void b(int r1, int r2) {
        i(r1);
        f(r2);
    }

    public int c() {
        int r0 = this.d;
        if (r0 != (-1)) goto L5;
    L15:
        return -1;
    L5:
        if (this.e == (-1)) goto L15;
    L8:
        if (r0 > this.e) goto L15;
        if (g(r0) == false) goto L14;
        if (h(r0) == true) goto L14;
        return r0;
    L14:
        r0 = r0 + 1;
        goto L8
    }

    public int c(int r2) {
        return r2 + a(r2, false);
    }

    public void c(int r1, int r2) {
        this.d = r1;
        this.e = r2;
    }

    public int d(int r2) {
        if (g(r2) == false) goto L7;
        return -1;
    L7:
        return r2 - a(r2, true);
    }

    public Collection e(int r4) {
        return new TreeSet(this.b.tailSet(Integer.valueOf(r4), false));
    }

    public void f(int r4) {
        int r5 = this.a.b(Integer.valueOf(r4));
        int r0 = this.a.size() - 1;
    L3:
        if (r0 < r5) goto L5;
        Integer r1 = (Integer) this.a.a(r0);
        int r2 = r1.intValue() + 1;
        a(r1.intValue(), r2);
        this.a.a(r0, Integer.valueOf(r2));
        r0 = r0 - 1;
        goto L3
    }

    public boolean g(int r2) {
        return this.a.contains(Integer.valueOf(r2));
    }

    public boolean h(int r2) {
        return this.b.contains(Integer.valueOf(r2));
    }

    public void i(int r4) {
        int r0 = this.a.b(Integer.valueOf(r4));
        if (g(r4) == false) goto L6;
        this.c.remove(Integer.valueOf(r4));
        this.b.remove(Integer.valueOf(r4));
        this.a.b(r0);
    L6:
        if (r0 >= this.a.size()) goto L8;
        Integer r5 = (Integer) this.a.a(r0);
        int r1 = r5.intValue() - 1;
        a(r5.intValue(), r1);
        this.a.a(r0, Integer.valueOf(r1));
        r0 = r0 + 1;
        goto L6
    }
}
