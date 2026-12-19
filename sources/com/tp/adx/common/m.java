package com.tp.adx.common;

import android.content.Context;
import android.os.Environment;
import com.tp.adx.sdk.common.GlobalInner;
import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    public static m m;
    public boolean a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public String k;
    public HashMap<String, Boolean> l;

    public interface a {
        void a(String r1, boolean r2);
    }

    public m() {
        this.g = true;
        this.i = true;
        this.l = new HashMap();
        this.l = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        this.a = a();
        Context r0 = GlobalInner.getInstance().getContext();
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.l.containsKey("mcc") == false) goto L7;
        this.b = "";
    L9:
        if (this.l.containsKey("package_name") == false) goto L11;
        this.c = "";
        return;
    L11:
        this.c = r0.getPackageName();
        return;
    L7:
        this.b = r0.getResources().getConfiguration().locale.getCountry();
        goto L9
    }

    public static /* synthetic */ boolean b(m r0, boolean r1) {
        r0.getClass();
        return r1;
    }

    public static m c() {
        m r0 = m;
        if (r0 == null) goto L5;
    L14:
        return r0;
    L5:
        monitor-enter(m.class);
        r0 = m;     // Catch: Throwable -> L11
        if (r0 != null) goto L9;
        r0 = new m();     // Catch: Throwable -> L11
        m = r0;     // Catch: Throwable -> L11
    L9:
        monitor-exit(m.class);     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public static /* synthetic */ boolean d(m r0, boolean r1) {
        r0.h = r1;
        return r1;
    }

    public boolean a() {
        Context r0 = GlobalInner.getInstance().getContext();
        if ("mounted".equals(Environment.getExternalStorageState()) == false) goto L5;
    L8:
        File r1 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS);
    L10:
        return new File(r1.getPath() + File.separator + "tp_debug_mode.flag").exists();
    L5:
        if (Environment.isExternalStorageRemovable() == false) goto L8;
        r1 = r0.getCacheDir();
        goto L10
    }
}
