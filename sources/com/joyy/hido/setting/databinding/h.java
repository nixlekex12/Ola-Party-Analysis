package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes4.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final TextView b;

    @NonNull
    public final TextView c;

    private h(@NonNull YYLinearLayout r1, @NonNull TextView r2, @NonNull TextView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static h a(@NonNull View r3) {
        int r0 = R.id.loginAtText;
        TextView r1 = (TextView) androidx.viewbinding.b.a(r3, R.id.loginAtText);
        if (r1 == null) goto L9;
        r0 = R.id.title;
        TextView r2 = (TextView) androidx.viewbinding.b.a(r3, R.id.title);
        if (r2 == null) goto L9;
        return new h((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_history_login_item, r3, false);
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
