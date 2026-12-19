package com.facebook.ads.redexgen.X;

import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FG extends AbstractC3864am {
    public static byte[] A00;
    public static String[] A01;

    public static String A01(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A00, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r2 = A01;
        if (r2[7].charAt(30) != r2[6].charAt(30)) goto L6;
        String[] r9 = A01;
        r9[1] = "Dg0tZg7IxBj4D2AEunqK4FRxjbaI0pzK";
        r9[4] = "5sVR5Q40j80Tm4EH72ZLdFDAQDj0jOHn";
        if (r7 >= r8) goto L11;
        r3[r7] = (byte) ((r3[r7] - r6) - 112);
        r7 = r7 + 1;
        goto L3
    L11:
        return new String(r3);
    L6:
        throw new RuntimeException();
    }

    public static void A02() {
        A00 = new byte[]{-11, -13, 0, -78, 1, 0, -2, 11, -78, 5, -9, 6, -78, 1, 0, -78, 4, -9, 9, -13, 4, -10, -9, -10, -78, 8, -5, -10, -9, 1, -78, -13, -10, 5, -15, -14, -93, -28, -25, -28, -13, -9, -24, -11, -93, -11, -24, -28, -25, -4, -93, -9, -14, -93, -10, -24, -9, -93, -11, -24, -6, -28, -11, -25, -93, -14, -15};
    }

    static {
        A01 = new String[]{"QPajxPBXawZguZvIACdyFqOYUKJhGG1P", "5fhxQ1wmDDZwcYW6vVZtBFGAbpCppeaF", "0C8PIOmzvjBgpmOh8JUWA", "4kKOVZ4CcWBKVljagfvAN2XyBryastSO", "Oy7EzKzQwTS7e9udIDBq4FtqglrDvqBF", "BZaaKRqUw", "6zOS7wuF6dlGz7u6SsHniaRnv53e8kon", "jwUp8OtoUlvjJY1bP74aKb8UsU7a0Ko9"};
        A02();
    }

    public FG(C3780Yn r1, C29751u r2) {
        super(r1, r2);
    }

    private C3856ae A00(Runnable r2) {
        return new C3856ae(this, r2);
    }

    public static /* synthetic */ void A03(FG r0) {
        r0.A0I();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3864am
    public final void A0M() {
        AbstractC3887b9 r2 = (AbstractC3887b9) this.A01;
        r2.A00(this.A07.A00);
        r2.A01(this.A07.A01);
        r2.A0I();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3864am
    public final void A0O(InterfaceC29440p r12, C8S r13, C8Q r14, C29761v r15) {
        FY r4 = (FY) r12;
        C3857af r3 = new C3857af(this, r15, r4);
        if (C3369Ih.A27(this.A0B) == false) goto L5;
        A0F().postDelayed(r3, r13.A05().A05());
    L5:
        C3780Yn r5 = this.A0B;
        C3856ae r6 = A00(r3);
        boolean r8 = this.A07.A06;
        String r9 = this.A07.A04;
        C29751u r7 = this.A07;
        String[] r2 = A01;
        if (r2[3].charAt(31) == r2[0].charAt(31)) goto L10;
        String[] r10 = A01;
        r10[3] = "qv162d7nxdmOCgZ5HSNnY6lM4lD0tO4m";
        r10[0] = "JwvltbAvbK0MQjlZGmmyrgC4vpl52SAH";
        r4.A0J(r5, r6, r15, r8, r9, r7.A05);
        return;
    L10:
        throw new RuntimeException();
    }

    public final void A0X(RewardData r4) {
        if (this.A01 == null) goto L11;
        if (this.A01.A7e() != AdPlacementType.REWARDED_VIDEO) goto L9;
        AbstractC3887b9 rewardedVideoAdapter = (AbstractC3887b9) this.A01;
        rewardedVideoAdapter.A02(r4);
        return;
    L9:
        throw new IllegalStateException(A01(0, 34, 34));
    L11:
        throw new IllegalStateException(A01(34, 33, 19));
    }
}
