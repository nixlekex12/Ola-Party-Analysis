package com.yy.hiyo.channel.plugins.innerpk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    private b(@NonNull View r1, @NonNull YYView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static b a(@NonNull View r4) {
        int r0 = R.id.bg;
        YYView r1 = (YYView) androidx.viewbinding.b.a(r4, R.id.bg);
        if (r1 == null) goto L11;
        r0 = R.id.countDownIcon;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.countDownIcon);
        if (r2 == null) goto L11;
        r0 = R.id.iconInnerPk;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.iconInnerPk);
        if (r3 == null) goto L11;
        return new b(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_pk_start_view, r2);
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
