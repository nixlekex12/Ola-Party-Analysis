package com.hiyo.netquality.diagno.model.resource.wifimobile;

import android.annotation.SuppressLint;
import android.content.Context;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import com.hiyo.grace.e0;
import com.hiyo.grace.v0;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"MissingPermission"})
public class a {
    public static int a(int r1) {
        return e0.a.a(r1);
    }

    public static boolean b(Context r1) {
        return e0.a.e(r1);
    }

    public static String c(int r3) {
        if (r3 <= 4) goto L6;
        r3 = 4;
    L6:
        if (r3 != 0) goto L8;
        return "No Signal";
    L8:
        if (r3 != 1) goto L10;
        return "weak";
    L10:
        if (r3 != 2) goto L12;
        return "normal";
    L12:
        if (r3 == 3) goto L16;
        if (r3 != 4) goto L24;
        return "Excellent";
    L24:
        return "No Signal";
    L16:
        return "Good";
    }

    public static String d() {
        return e0.a.g();
    }

    public static void e(Context r5, NetBean r6) {
        int r0 = 0;
        TelephonyManager r7 = (TelephonyManager) r5.getSystemService("phone");     // Catch: Exception -> L29
        if (r7 != null) goto L6;
        return;
    L6:
        List<CellInfo> r8 = r7.getAllCellInfo();     // Catch: Exception -> L29
        if (r8 == null) goto L25;
        Iterator<CellInfo> r9 = r8.iterator();     // Catch: Exception -> L29
        int r1 = 0;
        int r2 = 0;
    L32:
        if (r9.hasNext() == false) goto L26;
        CellInfo r3 = r9.next();     // Catch: Exception -> L28
        if ((r3 instanceof CellInfoGsm) == true) goto L14;
        if ((r3 instanceof CellInfoCdma) == true) goto L17;
        if ((r3 instanceof CellInfoLte) == true) goto L20;
        if ((r3 instanceof CellInfoWcdma) == false) goto L32;
        CellSignalStrengthWcdma r4 = ((CellInfoWcdma) r3).getCellSignalStrength();     // Catch: Exception -> L28
        r0 = r4.getDbm();     // Catch: Exception -> L28
        r1 = r4.getLevel();     // Catch: Exception -> L28
        r2 = r4.getAsuLevel();     // Catch: Exception -> L28
        goto L32
    L20:
        CellSignalStrengthLte r10 = ((CellInfoLte) r3).getCellSignalStrength();     // Catch: Exception -> L28
        r0 = r10.getDbm();     // Catch: Exception -> L28
        r1 = r10.getLevel();     // Catch: Exception -> L28
        r2 = r10.getAsuLevel();     // Catch: Exception -> L28
        goto L32
    L17:
        CellSignalStrengthCdma r11 = ((CellInfoCdma) r3).getCellSignalStrength();     // Catch: Exception -> L28
        r0 = r11.getDbm();     // Catch: Exception -> L28
        r1 = r11.getLevel();     // Catch: Exception -> L28
        r2 = r11.getAsuLevel();     // Catch: Exception -> L28
        goto L32
    L14:
        CellSignalStrengthGsm r12 = ((CellInfoGsm) r3).getCellSignalStrength();     // Catch: Exception -> L28
        r0 = r12.getDbm();     // Catch: Exception -> L28
        r1 = r12.getLevel();     // Catch: Exception -> L28
        r2 = r12.getAsuLevel();     // Catch: Exception -> L28
    L26:
        r6.setMobAsu(r2);
        r6.setMobDbm(r0);
        r6.setMobLevel(r1);
        return;
    L25:
        r1 = 0;
        r2 = 0;
        goto L26
    }

    @SuppressLint({"MissingPermission"})
    public static int f(Context r1) {
        return e0.a.k(r1);
    }

    public static int g(Context r1) {
        return v0.a.b(r1);
    }
}
