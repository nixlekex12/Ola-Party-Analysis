package com.huawei.hms.ui;

import android.os.Bundle;
import com.huawei.hms.base.ui.a;

/* JADX INFO: loaded from: classes4.dex */
public class SafeBundle {
    public final Bundle a;

    public SafeBundle() {
        this(new Bundle());
    }

    public SafeBundle(Bundle r1) {
        if (r1 != null) goto L6;
        r1 = new Bundle();
    L6:
        this.a = r1;
    }

    public boolean containsKey(String r2) {
        return this.a.containsKey(r2);
    L4:
        a.a("SafeBundle", "containsKey exception. key:");
        return false;
    }

    public Object get(String r3) {
        return this.a.get(r3);
    L4:
        e = move-exception;
        a.a("SafeBundle", "get exception: " + e.getMessage(), true);
        return null;
    }

    public Bundle getBundle() {
        return this.a;
    }

    public int getInt(String r2) {
        return getInt(r2, 0);
    }

    public int getInt(String r3, int r4) {
        return this.a.getInt(r3, r4);
    L4:
        e = move-exception;
        a.a("SafeBundle", "getInt exception: " + e.getMessage(), true);
        return r4;
    }

    public String getString(String r3) {
        return this.a.getString(r3);
    L4:
        e = move-exception;
        a.a("SafeBundle", "getString exception: " + e.getMessage(), true);
        return "";
    }

    public String getString(String r3, String r4) {
        return this.a.getString(r3, r4);
    L4:
        e = move-exception;
        a.a("SafeBundle", "getString exception: " + e.getMessage(), true);
        return r4;
    }

    public boolean isEmpty() {
        return this.a.isEmpty();
    L4:
        a.a("SafeBundle", "isEmpty exception");
        return true;
    }

    public int size() {
        return this.a.size();
    L4:
        a.a("SafeBundle", "size exception");
        return 0;
    }

    public String toString() {
        return this.a.toString();
    }
}
