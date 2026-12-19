package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class s4 implements Iterable {
    private final Object a;
    private final Map b;
    private Set c;
    private List d;

    public s4() {
        this.a = new Object();
        this.b = new HashMap();
        this.c = Collections.emptySet();
        this.d = Collections.emptyList();
    }

    public Set a() {
        Object r0 = this.a;
        monitor-enter(r0);
        Set r1 = this.c;     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public void a(Object r5) {
        Object r0 = this.a;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList(this.d);     // Catch: Throwable -> L13
        r1.add(r5);     // Catch: Throwable -> L13
        this.d = Collections.unmodifiableList(r1);     // Catch: Throwable -> L13
        Integer r2 = (Integer) this.b.get(r5);     // Catch: Throwable -> L13
        if (r2 != null) goto L7;
        HashSet r3 = new HashSet(this.c);     // Catch: Throwable -> L13
        r3.add(r5);     // Catch: Throwable -> L13
        this.c = Collections.unmodifiableSet(r3);     // Catch: Throwable -> L13
    L7:
        Map r4 = this.b;     // Catch: Throwable -> L13
        int r6 = 1;
        if (r2 == null) goto L10;
        r6 = 1 + r2.intValue();     // Catch: Throwable -> L13
    L10:
        r4.put(r5, Integer.valueOf(r6));     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L13:
        th = move-exception;
        throw th;
    }

    public int b(Object r3) {
        Object r0 = this.a;
        monitor-enter(r0);
    L10:
        th = move-exception;
        throw th;
    L5:
        if (this.b.containsKey(r3) == false) goto L7;
        int r4 = ((Integer) this.b.get(r3)).intValue();     // Catch: Throwable -> L10
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return r4;
    L7:
        r4 = 0;
        goto L8
    }

    public void c(Object r5) {
        Object r0 = this.a;
        monitor-enter(r0);
        Integer r1 = (Integer) this.b.get(r5);     // Catch: Throwable -> L14
        if (r1 != null) goto L8;
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L8:
        ArrayList r2 = new ArrayList(this.d);     // Catch: Throwable -> L14
        r2.remove(r5);     // Catch: Throwable -> L14
        this.d = Collections.unmodifiableList(r2);     // Catch: Throwable -> L14
        if (r1.intValue() != 1) goto L11;
        this.b.remove(r5);     // Catch: Throwable -> L14
        HashSet r3 = new HashSet(this.c);     // Catch: Throwable -> L14
        r3.remove(r5);     // Catch: Throwable -> L14
        this.c = Collections.unmodifiableSet(r3);     // Catch: Throwable -> L14
    L12:
        monitor-exit(r0);     // Catch: Throwable -> L14
        return;
    L11:
        this.b.put(r5, Integer.valueOf(r1.intValue() - 1));     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        Object r0 = this.a;
        monitor-enter(r0);
        Iterator r1 = this.d.iterator();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }
}
