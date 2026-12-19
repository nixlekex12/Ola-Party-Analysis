package com.facebook.ads.redexgen.X;

import android.widget.ImageView;
import android.widget.RelativeLayout;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.7R, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7R extends QQ {
    public static String[] A04;
    public final ImageView A00;
    public final C3780Yn A01;
    public final AbstractC31428s<C9H> A02;
    public final AbstractC31428s<O8> A03;

    static {
        A04 = new String[]{"t7nWMgaAgPrF08nCpsue0KJ0bXYxildh", "6KdtKMmtzfHYFwbGu3Z1Ir1zVfPvm0mZ", "4a3tRJ2Sc2HJRD7iGLBoGFg5dIAFXATk", "UpueiF5Mlf4qFrRwKkN0oaj1wZcm2sVE", "2I2trXzlQyfCpDc0SWIB9I9l1xDqUCt2", "pVCp6f81Bxfp7pGgyLuO3QWY2ZOI1Rz7", "JWrnXr9CYPwxDsxVPLOhiB9OxQPOAEin", "O346HS8RGmqKBjl58VTWQBGWIRLrpgc9"};
    }

    public C7R(C3780Yn r4) {
        super(r4);
        this.A03 = new C3415Kg(this);
        this.A02 = new C3414Kf(this);
        this.A01 = r4;
        ImageView r2 = new ImageView(r4);
        this.A00 = r2;
        r2.setScaleType(ImageView.ScaleType.FIT_CENTER);
        AbstractC3447Lo.A0M(r2, -16777216);
        r2.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        addView(r2);
    }

    @Override // com.facebook.ads.redexgen.X.QQ
    public final void A07() {
        super.A07();
        if (getVideoView() == null) goto L6;
        getVideoView().getEventBus().A03(new AbstractC31428s[]{this.A03, this.A02});
        return;
    }

    @Override // com.facebook.ads.redexgen.X.QQ
    public final void A08() {
        if (getVideoView() == null) goto L5;
        getVideoView().getEventBus().A04(new AbstractC31428s[]{this.A02, this.A03});
    L5:
        super.A08();
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean r3, int r4, int r5, int r6, int r7) {
        this.A00.layout(0, 0, r6 - r4, r7 - r5);
    }

    public void setImage(String r2) {
        setImage(r2, null);
    }

    public void setImage(String r4, InterfaceC3492Nh r5) {
        if (r4 != null) goto L5;
        setVisibility(8);
        return;
    L5:
        setVisibility(0);
        AsyncTaskC3657Tq downloadImageTask = new AsyncTaskC3657Tq(this.A00, this.A01).A04();
        if (r5 == null) goto L8;
        downloadImageTask.A06(r5);
    L8:
        downloadImageTask.A07(r4);
        String[] r2 = A04;
        String r1 = r2[0];
        String r3 = r2[6];
        if (r1.charAt(21) == r3.charAt(21)) goto L13;
        String[] r6 = A04;
        r6[0] = "kA5c9xFlh2VnhKEqDnwhhyQ6vC8xp51l";
        r6[6] = "v6NK46wFN1tyoiPUrV3jpTAezqYTXUDI";
        return;
    L13:
        throw new RuntimeException();
    }
}
