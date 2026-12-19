package com.facebook.ads.redexgen.X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Message;
import com.facebook.ads.internal.util.common.FbValidationUtils;
import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.2A, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C2A {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 18);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A00 = new byte[]{-120, -101, -108, -118, -110, -117, -91, -117, -98, -102, -104, -121, -103, -91, -111, -117, -97, -53, -52, -54, -41, -53, -67, -54, -50, -63, -69, -67, -41, -67, -48, -52, -54, -71, -53, -121, -120, -122, -109, -121, 121, -122, -118, 125, 119, 121, -109, -121, 120, 127, -109, -118, 121, -122, -121, 125, -125, -126, -124, -112, -114, 79, -121, -126, -124, -122, -125, -112, -112, -116, 79, -126, -123, -108, 79, -118, -113, -107, -122, -109, -113, -126, -115, 79, -118, -111, -124, 79, 98, -106, -123, -118, -122, -113, -124, -122, 111, -122, -107, -104, -112, -109, -116, 115, -122, -114, -112, -107, -122, 116, -122, -109, -105, -118, -124, -122, -89, -77, -79, 114, -86, -91, -89, -87, -90, -77, -77, -81, 114, -81, -91, -72, -91, -78, -91};
    }

    public static void A02(C3779Ym r5, Message r6) {
        Bundle r4 = r6.getData().getBundle(A00(0, 17, 52));
        if (r4 == null) goto L6;
        AbstractC31258b.A05(r5, r4.getString(A00(35, 23, 34)), r4.getString(A00(17, 18, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY)));
        return;
    }

    public static boolean A03(Context r3, String r4) {
        if (A00(116, 19, 50).equals(r4) == true) goto L6;
        return false;
    L6:
        PackageManager r2 = r3.getPackageManager();
        if (r2 != null) goto L12;
        return false;
    L12:
        boolean validationPassed = FbValidationUtils.isFbSigningCertificateValid(FbValidationUtils.getSigningCertificate(r2.getPackageInfo(r4, 64)));     // Catch: PackageManager.NameNotFoundException -> L11
        return validationPassed;
    L15:
        return false;
    }

    public static boolean A04(C3779Ym r6, boolean r7, ServiceConnection r8) {
        if (r6.A04().A8z() == false) goto L6;
        if (r7 == false) goto L6;
    L7:
        boolean validationPassed = true;
    L8:
        if (validationPassed == false) goto L12;
        boolean validationPassed2 = r6.bindService(new Intent().setComponent(new ComponentName(AbstractC3371Ik.A04(r7), A00(58, 58, 15))), r8, 1);
        return validationPassed2;
    L12:
        return false;
    L6:
        if (A03(r6, AbstractC3371Ik.A04(r7)) == true) goto L7;
        validationPassed = false;
        goto L8
    }
}
