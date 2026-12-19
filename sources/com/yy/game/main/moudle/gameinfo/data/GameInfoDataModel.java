package com.yy.game.main.moudle.gameinfo.data;

import androidx.annotation.WorkerThread;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.architecture.Status;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.base.helper.ModifyJsGameHelper;
import com.yy.hiyo.game.service.IGameService;
import com.yy.hiyo.game.service.bean.m;
import com.yy.hiyo.game.service.i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.rec.srv.home.GameItemStatic;
import net.ihago.rec.srv.home.GetGameStaticsRes;
import net.ihago.rec.srv.home.ItemGame;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameInfoDataModel {

    @NotNull
    private static final a j = null;

    @NotNull
    private final i a;
    private volatile boolean b;
    private volatile boolean c;
    private volatile boolean d;

    @NotNull
    private final GameRemoteSource e;

    @NotNull
    private final GameLocalSource f;

    @NotNull
    private m g;

    @Nullable
    private Map<Long, ItemGame> h;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Map<Long, GameItemStatic>> i;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Status.values().length];
            r0[Status.SUCCESS.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ GameInfoDataModel a;
        final /* synthetic */ GetGameStaticsRes b;
        final /* synthetic */ boolean c;

        public c(GameInfoDataModel r1, GetGameStaticsRes r2, boolean r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public final void run() {
            GetGameStaticsRes r0 = GameInfoDataModel.d(this.a).f();
            List<GameItemStatic> r1 = this.b.GStatics;
            Intrinsics.checkNotNullExpressionValue(r1, "message.GStatics");
            ArrayList r3 = new ArrayList(r.w(r1, 10));
            Iterator<T> r2 = r1.iterator();
        L4:
            if (r2.hasNext() == false) goto L6;
            r3.add(((GameItemStatic) r2.next()).ID);
            goto L4
        L6:
            List<GameItemStatic> r4 = r0.GStatics;
            Intrinsics.checkNotNullExpressionValue(r4, "cache.GStatics");
            ArrayList r5 = new ArrayList();
            Iterator<T> r6 = r4.iterator();
        L8:
            if (r6.hasNext() == false) goto L12;
            Object r7 = r6.next();
            if ((true ^ r3.contains(((GameItemStatic) r7).ID)) == false) goto L8;
            r5.add(r7);
            goto L8
        L12:
            List<GameItemStatic> r8 = this.b.GStatics;
            Intrinsics.checkNotNullExpressionValue(r8, "message.GStatics");
            List r9 = r.A0(r5, r8);
            ArrayList r10 = new ArrayList();
            Iterator r11 = r9.iterator();
        L14:
            if (r11.hasNext() == false) goto L24;
            Object r12 = r11.next();
            Long r13 = ((GameItemStatic) r12).Ver;
            if (r13 != null) goto L19;
        L20:
            boolean r14 = true;
        L22:
            if (r14 == false) goto L14;
            r10.add(r12);
            goto L14
        L19:
            if (r13.longValue() != (-1)) goto L20;
            r14 = false;
            goto L22
        L24:
            GetGameStaticsRes r15 = this.b.newBuilder().GVer(this.b.GVer).GameLang(this.b.GameLang).GameGroup(this.b.GameGroup).GStatics(r10).build();
            if (this.c == false) goto L27;
            GameLocalSource r16 = GameInfoDataModel.d(this.a);
            Intrinsics.checkNotNullExpressionValue(r15, "result");
            r16.g(r15);
        L27:
            GameInfoDataModel r17 = this.a;
            Intrinsics.checkNotNullExpressionValue(r15, "result");
            GameInfoDataModel.f(r17, GameInfoDataModel.g(r17, r15));
            GameInfoDataModel.e(this.a, this.b);
        }
    }

    @SourceDebugExtension
    public static final class d<T> implements com.yy.base.callback.a {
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

        public d(Function1 r1) {
            this.a = r1;
        }

        public final void a(c0 r4) {
            r4.d(IGameService.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    static {
        j = new a(null);
    }

    public GameInfoDataModel(@NotNull i r3) {
        Intrinsics.checkNotNullParameter(r3, "mGameInfoService");
        this.a = r3;
        GameRemoteSource r4 = new GameRemoteSource();
        this.e = r4;
        this.f = new GameLocalSource();
        this.g = m.e.a();
        this.i = new com.yy.appbase.safelivedata.a();
        r4.c(com.yy.hiyo.mvp.base.c.b.a(), new com.yy.game.main.moudle.gameinfo.data.b(this));
    }

    public static /* synthetic */ void a(GameInfoDataModel r0) {
        n(r0);
    }

    public static /* synthetic */ void b(GameInfoDataModel r0, com.yy.architecture.b r1) {
        c(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void c(GameInfoDataModel r5, com.yy.architecture.b r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        StringBuilder r0 = new StringBuilder();
        r0.append("fetchGameStatics response, GVer ");
        Integer r1 = null;
        if (r6 == null) goto L7;
        GetGameStaticsRes r2 = (GetGameStaticsRes) r6.b;
        if (r2 == null) goto L7;
        Long r3 = r2.GVer;
    L8:
        r0.append(r3);
        r0.append(", size: ");
        if (r6 == null) goto L15;
        GetGameStaticsRes r4 = (GetGameStaticsRes) r6.b;
        if (r4 == null) goto L15;
        List<GameItemStatic> r7 = r4.GStatics;
        if (r7 == null) goto L15;
        Integer r8 = Integer.valueOf(r7.size());
    L16:
        r0.append(r8);
        boolean r9 = false;
        com.yy.base.logger.m.l("GameInfoDataModel", r0.toString(), new Object[0]);
        if (r6 == null) goto L19;
        Status r10 = r6.a;
    L20:
        if (r10 != null) goto L22;
        int r11 = -1;
    L24:
        if (r11 != 1) goto L34;
        r5.b = true;
        r5.c = false;
        T r12 = r6.b;
        Intrinsics.f(r12, "null cannot be cast to non-null type net.ihago.rec.srv.home.GetGameStaticsRes");
        GetGameStaticsRes r13 = (GetGameStaticsRes) r12;
        GetGameStaticsRes r14 = (GetGameStaticsRes) r6.b;
        if (r14 == null) goto L31;
        List<GameItemStatic> r15 = r14.GStatics;
        if (r15 == null) goto L31;
        r1 = Integer.valueOf(r15.size());
    L31:
        if (CommonExtensionsKt.o(r1) <= 0) goto L33;
        r9 = true;
    L33:
        r5.k(r13, r9);
        return;
    L34:
        r5.b = false;
        r5.c = false;
        r5.d = false;
        return;
    L22:
        r11 = b.a[r10.ordinal()];
        goto L24
    L19:
        r10 = null;
    L15:
        r8 = null;
    L7:
        r3 = null;
        goto L8
    }

    public static final /* synthetic */ GameLocalSource d(GameInfoDataModel r0) {
        return r0.f;
    }

    public static final /* synthetic */ void e(GameInfoDataModel r0, GetGameStaticsRes r1) {
        r0.l(r1);
    }

    public static final /* synthetic */ void f(GameInfoDataModel r0, m r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ m g(GameInfoDataModel r0, GetGameStaticsRes r1) {
        return r0.p(r1);
    }

    @WorkerThread
    private final void k(GetGameStaticsRes r10, boolean r11) {
        if (u.O() == false) goto L5;
        u.S(new c(this, r10, r11));
        return;
    L5:
        GetGameStaticsRes r0 = d(this).f();
        List<GameItemStatic> r1 = r10.GStatics;
        Intrinsics.checkNotNullExpressionValue(r1, "message.GStatics");
        ArrayList r3 = new ArrayList(r.w(r1, 10));
        Iterator<T> r2 = r1.iterator();
    L7:
        if (r2.hasNext() == false) goto L9;
        r3.add(((GameItemStatic) r2.next()).ID);
        goto L7
    L9:
        List<GameItemStatic> r4 = r0.GStatics;
        Intrinsics.checkNotNullExpressionValue(r4, "cache.GStatics");
        ArrayList r5 = new ArrayList();
        Iterator<T> r6 = r4.iterator();
    L11:
        if (r6.hasNext() == false) goto L15;
        Object r7 = r6.next();
        if ((true ^ r3.contains(((GameItemStatic) r7).ID)) == false) goto L11;
        r5.add(r7);
        goto L11
    L15:
        List<GameItemStatic> r8 = r10.GStatics;
        Intrinsics.checkNotNullExpressionValue(r8, "message.GStatics");
        List r9 = r.A0(r5, r8);
        ArrayList r12 = new ArrayList();
        Iterator r13 = r9.iterator();
    L17:
        if (r13.hasNext() == false) goto L27;
        Object r14 = r13.next();
        Long r15 = ((GameItemStatic) r14).Ver;
        if (r15 != null) goto L22;
    L23:
        boolean r16 = true;
    L25:
        if (r16 == false) goto L17;
        r12.add(r14);
        goto L17
    L22:
        if (r15.longValue() != (-1)) goto L23;
        r16 = false;
        goto L25
    L27:
        GetGameStaticsRes r17 = r10.newBuilder().GVer(r10.GVer).GameLang(r10.GameLang).GameGroup(r10.GameGroup).GStatics(r12).build();
        if (r11 == false) goto L30;
        GameLocalSource r18 = d(this);
        Intrinsics.checkNotNullExpressionValue(r17, "result");
        r18.g(r17);
    L30:
        Intrinsics.checkNotNullExpressionValue(r17, "result");
        f(this, g(this, r17));
        e(this, r10);
    }

    private final void l(GetGameStaticsRes r13) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        ModifyJsGameHelper.Companion r2 = ModifyJsGameHelper.Companion;
        List<GameItemStatic> r14 = r13.GStatics;
        Intrinsics.checkNotNullExpressionValue(r14, "gameStaticsRes.GStatics");
        ArrayList r3 = new ArrayList();
        Iterator<T> r15 = r14.iterator();
    L3:
        boolean r5 = true;
        if (r15.hasNext() == false) goto L14;
        Object r4 = r15.next();
        Long r7 = ((GameItemStatic) r4).Ver;
        if (r7 != null) goto L9;
    L12:
        if (r5 == false) goto L3;
        r3.add(r4);
        goto L3
    L9:
        if (r7.longValue() != (-1)) goto L12;
        r5 = false;
        goto L12
    L14:
        List r16 = r2.modifyJsGame(r.X0(r3), GameInfoDataModel$parseAndUpdateGameInfoServiceData$filterList$2.INSTANCE);
        Iterator r6 = r16.iterator();
    L16:
        if (r6.hasNext() == false) goto L23;
        GameItemStatic r8 = (GameItemStatic) r6.next();
        if (r8 == null) goto L16;
        if (r1.contains(r8.GID) == true) goto L16;
        String r9 = r8.GID;
        Intrinsics.checkNotNullExpressionValue(r9, "gameStatic.GID");
        r1.add(r9);
        r0.add(com.yy.game.main.moudle.gameinfo.data.d.a.c(r8, this.h));
        goto L16
    L23:
        StringBuilder r10 = new StringBuilder();
        r10.append("parse complete ");
        r10.append(r16.size());
        r10.append(", itemGameMap=");
        Map<Long, ItemGame> r11 = this.h;
        if (r11 != null) goto L26;
    L29:
        r10.append(r5);
        com.yy.base.logger.m.l("GameInfoDataModel", r10.toString(), new Object[0]);
        q(r0);
        com.yy.appbase.safelivedata.a<Map<Long, GameItemStatic>> r12 = this.i;
        ArrayList r17 = new ArrayList(r.w(r16, 10));
        Iterator r18 = r16.iterator();
    L31:
        if (r18.hasNext() == false) goto L33;
        GameItemStatic r19 = (GameItemStatic) r18.next();
        r17.add(o.a(r19.ID, r19));
        goto L31
    L33:
        r12.n(j0.t(r17));
        return;
    L26:
        if (r11.isEmpty() == true) goto L29;
        r5 = false;
        goto L29
    }

    private static final void n(GameInfoDataModel r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        long r0 = System.currentTimeMillis();
        GetGameStaticsRes r2 = r6.f.f();
        com.yy.base.logger.m.l("GameInfoDataModel", "preload ReadData duration=" + (System.currentTimeMillis() - r0) + " ms", new Object[0]);
        r6.g = r6.p(r2);
        r6.l(r2);
        r6.i(true);
    }

    private final m p(GetGameStaticsRes r9) {
        Long r0 = r9.GVer;
        Intrinsics.checkNotNullExpressionValue(r0, "from.GVer");
        long r3 = r0.longValue();
        int r5 = CommonExtensionsKt.o(r9.GameGroup);
        String r1 = r9.GameLang;
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        String r6 = r1;
        List<GameItemStatic> r10 = r9.GStatics;
        if (r10 != null) goto L8;
        r10 = r.m();
    L8:
        ArrayList r2 = new ArrayList(r.w(r10, 10));
        Iterator<T> r11 = r10.iterator();
    L10:
        if (r11.hasNext() == false) goto L13;
        GameItemStatic r4 = (GameItemStatic) r11.next();
        r2.add(o.a(r4.ID, r4.Ver));
        goto L10
    L13:
        return new m(r3, r5, r6, j0.t(r2));
    }

    private final void q(List<? extends GameInfo> r3) {
        this.a.updateHomeGameInfo(r3, true);
    }

    public final void h() {
        this.f.c();
    }

    public final void i(boolean r5) {
        com.yy.base.logger.m.l("GameInfoDataModel", "fetchHomeGameStatics mIsRequested " + this.b + ", isRequesting " + this.c + ", force " + r5, new Object[0]);
        if (r5 == false) goto L5;
    L9:
        this.c = true;
        m r6 = o();
        com.yy.base.logger.m.l("GameInfoDataModel", "fetchGameStatics " + r6, new Object[0]);
        this.e.b(r6);
        return;
    L5:
        if (this.b == false) goto L7;
        return;
    L7:
        if (this.c == false) goto L9;
    }

    @NotNull
    public final com.yy.appbase.safelivedata.a<Map<Long, GameItemStatic>> j() {
        return this.i;
    }

    public final void m() {
        com.yy.base.logger.m.l("GameInfoDataModel", "preload " + this.d, new Object[0]);
        if (this.d == false) goto L5;
        return;
    L5:
        this.d = true;
        u.s(new com.yy.game.main.moudle.gameinfo.data.c(this), 0, u.a);
        ServiceManagerProxy.b(new d(GameInfoDataModel$preload$2.INSTANCE));
    }

    @WorkerThread
    @NotNull
    public final m o() {
        if (Intrinsics.c(this.g, m.e.a()) == true) goto L6;
        com.yy.base.logger.m.l("GameInfoDataModel", "readGameParam empty", new Object[0]);
        return this.g;
    L6:
        com.yy.base.logger.m.l("GameInfoDataModel", "readGameParam read from local", new Object[0]);
        m r0 = p(this.f.f());
        this.g = r0;
        return r0;
    }

    public final boolean r(@NotNull Map<Long, ItemGame> r2) {
        Intrinsics.checkNotNullParameter(r2, "itemGameMap");
        if ((!r2.isEmpty()) == false) goto L6;
        this.h = r2;
    L6:
        return !r2.isEmpty();
    }
}
