package com.facebook.ads.internal.exoplayer2.thirdparty.metadata.scte35;

import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.ads.redexgen.X.C3258Ds;
import com.facebook.ads.redexgen.X.C3361Hz;
import com.facebook.ads.redexgen.X.Du;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class SpliceScheduleCommand extends SpliceCommand {
    public static String[] A01;
    public static final Parcelable.Creator<SpliceScheduleCommand> CREATOR = null;
    public final List<Du> A00;

    static {
        A01 = new String[]{"Fj6tNBtCDQorDDRB8rlCvgh5U", "WjsrXIvjaXWJfVS9HJUoXReCigN3AWnH", "EnjdgAbhPgmDFJfoxAQx5MWPhLMNNNIQ", "m4AtDB", "J2M0MPXR2FsyD2LPqM1vNy6AoDt0wrI3", "lfCbsFO83L7ZnWbz1OnU0Rcd2vRxCyg4", "h3dCOXap4xB1CremU2yC3olUNZ9qCbAx", "fKjKK3msf6IhHOCX9UCClQcPumZ86rhc"};
        CREATOR = new C3258Ds();
    }

    public SpliceScheduleCommand(Parcel r5) {
        int r3 = r5.readInt();
        ArrayList r2 = new ArrayList(r3);
        int r1 = 0;
    L3:
        if (r1 >= r3) goto L5;
        r2.add(Du.A01(r5));
        r1 = r1 + 1;
        goto L3
    L5:
        this.A00 = Collections.unmodifiableList(r2);
    }

    public /* synthetic */ SpliceScheduleCommand(Parcel r1, C3258Ds r2) {
        this(r1);
    }

    public SpliceScheduleCommand(List<Du> r2) {
        this.A00 = Collections.unmodifiableList(r2);
    }

    public static SpliceScheduleCommand A00(C3361Hz r7) {
        int r6 = r7.A0E();
        ArrayList r5 = new ArrayList(r6);
        int r4 = 0;
    L3:
        if (r4 >= r6) goto L10;
        Du r3 = Du.A03(r7);
        if (A01[7].charAt(26) != 'Z') goto L7;
        String[] r2 = A01;
        r2[0] = "3NZ1BzqsnCFq7n6LzneX7k935";
        r2[3] = "BEQGGH";
        r5.add(r3);
        r4 = r4 + 1;
        goto L3
    L7:
        throw new RuntimeException();
    L10:
        return new SpliceScheduleCommand(r5);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel r4, int r5) {
        int r2 = this.A00.size();
        r4.writeInt(r2);
        int i = 0;
    L3:
        if (i >= r2) goto L5;
        Du.A05(this.A00.get(i), r4);
        i = i + 1;
        goto L3
    }
}
