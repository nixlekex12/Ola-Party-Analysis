package com.yy.hiyo.gamelist.growth;

import android.os.Message;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.growth.AbsExperiment;
import com.yy.appbase.service.home.PageType;
import com.yy.appbase.unifyconfig.config.h5;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.a0;
import com.yy.framework.core.y;
import com.yy.hiyo.annotations.GrowthExperimentCreator;
import java.util.Calendar;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public final class NoActionLudoExperiment extends AbsExperiment {

    @NotNull
    public static final a q = null;
    private long l;
    private int m;
    private boolean n;
    private boolean o;

    @Nullable
    private volatile h5.b0 p;

    @GrowthExperimentCreator
    public static final class NoActionLudoExperimentCreator extends com.yy.appbase.growth.d {
        public NoActionLudoExperimentCreator() {
        }

        @Override // com.yy.appbase.growth.d
        @NotNull
        protected AbsExperiment p() {
            return new NoActionLudoExperiment();
        }

        @Override // com.yy.appbase.growth.d
        protected boolean s() {
            return com.yy.base.env.a.c();
        }

        @Override // com.yy.appbase.growth.d
        public boolean t() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        public boolean w() {
            return true;
        }

        @Override // com.yy.appbase.growth.d
        protected boolean y() {
            return true;
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        q = new a(null);
    }

    public NoActionLudoExperiment() {
        m("NoActionLudoExperiment");
        this.l = com.yy.appbase.account.a.a().getLong("key_ludo_action_date", 0);
        this.m = com.yy.appbase.account.a.a().getInt("key_ludo_guide_times", 0);
    }

    public static /* synthetic */ void S(h5.b0 r0) {
        V(r0);
    }

    private final h5.b0 T() {
        h5.b0 r5 = null;
        h5.b0 r6 = this.p;     // Catch: Exception -> L40
        if (r6 == null) goto L47;
    L42:
        if (r6 == null) goto L44;
        return r6;
    L44:
        return new h5.b0();
    L47:
        h5 r7 = d();     // Catch: Exception -> L38
        if (r7 == null) goto L10;
        h5.m r8 = r7.a();     // Catch: Exception -> L38
        if (r8 == null) goto L10;
        r6 = r8.r();     // Catch: Exception -> L38
    L11:
        if (r6 == null) goto L13;
        U(r6);     // Catch: Exception -> L38
        goto L42
    L13:
        String r9 = com.yy.appbase.account.a.a().getString("key_ludo_config", null);     // Catch: Exception -> L38
        if (r9 != null) goto L16;
    L19:
        boolean r10 = true;
    L20:
        if (r10 == true) goto L42;
        JSONObject r11 = com.yy.base.utils.json.a.f(r9);     // Catch: Exception -> L38
        h5.b0 r12 = new h5.b0();     // Catch: Exception -> L38
    L36:
        e = e;
        r5 = r12;
    L41:
        com.yy.base.logger.m.c("NoActionLudoExperiment", "getLocalConfig error", e, new Object[0]);
        r6 = r5;
        goto L42
    L23:
        if (r11.has("game_id") == false) goto L26;
        String r3 = r11.optString("game_id", "");     // Catch: Exception -> L36
        Intrinsics.checkNotNullExpressionValue(r3, "json.optString(\"game_id\", \"\")");     // Catch: Exception -> L36
        r12.e(r3);     // Catch: Exception -> L36
    L26:
        if (r11.has("threshold") == false) goto L29;
        r12.h(r11.optInt("threshold", 3));     // Catch: Exception -> L36
    L29:
        if (r11.has("limit") == false) goto L32;
        r12.f(r11.optInt("limit", 3));     // Catch: Exception -> L36
    L32:
        if (r11.has("switch_on") == false) goto L34;
        r12.g(r11.optBoolean("switch_on", true));     // Catch: Exception -> L36
    L34:
        this.p = r12;     // Catch: Exception -> L36
        r6 = r12;
        goto L42
    L16:
        if (r9.length() == 0) goto L19;
        r10 = false;
    L10:
        r6 = null;
    L38:
        e = e;
        r5 = r6;
    L40:
        e = e;
        goto L41
    }

    private final void U(final h5.b0 r2) {
        this.p = r2;
        u.q(new j(r2));
    }

    private static final void V(h5.b0 r3) {
        Intrinsics.checkNotNullParameter(r3, "$config");
        com.yy.appbase.account.a.a().putString("key_ludo_config", com.yy.base.utils.json.a.o(r3));     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.c("NoActionLudoExperiment", "save config error", e, new Object[0]);
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void E(@NotNull Message r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        int r0 = r4.what;
        if (r0 != com.yy.appbase.growth.l.S) goto L10;
        Object r5 = r4.obj;
        if ((r5 instanceof Boolean) == true) goto L7;
        return;
    L7:
        if (((Boolean) r5).booleanValue() == false) goto L22;
        this.n = true;
        T();
        return;
    L22:
        return;
    L10:
        if (r0 == com.yy.appbase.growth.l.U) goto L12;
        return;
    L12:
        if (this.n == false) goto L25;
        Object r6 = r4.obj;
        if ((r6 instanceof String) == false) goto L26;
        h5.b0 r1 = T();
        if (r1.c() == true) goto L18;
        return;
    L18:
        if (Intrinsics.c(r6, r1.a()) == false) goto L28;
        this.n = false;
        this.m++;
        com.yy.appbase.account.a.a().putInt("key_ludo_guide_times", this.m);
        return;
    L28:
        return;
    L26:
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    @Nullable
    public Object F(@NotNull Message r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
        int r0 = r7.what;
        if (r0 != com.yy.appbase.growth.l.V) goto L19;
        com.yy.hiyo.game.kvomodule.b r8 = (com.yy.hiyo.game.kvomodule.b) com.yy.appbase.kvomodule.e.i(com.yy.hiyo.game.kvomodule.b.class);
        String r1 = T().a();
        if (r1.length() <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 == false) goto L17;
        if (r8 == null) goto L11;
        Boolean r9 = Boolean.valueOf(r8.f(r1));
    L13:
        if (Intrinsics.c(r9, Boolean.FALSE) == false) goto L16;
        this.o = true;
        return r1;
    L16:
        com.yy.base.logger.m.l("NoActionLudoExperiment", "receive NO_ACTION_RANDOM_GAME ignore, has played: " + r1, new Object[0]);
    L29:
        return null;
    L11:
        r9 = null;
        goto L13
    L17:
        com.yy.base.logger.m.w("NoActionLudoExperiment", "receive NO_ACTION_RANDOM_GAME ignore, gameId is empty", new Object[0]);
        goto L29
    L7:
        r2 = false;
        goto L8
    L19:
        if (r0 != com.yy.appbase.growth.l.W) goto L29;
        if (this.o == false) goto L29;
        this.o = false;
        Object r10 = r7.obj;
        String r3 = T().a();
        if ((r10 instanceof String) == true) goto L25;
    L28:
        com.yy.base.logger.m.w("NoActionLudoExperiment", "receive NO_ACTION_GAME_EXTEND ignore, game: " + r10 + " is error", new Object[0]);
        goto L29
    L25:
        if (Intrinsics.c(r10, r3) == false) goto L28;
        JSONObject r11 = com.yy.base.utils.json.a.e();
        r11.put("action", 2);
        r11.put(RemoteMessageConst.MessageBody.PARAM, "");
        return r11.toString();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    public void G(@NotNull y r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.NOTIFICATION);
        if (r2.a != a0.x) goto L6;
        L();
        return;
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void I() {
        Q();
    }

    @Override // com.yy.appbase.growth.AbsExperiment
    protected void J(@Nullable String r1, @Nullable String r2, @Nullable PageType r3, @Nullable PageType r4) {
        super.J(r1, r2, r3, r4);
        if (Intrinsics.c(r2, "Game") == true) goto L7;
        if (Intrinsics.c(r2, "ChannelWindow") == true) goto L7;
        return;
    L7:
        if (com.yy.base.utils.m.s(Calendar.getInstance(), this.l) == true) goto L11;
        this.l = System.currentTimeMillis();
        com.yy.appbase.account.a.a().putLong("key_ludo_action_date", this.l);
        return;
    }

    @Override // com.yy.appbase.growth.e
    public void k(@NotNull h5 r2) {
        Intrinsics.checkNotNullParameter(r2, "config");
        super.k(r2);
        U(r2.a().r());
    }
}
