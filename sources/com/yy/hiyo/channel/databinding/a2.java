package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class a2 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYRelativeLayout f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final YYRelativeLayout h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final YYRelativeLayout j;

    @NonNull
    public final YYRelativeLayout k;

    @NonNull
    public final YYImageView l;

    @NonNull
    public final SimpleTitleBar m;

    private a2(@NonNull YYConstraintLayout r1, @NonNull YYRelativeLayout r2, @NonNull YYTextView r3, @NonNull YYTextView r4, @NonNull YYRelativeLayout r5, @NonNull YYImageView r6, @NonNull YYRelativeLayout r7, @NonNull YYTextView r8, @NonNull YYRelativeLayout r9, @NonNull YYRelativeLayout r10, @NonNull YYImageView r11, @NonNull SimpleTitleBar r12) {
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
    }

    @NonNull
    public static a2 a(@NonNull View r15) {
        int r0 = R.id.ban_user_rl;
        YYRelativeLayout r4 = (YYRelativeLayout) androidx.viewbinding.b.a(r15, R.id.ban_user_rl);
        if (r4 == null) goto L27;
        r0 = R.id.ban_user_tips;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.ban_user_tips);
        if (r5 == null) goto L27;
        r0 = R.id.banUserTitleTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.banUserTitleTv);
        if (r6 == null) goto L27;
        r0 = R.id.block_user_rl;
        YYRelativeLayout r7 = (YYRelativeLayout) androidx.viewbinding.b.a(r15, R.id.block_user_rl);
        if (r7 == null) goto L27;
        r0 = R.id.icon_arrow;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.icon_arrow);
        if (r8 == null) goto L27;
        r0 = R.id.invite_join_rl;
        YYRelativeLayout r9 = (YYRelativeLayout) androidx.viewbinding.b.a(r15, R.id.invite_join_rl);
        if (r9 == null) goto L27;
        r0 = R.id.invite_join_tv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.invite_join_tv);
        if (r10 == null) goto L27;
        r0 = R.id.report_user_rl;
        YYRelativeLayout r11 = (YYRelativeLayout) androidx.viewbinding.b.a(r15, R.id.report_user_rl);
        if (r11 == null) goto L27;
        r0 = R.id.set_master_rl;
        YYRelativeLayout r12 = (YYRelativeLayout) androidx.viewbinding.b.a(r15, R.id.set_master_rl);
        if (r12 == null) goto L27;
        r0 = R.id.set_master_switch;
        YYImageView r13 = (YYImageView) androidx.viewbinding.b.a(r15, R.id.set_master_switch);
        if (r13 == null) goto L27;
        r0 = R.id.title_bar;
        SimpleTitleBar r14 = (SimpleTitleBar) androidx.viewbinding.b.a(r15, R.id.title_bar);
        if (r14 == null) goto L27;
        return new a2((YYConstraintLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_channel_mini_setting_channel, r3, false);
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
