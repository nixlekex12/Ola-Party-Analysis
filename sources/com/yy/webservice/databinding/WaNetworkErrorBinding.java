package com.yy.webservice.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.a;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;

/* JADX INFO: loaded from: classes10.dex */
public final class WaNetworkErrorBinding implements a {

    @NonNull
    public final YYImageView netErrIcon;

    @NonNull
    private final YYRelativeLayout rootView;

    private WaNetworkErrorBinding(@NonNull YYRelativeLayout r1, @NonNull YYImageView r2) {
        this.rootView = r1;
        this.netErrIcon = r2;
    }

    @NonNull
    public static WaNetworkErrorBinding bind(@NonNull View r2) {
        YYImageView r1 = (YYImageView) b.a(r2, R.id.net_err_icon);
        if (r1 == null) goto L7;
        return new WaNetworkErrorBinding((YYRelativeLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.net_err_icon)));
    }

    @NonNull
    public static WaNetworkErrorBinding inflate(@NonNull LayoutInflater r2) {
        return inflate(r2, null, false);
    }

    @NonNull
    public static WaNetworkErrorBinding inflate(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.wa_network_error, r3, false);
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
