package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3817a0 implements C3D {
    public final Rect A00;
    public final /* synthetic */ C30143h A01;

    public C3817a0(C30143h r2) {
        this.A01 = r2;
        this.A00 = new Rect();
    }

    @Override // com.facebook.ads.redexgen.X.C3D
    public final C30173k AAk(View r8, C30173k r9) {
        C30173k r4 = C3T.A06(r8, r9);
        if (r4.A07() == false) goto L5;
        return r4;
    L5:
        Rect r5 = this.A00;
        r5.left = r4.A03();
        r5.top = r4.A05();
        r5.right = r4.A04();
        r5.bottom = r4.A02();
        int count = 0;
        int i = this.A01.getChildCount();
    L6:
        if (count >= i) goto L8;
        C30173k r6 = C3T.A05(this.A01.getChildAt(count), r4);
        r5.left = Math.min(r6.A03(), r5.left);
        r5.top = Math.min(r6.A05(), r5.top);
        r5.right = Math.min(r6.A04(), r5.right);
        r5.bottom = Math.min(r6.A02(), r5.bottom);
        count = count + 1;
        goto L6
    L8:
        int count2 = r5.left;
        C30173k applied = r4.A06(count2, r5.top, r5.right, r5.bottom);
        return applied;
    }
}
