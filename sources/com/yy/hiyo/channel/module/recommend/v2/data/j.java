package com.yy.hiyo.channel.module.recommend.v2.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.module.recommend.base.bean.w;
import com.yy.hiyo.channel.module.recommend.base.bean.x0;
import com.yy.hiyo.channel.module.recommend.base.bean.y0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class j extends com.yy.hiyo.channel.module.recommend.v2.data.a {

    @NotNull
    public static final a g = null;

    @NotNull
    private final com.yy.hiyo.channel.module.recommend.base.bean.n e;

    @NotNull
    private final t<List<String>> f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.base.bean.o> {
        final /* synthetic */ j a;
        final /* synthetic */ t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> b;

        b(j r1, t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("FTChannelNewListGroupDetailsDataRepository", "requestLoadMore(groupId=" + this.a.k().c() + ") onFailure", new Object[0]);
            this.a.c().q(Boolean.FALSE);
            this.b.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.o r7) {
            com.yy.base.logger.m.l("FTChannelNewListGroupDetailsDataRepository", "requestLoadMore(groupId=" + this.a.k().c() + ") onSuccess", new Object[0]);
            t<Boolean> r0 = this.a.c();
            Boolean r2 = Boolean.FALSE;
            r0.q(r2);
            if (r7 == null) goto L5;
            this.a.g(r7.a().c());
            this.a.b().q(Boolean.valueOf(r7.a().b()));
            List<com.yy.appbase.recommend.bean.c> r1 = j.i(this.a, r7.a().a());
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.a(r1, r7.a().b())));
            this.a.d().addAll(r1);
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Dm(this.a.k(), r1);
            return;
        L5:
            this.a.g(0);
            this.a.b().q(r2);
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.a(r.m(), false, 2, null)));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.module.recommend.base.bean.o r1) {
            b(r1);
        }
    }

    public static final class c implements com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.base.bean.o> {
        final /* synthetic */ j a;
        final /* synthetic */ t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> b;

        c(j r1, t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("FTChannelNewListGroupDetailsDataRepository", "requestRefresh(groupId=" + this.a.k().c() + ") onFailure, code=" + r4 + ", msg=" + r6, new Object[0]);
            this.a.c().q(Boolean.FALSE);
            this.b.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.o r7) {
            com.yy.base.logger.m.l("FTChannelNewListGroupDetailsDataRepository", "requestRefresh(groupId=" + this.a.k().c() + ") onSuccess", new Object[0]);
            t<Boolean> r0 = this.a.c();
            Boolean r2 = Boolean.FALSE;
            r0.q(r2);
            this.a.d().clear();
            if (r7 == null) goto L10;
            this.a.g(r7.a().c());
            this.a.b().q(Boolean.valueOf(r7.a().b()));
            List<com.yy.appbase.recommend.bean.c> r1 = j.h(this.a, r7.a().a());
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.j(r1, r7.a().b())));
            this.a.d().addAll(r1);
            if ((!r7.b().isEmpty()) == true) goto L7;
        L9:
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).uj(this.a.k(), r1);
            return;
        L7:
            if (this.a.j().f() != null) goto L9;
            ArrayList r3 = new ArrayList();
            r3.addAll(r7.b());
            this.a.j().q(r3);
            goto L9
        L10:
            this.a.g(0);
            this.a.b().q(r2);
            this.b.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.j(r.m(), false, 2, null)));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.module.recommend.base.bean.o r1) {
            b(r1);
        }
    }

    static {
        g = new a(null);
    }

    public j(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.n r2) {
        Intrinsics.checkNotNullParameter(r2, "group");
        this.e = r2;
        this.f = new t();
    }

    public static final /* synthetic */ List h(j r0, List r1) {
        return r0.l(r1);
    }

    public static final /* synthetic */ List i(j r0, List r1) {
        return r0.m(r1);
    }

    private final List<com.yy.appbase.recommend.bean.c> l(List<? extends com.yy.appbase.recommend.bean.c> r7) {
        com.yy.hiyo.channel.module.recommend.base.bean.n r0 = this.e;
        if ((r0 instanceof w) == false) goto L18;
        List<com.yy.appbase.recommend.bean.c> r1 = r0.a();
        LinkedHashMap r2 = new LinkedHashMap();
        Iterator<T> r3 = r1.iterator();
    L6:
        if (r3.hasNext() == false) goto L8;
        Object r4 = r3.next();
        r2.put(((com.yy.appbase.recommend.bean.c) r4).getId(), r4);
        goto L6
    L8:
        ArrayList r5 = new ArrayList();
        Iterator<T> r8 = r7.iterator();
    L10:
        if (r8.hasNext() == false) goto L14;
        Object r6 = r8.next();
        if (r2.containsKey(((com.yy.appbase.recommend.bean.c) r6).getId()) == true) goto L10;
        r5.add(r6);
        goto L10
    L14:
        Iterator r9 = r5.iterator();
    L16:
        if (r9.hasNext() == false) goto L22;
        com.yy.appbase.recommend.bean.c r10 = (com.yy.appbase.recommend.bean.c) r9.next();
        r2.put(r10.getId(), r10);
    L22:
        Iterator<T> r11 = d().iterator();
    L24:
        if (r11.hasNext() == false) goto L26;
        r2.remove(((com.yy.appbase.recommend.bean.c) r11.next()).getId());
        goto L24
    L26:
        int r12 = d().size();
        ArrayList r13 = new ArrayList();
        Collection r14 = r2.values();
        Intrinsics.checkNotNullExpressionValue(r14, "channelMap.values");
        int r15 = 0;
        Iterator r16 = r14.iterator();
    L28:
        if (r16.hasNext() == false) goto L36;
        Object r17 = r16.next();
        int r18 = r15 + 1;
        if (r15 >= 0) goto L32;
        r.v();
    L32:
        com.yy.appbase.recommend.bean.c r19 = (com.yy.appbase.recommend.bean.c) r17;
        Intrinsics.checkNotNullExpressionValue(r19, "channel");
        com.yy.appbase.recommend.bean.c r20 = n(r19);
        if (r20 == null) goto L35;
        r20.setColor(com.yy.appbase.recommend.data.a.a.d(r15 + r12));
        r13.add(r20);
    L35:
        r15 = r18;
        goto L28
    L36:
        return r13;
    L18:
        r2 = new LinkedHashMap();
        Iterator<T> r21 = r7.iterator();
    L20:
        if (r21.hasNext() == false) goto L22;
        Object r22 = r21.next();
        r2.put(((com.yy.appbase.recommend.bean.c) r22).getId(), r22);
        goto L20
    }

    private final List<com.yy.appbase.recommend.bean.c> m(List<? extends com.yy.appbase.recommend.bean.c> r7) {
        LinkedHashMap r0 = new LinkedHashMap();
        Iterator<T> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        Object r1 = r8.next();
        r0.put(((com.yy.appbase.recommend.bean.c) r1).getId(), r1);
        goto L4
    L6:
        Iterator<T> r9 = d().iterator();
    L8:
        if (r9.hasNext() == false) goto L10;
        r0.remove(((com.yy.appbase.recommend.bean.c) r9.next()).getId());
        goto L8
    L10:
        int r10 = d().size();
        ArrayList r2 = new ArrayList();
        Collection r3 = r0.values();
        Intrinsics.checkNotNullExpressionValue(r3, "channelMap.values");
        int r4 = 0;
        Iterator r5 = r3.iterator();
    L12:
        if (r5.hasNext() == false) goto L20;
        Object r6 = r5.next();
        int r11 = r4 + 1;
        if (r4 >= 0) goto L16;
        r.v();
    L16:
        com.yy.appbase.recommend.bean.c r12 = (com.yy.appbase.recommend.bean.c) r6;
        Intrinsics.checkNotNullExpressionValue(r12, "channel");
        com.yy.appbase.recommend.bean.c r13 = n(r12);
        if (r13 == null) goto L19;
        r13.setColor(com.yy.appbase.recommend.data.a.a.d(r4 + r10));
        r2.add(r13);
    L19:
        r4 = r11;
        goto L12
    L20:
        return r2;
    }

    private final com.yy.appbase.recommend.bean.c n(com.yy.appbase.recommend.bean.c r2) {
        if ((this.e instanceof x0) == true) goto L5;
        return r2;
    L5:
        if ((r2 instanceof y0) == true) goto L10;
        return null;
    L10:
        return (y0) r2;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.data.a
    @NotNull
    public LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> e(@Nullable String r9) {
        com.yy.base.logger.m.l("FTChannelNewListGroupDetailsDataRepository", "requestLoadMore(groupId=" + this.e.c() + ')', new Object[0]);
        c().q(Boolean.TRUE);
        t r0 = new t();
        DataFetcher.a.j(this.e.c(), a(), new b(this, r0), r9);
        return r0;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.data.a
    @NotNull
    public LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> f(@Nullable String r9) {
        com.yy.base.logger.m.l("FTChannelNewListGroupDetailsDataRepository", "requestRefresh(groupId=" + this.e.c() + ')', new Object[0]);
        c().q(Boolean.TRUE);
        t r0 = new t();
        DataFetcher.a.j(this.e.c(), 0, new c(this, r0), r9);
        return r0;
    }

    @NotNull
    public final t<List<String>> j() {
        return this.f;
    }

    @NotNull
    public final com.yy.hiyo.channel.module.recommend.base.bean.n k() {
        return this.e;
    }
}
