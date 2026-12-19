package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import okio.Segment;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Zz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3816Zz extends AnonymousClass37 {
    public static String[] A01;
    public final /* synthetic */ C30143h A00;

    static {
        A01 = new String[]{"qdMAGnvFuVn0ea0M3RnyzUUMgxm0S2Dt", "2PeyHnmE0bX58Ffgk0gx7OXrgxltyZLW", "2int", "nVrienaBQfkWnV6qIsNJmuY2fGTgVaBy", "EIAfoPo9YRxYx4hqHxVbjlkHHJjThpFm", "", "SPMlRY4DBSEQqdOiv1Q7wDslDeTbAa0F", "kfFOHzhabps7JVIWzUifit9US33gkwJk"};
    }

    public C3816Zz(C30143h r1) {
        this.A00 = r1;
    }

    private boolean A00() {
        if (this.A00.A01 != null) goto L5;
    L7:
        return false;
    L5:
        if (this.A00.A01.A01() <= 1) goto L7;
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass37
    public final void A07(View r3, AccessibilityEvent r4) {
        super.A07(r3, r4);
        r4.setClassName(C30143h.class.getName());
        r4.setScrollable(A00());
        if (r4.getEventType() == 4096) goto L5;
        return;
    L5:
        if (this.A00.A01 == null) goto L9;
        r4.setItemCount(this.A00.A01.A01());
        r4.setFromIndex(this.A00.A00);
        r4.setToIndex(this.A00.A00);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass37
    public final void A08(View r3, C30253s r4) {
        super.A08(r3, r4);
        r4.A0O(C30143h.class.getName());
        r4.A0R(A00());
        if (this.A00.canScrollHorizontally(1) == false) goto L6;
        r4.A0N(4096);
    L6:
        if (this.A00.canScrollHorizontally(-1) == false) goto L9;
        r4.A0N(Segment.SIZE);
        return;
    }

    @Override // com.facebook.ads.redexgen.X.AnonymousClass37
    public final boolean A09(View r7, int r8, Bundle r9) {
        if (super.A09(r7, r8, r9) == false) goto L6;
        return true;
    L6:
        switch(r8) {
            case 4096: goto L14;
            case 8192: goto L9;
            default: goto L7;
        };
    L7:
        return false;
    L9:
        if (this.A00.canScrollHorizontally(-1) == false) goto L12;
        C30143h r1 = this.A00;
        r1.setCurrentItem(r1.A00 - 1);
        return true;
    L12:
        return false;
    L14:
        if (this.A00.canScrollHorizontally(1) == false) goto L21;
        C30143h r4 = this.A00;
        int r3 = r4.A00;
        String[] r2 = A01;
        String r5 = r2[3];
        String r6 = r2[7];
        if (r5.charAt(13) != r6.charAt(13)) goto L18;
        A01[4] = "Vr8sNFSEZwclN9wLDYuYxTMloU2ohTqa";
        r4.setCurrentItem(r3 + 1);
        return true;
    L18:
        throw new RuntimeException();
    L21:
        return false;
    }
}
