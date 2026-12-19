package com.joyy.hiyo.setting.security.device.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.joyy.hido.setting.databinding.f0;
import com.joyy.hiyo.setting.security.password.ISecurityPasswordService;
import com.joyy.hiyo.setting.security.password.SecurityPasswordData;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.login.security.setting.AccountSecurityData;
import com.yy.hiyo.login.security.setting.BossConfig;
import com.yy.hiyo.login.security.setting.c;
import com.yy.hiyo.login.security.setting.f;
import com.yy.weight.extensions.k;
import kotlin.collections.j0;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class DeviceManageEntryView extends YYLinearLayout {

    @NotNull
    private final f0 a;

    @NotNull
    private final com.yy.base.event.kvo.helper.a b;

    @SourceDebugExtension
    public static final class a<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        /* JADX INFO: renamed from: com.joyy.hiyo.setting.security.device.ui.DeviceManageEntryView$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C0577a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public C0577a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public a(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(c.class, new C0577a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(ISecurityPasswordService.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    @JvmOverloads
    public DeviceManageEntryView(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        f0 r7 = f0.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Sim…EntryRowBinding::inflate)");
        this.a = r7;
        this.b = new com.yy.base.event.kvo.helper.a(this);
        k.E(this);
        setOrientation(0);
        setBackgroundResource(R.drawable.setting_item_selector);
        float r0 = 15;
        setPadding(w0.d(r0), 0, w0.d(r0), 0);
        setGravity(16);
        r7.b.setText(x0.k(R.string.setting_device_manage));
        setOnClickListener(new com.joyy.hiyo.setting.security.device.ui.a());
        ServiceManagerProxy.b(new a(new AnonymousClass2(this)));
        ServiceManagerProxy.b(new b(new AnonymousClass3(this)));
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = f0.b(r8, this);
        goto L7
    }

    @KvoMethodAnnotation(name = "bossConfig", sourceClass = AccountSecurityData.class, thread = 1)
    private final void onEntryVisibleChanged(com.yy.base.event.kvo.b r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("onEntryVisibleChanged ");
        BossConfig r5 = (BossConfig) r4.o();
        if (r5 == null) goto L5;
        Boolean r6 = Boolean.valueOf(r5.isDeviceManageVisible());
    L6:
        r0.append(r6);
        r0.append(", isGuest ");
        r0.append(com.yy.appbase.account.b.r());
        String r7 = r0.toString();
        int r1 = 0;
        m.l("DeviceManageRowView", r7, new Object[0]);
        if (z() == true) goto L10;
        r1 = 8;
    L10:
        setVisibility(r1);
        return;
    L5:
        r6 = null;
        goto L6
    }

    @KvoMethodAnnotation(name = "isSecurityPasswordEnable", sourceClass = SecurityPasswordData.class, thread = 1)
    private final void onSecurityPasswordEnableChanged(com.yy.base.event.kvo.b r4) {
        int r0 = 0;
        m.l("LoginHistoryEntryView", "onSecurityPasswordEnableChanged isSecurityPasswordEnable " + r4.o(), new Object[0]);
        if (z() == true) goto L6;
        r0 = 8;
    L6:
        setVisibility(r0);
    }

    public static /* synthetic */ void r(View r0) {
        s(r0);
    }

    private static final void s(View r2) {
        ((f) ServiceManagerProxy.getService(f.class)).id();
        com.joyy.hiyo.setting.b.a.a("device_management_enter_click", j0.e(o.a("uid", String.valueOf(com.yy.appbase.account.b.n()))));
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a u(DeviceManageEntryView r0) {
        return r0.b;
    }

    private final boolean z() {
        if (com.yy.appbase.account.b.r() == false) goto L5;
    L7:
        return false;
    L5:
        if (((c) ServiceManagerProxy.getService(c.class)).M().getBossConfig().isDeviceManageVisible() == false) goto L7;
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
