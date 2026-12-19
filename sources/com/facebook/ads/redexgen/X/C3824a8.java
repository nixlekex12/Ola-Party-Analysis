package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.a8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C3824a8 implements InterfaceC29892i {
    public final /* synthetic */ C3823a7 A00;

    public C3824a8(C3823a7 r1) {
        this.A00 = r1;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC29892i
    public final void A5E(Canvas r16, RectF r17, float r18, Paint r19) {
        float r1 = r18 * 2.0f;
        float r5 = (r17.width() - r1) - 1.0f;
        float r8 = (r17.height() - r1) - 1.0f;
        Canvas r9 = r16;
        Paint r14 = r19;
        if (r18 < 1.0f) goto L5;
        float r4 = r18 + 0.5f;
        this.A00.A00.set(-r4, -r4, r4, r4);
        int r2 = r9.save();
        r9.translate(r17.left + r4, r17.top + r4);
        r9.drawArc(this.A00.A00, 180.0f, 90.0f, true, r14);
        r9.translate(r5, 0.0f);
        r9.rotate(90.0f);
        r9.drawArc(this.A00.A00, 180.0f, 90.0f, true, r14);
        r9.translate(r8, 0.0f);
        r9.rotate(90.0f);
        r9.drawArc(this.A00.A00, 180.0f, 90.0f, true, r14);
        r9.translate(r5, 0.0f);
        r9.rotate(90.0f);
        r9 = r9;
        r9.drawArc(this.A00.A00, 180.0f, 90.0f, true, r14);
        r9.restoreToCount(r2);
        float r10 = (r17.left + r4) - 1.0f;
        float innerWidth = r17.top;
        float innerHeight = (r17.right - r4) + 1.0f;
        float roundedCornerRadius = r17.top + r4;
        r9.drawRect(r10, innerWidth, innerHeight, roundedCornerRadius, r14);
        float r11 = (r17.left + r4) - 1.0f;
        float innerWidth2 = r17.bottom - r4;
        float innerHeight2 = (r17.right - r4) + 1.0f;
        float roundedCornerRadius2 = r17.bottom;
        r14 = r14;
        r9.drawRect(r11, innerWidth2, innerHeight2, roundedCornerRadius2, r14);
    L5:
        float r12 = r17.left;
        float innerWidth3 = r17.top + r18;
        float innerHeight3 = r17.right;
        r9.drawRect(r12, innerWidth3, innerHeight3, r17.bottom - r18, r14);
    }
}
