package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class b0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYTextView i;

    private b0(@NonNull YYConstraintLayout r1, @NonNull YYImageView r2, @NonNull YYLinearLayout r3, @NonNull RecycleImageView r4, @NonNull RecycleImageView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static b0 a(@NonNull View r11) {
        int r0 = R.id.ivClose;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.ivClose);
        if (r4 == null) goto L19;
        r0 = R.id.llContainer;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.llContainer);
        if (r5 == null) goto L19;
        r0 = R.id.sticker1;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.sticker1);
        if (r6 == null) goto L19;
        r0 = R.id.sticker2;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.sticker2);
        if (r7 == null) goto L19;
        r0 = R.id.sticker3;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.sticker3);
        if (r8 == null) goto L19;
        r0 = R.id.sticker4;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.sticker4);
        if (r9 == null) goto L19;
        r0 = R.id.tvTitle;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tvTitle);
        if (r10 == null) goto L19;
        return new b0((YYConstraintLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_item_emotion_guide, r3, false);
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
