package com.joyy.hiyo.setting.security.devicemanage;

import android.app.Dialog;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.joyy.hido.setting.databinding.l;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.hiyo.login.security.setting.AccountDevice;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class DeviceManageAddTrustDevicePanel extends YYFrameLayout {

    @NotNull
    private final l a;

    public static final class a implements com.yy.framework.core.ui.dialog.frame.f {
        final /* synthetic */ DeviceManageAddTrustDevicePanel a;

        a(DeviceManageAddTrustDevicePanel r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public /* synthetic */ void beforeShow(Dialog r1) {
            com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public int getId() {
            return 0;
        }

        @Override // com.yy.framework.core.ui.dialog.frame.f
        public void init(@NotNull Dialog r4) {
            Intrinsics.checkNotNullParameter(r4, "dialog");
            r4.setCanceledOnTouchOutside(true);
            Window r0 = r4.getWindow();
            if (r0 == null) goto L5;
            WindowManager.LayoutParams r1 = r0.getAttributes();
        L7:
            if (r1 == null) goto L9;
            r1.gravity = 80;
            r1.width = -1;
            r1.height = -1;
            Window r2 = r4.getWindow();
            Intrinsics.e(r2);
            r2.setAttributes(r1);
        L9:
            r4.setContentView(this.a, new ViewGroup.LayoutParams(-1, -1));
            return;
        L5:
            r1 = null;
            goto L7
        }
    }

    @JvmOverloads
    public DeviceManageAddTrustDevicePanel(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        l r7 = l.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Acc…hAddListBinding::inflate)");
        this.a = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = l.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ DeviceManageAddTrustDevicePanel(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void gc(com.yy.framework.core.ui.dialog.frame.h r0, View r1) {
        lc(r0, r1);
    }

    public static /* synthetic */ void hc(com.yy.framework.core.ui.dialog.frame.h r0, View r1) {
        mc(r0, r1);
    }

    public static final /* synthetic */ l jc(DeviceManageAddTrustDevicePanel r0) {
        return r0.a;
    }

    private static final void lc(com.yy.framework.core.ui.dialog.frame.h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$manager");
        r0.g();
    }

    private static final void mc(com.yy.framework.core.ui.dialog.frame.h r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "$manager");
        r0.g();
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setData(@NotNull final Function1<? super List<AccountDevice>, Unit> r4) {
        Intrinsics.checkNotNullParameter(r4, "onDevicesAdd");
        m.l("AccountSecurity.DeviceManageAddTrustDevicePanel", "setData", new Object[0]);
        final com.yy.hiyo.login.security.setting.e r0 = (com.yy.hiyo.login.security.setting.e) ServiceManagerProxy.getService(com.yy.hiyo.login.security.setting.e.class);
        r0.cI(new DeviceManageAddTrustDevicePanel$setData$1$1(this, r0, r4), DeviceManageAddTrustDevicePanel$setData$1$2.INSTANCE);
    }

    public final void show() {
        final com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(getContext());
        r0.x(new a(this));
        this.a.c.setOnClickListener(new c(r0));
        setOnClickListener(new d(r0));
    }
}
