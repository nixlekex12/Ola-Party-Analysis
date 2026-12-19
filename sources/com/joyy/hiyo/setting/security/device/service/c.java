package com.joyy.hiyo.setting.security.device.service;

import android.view.View;
import androidx.core.view.ViewCompat;
import com.joyy.hiyo.setting.security.devicemanage.DeviceManageV2Window;
import com.yy.appbase.service.o0;
import com.yy.framework.core.ui.DefaultWindow;
import java.lang.ref.WeakReference;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class c implements com.yy.hiyo.login.security.setting.f {

    @Nullable
    private WeakReference<DefaultWindow> a;

    @SourceDebugExtension
    public static final class a implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ c b;
        final /* synthetic */ DeviceManageV2Window c;

        public a(View r1, c r2, DeviceManageV2Window r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            this.a.removeOnAttachStateChangeListener(this);
            c.b(this.b, new WeakReference(this.c));
            DeviceManageV2Window r4 = this.c;
            if (ViewCompat.a0(r4) == true) goto L5;
            c.b(this.b, null);
            return;
        L5:
            r4.addOnAttachStateChangeListener(new b(r4, this.b));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }
    }

    @SourceDebugExtension
    public static final class b implements View.OnAttachStateChangeListener {
        final /* synthetic */ View a;
        final /* synthetic */ c b;

        public b(View r1, c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(@NotNull View r2) {
            Intrinsics.checkNotNullParameter(r2, "view");
            this.a.removeOnAttachStateChangeListener(this);
            c.b(this.b, null);
        }
    }

    public c() {
    }

    public static final /* synthetic */ void b(c r0, WeakReference r1) {
        r0.a = r1;
    }

    @Override // com.yy.appbase.service.n0
    @NotNull
    public com.yy.framework.core.m getEnv() {
        return com.yy.hiyo.login.security.setting.f.a.a(this);
    }

    @Override // com.yy.hiyo.login.security.setting.f
    public void id() {
        WeakReference<DefaultWindow> r0 = this.a;
        if (r0 == null) goto L5;
        DefaultWindow r1 = r0.get();
    L6:
        DeviceManagerServiceKt.a();
        if (r1 != null) goto L9;
    L11:
        DeviceManageV2Window r2 = new DeviceManageV2Window();
        if (ViewCompat.a0(r2) == false) goto L17;
        b(this, new WeakReference(r2));
        if (ViewCompat.a0(r2) == true) goto L16;
        b(this, null);
    L19:
        o0.c(this, r2, false, 2, null);
    L20:
        com.joyy.hiyo.setting.b.a.a("device_management_show", j0.e(kotlin.o.a("uid", String.valueOf(com.yy.appbase.account.b.n()))));
        return;
    L16:
        View.OnAttachStateChangeListener r3 = new b(r2, this);
    L18:
        r2.addOnAttachStateChangeListener(r3);
        goto L19
    L17:
        r3 = new a(r2, this, r2);
        goto L18
    L9:
        if (r1.isAttachedToWindow() == false) goto L11;
        getEnv().k2().n(r1, true);
        goto L20
    L5:
        r1 = null;
        goto L6
    }
}
