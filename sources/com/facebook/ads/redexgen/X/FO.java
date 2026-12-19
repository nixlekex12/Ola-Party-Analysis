package com.facebook.ads.redexgen.X;

import com.google.android.gms.location.LocationRequest;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class FO extends AbstractC3864am {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A00, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] ^ r4) ^ 52);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A03() {
        A00 = new byte[]{77, 72, 12, 69, 95, 12, 66, 67, 88, 12, 94, 73, 77, 72, 85, 12, 67, 94, 12, 77, 64, 94, 73, 77, 72, 85, 12, 72, 69, 95, 92, 64, 77, 85, 73, 72, 56, 57, 48, 61, 37};
    }

    static {
        A01 = new String[]{"d7tLiGkqyLa7cKOkED7RtvmpIXZH8d0b", "LmA4T64r6T9e", "1EBtOKlPck0twYp3ElEJQmg3d", "uhXcdOUibAChEZNBNQuPqKRIQ2", "Z", "LV0o53GlcsqgEYK9Pr4EwymnJShooL9b", "NLZosIPt4DzrQXhRsvqwWEHVFOTX5bDJ", "MQasnwh7q"};
        A03();
    }

    public FO(C3780Yn r1, C29751u r2) {
        super(r1, r2);
    }

    private Map<String, String> A01(long r6) {
        HashMap r4 = new HashMap();
        String r3 = String.valueOf(System.currentTimeMillis() - r6);
        r4.put(A00(36, 5, LocationRequest.PRIORITY_LOW_POWER), r3);
        return r4;
    }

    public static /* synthetic */ Map A02(FO r0, long r1) {
        return r0.A01(r1);
    }

    public static /* synthetic */ void A04(FO r0, List r1, Map r2) {
        r0.A05(r1, r2);
    }

    private void A05(List<String> trackingUrls, Map<String, String> extraData) {
        if (trackingUrls != null) goto L4;
        return;
    L4:
        if (trackingUrls.isEmpty() == true) goto L17;
        Iterator<String> r4 = trackingUrls.iterator();
    L7:
        boolean r3 = r4.hasNext();
        String[] r2 = A01;
        if (r2[2].length() == r2[7].length()) goto L14;
        A01[0] = "jDIZMq7wlAdnEmkEGDRuOyHBIh8qxobs";
        if (r3 == false) goto L12;
        String r5 = r4.next();
        new AsyncTaskC3593Re(this.A0B, extraData).execute(new String[]{r5});
        goto L7
    L12:
        return;
    L14:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3864am
    public final void A0M() {
        C3898bK r1 = (C3898bK) this.A01;
        if (r1.A0R() == false) goto L9;
        if (this.A06 == null) goto L10;
        this.A06.A0B(r1);
        return;
    L10:
        return;
    L9:
        throw new IllegalStateException(A00(0, 36, 24));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC3864am
    public final void A0O(InterfaceC29440p r17, C8S r18, C8Q r19, C29761v r20) {
        C3898bK r7 = (C3898bK) r17;
        long r8 = System.currentTimeMillis();
        C3861aj r4 = new C3861aj(this, r20, r7, r8, r19);
        A0F().postDelayed(r4, r18.A05().A05());
        r7.A0L(this.A0B, new C3860ai(this, r4, r8, r19), this.A08, r20, V2.A0K());
    }
}
