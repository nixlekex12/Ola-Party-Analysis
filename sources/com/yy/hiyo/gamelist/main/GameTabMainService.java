package com.yy.hiyo.gamelist.main;

import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.v;
import com.yy.hiyo.game.base.bean.GameDownloadInfo;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.bean.GameInfoSource;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.callback.u;
import com.yy.hiyo.gamelist.base.service.GameTabData;
import com.yy.hiyo.newhome.v5.IHomeTabModule;
import com.yy.hiyo.proto.i0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.rec.srv.home.GameTabInfo;
import net.ihago.rec.srv.home.GameTabSource;
import net.ihago.rec.srv.home.GetGameTabsReq;
import net.ihago.rec.srv.home.GetGameTabsRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameTabMainService implements com.yy.hiyo.gamelist.base.service.b {

    @NotNull
    private final j a;

    @NotNull
    private final f b;

    @NotNull
    private final GameTabData c;
    private final Set<String> d;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ List a;
        final /* synthetic */ GameTabMainService b;
        final /* synthetic */ GameDownloadInfo.DownloadType c;

        public a(List r1, GameTabMainService r2, GameDownloadInfo.DownloadType r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.isEmpty() == true) goto L18;
            List r0 = this.a;
            ArrayList r2 = new ArrayList();
            Iterator r1 = r0.iterator();
        L7:
            if (r1.hasNext() == false) goto L11;
            Object r3 = r1.next();
            if ((!GameTabMainService.b(this.b).contains((String) r3)) == false) goto L7;
            r2.add(r3);
            goto L7
        L11:
            m.l("HomeGameTab.GameTabMainService", "preloadGames " + this.a + ", toLoadGid " + r2 + ", preloadedGid " + GameTabMainService.b(this.b), new Object[0]);
            GameTabMainService.b(this.b).addAll(this.a);
            com.yy.hiyo.game.service.i r4 = (com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class);
            r4.addGameInfoListener(new b(r2, new LinkedHashMap(), r4, (IGameService) ServiceManagerProxy.getService(IGameService.class), this.c), true);
            return;
        }
    }

    @SourceDebugExtension
    static final class b implements u {
        final /* synthetic */ List<String> a;
        final /* synthetic */ Map<String, Boolean> b;
        final /* synthetic */ com.yy.hiyo.game.service.i c;
        final /* synthetic */ IGameService d;
        final /* synthetic */ GameDownloadInfo.DownloadType f;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ IGameService a;
            final /* synthetic */ GameInfo b;
            final /* synthetic */ GameDownloadInfo.DownloadType c;

            public a(IGameService r1, GameInfo r2, GameDownloadInfo.DownloadType r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Wf(this.b, this.c);
            }
        }

        b(List<String> r1, Map<String, Boolean> r2, com.yy.hiyo.game.service.i r3, IGameService r4, GameDownloadInfo.DownloadType r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // com.yy.hiyo.game.service.callback.u
        public final void j2(GameInfoSource r11, List<GameInfo> r12) {
            List<String> r13 = this.a;
            Map<String, Boolean> r14 = this.b;
            com.yy.hiyo.game.service.i r0 = this.c;
            IGameService r1 = this.d;
            GameDownloadInfo.DownloadType r2 = this.f;
            Iterator<T> r15 = r13.iterator();
            int r4 = 0;
        L4:
            if (r15.hasNext() == false) goto L17;
            Object r5 = r15.next();
            int r6 = r4 + 1;
            if (r4 >= 0) goto L8;
            r.v();
        L8:
            String r7 = (String) r5;
            Boolean r8 = r14.get(r7);
            Boolean r9 = Boolean.TRUE;
            if (Intrinsics.c(r8, r9) == true) goto L16;
            GameInfo r10 = r0.getGameInfoByGid(r7);
            if (r10 == null) goto L16;
            r14.put(r7, r9);
            if (r1.ry(r10) == true) goto L15;
            m.l("HomeGameTab.GameTabMainService", "preloadGames download " + r10.gid, new Object[0]);
            com.yy.weight.extensions.a.C2724a r16 = com.yy.weight.extensions.a.C2724a.b;
            com.yy.base.taskexecutor.u.T(new a(r1, r10, r2), ((long) r4) * 2000, r16.a());
            goto L16
        L15:
            m.l("HomeGameTab.GameTabMainService", "preloadGames downloaded " + r10.gid, new Object[0]);
        L16:
            r4 = r6;
            goto L4
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ Function1 a;

        public c(Function1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 r0 = this.a;
            if (r0 == null) goto L6;
            r0.invoke(Boolean.TRUE);
            return;
        }
    }

    @SourceDebugExtension
    public static final class d implements Runnable {
        final /* synthetic */ GameTabMainService a;
        final /* synthetic */ Function1 b;

        public d(GameTabMainService r1, Function1 r2) {
            this.a = r1;
            this.b = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            int r1 = 0;
            m.l("HomeGameTab.GameTabMainService", "requestTabs", new Object[0]);
            i0<RES> r2 = GameTabMainService.c(this.a).d(new GetGameTabsReq()).e();
            GetGameTabsRes r4 = (GetGameTabsRes) r2.getRes();
            if (r4 == null) goto L5;
            List<GameTabInfo> r5 = r4.infos;
        L6:
            if (r5 != null) goto L8;
            r5 = r.m();
        L8:
            ArrayList r6 = new ArrayList(r.w(r5, 10));
            Iterator<T> r7 = r5.iterator();
        L10:
            if (r7.hasNext() == false) goto L50;
            GameTabInfo r8 = (GameTabInfo) r7.next();
            long r9 = System.currentTimeMillis() / 1000;
            m.l("HomeGameTab.GameTabMainService", "requestTabs tab " + r8.tab_id + ", " + r8.tab_name + ", now " + r9 + ", new_flag_start_ts " + r8.new_flag_start_ts + ", new_flag_stop_ts " + r8.new_flag_stop_ts, new Object[r1]);
            String r14 = String.valueOf(r8.tab_id);
            String r12 = r8.tab_name;
            String r13 = "";
            if (r12 != null) goto L14;
            String r15 = "";
        L15:
            String r16 = r8.icon;
            if (r16 != null) goto L18;
            String r17 = "";
        L19:
            Integer r18 = r8.source;
            int r10 = GameTabSource.EGTS_ORIGINAL.getValue();
            if (r18 != null) goto L23;
        L29:
            int r3 = GameTabSource.EGTS_H5.getValue();
            if (r18 != null) goto L33;
        L42:
            com.yy.hiyo.gamelist.base.service.d r11 = com.yy.hiyo.gamelist.base.service.d.c.a;
        L28:
            com.yy.hiyo.gamelist.base.service.d r19 = r11;
            Long r20 = r8.new_flag_start_ts;
            Intrinsics.checkNotNullExpressionValue(r20, "it.new_flag_start_ts");
            if (r20.longValue() >= r9) goto L48;
            Long r21 = r8.new_flag_stop_ts;
            Intrinsics.checkNotNullExpressionValue(r21, "it.new_flag_stop_ts");
            if (r9 >= r21.longValue()) goto L48;
            boolean r110 = true;
        L49:
            r6.add(new com.yy.hiyo.gamelist.base.service.e(r14, r15, r17, r19, r110, 0, 32, null));
            r1 = 0;
        L48:
            r110 = false;
            goto L49
        L33:
            if (r18.intValue() != r3) goto L42;
            String r22 = r8.h5_url;
            if (r22 == null) goto L38;
            r13 = r22;
        L38:
            String r23 = com.yy.hiyo.gamelist.main.e.a(r13);
            List<String> r111 = r8.gids;
            if (r111 != null) goto L41;
            r111 = r.m();
        L41:
            r11 = new com.yy.hiyo.gamelist.base.service.d.b(r23, r111);
            goto L28
        L23:
            if (r18.intValue() != r10) goto L29;
            List<String> r24 = r8.gids;
            if (r24 != null) goto L27;
            r24 = r.m();
        L27:
            r11 = new com.yy.hiyo.gamelist.base.service.d.a(r24);
            goto L28
        L18:
            r17 = r16;
            goto L19
        L14:
            r15 = r12;
            goto L15
        L50:
            List r25 = new ArrayList();
            Iterator r26 = r6.iterator();
        L52:
            if (r26.hasNext() == false) goto L56;
            Object r27 = r26.next();
            if ((!(((com.yy.hiyo.gamelist.base.service.e) r27).a() instanceof com.yy.hiyo.gamelist.base.service.d.c)) == false) goto L52;
            r25.add(r27);
            goto L52
        L56:
            Iterator r28 = r25.iterator();
            int r29 = 0;
        L58:
            if (r28.hasNext() == false) goto L63;
            if ((((com.yy.hiyo.gamelist.base.service.e) r28.next()).a() instanceof com.yy.hiyo.gamelist.base.service.d.a) == true) goto L64;
            r29 = r29 + 1;
        L64:
            if (r29 != (-1)) goto L66;
            m.d("HomeGameTab.GameTabMainService", "requestTabs no hot tab, add default", new Object[0]);
            r25 = r.X0(r25);
            String r112 = x0.k(R.string.game_tab_title_hot);
            Intrinsics.checkNotNullExpressionValue(r112, "getString(R.string.game_tab_title_hot)");
            Object r30 = null;
            r25.add(0, new com.yy.hiyo.gamelist.base.service.e("0", r112, "", new com.yy.hiyo.gamelist.base.service.d.a(null, 1, null), false, 0, 48, null));
        L67:
            this.a.d().setTabs(r25);
            StringBuilder r31 = new StringBuilder();
            r31.append("requestTabs response result ");
            r31.append(r2);
            r31.append(", res.infos.size ");
            GetGameTabsRes r32 = (GetGameTabsRes) r2.getRes();
            if (r32 == null) goto L72;
            List<GameTabInfo> r33 = r32.infos;
            if (r33 == null) goto L72;
            r30 = Integer.valueOf(r33.size());
        L72:
            r31.append(r30);
            r31.append(", tabs.size ");
            r31.append(this.a.d().getTabs().size());
            r31.append(", tabs: ");
            r31.append(this.a.d().getTabs());
            m.l("HomeGameTab.GameTabMainService", r31.toString(), new Object[0]);
            com.yy.base.taskexecutor.u.X(new e(this.b), 0);
            return;
        L66:
            r30 = null;
            goto L67
        L63:
            r29 = -1;
            goto L64
        L5:
            r5 = null;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class e implements Runnable {
        final /* synthetic */ Function1 a;

        public e(Function1 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Function1 r0 = this.a;
            if (r0 == null) goto L6;
            r0.invoke(Boolean.TRUE);
            return;
        }
    }

    public GameTabMainService() {
        this.a = k.b(GameTabMainService$rpcService$2.INSTANCE);
        this.b = new f();
        this.c = new GameTabData();
        this.d = Collections.synchronizedSet(new LinkedHashSet());
    }

    public static final /* synthetic */ Set b(GameTabMainService r0) {
        return r0.d;
    }

    public static final /* synthetic */ net.ihago.rec.srv.home.a c(GameTabMainService r0) {
        return r0.e();
    }

    private final net.ihago.rec.srv.home.a e() {
        return (net.ihago.rec.srv.home.a) this.a.getValue();
    }

    @Override // com.yy.hiyo.gamelist.base.service.b
    public void CI(@NotNull List<String> r5, @NotNull GameDownloadInfo.DownloadType r6) {
        Intrinsics.checkNotNullParameter(r5, "gids");
        Intrinsics.checkNotNullParameter(r6, "downloadType");
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new a(r5, this, r6), 0, r0.a());
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return d();
    }

    @Override // com.yy.hiyo.gamelist.base.service.b
    public void QM(@Nullable Function1<? super Boolean, Unit> r5) {
        com.yy.weight.extensions.a.C2724a r0 = com.yy.weight.extensions.a.C2724a.b;
        com.yy.base.taskexecutor.u.T(new d(this, r5), 0, r0.a());
    }

    @Override // com.yy.hiyo.gamelist.base.service.b
    public void b0() {
        v.r().b(com.yy.appbase.a.F, 2);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "home_search_but_click").p("search_but_source", "1"));
    }

    @NotNull
    public GameTabData d() {
        return this.c;
    }

    @NotNull
    public f f() {
        return this.b;
    }

    @Override // com.yy.hiyo.gamelist.base.service.b
    public /* bridge */ /* synthetic */ IHomeTabModule k() {
        return f();
    }

    @Override // com.yy.hiyo.gamelist.base.service.b
    public void uA(@Nullable Function1<? super Boolean, Unit> r4) {
        m.l("HomeGameTab.GameTabMainService", "preloadTabs tabs.size " + d().getTabs().size(), new Object[0]);
        if (d().getTabs().isEmpty() == false) goto L5;
        QM(r4);
        return;
    L5:
        com.yy.base.taskexecutor.u.X(new c(r4), 0);
    }
}
