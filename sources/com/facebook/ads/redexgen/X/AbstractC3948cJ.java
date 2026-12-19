package com.facebook.ads.redexgen.X;

import android.graphics.Point;
import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC3948cJ {
    public static String[] A00;
    public static final Point A01 = null;

    static {
        A00 = new String[]{"TtNs1UbtruECXot", "tpaue", "s90Sw2xfipZOkULUf4YVkqTv1ri2JEFZ", "UW9U9pyLqubavRm8Co8t1ARkgbl4JN3Q", "Ubll", "jCd34Nuc8OSCD22", "PumDfveAcRoz4mAMU1oiRh2I021HXL7u", "7XnL499JY0auPeNFsvc8kwtFVWOKtFwM"};
        A01 = new Point();
    }

    public static boolean A00(View r5, Rect r6, Rect r7, Rect r8) {
        if (r5.isShown() == true) goto L6;
        r6.setEmpty();
        r7.setEmpty();
        return false;
    L6:
        Point r1 = A01;
        if (r5.getGlobalVisibleRect(r6, r1) == true) goto L11;
        r7.setEmpty();
        r6.setEmpty();
        return false;
    L11:
        if (r6.intersect(r8) == true) goto L18;
        r7.setEmpty();
        r6.setEmpty();
        if (A00[6].charAt(7) != 'A') goto L15;
        String[] r2 = A00;
        r2[2] = "uPGJEhgdW6Zw1Sj0lSecSmwhOYLW8VRR";
        r2[7] = "8DkF2pCK7gEKj1aPHzeGQpXB8g2QomLh";
        return false;
    L15:
        throw new RuntimeException();
    L18:
        r7.set(r1.x, r1.y, r1.x + r5.getWidth(), r1.y + r5.getHeight());
        return true;
    }
}
