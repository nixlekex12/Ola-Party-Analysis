package com.yy.hiyo.channel.creator.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.base.widget.NoSwipeViewPager;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;
import com.yy.hiyo.channel.creator.widget.SpeedRecyclerView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYEditText f;

    @NonNull
    public final RoundImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final SpeedRecyclerView i;

    @NonNull
    public final YYView j;

    @NonNull
    public final YYConstraintLayout k;

    @NonNull
    public final YYView l;

    @NonNull
    public final SharePlatformView m;

    @NonNull
    public final RecycleImageView n;

    @NonNull
    public final YYSvgaImageView o;

    @NonNull
    public final YYTextView p;

    @NonNull
    public final YYView q;

    @NonNull
    public final NoSwipeViewPager r;

    private q(@NonNull YYConstraintLayout r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull YYEditText r7, @NonNull RoundImageView r8, @NonNull RecycleImageView r9, @NonNull SpeedRecyclerView r10, @NonNull YYView r11, @NonNull YYConstraintLayout r12, @NonNull YYView r13, @NonNull SharePlatformView r14, @NonNull RecycleImageView r15, @NonNull YYSvgaImageView r16, @NonNull YYTextView r17, @NonNull YYView r18, @NonNull NoSwipeViewPager r19) {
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
    public static q a(@NonNull View r21) {
        int r1 = R.id.channelItem;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.channelItem);
        if (r5 == null) goto L35;
        r1 = R.id.icon_back_iv_room_create;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r21, R.id.icon_back_iv_room_create);
        if (r6 == null) goto L35;
        r1 = R.id.icon_set_secure_screen;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r21, R.id.icon_set_secure_screen);
        if (r7 == null) goto L35;
        r1 = R.id.input_et_room_create;
        YYEditText r8 = (YYEditText) androidx.viewbinding.b.a(r21, R.id.input_et_room_create);
        if (r8 == null) goto L35;
        r1 = R.id.ivGroupCover;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r21, R.id.ivGroupCover);
        if (r9 == null) goto L35;
        r1 = R.id.ivLockRoom;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r21, R.id.ivLockRoom);
        if (r10 == null) goto L35;
        r1 = R.id.mPartyTypeRcv;
        SpeedRecyclerView r11 = (SpeedRecyclerView) androidx.viewbinding.b.a(r21, R.id.mPartyTypeRcv);
        if (r11 == null) goto L35;
        r1 = R.id.red_dot_secure_screen;
        YYView r12 = (YYView) androidx.viewbinding.b.a(r21, R.id.red_dot_secure_screen);
        if (r12 == null) goto L35;
        YYConstraintLayout r13 = (YYConstraintLayout) r21;
        r1 = R.id.scaleBg;
        YYView r14 = (YYView) androidx.viewbinding.b.a(r21, R.id.scaleBg);
        if (r14 == null) goto L35;
        r1 = R.id.share_view;
        SharePlatformView r15 = (SharePlatformView) androidx.viewbinding.b.a(r21, R.id.share_view);
        if (r15 == null) goto L35;
        r1 = R.id.startgoBtnAnima;
        RecycleImageView r16 = (RecycleImageView) androidx.viewbinding.b.a(r21, R.id.startgoBtnAnima);
        if (r16 == null) goto L35;
        r1 = R.id.svgaStartGo;
        YYSvgaImageView r17 = (YYSvgaImageView) androidx.viewbinding.b.a(r21, R.id.svgaStartGo);
        if (r17 == null) goto L35;
        r1 = R.id.tvPermission;
        YYTextView r18 = (YYTextView) androidx.viewbinding.b.a(r21, R.id.tvPermission);
        if (r18 == null) goto L35;
        r1 = R.id.vStartGoBgRing;
        YYView r19 = (YYView) androidx.viewbinding.b.a(r21, R.id.vStartGoBgRing);
        if (r19 == null) goto L35;
        r1 = R.id.vpCreatePartyPage;
        NoSwipeViewPager r20 = (NoSwipeViewPager) androidx.viewbinding.b.a(r21, R.id.vpCreatePartyPage);
        if (r20 == null) goto L35;
        return new q(r13, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r21.getResources().getResourceName(r1)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_party_page_create, r3, false);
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
