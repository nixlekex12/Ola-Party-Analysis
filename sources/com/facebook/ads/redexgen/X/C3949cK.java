package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0005H\u0007R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/instagram/common/viewpoint/core/ViewpointViewNode$Companion;", "", "()V", "viewToNodeMap", "Ljava/util/WeakHashMap;", "Landroid/view/View;", "Lcom/instagram/common/viewpoint/core/ViewpointViewNode;", "forView", "view", "fbandroid.java.com.instagram.common.viewpoint.core.core_an"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class C3949cK {
    public static byte[] A00;
    public static String[] A01;

    public /* synthetic */ C3949cK(AbstractC3935bv r1) {
        this();
    }

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A01;
        String r1 = r2[1];
        String r0 = r2[7];
        if (r1.length() == r0.length()) goto L11;
        String[] r9 = A01;
        r9[1] = "kKLBr";
        r9[7] = "W5yuMnVpFJPnLtYkAS";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 31);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        byte[] r3 = {126, 97, 109, 127};
        if (A01[5].charAt(10) != 'G') goto L5;
        A01[5] = "dvHL5pgrLAG1IBapnMOcCgSK2VIAPJci";
        A00 = r3;
        return;
    L5:
        throw new RuntimeException();
    }

    static {
        A01 = new String[]{"tM", "OPSTz", "nSVgoUnJhqchgKDvzZkuQEe6gXNDXiJa", "w6a8CUhjr9W4mo91m011A7MFgCBLOqFf", "py3rfD", "ih7XR3ofyKGNBaShrQXGXw0JFIFEgb8N", "DEOWgwil5msK", "goT19SPCP2Wcb2IATE"};
        A01();
    }

    public C3949cK() {
    }

    @JvmStatic
    public final H3 A02(View r5) {
        C3934bu.A07(r5, A00(0, 4, 23));
        WeakHashMap r1 = H3.A02();
        Object answer$iv = r1.get(r5);
        if (answer$iv != null) goto L5;
        answer$iv = new H3(r5, null);
        r1.put(r5, answer$iv);
    L5:
        H3 r3 = (H3) answer$iv;
        String[] r2 = A01;
        String r4 = r2[3];
        String r6 = r2[2];
        if (r4.charAt(5) != r6.charAt(5)) goto L8;
        A01[5] = "mMgRmd5SAQGSrLsKZhD49KGbIqxV0XUN";
        return r3;
    L8:
        throw new RuntimeException();
    }
}
