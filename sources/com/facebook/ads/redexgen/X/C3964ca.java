package com.facebook.ads.redexgen.X;

import android.view.View;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ca, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3964ca<ModelType, StateType> {
    public static byte[] A06;
    public static String[] A07;
    public static final C3964ca A08 = null;
    public boolean A00;
    public final C3964ca A01;
    public final ModelType A02;
    public final StateType A03;
    public final String A04;
    public final List<InterfaceC3967cd<ModelType, StateType>> A05;

    public static String A01(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A06, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 113);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A02() {
        A06 = new byte[]{66, 85, 81, 99, 92, 91, 85, 90, 96, 48, 77, 96, 77, 12, 95, 84, 91, 97, 88, 80, 12, 90, 91, 96, 12, 79, 91, 90, 96, 77, 85, 90, 12, 77, 12, 98, 85, 81, 99, 12, 77, 95, 12, 89, 91, 80, 81, 88, 0, 8, 11, 15, 20};
    }

    static {
        A07 = new String[]{"K3IBH5IY5D9A1s0otTNJJ1EDvo1qLs", "HR7iyfZ1MOS5huP42RSdRpCkeBunQMOf", "", "bEqFTGguyIKgMYqaAFudqvCpFKGvMgpm", "3wGEEC73gwsSkVWXWqLxZk", "wIAJ3aMEmj6qTKsV0aDgjtipvoJzkW0C", "SCvpsyQDnQo4JnEbtI83SB", "GSqpB1BwT3x"};
        A02();
        A08 = new C3964ca(null, null, A01(48, 5, 42), Collections.emptyList(), A08);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ca != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.cb != com.instagram.common.viewpoint.core.ViewpointData$Builder<ModelType, StateType> */
    public C3964ca(C3965cb<ModelType, StateType> r7) {
        Object r1 = C3965cb.A01(r7);
        Object r2 = C3965cb.A02(r7);
        String r3 = C3965cb.A03(r7);
        if (C3965cb.A04(r7) != null) goto L7;
        List r4 = Collections.emptyList();
    L5:
        this(r1, r2, r3, r4, C3965cb.A00(r7));
        return;
    L7:
        r4 = C3965cb.A04(r7);
        goto L5
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ca != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    public C3964ca(ModelType r4, StateType r5, String r6, List<InterfaceC3967cd<ModelType, StateType>> r7, C3964ca r8) {
        if ((r4 instanceof View) == true) goto L7;
        this.A02 = r4;
        this.A03 = r5;
        this.A04 = r6;
        this.A01 = r8;
        this.A00 = false;
        this.A05 = r7;
        return;
    L7:
        throw new IllegalArgumentException(A01(0, 48, 123));
    }

    public static <ModelType, StateType> C3965cb<ModelType, StateType> A00(ModelType model, StateType state, String r3) {
        return new C3965cb(model, state, r3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ca != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.cd != com.instagram.common.viewpoint.core.ViewpointAction<ModelType, StateType> */
    public final void A03(InterfaceC3954cP r5) {
        Iterator<InterfaceC3967cd<ModelType, StateType>> r1 = this.A05.iterator();
    L4:
        if (r1.hasNext() == false) goto L6;
        r1.next().A5c(this, r5);
        goto L4
    L6:
        EnumC3955cQ r3 = r5.A8J(this);
        String[] r2 = A07;
        String r4 = r2[1];
        String r6 = r2[3];
        if (r4.charAt(23) == r6.charAt(23)) goto L13;
        String[] r7 = A07;
        r7[7] = "xMDdEaQw2xH";
        r7[2] = "";
        if (r3 != EnumC3955cQ.A02) goto L15;
        this.A00 = true;
        return;
    L15:
        return;
    L13:
        throw new RuntimeException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.ca != com.instagram.common.viewpoint.core.ViewpointData<ModelType, StateType> */
    public final boolean A04() {
        return this.A00;
    }
}
