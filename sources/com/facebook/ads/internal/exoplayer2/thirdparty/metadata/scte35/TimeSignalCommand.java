package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C3361Hz;
import com.facebook.ads.redexgen.X.Dv;
import com.facebook.ads.redexgen.X.IB;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class TimeSignalCommand extends SpliceCommand {
    public static String[] A02;
    public static final Parcelable.Creator<TimeSignalCommand> CREATOR = null;
    public final long A00;
    public final long A01;

    static {
        A02 = new String[]{"sG", "SKgiCa5d9ZEELz", "pKJUtOIsmSdeWRhSmfkg", "RYqFvMPt4ygOGY", "4ulFqSy6k9HwIYoxn5tcLFNrNsE", "F6U", "Ool37D46w9DvUWXVHkToeSd93UD8I33w", "iJFoxGzstNUDxHZj"};
        CREATOR = new Dv();
    }

    public TimeSignalCommand(long r1, long r3) {
        this.A01 = r1;
        this.A00 = r3;
    }

    public /* synthetic */ TimeSignalCommand(long r1, long r3, Dv r5) {
        this(r1, r3);
    }

    public static long A00(C3361Hz r9, long r10) {
        long r7 = r9.A0E();
        if ((128 & r7) == 0) goto L10;
        long r5 = (1 & r7) << 32;
        long r3 = r9.A0M();
        String[] r2 = A02;
        if (r2[7].length() == r2[4].length()) goto L9;
        String[] r4 = A02;
        r4[1] = "aue9bKRLYwGt4M";
        r4[3] = "U8dfBAcmUh1N3t";
        return ((r5 | r3) + r10) & 8589934591L;
    L9:
        throw new RuntimeException();
    L10:
        return -9223372036854775807L;
    }

    public static TimeSignalCommand A01(C3361Hz r2, long r3, IB r5) {
        long r4 = A00(r2, r3);
        return new TimeSignalCommand(r4, r5.A07(r4));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r3, int r4) {
        r3.writeLong(this.A01);
        r3.writeLong(this.A00);
    }
}
