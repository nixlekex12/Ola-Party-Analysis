package com.yy.hiyo.relation.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private a(@NonNull YYConstraintLayout r1, @NonNull YYTextView r2, @NonNull YYTextView r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static a a(@NonNull View r12) {
        int r0 = R.id.btnConfirm;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.btnConfirm);
        if (r4 == null) goto L21;
        r0 = R.id.btnMore;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.btnMore);
        if (r5 == null) goto L21;
        r0 = R.id.ivChat;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.ivChat);
        if (r6 == null) goto L21;
        r0 = R.id.ivClose;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.ivClose);
        if (r7 == null) goto L21;
        r0 = R.id.ivGame;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.ivGame);
        if (r8 == null) goto L21;
        r0 = R.id.ivVoice;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.ivVoice);
        if (r9 == null) goto L21;
        r0 = R.id.tvSubTitle;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvSubTitle);
        if (r10 == null) goto L21;
        r0 = R.id.tvTitle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tvTitle);
        if (r11 == null) goto L21;
        return new a((YYConstraintLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.friend_symbol_func_guide_dialog, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
