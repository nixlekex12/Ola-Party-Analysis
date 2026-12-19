package com.yy.hiyo.driftbottle;

import android.content.Context;
import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.hiyo.driftbottle.ui.DriftBottleWindow;
import com.yy.hiyo.im.q;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class b extends k {

    @NotNull
    public static final a b = null;

    @Nullable
    private DriftBottleWindow a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public b(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
    }

    private final void tO() {
        DriftBottleWindow r0 = this.a;
        if (r0 == null) goto L5;
        r0.destroy();
        this.mWindowMgr.p(true, r0);
    L5:
        this.a = null;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@NotNull Message r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
        if (r3.what != com.yy.appbase.a.j.a) goto L9;
        com.yy.base.logger.m.l("DriftBottleController", "OPEN_DRIFT_BOTTLE_PAGE", new Object[0]);
        ((com.yy.hiyo.driftbottlebase.a) ServiceManagerProxy.getService(com.yy.hiyo.driftbottlebase.a.class)).KG();
        if (this.a != null) goto L7;
        Context r0 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r0, "mContext");
        this.a = new DriftBottleWindow(r0, this);
    L7:
        this.mWindowMgr.r(this.a, true);
        c.a.f();
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@Nullable y r3) {
        super.notify(r3);
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L10;
        ((com.yy.hiyo.driftbottlebase.a) ServiceManagerProxy.getService(com.yy.hiyo.driftbottlebase.a.class)).KG();
        return;
    L10:
        return;
    L5:
        if (r3.a != q.a) goto L7;
        r0 = true;
        goto L7
    }

    public void onBack() {
        tO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r2) {
        super.onWindowDetach(r2);
        if (Intrinsics.c(this.a, r2) == false) goto L9;
        DriftBottleWindow r3 = this.a;
        if (r3 == null) goto L7;
        r3.destroy();
    L7:
        this.a = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowShown(@Nullable AbstractWindow r1) {
        super.onWindowShown(r1);
        ((com.yy.hiyo.driftbottlebase.a) ServiceManagerProxy.getService(com.yy.hiyo.driftbottlebase.a.class)).KG();
    }
}
