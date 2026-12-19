package com.yy.socialplatform.platform.tiktok.ad;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class f {

    @NotNull
    public static final f a = null;

    @Nullable
    private static volatile Boolean b;

    @NotNull
    private static final List<Function1<Boolean, Unit>> c = null;
    private static volatile boolean d;

    public static final class a implements PAGSdk.PAGInitCallback {
        final /* synthetic */ long a;

        a(long r1) {
            this.a = r1;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
        public void fail(int r6, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            if (Intrinsics.c(f.b(), Boolean.TRUE) == false) goto L6;
            m.w("FTAdvPangle.PangleSdkInitor", "initSdkInternal fail, but initSuccess is true, ignore: " + r6 + ", " + r7, new Object[0]);
            return;
        L6:
            m.l("FTAdvPangle.PangleSdkInitor", "initSdkInternal init fail: " + r6 + ", " + r7, new Object[0]);
            f.d(Boolean.FALSE);
            f.c(f.a, false);
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
        public void success() {
            f r0 = f.a;
            f.d(Boolean.TRUE);
            f.c(f.a, true);
            m.l("FTAdvPangle.PangleSdkInitor", "initSdkInternal success: " + (System.currentTimeMillis() - this.a) + " ms", new Object[0]);
        }
    }

    static {
        a = new f();
        c = new ArrayList();
    }

    private f() {
    }

    public static /* synthetic */ void a(long r0) {
        i(r0);
    }

    public static final /* synthetic */ Boolean b() {
        return b;
    }

    public static final /* synthetic */ void c(f r0, boolean r1) {
        r0.j(r1);
    }

    public static final /* synthetic */ void d(Boolean r0) {
        b = r0;
    }

    private final PAGConfig f() {
        PAGConfig r0 = new PAGConfig.Builder().appId(g.a()).debugLog(true).setPackageName("com.live.party").appIcon(R.mipmap.ic_launcher).supportMultiProcess(false).build();
        Intrinsics.checkNotNullExpressionValue(r0, "Builder()\n            .a…true\n            .build()");
        return r0;
    }

    private final void h(Context r7) {
        m.l("FTAdvPangle.PangleSdkInitor", "initSdkInternal " + r7, new Object[0]);
        final long r4 = System.currentTimeMillis();
        m.l("FTAdvPangle.PangleSdkInitor", "initSdkInternal start init", new Object[0]);     // Catch: Throwable -> L5
        PAGSdk.init(r7, f(), new a(r4));     // Catch: Throwable -> L5
    L7:
        u.V(5000, new e(r4));
        return;
    L5:
        th = move-exception;
        b = Boolean.FALSE;
        m.e("FTAdvPangle.PangleSdkInitor", th);
        j(false);
        goto L7
    }

    private static final void i(long r3) {
        if (b != null) goto L6;
        m.l("FTAdvPangle.PangleSdkInitor", "initSdk timeout: " + (System.currentTimeMillis() - r3) + " ms", new Object[0]);
        b = Boolean.FALSE;
        a.j(false);
        return;
    }

    private final void j(boolean r4) {
        Iterator r0 = r.U0(c).iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        ((Function1) r0.next()).invoke(Boolean.valueOf(r4));
        goto L4
    L6:
        c.clear();
    }

    public final void e(@NotNull Function1<? super Boolean, Unit> r2) {
        Intrinsics.checkNotNullParameter(r2, "next");
        if (b == null) goto L5;
        Boolean r0 = b;
        Intrinsics.e(r0);
        r2.invoke(r0);
        return;
    L5:
        c.add(r2);
        if (d == true) goto L10;
        Context r3 = com.yy.base.g.b;
        Intrinsics.checkNotNullExpressionValue(r3, "sApplicationContext");
        g(r3);
        return;
    }

    public final void g(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        if (d == false) goto L5;
        return;
    L5:
        d = true;
        h(r2);
    }
}
