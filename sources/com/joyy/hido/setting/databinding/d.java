package com.joyy.hido.setting.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.appbase.ui.widget.status.CommonStatusLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.SwitchButton;

/* JADX INFO: loaded from: classes4.dex */
public final class d implements androidx.viewbinding.a {

    @NonNull
    private final YYLinearLayout a;

    @NonNull
    public final YYTextView b;

    @NonNull
    public final View c;

    @NonNull
    public final TextView d;

    @NonNull
    public final SwitchButton f;

    @NonNull
    public final TextView g;

    @NonNull
    public final YYRecyclerView h;

    @NonNull
    public final CommonStatusLayout i;

    @NonNull
    public final View j;

    @NonNull
    public final SimpleTitleBar k;

    private d(@NonNull YYLinearLayout r1, @NonNull YYTextView r2, @NonNull View r3, @NonNull TextView r4, @NonNull SwitchButton r5, @NonNull TextView r6, @NonNull YYRecyclerView r7, @NonNull CommonStatusLayout r8, @NonNull View r9, @NonNull SimpleTitleBar r10) {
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
    }

    @NonNull
    public static d a(@NonNull View r13) {
        int r0 = R.id.addDeviceBtn;
        YYTextView r4 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.addDeviceBtn);
        if (r4 == null) goto L23;
        r0 = R.id.loginAuthBg;
        View r5 = androidx.viewbinding.b.a(r13, R.id.loginAuthBg);
        if (r5 == null) goto L23;
        r0 = R.id.loginAuthDesc;
        TextView r6 = (TextView) androidx.viewbinding.b.a(r13, R.id.loginAuthDesc);
        if (r6 == null) goto L23;
        r0 = R.id.loginAuthSwitch;
        SwitchButton r7 = (SwitchButton) androidx.viewbinding.b.a(r13, R.id.loginAuthSwitch);
        if (r7 == null) goto L23;
        r0 = R.id.loginAuthTitle;
        TextView r8 = (TextView) androidx.viewbinding.b.a(r13, R.id.loginAuthTitle);
        if (r8 == null) goto L23;
        r0 = R.id.recyclerView;
        YYRecyclerView r9 = (YYRecyclerView) androidx.viewbinding.b.a(r13, R.id.recyclerView);
        if (r9 == null) goto L23;
        r0 = R.id.statusLayout;
        CommonStatusLayout r10 = (CommonStatusLayout) androidx.viewbinding.b.a(r13, R.id.statusLayout);
        if (r10 == null) goto L23;
        r0 = R.id.switchBtnOverlap;
        View r11 = androidx.viewbinding.b.a(r13, R.id.switchBtnOverlap);
        if (r11 == null) goto L23;
        r0 = R.id.titleBar;
        SimpleTitleBar r12 = (SimpleTitleBar) androidx.viewbinding.b.a(r13, R.id.titleBar);
        if (r12 == null) goto L23;
        return new d((YYLinearLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static d c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.account_security_device_manage_v2_window, r3, false);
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
