package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.MediaController;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class R8 implements View.OnTouchListener {
    public static String[] A01;
    public final /* synthetic */ TextureViewSurfaceTextureListenerC3404Ju A00;

    static {
        A01 = new String[]{"mce3RnjQuKnQyZwY2MYCRKsU6qDPnRTv", "6i", "za", "wlJBNttigYYlx2yteY8tG49BlED6WsVY", "MVnjYKLYm17azeeTFPLJcrer3BwrjfHl", "3Wee1YLSMyRTxC38n8Qm6eLBL9IfF0GN", "3z6wLog4xxMob0RUOVoWJU4Ax22Nftgw", "VSwWIM7jHdG3nIkp1OJVw48UFn88gUH7"};
    }

    public R8(TextureViewSurfaceTextureListenerC3404Ju r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r6, MotionEvent r7) {
        if (TextureViewSurfaceTextureListenerC3404Ju.A0B(this.A00) == false) goto L5;
        return true;
    L5:
        MediaController r4 = TextureViewSurfaceTextureListenerC3404Ju.A01(this.A00);
        String[] r2 = A01;
        String r1 = r2[4];
        String r3 = r2[6];
        if (r1.charAt(0) == r3.charAt(0)) goto L22;
        String[] r5 = A01;
        r5[0] = "HvEVRWVu4b3A6ir0KswDbL9zFlDBl7Vo";
        r5[3] = "aSdZu49XGoInnb2I2ybBtqTd8GDfXNZF";
        if (r4 != null) goto L10;
    L16:
        return true;
    L10:
        if (r7.getAction() != 1) goto L16;
        MediaController r8 = TextureViewSurfaceTextureListenerC3404Ju.A01(this.A00);
        if (A01[7].charAt(9) == 'o') goto L17;
        A01[5] = "PKAZCNEBQS248pKbgoN5vL2n8kWbkeSf";
        if (r8.isShowing() == false) goto L20;
    L15:
        TextureViewSurfaceTextureListenerC3404Ju.A01(this.A00).hide();
    L20:
        TextureViewSurfaceTextureListenerC3404Ju.A01(this.A00).show();
        goto L16
    L17:
        String[] r9 = A01;
        r9[0] = "se9uNVwp2KR0SqcPH5E6zAp8mBDLV9kP";
        r9[3] = "7jkgWI5wEJtN4OtVk5f4fU2wMaDr3zYP";
        if (r8.isShowing() == false) goto L20;
    L22:
        throw new RuntimeException();
    }
}
