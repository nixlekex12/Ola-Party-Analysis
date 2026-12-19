package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class g5 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private g5(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYTextView r3, @NonNull YYImageView r4, @NonNull RecycleImageView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static g5 a(@NonNull View r10) {
        int r0 = R.id.bg_level;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.bg_level);
        if (r4 == null) goto L17;
        r0 = R.id.btn_check;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.btn_check);
        if (r5 == null) goto L17;
        r0 = R.id.ic_close;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r10, R.id.ic_close);
        if (r6 == null) goto L17;
        r0 = R.id.icon_level;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r10, R.id.icon_level);
        if (r7 == null) goto L17;
        r0 = R.id.label_level;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.label_level);
        if (r8 == null) goto L17;
        r0 = R.id.title;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.title);
        if (r9 == null) goto L17;
        return new g5(r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g5 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.panel_family_upgrade, r2);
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
