package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class n5 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final RecycleImageView g;

    private n5(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5, @NonNull RecycleImageView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static n5 a(@NonNull View r9) {
        int r0 = R.id.bg_red_dot;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.bg_red_dot);
        if (r4 == null) goto L15;
        r0 = R.id.icon_bg_view;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.icon_bg_view);
        if (r5 == null) goto L15;
        r0 = R.id.icon_msg_notice;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.icon_msg_notice);
        if (r6 == null) goto L15;
        r0 = R.id.mTvNotice;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.mTvNotice);
        if (r7 == null) goto L15;
        r0 = R.id.red_dot;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r9, R.id.red_dot);
        if (r8 == null) goto L15;
        return new n5(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n5 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_family_notice_msg_btn, r2);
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
