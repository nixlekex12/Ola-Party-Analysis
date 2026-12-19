package com.yy.hiyo.bbs.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes6.dex */
public final class j3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYConstraintLayout f;

    @NonNull
    public final YYSvgaImageView g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYTextView j;

    private j3(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYConstraintLayout r5, @NonNull YYSvgaImageView r6, @NonNull YYImageView r7, @NonNull YYTextView r8, @NonNull YYTextView r9) {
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
    public static j3 a(@NonNull View r12) {
        int r0 = R.id.mDivider2;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r12, R.id.mDivider2);
        if (r4 == null) goto L19;
        r0 = R.id.mPublishAudioClose;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.mPublishAudioClose);
        if (r5 == null) goto L19;
        r0 = R.id.mPublishAudioConfirm;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.mPublishAudioConfirm);
        if (r6 == null) goto L19;
        YYConstraintLayout r7 = (YYConstraintLayout) r12;
        r0 = R.id.mPublishAudioSVGA;
        YYSvgaImageView r8 = (YYSvgaImageView) androidx.viewbinding.b.a(r12, R.id.mPublishAudioSVGA);
        if (r8 == null) goto L19;
        r0 = R.id.mPublishAudioStart;
        YYImageView r9 = (YYImageView) androidx.viewbinding.b.a(r12, R.id.mPublishAudioStart);
        if (r9 == null) goto L19;
        r0 = R.id.mPublishAudioTime;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.mPublishAudioTime);
        if (r10 == null) goto L19;
        r0 = R.id.mPublishAudioTip;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.mPublishAudioTip);
        if (r11 == null) goto L19;
        return new j3(r7, r4, r5, r6, r7, r8, r9, r10, r11);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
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
