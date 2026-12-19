package com.yy.game.gamerecom.domain;

import com.yy.appbase.abtest.newab.d;
import com.yy.appbase.data.RecommendGameRecordDbBean;
import com.yy.appbase.service.o;
import com.yy.base.logger.m;
import com.yy.game.gamerecom.bean.c;
import com.yy.hiyo.game.service.IGameService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class SortGameListUseCase {

    @NotNull
    private final j a;

    @NotNull
    private final j b;

    @NotNull
    private final j c;

    public static final class a implements com.yy.appbase.data.j.l<RecommendGameRecordDbBean> {
        final /* synthetic */ com.yy.base.callback.a<List<c>> a;
        final /* synthetic */ List<c> b;

        a(com.yy.base.callback.a<List<c>> r1, List<c> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(@Nullable ArrayList<RecommendGameRecordDbBean> r8) {
            ArrayList r0 = new ArrayList();
            if (r8 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
        L10:
            this.a.onResponse(r0);
            return;
        L12:
            Iterator<c> r2 = this.b.iterator();
        L14:
            if (r2.hasNext() == false) goto L10;
            c r3 = r2.next();
            Iterator<RecommendGameRecordDbBean> r4 = r8.iterator();
        L17:
            if (r4.hasNext() == false) goto L14;
            RecommendGameRecordDbBean r5 = r4.next();
            if (Intrinsics.c(r3.b(), r5.a()) == false) goto L17;
            if (r5.b() <= 2) goto L17;
            if (r5.c() == true) goto L17;
            r0.add(r3);
            r2.remove();
            goto L14
        L5:
            if (r8.isEmpty() == true) goto L8;
            r1 = false;
            goto L9
        }
    }

    public SortGameListUseCase() {
        this.a = k.b(SortGameListUseCase$gameService$2.INSTANCE);
        this.b = k.b(SortGameListUseCase$gameInfoMode$2.INSTANCE);
        this.c = k.b(SortGameListUseCase$dbService$2.INSTANCE);
    }

    public static /* synthetic */ void a(SortGameListUseCase r0, List r1, com.yy.base.callback.a r2, List r3) {
        f(r0, r1, r2, r3);
    }

    private final o b() {
        return (o) this.c.getValue();
    }

    private final com.yy.hiyo.game.kvomodule.b c() {
        return (com.yy.hiyo.game.kvomodule.b) this.b.getValue();
    }

    private final IGameService d() {
        return (IGameService) this.a.getValue();
    }

    private static final void f(SortGameListUseCase r3, List r4, com.yy.base.callback.a r5, List r6) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$recommendGameList");
        Intrinsics.checkNotNullParameter(r5, "$callBack");
        ArrayList r0 = new ArrayList();
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        r0.addAll(r6);
        ArrayList r7 = new ArrayList();
        if (Intrinsics.c(d.A.getTest(), com.yy.appbase.abtest.newab.a.f) == false) goto L5;
        r7.addAll(r3.g(r4));
    L5:
        r5.onResponse(r3.j(r7, r4, r0, r3.h(r4)));
    }

    private final List<c> g(List<c> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<c> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        c r1 = r6.next();
        if (d().ry(r1.a()) == false) goto L4;
        if (c().B(r1.b()) == true) goto L4;
        r0.add(r1);
        r6.remove();
        goto L4
    L10:
        return r0;
    }

    private final List<c> h(List<c> r5) {
        ArrayList r0 = new ArrayList();
        Iterator<c> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L8;
        c r1 = r6.next();
        if (c().B(r1.b()) == false) goto L4;
        r6.remove();
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }

    private final void i(List<c> r3, com.yy.base.callback.a<List<c>> r4) {
        com.yy.appbase.data.j r0 = b().Pk(RecommendGameRecordDbBean.class);
        if (r0 == null) goto L6;
        r0.F(new a(r4, r3));
        return;
    }

    private final List<c> j(List<c> r3, List<c> r4, List<c> r5, List<c> r6) {
        ArrayList r0 = new ArrayList();
        if ((!r3.isEmpty()) == false) goto L6;
        r0.addAll(r3);
    L6:
        if ((!r4.isEmpty()) == false) goto L9;
        r0.addAll(r4);
    L9:
        if ((!r5.isEmpty()) == false) goto L12;
        r0.addAll(r5);
    L12:
        if ((!r6.isEmpty()) == false) goto L14;
        r0.addAll(r6);
    L14:
        Iterator r7 = r0.iterator();
        int r8 = 0;
    L16:
        if (r7.hasNext() == false) goto L22;
        Object r9 = r7.next();
        int r1 = r8 + 1;
        if (r8 >= 0) goto L20;
        r.v();
    L20:
        ((c) r9).f(r1);
        r8 = r1;
        goto L16
    L22:
        if (r0.size() >= 2) goto L24;
        return r0;
    L24:
        return r0.subList(0, 2);
    }

    public final void e(@NotNull final List<c> r3, @NotNull final com.yy.base.callback.a<List<c>> r4) {
        Intrinsics.checkNotNullParameter(r3, "recommendGameList");
        Intrinsics.checkNotNullParameter(r4, "callBack");
        if (r3.isEmpty() == false) goto L6;
        m.l("SortGameListUseCase", "recommend game list is empty.", new Object[0]);
        r4.onResponse(r.m());
        return;
    L6:
        i(r3, new b(this, r3, r4));
    }
}
