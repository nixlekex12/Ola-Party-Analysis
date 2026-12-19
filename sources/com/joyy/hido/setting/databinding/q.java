package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes4.dex */
public final class q implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    @NonNull
    public final YYLinearLayout b;

    @NonNull
    public final TextView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final TextView f;

    private q(@NonNull YYFrameLayout r1, @NonNull YYLinearLayout r2, @NonNull TextView r3, @NonNull YYTextView r4, @NonNull TextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static q a(@NonNull View r8) {
        int r0 = R.id.contentLayout;
        YYLinearLayout r4 = (YYLinearLayout) androidx.viewbinding.b.a(r8, R.id.contentLayout);
        if (r4 == null) goto L13;
        r0 = R.id.contentTips;
        TextView r5 = (TextView) androidx.viewbinding.b.a(r8, R.id.contentTips);
        if (r5 == null) goto L13;
        r0 = R.id.findPasswordBtn;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.findPasswordBtn);
        if (r6 == null) goto L13;
        r0 = R.id.okBtn;
        TextView r7 = (TextView) androidx.viewbinding.b.a(r8, R.id.okBtn);
        if (r7 == null) goto L13;
        return new q((YYFrameLayout) r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q c(@NonNull LayoutInflater r2) {
        return d(r2, null, false);
    }

    @NonNull
    public static q d(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_password_no_chance_today, r3, false);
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
