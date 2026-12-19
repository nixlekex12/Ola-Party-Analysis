package com.yy.hiyo.linkmic.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes8.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final YYLinearLayout c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYFrameLayout f;

    @NonNull
    public final YYPlaceHolderView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYTextView i;

    private l(@NonNull View r1, @NonNull CircleImageView r2, @NonNull YYLinearLayout r3, @NonNull YYTextView r4, @NonNull YYFrameLayout r5, @NonNull YYPlaceHolderView r6, @NonNull RecycleImageView r7, @NonNull YYTextView r8) {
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
    public static l a(@NonNull View r11) {
        int r0 = R.id.avatarIcon;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.avatarIcon);
        if (r4 == null) goto L19;
        r0 = R.id.followLayout;
        YYLinearLayout r5 = (YYLinearLayout) androidx.viewbinding.b.a(r11, R.id.followLayout);
        if (r5 == null) goto L19;
        r0 = R.id.followStatusText;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.followStatusText);
        if (r6 == null) goto L19;
        r0 = R.id.linkerContainer;
        YYFrameLayout r7 = (YYFrameLayout) androidx.viewbinding.b.a(r11, R.id.linkerContainer);
        if (r7 == null) goto L19;
        r0 = R.id.optionsHolder;
        YYPlaceHolderView r8 = (YYPlaceHolderView) androidx.viewbinding.b.a(r11, R.id.optionsHolder);
        if (r8 == null) goto L19;
        r0 = R.id.optionsIcon;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.optionsIcon);
        if (r9 == null) goto L19;
        r0 = R.id.tips;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.tips);
        if (r10 == null) goto L19;
        return new l(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.link_mic_video_linker_view, r2);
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
