package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.joyy.hiyo.setting.security.accountsecurity.AccountSecurityItemView;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class e0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final AccountSecurityItemView g;

    @NonNull
    public final YYLinearLayout h;

    @NonNull
    public final CommonStatusLayout i;

    @NonNull
    public final SimpleTitleBar j;

    private e0(@NonNull YYLinearLayout r1, @NonNull YYLinearLayout r2, @NonNull YYTextView r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5, @NonNull AccountSecurityItemView r6, @NonNull YYLinearLayout r7, @NonNull CommonStatusLayout r8, @NonNull SimpleTitleBar r9) {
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
    public static e0 a(@NonNull View r12) {
        int r0 = R.id.contentLayout;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.contentLayout);
        if (r4 == null) goto L21;
        r0 = R.id.delAccountBtn;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.delAccountBtn);
        if (r5 == null) goto L21;
        r0 = R.id.otherLayout;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.otherLayout);
        if (r6 == null) goto L21;
        r0 = R.id.phoneBindTips;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r12, R.id.phoneBindTips);
        if (r7 == null) goto L21;
        r0 = R.id.phoneItem;
        AccountSecurityItemView r8 = (AccountSecurityItemView) androidx.viewbinding.b.a(r12, R.id.phoneItem);
        if (r8 == null) goto L21;
        r0 = R.id.phoneLayout;
        YYLinearLayout r9 = (YYLinearLayout) androidx.viewbinding.b.a(r12, R.id.phoneLayout);
        if (r9 == null) goto L21;
        r0 = R.id.status_layout;
        CommonStatusLayout r10 = (CommonStatusLayout) androidx.viewbinding.b.a(r12, R.id.status_layout);
        if (r10 == null) goto L21;
        r0 = R.id.titleBar;
        SimpleTitleBar r11 = (SimpleTitleBar) androidx.viewbinding.b.a(r12, R.id.titleBar);
        if (r11 == null) goto L21;
        return new e0((YYLinearLayout) r12, r4, r5, r6, r7, r8, r9, r10, r11);
    L21:
        throw new NullPointerException("Missing required view with ID: ".concat(r12.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.setting_account_security_main, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYLinearLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
