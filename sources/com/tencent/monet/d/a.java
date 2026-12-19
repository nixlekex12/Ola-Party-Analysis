package com.tencent.monet.d;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tencent.monet.api.config.MonetConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    private static Map<String, MonetConfig> a;

    static {
        a = new HashMap();
    }

    public static synchronized void a(String r3, @NonNull MonetConfig r4) {
        monitor-enter(a.class);
        com.tencent.monet.e.b.f("MonetProcessConfig", "setMonetConfig, type=" + r3);     // Catch: Throwable -> L10
        if (a.containsKey(r3) == false) goto L7;
        e(r3, r4);     // Catch: Throwable -> L10
    L8:
        monitor-exit(a.class);
        return;
    L7:
        a.put(r3, r4);     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        throw th;
    }

    public static boolean b() {
        MonetConfig r0 = a.get("CROP_INFO_CONFIG");
        if (r0 != null) goto L5;
    L8:
        return true;
    L5:
        if (g(r0) == true) goto L8;
        return false;
    }

    private static boolean c(@NonNull MonetConfig r4) {
        String r0 = r4.getModelBlackList();
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L9:
        String r1 = r4.getManufacturerBlackList();
        if (TextUtils.isEmpty(r1) == false) goto L12;
    L14:
        String r5 = r4.getChipBlackList();
        if (TextUtils.isEmpty(r5) == false) goto L17;
        return false;
    L17:
        if (d(r5, com.tencent.monet.e.c.a()) == false) goto L21;
        String r6 = "in chip black list!";
    L7:
        com.tencent.monet.e.b.f("MonetProcessConfig", r6);
        return true;
    L21:
        return false;
    L12:
        if (d(r1, com.tencent.monet.e.c.d()) == false) goto L14;
        r6 = "in manufacturer black list!";
        goto L7
    L5:
        if (d(r0, com.tencent.monet.e.c.c()) == false) goto L9;
        r6 = "in model black list!";
        goto L7
    }

    private static boolean d(@NonNull String r3, @NonNull String r4) {
        String[] r5 = r3.split(",");     // Catch: Throwable -> L11
        int r0 = 0;
    L5:
        if (r0 >= r5.length) goto L13;
        if (r4.equalsIgnoreCase(r5[r0]) == true) goto L8;
        r0 = r0 + 1;
        goto L5
    L8:
        return true;
    L13:
        return false;
    L11:
        th = move-exception;
        com.tencent.monet.e.b.f("MonetProcessConfig", "inTheListByName, ex=" + th.toString());
        goto L13
    }

    private static void e(String r3, @NonNull MonetConfig r4) {
        MonetConfig r0 = a.get(r3);
        MonetConfig.Builder r1 = new MonetConfig.Builder();
        if (r4.getSupportApiVersion() <= 0) goto L5;
        int r2 = r4.getSupportApiVersion();
    L6:
        r1.setSupportApiVersion(r2);
        if (r4.getChipBlackList() != null) goto L9;
        String r5 = r4.getChipBlackList();
    L10:
        r1.setChipBlackList(r5);
        if (r4.getChipWhiteList() != null) goto L13;
        String r6 = r4.getChipWhiteList();
    L14:
        r1.setChipWhiteList(r6);
        if (r4.getModelBlackList() != null) goto L17;
        String r7 = r4.getModelBlackList();
    L18:
        r1.setModelBlackList(r7);
        if (r4.getModelWhiteList() != null) goto L21;
        String r8 = r4.getModelWhiteList();
    L22:
        r1.setModelWhiteList(r8);
        if (r4.getManufacturerWhiteList() != null) goto L25;
        String r9 = r4.getManufacturerWhiteList();
    L26:
        r1.setManufacturerWhiteList(r9);
        if (r4.getManufacturerBlackList() != null) goto L29;
        String r10 = r4.getManufacturerBlackList();
    L30:
        r1.setManufacturerBlackList(r10);
        if (r4.getConfigEnableAlive() == false) goto L35;
        boolean r11 = r4.getConfigEnable();
    L33:
        r1.setConfigEnable(r11);
    L37:
        a.put(r3, r4);
        return;
    L35:
        if (r0.getConfigEnableAlive() == false) goto L37;
        r11 = r0.getConfigEnable();
        goto L33
    L29:
        r10 = r0.getManufacturerBlackList();
        goto L30
    L25:
        r9 = r0.getManufacturerWhiteList();
        goto L26
    L21:
        r8 = r0.getModelWhiteList();
        goto L22
    L17:
        r7 = r0.getModelBlackList();
        goto L18
    L13:
        r6 = r0.getChipWhiteList();
        goto L14
    L9:
        r5 = r0.getChipBlackList();
        goto L10
    L5:
        r2 = r0.getSupportApiVersion();
        goto L6
    }

    private static boolean f(@NonNull MonetConfig r4) {
        String r0 = r4.getModelWhiteList();
        if (TextUtils.isEmpty(r0) == false) goto L5;
    L9:
        String r1 = r4.getManufacturerWhiteList();
        if (TextUtils.isEmpty(r1) == false) goto L12;
    L14:
        String r5 = r4.getChipWhiteList();
        if (TextUtils.isEmpty(r5) == false) goto L17;
        return false;
    L17:
        if (d(r5, com.tencent.monet.e.c.a()) == false) goto L21;
        String r6 = "in chip white list!";
    L7:
        com.tencent.monet.e.b.f("MonetProcessConfig", r6);
        return true;
    L21:
        return false;
    L12:
        if (d(r1, com.tencent.monet.e.c.d()) == false) goto L14;
        r6 = "in manufacturer white list!";
        goto L7
    L5:
        if (d(r0, com.tencent.monet.e.c.c()) == false) goto L9;
        r6 = "in model white list!";
        goto L7
    }

    private static boolean g(@NonNull MonetConfig r5) {
    L24:
        th = move-exception;
        com.tencent.monet.e.b.f("MonetProcessConfig", "isInBlacklistForCrop:" + th.toString());
    L26:
        return true;
    L5:
        if (r5.getConfigEnable() == true) goto L10;
        com.tencent.monet.e.b.f("MonetProcessConfig", "enable is false!");     // Catch: Throwable -> L24
        return false;
    L10:
        if (f(r5) == false) goto L15;
        com.tencent.monet.e.b.f("MonetProcessConfig", "in white list!");     // Catch: Throwable -> L24
        return true;
    L15:
        if (r5.getSupportApiVersion() <= Build.VERSION.SDK_INT) goto L20;
        com.tencent.monet.e.b.f("MonetProcessConfig", "api level not support!");     // Catch: Throwable -> L24
        return false;
    L20:
        if (c(r5) == false) goto L26;
        com.tencent.monet.e.b.f("MonetProcessConfig", "in black list!");     // Catch: Throwable -> L24
        return false;
    }
}
