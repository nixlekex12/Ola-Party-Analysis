package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class w3 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYLinearLayout g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYRecyclerView i;

    @NonNull
    public final CommonStatusLayout j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    private w3(@NonNull YYLinearLayout r1, @NonNull YYView r2, @NonNull YYImageView r3, @NonNull YYLinearLayout r4, @NonNull YYLinearLayout r5, @NonNull YYLinearLayout r6, @NonNull YYLinearLayout r7, @NonNull YYRecyclerView r8, @NonNull CommonStatusLayout r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYTextView r15) {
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
        this.o = r14;
        this.p = r15;
    }

    @NonNull
    public static w3 a(@NonNull View r19) {
        int r1 = R.id.divider_search;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r19, R.id.divider_search);
        if (r5 == null) goto L31;
        r1 = R.id.iv_back;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r19, R.id.iv_back);
        if (r6 == null) goto L31;
        r1 = R.id.layout_add_music;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r19, R.id.layout_add_music);
        if (r7 == null) goto L31;
        r1 = R.id.layout_selectall;
        YYLinearLayout r8 = (YYLinearLayout) androidx.viewbinding.b.a(r19, R.id.layout_selectall);
        if (r8 == null) goto L31;
        r1 = R.id.playlist_content;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r19, R.id.playlist_content);
        if (r9 == null) goto L31;
        YYLinearLayout r10 = (YYLinearLayout) r19;
        r1 = R.id.rv_playlist;
        YYRecyclerView r11 = (YYRecyclerView) androidx.viewbinding.b.a(r19, R.id.rv_playlist);
        if (r11 == null) goto L31;
        r1 = R.id.status_layout;
        CommonStatusLayout r12 = (CommonStatusLayout) androidx.viewbinding.b.a(r19, R.id.status_layout);
        if (r12 == null) goto L31;
        r1 = R.id.tv_add_music;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_add_music);
        if (r13 == null) goto L31;
        r1 = R.id.tv_delete;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_delete);
        if (r14 == null) goto L31;
        r1 = R.id.tv_edit;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_edit);
        if (r15 == null) goto L31;
        r1 = R.id.tv_search;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_search);
        if (r16 == null) goto L31;
        r1 = R.id.tv_selectall;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_selectall);
        if (r17 == null) goto L31;
        r1 = R.id.tv_title;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r19, R.id.tv_title);
        if (r18 == null) goto L31;
        return new w3(r10, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r19.getResources().getResourceName(r1)));
    }

    @NonNull
    public static w3 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_music_playlist_channel, r3, false);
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
