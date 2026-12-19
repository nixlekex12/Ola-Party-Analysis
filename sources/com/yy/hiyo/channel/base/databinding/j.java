package com.yy.hiyo.channel.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    private j(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull YYTextView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static j a(@NonNull View r8) {
        int r0 = R.id.bgImage;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.bgImage);
        if (r4 == null) goto L13;
        r0 = R.id.clubNameTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.clubNameTv);
        if (r5 == null) goto L13;
        r0 = R.id.iconIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.iconIv);
        if (r6 == null) goto L13;
        r0 = R.id.levelTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.levelTv);
        if (r7 == null) goto L13;
        return new j(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static j b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_fans_badge_view, r2);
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
