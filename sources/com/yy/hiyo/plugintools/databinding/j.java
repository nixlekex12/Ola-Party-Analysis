package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    private j(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYImageView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static j a(@NonNull View r8) {
        int r0 = R.id.bgImg;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.bgImg);
        if (r4 == null) goto L13;
        r0 = R.id.contentTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.contentTv);
        if (r5 == null) goto L13;
        r0 = R.id.countDownTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.countDownTv);
        if (r6 == null) goto L13;
        r0 = R.id.playsImg;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.playsImg);
        if (r7 == null) goto L13;
        return new j(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_count_down_anim_view, r2);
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
