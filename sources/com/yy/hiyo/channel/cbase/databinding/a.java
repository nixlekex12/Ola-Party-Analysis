package com.yy.hiyo.channel.cbase.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Group;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.videoeffect.widget.InheritedSeekBar;

/* JADX INFO: loaded from: classes6.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final Group c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYRecyclerView f;

    @NonNull
    public final InheritedSeekBar g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final Group k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final InheritedSeekBar m;

    @NonNull
    public final YYImageView n;

    @NonNull
    public final InheritedSeekBar o;

    private a(@NonNull View r1, @NonNull YYView r2, @NonNull Group r3, @NonNull YYTextView r4, @NonNull YYRecyclerView r5, @NonNull InheritedSeekBar r6, @NonNull YYTextView r7, @NonNull RecycleImageView r8, @NonNull YYView r9, @NonNull Group r10, @NonNull YYImageView r11, @NonNull InheritedSeekBar r12, @NonNull YYImageView r13, @NonNull InheritedSeekBar r14) {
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
    }

    @NonNull
    public static a a(@NonNull View r16) {
        int r0 = R.id.contentArea;
        YYView r2 = (YYView) b.a(r16, R.id.contentArea);
        if (r2 == null) goto L31;
        r0 = R.id.faceGroup;
        Group r3 = (Group) b.a(r16, R.id.faceGroup);
        if (r3 == null) goto L31;
        r0 = R.id.faceTabTv;
        YYTextView r4 = (YYTextView) b.a(r16, R.id.faceTabTv);
        if (r4 == null) goto L31;
        r0 = R.id.filterRv;
        YYRecyclerView r5 = (YYRecyclerView) b.a(r16, R.id.filterRv);
        if (r5 == null) goto L31;
        r0 = R.id.filterSb;
        InheritedSeekBar r6 = (InheritedSeekBar) b.a(r16, R.id.filterSb);
        if (r6 == null) goto L31;
        r0 = R.id.filterTabTv;
        YYTextView r7 = (YYTextView) b.a(r16, R.id.filterTabTv);
        if (r7 == null) goto L31;
        r0 = R.id.filterUnableIcon;
        RecycleImageView r8 = (RecycleImageView) b.a(r16, R.id.filterUnableIcon);
        if (r8 == null) goto L31;
        r0 = R.id.filterUnableSeek;
        YYView r9 = (YYView) b.a(r16, R.id.filterUnableSeek);
        if (r9 == null) goto L31;
        r0 = R.id.filterUnableView;
        Group r10 = (Group) b.a(r16, R.id.filterUnableView);
        if (r10 == null) goto L31;
        r0 = R.id.skinIv;
        YYImageView r11 = (YYImageView) b.a(r16, R.id.skinIv);
        if (r11 == null) goto L31;
        r0 = R.id.skinSb;
        InheritedSeekBar r12 = (InheritedSeekBar) b.a(r16, R.id.skinSb);
        if (r12 == null) goto L31;
        r0 = R.id.thinIv;
        YYImageView r13 = (YYImageView) b.a(r16, R.id.thinIv);
        if (r13 == null) goto L31;
        r0 = R.id.thinSb;
        InheritedSeekBar r14 = (InheritedSeekBar) b.a(r16, R.id.thinSb);
        if (r14 == null) goto L31;
        return new a(r16, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L31:
        throw new NullPointerException("Missing required view with ID: ".concat(r16.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_bottom_beauty, r2);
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
