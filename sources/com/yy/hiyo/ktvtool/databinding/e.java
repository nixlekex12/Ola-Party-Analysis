package com.yy.hiyo.ktvtool.databinding;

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
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes8.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYFrameLayout j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final YYTextView l;

    private e(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull RecycleImageView r5, @NonNull YYImageView r6, @NonNull YYImageView r7, @NonNull YYImageView r8, @NonNull YYFrameLayout r9, @NonNull YYConstraintLayout r10, @NonNull YYTextView r11) {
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
    public static e a(@NonNull View r14) {
        int r0 = R.id.iv_audio_effect;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.iv_audio_effect);
        if (r4 == null) goto L25;
        r0 = R.id.iv_choose_song;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.iv_choose_song);
        if (r5 == null) goto L25;
        r0 = R.id.iv_collapse;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.iv_collapse);
        if (r6 == null) goto L25;
        r0 = R.id.iv_down_stage;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r14, R.id.iv_down_stage);
        if (r7 == null) goto L25;
        r0 = R.id.iv_mute;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.iv_mute);
        if (r8 == null) goto L25;
        r0 = R.id.iv_skip;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.iv_skip);
        if (r9 == null) goto L25;
        r0 = R.id.iv_song_list;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.iv_song_list);
        if (r10 == null) goto L25;
        r0 = R.id.panel_container;
        YYFrameLayout r11 = (YYFrameLayout) androidx.viewbinding.b.a(r14, R.id.panel_container);
        if (r11 == null) goto L25;
        r0 = R.id.song_list_view;
        YYConstraintLayout r12 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.song_list_view);
        if (r12 == null) goto L25;
        r0 = R.id.tv_song_num;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.tv_song_num);
        if (r13 == null) goto L25;
        return new e((YYConstraintLayout) r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_ktv_3d_sing_panel_view, r3, false);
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
