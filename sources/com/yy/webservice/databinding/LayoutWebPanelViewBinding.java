package com.yy.webservice.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.a;
import androidx.viewbinding.b;
import com.live.party.R;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes10.dex */
public final class LayoutWebPanelViewBinding implements a {

    @NonNull
    public final YYPlaceHolderView bottomBanner;

    @NonNull
    public final YYLinearLayout progress;

    @NonNull
    public final YYProgressBar progressBar;

    @NonNull
    public final YYTextView progressLabel;

    @NonNull
    public final YYPlaceHolderView pvWebView;

    @NonNull
    public final SmartRefreshLayout refreshLayout;

    @NonNull
    private final SmartRefreshLayout rootView;

    @NonNull
    public final YYFrameLayout statusLayout;

    @NonNull
    public final YYPlaceHolderView topBanner;

    private LayoutWebPanelViewBinding(@NonNull SmartRefreshLayout r1, @NonNull YYPlaceHolderView r2, @NonNull YYLinearLayout r3, @NonNull YYProgressBar r4, @NonNull YYTextView r5, @NonNull YYPlaceHolderView r6, @NonNull SmartRefreshLayout r7, @NonNull YYFrameLayout r8, @NonNull YYPlaceHolderView r9) {
        this.rootView = r1;
        this.bottomBanner = r2;
        this.progress = r3;
        this.progressBar = r4;
        this.progressLabel = r5;
        this.pvWebView = r6;
        this.refreshLayout = r7;
        this.statusLayout = r8;
        this.topBanner = r9;
    }

    @NonNull
    public static LayoutWebPanelViewBinding bind(@NonNull View r12) {
        int r0 = R.id.bottomBanner;
        YYPlaceHolderView r4 = (YYPlaceHolderView) b.a(r12, R.id.bottomBanner);
        if (r4 == null) goto L19;
        r0 = R.id.progress;
        YYLinearLayout r5 = (YYLinearLayout) b.a(r12, R.id.progress);
        if (r5 == null) goto L19;
        r0 = R.id.progress_bar;
        YYProgressBar r6 = (YYProgressBar) b.a(r12, R.id.progress_bar);
        if (r6 == null) goto L19;
        r0 = R.id.progress_label;
        YYTextView r7 = (YYTextView) b.a(r12, R.id.progress_label);
        if (r7 == null) goto L19;
        r0 = R.id.pvWebView;
        YYPlaceHolderView r8 = (YYPlaceHolderView) b.a(r12, R.id.pvWebView);
        if (r8 == null) goto L19;
        SmartRefreshLayout r9 = (SmartRefreshLayout) r12;
        r0 = R.id.status_layout;
        YYFrameLayout r10 = (YYFrameLayout) b.a(r12, R.id.status_layout);
        if (r10 == null) goto L19;
        r0 = R.id.topBanner;
        YYPlaceHolderView r11 = (YYPlaceHolderView) b.a(r12, R.id.topBanner);
        if (r11 == null) goto L19;
        return new LayoutWebPanelViewBinding(r9, r4, r5, r6, r7, r8, r9, r10, r11);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static LayoutWebPanelViewBinding inflate(@NonNull LayoutInflater r2) {
        return inflate(r2, null, false);
    }

    @NonNull
    public static LayoutWebPanelViewBinding inflate(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_web_panel_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return bind(r5);
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return getRoot();
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public SmartRefreshLayout getRoot() {
        return this.rootView;
    }
}
