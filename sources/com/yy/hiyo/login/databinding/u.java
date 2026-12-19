package com.yy.hiyo.login.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.platform.riskcontrol.sdk.core.RiskVerifyLayout;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final RiskVerifyLayout b;

    @NonNull
    public final SimpleTitleBar c;

    private u(@NonNull YYLinearLayout r1, @NonNull RiskVerifyLayout r2, @NonNull SimpleTitleBar r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static u a(@NonNull View r3) {
        int r0 = R.id.riskLayout;
        RiskVerifyLayout r1 = (RiskVerifyLayout) androidx.viewbinding.b.a(r3, R.id.riskLayout);
        if (r1 == null) goto L9;
        r0 = R.id.titleBar;
        SimpleTitleBar r2 = (SimpleTitleBar) androidx.viewbinding.b.a(r3, R.id.titleBar);
        if (r2 == null) goto L9;
        return new u((YYLinearLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.login_risk_verify, r3, false);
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
