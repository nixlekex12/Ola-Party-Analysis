package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ab, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public interface InterfaceC3175Ab {
    public static final ByteBuffer A00 = null;

    boolean A4Q(int r1, int r2, int r3) throws C3174Aa;

    ByteBuffer A7W();

    int A7X();

    int A7Y();

    int A7Z();

    boolean A8w();

    boolean A91();

    void AEE();

    void AEF(ByteBuffer r1);

    void flush();

    void reset();

    static {
        A00 = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());
    }
}
