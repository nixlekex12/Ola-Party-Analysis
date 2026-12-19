package com.duowan.sword.plugin.javaoom.watcher;

import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public final String a;
    public final String b;
    public final WeakReference<Object> c;
    public int d;

    public a(String r1, Object r2, String r3) {
        this.a = r1;
        this.b = r3;
        this.c = new WeakReference(r2);
    }
}
