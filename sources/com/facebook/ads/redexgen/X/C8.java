package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.util.Arrays;
import okio.Segment;

/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class C8 extends AbstractC3756Xp<C5, AbstractC3217Br, C3301Fp> implements WL {
    public static byte[] A01;
    public final String A00;

    static {
        A0J();
    }

    public static String A0I(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A01, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 67);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A0J() {
        A01 = new byte[]{-68, -43, -52, -33, -41, -52, -54, -37, -52, -53, -121, -53, -52, -54, -42, -53, -52, -121, -52, -39, -39, -42, -39};
    }

    public abstract InterfaceC3300Fo A0b(byte[] r1, int r2, boolean r3) throws C3301Fp;

    public C8(String r3) {
        super(new C5[2], new AbstractC3217Br[2]);
        this.A00 = r3;
        A0Y(Segment.SHARE_MINIMUM);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.facebook.ads.redexgen.X.6Q] */
    private final C6Q A0E() {
        return new C6Q(this);
    }

    private final C3301Fp A0F(C5 r8, AbstractC3217Br r9, boolean r10) {
        ByteBuffer inputData = r8.A01;     // Catch: C3301Fp -> L4
        InterfaceC3300Fo r4 = A0b(inputData.array(), inputData.limit(), r10);     // Catch: C3301Fp -> L4
        r9.A09(r8.A00, r4, r8.A00);     // Catch: C3301Fp -> L4
        r9.A01(Integer.MIN_VALUE);     // Catch: C3301Fp -> L4
        return null;
    L4:
        e = move-exception;
        return e;
    }

    private final C3301Fp A0G(Throwable r4) {
        return new C3301Fp(A0I(0, 23, 36), r4);
    }

    private final C5 A0H() {
        return new C5();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3756Xp
    public final /* bridge */ /* synthetic */ C3758Xr A0T() {
        return A0H();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3756Xp
    public final /* bridge */ /* synthetic */ AbstractC3757Xq A0V() {
        return A0E();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3756Xp
    public final /* bridge */ /* synthetic */ C3301Fp A0W(C3758Xr r2, AbstractC3757Xq r3, boolean r4) {
        return A0F((C5) r2, (AbstractC3217Br) r3, r4);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3756Xp
    public final /* bridge */ /* synthetic */ Exception A0X(Throwable r2) {
        return A0G(r2);
    }

    public final void A0c(AbstractC3217Br r1) {
        super.A0a(r1);
    }

    @Override // com.facebook.ads.redexgen.X.WL
    public final void AGB(long r1) {
    }
}
