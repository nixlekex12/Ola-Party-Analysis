package com.yy.hiyo.emotion.base.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYScrollView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes5.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYScrollView a;

    @NonNull
    public final YYScrollView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    private c(@NonNull YYScrollView r1, @NonNull YYScrollView r2, @NonNull YYSvgaImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static c a(@NonNull View r6) {
        YYScrollView r2 = (YYScrollView) r6;
        int r0 = R.id.mEmojiEmptySvg;
        YYSvgaImageView r3 = (YYSvgaImageView) androidx.viewbinding.b.a(r6, R.id.mEmojiEmptySvg);
        if (r3 == null) goto L11;
        r0 = R.id.mOpenAlbumTv;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r6, R.id.mOpenAlbumTv);
        if (r4 == null) goto L11;
        r0 = R.id.mTitle;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r6, R.id.mTitle);
        if (r5 == null) goto L11;
        return new c(r2, r2, r3, r4, r5);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r6.getResources().getResourceName(r0)));
    }

    @NonNull
    public YYScrollView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
