package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYProgressBar;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class p5 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final View c;

    @NonNull
    public final YYRelativeLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYRelativeLayout h;

    @NonNull
    public final YYProgressBar i;

    @NonNull
    public final YYTextView j;

    private p5(@NonNull YYRelativeLayout r1, @NonNull YYTextView r2, @NonNull View r3, @NonNull YYRelativeLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYRelativeLayout r7, @NonNull YYProgressBar r8, @NonNull YYTextView r9) {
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
    public static p5 a(@NonNull View r12) {
        int r0 = R.id.vsrpcl_decorate;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.vsrpcl_decorate);
        if (r4 == null) goto L19;
        r0 = R.id.vsrpcl_level_icon;
        View r5 = androidx.viewbinding.b.a(r12, R.id.vsrpcl_level_icon);
        if (r5 == null) goto L19;
        r0 = R.id.vsrpcl_level_layout;
        YYRelativeLayout r6 = (YYRelativeLayout) androidx.viewbinding.b.a(r12, R.id.vsrpcl_level_layout);
        if (r6 == null) goto L19;
        r0 = R.id.vsrpcl_level_point_text;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.vsrpcl_level_point_text);
        if (r7 == null) goto L19;
        r0 = R.id.vsrpcl_level_text;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.vsrpcl_level_text);
        if (r8 == null) goto L19;
        YYRelativeLayout r9 = (YYRelativeLayout) r12;
        r0 = R.id.vsrpcl_progress;
        YYProgressBar r10 = (YYProgressBar) androidx.viewbinding.b.a(r12, R.id.vsrpcl_progress);
        if (r10 == null) goto L19;
        r0 = R.id.vsrpcl_question;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.vsrpcl_question);
        if (r11 == null) goto L19;
        return new p5(r9, r4, r5, r6, r7, r8, r9, r10, r11);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p5 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_space_room_profile_card_level, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYRelativeLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
