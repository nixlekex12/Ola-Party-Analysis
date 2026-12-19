package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.NativeAdBase;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class ZA implements InterfaceC29791y {
    public static byte[] A03;
    public C30695m A00;
    public C3780Yn A01;
    public final NativeAdBase.MediaCacheFlag A02;

    static {
        A03();
    }

    public static String A02(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 87);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A03 = new byte[]{59, 52, 33, 60, 35, 48, 100, 127, 122, 127, 126, 102, 127};
    }

    public ZA(C30695m r1, C3780Yn r2, NativeAdBase.MediaCacheFlag r3) {
        this.A00 = r1;
        this.A01 = r2;
        this.A02 = r3;
    }

    public static /* synthetic */ C30695m A00(ZA r0) {
        return r0.A00;
    }

    public static /* synthetic */ C3780Yn A01(ZA r0) {
        return r0.A01;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29791y
    public final void ABR(C3386Jb r2) {
        KK.A00(new ZD(this, r2));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29791y
    public final void ACP(List<C3898bK> r14) {
        C30856c manager = new C30856c(this.A01);
        String firstRequestId = A02(6, 7, 70);
        Iterator<C3898bK> r6 = r14.iterator();
    L4:
        if (r6.hasNext() == false) goto L19;
        C3898bK r2 = r6.next();
        if (A02(6, 7, 70).equals(firstRequestId) == false) goto L9;
        firstRequestId = r2.A0G();
    L9:
        if (this.A02.equals(NativeAdBase.MediaCacheFlag.ALL) == false) goto L4;
        if (r2.A0E().A0G() == null) goto L14;
        manager.A0b(new C30836a(r2.A0E().A0G().getUrl(), r2.A0E().A0G().getHeight(), r2.A0E().A0G().getWidth(), r2.A0G(), A02(0, 6, 2)));
    L14:
        if (r2.A0E().A0F() == null) goto L17;
        manager.A0b(new C30836a(r2.A0E().A0F().getUrl(), r2.A0E().A0F().getHeight(), r2.A0E().A0F().getWidth(), r2.A0G(), A02(0, 6, 2)));
    L17:
        if (TextUtils.isEmpty(r2.A0E().A0d()) == true) goto L4;
        manager.A0a(new C6Y(r2.A0E().A0d(), r2.A0G(), A02(0, 6, 2), r2.A0E().A0A()));
        goto L4
    L19:
        manager.A0W(new ZB(this, r14), new C6V(firstRequestId, A02(0, 6, 2)));
    }
}
