package org.cocos2dx.lib.common.sep;

import android.view.Surface;
import org.cocos2dx.lib.common.YYRtExecutor;
import org.cocos2dx.lib.common.widget.ISurfaceProvider;
import org.cocos2dx.lib.common.widget.ISurfaceStatusListener;
import org.cocos2dx.lib.common.widget.ITouchEventListener;

/* JADX INFO: loaded from: classes12.dex */
public class MySurfaceProvider implements ISurfaceProvider, ISurfaceStatusListener, ITouchEventListener {
    private final SepSurfaceHolder mSurfaceHolder;
    private ISurfaceStatusListener mSurfaceStatusListener;
    private ITouchEventListener mTouchEventListener;

    public MySurfaceProvider() {
        this.mSurfaceHolder = new SepSurfaceHolder();
    }

    public static /* synthetic */ void a(MySurfaceProvider r0, int r1, float r2, float r3) {
        r0.lambda$handleActionUp$2(r1, r2, r3);
    }

    public static /* synthetic */ void b(MySurfaceProvider r0, int r1) {
        r0.lambda$handleKeyUp$5(r1);
    }

    public static /* synthetic */ void c(MySurfaceProvider r0, int[] r1, float[] r2, float[] r3) {
        r0.lambda$handleActionMove$1(r1, r2, r3);
    }

    public static /* synthetic */ void d(MySurfaceProvider r0, int[] r1, float[] r2, float[] r3) {
        r0.lambda$handleActionCancel$3(r1, r2, r3);
    }

    public static /* synthetic */ void e(MySurfaceProvider r0, int r1, float r2, float r3) {
        r0.lambda$handleActionDown$0(r1, r2, r3);
    }

    public static /* synthetic */ void f(MySurfaceProvider r0, int r1) {
        r0.lambda$handleKeyDown$4(r1);
    }

    private /* synthetic */ void lambda$handleActionCancel$3(int[] r2, float[] r3, float[] r4) {
        ITouchEventListener r0 = this.mTouchEventListener;
        if (r0 == null) goto L6;
        r0.handleActionCancel(r2, r3, r4);
        return;
    }

    private /* synthetic */ void lambda$handleActionDown$0(int r2, float r3, float r4) {
        ITouchEventListener r0 = this.mTouchEventListener;
        if (r0 == null) goto L6;
        r0.handleActionDown(r2, r3, r4);
        return;
    }

    private /* synthetic */ void lambda$handleActionMove$1(int[] r2, float[] r3, float[] r4) {
        ITouchEventListener r0 = this.mTouchEventListener;
        if (r0 == null) goto L6;
        r0.handleActionMove(r2, r3, r4);
        return;
    }

    private /* synthetic */ void lambda$handleActionUp$2(int r2, float r3, float r4) {
        ITouchEventListener r0 = this.mTouchEventListener;
        if (r0 == null) goto L6;
        r0.handleActionUp(r2, r3, r4);
        return;
    }

    private /* synthetic */ void lambda$handleKeyDown$4(int r2) {
        ITouchEventListener r0 = this.mTouchEventListener;
        if (r0 == null) goto L6;
        r0.handleKeyDown(r2);
        return;
    }

    private /* synthetic */ void lambda$handleKeyUp$5(int r2) {
        ITouchEventListener r0 = this.mTouchEventListener;
        if (r0 == null) goto L6;
        r0.handleKeyUp(r2);
        return;
    }

    @Override // org.cocos2dx.lib.common.widget.ISurfaceProvider
    public Object getNativeWindow() {
        return this.mSurfaceHolder;
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleActionCancel(final int[] r2, final float[] r3, final float[] r4) {
        YYRtExecutor.postToMain(new f(this, r2, r3, r4));
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleActionDown(final int r2, final float r3, final float r4) {
        YYRtExecutor.postToMain(new c(this, r2, r3, r4));
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleActionMove(final int[] r2, final float[] r3, final float[] r4) {
        YYRtExecutor.postToMain(new b(this, r2, r3, r4));
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleActionUp(final int r2, final float r3, final float r4) {
        YYRtExecutor.postToMain(new g(this, r2, r3, r4));
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleKeyDown(final int r2) {
        YYRtExecutor.postToMain(new d(this, r2));
    }

    @Override // org.cocos2dx.lib.common.widget.ITouchEventListener
    public void handleKeyUp(final int r2) {
        YYRtExecutor.postToMain(new e(this, r2));
    }

    @Override // org.cocos2dx.lib.common.widget.ISurfaceStatusListener
    public void onSurfaceChange(Surface r2, int r3, int r4, int r5) {
        this.mSurfaceHolder.setSurface(r2);
        ISurfaceStatusListener r0 = this.mSurfaceStatusListener;
        if (r0 == null) goto L6;
        r0.onSurfaceChange(r2, r3, r4, r5);
        return;
    }

    @Override // org.cocos2dx.lib.common.widget.ISurfaceStatusListener
    public void onSurfaceCreate(Surface r2) {
        this.mSurfaceHolder.setSurface(r2);
        ISurfaceStatusListener r0 = this.mSurfaceStatusListener;
        if (r0 == null) goto L6;
        r0.onSurfaceCreate(r2);
        return;
    }

    @Override // org.cocos2dx.lib.common.widget.ISurfaceStatusListener
    public void onSurfaceDestroy(Surface r3) {
        this.mSurfaceHolder.setSurface(null);
        ISurfaceStatusListener r0 = this.mSurfaceStatusListener;
        if (r0 == null) goto L6;
        r0.onSurfaceDestroy(r3);
        return;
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
