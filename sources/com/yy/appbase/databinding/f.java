package com.yy.appbase.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes5.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYView g;

    private f(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static f a(@NonNull View r9) {
        int r0 = R.id.ivChannel;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.ivChannel);
        if (r4 == null) goto L15;
        r0 = R.id.ivOpenBg;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.ivOpenBg);
        if (r5 == null) goto L15;
        r0 = R.id.ivOpenIcon;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.ivOpenIcon);
        if (r6 == null) goto L15;
        r0 = R.id.ivPost;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.ivPost);
        if (r7 == null) goto L15;
        r0 = R.id.viewBg;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r9, R.id.viewBg);
        if (r8 == null) goto L15;
        return new f(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_recommend_anim_entrance, r2);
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
