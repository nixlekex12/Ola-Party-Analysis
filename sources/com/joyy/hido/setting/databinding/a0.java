package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.login.phone.views.PhoneCodeItem;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final PhoneCodeItem c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final SimpleTitleBar g;

    private a0(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull PhoneCodeItem r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull SimpleTitleBar r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static a0 a(@NonNull View r9) {
        int r0 = R.id.btn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.btn);
        if (r4 == null) goto L15;
        r0 = R.id.codeItem;
        PhoneCodeItem r5 = (PhoneCodeItem) androidx.viewbinding.b.a(r9, R.id.codeItem);
        if (r5 == null) goto L15;
        r0 = R.id.phoneTitle;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.phoneTitle);
        if (r6 == null) goto L15;
        r0 = R.id.secondTitle;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.secondTitle);
        if (r7 == null) goto L15;
        r0 = R.id.titleBar;
        SimpleTitleBar r8 = (SimpleTitleBar) androidx.viewbinding.b.a(r9, R.id.titleBar);
        if (r8 == null) goto L15;
        return new a0((YYLinearLayout) r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static a0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_unbind_other_verify_phone, r3, false);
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
