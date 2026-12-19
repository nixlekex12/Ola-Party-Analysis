package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYLinearLayout f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYView j;

    private p(@NonNull YYRelativeLayout r1, @NonNull CircleImageView r2, @NonNull RoundImageView r3, @NonNull RecycleImageView r4, @NonNull YYLinearLayout r5, @NonNull YYTextView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull YYView r9) {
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
    public static p a(@NonNull View r12) {
        int r0 = R.id.avatarCircleIv;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r12, R.id.avatarCircleIv);
        if (r4 == null) goto L21;
        r0 = R.id.avatarRoundIv;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r12, R.id.avatarRoundIv);
        if (r5 == null) goto L21;
        r0 = R.id.iv_channel_list_selected;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r12, R.id.iv_channel_list_selected);
        if (r6 == null) goto L21;
        r0 = R.id.ll_content;
        YYLinearLayout r7 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.ll_content);
        if (r7 == null) goto L21;
        r0 = R.id.oldChannelTv;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.oldChannelTv);
        if (r8 == null) goto L21;
        r0 = R.id.tv_id;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_id);
        if (r9 == null) goto L21;
        r0 = R.id.tv_title;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.tv_title);
        if (r10 == null) goto L21;
        r0 = R.id.v_line;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r12, R.id.v_line);
        if (r11 == null) goto L21;
        return new p((YYRelativeLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_select_list_item, r3, false);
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
