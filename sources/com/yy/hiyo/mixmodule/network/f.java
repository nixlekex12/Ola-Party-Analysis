package com.yy.hiyo.mixmodule.network;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.utils.x0;
import com.yy.weight.SwitchButton;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class f extends YYFrameLayout {

    @NotNull
    private final a a;

    public f(@NotNull Context r2, @NotNull a r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        super(r2);
        this.a = r3;
        LayoutInflater.from(r2).inflate(R.layout.layout_network_setting_page, this);
        SwitchButton r4 = (SwitchButton) findViewById(R.id.switchWifi);
        r4.setChecked(r3.iy());
        r4.setOnCheckedChangeListener(new c(this));
        SimpleTitleBar r5 = (SimpleTitleBar) findViewById(R.id.titleBar);
        r5.setLeftTitle(x0.k(R.string.network_setting));
        r5.C3(R.drawable.icon_nav_back, new d(this));
        findViewById(R.id.emptyView).setOnClickListener(new e());
    }

    public static /* synthetic */ void gc(f r0, SwitchButton r1, boolean r2, boolean r3) {
        mc(r0, r1, r2, r3);
    }

    public static /* synthetic */ void hc(f r0, View r1) {
        pc(r0, r1);
    }

    public static /* synthetic */ void jc(View r0) {
        lc(r0);
    }

    private static final void lc(View r0) {
    }

    private static final void mc(f r0, SwitchButton r1, boolean r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        if (r3 == false) goto L6;
        r0.a.oc();
        return;
    }

    private static final void pc(f r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a.v();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
