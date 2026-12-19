package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.hago.android.discover.modules.ranklist.v1.banner.RankListBannerView;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RankListBannerView b;

    private x(@NonNull View r1, @NonNull RankListBannerView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static x a(@NonNull View r2) {
        RankListBannerView r1 = (RankListBannerView) androidx.viewbinding.b.a(r2, R.id.bannerView);
        if (r1 == null) goto L7;
        return new x(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.bannerView)));
    }

    @NonNull
    public static x b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_discover_rank_list_v1, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
