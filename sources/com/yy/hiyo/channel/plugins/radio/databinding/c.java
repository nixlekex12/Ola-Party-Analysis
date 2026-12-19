package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final CommonStatusLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final HeadFrameImageView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final YYFrameLayout j;

    @NonNull
    public final YYRecyclerView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYLinearLayout n;

    @NonNull
    public final YYConstraintLayout o;

    @NonNull
    public final YYTextView p;

    private c(@NonNull View r1, @NonNull YYImageView r2, @NonNull CommonStatusLayout r3, @NonNull YYImageView r4, @NonNull YYTextView r5, @NonNull YYImageView r6, @NonNull HeadFrameImageView r7, @NonNull YYView r8, @NonNull YYFrameLayout r9, @NonNull YYRecyclerView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYLinearLayout r13, @NonNull YYConstraintLayout r14, @NonNull YYTextView r15) {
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
        this.n = r13;
        this.o = r14;
        this.p = r15;
    }

    @NonNull
    public static c a(@NonNull View r17) {
        int r0 = R.id.btn_back;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.btn_back);
        if (r2 == null) goto L33;
        r0 = R.id.loadingStatusLayout;
        CommonStatusLayout r3 = (CommonStatusLayout) androidx.viewbinding.b.a(r17, R.id.loadingStatusLayout);
        if (r3 == null) goto L33;
        r0 = R.id.mFollowIconIv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.mFollowIconIv);
        if (r4 == null) goto L33;
        r0 = R.id.mNickTv;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.mNickTv);
        if (r5 == null) goto L33;
        r0 = R.id.radio_end_page_avatar_bg_iv;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r17, R.id.radio_end_page_avatar_bg_iv);
        if (r6 == null) goto L33;
        r0 = R.id.radio_end_page_avatar_iv;
        HeadFrameImageView r7 = (HeadFrameImageView) androidx.viewbinding.b.a(r17, R.id.radio_end_page_avatar_iv);
        if (r7 == null) goto L33;
        r0 = R.id.radio_end_page_recommend_divider_v;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r17, R.id.radio_end_page_recommend_divider_v);
        if (r8 == null) goto L33;
        r0 = R.id.radio_end_page_recommend_ly;
        YYFrameLayout r9 = (YYFrameLayout) androidx.viewbinding.b.a(r17, R.id.radio_end_page_recommend_ly);
        if (r9 == null) goto L33;
        r0 = R.id.radio_end_page_recommend_rv;
        YYRecyclerView r10 = (YYRecyclerView) androidx.viewbinding.b.a(r17, R.id.radio_end_page_recommend_rv);
        if (r10 == null) goto L33;
        r0 = R.id.radio_end_page_recommend_title_tv;
        YYTextView r11 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.radio_end_page_recommend_title_tv);
        if (r11 == null) goto L33;
        r0 = R.id.radio_end_page_title_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.radio_end_page_title_tv);
        if (r12 == null) goto L33;
        r0 = R.id.radio_end_page_user_follow_ly;
        YYLinearLayout r13 = (YYLinearLayout) androidx.viewbinding.b.a(r17, R.id.radio_end_page_user_follow_ly);
        if (r13 == null) goto L33;
        r0 = R.id.radio_end_page_user_info_ly;
        YYConstraintLayout r14 = (YYConstraintLayout) androidx.viewbinding.b.a(r17, R.id.radio_end_page_user_info_ly);
        if (r14 == null) goto L33;
        r0 = R.id.radio_end_page_user_nick_tv;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.radio_end_page_user_nick_tv);
        if (r15 == null) goto L33;
        return new c(r17, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_radio_end_page, r2);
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
