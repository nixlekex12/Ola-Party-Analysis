package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.Metadata;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class Bx {
    public static String[] A01;
    public final C3361Hz A00;

    static {
        A01 = new String[]{"jIa5nEsghJXI3YtRygMiM4nRYP", "Ly9ufvl5ownJqyYsGEEXhuulkxQO72eL", "sMPtg", "IfecpjktAKGmFhJKDBvdKsFSs", "x3OFnvvirXrPXrYRolaRsAtReKUP", "t7Io5cjMF1OaMgplIhuUmJuHh", "FmC7xp59Mv4zEWANQ3dHM2IzVgPFt2kt", "Z77KJEO3n3QLGnllHMFWIwXSkpKCnreC"};
    }

    public Bx() {
        this.A00 = new C3361Hz(10);
    }

    public final Metadata A00(InterfaceC3219Bt r9, InterfaceC3251Di r10) throws IOException, InterruptedException {
        int tagLength = 0;
        Metadata r7 = null;
    L18:
        r9.ADv(this.A00.A00, 0, 10);     // Catch: EOFException -> L17
        this.A00.A0Y(0);
        int r1 = this.A00.A0G();
        int peekedId3Bytes = C3719Wd.A03;
        if (r1 != peekedId3Bytes) goto L6;
        this.A00.A0Z(3);
        int r3 = this.A00.A0D();
        int framesLength = r3 + 10;
        if (r7 != null) goto L14;
        byte[] r2 = new byte[framesLength];
        System.arraycopy(this.A00.A00, 0, r2, 0, 10);
        r9.ADv(r2, 10, r3);
        r7 = new C3719Wd(r10).A0O(r2, framesLength);
    L13:
        tagLength = tagLength + framesLength;
        goto L18
    L14:
        r9.A3W(r3);
    L6:
        r9.AFM();
        r9.A3W(tagLength);
        if (A01[1].charAt(2) != '9') goto L9;
        A01[6] = "WrSJC1Ub8dr1CYR3Oq5fRcEdvzu2UCyy";
        return r7;
    L9:
        throw new RuntimeException();
    }
}
