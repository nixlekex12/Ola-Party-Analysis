package com.hgrouter.navigate.core;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class h {

    @NonNull
    private final Context a;

    @NonNull
    private Uri b;

    @NonNull
    private final HashMap<String, Object> c;
    private boolean d;
    private String e;

    public h(@NonNull Context r2, Uri r3) {
        this(r2, r3, new HashMap());
    }

    public h(@NonNull Context r1, Uri r2, HashMap<String, Object> r3) {
        this.a = r1;
        if (r2 != null) goto L5;
        r2 = Uri.EMPTY;
    L5:
        this.b = r2;
        if (r3 != null) goto L8;
        r3 = new HashMap();
    L8:
        this.c = r3;
    }

    public h(@NonNull Context r2, String r3) {
        this(r2, l(r3), new HashMap());
    }

    private static Uri l(@Nullable String r1) {
        if (TextUtils.isEmpty(r1) == false) goto L6;
        return Uri.EMPTY;
    L6:
        return Uri.parse(r1);
    }

    public boolean a(@NonNull String r2, boolean r3) {
        return ((Boolean) d(Boolean.class, r2, Boolean.valueOf(r3))).booleanValue();
    }

    @NonNull
    public Context b() {
        return this.a;
    }

    public <T> T c(@NonNull Class<T> r2, @NonNull String r3) {
        return (T) d(r2, r3, null);
    }

    public <T> T d(@NonNull Class<T> r2, @NonNull String r3, T r4) {
        Object r5 = this.c.get(r3);
        if (r5 != null) goto L9;
    L8:
        return r4;
    L9:
        return r2.cast(r5);
    L6:
        e = move-exception;
        com.yy.base.a.i(e);
        goto L8
    }

    @NonNull
    public HashMap<String, Object> e() {
        return this.c;
    }

    public int f(@NonNull String r2, int r3) {
        return ((Integer) d(Integer.class, r2, Integer.valueOf(r3))).intValue();
    }

    public c g() {
        return (c) c(c.class, "com.hgrouter.navigate.core.CompleteListener");
    }

    public String h(@NonNull String r2, String r3) {
        return (String) d(String.class, r2, r3);
    }

    @NonNull
    public Uri i() {
        return this.b;
    }

    public boolean j() {
        return this.d;
    }

    public boolean k() {
        return Uri.EMPTY.equals(this.b);
    }

    public <T> h m(@NonNull String r2, T r3) {
        if (r3 == null) goto L4;
        this.c.put(r2, r3);
    L4:
        return this;
    }

    public synchronized <T> h n(@NonNull String r2, T r3) {
        monitor-enter(this);
        if (r3 != null) goto L13;
    L11:
        monitor-exit(this);
        return this;
    L13:
    L8:
        th = move-exception;
        throw th;
    L5:
        if (this.c.containsKey(r2) == true) goto L11;
        this.c.put(r2, r3);     // Catch: Throwable -> L8
        goto L11
    }

    public String o() {
        if (this.e != null) goto L6;
        this.e = com.hgrouter.navigate.utils.e.b(i());
    L6:
        return this.e;
    }

    public h p(String r2) {
        m("com.hgrouter.navigate.core.error.msg", r2);
        return this;
    }

    public void q() {
        com.hgrouter.navigate.a.d(this);
    }

    public String r() {
        StringBuilder r0 = new StringBuilder(this.b.toString());
        r0.append(", fields = {");
        Iterator<Map.Entry<String, Object>> r1 = this.c.entrySet().iterator();
        boolean r2 = true;
    L4:
        if (r1.hasNext() == false) goto L10;
        Map.Entry<String, Object> r3 = r1.next();
        if (r2 == false) goto L8;
        r2 = false;
    L9:
        r0.append(r3.getKey());
        r0.append(" = ");
        r0.append(r3.getValue());
        goto L4
    L8:
        r0.append(", ");
        goto L9
    L10:
        r0.append("}");
        return r0.toString();
    }

    public String toString() {
        return this.b.toString();
    }
}
