package com.yy.game.gamemodule.pkgame.tools;

import android.os.Bundle;
import android.os.Message;
import androidx.annotation.WorkerThread;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.o8;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.v;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.srv.gamemall.CheckFakeStrategyReq;
import net.ihago.ymicro.srv.gamemall.GameMallNotify;
import net.ihago.ymicro.srv.gamemall.GameProp;
import net.ihago.ymicro.srv.gamemall.GetGamePropsConfReq;
import net.ihago.ymicro.srv.gamemall.GetGamePropsConfRes;
import net.ihago.ymicro.srv.gamemall.NotifyUri;
import net.ihago.ymicro.srv.gamemall.SendPropNotify;
import net.ihago.ymicro.srv.gamemall.UseGamePropReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class PkGameToolsService implements com.yy.game.gamemodule.pkgame.tools.c {

    @NotNull
    private final Map<String, PkGameTools> a;

    @NotNull
    private com.yy.game.gamemodule.pkgame.tools.e b;

    @NotNull
    private final PkGameTools c;

    @NotNull
    private final net.ihago.ymicro.srv.gamemall.a d;

    @NotNull
    private final d f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[NotifyUri.values().length];
            r0[NotifyUri.ENU_SEND_PROP.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ PkGameToolsService a;

        public b(PkGameToolsService r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            List<com.yy.game.gamemodule.pkgame.tools.f> r0 = this.a.l().getTools();
            ArrayList r1 = new ArrayList();
            Iterator<T> r2 = r0.iterator();
        L4:
            if (r2.hasNext() == false) goto L6;
            r.A(r1, ((com.yy.game.gamemodule.pkgame.tools.f) r2.next()).c());
            goto L4
        L6:
            Iterator r3 = r1.iterator();
        L8:
            if (r3.hasNext() == false) goto L15;
            Object r4 = r3.next();
            if (((g) r4).c() != this.a.l().getSplashInkId()) goto L12;
            boolean r5 = true;
        L13:
            if (r5 == false) goto L8;
        L16:
            g r6 = (g) r4;
            if (r6 != null) goto L19;
            m.w("PkGameToolsService", "checkFakeStrategy, not found splashInkId " + this.a.l().getSplashInkId(), new Object[0]);
            return;
        L19:
            boolean r7 = r6.f().contains(this.a.l().getPkInfo().a());
            m.l("PkGameToolsService", "checkFakeStrategy, splashInkId " + this.a.l().getSplashInkId() + ", needRequest:" + r7, new Object[0]);
            if (r7 == false) goto L30;
            net.ihago.ymicro.srv.gamemall.a r8 = PkGameToolsService.c(this.a);
            CheckFakeStrategyReq r9 = new CheckFakeStrategyReq.Builder().gid(this.a.l().getPkInfo().a()).oppo_uid(Long.valueOf(this.a.l().getPkInfo().c())).build();
            Intrinsics.checkNotNullExpressionValue(r9, "Builder()\n              …                 .build()");
            r8.a(r9).e();
            return;
        L30:
            return;
        L12:
            r5 = false;
            goto L13
        L15:
            r4 = null;
            goto L16
        }
    }

    public static final class c implements com.yy.appbase.unifyconfig.e<o8> {
        final /* synthetic */ Semaphore a;
        final /* synthetic */ Ref$ObjectRef<String> b;

        c(Semaphore r1, Ref$ObjectRef<String> r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void a(@Nullable o8 r4) {
            m.l("PkGameToolsService", "onUpdateConfig data:" + r4, new Object[0]);
            UnifyConfig.INSTANCE.unregisterListener(BssCode.PK_GAME_TOOLS, this);
            this.a.release();
            Ref$ObjectRef<String> r0 = this.b;
            if (r4 == null) goto L6;
            String r5 = r4.a();
            T r6 = r5;
            if (r5 == null) goto L6;
        L7:
            r0.element = r6;
            return;
        L6:
            r6 = "{}";
            goto L7
        }

        @Override // com.yy.appbase.unifyconfig.e
        public /* bridge */ /* synthetic */ void le(com.yy.appbase.unifyconfig.config.a r1) {
            a((o8) r1);
        }
    }

    public static final class d implements com.yy.hiyo.proto.callback.f<GameMallNotify> {
        final /* synthetic */ PkGameToolsService a;

        d(PkGameToolsService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull GameMallNotify r2) {
            Intrinsics.checkNotNullParameter(r2, "notify");
            PkGameToolsService.d(this.a, r2);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.ymicro.srv.gamemall";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((GameMallNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ PkGameToolsService a;
        final /* synthetic */ Function1 b;

        public e(PkGameToolsService r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            net.ihago.ymicro.srv.gamemall.a r0 = PkGameToolsService.c(this.a);
            GetGamePropsConfReq r1 = new GetGamePropsConfReq.Builder().build();
            Intrinsics.checkNotNullExpressionValue(r1, "Builder().build()");
            GetGamePropsConfRes r2 = (GetGamePropsConfRes) r0.b(r1).e().getRes();
            if (r2 == null) goto L20;
            this.a.l().setResultBarDuration(r2.result_msg_show_duration.longValue() * 1000);
            PkGameTools r3 = this.a.l();
            List<Long> r4 = r2.props_show_order;
            Intrinsics.checkNotNullExpressionValue(r4, "config.props_show_order");
            ArrayList r5 = new ArrayList(r.w(r4, 10));
            Iterator<T> r6 = r4.iterator();
        L7:
            if (r6.hasNext() == false) goto L9;
            r5.add(String.valueOf((Long) r6.next()));
            goto L7
        L9:
            r3.setResultIdOrder(r5);
            PkGameTools r7 = this.a.l();
            Long r8 = r2.splash_ink_id;
            Intrinsics.checkNotNullExpressionValue(r8, "config.splash_ink_id");
            r7.setSplashInkId(r8.longValue());
            PkGameTools r9 = this.a.l();
            List<GameProp> r10 = r2.props;
            if (r10 != null) goto L12;
            r10 = r.m();
        L12:
            ArrayList r11 = new ArrayList(r.w(r10, 10));
            Iterator<T> r12 = r10.iterator();
        L14:
            if (r12.hasNext() == false) goto L16;
            GameProp r13 = (GameProp) r12.next();
            Intrinsics.checkNotNullExpressionValue(r13, "it");
            r11.add(com.yy.game.gamemodule.pkgame.tools.d.b(r13));
            goto L14
        L16:
            r9.setTools(r11);
            ToolsBoss r14 = PkGameToolsService.b(this.a);
            this.a.l().setBoss(r14);
            u.X(new f(this.b, this.a), 0);
            return;
        }
    }

    @SourceDebugExtension
    public static final class f implements Runnable {
        final /* synthetic */ Function1 a;
        final /* synthetic */ PkGameToolsService b;

        public f(Function1 r1, PkGameToolsService r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke(this.b.l());
        }
    }

    public PkGameToolsService() {
        this.a = new LinkedHashMap();
        this.b = new com.yy.game.gamemodule.pkgame.tools.e("", "", 0, 0);
        this.c = new PkGameTools(new com.yy.game.gamemodule.pkgame.tools.e("", "", 0, 0));
        p0.a r0 = p0.a;
        Object r1 = net.ihago.ymicro.srv.gamemall.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        this.d = (net.ihago.ymicro.srv.gamemall.a) ((l) r1);
        this.f = new d(this);
    }

    public static final /* synthetic */ ToolsBoss b(PkGameToolsService r0) {
        return r0.i();
    }

    public static final /* synthetic */ net.ihago.ymicro.srv.gamemall.a c(PkGameToolsService r0) {
        return r0.d;
    }

    public static final /* synthetic */ void d(PkGameToolsService r0, GameMallNotify r1) {
        r0.n(r1);
    }

    public static final /* synthetic */ void e(PkGameToolsService r0) {
        r0.s();
    }

    public static final /* synthetic */ void f(PkGameToolsService r0) {
        r0.t();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @WorkerThread
    private final ToolsBoss i() {
        Semaphore r0 = new Semaphore(1);
        r0.acquire();
        Ref$ObjectRef r1 = new Ref$ObjectRef();
        r1.element = "{}";
        UnifyConfig.INSTANCE.getConfigData(BssCode.PK_GAME_TOOLS, new c(r0, r1));
        r0.tryAcquire(10, TimeUnit.SECONDS);
        r0.release();
        m.l("PkGameToolsService", "bossConfigSync json:" + ((String) r1.element), new Object[0]);
        ToolsBoss r2 = (ToolsBoss) com.yy.base.utils.json.a.b((String) r1.element, ToolsBoss.class);
        if (r2 == null) goto L5;
        return r2;
    L5:
        return new ToolsBoss(null, null, false, false, 15, null);
    }

    private final void n(GameMallNotify r12) {
        Integer r0 = r12.uri;
        Intrinsics.checkNotNullExpressionValue(r0, "notify.uri");
        NotifyUri r1 = NotifyUri.fromValue(r0.intValue());
        m.l("PkGameToolsService", "handleNotify uri:" + r1 + ", " + r12.uri + ", notify:" + r12, new Object[0]);
        if (r1 != null) goto L5;
        int r2 = -1;
    L7:
        if (r2 != 1) goto L40;
        Long r3 = r12.send_prop.from_uid;
        long r5 = l().getPkInfo().c();
        if (r3 != null) goto L12;
        return;
    L12:
        if (r3.longValue() != r5) goto L48;
        StringBuilder r4 = new StringBuilder();
        r4.append("handleNotify receive tool notify:");
        SendPropNotify r6 = r12.send_prop;
        Intrinsics.checkNotNullExpressionValue(r6, "notify.send_prop");
        r4.append(com.yy.game.gamemodule.pkgame.tools.d.a(r6));
        m.l("PkGameToolsService", r4.toString(), new Object[0]);
        List<com.yy.game.gamemodule.pkgame.tools.f> r7 = l().getTools();
        ArrayList r8 = new ArrayList();
        Iterator<T> r9 = r7.iterator();
    L15:
        if (r9.hasNext() == false) goto L17;
        r.A(r8, ((com.yy.game.gamemodule.pkgame.tools.f) r9.next()).c());
        goto L15
    L17:
        Iterator r10 = r8.iterator();
    L19:
        if (r10.hasNext() == false) goto L34;
        Object r11 = r10.next();
        g r13 = (g) r11;
        long r14 = r13.c();
        Long r15 = r12.send_prop.commodity_id;
        if (r15 != null) goto L24;
    L31:
        boolean r16 = false;
    L32:
        if (r16 == false) goto L19;
    L35:
        g r17 = (g) r11;
        if (r17 != null) goto L39;
        m.d("PkGameToolsService", "handleNotify receive tool, not found item", new Object[0]);
        return;
    L39:
        p(r17);
        return;
    L24:
        if (r14 != r15.longValue()) goto L31;
        int r18 = r13.d();
        Integer r19 = r12.send_prop.commodity_type;
        if (r19 == null) goto L31;
        if (r18 != r19.intValue()) goto L31;
        r16 = true;
        goto L32
    L34:
        r11 = null;
        goto L35
    L48:
        return;
    L40:
        m.d("PkGameToolsService", "handleNotify unknown notify:" + r12, new Object[0]);
        return;
    L5:
        r2 = a.a[r1.ordinal()];
        goto L7
    }

    private final void q(g r14, long r15, long r17) {
        m.l("PkGameToolsService", "onReceiveTool item:" + r14 + ", fromUid:" + r15 + ", toUid:" + r17, new Object[0]);
        l().setOnReceiveItemEvent(new com.yy.game.gamemodule.pkgame.tools.a(r15, r17, r14, 0, 8, null));
    }

    private final void s() {
        m.l("PkGameToolsService", "openRechargeCrystal", new Object[0]);
        Message r1 = Message.obtain();
        Bundle r2 = new Bundle();
        r2.putInt("fromType", 2005);
        r2.putBoolean("onlyNativeRecharge", false);
        r2.putBoolean("crystal_tab", true);
        r2.putString("gameId", l().getPkInfo().a());
        r1.setData(r2);
        r1.what = com.yy.appbase.a.a;
        v.r().v(r1);
    }

    private final void t() {
        m.l("PkGameToolsService", "openRechargeGameCurrency", new Object[0]);
        String r0 = UriProvider.d0();
        ((i0) ServiceManagerProxy.getService(i0.class)).nO(r0);
    }

    private final void u(final g r17, final long r18, final long r20, final Function0<Unit> r22) {
        m.l("PkGameToolsService", "useGameProp item:" + r17 + ", fromUid:" + r18 + ", toUid:" + r20, new Object[0]);
        r17.m(System.currentTimeMillis());
        net.ihago.ymicro.srv.gamemall.a r0 = this.d;
        UseGamePropReq r2 = new UseGamePropReq.Builder().room_id(l().getPkInfo().d()).commodity_type(Integer.valueOf(r17.d())).commodity_id(Long.valueOf(r17.c())).gid(l().getPkInfo().a()).to_uid(Long.valueOf(r20)).build();
        Intrinsics.checkNotNullExpressionValue(r2, "Builder()\n              …   .to_uid(toUid).build()");
        j0.a.a(r0.c(r2), false, com.yy.hiyo.proto.d.b.a, 0, 5, null).a().a(new PkGameToolsService$useGameProp$1(r17, this, r18, r20, r22)).a(new PkGameToolsService$useGameProp$2(this));
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return l();
    }

    @Override // com.yy.game.gamemodule.pkgame.tools.c
    public void Zx() {
        m.l("PkGameToolsService", "onShowEntry", new Object[0]);
        com.yy.hiyo.proto.r.o().S(this.f);
        com.yy.hiyo.proto.r.o().B(this.f);
        h();
    }

    @Override // com.yy.game.gamemodule.pkgame.tools.c
    public void ch(@NotNull String r10, @NotNull String r11, long r12, long r14) {
        Intrinsics.checkNotNullParameter(r10, "gid");
        Intrinsics.checkNotNullParameter(r11, "pkId");
        m.l("PkGameToolsService", "updatePk gid:" + r10 + ", pkId:" + r11 + ", myUid:" + r12 + ", otherUid:" + r14, new Object[0]);
        this.b = new com.yy.game.gamemodule.pkgame.tools.e(r10, r11, r12, r14);
    }

    public void h() {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new b(this), 10000, r0.a());
    }

    @NotNull
    public PkGameTools l() {
        Map<String, PkGameTools> r0 = this.a;
        String r1 = this.b.d();
        PkGameTools r2 = r0.get(r1);
        if (r2 != null) goto L6;
        r2 = new PkGameTools(this.b);
        r0.put(r1, r2);
    L6:
        return r2;
    }

    @Override // com.yy.game.gamemodule.pkgame.tools.c
    public void n4() {
        m.l("PkGameToolsService", "onPkFinish", new Object[0]);
        com.yy.hiyo.proto.r.o().S(this.f);
    }

    public void p(@NotNull g r8) {
        Intrinsics.checkNotNullParameter(r8, "item");
        q(r8, this.b.c(), this.b.b());
    }

    @Override // com.yy.game.gamemodule.pkgame.tools.c
    public void sE(@NotNull Function1<? super PkGameTools, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "next");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new e(this, r5), 0, r0.a());
    }

    @Override // com.yy.game.gamemodule.pkgame.tools.c
    public void w9(@NotNull g r9, @NotNull Function0<Unit> r10) {
        Intrinsics.checkNotNullParameter(r9, "item");
        Intrinsics.checkNotNullParameter(r10, "onSuccess");
        u(r9, this.b.b(), this.b.c(), r10);
    }
}
