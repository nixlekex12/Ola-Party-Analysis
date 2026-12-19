package com.yy.webservice.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.a;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.webservice.webwindow.webview.base.YYWebView;
import com.yy.weight.rclayout.RCRelativeLayout;

/* JADX INFO: loaded from: classes10.dex */
public final class LayoutWebDialogStyleBinding implements a {

    @NonNull
    public final RCRelativeLayout container;

    @NonNull
    private final YYConstraintLayout rootView;

    @NonNull
    public final YYFrameLayout statusContainer;

    @NonNull
    public final YYWebView webview;

    private LayoutWebDialogStyleBinding(@NonNull YYConstraintLayout r1, @NonNull RCRelativeLayout r2, @NonNull YYFrameLayout r3, @NonNull YYWebView r4) {
        this.rootView = r1;
        this.container = r2;
        this.statusContainer = r3;
        this.webview = r4;
    }

    @NonNull
    public static LayoutWebDialogStyleBinding bind(@NonNull View r4) {
        int r0 = R.id.container;
        RCRelativeLayout r1 = (RCRelativeLayout) b.a(r4, R.id.container);
        if (r1 == null) goto L11;
        r0 = R.id.statusContainer;
        YYFrameLayout r2 = (YYFrameLayout) b.a(r4, R.id.statusContainer);
        if (r2 == null) goto L11;
        r0 = R.id.webview;
        YYWebView r3 = (YYWebView) b.a(r4, R.id.webview);
        if (r3 == null) goto L11;
        return new LayoutWebDialogStyleBinding((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static LayoutWebDialogStyleBinding inflate(@NonNull LayoutInflater r2) {
        return inflate(r2, null, false);
    }

    @NonNull
    public static LayoutWebDialogStyleBinding inflate(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_web_dialog_style, r3, false);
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
