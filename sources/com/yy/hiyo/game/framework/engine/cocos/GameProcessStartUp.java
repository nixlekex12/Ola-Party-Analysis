package com.yy.hiyo.game.framework.engine.cocos;

import androidx.annotation.Keep;
import com.hiyo.gamebase.log.ILogger;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.yylite.commonbase.crash.CrashSdk;
import com.yy.yylite.commonbase.hiido.l;
import com.yy.yylite.crash.CrashSdkHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class GameProcessStartUp implements com.yy.hiyo.game.utils.c.a {

    public static final class a implements ILogger {
        a() {
        }

        @Override // com.hiyo.gamebase.log.ILogger
        public void onMessage(int r3, @NotNull String r4, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            if (r3 != 2) goto L5;
            com.yy.hago.xlog.g.z(r4, r5, new Object[0]);
            return;
        L5:
            if (r3 != 3) goto L7;
            com.yy.hago.xlog.g.d(r4, r5, new Object[0]);
            return;
        L7:
            if (r3 != 4) goto L9;
            com.yy.hago.xlog.g.r(r4, r5, new Object[0]);
            return;
        L9:
            if (r3 != 5) goto L11;
            com.yy.hago.xlog.g.A(r4, r5, new Object[0]);
            return;
        L11:
            if (r3 != 6) goto L23;
            com.yy.hago.xlog.g.f(r4, r5, new Object[0]);
            return;
        }

        @Override // com.hiyo.gamebase.log.ILogger
        public void onMessage(int r3, @NotNull String r4, @NotNull String r5, @Nullable Throwable r6) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.TAG);
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            if (r3 != 2) goto L5;
            com.yy.hago.xlog.g.z(r4, r5, new Object[0]);
            return;
        L5:
            if (r3 != 3) goto L7;
            com.yy.hago.xlog.g.d(r4, r5, new Object[0]);
            return;
        L7:
            if (r3 != 4) goto L9;
            com.yy.hago.xlog.g.r(r4, r5, new Object[0]);
            return;
        L9:
            if (r3 != 5) goto L11;
            com.yy.hago.xlog.g.A(r4, r5, new Object[0]);
            return;
        L11:
            if (r3 != 6) goto L23;
            com.yy.hago.xlog.g.e(r4, r5, r6, new Object[0]);
            return;
        }
    }

    public GameProcessStartUp() {
    }

    public static /* synthetic */ List a() {
        return initCrashSdk$lambda$3();
    }

    private final void initCrashSdk() {
        CrashSdk.INSTANCE.init(true, -1, l.a(), 1000, null);
        CrashSdkHelper.INSTANCE.setUserLogProvider(new k());
        com.hiyo.gamebase.a.a.b(AnonymousClass2.INSTANCE);
    }

    private static final List initCrashSdk$lambda$3() {
        com.yy.hago.xlog.g.j();
        ArrayList r0 = new ArrayList();
        List<String> r1 = com.yy.yylite.crash.h.e(com.yy.base.g.b.getPackageName());
        if (r1 == null) goto L5;
        Intrinsics.checkNotNullExpressionValue(r1, "getLogPathList(RuntimeCo…ationContext.packageName)");
        r0.addAll(r1);
    L5:
        List<String> r2 = com.yy.yylite.crash.h.e(com.yy.base.g.n);
        if (r2 == null) goto L8;
        Intrinsics.checkNotNullExpressionValue(r2, "getLogPathList(RuntimeContext.sCurProcessName)");
        r0.addAll(r2);
    L8:
        return r0;
    }

    @Override // com.yy.hiyo.game.utils.c.a
    public void onCreate() {
        initCrashSdk();
        com.hiyo.engine.game.a.c(new a());
    }
}
