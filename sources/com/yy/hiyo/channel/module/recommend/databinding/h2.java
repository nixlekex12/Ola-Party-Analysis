package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class h2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    private h2(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull YYTextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static h2 a(@NonNull View r3) {
        int r0 = R.id.ivFlag;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r3, R.id.ivFlag);
        if (r1 == null) goto L9;
        r0 = R.id.tvName;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r3, R.id.tvName);
        if (r2 == null) goto L9;
        return new h2(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.nation_filter_item_view, r2);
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
