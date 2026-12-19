package com.facebook.ads.redexgen.X;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: assets/audience_network.dex */
public class R3 implements View.OnTouchListener {
    public final /* synthetic */ TextureViewSurfaceTextureListenerC3405Jv A00;

    public R3(TextureViewSurfaceTextureListenerC3405Jv r1) {
        this.A00 = r1;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View r3, MotionEvent r4) {
        if (TextureViewSurfaceTextureListenerC3405Jv.A00(this.A00) != null) goto L5;
    L9:
        return true;
    L5:
        if (r4.getAction() != 1) goto L9;
        if (TextureViewSurfaceTextureListenerC3405Jv.A00(this.A00).isShowing() == false) goto L10;
        TextureViewSurfaceTextureListenerC3405Jv.A00(this.A00).hide();
        goto L9
    L10:
        TextureViewSurfaceTextureListenerC3405Jv.A00(this.A00).show();
        goto L9
    }
}
