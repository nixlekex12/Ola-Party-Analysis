package com.yy.hiyo.ktvtool.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYEditText i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final YYTextView m;

    private q(@NonNull YYLinearLayout r1, @NonNull RecycleImageView r2, @NonNull RecycleImageView r3, @NonNull RoundImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull RecycleImageView r7, @NonNull YYEditText r8, @NonNull YYTextView r9, @NonNull YYTextView r10, @NonNull RecycleImageView r11, @NonNull YYTextView r12) {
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
    }

    @NonNull
    public static q a(@NonNull View r15) {
        int r0 = R.id.closeIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.closeIv);
        if (r4 == null) goto L27;
        r0 = R.id.coverBgIv;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.coverBgIv);
        if (r5 == null) goto L27;
        r0 = R.id.coverIv;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r15, R.id.coverIv);
        if (r6 == null) goto L27;
        r0 = R.id.introTv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.introTv);
        if (r7 == null) goto L27;
        r0 = R.id.make_mv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.make_mv);
        if (r8 == null) goto L27;
        r0 = R.id.playIv;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.playIv);
        if (r9 == null) goto L27;
        r0 = R.id.shareEt;
        YYEditText r10 = (YYEditText) androidx.viewbinding.b.a(r15, R.id.shareEt);
        if (r10 == null) goto L27;
        r0 = R.id.shareTv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.shareTv);
        if (r11 == null) goto L27;
        r0 = R.id.singerTv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.singerTv);
        if (r12 == null) goto L27;
        r0 = R.id.songBgIv;
        RecycleImageView r13 = (RecycleImageView) androidx.viewbinding.b.a(r15, R.id.songBgIv);
        if (r13 == null) goto L27;
        r0 = R.id.songTv;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.songTv);
        if (r14 == null) goto L27;
        return new q((YYLinearLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_ktv_record_complete, r3, false);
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
