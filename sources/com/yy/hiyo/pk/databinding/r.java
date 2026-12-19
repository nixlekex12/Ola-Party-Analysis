package com.yy.hiyo.pk.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYProgressBar b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final CircleImageView j;

    private r(@NonNull View r1, @NonNull YYProgressBar r2, @NonNull YYTextView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull CircleImageView r9) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
    }

    @NonNull
    public static r a(@NonNull View r12) {
        int r0 = R.id.cur_level_progress_bar;
        YYProgressBar r4 = (YYProgressBar) androidx.viewbinding.b.a(r12, R.id.cur_level_progress_bar);
        if (r4 == null) goto L21;
        r0 = R.id.cur_level_progress_tv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.cur_level_progress_tv);
        if (r5 == null) goto L21;
        r0 = R.id.level_cur_medal_iv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.level_cur_medal_iv);
        if (r6 == null) goto L21;
        r0 = R.id.level_cur_medal_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.level_cur_medal_tv);
        if (r7 == null) goto L21;
        r0 = R.id.level_next_medal_iv;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.level_next_medal_iv);
        if (r8 == null) goto L21;
        r0 = R.id.level_next_medal_tv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.level_next_medal_tv);
        if (r9 == null) goto L21;
        r0 = R.id.level_progress_tips_tv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.level_progress_tips_tv);
        if (r10 == null) goto L21;
        r0 = R.id.level_user_header_iv;
        CircleImageView r11 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.level_user_header_iv);
        if (r11 == null) goto L21;
        return new r(r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_pk_level_user_info, r2);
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
