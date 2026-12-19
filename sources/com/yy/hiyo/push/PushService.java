package com.yy.hiyo.push;

import android.app.Activity;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.DontProguardClass;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.push.base.e;
import com.yy.pushsvc.YYPush;
import com.yy.pushsvc.simplify.AppPushInfo;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class PushService implements com.yy.hiyo.push.base.c, t {

    @Nullable
    private volatile e callback;

    @NotNull
    private final j pushHelper$delegate;

    @NotNull
    private final j pushParamUtil$delegate;

    public PushService() {
        z.i().p(a0.F, this);
        this.pushHelper$delegate = k.b(PushService$pushHelper$2.INSTANCE);
        this.pushParamUtil$delegate = k.b(PushService$pushParamUtil$2.INSTANCE);
    }

    private final a getPushHelper() {
        return (a) this.pushHelper$delegate.getValue();
    }

    private final b getPushParamUtil() {
        return (b) this.pushParamUtil$delegate.getValue();
    }

    @Override // com.yy.hiyo.push.base.c
    @NotNull
    /* JADX INFO: renamed from: getPushHelper, reason: collision with other method in class */
    public com.yy.hiyo.push.base.a mo790getPushHelper() {
        return getPushHelper();
    }

    @NotNull
    /* JADX INFO: renamed from: getPushParamUtil, reason: collision with other method in class */
    public com.yy.hiyo.push.base.b m791getPushParamUtil() {
        return getPushParamUtil();
    }

    @Override // com.yy.hiyo.push.base.c
    @Nullable
    public e getUnReadHandler() {
        return this.callback;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable final y r4) {
        boolean r0 = false;
        if (r4 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        com.yy.weight.extensions.k.u(this, new AnonymousClass1(r4, this));
        return;
    L10:
        return;
    L5:
        if (r4.a != a0.F) goto L7;
        r0 = true;
        goto L7
    }

    public void reportCustomShow(long r2) {
        YYPush.getInstance().reportPushShow(r2);
    }

    public void setPushTestEnv() {
        m.l("PushService", "setPushTestEnv", new Object[0]);
        AppPushInfo.setTestEnv(g.b, true);
    }

    public void setSuspendStrategyEnable(boolean r2) {
        YYPush.getInstance().setSuspendStrategyEnable(r2);
    }

    @Override // com.yy.hiyo.push.base.c
    public void setUnReadHandler(@NotNull e r2) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        this.callback = r2;
    }

    @Override // com.yy.hiyo.push.base.c
    public void uploadFcmClickEvtToHiido(@Nullable Activity r7, long r8, long r10) {
        YYPush.getInstance().uploadFcmClickEvtToHiido(r7, r8, r10);
    }
}
