package com.duowan.hiyo.dress.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.duowan.hiyo.dress.innner.business.page.guide.DressSaveGuideChannelListLabelView;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.weight.RoundFrameLayout;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundedImageView;

/* JADX INFO: loaded from: classes2.dex */
public final class h2 implements androidx.viewbinding.a {

    @NonNull
    private final YYRelativeLayout a;

    @NonNull
    public final DressSaveGuideChannelListLabelView b;

    @NonNull
    public final YYSvgaImageView c;

    @NonNull
    public final RoundedImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final RoundFrameLayout j;

    @NonNull
    public final YYTextView k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final YYTextView m;

    @NonNull
    public final YYTextView n;

    private h2(@NonNull YYRelativeLayout r1, @NonNull DressSaveGuideChannelListLabelView r2, @NonNull YYSvgaImageView r3, @NonNull RoundedImageView r4, @NonNull CircleImageView r5, @NonNull RecycleImageView r6, @NonNull RecycleImageView r7, @NonNull YYView r8, @NonNull RoundFrameLayout r9, @NonNull YYTextView r10, @NonNull YYTextView r11, @NonNull YYTextView r12, @NonNull YYTextView r13) {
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
    }

    @NonNull
    public static h2 a(@NonNull View r17) {
        int r1 = R.id.vdsgi_channelListLabelManager;
        DressSaveGuideChannelListLabelView r5 = (DressSaveGuideChannelListLabelView) androidx.viewbinding.b.a(r17, R.id.vdsgi_channelListLabelManager);
        if (r5 == null) goto L29;
        r1 = R.id.vdsgi_coverSvga;
        YYSvgaImageView r6 = (YYSvgaImageView) androidx.viewbinding.b.a(r17, R.id.vdsgi_coverSvga);
        if (r6 == null) goto L29;
        r1 = R.id.vdsgi_coverView;
        RoundedImageView r7 = (RoundedImageView) androidx.viewbinding.b.a(r17, R.id.vdsgi_coverView);
        if (r7 == null) goto L29;
        r1 = R.id.vdsgi_imgAvatar;
        CircleImageView r8 = (CircleImageView) androidx.viewbinding.b.a(r17, R.id.vdsgi_imgAvatar);
        if (r8 == null) goto L29;
        r1 = R.id.vdsgi_imgReasion;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.vdsgi_imgReasion);
        if (r9 == null) goto L29;
        r1 = R.id.vdsgi_ivFlag;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.vdsgi_ivFlag);
        if (r10 == null) goto L29;
        r1 = R.id.vdsgi_leftGuideLine;
        YYView r11 = (YYView) androidx.viewbinding.b.a(r17, R.id.vdsgi_leftGuideLine);
        if (r11 == null) goto L29;
        r1 = R.id.vdsgi_multipleCoverContainer;
        RoundFrameLayout r12 = (RoundFrameLayout) androidx.viewbinding.b.a(r17, R.id.vdsgi_multipleCoverContainer);
        if (r12 == null) goto L29;
        r1 = R.id.vdsgi_tvName;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.vdsgi_tvName);
        if (r13 == null) goto L29;
        r1 = R.id.vdsgi_tvOnlineCount;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.vdsgi_tvOnlineCount);
        if (r14 == null) goto L29;
        r1 = R.id.vdsgi_tvReasion;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.vdsgi_tvReasion);
        if (r15 == null) goto L29;
        r1 = R.id.vdsgi_tvRoomName;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.vdsgi_tvRoomName);
        if (r16 == null) goto L29;
        return new h2((YYRelativeLayout) r17, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L29:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r1)));
    }

    @NonNull
    public static h2 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.view_dress_save_guide_item, r3, false);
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
