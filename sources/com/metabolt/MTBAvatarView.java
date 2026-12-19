package com.metabolt;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.metabolt.impl.MTBAvatarRoleImpl;
import com.metabolt.log.MetaBoltLog;
import com.metabolt.utils.UnityMessageUtil;
import com.metabolt.view.DisplayIndexAllocator;
import com.metabolt.view.ResizeableSurfaceView;
import com.metabolt.view.UnityPlayerMgr;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class MTBAvatarView extends FrameLayout implements SurfaceHolder.Callback, DisplayIndexAllocator.OnDisplayUpdatedNotify {
    private WeakReference<MTBAvatarRoleImpl> mAvatarRoleRef;
    private int mAvatarSurfaceHeight;
    private int mAvatarSurfaceWidth;
    public int mDisplayIndex;
    private Surface mDisplaySurface;
    private ResizeableSurfaceView mSurfaceView;
    private String mUid;

    public MTBAvatarView(Context r1) {
        super(r1);
        this.mDisplayIndex = -1;
        this.mAvatarSurfaceWidth = -1;
        this.mAvatarSurfaceHeight = -1;
        this.mUid = "";
        init();
    }

    public MTBAvatarView(Context r1, AttributeSet r2) {
        super(r1, r2);
        this.mDisplayIndex = -1;
        this.mAvatarSurfaceWidth = -1;
        this.mAvatarSurfaceHeight = -1;
        this.mUid = "";
        init();
    }

    public MTBAvatarView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.mDisplayIndex = -1;
        this.mAvatarSurfaceWidth = -1;
        this.mAvatarSurfaceHeight = -1;
        this.mUid = "";
        init();
    }

    public MTBAvatarView(Context r1, AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
        this.mDisplayIndex = -1;
        this.mAvatarSurfaceWidth = -1;
        this.mAvatarSurfaceHeight = -1;
        this.mUid = "";
        init();
    }

    public static /* synthetic */ void a(int r0) {
        lambda$recycle$0(r0);
    }

    static /* synthetic */ ResizeableSurfaceView access$000(MTBAvatarView r0) {
        return r0.mSurfaceView;
    }

    private void checkAndRemoveRoleRef(String r2) {
        WeakReference<MTBAvatarRoleImpl> r0 = this.mAvatarRoleRef;
        if (r0 == null) goto L10;
        if (r0.get() == null) goto L10;
        if (this.mAvatarRoleRef.get().getUid().equals(r2) == false) goto L10;
        this.mAvatarRoleRef.clear();
        this.mAvatarRoleRef = null;
    L10:
        if (r2.equals(this.mUid) == false) goto L13;
        this.mUid = "";
        return;
    }

    private void init() {
        this.mDisplayIndex = DisplayIndexAllocator.instance().allocate();
        MetaBoltLog.info("MTBAvatarView", "avatar view init, display index: " + this.mDisplayIndex);
        DisplayIndexAllocator.instance().addOnDisplayUpdatedNotify(this);
    }

    private static /* synthetic */ void lambda$recycle$0(int r2) {
        UnityPlayerMgr.instance().displayChanged(r2, null);
        DisplayIndexAllocator.instance().notifyDisplayUpdated(r2);
    }

    private void recycle() {
        invalidate();
        final int r0 = this.mDisplayIndex;
        if (r0 <= 0) goto L10;
        postDelayed(new a(r0), 100);
        MetaBoltLog.info("MTBAvatarView", "recycle, index of display: " + this.mDisplayIndex);
        DisplayIndexAllocator.instance().recycle(this.mDisplayIndex);
        this.mDisplayIndex = -1;
        ResizeableSurfaceView r1 = this.mSurfaceView;
        if (r1 == null) goto L7;
        removeView(r1);
        this.mSurfaceView.getHolder().removeCallback(this);
        this.mSurfaceView = null;
    L7:
        Surface r2 = this.mDisplaySurface;
        if (r2 == null) goto L12;
        r2.release();
        this.mDisplaySurface = null;
        return;
    L12:
        return;
    L10:
        MetaBoltLog.info("MTBAvatarView", "MTBAvatarViewPro: " + this + " has been recycle.");
    }

    public MTBAvatarRole getAvatarRole() {
        WeakReference<MTBAvatarRoleImpl> r0 = this.mAvatarRoleRef;
        if (r0 != null) goto L5;
        return null;
    L5:
        return r0.get();
    }

    public int getAvatarSurfaceHeight() {
        return this.mAvatarSurfaceHeight;
    }

    public int getAvatarSurfaceWidth() {
        return this.mAvatarSurfaceWidth;
    }

    public boolean isInvalid() {
        if (this.mDisplayIndex != (-1)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MetaBoltLog.debug("MTBAvatarView", "DisplayIndex " + this.mDisplayIndex + " onAttachedToWindow ");
        if (this.mSurfaceView != null) goto L5;
        ResizeableSurfaceView r0 = new ResizeableSurfaceView(getContext());
        this.mSurfaceView = r0;
        r0.getHolder().setFormat(1);
        this.mSurfaceView.getHolder().addCallback(this);
    L5:
        getViewTreeObserver().addOnGlobalLayoutListener(new AnonymousClass1(this));
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        MetaBoltLog.debug("MTBAvatarView", "DisplayIndex " + this.mDisplayIndex + " onDetachedFromWindow.");
        removeView(this.mSurfaceView);     // Catch: Exception -> L5
        this.mSurfaceView = null;     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    @Override // com.metabolt.view.DisplayIndexAllocator.OnDisplayUpdatedNotify
    public void onDisplayChangeUpdated(int r2, int r3) {
        int r0 = this.mDisplayIndex;
        if (r2 != r0) goto L5;
        return;
    L5:
        if (r3 != r0) goto L12;
        Surface r4 = this.mDisplaySurface;
        if (r4 != null) goto L9;
        return;
    L9:
        if (r4.isValid() == false) goto L14;
        UnityPlayerMgr.instance().displayChanged(this.mDisplayIndex, this.mDisplaySurface);
        MetaBoltLog.warn("MTBAvatarView", "ForceUpgrade Unity.Display.displays by DisplayIndex:" + this.mDisplayIndex);
        return;
    L14:
        return;
    }

    public void refresh() {
        if (((ViewGroup) getParent()) == null) goto L6;
        this.mSurfaceView.refresh();
        DisplayIndexAllocator.instance().notifyDisplayUpdated(this.mDisplayIndex);
        return;
    }

    public int release() {
        MetaBoltLog.info("MTBAvatarView", "release view, display index: " + this.mDisplayIndex);
        if (isInvalid() == false) goto L14;
        return 0;
    L14:
        HashMap r0 = new HashMap();     // Catch: Exception -> L7
        r0.put("displayIndex", Integer.valueOf(this.mDisplayIndex));     // Catch: Exception -> L7
        UnityMessageUtil.instance().syncCallUnity(8, r0);     // Catch: Exception -> L7
    L9:
        this.mUid = "";
        WeakReference<MTBAvatarRoleImpl> r1 = this.mAvatarRoleRef;
        if (r1 == null) goto L12;
        r1.clear();
        this.mAvatarRoleRef = null;
    L12:
        DisplayIndexAllocator.instance().removeOnDisplayUpdatedNotify(this);
        recycle();
        return 0;
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }

    public int setAvatarRole(MTBAvatarRole r6) {
        StringBuilder r0 = new StringBuilder();
        r0.append("DisplayIndex ");
        r0.append(this.mDisplayIndex);
        r0.append(" setAvatarRole : ");
        r0.append(r6);
        r0.append(", uid: ");
        if (r6 == null) goto L5;
        String r1 = r6.getUid();
    L6:
        r0.append(r1);
        MetaBoltLog.info("MTBAvatarView", r0.toString());
        if (r6 == null) goto L18;
        if ((r6 instanceof MTBAvatarRoleImpl) == false) goto L14;
        MTBAvatarRoleImpl r2 = (MTBAvatarRoleImpl) r6;
        MTBAvatarView r3 = r2.getAvatarViewRef();
        if (r3 == null) goto L13;
        r3.checkAndRemoveRoleRef(r6.getUid());
        r3.refresh();
    L13:
        WeakReference<MTBAvatarRoleImpl> r4 = new WeakReference(r2);
        this.mAvatarRoleRef = r4;
        r4.get().setAvatarViewRef(this);
    L14:
        this.mUid = r6.getUid();
        HashMap r7 = new HashMap();
        r7.put("displayIndex", Integer.valueOf(this.mDisplayIndex));
        r7.put("uid", this.mUid);
        int r8 = UnityMessageUtil.instance().syncCallUnity(15, r7);
        if (r8 == 0) goto L22;
        return r8;
    L22:
        return r8;
    L18:
        if (TextUtils.isEmpty(this.mUid) == false) goto L20;
        return 0;
    L20:
        HashMap r9 = new HashMap();
        r9.put("displayIndex", Integer.valueOf(this.mDisplayIndex));
        r9.put("uid", this.mUid);
        return UnityMessageUtil.instance().syncCallUnity(16, r9);
    L5:
        r1 = "empty.";
        goto L6
    }

    public void setShowOnTop(boolean r2) {
        ResizeableSurfaceView r0 = this.mSurfaceView;
        if (r0 != null) goto L5;
        return;
    L5:
        r0.setZOrderMediaOverlay(r2);
        this.mSurfaceView.setZOrderOnTop(r2);
    }

    @Override // android.view.View
    public void setVisibility(int r2) {
        super.setVisibility(r2);
        ResizeableSurfaceView r0 = this.mSurfaceView;
        if (r0 == null) goto L6;
        r0.setVisibility(r2);
        return;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder r4, int r5, int r6, int r7) {
        MetaBoltLog.info("MTBAvatarView", "surfaceChanged width: " + r6 + " height: " + r7 + " holder: " + r4);
        if (this.mDisplayIndex == (-1)) goto L12;
        JSONObject r8 = new JSONObject();     // Catch: Exception -> L6
        r8.put("displayIndex", this.mDisplayIndex);     // Catch: Exception -> L6
        r8.put("width", r6);     // Catch: Exception -> L6
        r8.put("height", r7);     // Catch: Exception -> L6
        UnityMessageUtil.instance().asyncCallUnity(19, r8);     // Catch: Exception -> L6
    L8:
        this.mDisplaySurface = r4.getSurface();
        UnityPlayerMgr.instance().displayChanged(this.mDisplayIndex, this.mDisplaySurface);
        MetaBoltLog.info("MTBAvatarView", "UpdateUnitySurface updateDisplayInternal, onSurfaceTextureAvailable index: " + this.mDisplayIndex + ", Available: " + this.mDisplaySurface.isValid());
        DisplayIndexAllocator.instance().notifyDisplayUpdated(this.mDisplayIndex);
        this.mAvatarSurfaceWidth = r6;
        this.mAvatarSurfaceHeight = r7;
        return;
    L6:
        e = move-exception;
        MetaBoltLog.error("MTBAvatarView", e.getMessage());
        goto L8
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder r3) {
        MetaBoltLog.info("MTBAvatarView", "surfaceCreated holder: " + r3 + " DisplayIndex: " + this.mDisplayIndex);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder r3) {
        MetaBoltLog.info("MTBAvatarView", "surfaceDestroyed index:" + this.mDisplayIndex);
        this.mAvatarSurfaceWidth = 0;
        this.mAvatarSurfaceHeight = 0;
        if (this.mDisplayIndex != (-1)) goto L5;
        MetaBoltLog.warn("MTBAvatarView", "onSurfaceTextureSizeChanged error, mDisplayIndex is -1");
        return;
    L5:
        DisplayIndexAllocator.instance().notifyDisplayUpdated(this.mDisplayIndex);
    }
}
