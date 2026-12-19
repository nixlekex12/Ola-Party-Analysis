package com.yy.hiyo.wallet.pay;

import androidx.annotation.Keep;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.framework.core.ui.DefaultWindow;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class PayService_GameKt {

    @NotNull
    private static final ConcurrentHashMap<String, String> a = null;

    @Keep
    @Nullable
    private static com.yy.hiyo.game.service.protocol.a lifecycle;

    @SourceDebugExtension
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            ((com.yy.hiyo.game.service.f) ServiceManagerProxy.getService(com.yy.hiyo.game.service.f.class)).registerGameLifecycle(new b());
        }
    }

    public static final class b extends com.yy.hiyo.game.service.protocol.a {
        b() {
            PayService_GameKt.d(this);
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onGameExited(@NotNull com.yy.hiyo.game.service.bean.j r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "context");
            super.onGameExited(r3, r4);
            com.yy.base.logger.m.l("PayService.Game", "onGameExited gid: " + PayService_GameKt.a(r3) + ", sessionId: " + PayService_GameKt.b(r3), new Object[0]);
            PayService_GameKt.c().remove(PayService_GameKt.a(r3));
        }

        @Override // com.yy.hiyo.game.service.protocol.a, com.yy.hiyo.game.service.protocol.c
        public void onLoadGameFinish(@NotNull com.yy.hiyo.game.service.bean.j r2, int r3, @Nullable DefaultWindow r4) {
            Intrinsics.checkNotNullParameter(r2, "context");
            super.onLoadGameFinish(r2, r3, r4);
            com.yy.base.logger.m.l("PayService.Game", "onLoadGameFinish gid: " + PayService_GameKt.a(r2) + ", sessionId: " + PayService_GameKt.b(r2), new Object[0]);
            PayService_GameKt.c().put(PayService_GameKt.a(r2), PayService_GameKt.b(r2));
        }
    }

    static {
        a = new ConcurrentHashMap();
    }

    public static final /* synthetic */ String a(com.yy.hiyo.game.service.bean.j r0) {
        return h(r0);
    }

    public static final /* synthetic */ String b(com.yy.hiyo.game.service.bean.j r0) {
        return i(r0);
    }

    public static final /* synthetic */ ConcurrentHashMap c() {
        return a;
    }

    public static final /* synthetic */ void d(com.yy.hiyo.game.service.protocol.a r0) {
        lifecycle = r0;
    }

    public static final void e(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "<this>");
        com.yy.base.taskexecutor.u.X(new a(), 2000);
    }

    public static final void f(@NotNull f r8, @Nullable com.yy.hiyo.wallet.base.pay.bean.d r9) {
        Intrinsics.checkNotNullParameter(r8, "<this>");
        if (r9 != null) goto L5;
        return;
    L5:
        Object r0 = r9.g("sessionId");
        String r2 = null;
        if ((r0 instanceof String) == false) goto L8;
        String r1 = (String) r0;
    L9:
        String r3 = "";
        if (r1 != null) goto L12;
        r1 = "";
    L12:
        Object r4 = r9.g("gameId");
        if ((r4 instanceof String) == false) goto L15;
        String r5 = (String) r4;
    L16:
        if (r5 != null) goto L18;
        r5 = "";
    L18:
        boolean r6 = true;
        if (r5.length() != 0) goto L21;
        boolean r7 = true;
    L22:
        if (r7 == false) goto L27;
        Object r10 = r9.g("gid");
        if ((r10 instanceof String) == false) goto L26;
        r2 = (String) r10;
    L26:
        r5 = r2;
    L27:
        if (r5 != null) goto L30;
        r5 = "";
    L30:
        if (r5.length() != 0) goto L32;
        boolean r11 = true;
    L33:
        if (r11 == false) goto L41;
        String r12 = r9.j();
        if (r12 == null) goto L40;
        Intrinsics.checkNotNullExpressionValue(r12, "h5Expand");
        String r13 = g(r12);
        if (r13 == null) goto L40;
        r3 = r13;
    L40:
        r5 = r3;
    L41:
        com.yy.base.logger.m.l("PayService.Game", "addGameParam gid: " + r5 + ", sessionId: " + r1, new Object[0]);
        if (r5.length() != 0) goto L44;
        boolean r14 = true;
    L45:
        if (r14 == false) goto L47;
        return;
    L47:
        if (r1.length() > 0) goto L50;
        r6 = false;
    L50:
        if (r6 == true) goto L58;
        String r15 = a.get(r5);
        if (r15 != null) goto L55;
        return;
    L55:
        r9.a("sessionId", r15);
        com.yy.base.logger.m.l("PayService.Game", "addGameParam gid: " + r5 + ", cacheSessionId: " + r15, new Object[0]);
        return;
    L58:
        return;
    L44:
        r14 = false;
        goto L45
    L32:
        r11 = false;
        goto L33
    L21:
        r7 = false;
        goto L22
    L15:
        r5 = null;
        goto L16
    L8:
        r1 = null;
        goto L9
    }

    private static final String g(String r6) {
        String r3 = "";
        if (kotlin.text.h.U(r6, "gameId", false, 2, null) == false) goto L23;
        JSONObject r2 = new JSONObject(r6);     // Catch: Exception -> L18
        String r4 = r2.optString("clientGid");     // Catch: Exception -> L18
        if (r4 != null) goto L8;
        r4 = "";
    L8:
        if (r4.length() != 0) goto L10;
        boolean r5 = true;
    L11:
        if (r5 == false) goto L24;
        String r7 = r2.optString("gameId");     // Catch: Exception -> L18
        if (r7 == null) goto L16;
        r3 = r7;
    L16:
        r4 = r3;
    L24:
        return r4;
    L10:
        r5 = false;
    L18:
        e = move-exception;
        com.yy.base.logger.m.d("PayService.Game", "expandGid json " + r6 + ", error: " + e, new Object[0]);
        return "";
    L23:
        return "";
    }

    private static final String h(com.yy.hiyo.game.service.bean.j r0) {
        String r1 = r0.getGameInfo().gid;
        if (r1 != null) goto L6;
        return "";
    L6:
        return r1;
    }

    private static final String i(com.yy.hiyo.game.service.bean.j r3) {
        return "" + r3.getExtendValue("session_id", 0L);
    }
}
