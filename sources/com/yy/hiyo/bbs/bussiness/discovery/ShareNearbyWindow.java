package com.yy.hiyo.bbs.bussiness.discovery;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.architecture.LifecycleWindow2;
import com.yy.hiyo.bbs.databinding.q3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ShareNearbyWindow extends LifecycleWindow2 {

    @NotNull
    private final q3 f;

    @NotNull
    private final DiscoverPeopleNearbySharePage g;

    public ShareNearbyWindow(@NotNull com.yy.hiyo.mvp.base.h r7, @NotNull com.yy.framework.core.ui.g0 r8, @NotNull com.yy.hiyo.bbs.base.x r9) {
        Intrinsics.checkNotNullParameter(r7, "context");
        Intrinsics.checkNotNullParameter(r8, "controller");
        Intrinsics.checkNotNullParameter(r9, RemoteMessageConst.MessageBody.PARAM);
        super(r7, r8, "ShareNearbyWindow");
        ViewGroup r10 = getBaseLayer();
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        boolean r1 = true;
        LayoutInflater r4 = LayoutInflater.from(r2);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r4, "from(context)");     // Catch: Exception -> L9
        if (r10 == null) goto L6;
        boolean r5 = true;
    L7:
        q3 r11 = q3.c(r4, r10, r5);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…rbyShareBinding::inflate)");
        this.f = r11;
        this.g = new DiscoverPeopleNearbySharePage(r7, 6, r9);
        return;
    L6:
        r5 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r2, e);
        LayoutInflater r3 = LayoutInflater.from(r2);
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");
        if (r10 != null) goto L14;
        r1 = false;
    L14:
        r11 = q3.c(r3, r10, r1);
        goto L15
    }

    private static final void Ac(ShareNearbyWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Activity r2 = com.yy.weight.extensions.k.n(r0);
        Intrinsics.e(r2);
        r2.onBackPressed();
    }

    public static /* synthetic */ void xc(ShareNearbyWindow r0, View r1) {
        Ac(r0, r1);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow
    @NotNull
    public View getNeedOffsetView() {
        SimpleTitleBar r0 = this.f.c;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.nearbyTitleBar");
        return r0;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isDarkMode() {
        return true;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onCreate() {
        super.onCreate();
        this.f.c.setNavOnClickListener(new i0(this));
        this.f.b.addView(this.g, -1, -1);
        this.g.init();
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onDestroy() {
        super.onDestroy();
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onPause() {
        this.g.hide();
        super.onPause();
    }

    @Override // com.yy.architecture.LifecycleWindow2
    protected void onResume() {
        super.onResume();
        this.g.show();
    }
}
