package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.hiyo.im.view.MiniPostView;

/* JADX INFO: loaded from: classes9.dex */
public final class i0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final MiniPostView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    private i0(@NonNull View r1, @NonNull MiniPostView r2, @NonNull YYImageView r3, @NonNull YYImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static i0 a(@NonNull View r4) {
        int r0 = R.id.miniPostview;
        MiniPostView r1 = (MiniPostView) androidx.viewbinding.b.a(r4, R.id.miniPostview);
        if (r1 == null) goto L11;
        r0 = R.id.postCloseIv;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.postCloseIv);
        if (r2 == null) goto L11;
        r0 = R.id.postReplyIv;
        YYImageView r3 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.postReplyIv);
        if (r3 == null) goto L11;
        return new i0(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_im_post_quote, r2);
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
