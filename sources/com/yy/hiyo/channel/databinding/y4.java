package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.channel.component.familyluckybag.widget.FamilyLuckyBagCountdownLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class y4 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYImageView f;

    @NonNull
    public final YYImageView g;

    @NonNull
    public final FamilyLuckyBagCountdownLayout h;

    @NonNull
    public final YYImageView i;

    @NonNull
    public final YYConstraintLayout j;

    @NonNull
    public final YYTextView k;

    private y4(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYView r3, @NonNull YYTextView r4, @NonNull YYImageView r5, @NonNull YYImageView r6, @NonNull FamilyLuckyBagCountdownLayout r7, @NonNull YYImageView r8, @NonNull YYConstraintLayout r9, @NonNull YYTextView r10) {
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
    }

    @NonNull
    public static y4 a(@NonNull View r13) {
        int r0 = R.id.lucky_bag_iv;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.lucky_bag_iv);
        if (r4 == null) goto L23;
        r0 = R.id.lucky_bag_reference_iv;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r13, R.id.lucky_bag_reference_iv);
        if (r5 == null) goto L23;
        r0 = R.id.lucky_bag_tv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.lucky_bag_tv);
        if (r6 == null) goto L23;
        r0 = R.id.mIvScanBg;
        YYImageView r7 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.mIvScanBg);
        if (r7 == null) goto L23;
        r0 = R.id.mIvVaultEntryRedPoint;
        YYImageView r8 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.mIvVaultEntryRedPoint);
        if (r8 == null) goto L23;
        r0 = R.id.mLuckyBagCountdownLayout;
        FamilyLuckyBagCountdownLayout r9 = (FamilyLuckyBagCountdownLayout) androidx.viewbinding.b.a(r13, R.id.mLuckyBagCountdownLayout);
        if (r9 == null) goto L23;
        r0 = R.id.vault_iv;
        YYImageView r10 = (YYImageView) androidx.viewbinding.b.a(r13, R.id.vault_iv);
        if (r10 == null) goto L23;
        r0 = R.id.vault_reference_view;
        YYConstraintLayout r11 = (YYConstraintLayout) androidx.viewbinding.b.a(r13, R.id.vault_reference_view);
        if (r11 == null) goto L23;
        r0 = R.id.vault_tv;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.vault_tv);
        if (r12 == null) goto L23;
        return new y4(r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static y4 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_vault_entrance_view, r2);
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
