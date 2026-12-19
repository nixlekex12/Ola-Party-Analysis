package com.yy.mobile.backgroundprocess.services.downloadcenter.base;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.p1;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    private Bundle a;
    private Bundle b;
    private Map<String, Object> c;

    private a() {
        this.a = new Bundle();
    }

    private Bundle c() {
        if (this.b != null) goto L6;
        Bundle r0 = new Bundle();
        this.b = r0;
        this.a.putParcelable("extmap", r0);
    L6:
        return this.b;
    }

    public static a j(String r7, String r8, String r9) {
        if (p1.E(r7) == false) goto L5;
        return null;
    L5:
        if (p1.E(r8) == false) goto L7;
        return null;
    L7:
        if (p1.E(r9) == false) goto L10;
        return null;
    L10:
        return k(r7, r8, r9, 2, 1, null);
    }

    public static a k(String r2, String r3, String r4, int r5, int r6, String r7) {
        if (p1.E(r2) == false) goto L5;
        return null;
    L5:
        if (p1.E(r3) == false) goto L7;
        return null;
    L7:
        if (p1.E(r4) == true) goto L19;
        if (r5 < 0) goto L20;
        if (r6 < 0) goto L21;
        a r0 = new a();
        r0.o("type", r5);
        r0.o("dgroup", r6);
        if (p1.E(r7) == true) goto L14;
        r0.q("label", r7);
    L14:
        r0.q(RemoteMessageConst.Notification.URL, r2);
        r0.q("path", r3);
        r0.q("filename", r4);
        r0.o("state", 1);
        return r0;
    L21:
        return null;
    L20:
        return null;
    L19:
        return null;
    }

    @Nullable
    public byte[] a(String r2) {
        return this.a.getByteArray(r2);
    }

    public boolean b(String r3) {
        return c().getBoolean(r3, false);
    }

    public String d(String r3) {
        return c().getString(r3, "");
    }

    public int e(String r3) {
        return this.a.getInt(r3, -1);
    }

    public int f(String r2, int r3) {
        return this.a.getInt(r2, r3);
    }

    public long g(String r4) {
        return this.a.getLong(r4, -1);
    }

    public Map<String, Object> h() {
        if (this.c != null) goto L6;
        this.c = new HashMap();
    L6:
        return this.c;
    }

    public String i(String r3) {
        return this.a.getString(r3, "");
    }

    public void l(@NonNull String r2, @Nullable byte[] r3) {
        this.a.putByteArray(r2, r3);
    }

    public void m(String r2, boolean r3) {
        c().putBoolean(r2, r3);
    }

    public void n(String r2, String r3) {
        c().putString(r2, r3);
    }

    public void o(String r2, int r3) {
        this.a.putInt(r2, r3);
    }

    public void p(String r2, long r3) {
        this.a.putLong(r2, r3);
    }

    public void q(String r2, String r3) {
        this.a.putString(r2, r3);
    }

    public String toString() {
        return this.a.toString();
    }
}
