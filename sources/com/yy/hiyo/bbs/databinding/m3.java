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
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.bbs.bussiness.musiclist.ui.KtvMusicBarrageShowView;

/* JADX INFO: loaded from: classes6.dex */
public final class m3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final KtvMusicBarrageShowView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYFrameLayout f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    @NonNull
    public final YYFrameLayout k;

    @NonNull
    public final YYRecyclerView l;

    private m3(@NonNull YYConstraintLayout r1, @NonNull RecycleImageView r2, @NonNull KtvMusicBarrageShowView r3, @NonNull RecycleImageView r4, @NonNull YYFrameLayout r5, @NonNull RecycleImageView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYTextView r9, @NonNull YYFrameLayout r10, @NonNull YYRecyclerView r11) {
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
    }

    @NonNull
    public static m3 a(@NonNull View r14) {
        int r0 = R.id.musicAlphaCover;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.musicAlphaCover);
        if (r4 == null) goto L25;
        r0 = R.id.musicBarrage;
        KtvMusicBarrageShowView r5 = (KtvMusicBarrageShowView) androidx.viewbinding.b.a(r14, R.id.musicBarrage);
        if (r5 == null) goto L25;
        r0 = R.id.musicCover;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.musicCover);
        if (r6 == null) goto L25;
        r0 = R.id.musicHelpShare;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r14, R.id.musicHelpShare);
        if (r7 == null) goto L25;
        r0 = R.id.musicListBack;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.musicListBack);
        if (r8 == null) goto L25;
        r0 = R.id.musicListSingerName;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.musicListSingerName);
        if (r9 == null) goto L25;
        r0 = R.id.musicListSongName;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.musicListSongName);
        if (r10 == null) goto L25;
        r0 = R.id.musicListTitle;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.musicListTitle);
        if (r11 == null) goto L25;
        r0 = R.id.musicListTop;
        YYFrameLayout r12 = (YYFrameLayout) androidx.viewbinding.b.a(r14, R.id.musicListTop);
        if (r12 == null) goto L25;
        r0 = R.id.musicListView;
        YYRecyclerView r13 = (YYRecyclerView) androidx.viewbinding.b.a(r14, R.id.musicListView);
        if (r13 == null) goto L25;
        return new m3((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static m3 c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static m3 d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_ktv_music_list, r3, false);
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
