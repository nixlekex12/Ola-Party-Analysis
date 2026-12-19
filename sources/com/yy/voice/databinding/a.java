package com.yy.voice.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes10.dex */
public final class a implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYView b;

    @NonNull
    public final YYConstraintLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYSvgaImageView j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYView l;

    private a(@NonNull View r1, @NonNull YYView r2, @NonNull YYConstraintLayout r3, @NonNull YYImageView r4, @NonNull YYImageView r5, @NonNull YYTextView r6, @NonNull YYLinearLayout r7, @NonNull YYImageView r8, @NonNull YYSvgaImageView r9, @NonNull YYTextView r10, @NonNull YYView r11) {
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
    public static a a(@NonNull View r14) {
        int r0 = R.id.barBg;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r14, R.id.barBg);
        if (r4 == null) goto L25;
        r0 = R.id.container;
        YYConstraintLayout r5 = (YYConstraintLayout) androidx.viewbinding.b.a(r14, R.id.container);
        if (r5 == null) goto L25;
        r0 = R.id.deleteIcon;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.deleteIcon);
        if (r6 == null) goto L25;
        r0 = R.id.recordIcon;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.recordIcon);
        if (r7 == null) goto L25;
        r0 = R.id.slide;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.slide);
        if (r8 == null) goto L25;
        r0 = R.id.timerContent;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r14, R.id.timerContent);
        if (r9 == null) goto L25;
        r0 = R.id.timerIcon;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r14, R.id.timerIcon);
        if (r10 == null) goto L25;
        r0 = R.id.timerSvga;
        YYSvgaImageView r11 = (YYSvgaImageView) androidx.viewbinding.b.a(r14, R.id.timerSvga);
        if (r11 == null) goto L25;
        r0 = R.id.timerText;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r14, R.id.timerText);
        if (r12 == null) goto L25;
        r0 = R.id.touchView;
        YYView r13 = (YYView) androidx.viewbinding.b.a(r14, R.id.touchView);
        if (r13 == null) goto L25;
        return new a(r14, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13);
    L25:
        throw new NullPointerException("Missing required view with ID: ".concat(r14.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.voice_chat_record, r2);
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
