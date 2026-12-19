package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.weight.reddot.RedDotNumView;

/* JADX INFO: loaded from: classes7.dex */
public final class o implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RedDotNumView d;

    private o(@NonNull View r1, @NonNull YYFrameLayout r2, @NonNull RecycleImageView r3, @NonNull RedDotNumView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static o a(@NonNull View r4) {
        int r0 = R.id.bgView;
        YYFrameLayout r1 = (YYFrameLayout) androidx.viewbinding.b.a(r4, R.id.bgView);
        if (r1 == null) goto L11;
        r0 = R.id.partyEntranceNormalIcon;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.partyEntranceNormalIcon);
        if (r2 == null) goto L11;
        r0 = R.id.tvRedDot;
        RedDotNumView r3 = (RedDotNumView) androidx.viewbinding.b.a(r4, R.id.tvRedDot);
        if (r3 == null) goto L11;
        return new o(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static o b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_party_entrance_v3, r2);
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
