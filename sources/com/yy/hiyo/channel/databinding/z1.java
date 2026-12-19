package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.component.setting.view.ChannelManagerTopBar;

/* JADX INFO: loaded from: classes7.dex */
public final class z1 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final p0 b;

    @NonNull
    public final p0 c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final Group f;

    @NonNull
    public final Group g;

    @NonNull
    public final YYImageView h;

    @NonNull
    public final q4 i;

    @NonNull
    public final YYLinearLayout j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYView l;

    @NonNull
    public final YYRelativeLayout m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final ChannelManagerTopBar p;

    @NonNull
    public final YYTextView q;

    @NonNull
    public final YYTextView r;

    private z1(@NonNull YYConstraintLayout r3, @NonNull p0 r4, @NonNull p0 r5, @NonNull YYTextView r6, @NonNull Group r7, @NonNull Group r8, @NonNull YYImageView r9, @NonNull q4 r10, @NonNull YYLinearLayout r11, @NonNull YYTextView r12, @NonNull YYView r13, @NonNull YYRelativeLayout r14, @NonNull YYTextView r15, @NonNull YYTextView r16, @NonNull ChannelManagerTopBar r17, @NonNull YYTextView r18, @NonNull YYTextView r19) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
        this.r = r19;
    }

    @NonNull
    public static z1 a(@NonNull View r21) {
        int r1 = R.id.channel_owner_host;
        View r2 = androidx.viewbinding.b.a(r21, R.id.channel_owner_host);
        if (r2 == null) goto L37;
        p0 r5 = p0.a(r2);
        r1 = R.id.channel_owner_rl;
        View r3 = androidx.viewbinding.b.a(r21, R.id.channel_owner_rl);
        if (r3 == null) goto L37;
        p0 r6 = p0.a(r3);
        r1 = R.id.counts_tv;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.counts_tv);
        if (r7 == null) goto L37;
        r1 = R.id.gp_hosttip;
        Group r8 = (Group) androidx.viewbinding.b.a(r21, R.id.gp_hosttip);
        if (r8 == null) goto L37;
        r1 = R.id.gp_membertip;
        Group r9 = (Group) androidx.viewbinding.b.a(r21, R.id.gp_membertip);
        if (r9 == null) goto L37;
        r1 = R.id.help_img;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r21, R.id.help_img);
        if (r10 == null) goto L37;
        r1 = R.id.layout_smartrefresh_channel;
        View r4 = androidx.viewbinding.b.a(r21, R.id.layout_smartrefresh_channel);
        if (r4 == null) goto L37;
        q4 r11 = q4.a(r4);
        r1 = R.id.ll_status;
        YYLinearLayout r12 = (YYLinearLayout) androidx.viewbinding.b.a(r21, R.id.ll_status);
        if (r12 == null) goto L37;
        r1 = R.id.permission_tv;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.permission_tv);
        if (r13 == null) goto L37;
        r1 = R.id.placeholder_view;
        YYView r14 = (YYView) androidx.viewbinding.b.a(r21, R.id.placeholder_view);
        if (r14 == null) goto L37;
        r1 = R.id.rl_container;
        YYRelativeLayout r15 = (YYRelativeLayout) androidx.viewbinding.b.a(r21, R.id.rl_container);
        if (r15 == null) goto L37;
        r1 = R.id.role_type_tv;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.role_type_tv);
        if (r16 == null) goto L37;
        r1 = R.id.text_status;
        YYTextView r17 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.text_status);
        if (r17 == null) goto L37;
        r1 = R.id.title_bar;
        ChannelManagerTopBar r18 = (ChannelManagerTopBar) androidx.viewbinding.b.a(r21, R.id.title_bar);
        if (r18 == null) goto L37;
        r1 = R.id.tv_channel_host;
        YYTextView r19 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.tv_channel_host);
        if (r19 == null) goto L37;
        r1 = R.id.tv_channel_owner;
        YYTextView r20 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.tv_channel_owner);
        if (r20 == null) goto L37;
        return new z1((YYConstraintLayout) r21, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
    L37:
        throw new NullPointerException("Missing required view with ID: ".concat(r21.getResources().getResourceName(r1)));
    }

    @NonNull
    public static z1 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_manage_identify_channel, r3, false);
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
