package com.joyy.hiyo.setting.security.password.ui.setpassword;

import android.view.ViewGroup;
import android.view.ViewParent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.EmptyWindow;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public class BasePasswordWindow extends EmptyWindow {

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ BasePasswordWindow a;

        public a(BasePasswordWindow r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.yy.framework.core.z.i().p(com.yy.framework.core.a0.D0, this.a);
        }
    }

    public BasePasswordWindow(@NotNull String r2, @NotNull com.yy.framework.core.m r3, @Nullable Integer r4, @NotNull com.yy.appbase.service.d r5) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "env");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r2, r3, r4, r5);
        com.yy.base.taskexecutor.u.X(new a(this), 0);
    }

    public /* synthetic */ BasePasswordWindow(String r1, com.yy.framework.core.m r2, Integer r3, com.yy.appbase.service.d r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = ((com.yy.appbase.service.h) ServiceManagerProxy.getService(com.yy.appbase.service.h.class)).mN();
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = -1;
    L9:
        if ((r5 & 8) == 0) goto L11;
        r4 = new com.yy.appbase.service.d(r2);
    L11:
        this(r1, r2, r3, r4);
    }

    @Override // com.yy.framework.core.ui.AbstractWindow, com.yy.framework.core.t
    public void notify(@NotNull com.yy.framework.core.y r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.NOTIFICATION);
        super.notify(r5);
        if (r5.a != com.yy.framework.core.a0.D0) goto L22;
        com.yy.base.logger.m.l("AccountSecurity.BasePasswordWindow", "close password window " + getName() + ", " + isAttachToWindow(), new Object[0]);
        com.yy.weight.extensions.k.E(this);
    L9:
        e = move-exception;
        com.yy.base.logger.m.c("AccountSecurity.BasePasswordWindow", "close password window " + getName() + " error", e, new Object[0]);
    L12:
        if (getParent() != null) goto L14;
        return;
    L14:
        if ((getParent() instanceof ViewGroup) == false) goto L28;
        ViewParent r6 = getParent();     // Catch: Exception -> L17
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L17
        ((ViewGroup) r6).removeView(this);     // Catch: Exception -> L17
        return;
    L17:
        e = move-exception;
        com.yy.base.logger.m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L30;
        throw e;
    L30:
        return;
    L28:
        return;
    L6:
        if (isAttachToWindow() == false) goto L12;
        getEnv().k2().u(this, false);     // Catch: Exception -> L9
        goto L12
    }

    @Override // com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        com.yy.base.logger.m.l("AccountSecurity.BasePasswordWindow", "onDetached " + getName(), new Object[0]);
        com.yy.framework.core.z.i().t(com.yy.framework.core.a0.D0, this);
    }
}
