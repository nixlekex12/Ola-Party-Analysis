package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.joyy.hiyo.setting.security.password.ui.setpassword.PasswordEditText;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final View b;

    @NonNull
    public final PasswordEditText c;

    private p(@NonNull YYFrameLayout r1, @NonNull View r2, @NonNull PasswordEditText r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static p a(@NonNull View r3) {
        int r0 = R.id.overlapView;
        View r1 = androidx.viewbinding.b.a(r3, R.id.overlapView);
        if (r1 == null) goto L9;
        r0 = R.id.pwdEditText;
        PasswordEditText r2 = (PasswordEditText) androidx.viewbinding.b.a(r3, R.id.pwdEditText);
        if (r2 == null) goto L9;
        return new p((YYFrameLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static p c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_password_edittext_block, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
