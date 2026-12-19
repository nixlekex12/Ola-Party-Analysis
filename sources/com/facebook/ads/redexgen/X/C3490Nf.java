package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nf, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C3490Nf extends FrameLayout {
    public int A00;
    public int A01;
    public final ImageView A02;
    public final ImageView A03;

    public C3490Nf(C3780Yn r2) {
        super(r2);
        this.A03 = new ImageView(r2);
        this.A02 = new ImageView(r2);
        A00();
    }

    public C3490Nf(C3780Yn r2, AttributeSet r3) {
        super(r2, r3);
        this.A03 = new ImageView(r2, r3);
        this.A02 = new ImageView(r2, r3);
        A00();
    }

    public C3490Nf(C3780Yn r2, AttributeSet r3, int r4) {
        super(r2, r3, r4);
        this.A03 = new ImageView(r2, r3, r4);
        this.A02 = new ImageView(r2, r3, r4);
        A00();
    }

    public C3490Nf(C3780Yn r2, AttributeSet r3, int r4, int r5) {
        super(r2, r3, r4, r5);
        this.A03 = new ImageView(r2, r3, r4, r5);
        this.A02 = new ImageView(r2, r3, r4, r5);
        A00();
    }

    private void A00() {
        addView(this.A02, new FrameLayout.LayoutParams(-1, -1));
        addView(this.A03, new FrameLayout.LayoutParams(-2, -2));
        LI.A04(this.A03, LI.A0A);
        setId(AbstractC3447Lo.A00());
    }

    public ImageView getBodyImageView() {
        return this.A03;
    }

    public int getImageHeight() {
        return this.A00;
    }

    public int getImageWidth() {
        return this.A01;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r10, int r11, int r12, int r13, int r14) {
        int r0 = this.A01;
        if (r0 <= 0) goto L6;
        int r5 = this.A00;
        if (r5 <= 0) goto L6;
        int r4 = r13 - r11;
        int r3 = r14 - r12;
        float r2 = Math.min(r4 / r0, r3 / r5);
        int r1 = (int) (this.A01 * r2);
        int blurBorderViewWidth = (int) (this.A00 * r2);
        this.A02.layout(r11, r12, r13, r14);
        int expectedImageWidth = (r4 / 2) + r11;
        int r6 = (r3 / 2) + r12;
        this.A03.layout(expectedImageWidth - (r1 / 2), r6 - (blurBorderViewWidth / 2), (r1 / 2) + expectedImageWidth, r6 + (blurBorderViewWidth / 2));
        this.A02.setVisibility(0);
        return;
    L6:
        super.onLayout(r10, r11, r12, r13, r14);
    }

    public void setImage(Bitmap r4, Bitmap r5) {
        if (r5 == null) goto L8;
        AbstractC3447Lo.A0S(this.A02, new BitmapDrawable(getContext().getResources(), r5));
    L4:
        if (r4 == null) goto L7;
        this.A01 = r4.getWidth();
        this.A00 = r4.getHeight();
        this.A03.setImageBitmap(Bitmap.createBitmap(r4));
        return;
    L7:
        this.A03.setImageDrawable(null);
        return;
    L8:
        AbstractC3447Lo.A0M(this.A02, 0);
        goto L4
    }
}
