package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.hiyo.channel.component.familygroup.views.FamilyNoticeMsgView;
import com.yy.hiyo.channel.component.familygroup.views.MyFlipperView;
import com.yy.hiyo.channel.component.familyluckybag.widget.FamilyLuckyBagCountdownLayout;
import com.yy.hiyo.channel.component.familyluckybag.widget.FamilyLuckyBagFloatLayout;
import com.yy.weight.image.RoundConerImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class w2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYRelativeLayout b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final MyFlipperView d;

    @NonNull
    public final FamilyLuckyBagCountdownLayout f;

    @NonNull
    public final FamilyLuckyBagFloatLayout g;

    @NonNull
    public final RoundConerImageView h;

    @NonNull
    public final FamilyNoticeMsgView i;

    private w2(@NonNull View r1, @NonNull YYRelativeLayout r2, @NonNull YYFrameLayout r3, @NonNull MyFlipperView r4, @NonNull FamilyLuckyBagCountdownLayout r5, @NonNull FamilyLuckyBagFloatLayout r6, @NonNull RoundConerImageView r7, @NonNull FamilyNoticeMsgView r8) {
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
    public static w2 a(@NonNull View r11) {
        int r0 = R.id.mEntryView;
        YYRelativeLayout r4 = (YYRelativeLayout) androidx.viewbinding.b.a(r11, R.id.mEntryView);
        if (r4 == null) goto L19;
        r0 = R.id.mFamilyFloatWindowLayout;
        YYFrameLayout r5 = (YYFrameLayout) androidx.viewbinding.b.a(r11, R.id.mFamilyFloatWindowLayout);
        if (r5 == null) goto L19;
        r0 = R.id.mFlipperView;
        MyFlipperView r6 = (MyFlipperView) androidx.viewbinding.b.a(r11, R.id.mFlipperView);
        if (r6 == null) goto L19;
        r0 = R.id.mLuckyBagCountdownLayoutHalf;
        FamilyLuckyBagCountdownLayout r7 = (FamilyLuckyBagCountdownLayout) androidx.viewbinding.b.a(r11, R.id.mLuckyBagCountdownLayoutHalf);
        if (r7 == null) goto L19;
        r0 = R.id.mLuckyBagLayoutHalf;
        FamilyLuckyBagFloatLayout r8 = (FamilyLuckyBagFloatLayout) androidx.viewbinding.b.a(r11, R.id.mLuckyBagLayoutHalf);
        if (r8 == null) goto L19;
        r0 = R.id.mRedPoint;
        RoundConerImageView r9 = (RoundConerImageView) androidx.viewbinding.b.a(r11, R.id.mRedPoint);
        if (r9 == null) goto L19;
        r0 = R.id.noticeMsgView;
        FamilyNoticeMsgView r10 = (FamilyNoticeMsgView) androidx.viewbinding.b.a(r11, R.id.noticeMsgView);
        if (r10 == null) goto L19;
        return new w2(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_family_entrance, r2);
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
