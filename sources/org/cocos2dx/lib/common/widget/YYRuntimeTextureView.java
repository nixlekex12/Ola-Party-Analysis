package org.cocos2dx.lib.common.widget;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.cocos2dx.lib.common.Utils;

/* JADX INFO: loaded from: classes12.dex */
public class YYRuntimeTextureView extends TextureView implements ISurfaceProvider, TextureView.SurfaceTextureListener {
    private boolean mMultipleTouchEnabled;
    public boolean mSoftKeyboardShown;
    private final Surface[] mSurface;
    private ISurfaceStatusListener mSurfaceStatusListener;
    private ITouchEventListener mTouchEventListener;

    public YYRuntimeTextureView(Context r2) {
        this(r2, null);
    }

    public YYRuntimeTextureView(Context r2, AttributeSet r3) {
        this(r2, r3, 0);
    }

    public YYRuntimeTextureView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mMultipleTouchEnabled = true;
        this.mSurface = new Surface[1];
        this.mSoftKeyboardShown = false;
        init();
    }

    private void init() {
        setSurfaceTextureListener(this);
    }

    @Override // org.cocos2dx.lib.common.widget.ISurfaceProvider
    public Object getNativeWindow() {
        return getSurfaceTexture();
    }

    public boolean isMultipleTouchEnabled() {
        return this.mMultipleTouchEnabled;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int r3, KeyEvent r4) {
        ITouchEventListener r0 = this.mTouchEventListener;
        if (r0 == null) goto L18;
        if (r3 != 4) goto L7;
    L15:
        r0.handleKeyDown(r3);
        return true;
    L7:
        if (r3 == 66) goto L15;
        if (r3 == 82) goto L15;
        if (r3 == 85) goto L15;
        switch(r3) {
            case 19: goto L15;
            case 20: goto L15;
            case 21: goto L15;
            case 22: goto L15;
            case 23: goto L15;
            default: goto L14;
        };
    L14:
        return super.onKeyDown(r3, r4);
    L18:
        return super.onKeyDown(r3, r4);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int r3, KeyEvent r4) {
        ITouchEventListener r0 = this.mTouchEventListener;
        if (r0 == null) goto L18;
        if (r3 != 4) goto L7;
    L15:
        r0.handleKeyUp(r3);
        return true;
    L7:
        if (r3 == 66) goto L15;
        if (r3 == 82) goto L15;
        if (r3 == 85) goto L15;
        switch(r3) {
            case 19: goto L15;
            case 20: goto L15;
            case 21: goto L15;
            case 22: goto L15;
            case 23: goto L15;
            default: goto L14;
        };
    L14:
        return super.onKeyUp(r3, r4);
    L18:
        return super.onKeyUp(r3, r4);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture r1, int r2, int r3) {
        this.mSurface[0] = new Surface(r1);
        ISurfaceStatusListener r4 = this.mSurfaceStatusListener;
        if (r4 == null) goto L6;
        r4.onSurfaceCreate(this.mSurface[0]);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture r3) {
        Surface r4 = this.mSurface[0];
        if (r4 == null) goto L5;
        r4.release();
    L5:
        this.mSurface[0] = null;
        ISurfaceStatusListener r5 = this.mSurfaceStatusListener;
        if (r5 == null) goto L8;
        r5.onSurfaceDestroy(null);
    L8:
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture r3, int r4, int r5) {
        ISurfaceStatusListener r6 = this.mSurfaceStatusListener;
        if (r6 == null) goto L6;
        r6.onSurfaceChange(this.mSurface[0], -1, r4, r5);
        return;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture r1) {
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent r9) {
        if (this.mTouchEventListener != null) goto L6;
        return false;
    L6:
        if (this.mSoftKeyboardShown == false) goto L11;
        View r0 = ((Activity) getContext()).getCurrentFocus();
        if (r0 == null) goto L10;
        Utils.hideSoftInput(r0);
    L10:
        requestFocus();
        this.mSoftKeyboardShown = false;
    L11:
        int r1 = r9.getPointerCount();
        int[] r2 = new int[r1];
        float[] r3 = new float[r1];
        float[] r4 = new float[r1];
        int r5 = 0;
    L12:
        if (r5 >= r1) goto L14;
        r2[r5] = r9.getPointerId(r5);
        r3[r5] = r9.getX(r5);
        r4[r5] = r9.getY(r5);
        r5 = r5 + 1;
        goto L12
    L14:
        int r6 = r9.getAction() & 255;
        if (r6 == 0) goto L55;
        if (r6 != 1) goto L18;
        this.mTouchEventListener.handleActionUp(r9.getPointerId(0), r3[0], r4[0]);
    L56:
        return true;
    L18:
        if (r6 == 2) goto L46;
        if (r6 == 3) goto L37;
        if (r6 != 5) goto L24;
        int r7 = r9.getAction() >> 8;
        if (this.mMultipleTouchEnabled == true) goto L35;
        if (r7 != 0) goto L56;
    L35:
        this.mTouchEventListener.handleActionDown(r9.getPointerId(r7), r9.getX(r7), r9.getY(r7));
        goto L56
    L24:
        if (r6 != 6) goto L56;
        int r8 = r9.getAction() >> 8;
        if (this.mMultipleTouchEnabled == true) goto L30;
        if (r8 != 0) goto L56;
    L30:
        this.mTouchEventListener.handleActionUp(r9.getPointerId(r8), r9.getX(r8), r9.getY(r8));
        goto L56
    L37:
        if (this.mMultipleTouchEnabled == true) goto L44;
        int r10 = 0;
    L39:
        if (r10 >= r1) goto L56;
        if (r2[r10] == 0) goto L42;
        r10 = r10 + 1;
        goto L39
    L42:
        this.mTouchEventListener.handleActionCancel(new int[]{0}, new float[]{r3[r10]}, new float[]{r4[r10]});
        goto L56
    L44:
        this.mTouchEventListener.handleActionCancel(r2, r3, r4);
        goto L56
    L46:
        if (this.mMultipleTouchEnabled == true) goto L53;
        int r11 = 0;
    L48:
        if (r11 >= r1) goto L56;
        if (r2[r11] == 0) goto L51;
        r11 = r11 + 1;
        goto L48
    L51:
        this.mTouchEventListener.handleActionMove(new int[]{0}, new float[]{r3[r11]}, new float[]{r4[r11]});
        goto L56
    L53:
        this.mTouchEventListener.handleActionMove(r2, r3, r4);
        goto L56
    L55:
        this.mTouchEventListener.handleActionDown(r9.getPointerId(0), r3[0], r4[0]);
        goto L56
    }

    public void setMultipleTouchEnabled(boolean r1) {
        this.mMultipleTouchEnabled = r1;
    }

    @Override // org.cocos2dx.lib.common.widget.ISurfaceProvider
    public void setSurfaceStatusListener(ISurfaceStatusListener r1) {
        this.mSurfaceStatusListener = r1;
    }

    @Override // org.cocos2dx.lib.common.widget.ISurfaceProvider
    public void setTouchEventListener(ITouchEventListener r1) {
        this.mTouchEventListener = r1;
    }
}
