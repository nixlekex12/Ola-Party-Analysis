package com.tradplus.crosspro.ui;

import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tradplus.ads.base.CommonUtil;

/* JADX INFO: loaded from: classes4.dex */
public class LoadingView {
    private ImageView mLoadingIv;
    private ViewGroup mRoot;

    class a implements Runnable {
        final /* synthetic */ LoadingView a;

        a(LoadingView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            LoadingView.access$000(this.a).setAlpha(1.0f);
            RotateAnimation r0 = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            r0.setDuration(1000);
            r0.setInterpolator(new LinearInterpolator());
            r0.setRepeatCount(-1);
            LoadingView.access$000(this.a).startAnimation(r0);
        }
    }

    class b implements Runnable {
        final /* synthetic */ LoadingView a;

        b(LoadingView r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            LoadingView.access$000(this.a).clearAnimation();
            LoadingView.access$000(this.a).setAlpha(0.0f);
            LoadingView.access$100(this.a).removeView(LoadingView.access$000(this.a));
        }
    }

    public LoadingView(ViewGroup r4) {
        this.mRoot = r4;
        ImageView r5 = new ImageView(this.mRoot.getContext());
        this.mLoadingIv = r5;
        r5.setId(CommonUtil.getResId(this.mRoot.getContext(), "cp_loading_id", "id"));
        this.mLoadingIv.setImageResource(CommonUtil.getResId(this.mRoot.getContext(), "cp_loading", "drawable"));
    }

    static /* synthetic */ ImageView access$000(LoadingView r0) {
        return r0.mLoadingIv;
    }

    static /* synthetic */ ViewGroup access$100(LoadingView r0) {
        return r0.mRoot;
    }

    private void addView() {
        ImageView r0 = this.mLoadingIv;
        if (r0 == null) goto L5;
        this.mRoot.removeView(r0);
    L5:
        int r1 = (int) TypedValue.applyDimension(1, 50.0f, this.mRoot.getResources().getDisplayMetrics());
        RelativeLayout.LayoutParams r2 = new RelativeLayout.LayoutParams(r1, r1);
        r2.addRule(13);
        this.mRoot.addView(this.mLoadingIv, r2);
    }

    public void hide() {
        if (this.mLoadingIv == null) goto L6;
        this.mRoot.post(new b(this));
        return;
    }

    public void startLoading() {
        addView();
        this.mLoadingIv.post(new a(this));
    }
}
