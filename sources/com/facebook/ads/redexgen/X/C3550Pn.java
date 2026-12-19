package com.facebook.ads.redexgen.X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.widget.RelativeLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Pn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3550Pn extends RelativeLayout {
    public final Paint A00;
    public final RectF A01;

    public C3550Pn(C3780Yn r4, String r5) {
        super(r4);
        float r2 = r4.getResources().getDisplayMetrics().density;
        TextView textView = new TextView(r4);
        textView.setTextColor(-16777216);
        textView.setTextSize(16.0f);
        textView.setText(r5);
        textView.setTypeface(Typeface.defaultFromStyle(1));
        setGravity(17);
        float density = 6.0f * r2;
        int r0 = (int) density;
        textView.setPadding(r0, r0, r0, r0);
        addView(textView);
        Paint r1 = new Paint();
        this.A00 = r1;
        r1.setStyle(Paint.Style.FILL);
        r1.setColor(-1);
        this.A01 = new RectF();
        AbstractC3447Lo.A0M(this, 0);
    }

    @Override // android.view.View
    public final void onDraw(Canvas r6) {
        float r4 = getContext().getResources().getDisplayMetrics().density;
        this.A01.set(0.0f, 0.0f, getWidth(), getHeight());
        r6.drawRoundRect(this.A01, r4 * 10.0f, 10.0f * r4, this.A00);
        super.onDraw(r6);
    }
}
