package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;

/* JADX INFO: loaded from: assets/audience_network.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J \u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u00038F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \r*\u0004\u0018\u00010\u00030\u00030\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/instagram/common/viewpoint/core/ViewpointViewNode;", "Lcom/meta/analytics/dsp/uinode/DspViewableNode;", "view", "Landroid/view/View;", "(Landroid/view/View;)V", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "getView", "()Landroid/view/View;", "viewRef", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "equals", "", "other", "", "getVisibleRectWithinViewport", "outGlobalVisibleRect", "Landroid/graphics/Rect;", "outGlobalRect", "viewportRect", "hashCode", "", "Companion", "fbandroid.java.com.instagram.common.viewpoint.core.core_an"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class H3 implements InterfaceC3945cG {
    public static byte[] A01;
    public static String[] A02;
    public static final C3949cK A03 = null;
    public static final WeakHashMap<View, H3> A04 = null;
    public final WeakReference<View> A00;

    public /* synthetic */ H3(View r1, AbstractC3935bv r2) {
        this(r1);
    }

    @JvmStatic
    public static final H3 A00(View r1) {
        return A03.A02(r1);
    }

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 88);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A01 = new byte[]{17, 11, 10, 57, 18, 17, 28, 31, 18, 44, 27, 29, 10, 40, 50, 51, 0, 43, 40, 37, 38, 43, 17, 46, 52, 46, 37, 43, 34, 21, 34, 36, 51, 92, 67, 79, 93, 90, 69, 88, 94, 120, 79, 73, 94};
    }

    static {
        A02 = new String[]{"rLc4fYMr", "ixdDwPBhG85i5bbqpGEQKxuiwQlM2VVC", "F3cHIEtQAherQEaTxdWKmXUpP0iQmTxt", "w81i2ltv5bGBgxtzgXDyKUxhIQ2Y8G9g", "EO94kdaAUP6qiZMjy5QkstUi4eMsmPMz", "EcjLg", "Il2UHoQgd", "dt4c7RRazln7nneNUWSp1273AHuNKPtF"};
        A03();
        A03 = new C3949cK(null);
        A04 = new WeakHashMap();
    }

    public H3(View r2) {
        this.A00 = new WeakReference(r2);
    }

    public static final /* synthetic */ WeakHashMap A02() {
        return A04;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC3945cG
    public final boolean A8N(Rect r5, Rect r6, Rect r7) {
        C3934bu.A07(r5, A01(13, 20, 31));
        C3934bu.A07(r6, A01(0, 13, 38));
        C3934bu.A07(r7, A01(33, 12, 114));
        View view = this.A00.get();
        if (view != null) goto L6;
        return false;
    L6:
        boolean r3 = AbstractC3948cJ.A00(view, r5, r6, r7);
        if (A02[7].charAt(20) == 'L') goto L11;
        A02[7] = "jcDjII5YCCAGPdyBiDYMZv2MTl6lSOUa";
        return r3;
    L11:
        throw new RuntimeException();
    }

    public final boolean equals(Object r7) {
        if (r7 != this) goto L6;
        return true;
    L6:
        if (r7 == null) goto L11;
        boolean r3 = C3934bu.A0A(r7.getClass(), getClass());
        if (A02[0].length() == 17) goto L20;
        A02[7] = "M4ONuF9mrsAu6NnJn4s6rmStGwT8wnTJ";
        if (r3 == false) goto L11;
        View r1 = this.A00.get();
        if (r1 != null) goto L16;
        return false;
    L16:
        if (r1 != ((H3) r7).A00.get()) goto L18;
        return true;
    L18:
        return false;
    L20:
        throw new RuntimeException();
    L11:
        return false;
    }

    public final int hashCode() {
        View r0 = this.A00.get();
        if (r0 != null) goto L5;
        return 0;
    L5:
        return r0.hashCode();
    }
}
