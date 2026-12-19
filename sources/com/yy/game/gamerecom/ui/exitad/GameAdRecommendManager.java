package com.yy.game.gamerecom.ui.exitad;

import android.content.Context;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.AdData;
import com.yy.appbase.unifyconfig.config.f4;
import com.yy.base.logger.m;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.framework.download.version.GameVersion;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.rec.srv.home.GetGameExitPopReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class GameAdRecommendManager {

    @NotNull
    public static final a f = null;
    private final long a;

    @NotNull
    private final CopyOnWriteArrayList<com.yy.game.gamerecom.bean.c> b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;
    private long e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public GameAdRecommendManager() {
        this.a = TimeUnit.DAYS.toMillis(3);
        this.b = new CopyOnWriteArrayList();
        this.c = k.b(GameAdRecommendManager$cpListPage$2.INSTANCE);
        this.d = k.b(GameAdRecommendManager$rpcService$2.INSTANCE);
        this.e = 6;
    }

    public static final /* synthetic */ r.d a(GameAdRecommendManager r0) {
        return r0.e();
    }

    public static final /* synthetic */ void b(GameAdRecommendManager r0, r.d r1, Page r2) {
        r0.i(r1, r2);
    }

    public static final /* synthetic */ void c(GameAdRecommendManager r0, Function1 r1) {
        r0.l(r1);
    }

    private final List<String> d() {
        List<com.yy.hiyo.game.framework.download.version.g> r0 = GameVersion.a.B();
        ArrayList r1 = new ArrayList();
        long r2 = System.currentTimeMillis();
        Iterator<T> r3 = r0.iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        com.yy.hiyo.game.framework.download.version.g r4 = (com.yy.hiyo.game.framework.download.version.g) r3.next();
        if (((com.yy.hiyo.game.service.i) ServiceManagerProxy.getService(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r4.e()) == null) goto L4;
        if ((r2 - r4.h()) <= this.a) goto L4;
        r1.add(r4.e());
        goto L4
    L10:
        return r1;
    }

    private final r.d e() {
        return (r.d) this.c.getValue();
    }

    private final net.ihago.rec.srv.home.a g() {
        return (net.ihago.rec.srv.home.a) this.d.getValue();
    }

    private final void i(r.d r5, Page r6) {
        if (r6 != null) goto L4;
        long r0 = 0;
        r5.a = 0;
        r5.b = 0;
        r5.c = this.e;
    L5:
        r5.d = r0;
        return;
    L4:
        Long r1 = r6.snap;
        Intrinsics.checkNotNullExpressionValue(r1, "serverPage.snap");
        r5.a = r1.longValue();
        Long r2 = r6.offset;
        Intrinsics.checkNotNullExpressionValue(r2, "serverPage.offset");
        r5.b = r2.longValue();
        Long r3 = r6.limit;
        Intrinsics.checkNotNullExpressionValue(r3, "serverPage.limit");
        r5.c = r3.longValue();
        Long r7 = r6.total;
        Intrinsics.checkNotNullExpressionValue(r7, "serverPage.total");
        r0 = r7.longValue();
        goto L5
    }

    private final void k(String r4, List<String> r5, final Function1<? super List<com.yy.game.gamerecom.bean.c>, Unit> r6) {
        e().c = this.e;
        m.l("GameAdRecommendManager", "reqRecommendGame gid= " + r4 + ", gameList=" + r5 + " limit =" + e().c, new Object[0]);
        g().a(new GetGameExitPopReq(r4, r5, r.z(e()))).a().a(new GameAdRecommendManager$reqRecommendGame$1(this, r6)).a(new GameAdRecommendManager$reqRecommendGame$2(this, r6));
    }

    private final void l(Function1<? super List<com.yy.game.gamerecom.bean.c>, Unit> r2) {
        if (r2 == null) goto L5;
        r2.invoke(this.b);
        return;
    }

    @NotNull
    public final CopyOnWriteArrayList<com.yy.game.gamerecom.bean.c> f() {
        return this.b;
    }

    public final void h(@NotNull String r2, @Nullable Function1<? super List<com.yy.game.gamerecom.bean.c>, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        k(r2, d(), r3);
    }

    public final void j(@Nullable com.yy.hiyo.game.service.bean.j r7, @Nullable Context r8, @Nullable Function1<? super List<com.yy.game.gamerecom.bean.c>, Unit> r9) {
        Boolean r0 = null;
        if (r7 == null) goto L5;
        GameInfo r10 = r7.getGameInfo();
    L6:
        boolean r2 = true;
        if (r10 == null) goto L26;
        if (r8 == null) goto L26;
        if (r8.getResources().getConfiguration().orientation != 2) goto L13;
        long r4 = 3;
    L14:
        this.e = r4;
        String r11 = r10.gid;
        Intrinsics.checkNotNullExpressionValue(r11, "gameInfo.gid");
        k(r11, d(), r9);
        f4.a r12 = f4.c;
        String r13 = r10.gid;
        Intrinsics.checkNotNullExpressionValue(r13, "gameInfo.gid");
        AdData r14 = r12.a(r13);
        Object[] r15 = new Object[1];
        if (r14 != null) goto L17;
        Object r16 = "";
    L18:
        r15[0] = r16;
        m.b("GameAdRecommendManager", "onPreloadGame showAd:%s ", r15);
        if (r14 != null) goto L21;
        return;
    L21:
        if (r14.getBannerId() <= 0) goto L40;
        com.yy.hiyo.wallet.base.h r17 = (com.yy.hiyo.wallet.base.h) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.h.class);
        if (r17 == null) goto L41;
        r17.YC(r14.getBannerId(), null);
        return;
    L41:
        return;
    L40:
        return;
    L17:
        r16 = r14;
        goto L18
    L13:
        r4 = 6;
    L26:
        StringBuilder r18 = new StringBuilder();
        r18.append("onPreloadGame return gameInfo == null: ");
        if (r10 != null) goto L29;
        boolean r5 = true;
    L30:
        r18.append(r5);
        r18.append(", context == null: ");
        if (r8 == null) goto L34;
        r2 = false;
    L34:
        r18.append(r2);
        r18.append(", isPkGame: ");
        if (r10 == null) goto L37;
        r0 = Boolean.valueOf(r10.isPkGame());
    L37:
        r18.append(r0);
        m.l("GameAdRecommendManager", r18.toString(), new Object[0]);
        return;
    L29:
        r5 = false;
        goto L30
    L5:
        r10 = null;
        goto L6
    }
}
