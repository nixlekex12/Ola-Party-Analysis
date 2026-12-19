package com.yy.webservice.webwindow;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.framework.core.ui.svga.i;

/* JADX INFO: loaded from: classes10.dex */
public class StatusLayout {
    private ViewGroup mContainer;
    private View mLoadingView;
    private View mNetErrorView;
    private SVGAImageView mProgress;
    private View.OnClickListener mRefreshListener;

    public StatusLayout(ViewGroup r1) {
        this.mContainer = r1;
    }

    static /* synthetic */ SVGAImageView access$000(StatusLayout r0) {
        return r0.mProgress;
    }

    public void hideStatusView() {
        View r0 = this.mNetErrorView;
        if (r0 == null) goto L5;
        this.mContainer.removeView(r0);
        this.mNetErrorView = null;
    L5:
        View r1 = this.mLoadingView;
        if (r1 == null) goto L9;
        this.mContainer.removeView(r1);
        this.mLoadingView = null;
        return;
    }

    public void refresh() {
        View.OnClickListener r0 = this.mRefreshListener;
        if (r0 == null) goto L6;
        r0.onClick(this.mContainer);
        return;
    }

    public void setRefreshListener(View.OnClickListener r1) {
        this.mRefreshListener = r1;
    }

    public void showLoading() {
        View r0 = this.mLoadingView;
        if (r0 == null) goto L5;
        this.mContainer.removeView(r0);
    L5:
        View r1 = LayoutInflater.from(this.mContainer.getContext()).inflate(R.layout.wa_webview_loading, this.mContainer, false);
        this.mProgress = (SVGAImageView) r1.findViewById(R.id.svga_loading_progress);
        this.mContainer.addView(r1);
        this.mLoadingView = r1;
        i.l(this.mProgress, "loading.svga", new AnonymousClass1(this));
    }

    public void showNetError() {
        View r0 = this.mNetErrorView;
        if (r0 == null) goto L5;
        this.mContainer.removeView(r0);
    L5:
        View r1 = LayoutInflater.from(this.mContainer.getContext()).inflate(R.layout.wa_network_error, this.mContainer, false);
        r1.setOnClickListener(this.mRefreshListener);
        this.mContainer.addView(r1);
        this.mNetErrorView = r1;
    }
}
