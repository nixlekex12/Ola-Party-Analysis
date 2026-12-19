package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final RoundImageView d;

    @NonNull
    public final FrameLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private b(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull YYImageView r3, @NonNull RoundImageView r4, @NonNull FrameLayout r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static b a(@NonNull View r11) {
        int r0 = R.id.description;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.description);
        if (r4 == null) goto L19;
        r0 = R.id.icon_status;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.icon_status);
        if (r5 == null) goto L19;
        r0 = R.id.reject_img;
        RoundImageView r6 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.reject_img);
        if (r6 == null) goto L19;
        r0 = R.id.reject_layout;
        FrameLayout r7 = (FrameLayout) androidx.viewbinding.b.a(r11, R.id.reject_layout);
        if (r7 == null) goto L19;
        r0 = R.id.reject_sample;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.reject_sample);
        if (r8 == null) goto L19;
        r0 = R.id.subtitle;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.subtitle);
        if (r9 == null) goto L19;
        r0 = R.id.title;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.title);
        if (r10 == null) goto L19;
        return new b((YYLinearLayout) r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static b c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_item_bind_status, r3, false);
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
