package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.bbs.widget.BbsEditText;

/* JADX INFO: loaded from: classes6.dex */
public final class w0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final BbsEditText b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYConstraintLayout h;

    @NonNull
    public final YYLinearLayout i;

    @NonNull
    public final YYView j;

    @NonNull
    public final YYLinearLayout k;

    @NonNull
    public final YYRecyclerView l;

    @NonNull
    public final YYView m;

    @NonNull
    public final YYView n;

    private w0(@NonNull YYLinearLayout r1, @NonNull BbsEditText r2, @NonNull YYFrameLayout r3, @NonNull RecycleImageView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYConstraintLayout r7, @NonNull YYLinearLayout r8, @NonNull YYView r9, @NonNull YYLinearLayout r10, @NonNull YYRecyclerView r11, @NonNull YYView r12, @NonNull YYView r13) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
        this.l = r11;
        this.m = r12;
        this.n = r13;
    }

    @NonNull
    public static w0 a(@NonNull View r17) {
        int r1 = R.id.et_msg;
        BbsEditText r5 = (BbsEditText) androidx.viewbinding.b.a(r17, R.id.et_msg);
        if (r5 == null) goto L29;
        r1 = R.id.fl_send_btn;
        YYFrameLayout r6 = (YYFrameLayout) androidx.viewbinding.b.a(r17, R.id.fl_send_btn);
        if (r6 == null) goto L29;
        r1 = R.id.iv_at;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.iv_at);
        if (r7 == null) goto L29;
        r1 = R.id.iv_emoji;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.iv_emoji);
        if (r8 == null) goto L29;
        r1 = R.id.iv_send;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.iv_send);
        if (r9 == null) goto L29;
        r1 = R.id.layout_emoji;
        YYConstraintLayout r10 = (YYConstraintLayout) androidx.viewbinding.b.a(r17, R.id.layout_emoji);
        if (r10 == null) goto L29;
        r1 = R.id.layout_inputting;
        YYLinearLayout r11 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.layout_inputting);
        if (r11 == null) goto L29;
        r1 = R.id.ll_emoji_bottom;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r17, R.id.ll_emoji_bottom);
        if (r12 == null) goto L29;
        r1 = R.id.ll_emoji_content;
        YYLinearLayout r13 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.ll_emoji_content);
        if (r13 == null) goto L29;
        r1 = R.id.rv_quick_msg;
        YYRecyclerView r14 = (YYRecyclerView) androidx.viewbinding.b.a(r17, R.id.rv_quick_msg);
        if (r14 == null) goto L29;
        r1 = R.id.view_else;
        YYView r15 = (YYView) androidx.viewbinding.b.a(r17, R.id.view_else);
        if (r15 == null) goto L29;
        r1 = R.id.view_emoji_top;
        YYView r16 = (YYView) androidx.viewbinding.b.a(r17, R.id.view_emoji_top);
        if (r16 == null) goto L29;
        return new w0((YYLinearLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static w0 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static w0 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_input_dialog_bbs, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
