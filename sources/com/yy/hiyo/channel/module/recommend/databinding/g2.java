package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class g2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    private g2(@NonNull View r1, @NonNull RecycleImageView r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static g2 a(@NonNull View r2) {
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r2, R.id.ivArrow);
        if (r1 == null) goto L7;
        return new g2(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.ivArrow)));
    }

    @NonNull
    public static g2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.nation_filter_fold_view, r2);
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
