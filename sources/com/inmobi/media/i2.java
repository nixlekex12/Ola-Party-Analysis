package com.inmobi.media;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.Context;
import android.location.LocationManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@TargetApi(17)
public final class i2 {

    @NotNull
    public static final i2 a = null;

    static {
        a = new i2();
    }

    public i2() {
    }

    @SuppressLint({"MissingPermission"})
    public final int a(TelephonyManager r3) {
        if (Build.VERSION.SDK_INT < 30) goto L6;
        return com.applovin.impl.sdk.l1.a(r3);
    L6:
        return r3.getNetworkType();
    }

    @NotNull
    public final Map<String, String> a() {
        HashMap r0 = new HashMap();
        Context r1 = vc.d();
        if (r1 != null) goto L5;
        return r0;
    L5:
        int r2 = yc.a.a(vc.b()).getCellOperatorFlag();
        if ((r2 & 2) != 2) goto L8;
        boolean r3 = true;
    L10:
        if ((r2 & 1) != 1) goto L12;
        boolean r4 = true;
    L13:
        Object r5 = r1.getSystemService("phone");
        if (r5 == null) goto L46;
        TelephonyManager r6 = (TelephonyManager) r5;
        String r7 = null;
        if (r3 == true) goto L21;
        int[] r8 = a(r6.getNetworkOperator());
        int r9 = r8[0];
        int r10 = r8[1];
        String r11 = r6.getNetworkCountryIso();
        if (r11 == null) goto L20;
        Locale r12 = Locale.ENGLISH;
        Intrinsics.checkNotNullExpressionValue(r12, "ENGLISH");
        String r13 = r11.toLowerCase(r12);
        Intrinsics.checkNotNullExpressionValue(r13, "(this as java.lang.String).toLowerCase(locale)");
    L22:
        if (r4 == true) goto L24;
        int[] r14 = a(r6.getSimOperator());
        int r15 = r14[0];
        int r16 = r14[1];
    L26:
        if (r15 != (-1)) goto L29;
        if (r16 != (-1)) goto L29;
        String r17 = null;
    L30:
        if (r17 == null) goto L33;
        r0.put("s-ho", r17);
    L33:
        if (r9 != (-1)) goto L36;
        if (r10 != (-1)) goto L36;
    L37:
        if (r7 == null) goto L40;
        r0.put("s-co", r7);
    L40:
        if (r13 == null) goto L43;
        r0.put("s-iso", r13);
    L43:
        r0.put("s-cn", u3.a.a(r1));
        return r0;
    L36:
        StringBuilder r18 = new StringBuilder();
        r18.append(r9);
        r18.append('_');
        r18.append(r10);
        r7 = r18.toString();
    L29:
        StringBuilder r19 = new StringBuilder();
        r19.append(r15);
        r19.append('_');
        r19.append(r16);
        r17 = r19.toString();
        goto L30
    L24:
        r16 = -1;
        r15 = -1;
        goto L26
    L20:
        r13 = null;
        goto L22
    L21:
        r13 = null;
        r10 = -1;
        r9 = -1;
        goto L22
    L46:
        throw new NullPointerException("null cannot be cast to non-null type android.telephony.TelephonyManager");
    L12:
        r4 = false;
        goto L13
    L8:
        r3 = false;
        goto L10
    }

    public final int[] a(String r6) {
        int[] r0 = {-1, -1};
        if (r6 != null) goto L5;
    L9:
        return r0;
    L5:
        if (Intrinsics.c("", r6) == true) goto L9;
        String r3 = r6.substring(0, 3);     // Catch: Throwable -> L10
        Intrinsics.checkNotNullExpressionValue(r3, "(this as java.lang.Strin…ing(startIndex, endIndex)");     // Catch: Throwable -> L10
        int r4 = Integer.parseInt(r3);     // Catch: Throwable -> L10
        String r7 = r6.substring(3);     // Catch: Throwable -> L10
        Intrinsics.checkNotNullExpressionValue(r7, "(this as java.lang.String).substring(startIndex)");     // Catch: Throwable -> L10
        int r8 = Integer.parseInt(r7);     // Catch: Throwable -> L10
        r0[0] = r4;     // Catch: Throwable -> L10
        r0[1] = r8;     // Catch: Throwable -> L10
        goto L9
    }

    public final boolean b() {
        if (vc.q() == true) goto L5;
        return false;
    L5:
        boolean r0 = cb.a(vc.d(), "android.permission.READ_PHONE_STATE");
        boolean r2 = cb.a(vc.d(), "android.permission.ACCESS_FINE_LOCATION");
        int r3 = Build.VERSION.SDK_INT;
        if (r3 != 29) goto L11;
        if (r2 == true) goto L9;
        Intrinsics.checkNotNullExpressionValue("i2", "TAG");
    L9:
        return r2;
    L11:
        if (r3 < 30) goto L19;
        if (r2 == false) goto L14;
        if (r0 == false) goto L14;
    L15:
        if (r2 == false) goto L27;
        if (r0 == false) goto L28;
        return true;
    L28:
        return false;
    L27:
        return false;
    L14:
        Intrinsics.checkNotNullExpressionValue("i2", "TAG");
        goto L15
    L19:
        boolean r1 = cb.a(vc.d(), "android.permission.ACCESS_COARSE_LOCATION");
        if (r1 == true) goto L23;
        if (r2 == true) goto L23;
        Intrinsics.checkNotNullExpressionValue("i2", "TAG");
    L23:
        if (r1 == true) goto L25;
        if (r2 == true) goto L25;
        return false;
    L25:
        return true;
    }

    @SuppressLint({"NewApi"})
    public final boolean c() {
        if (Build.VERSION.SDK_INT < 28) goto L17;
        Context r0 = vc.d();
        LocationManager r2 = null;
        if (r0 != null) goto L7;
        Object r1 = null;
    L9:
        if ((r1 instanceof LocationManager) == false) goto L11;
        r2 = (LocationManager) r1;
    L11:
        if (r2 != null) goto L13;
    L15:
        return false;
    L13:
        if (com.applovin.impl.sdk.x1.a(r2) == false) goto L15;
        return true;
    L7:
        r1 = r0.getSystemService("location");
        goto L9
    L17:
        return true;
    }
}
