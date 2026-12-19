package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class v implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final c0 b;

    @NonNull
    public final c0 c;

    @NonNull
    public final SimpleTitleBar d;

    private v(@NonNull YYLinearLayout r1, @NonNull c0 r2, @NonNull c0 r3, @NonNull SimpleTitleBar r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static v a(@NonNull View r4) {
        int r0 = R.id.itemChangePassword;
        View r1 = androidx.viewbinding.b.a(r4, R.id.itemChangePassword);
        if (r1 == null) goto L13;
        c0 r2 = c0.a(r1);
        View r3 = androidx.viewbinding.b.a(r4, R.id.itemChangeQuestion);
        if (r3 == null) goto L11;
        c0 r5 = c0.a(r3);
        SimpleTitleBar r6 = (SimpleTitleBar) androidx.viewbinding.b.a(r4, R.id.titleBar);
        if (r6 != null) goto L9;
        r0 = R.id.titleBar;
        goto L13
    L9:
        return new v((YYLinearLayout) r4, r2, r5, r6);
    L11:
        r0 = R.id.itemChangeQuestion;
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static v c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_security_password_main, r3, false);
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
