package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.joyy.hiyo.setting.security.password.ui.setpassword.PasswordBlockView;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final PasswordBlockView c;

    @NonNull
    public final PasswordBlockView d;

    @NonNull
    public final PasswordBlockView f;

    @NonNull
    public final PasswordBlockView g;

    @NonNull
    public final PasswordBlockView h;

    @NonNull
    public final PasswordBlockView i;

    @NonNull
    public final TextView j;

    @NonNull
    public final LinearLayoutCompat k;

    @NonNull
    public final YYTextView l;

    @NonNull
    public final SimpleTitleBar m;

    private w(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull PasswordBlockView r3, @NonNull PasswordBlockView r4, @NonNull PasswordBlockView r5, @NonNull PasswordBlockView r6, @NonNull PasswordBlockView r7, @NonNull PasswordBlockView r8, @NonNull TextView r9, @NonNull LinearLayoutCompat r10, @NonNull YYTextView r11, @NonNull SimpleTitleBar r12) {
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
    public static w a(@NonNull View r15) {
        int r0 = R.id.forgetPwd;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.forgetPwd);
        if (r4 == null) goto L27;
        r0 = R.id.pwdEditText0;
        PasswordBlockView r5 = (PasswordBlockView) androidx.viewbinding.b.a(r15, R.id.pwdEditText0);
        if (r5 == null) goto L27;
        r0 = R.id.pwdEditText1;
        PasswordBlockView r6 = (PasswordBlockView) androidx.viewbinding.b.a(r15, R.id.pwdEditText1);
        if (r6 == null) goto L27;
        r0 = R.id.pwdEditText2;
        PasswordBlockView r7 = (PasswordBlockView) androidx.viewbinding.b.a(r15, R.id.pwdEditText2);
        if (r7 == null) goto L27;
        r0 = R.id.pwdEditText3;
        PasswordBlockView r8 = (PasswordBlockView) androidx.viewbinding.b.a(r15, R.id.pwdEditText3);
        if (r8 == null) goto L27;
        r0 = R.id.pwdEditText4;
        PasswordBlockView r9 = (PasswordBlockView) androidx.viewbinding.b.a(r15, R.id.pwdEditText4);
        if (r9 == null) goto L27;
        r0 = R.id.pwdEditText5;
        PasswordBlockView r10 = (PasswordBlockView) androidx.viewbinding.b.a(r15, R.id.pwdEditText5);
        if (r10 == null) goto L27;
        r0 = R.id.pwdErrorTips;
        TextView r11 = (TextView) androidx.viewbinding.b.a(r15, R.id.pwdErrorTips);
        if (r11 == null) goto L27;
        r0 = R.id.pwdLayout;
        LinearLayoutCompat r12 = (LinearLayoutCompat) androidx.viewbinding.b.a(r15, R.id.pwdLayout);
        if (r12 == null) goto L27;
        r0 = R.id.pwdTips;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r15, R.id.pwdTips);
        if (r13 == null) goto L27;
        r0 = R.id.titleBar;
        SimpleTitleBar r14 = (SimpleTitleBar) androidx.viewbinding.b.a(r15, R.id.titleBar);
        if (r14 == null) goto L27;
        return new w((YYLinearLayout) r15, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14);
    L27:
        throw new NullPointerException("Missing required view with ID: ".concat(r15.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_set_pwd, r3, false);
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
