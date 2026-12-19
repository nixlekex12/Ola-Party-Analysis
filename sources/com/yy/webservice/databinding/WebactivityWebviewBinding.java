package com.yy.webservice.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.a;
import androidx.viewbinding.b;
import com.handmark.pulltorefresh.library.PullToRefreshWebView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes10.dex */
public final class WebactivityWebviewBinding implements a {

    @NonNull
    public final YYLinearLayout progress;

    @NonNull
    public final YYProgressBar progressBar;

    @NonNull
    public final YYTextView progressLabel;

    @NonNull
    public final PullToRefreshWebView ptrWebview;

    @NonNull
    public final YYPlaceHolderView pvBottomOther;

    @NonNull
    private final YYConstraintLayout rootView;

    @NonNull
    public final YYFrameLayout statusLayout;

    @NonNull
    public final YYView webviewDrag;

    private WebactivityWebviewBinding(@NonNull YYConstraintLayout r1, @NonNull YYLinearLayout r2, @NonNull YYProgressBar r3, @NonNull YYTextView r4, @NonNull PullToRefreshWebView r5, @NonNull YYPlaceHolderView r6, @NonNull YYFrameLayout r7, @NonNull YYView r8) {
        this.rootView = r1;
        this.progress = r2;
        this.progressBar = r3;
        this.progressLabel = r4;
        this.ptrWebview = r5;
        this.pvBottomOther = r6;
        this.statusLayout = r7;
        this.webviewDrag = r8;
    }

    @NonNull
    public static WebactivityWebviewBinding bind(@NonNull View r11) {
        int r0 = R.id.progress;
        YYLinearLayout r4 = (YYLinearLayout) b.a(r11, R.id.progress);
        if (r4 == null) goto L19;
        r0 = R.id.progress_bar;
        YYProgressBar r5 = (YYProgressBar) b.a(r11, R.id.progress_bar);
        if (r5 == null) goto L19;
        r0 = R.id.progress_label;
        YYTextView r6 = (YYTextView) b.a(r11, R.id.progress_label);
        if (r6 == null) goto L19;
        r0 = R.id.ptr_webview;
        PullToRefreshWebView r7 = (PullToRefreshWebView) b.a(r11, R.id.ptr_webview);
        if (r7 == null) goto L19;
        r0 = R.id.pvBottomOther;
        YYPlaceHolderView r8 = (YYPlaceHolderView) b.a(r11, R.id.pvBottomOther);
        if (r8 == null) goto L19;
        r0 = R.id.status_layout;
        YYFrameLayout r9 = (YYFrameLayout) b.a(r11, R.id.status_layout);
        if (r9 == null) goto L19;
        r0 = R.id.webview_drag;
        YYView r10 = (YYView) b.a(r11, R.id.webview_drag);
        if (r10 == null) goto L19;
        return new WebactivityWebviewBinding((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static WebactivityWebviewBinding inflate(@NonNull LayoutInflater r2) {
        return inflate(r2, null, false);
    }

    @NonNull
    public static WebactivityWebviewBinding inflate(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.webactivity_webview, r3, false);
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
    public YYConstraintLayout getRoot() {
        return this.rootView;
    }
}
