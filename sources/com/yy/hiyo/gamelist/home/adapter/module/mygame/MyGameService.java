package com.yy.hiyo.gamelist.home.adapter.module.mygame;

import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.game.service.recentplay.RecentPlayGameData;
import com.yy.hiyo.gamelist.base.service.mygame.MyGameModuleData;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.LazyThreadSafetyMode;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.rec.srv.home.CollectedGameOperEnum;
import net.ihago.rec.srv.home.GetCollectedGameReq;
import net.ihago.rec.srv.home.GetCollectedGameRes;
import net.ihago.rec.srv.home.UpdateCollectedGameReq;
import net.ihago.rec.srv.home.UpdateCollectedGameRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class MyGameService implements com.yy.hiyo.gamelist.base.service.mygame.a {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.base.event.kvo.helper.a a;

    @NotNull
    private final Set<String> b;

    @NotNull
    private final List<com.yy.hiyo.gamelist.base.service.mygame.b> c;

    @NotNull
    private final List<com.yy.hiyo.gamelist.base.service.mygame.b> d;

    @NotNull
    private final j f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b<T> implements com.yy.base.callback.a {
        final /* synthetic */ Function1 a;

        @SourceDebugExtension
        public static final class a<T> implements com.yy.base.callback.a {
            final /* synthetic */ Function1 a;

            public a(Function1 r1) {
                this.a = r1;
            }

            /* JADX WARN: Incorrect types in method signature: (TT;)V */
            public final void a(com.hgrouter.service.b r3) {
                Function1 r0 = this.a;
                Intrinsics.checkNotNullExpressionValue(r3, "it");
                r0.invoke(r3);
            }

            @Override // com.yy.base.callback.a
            public /* bridge */ /* synthetic */ void onResponse(Object r1) {
                a((com.hgrouter.service.b) r1);
            }
        }

        public b(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(com.yy.hiyo.game.service.recentplay.a.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public static final class c extends k<GetCollectedGameRes> {
        final /* synthetic */ MyGameService g;

        c(MyGameService r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetCollectedGameRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.l("MyGameService", "fetchFavouriteGames, code=" + r4 + ", reason=" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetCollectedGameRes) r1, r2, r4);
        }

        public void x(@NotNull GetCollectedGameRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            m.l("MyGameService", "fetchFavouriteGames, onResponse, code=" + r4 + ", msgTip=" + r6 + ", data size=" + r3.gids.size(), new Object[0]);
            if (r.u(r4) == false) goto L6;
            MyGameService r5 = this.g;
            List<String> r7 = r3.gids;
            Intrinsics.checkNotNullExpressionValue(r7, "res.gids");
            MyGameService.e(r5, r7);
            return;
        }
    }

    public static final class d extends k<UpdateCollectedGameRes> {
        final /* synthetic */ MyGameService g;
        final /* synthetic */ com.yy.hiyo.gamelist.base.listener.c h;

        d(MyGameService r1, com.yy.hiyo.gamelist.base.listener.c r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((UpdateCollectedGameRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.l("MyGameService", "updateCollectGame, code=" + r4 + ", reason=" + r3, new Object[0]);
            com.yy.hiyo.gamelist.base.listener.c r5 = this.h;
            if (r5 == null) goto L6;
            r5.onError();
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((UpdateCollectedGameRes) r1, r2, r4);
        }

        public void x(@NotNull UpdateCollectedGameRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            m.l("MyGameService", "updateCollectGame, onResponse, code=" + r4 + ", msgTip=" + r6 + ", data size=" + r3.resultGids.size(), new Object[0]);
            if (r.u(r4) == false) goto L7;
            MyGameService r5 = this.g;
            List<String> r7 = r3.resultGids;
            Intrinsics.checkNotNullExpressionValue(r7, "res.resultGids");
            MyGameService.e(r5, r7);
            com.yy.hiyo.gamelist.base.listener.c r8 = this.h;
            if (r8 == null) goto L11;
            r8.onSuccess();
            return;
        L11:
            return;
        L7:
            com.yy.hiyo.gamelist.base.listener.c r9 = this.h;
            if (r9 == null) goto L13;
            r9.onError();
            return;
        }
    }

    static {
        g = new a(null);
    }

    public MyGameService() {
        this.a = new com.yy.base.event.kvo.helper.a(this);
        this.b = new LinkedHashSet();
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.f = kotlin.k.a(LazyThreadSafetyMode.NONE, MyGameService$mData$2.INSTANCE);
        u.W(new com.yy.hiyo.gamelist.home.adapter.module.mygame.d(this));
    }

    public static /* synthetic */ void b(MyGameService r0) {
        c(r0);
    }

    private static final void c(final MyGameService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ServiceManagerProxy.b(new b(new MyGameService$1$1(r1)));
    }

    public static final /* synthetic */ com.yy.base.event.kvo.helper.a d(MyGameService r0) {
        return r0.a;
    }

    public static final /* synthetic */ void e(MyGameService r0, List r1) {
        r0.p(r1);
    }

    private final void f() {
        ArrayList r0 = new ArrayList();
        if ((!this.d.isEmpty()) == false) goto L12;
        r0.addAll(this.d);
        if ((!this.b.isEmpty()) == false) goto L12;
        Iterator r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L12;
        if (this.b.contains(((com.yy.hiyo.gamelist.base.service.mygame.b) r1.next()).a().gid) == false) goto L8;
        r1.remove();
    L12:
        ArrayList r2 = new ArrayList();
        r2.addAll(this.c);
        r2.addAll(r0);
        i().getMyGames().d(r2);
    }

    private final void h() {
        m.l("MyGameService", "fetchFavouriteGames", new Object[0]);
        GetCollectedGameReq r0 = new GetCollectedGameReq.Builder().build();
        r.o().H(r0, new c(this));
    }

    private final MyGameModuleData i() {
        return (MyGameModuleData) this.f.getValue();
    }

    private final com.yy.hiyo.gamelist.base.service.mygame.b l(GameInfo r2, boolean r3) {
        com.yy.hiyo.gamelist.base.service.mygame.b r0 = new com.yy.hiyo.gamelist.base.service.mygame.b(r2);
        r0.c(r3);
        return r0;
    }

    static /* synthetic */ com.yy.hiyo.gamelist.base.service.mygame.b n(MyGameService r0, GameInfo r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L6;
        r2 = false;
    L6:
        return r0.l(r1, r2);
    }

    private final void p(List<String> r4) {
        this.b.clear();
        this.c.clear();
        if ((!r4.isEmpty()) == false) goto L11;
        this.b.addAll(kotlin.collections.r.Y0(r4));
        Iterator<T> r5 = r4.iterator();
    L6:
        if (r5.hasNext() == false) goto L11;
        GameInfo r0 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid((String) r5.next());
        if (r0 == null) goto L6;
        Intrinsics.checkNotNullExpressionValue(r0, "ServiceManagerProxy.getS…        ?: return@forEach");
        this.c.add(l(r0, true));
    L11:
        f();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023771").p("function_id", "collect_games_show").p("num", String.valueOf(com.yy.base.utils.r.t(this.c))));
    }

    private final void q(List<com.yy.hiyo.game.service.recentplay.b> r6) {
        this.d.clear();
        Iterator<T> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L12;
        com.yy.hiyo.game.service.recentplay.b r0 = (com.yy.hiyo.game.service.recentplay.b) r7.next();
        if (r0.a().getGameMode() == 0) goto L4;
        if (GameInfo.isLocalGamePlugin(r0.a()) == true) goto L4;
        if (r0.a().is3DParty() == true) goto L4;
        this.d.add(n(this, r0.a(), false, 2, null));
        goto L4
    L12:
        f();
    }

    @Override // com.yy.hiyo.gamelist.base.service.mygame.a
    public void KL(boolean r5, @NotNull String r6, @Nullable com.yy.hiyo.gamelist.base.listener.c r7) {
        Intrinsics.checkNotNullParameter(r6, "gid");
        m.l("MyGameService", "updateCollectGame, isFavourite=" + r5 + ", gid=" + r6, new Object[0]);
        if (r5 == false) goto L5;
        CollectedGameOperEnum r8 = CollectedGameOperEnum.OPER_DEL;
    L6:
        r.o().H(new UpdateCollectedGameReq.Builder().gids(kotlin.collections.r.r(new String[]{r6})).oper(Integer.valueOf(r8.getValue())).build(), new d(this, r7));
        return;
    L5:
        r8 = CollectedGameOperEnum.OPER_ADD;
        goto L6
    }

    @Override // com.yy.hiyo.gamelist.base.service.mygame.a
    @NotNull
    public MyGameModuleData a() {
        return i();
    }

    @Override // com.yy.hiyo.gamelist.base.service.mygame.a
    public void iB() {
        h();
    }

    @Override // com.yy.hiyo.gamelist.base.service.mygame.a
    public boolean rJ(@Nullable String r2) {
        return kotlin.collections.r.Y(this.b, r2);
    }

    @KvoMethodAnnotation(name = "all_list", sourceClass = RecentPlayGameData.class)
    public final void recentPlayInfoChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        com.yy.base.event.kvo.list.a r3 = (com.yy.base.event.kvo.list.a) r2.o();
        if (r3 == null) goto L6;
        q(r3);
        return;
    }
}
