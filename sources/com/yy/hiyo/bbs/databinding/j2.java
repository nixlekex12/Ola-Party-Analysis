package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class j2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    private j2(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static j2 a(@NonNull View r3) {
        int r0 = R.id.iv_post;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r3, R.id.iv_post);
        if (r1 == null) goto L9;
        r0 = R.id.iv_post_unlock_tips;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r3, R.id.iv_post_unlock_tips);
        if (r2 == null) goto L9;
        return new j2(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.me_view_entrance, r2);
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
