package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    @NotNull
    public final fa a;

    @Nullable
    public InMobiAdRequestStatus b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[g4.values().length];
            r0[0] = 1;
            r0[7] = 2;
            r0[27] = 3;
            r0[23] = 4;
            r0[24] = 5;
            r0[25] = 6;
            r0[26] = 7;
            r0[28] = 8;
            r0[8] = 9;
            a = r0;
        }
    }

    public w(@Nullable v r1, @NotNull fa r2) {
        Intrinsics.checkNotNullParameter(r2, "mResponse");
        this.a = r2;
        if (r2.a() == null) goto L6;
        a();
        return;
    }

    public final void a() {
        ca r0 = this.a.c;
        String r1 = null;
        if (r0 != null) goto L5;
        g4 r2 = null;
    L6:
        if (r2 != null) goto L8;
        int r3 = -1;
    L9:
        switch(r3) {
            case 1: goto L20;
            case 2: goto L14;
            case 3: goto L13;
            case 4: goto L12;
            case 5: goto L12;
            case 6: goto L12;
            case 7: goto L12;
            case 8: goto L12;
            case 9: goto L11;
            default: goto L10;
        };
    L10:
        InMobiAdRequestStatus r4 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
    L21:
        this.b = r4;
        return;
    L11:
        r4 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED);
        goto L21
    L12:
        r4 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.SERVER_ERROR);
        goto L21
    L13:
        r4 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT);
        goto L21
    L14:
        InMobiAdRequestStatus r5 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_INVALID);
        this.b = r5;
        ca r6 = this.a.c;
        if (r6 == null) goto L18;
        r1 = r6.b;
    L18:
        if (r1 == null) goto L23;
        r5.setCustomMessage(r1);
        return;
    L23:
        return;
    L20:
        r4 = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.NETWORK_UNREACHABLE);
        goto L21
    L8:
        r3 = a.a[r2.ordinal()];
        goto L9
    L5:
        r2 = r0.a;
        goto L6
    }
}
