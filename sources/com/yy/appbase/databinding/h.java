package com.yy.appbase.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    private h(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static h a(@NonNull View r4) {
        int r0 = R.id.iv_channel;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.iv_channel);
        if (r1 == null) goto L11;
        r0 = R.id.iv_post;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.iv_post);
        if (r2 == null) goto L11;
        r0 = R.id.iv_post_unlock_tips;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.iv_post_unlock_tips);
        if (r3 == null) goto L11;
        return new h(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_entrance, r2);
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
