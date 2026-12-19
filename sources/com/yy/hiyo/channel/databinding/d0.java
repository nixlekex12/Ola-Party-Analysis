package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Barrier;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.component.familyparty.panel.widget.FamilyPartyActivityConfigureLayout;
import com.yy.hiyo.channel.component.familyparty.panel.widget.FamilyPartyActivityConfirmLayout;

/* JADX INFO: loaded from: classes7.dex */
public final class d0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final Barrier b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final FamilyPartyActivityConfigureLayout f;

    @NonNull
    public final FamilyPartyActivityConfirmLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    private d0(@NonNull View r1, @NonNull Barrier r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull FamilyPartyActivityConfigureLayout r5, @NonNull FamilyPartyActivityConfirmLayout r6, @NonNull YYTextView r7, @NonNull YYTextView r8) {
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
    public static d0 a(@NonNull View r11) {
        int r0 = R.id.barrier;
        Barrier r4 = (Barrier) androidx.viewbinding.b.a(r11, R.id.barrier);
        if (r4 == null) goto L19;
        r0 = R.id.mIvBtnClose;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.mIvBtnClose);
        if (r5 == null) goto L19;
        r0 = R.id.mIvBtnHelp;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r11, R.id.mIvBtnHelp);
        if (r6 == null) goto L19;
        r0 = R.id.mLayoutConfigure;
        FamilyPartyActivityConfigureLayout r7 = (FamilyPartyActivityConfigureLayout) androidx.viewbinding.b.a(r11, R.id.mLayoutConfigure);
        if (r7 == null) goto L19;
        r0 = R.id.mLayoutConfirm;
        FamilyPartyActivityConfirmLayout r8 = (FamilyPartyActivityConfirmLayout) androidx.viewbinding.b.a(r11, R.id.mLayoutConfirm);
        if (r8 == null) goto L19;
        r0 = R.id.mTvTimeRemain;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.mTvTimeRemain);
        if (r9 == null) goto L19;
        r0 = R.id.title;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.title);
        if (r10 == null) goto L19;
        return new d0(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.family_party_activity_panel, r2);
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
