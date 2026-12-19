package com.xiaomi.mipush.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public class l {
    private static int a = -1;

    static {
    }

    public static y a(Context r0) {
        return y.f;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m243a(Context r1) {
        if (a(r1, "com.google.android.gms.common.GoogleApiAvailability") == false) goto L5;
    L8:
        return true;
    L5:
        if (a(r1, "com.google.android.gms.common.GoogleApiAvailabilityLight") == true) goto L8;
        return false;
    }

    private static boolean a(Context r5, String r6) {
        Object r7 = com.xiaomi.push.z.a(com.xiaomi.push.z.a(r6, "getInstance", new Object[0]), "isGooglePlayServicesAvailable", new Object[]{r5});
        Object r8 = com.xiaomi.push.z.a("com.google.android.gms.common.ConnectionResult", "SUCCESS");
        if (r8 != null) goto L5;
    L24:
        com.xiaomi.channel.commonutils.logger.b.c("google service is not avaliable");
        a = 0;
        return false;
    L5:
        if ((r8 instanceof Integer) == false) goto L24;
        int r9 = ((Integer) Integer.class.cast(r8)).intValue();
        if (r7 != null) goto L9;
    L16:
        StringBuilder r10 = new StringBuilder();
        r10.append("is google service can be used");
        if (a <= 0) goto L19;
        boolean r11 = true;
    L20:
        r10.append(r11);
        com.xiaomi.channel.commonutils.logger.b.c(r10.toString());
        if (a <= 0) goto L26;
        return true;
    L26:
        return false;
    L19:
        r11 = false;
        goto L20
    L9:
        if ((r7 instanceof Integer) == true) goto L11;
        a = 0;
        com.xiaomi.channel.commonutils.logger.b.c("google service is not avaliable");
        goto L16
    L11:
        if (((Integer) Integer.class.cast(r7)).intValue() != r9) goto L13;
        int r12 = 1;
    L14:
        a = r12;
        goto L16
    L13:
        r12 = 0;
        goto L14
    }

    public static boolean b(Context r3) {
        boolean r1 = false;
        Object r4 = com.xiaomi.push.z.a("com.xiaomi.assemble.control.COSPushManager", "isSupportPush", new Object[]{r3});
        if (r4 != null) goto L5;
    L7:
        com.xiaomi.channel.commonutils.logger.b.c("color os push  is avaliable ? :" + r1);
        return r1;
    L5:
        if ((r4 instanceof Boolean) == false) goto L7;
        r1 = ((Boolean) Boolean.class.cast(r4)).booleanValue();
        goto L7
    }

    public static boolean c(Context r3) {
        boolean r1 = false;
        Object r4 = com.xiaomi.push.z.a("com.xiaomi.assemble.control.FTOSPushManager", "isSupportPush", new Object[]{r3});
        if (r4 != null) goto L5;
    L7:
        com.xiaomi.channel.commonutils.logger.b.c("fun touch os push  is avaliable ? :" + r1);
        return r1;
    L5:
        if ((r4 instanceof Boolean) == false) goto L7;
        r1 = ((Boolean) Boolean.class.cast(r4)).booleanValue();
        goto L7
    }
}
