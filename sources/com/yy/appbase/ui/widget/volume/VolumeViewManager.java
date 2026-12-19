package com.yy.appbase.ui.widget.volume;

import android.view.ViewGroup;
import com.yy.base.taskexecutor.u;

/* JADX INFO: loaded from: classes5.dex */
public final enum VolumeViewManager extends Enum<VolumeViewManager> {
    private static final /* synthetic */ VolumeViewManager[] $VALUES = null;
    public static final VolumeViewManager INSTANCE = null;
    private Runnable mHideVolumeRunnable;
    private GameVolumeView mPKGameVolumeView;

    class a implements Runnable {
        final /* synthetic */ VolumeViewManager a;

        a(VolumeViewManager r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            VolumeViewManager.access$000(this.a);
        }
    }

    static {
        VolumeViewManager r0 = new VolumeViewManager("INSTANCE", 0);
        INSTANCE = r0;
        $VALUES = new VolumeViewManager[]{r0};
    }

    private VolumeViewManager(String r1, int r2) {
        super(r1, r2);
    }

    static /* synthetic */ void access$000(VolumeViewManager r0) {
        r0.hideVolumeView();
    }

    private void hideVolumeView() {
        GameVolumeView r0 = this.mPKGameVolumeView;
        if (r0 != null) goto L5;
    L8:
        Runnable r1 = this.mHideVolumeRunnable;
        if (r1 == null) goto L11;
        u.Y(r1);
    L11:
        this.mPKGameVolumeView = null;
        this.mHideVolumeRunnable = null;
        return;
    L5:
        if ((r0.getParent() instanceof ViewGroup) == false) goto L7;
        ((ViewGroup) this.mPKGameVolumeView.getParent()).removeView(this.mPKGameVolumeView);
    L7:
        this.mPKGameVolumeView.setVisibility(8);
        goto L8
    }

    private void prepareHideVolumeRunnable() {
        Runnable r0 = this.mHideVolumeRunnable;
        if (r0 == null) goto L6;
        u.Y(r0);
    L6:
        if (this.mHideVolumeRunnable != null) goto L8;
        this.mHideVolumeRunnable = new a(this);
    L8:
        u.X(this.mHideVolumeRunnable, 3000);
    }

    public static VolumeViewManager valueOf(String r1) {
        return (VolumeViewManager) Enum.valueOf(VolumeViewManager.class, r1);
    }

    public static VolumeViewManager[] values() {
        return (VolumeViewManager[]) $VALUES.clone();
    }

    public void showVolumeView(ViewGroup r3, boolean r4, int r5) {
        if (this.mPKGameVolumeView != null) goto L6;
        GameVolumeView r0 = new GameVolumeView(r3.getContext());
        this.mPKGameVolumeView = r0;
        r0.setClickable(true);
    L6:
        if (this.mPKGameVolumeView.getParent() != r3) goto L8;
    L11:
        this.mPKGameVolumeView.setDirection(r4);
        this.mPKGameVolumeView.setType(r5);
        if (this.mPKGameVolumeView.getVisibility() == 0) goto L14;
        this.mPKGameVolumeView.setVisibility(0);
    L14:
        prepareHideVolumeRunnable();
        return;
    L8:
        if ((this.mPKGameVolumeView.getParent() instanceof ViewGroup) == false) goto L10;
        ((ViewGroup) this.mPKGameVolumeView.getParent()).removeView(this.mPKGameVolumeView);
    L10:
        r3.addView(this.mPKGameVolumeView);
        goto L11
    }
}
