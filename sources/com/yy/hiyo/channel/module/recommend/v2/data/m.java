package com.yy.hiyo.channel.module.recommend.v2.data;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.module.recommend.base.bean.k0;
import com.yy.hiyo.channel.module.recommend.base.bean.q0;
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
public final class m extends com.yy.hiyo.channel.module.recommend.v2.data.a {

    @NotNull
    public static final a f = null;

    @NotNull
    private final k0 e;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.common.f<q0<com.yy.appbase.recommend.bean.c>> {
        final /* synthetic */ String a;
        final /* synthetic */ m b;
        final /* synthetic */ t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> c;

        b(String r1, m r2, t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("SecondaryChannelListRepository", "requestLoadMore(nationCode=" + this.a + ") onFailure, code=" + r4 + ", msg=" + r6, new Object[0]);
            this.b.c().q(Boolean.FALSE);
            this.c.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable q0<com.yy.appbase.recommend.bean.c> r7) {
            com.yy.base.logger.m.l("SecondaryChannelListRepository", "requestLoadMore(nationCode=" + this.a + ") onSuccess", new Object[0]);
            t<Boolean> r0 = this.b.c();
            Boolean r2 = Boolean.FALSE;
            r0.q(r2);
            if (r7 == null) goto L5;
            this.b.g(r7.c());
            this.b.b().q(Boolean.valueOf(r7.b()));
            List<com.yy.appbase.recommend.bean.c> r1 = m.h(this.b, r7.a());
            this.c.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.a(r1, r7.b())));
            this.b.d().addAll(r1);
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).Dm(this.b.i(), r1);
            return;
        L5:
            this.b.g(0);
            this.b.b().q(r2);
            this.c.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.a(r.m(), false, 2, null)));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(q0<com.yy.appbase.recommend.bean.c> r1) {
            b(r1);
        }
    }

    public static final class c implements com.yy.appbase.common.f<q0<com.yy.appbase.recommend.bean.c>> {
        final /* synthetic */ String a;
        final /* synthetic */ m b;
        final /* synthetic */ t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> c;

        c(String r1, m r2, t<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r4, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("SecondaryChannelListRepository", "requestRefresh(nationCode=" + this.a + ") onFailure, code=" + r4 + ", msg=" + r6, new Object[0]);
            this.b.c().q(Boolean.FALSE);
            this.c.q(com.yy.appbase.common.m.a.a(r4, r6));
        }

        public void b(@Nullable q0<com.yy.appbase.recommend.bean.c> r7) {
            com.yy.base.logger.m.l("SecondaryChannelListRepository", "requestRefresh(nationCode=" + this.a + ") onSuccess", new Object[0]);
            t<Boolean> r0 = this.b.c();
            Boolean r2 = Boolean.FALSE;
            r0.q(r2);
            this.b.d().clear();
            if (r7 == null) goto L5;
            this.b.g(r7.c());
            this.b.b().q(Boolean.valueOf(r7.b()));
            List<com.yy.appbase.recommend.bean.c> r1 = m.h(this.b, r7.a());
            this.c.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.j(r1, r7.b())));
            this.b.d().addAll(r1);
            ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).uj(this.b.i(), r1);
            return;
        L5:
            this.b.g(0);
            this.b.b().q(r2);
            this.c.q(com.yy.appbase.common.m.a.b(new com.yy.appbase.common.j(r.m(), false, 2, null)));
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(q0<com.yy.appbase.recommend.bean.c> r1) {
            b(r1);
        }
    }

    static {
        f = new a(null);
    }

    public m(@NotNull k0 r2) {
        Intrinsics.checkNotNullParameter(r2, "nation");
        this.e = r2;
    }

    public static final /* synthetic */ List h(m r0, List r1) {
        return r0.j(r1);
    }

    private final List<com.yy.appbase.recommend.bean.c> j(List<? extends com.yy.appbase.recommend.bean.c> r7) {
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
        com.yy.appbase.recommend.bean.c r13 = k(r12);
        if (r13 == null) goto L19;
        r13.setColor(com.yy.appbase.recommend.data.a.a.d(r4 + r10));
        r2.add(r13);
    L19:
        r4 = r11;
        goto L12
    L20:
        return r2;
    }

    private final com.yy.appbase.recommend.bean.c k(com.yy.appbase.recommend.bean.c r2) {
        if ((r2 instanceof y0) == true) goto L7;
        return null;
    L7:
        return r2;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.data.a
    @NotNull
    public LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> e(@Nullable String r12) {
        com.yy.base.logger.m.l("SecondaryChannelListRepository", "requestLoadMore(nationCode=" + r12 + ')', new Object[0]);
        t r0 = new t();
        c().q(Boolean.TRUE);
        DataFetcher r3 = DataFetcher.a;
        long r4 = this.e.s();
        int r6 = this.e.t();
        long r7 = a();
        if (r12 == null) goto L5;
        String r1 = r12.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).toLowerCase()");
    L6:
        r3.q(r4, r6, r7, r1, new b(r12, this, r0));
        return r0;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.data.a
    @NotNull
    public LiveData<com.yy.appbase.common.m<com.yy.appbase.common.k<com.yy.appbase.recommend.bean.c>>> f(@Nullable String r12) {
        com.yy.base.logger.m.l("SecondaryChannelListRepository", "requestRefresh(nationCode=" + r12 + ')', new Object[0]);
        t r0 = new t();
        c().q(Boolean.TRUE);
        DataFetcher r3 = DataFetcher.a;
        long r4 = this.e.s();
        int r6 = this.e.t();
        if (r12 == null) goto L5;
        String r1 = r12.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).toLowerCase()");
    L6:
        r3.q(r4, r6, 0, r1, new c(r12, this, r0));
        return r0;
    L5:
        r1 = null;
        goto L6
    }

    @NotNull
    public final k0 i() {
        return this.e;
    }
}
