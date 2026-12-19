package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class c0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYImageView c;

    private c0(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull YYImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static c0 a(@NonNull View r3) {
        int r0 = R.id.myInfluenceIv;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r3, R.id.myInfluenceIv);
        if (r1 == null) goto L9;
        r0 = R.id.rightTopSearchV;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.rightTopSearchV);
        if (r2 == null) goto L9;
        return new c0(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_discover_tab_title, r2);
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
