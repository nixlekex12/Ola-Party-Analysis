package com.yy.webservice.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.a;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes10.dex */
public final class WaWebviewLoadingBinding implements a {

    @NonNull
    public final YYRelativeLayout loadingContainer;

    @NonNull
    public final YYRelativeLayout loadingFragment;

    @NonNull
    private final YYRelativeLayout rootView;

    @NonNull
    public final YYSvgaImageView svgaLoadingProgress;

    private WaWebviewLoadingBinding(@NonNull YYRelativeLayout r1, @NonNull YYRelativeLayout r2, @NonNull YYRelativeLayout r3, @NonNull YYSvgaImageView r4) {
        this.rootView = r1;
        this.loadingContainer = r2;
        this.loadingFragment = r3;
        this.svgaLoadingProgress = r4;
    }

    @NonNull
    public static WaWebviewLoadingBinding bind(@NonNull View r4) {
        int r0 = R.id.loading_container;
        YYRelativeLayout r1 = (YYRelativeLayout) b.a(r4, R.id.loading_container);
        if (r1 == null) goto L10;
        YYRelativeLayout r2 = (YYRelativeLayout) r4;
        YYSvgaImageView r3 = (YYSvgaImageView) b.a(r4, R.id.svga_loading_progress);
        if (r3 != null) goto L7;
        r0 = R.id.svga_loading_progress;
        goto L10
    L7:
        return new WaWebviewLoadingBinding(r2, r1, r2, r3);
    L10:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static WaWebviewLoadingBinding inflate(@NonNull LayoutInflater r2) {
        return inflate(r2, null, false);
    }

    @NonNull
    public static WaWebviewLoadingBinding inflate(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.wa_webview_loading, r3, false);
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
    public YYRelativeLayout getRoot() {
        return this.rootView;
    }
}
