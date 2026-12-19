package com.hgrouter.navigate.utils;

import android.text.TextUtils;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class a<T> {
    private final HashMap<String, T> a;

    public a() {
        this.a = new HashMap();
    }

    public T a(String r2) {
        return this.a.get(e.d(r2));
    }

    public HashMap<String, T> b() {
        return this.a;
    }

    public T c(String r2, T r3) {
        if (TextUtils.isEmpty(r2) == true) goto L8;
        if (r3 != null) goto L7;
        return null;
    L7:
        return this.a.put(e.d(r2), r3);
    L8:
        return null;
    }
}
