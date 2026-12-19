package com.yy.hiyo.gamelist.home.adapter.module.recommend;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.game.service.i;
import com.yy.hiyo.gamelist.home.adapter.item.gamecard.CommonGameCardItemData;
import com.yy.hiyo.gamelist.home.data.parse.e0;
import com.yy.hiyo.gamelist.home.data.t;
import com.yy.hiyo.proto.i0;
import com.yy.hiyo.proto.j0;
import com.yy.hiyo.proto.p0;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import kotlinx.coroutines.l;
import kotlinx.coroutines.m;
import net.ihago.rec.srv.home.Item;
import net.ihago.rec.srv.home.ListAlgoRecomGamesReq;
import net.ihago.rec.srv.home.ListAlgoRecomGamesRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class RecommendGameService implements com.yy.hiyo.gamelist.home.adapter.module.recommend.b {

    @NotNull
    private final e0 a;

    @NotNull
    private final RecommendGameData b;

    @NotNull
    private com.yy.hiyo.gamelist.home.adapter.module.recommend.a c;

    @NotNull
    private com.yy.hiyo.gamelist.home.adapter.module.recommend.a d;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ i0 a;
        final /* synthetic */ l b;
        final /* synthetic */ Map c;
        final /* synthetic */ RecommendGameService d;

        public a(i0 r1, l r2, Map r3, RecommendGameService r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ListAlgoRecomGamesRes r0 = (ListAlgoRecomGamesRes) this.a.getRes();
            if (r0 == null) goto L5;
            List<Item> r1 = r0.Items;
        L6:
            if (r1 != null) goto L8;
            r1 = r.m();
        L8:
            ArrayList r2 = new ArrayList(r.w(r1, 10));
            Iterator<T> r3 = r1.iterator();
        L10:
            if (r3.hasNext() == false) goto L22;
            Item r10 = (Item) r3.next();
            t r6 = (t) this.c.get(r10.Game.ID);
            if (r6 != null) goto L14;
            CommonGameCardItemData r4 = null;
        L21:
            r2.add(r4);
            goto L10
        L14:
            r4 = new CommonGameCardItemData(2);
            ListAlgoRecomGamesRes r5 = (ListAlgoRecomGamesRes) this.a.getRes();
            if (r5 == null) goto L17;
            String r7 = r5.token;
        L18:
            if (r7 != null) goto L20;
            r7 = "";
        L20:
            r4.recommendToken = r7;
            e0 r8 = RecommendGameService.b(this.d);
            Long r9 = r10.Game.ID;
            Intrinsics.checkNotNullExpressionValue(r9, "it.Game.ID");
            r8.E(r4, r6, r9.longValue(), r10.Game.Dynamic, r10);
            goto L21
        L17:
            r7 = null;
            goto L18
        L22:
            this.b.resumeWith(Result.m826constructorimpl(r.e0(r2)));
            return;
        L5:
            r1 = null;
            goto L6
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
            r4.d(i.class, new a(this.a));
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Object r1) {
            a((c0) r1);
        }
    }

    public RecommendGameService() {
        this.a = new e0();
        this.b = new RecommendGameData();
        this.c = new com.yy.hiyo.gamelist.home.adapter.module.recommend.a(null, null, null, 7, null);
        this.d = new com.yy.hiyo.gamelist.home.adapter.module.recommend.a(null, null, null, 7, null);
    }

    public static final /* synthetic */ e0 b(RecommendGameService r0) {
        return r0.a;
    }

    private final Object d(i0<ListAlgoRecomGamesRes> r6, Map<Long, t> r7, kotlin.coroutines.c<? super List<CommonGameCardItemData>> r8) {
        m r0 = new m(kotlin.coroutines.intrinsics.a.c(r8), 1);
        r0.B();
        com.yy.weight.extensions.a.C2724a r1 = com.yy.weight.extensions.a.C2724a.b;
        u.T(new a(r6, r0, r7, this), 0, r1.a());
        Object r9 = r0.v();
        if (r9 != kotlin.coroutines.intrinsics.a.d()) goto L5;
        kotlin.coroutines.jvm.internal.e.c(r8);
    L5:
        return r9;
    }

    private final Object e(kotlin.coroutines.c<? super Map<Long, t>> r4) {
        final kotlin.coroutines.f r0 = new kotlin.coroutines.f(kotlin.coroutines.intrinsics.a.c(r4));
        ServiceManagerProxy.b(new b(new RecommendGameService$waitGameList$2$1(r0)));
        Object r1 = r0.b();
        if (r1 != kotlin.coroutines.intrinsics.a.d()) goto L5;
        kotlin.coroutines.jvm.internal.e.c(r4);
    L5:
        return r1;
    }

    @Override // com.yy.appbase.service.x
    public /* bridge */ /* synthetic */ com.yy.base.event.kvo.e M() {
        return c();
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.recommend.b
    @Nullable
    public Object MF(@NotNull Page r21, @NotNull kotlin.coroutines.c<? super Pair<Page, ? extends List<CommonGameCardItemData>>> r22) {
        Page r1 = r21;
        if ((r22 instanceof RecommendGameService$requestGames$1) == false) goto L7;
        RecommendGameService$requestGames$1 r3 = (RecommendGameService$requestGames$1) r22;
        int r4 = r3.label;
        if ((r4 & Integer.MIN_VALUE) == 0) goto L7;
        r3.label = r4 - Integer.MIN_VALUE;
    L8:
        Object r2 = r3.result;
        Object r5 = kotlin.coroutines.intrinsics.a.d();
        int r6 = r3.label;
        Page r9 = null;
        if (r6 == 0) goto L18;
        if (r6 == 1) goto L17;
        if (r6 == 2) goto L16;
        if (r6 != 3) goto L15;
        i0<ListAlgoRecomGamesRes> r7 = (i0) r3.L$1;
        Page r8 = (Page) r3.L$0;
        n.b(r2);
    L33:
        List r10 = (List) r2;
        StringBuilder r11 = new StringBuilder();
        r11.append("requestGames from ");
        r11.append(f.a(r8));
        r11.append(", to: ");
        ListAlgoRecomGamesRes r12 = r7.getRes();
        if (r12 == null) goto L38;
        Page r13 = r12.page;
        if (r13 == null) goto L38;
        String r14 = f.a(r13);
    L39:
        r11.append(r14);
        r11.append(", res.items.size ");
        ListAlgoRecomGamesRes r15 = r7.getRes();
        if (r15 == null) goto L44;
        List<Item> r16 = r15.Items;
        if (r16 == null) goto L44;
        Integer r17 = kotlin.coroutines.jvm.internal.a.b(r16.size());
    L45:
        r11.append(r17);
        r11.append(",final items size ");
        r11.append(r10.size());
        r11.append(", token ");
        ListAlgoRecomGamesRes r18 = r7.getRes();
        if (r18 == null) goto L48;
        String r19 = r18.token;
    L49:
        r11.append(r19);
        r11.append(",, items ");
        r11.append(r.r0(r10, null, null, null, 0, null, RecommendGameService$requestGames$3.INSTANCE, 31, null));
        com.yy.base.logger.m.l("RecommendGameService", r11.toString(), new Object[0]);
        ListAlgoRecomGamesRes r20 = r7.getRes();
        if (r20 == null) goto L52;
        r9 = r20.page;
    L52:
        if (r9 == null) goto L56;
        r8 = r9;
    L56:
        return new Pair(r8, r10);
    L48:
        r19 = null;
    L44:
        r17 = null;
    L38:
        r14 = null;
        goto L39
    L15:
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    L16:
        r7 = (i0) r3.L$2;
        Page r23 = (Page) r3.L$1;
        RecommendGameService r24 = (RecommendGameService) r3.L$0;
        n.b(r2);
    L29:
        r3.L$0 = r23;
        r3.L$1 = r7;
        r3.L$2 = null;
        r3.label = 3;
        r2 = r24.d(r7, (Map) r2, r3);
        if (r2 != r5) goto L32;
        return r5;
    L32:
        r8 = r23;
        goto L33
    L17:
        r1 = (Page) r3.L$1;
        RecommendGameService r25 = (RecommendGameService) r3.L$0;
        n.b(r2);
    L25:
        i0<ListAlgoRecomGamesRes> r26 = (i0) r2;
        r3.L$0 = r25;
        r3.L$1 = r1;
        r3.L$2 = r26;
        r3.label = 2;
        Object r27 = r25.e(r3);
        if (r27 != r5) goto L28;
        return r5;
    L28:
        RecommendGameService r110 = r25;
        r23 = r1;
        r7 = r26;
        r2 = r27;
        r24 = r110;
        goto L29
    L18:
        n.b(r2);
        ListAlgoRecomGamesReq.Builder r28 = new ListAlgoRecomGamesReq.Builder();
        r28.page = r1;
        com.yy.location.e r29 = com.yy.location.d.g();
        if (r29 == null) goto L21;
        r28.lng = (float) r29.f();
        r28.lat = (float) r29.e();
    L21:
        p0.a r30 = p0.a;
        Object r31 = net.ihago.rec.srv.home.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r31, "T::class.java.newInstance()");
        ListAlgoRecomGamesReq r32 = r28.build();
        Intrinsics.checkNotNullExpressionValue(r32, "req.build()");
        j0<ListAlgoRecomGamesReq, ListAlgoRecomGamesRes> r33 = ((net.ihago.rec.srv.home.a) ((com.yy.hiyo.proto.l) r31)).i(r32);
        r3.L$0 = this;
        r3.L$1 = r1;
        r3.label = 1;
        r2 = r33.c(r3);
        if (r2 != r5) goto L24;
        return r5;
    L24:
        r25 = this;
    L7:
        r3 = new RecommendGameService$requestGames$1(this, r22);
        goto L8
    }

    @NotNull
    public RecommendGameData c() {
        return this.b;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.recommend.b
    public void fk(@NotNull com.yy.hiyo.gamelist.home.adapter.module.recommend.a r4) {
        Intrinsics.checkNotNullParameter(r4, "value");
        com.yy.base.logger.m.l("RecommendGameService", "set tokenFromHomePageV2 from " + this.c + " to " + r4, new Object[0]);
        this.c = r4;
    }

    @Override // com.yy.hiyo.gamelist.home.adapter.module.recommend.b
    @NotNull
    public com.yy.hiyo.gamelist.home.adapter.module.recommend.a oo() {
        return this.c;
    }
}
