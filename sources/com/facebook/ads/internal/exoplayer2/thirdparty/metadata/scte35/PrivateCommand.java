package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C3254Do;
import com.facebook.ads.redexgen.X.C3361Hz;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class PrivateCommand extends SpliceCommand {
    public static final Parcelable.Creator<PrivateCommand> CREATOR = null;
    public final long A00;
    public final long A01;
    public final byte[] A02;

    static {
        CREATOR = new C3254Do();
    }

    public PrivateCommand(long r1, byte[] r3, long r4) {
        this.A01 = r4;
        this.A00 = r1;
        this.A02 = r3;
    }

    public PrivateCommand(Parcel r3) {
        this.A01 = r3.readLong();
        this.A00 = r3.readLong();
        byte[] r0 = new byte[r3.readInt()];
        this.A02 = r0;
        r3.readByteArray(r0);
    }

    public /* synthetic */ PrivateCommand(Parcel r1, C3254Do r2) {
        this(r1);
    }

    public static PrivateCommand A00(C3361Hz r5, int r6, long r7) {
        long r2 = r5.A0M();
        byte[] r4 = new byte[r6 - 4];
        r5.A0c(r4, 0, r4.length);
        return new PrivateCommand(r2, r4, r7);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.A01);
        r3.writeLong(this.A00);
        r3.writeInt(this.A02.length);
        r3.writeByteArray(this.A02);
    }
}
