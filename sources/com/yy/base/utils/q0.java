package com.yy.base.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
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
import androidx.annotation.Nullable;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"MissingPermission"})
public class q0 {
    @Nullable
    public static h1 a(Context r6) {
        int r0 = 0;
        TelephonyManager r7 = (TelephonyManager) r6.getSystemService("phone");     // Catch: Exception -> L29
        if (r7 != null) goto L7;
        return null;
    L7:
        List<CellInfo> r8 = r7.getAllCellInfo();     // Catch: Exception -> L29
        if (r8 == null) goto L28;
        Iterator<CellInfo> r9 = r8.iterator();     // Catch: Exception -> L29
        int r1 = 0;
        int r2 = 0;
        int r3 = 0;
    L37:
        if (r9.hasNext() == false) goto L32;
        CellInfo r4 = r9.next();     // Catch: Exception -> L26
        if ((r4 instanceof CellInfoGsm) == true) goto L15;
        if ((r4 instanceof CellInfoCdma) == true) goto L18;
        if ((r4 instanceof CellInfoLte) == true) goto L21;
        if ((r4 instanceof CellInfoWcdma) == false) goto L37;
        CellSignalStrengthWcdma r5 = ((CellInfoWcdma) r4).getCellSignalStrength();     // Catch: Exception -> L26
        r1 = r5.getDbm();     // Catch: Exception -> L26
        r2 = r5.getLevel();     // Catch: Exception -> L26
        r3 = r5.getAsuLevel();     // Catch: Exception -> L26
        goto L37
    L21:
        CellSignalStrengthLte r10 = ((CellInfoLte) r4).getCellSignalStrength();     // Catch: Exception -> L26
        r1 = r10.getDbm();     // Catch: Exception -> L26
        r2 = r10.getLevel();     // Catch: Exception -> L26
        r3 = r10.getAsuLevel();     // Catch: Exception -> L26
        goto L37
    L18:
        CellSignalStrengthCdma r11 = ((CellInfoCdma) r4).getCellSignalStrength();     // Catch: Exception -> L26
        r1 = r11.getDbm();     // Catch: Exception -> L26
        r2 = r11.getLevel();     // Catch: Exception -> L26
        r3 = r11.getAsuLevel();     // Catch: Exception -> L26
        goto L37
    L15:
        CellSignalStrengthGsm r12 = ((CellInfoGsm) r4).getCellSignalStrength();     // Catch: Exception -> L26
        r1 = r12.getDbm();     // Catch: Exception -> L26
        r2 = r12.getLevel();     // Catch: Exception -> L26
        r3 = r12.getAsuLevel();     // Catch: Exception -> L26
    L32:
        r0 = r1;
    L34:
        return new h1(r0, r2, r3);
    L26:
        e = e;
    L31:
        com.yy.base.a.c("NetworkUtils", "signal info:" + e.toString(), new Object[0]);
        goto L32
    L28:
        r2 = 0;
        r3 = 0;
    L29:
        e = e;
        r1 = 0;
        r2 = 0;
        r3 = 0;
        goto L31
    }

    @SuppressLint({"MissingPermission"})
    public static int b(Context r1) {
        WifiManager r2 = (WifiManager) r1.getApplicationContext().getSystemService("wifi");     // Catch: Exception -> L8
        if (r2 == null) goto L6;
        return r2.getConnectionInfo().getRssi();
    L6:
        return 0;
    L11:
        return 0;
    }

    public static String c(Context r2) {
        ConnectivityManager r0 = (ConnectivityManager) r2.getSystemService("connectivity");
        if (r0 == null) goto L10;
        NetworkInfo r1 = r0.getNetworkInfo(1);
        if (r1 == null) goto L10;
        if (r1.isConnectedOrConnecting() == false) goto L10;
        return "WIFI";
    L10:
        TelephonyManager r3 = (TelephonyManager) r2.getSystemService("phone");
        if (r3 != null) goto L13;
        return "Other";
    L13:
        int r4 = r3.getNetworkType();
        if (r4 == 20) goto L23;
        switch(r4) {
            case 1: goto L21;
            case 2: goto L21;
            case 3: goto L19;
            case 4: goto L21;
            case 5: goto L19;
            case 6: goto L19;
            case 7: goto L21;
            case 8: goto L19;
            case 9: goto L19;
            case 10: goto L19;
            case 11: goto L21;
            case 12: goto L19;
            case 13: goto L17;
            case 14: goto L19;
            case 15: goto L19;
            default: goto L16;
        };
    L16:
        return "Other";
    L17:
        return "4G";
    L19:
        return "3G";
    L21:
        return "2G";
    L23:
        return "5G";
    }
}
