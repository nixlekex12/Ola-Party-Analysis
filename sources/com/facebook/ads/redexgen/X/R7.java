package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class R7 implements View.OnTouchListener {
    public final /* synthetic */ TextureViewSurfaceTextureListenerC3404Ju A00;

    public R7(TextureViewSurfaceTextureListenerC3404Ju r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r3, MotionEvent r4) {
        if (TextureViewSurfaceTextureListenerC3404Ju.A0B(this.A00) == false) goto L6;
        return true;
    L6:
        if (TextureViewSurfaceTextureListenerC3404Ju.A01(this.A00) != null) goto L8;
    L12:
        return true;
    L8:
        if (r4.getAction() != 1) goto L12;
        if (TextureViewSurfaceTextureListenerC3404Ju.A01(this.A00).isShowing() == false) goto L13;
        TextureViewSurfaceTextureListenerC3404Ju.A01(this.A00).hide();
        goto L12
    L13:
        TextureViewSurfaceTextureListenerC3404Ju.A01(this.A00).show();
        goto L12
    }
}
