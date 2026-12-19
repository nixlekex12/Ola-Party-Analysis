package com.yy.hiyo.channel.module.recommend.v2.data;

import androidx.annotation.MainThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.DataStatus;
import com.yy.appbase.recommend.bean.r;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.service.c0;
import com.yy.hiyo.channel.module.recommend.base.bean.f1;
import com.yy.hiyo.channel.module.recommend.base.bean.h1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.fleettask.GetEntranceInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class h implements com.yy.hiyo.channel.module.recommend.base.m {

    @NotNull
    public static final h a = null;

    @NotNull
    private static final Map<Integer, h1> b = null;

    @NotNull
    private static final Map<Integer, List<com.yy.appbase.common.f<List<com.yy.appbase.recommend.bean.p>>>> c = null;

    @NotNull
    private static final Map<String, f1> d = null;

    @Nullable
    private static com.yy.hiyo.channel.module.recommend.base.bean.h e;

    @NotNull
    private static DataStatus f;

    @NotNull
    private static List<com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.base.bean.h>> g;

    public static final class a implements com.yy.appbase.common.f<List<? extends r>> {
        final /* synthetic */ com.yy.appbase.common.f<List<r>> a;

        a(com.yy.appbase.common.f<List<r>> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r2, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            com.yy.appbase.common.f<List<r>> r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r2, r4);
            return;
        }

        public void b(@Nullable List<r> r2) {
            com.yy.appbase.common.f<List<r>> r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess(r2);
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(List<? extends r> r1) {
            b(r1);
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.base.bean.h> {
        b() {
        }

        @Override // com.yy.appbase.common.f
        public void a(long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            h r0 = h.a;
            h.g(DataStatus.NONE);
            h.f(null);
            Iterator r1 = h.d().iterator();
        L4:
            if (r1.hasNext() == false) goto L6;
            ((com.yy.appbase.common.f) r1.next()).a(r3, r5);
            goto L4
        L6:
            h.d().clear();
        }

        public void b(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.h r3) {
            h.f(null);
            if (r3 == null) goto L5;
            h.g(DataStatus.READY);
            h.f(r3);
        L6:
            Iterator r0 = h.d().iterator();
        L8:
            if (r0.hasNext() == false) goto L10;
            ((com.yy.appbase.common.f) r0.next()).onSuccess(r3);
            goto L8
        L10:
            h.d().clear();
            return;
        L5:
            h.g(DataStatus.NONE);
            goto L6
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.module.recommend.base.bean.h r1) {
            b(r1);
        }
    }

    public static final class c implements com.yy.appbase.common.f<f1> {
        final /* synthetic */ com.yy.appbase.common.f<f1> a;
        final /* synthetic */ long b;
        final /* synthetic */ String c;

        c(com.yy.appbase.common.f<f1> r1, long r2, String r4) {
            this.a = r1;
            this.b = r2;
            this.c = r4;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r5, @NotNull String r7) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.MessageBody.MSG);
            Map r0 = h.e();
            StringBuilder r1 = new StringBuilder();
            r1.append(this.b);
            String r2 = this.c;
            if (r2 != null) goto L5;
            r2 = "";
        L5:
            r1.append(r2);
            r0.remove(r1.toString());
            com.yy.appbase.common.f<f1> r3 = this.a;
            if (r3 == null) goto L9;
            r3.a(r5, r7);
            return;
        }

        public void b(@Nullable f1 r6) {
            if (r6 == null) goto L7;
            long r0 = this.b;
            String r2 = this.c;
            Map r3 = h.e();
            StringBuilder r4 = new StringBuilder();
            r4.append(r0);
            if (r2 != null) goto L6;
            r2 = "";
        L6:
            r4.append(r2);
            r3.put(r4.toString(), r6);
        L7:
            com.yy.appbase.common.f<f1> r1 = this.a;
            if (r1 == null) goto L11;
            r1.onSuccess(r6);
            return;
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(f1 r1) {
            b(r1);
        }
    }

    @SourceDebugExtension
    public static final class d implements com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.base.bean.a> {
        final /* synthetic */ h1 a;
        final /* synthetic */ List<com.yy.appbase.common.f<List<com.yy.appbase.recommend.bean.p>>> b;
        final /* synthetic */ int c;

        d(h1 r1, List<com.yy.appbase.common.f<List<com.yy.appbase.recommend.bean.p>>> r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            this.a.c(DataStatus.NONE);
            Iterator<T> r0 = this.b.iterator();
        L4:
            if (r0.hasNext() == false) goto L6;
            ((com.yy.appbase.common.f) r0.next()).a(r3, r5);
            goto L4
        L6:
            this.b.clear();
        }

        public void b(@Nullable com.yy.hiyo.channel.module.recommend.base.bean.a r7) {
            this.a.b().clear();
            h1 r0 = this.a;
            if (r7 == null) goto L14;
            r0.c(DataStatus.READY);
            List<com.yy.appbase.recommend.bean.p> r1 = r7.b();
            int r2 = this.c;
            Iterator<T> r3 = r1.iterator();
            int r4 = 0;
        L6:
            if (r3.hasNext() == false) goto L11;
            Object r5 = r3.next();
            int r6 = r4 + 1;
            if (r4 >= 0) goto L10;
            kotlin.collections.r.v();
        L10:
            com.yy.appbase.recommend.bean.p r8 = (com.yy.appbase.recommend.bean.p) r5;
            r8.E(r4);
            r8.G(r2);
            r4 = r6;
            goto L6
        L11:
            this.a.b().addAll(r7.b());
            f1 r9 = r7.a();
            if (r9 == null) goto L15;
            int r10 = this.c;
            h.e().put(String.valueOf(r9.e()), r9);
            com.yy.base.logger.m.l("FTChannelNewListDataManager", "fetchTabs(topType=" + r10 + ") with default tab data", new Object[0]);
        L15:
            Iterator<T> r11 = this.b.iterator();
        L17:
            if (r11.hasNext() == false) goto L23;
            com.yy.appbase.common.f r12 = (com.yy.appbase.common.f) r11.next();
            if (r7 == null) goto L21;
            List<com.yy.appbase.recommend.bean.p> r13 = r7.b();
        L22:
            r12.onSuccess(r13);
            goto L17
        L21:
            r13 = null;
            goto L22
        L23:
            this.b.clear();
            return;
        L14:
            r0.c(DataStatus.NONE);
            goto L15
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.channel.module.recommend.base.bean.a r1) {
            b(r1);
        }
    }

    public static final class e implements com.yy.appbase.common.f<GetEntranceInfoRes> {
        final /* synthetic */ com.yy.appbase.common.e<GetEntranceInfoRes> a;

        e(com.yy.appbase.common.e<GetEntranceInfoRes> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.common.f
        public void a(long r1, @NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            this.a.onResult(null);
        }

        public void b(@Nullable GetEntranceInfoRes r2) {
            this.a.onResult(r2);
        }

        @Override // com.yy.appbase.common.f
        public /* bridge */ /* synthetic */ void onSuccess(GetEntranceInfoRes r1) {
            b(r1);
        }
    }

    static {
        a = new h();
        b = new LinkedHashMap();
        c = new LinkedHashMap();
        d = new LinkedHashMap();
        f = DataStatus.NONE;
        g = new ArrayList();
    }

    private h() {
    }

    public static /* synthetic */ void b(d r0, com.yy.hiyo.channel.module.recommend.base.bean.d r1) {
        o(r0, r1);
    }

    public static /* synthetic */ void c(b r0) {
        m(r0);
    }

    public static final /* synthetic */ List d() {
        return g;
    }

    public static final /* synthetic */ Map e() {
        return d;
    }

    public static final /* synthetic */ void f(com.yy.hiyo.channel.module.recommend.base.bean.h r0) {
        e = r0;
    }

    public static final /* synthetic */ void g(DataStatus r0) {
        f = r0;
    }

    public static /* synthetic */ void j(h r0, com.yy.appbase.common.f r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = false;
    L5:
        r0.i(r1, r2);
    }

    public static /* synthetic */ void l(h r1, com.yy.appbase.common.f r2, boolean r3, boolean r4, int r5, Object r6) {
        if ((r5 & 2) == 0) goto L6;
        r3 = false;
    L6:
        if ((r5 & 4) == 0) goto L8;
        r4 = false;
    L8:
        r1.k(r2, r3, r4);
    }

    private static final void m(b r1) {
        Intrinsics.checkNotNullParameter(r1, "$innerCallback");
        DataFetcher.a.i(r1);
    }

    private static final void o(d r1, com.yy.hiyo.channel.module.recommend.base.bean.d r2) {
        Intrinsics.checkNotNullParameter(r1, "$innerCallback");
        Intrinsics.checkNotNullParameter(r2, "$param");
        DataFetcher.a.e(r1, r2);
    }

    private final void r() {
        if (com.yy.base.g.f == true) goto L5;
        return;
    L5:
        if (u.O() == false) goto L8;
        return;
    L8:
        throw new RuntimeException("should in main thread");
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.m
    @MainThread
    public void a(@Nullable com.yy.appbase.common.f<List<com.yy.appbase.recommend.bean.p>> r8, boolean r9, boolean r10, @NotNull final com.yy.hiyo.channel.module.recommend.base.bean.d r11) {
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.MessageBody.PARAM);
        int r0 = r11.i();
        com.yy.base.logger.m.l("FTChannelNewListDataManager", "fetchTabs(topType=" + r0 + "), useCache=" + r9, new Object[0]);
        r();
        Map<Integer, h1> r1 = b;
        h1 r4 = r1.get(Integer.valueOf(r0));
        if (r4 != null) goto L5;
        r4 = new h1(r0);
        r1.put(Integer.valueOf(r0), r4);
    L5:
        if (r9 == true) goto L7;
    L12:
        Map<Integer, List<com.yy.appbase.common.f<List<com.yy.appbase.recommend.bean.p>>>> r12 = c;
        Integer r2 = Integer.valueOf(r0);
        List<com.yy.appbase.common.f<List<com.yy.appbase.recommend.bean.p>>> r6 = r12.get(r2);
        if (r6 != null) goto L15;
        r6 = new ArrayList();
        r12.put(r2, r6);
    L15:
        List<com.yy.appbase.common.f<List<com.yy.appbase.recommend.bean.p>>> r7 = r6;
        if (r8 == null) goto L18;
        r7.add(r8);
    L18:
        DataStatus r13 = r4.a();
        DataStatus r14 = DataStatus.LOADING;
        if (r13 == r14) goto L26;
        r4.c(r14);
        com.yy.base.logger.m.l("FTChannelNewListDataManager", "fetchTabs(topType=" + r0 + ") from server", new Object[0]);
        final d r15 = new d(r4, r7, r0);
        if (r10 == false) goto L23;
        u.q(new g(r15, r11));
        return;
    L23:
        DataFetcher.a.e(r15, r11);
        return;
    L26:
        return;
    L7:
        if (r4.a() != DataStatus.READY) goto L12;
        com.yy.base.logger.m.l("FTChannelNewListDataManager", "fetchTabs(topType=" + r0 + ") cache hit", new Object[0]);
        if (r8 == null) goto L25;
        r8.onSuccess(r4.b());
        return;
    }

    @MainThread
    public final void h() {
        com.yy.base.logger.m.l("FTChannelNewListDataManager", "clear data", new Object[0]);
        r();
        b.clear();
        d.clear();
        e = null;
        f = DataStatus.NONE;
    }

    public final void i(@Nullable com.yy.appbase.common.f<List<r>> r3, boolean r4) {
        r();
        a r0 = new a(r3);
        String r1 = null;
        if (ServiceManagerProxy.e() == true) goto L5;
    L7:
        com.hgrouter.service.b r5 = null;
    L8:
        c0 r6 = (c0) r5;
        if (r6 == null) goto L11;
        r1 = r6.CM();
    L11:
        DataFetcher.a.g(r1, r0);
        return;
    L5:
        if (ServiceManagerProxy.c().b(c0.class) == false) goto L7;
        r5 = ServiceManagerProxy.getService(c0.class);
        goto L8
    }

    public final void k(@Nullable com.yy.appbase.common.f<com.yy.hiyo.channel.module.recommend.base.bean.h> r5, boolean r6, boolean r7) {
        com.yy.base.logger.m.l("FTChannelNewListDataManager", "fetchFollowReminder, useCache=" + r6, new Object[0]);
        r();
        if (r6 == true) goto L5;
    L10:
        if (r5 == null) goto L12;
        g.add(r5);
    L12:
        DataStatus r8 = f;
        DataStatus r9 = DataStatus.LOADING;
        if (r8 == r9) goto L20;
        f = r9;
        com.yy.base.logger.m.l("FTChannelNewListDataManager", "fetchFollowReminder from server", new Object[0]);
        final b r10 = new b();
        if (r7 == false) goto L17;
        u.q(new f(r10));
        return;
    L17:
        DataFetcher.a.i(r10);
        return;
    L20:
        return;
    L5:
        if (f != DataStatus.READY) goto L10;
        com.yy.base.logger.m.l("FTChannelNewListDataManager", "fetchFollowReminder cache hit", new Object[0]);
        if (r5 == null) goto L19;
        r5.onSuccess(e);
        return;
    }

    @MainThread
    public final void n(@Nullable com.yy.appbase.common.f<f1> r11, boolean r12, @NotNull com.yy.hiyo.channel.module.recommend.base.bean.d r13) {
        Intrinsics.checkNotNullParameter(r13, RemoteMessageConst.MessageBody.PARAM);
        long r0 = r13.h();
        int r2 = r13.i();
        String r3 = r13.e();
        com.yy.base.logger.m.l("FTChannelNewListDataManager", "fetchTabBaseData(tabId=" + r0 + ", topType=" + r2 + "), useCache=" + r12, new Object[0]);
        r();
        if (r12 == false) goto L14;
        Map<String, f1> r14 = d;
        StringBuilder r4 = new StringBuilder();
        r4.append(r0);
        if (r3 != null) goto L7;
        String r8 = "";
    L8:
        r4.append(r8);
        f1 r15 = r14.get(r4.toString());
        if (r15 == null) goto L14;
        com.yy.base.logger.m.l("FTChannelNewListDataManager", "fetchTabBaseData(tabId=" + r0 + ", topType=" + r2 + ") cache hit", new Object[0]);
        if (r11 == null) goto L16;
        r11.onSuccess(r15);
        return;
    L16:
        return;
    L7:
        r8 = r3;
    L14:
        com.yy.base.logger.m.l("FTChannelNewListDataManager", "fetchTabBaseData(tabId=" + r0 + ", topType=" + r2 + ") from server", new Object[0]);
        DataFetcher.a.m(new c(r11, r0, r3), r13);
    }

    public final void p(@NotNull com.yy.appbase.common.e<GetEntranceInfoRes> r3) {
        Intrinsics.checkNotNullParameter(r3, "call");
        DataFetcher.a.l(new e(r3));
    }

    @MainThread
    public final void q() {
        com.yy.base.logger.m.l("FTChannelNewListDataManager", "preload data", new Object[0]);
        r();
        k(null, true, true);
    }
}
