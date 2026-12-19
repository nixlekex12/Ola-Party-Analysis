package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.hago.android.discover.modules.ranklist.v2.DiscoverRankListItemViewV2;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
public final class y implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final DiscoverRankListItemViewV2 b;

    @NonNull
    public final DiscoverRankListItemViewV2 c;

    private y(@NonNull View r1, @NonNull DiscoverRankListItemViewV2 r2, @NonNull DiscoverRankListItemViewV2 r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static y a(@NonNull View r3) {
        int r0 = R.id.firstItemView;
        DiscoverRankListItemViewV2 r1 = (DiscoverRankListItemViewV2) androidx.viewbinding.b.a(r3, R.id.firstItemView);
        if (r1 == null) goto L9;
        r0 = R.id.secondItemView;
        DiscoverRankListItemViewV2 r2 = (DiscoverRankListItemViewV2) androidx.viewbinding.b.a(r3, R.id.secondItemView);
        if (r2 == null) goto L9;
        return new y(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_discover_rank_list_v2, r2);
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
