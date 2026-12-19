package com.ycloud.api.videorecord;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;

/* JADX INFO: loaded from: classes4.dex */
public class VideoSurfaceView extends SurfaceView {
    boolean a;

    public VideoSurfaceView(Context r2) {
        this(r2, null);
    }

    public VideoSurfaceView(Context r1, AttributeSet r2) {
        super(r1, r2);
        com.ycloud.argame.a.b();     // Catch: Throwable -> L5
        this.a = true;     // Catch: Throwable -> L5
        return;
    L5:
        this.a = false;
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setWillNotDraw(false);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r2, int r3, int r4, int r5) {
        super.onSizeChanged(r2, r3, r4, r5);
        if (this.a == false) goto L6;
        com.ycloud.argame.a.b().c(r2, r3, r4, r5);
        return;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r3) {
        boolean r0 = super.onTouchEvent(r3);
        if (this.a == true) goto L5;
        return r0;
    L5:
        return com.ycloud.argame.a.b().d(r3);
    }
}
