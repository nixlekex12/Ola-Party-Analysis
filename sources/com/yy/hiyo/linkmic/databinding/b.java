package com.yy.hiyo.linkmic.databinding;

import android.view.View;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final Space c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final Group h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final Space k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private b(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull Space r3, @NonNull YYImageView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull Group r7, @NonNull YYTextView r8, @NonNull YYView r9, @NonNull Space r10, @NonNull YYImageView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    public static b a(@NonNull View r17) {
        int r1 = R.id.audioBtn;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r17, R.id.audioBtn);
        if (r5 == null) goto L29;
        r1 = R.id.audioCenterSp;
        Space r6 = (Space) androidx.viewbinding.b.a(r17, R.id.audioCenterSp);
        if (r6 == null) goto L29;
        r1 = R.id.audioImg;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.audioImg);
        if (r7 == null) goto L29;
        r1 = R.id.audioPriceTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.audioPriceTv);
        if (r8 == null) goto L29;
        r1 = R.id.audioTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.audioTv);
        if (r9 == null) goto L29;
        r1 = R.id.btnGroup;
        Group r10 = (Group) androidx.viewbinding.b.a(r17, R.id.btnGroup);
        if (r10 == null) goto L29;
        r1 = R.id.quitBtn;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.quitBtn);
        if (r11 == null) goto L29;
        r1 = R.id.videoBtn;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r17, R.id.videoBtn);
        if (r12 == null) goto L29;
        r1 = R.id.videoCenterSp;
        Space r13 = (Space) androidx.viewbinding.b.a(r17, R.id.videoCenterSp);
        if (r13 == null) goto L29;
        r1 = R.id.videoImg;
        YYImageView r14 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.videoImg);
        if (r14 == null) goto L29;
        r1 = R.id.videoPriceTv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.videoPriceTv);
        if (r15 == null) goto L29;
        r1 = R.id.videoTv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.videoTv);
        if (r16 == null) goto L29;
        return new b((YYConstraintLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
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
