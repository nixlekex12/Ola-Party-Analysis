package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.PrivateCommand;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.SpliceInsertCommand;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.SpliceNullCommand;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.SpliceScheduleCommand;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35.TimeSignalCommand;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wa, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3718Wa implements DW {
    public IB A00;
    public final C3360Hy A01;
    public final C3361Hz A02;

    public C3718Wa() {
        this.A02 = new C3361Hz();
        this.A01 = new C3360Hy();
    }

    @Override // com.facebook.ads.redexgen.X.DW
    public final Metadata A51(E3 r9) throws DX {
        if (this.A00 != null) goto L5;
    L6:
        IB r4 = new IB(r9.A00);
        this.A00 = r4;
        r4.A06(r9.A00 - r9.A00);
    L7:
        ByteBuffer buffer = r9.A01;
        byte[] r2 = buffer.array();
        int r1 = buffer.limit();
        this.A02.A0b(r2, r1);
        this.A01.A0C(r2, r1);
        this.A01.A08(39);
        long r3 = (((long) this.A01.A04(1)) << 32) | ((long) this.A01.A04(32));
        this.A01.A08(20);
        int spliceCommandType = this.A01.A04(12);
        int r5 = this.A01.A04(8);
        Metadata.Entry r0 = null;
        this.A02.A0Z(14);
        switch(r5) {
            case 0: goto L18;
            case 4: goto L17;
            case 5: goto L16;
            case 6: goto L15;
            case 255: goto L14;
            default: goto L10;
        };
    L14:
        r0 = PrivateCommand.A00(this.A02, spliceCommandType, r3);
        goto L10
    L15:
        r0 = TimeSignalCommand.A01(this.A02, r3, this.A00);
        goto L10
    L16:
        r0 = SpliceInsertCommand.A00(this.A02, r3, this.A00);
        goto L10
    L17:
        r0 = SpliceScheduleCommand.A00(this.A02);
        goto L10
    L18:
        r0 = new SpliceNullCommand();
    L10:
        if (r0 != null) goto L19;
        return new Metadata(new Metadata.Entry[0]);
    L19:
        return new Metadata(new Metadata.Entry[]{r0});
    L5:
        if (r9.A00 == this.A00.A05()) goto L7;
        goto L6
    }
}
