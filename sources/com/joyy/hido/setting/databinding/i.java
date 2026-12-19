package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;

/* JADX INFO: loaded from: classes4.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final CommonStatusLayout a;

    @NonNull
    public final YYRecyclerView b;

    @NonNull
    public final CommonStatusLayout c;

    private i(@NonNull CommonStatusLayout r1, @NonNull YYRecyclerView r2, @NonNull CommonStatusLayout r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static i a(@NonNull View r2) {
        YYRecyclerView r1 = (YYRecyclerView) androidx.viewbinding.b.a(r2, R.id.recyclerView);
        if (r1 == null) goto L7;
        CommonStatusLayout r3 = (CommonStatusLayout) r2;
        return new i(r3, r1, r3);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.recyclerView)));
    }

    @NonNull
    public static i c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_history_login_page, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public CommonStatusLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
