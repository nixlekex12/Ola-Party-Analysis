package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes8.dex */
public final class z implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final YYImageView c;

    private z(@NonNull View r1, @NonNull YYRecyclerView r2, @NonNull YYImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static z a(@NonNull View r3) {
        int r0 = R.id.helper_content_rv;
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r3, R.id.helper_content_rv);
        if (r1 == null) goto L9;
        r0 = R.id.helper_nav_back_iv;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.helper_nav_back_iv);
        if (r2 == null) goto L9;
        return new z(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static z b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_pk_helper_content, r2);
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
