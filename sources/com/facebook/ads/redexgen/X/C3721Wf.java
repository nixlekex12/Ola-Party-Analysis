package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.emsg.EventMessage;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3721Wf implements DW {
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    @Override // com.facebook.ads.redexgen.X.DW
    public final Metadata A51(E3 r21) {
        ByteBuffer r0 = r21.A01;
        byte[] r1 = r0.array();
        int r2 = r0.limit();
        C3361Hz r3 = new C3361Hz(r1, r2);
        String r4 = r3.A0Q();
        String r5 = r3.A0Q();
        long r12 = r3.A0M();
        long r10 = IF.A0F(r3.A0M(), 1000000, r12);
        return new Metadata(new Metadata.Entry[]{new EventMessage(r4, r5, IF.A0F(r3.A0M(), 1000, r12), r3.A0M(), Arrays.copyOfRange(r1, r3.A06(), r2), r10)});
    }

    public C3721Wf() {
    }
}
