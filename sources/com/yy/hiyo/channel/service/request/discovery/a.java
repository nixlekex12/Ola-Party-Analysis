package com.yy.hiyo.channel.service.request.discovery;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.recommend.bean.j;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.hiyo.channel.module.recommend.base.bean.c0;
import com.yy.hiyo.channel.module.recommend.base.f;
import com.yy.hiyo.channel.module.recommend.base.l;
import com.yy.hiyo.proto.r;
import com.yy.location.d;
import com.yy.location.e;
import common.Page;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.room.api.relationchainrrec.DeeplinkInfo;
import net.ihago.room.api.relationchainrrec.GetAllGroupTabsReq;
import net.ihago.room.api.relationchainrrec.GetAllGroupTabsRes;
import net.ihago.room.api.relationchainrrec.GetGroupTabReq;
import net.ihago.room.api.relationchainrrec.GetGroupTabRes;
import net.ihago.room.api.relationchainrrec.GroupTab;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends com.yy.hiyo.channel.base.a {

    /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.discovery.a$a, reason: collision with other inner class name */
    @SourceDebugExtension
    public static final class C1741a extends com.yy.hiyo.proto.callback.d<GetAllGroupTabsRes> {
        final /* synthetic */ com.yy.appbase.callback.b<List<j>> d;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.discovery.a$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1742a implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ List b;

            public RunnableC1742a(com.yy.appbase.callback.b r1, List r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.O1(this.b, new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.discovery.a$a$b */
        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;

            public b(com.yy.appbase.callback.b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W8(-1, "getAllGroupTab respond error.", new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.discovery.a$a$c */
        @SourceDebugExtension
        public static final class c implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;

            public c(com.yy.appbase.callback.b r1, int r2, String r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W8(this.b, this.c, new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.discovery.a$a$d */
        @SourceDebugExtension
        public static final class d implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;

            public d(com.yy.appbase.callback.b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W8(-1, "getAllGroupTab timeout", new Object[0]);
            }
        }

        C1741a(com.yy.appbase.callback.b<List<j>> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            m.d("DiscoveryGroupRequestManager", "getAllGroupTab error, code:" + r6 + ", msg:" + r5, new Object[0]);
            com.yy.appbase.callback.b<List<j>> r7 = this.d;
            if (u.O() == false) goto L5;
            r7.W8(r6, r5, new Object[0]);
        L6:
            return false;
        L5:
            u.W(new c(r7, r6, r5));
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            m.d("DiscoveryGroupRequestManager", "getAllGroupTab timeout", new Object[0]);
            com.yy.appbase.callback.b<List<j>> r0 = this.d;
            if (u.O() == false) goto L5;
            r0.W8(-1, "getAllGroupTab timeout", new Object[0]);
        L6:
            return false;
        L5:
            u.W(new d(r0));
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetAllGroupTabsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetAllGroupTabsRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            if (r.u(r5) == false) goto L12;
            m.l("DiscoveryGroupRequestManager", "getAllGroupTab respond success: " + r4, new Object[0]);
            ArrayList r6 = new ArrayList();
            List<GroupTab> r8 = r4.group_tabs;
            Intrinsics.checkNotNullExpressionValue(r8, "message.group_tabs");
            Iterator<T> r9 = r8.iterator();
        L6:
            if (r9.hasNext() == false) goto L8;
            GroupTab r10 = (GroupTab) r9.next();
            l r11 = ((f) ServiceManagerProxy.c().U(f.class)).OC();
            Intrinsics.checkNotNullExpressionValue(r10, "it");
            j r12 = r11.a(r10);
            r6.add(r12);
            m.l("DiscoveryGroupRequestManager", "getAllGroupTab respond groupTab: " + r12 + ' ' + r12.b(), new Object[0]);
            goto L6
        L8:
            com.yy.appbase.callback.b<List<j>> r13 = this.d;
            if (u.O() == false) goto L11;
            r13.O1(r6, new Object[0]);
            return;
        L11:
            u.W(new RunnableC1742a(r13, r6));
            return;
        L12:
            m.d("DiscoveryGroupRequestManager", "getAllGroupTab respond error. code:" + r5 + " msg:" + r7, new Object[0]);
            com.yy.appbase.callback.b<List<j>> r14 = this.d;
            if (u.O() == false) goto L15;
            r14.W8(-1, "getAllGroupTab respond error.", new Object[0]);
            return;
        L15:
            u.W(new b(r14));
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.d<GetGroupTabRes> {
        final /* synthetic */ com.yy.appbase.callback.b<j> d;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.discovery.a$b$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1743a implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ j b;

            public RunnableC1743a(com.yy.appbase.callback.b r1, j r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.O1(this.b, new Object[0]);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.service.request.discovery.a$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC1744b implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;

            public RunnableC1744b(com.yy.appbase.callback.b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W8(-1, "getAllGroupTab respond error.", new Object[0]);
            }
        }

        @SourceDebugExtension
        public static final class c implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;

            public c(com.yy.appbase.callback.b r1, int r2, String r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W8(this.b, this.c, new Object[0]);
            }
        }

        @SourceDebugExtension
        public static final class d implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;

            public d(com.yy.appbase.callback.b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.W8(-1, "getAllGroupTab timeout", new Object[0]);
            }
        }

        b(com.yy.appbase.callback.b<j> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, @Nullable String r5, int r6) {
            m.d("DiscoveryGroupRequestManager", "GetGroupTabRes error, code:" + r6 + ", msg:" + r5, new Object[0]);
            com.yy.appbase.callback.b<j> r7 = this.d;
            if (u.O() == false) goto L5;
            r7.W8(r6, r5, new Object[0]);
        L6:
            return false;
        L5:
            u.W(new c(r7, r6, r5));
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            m.d("DiscoveryGroupRequestManager", "GetGroupTabRes timeout", new Object[0]);
            com.yy.appbase.callback.b<j> r0 = this.d;
            if (u.O() == false) goto L5;
            r0.W8(-1, "getAllGroupTab timeout", new Object[0]);
        L6:
            return false;
        L5:
            u.W(new d(r0));
            goto L6
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetGroupTabRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetGroupTabRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            if (r.u(r5) == false) goto L8;
            m.l("DiscoveryGroupRequestManager", "getGroupTab respond success: " + r4, new Object[0]);
            l r6 = ((f) ServiceManagerProxy.c().U(f.class)).OC();
            GroupTab r8 = r4.group_tab;
            Intrinsics.checkNotNullExpressionValue(r8, "message.group_tab");
            j r9 = r6.a(r8);
            r9.k(r4.page);
            m.l("DiscoveryGroupRequestManager", "getGroupTab respond success list: " + r9 + ' ' + r9.b(), new Object[0]);
            com.yy.appbase.callback.b<j> r10 = this.d;
            if (u.O() == false) goto L7;
            r10.O1(r9, new Object[0]);
            return;
        L7:
            u.W(new RunnableC1743a(r10, r9));
            return;
        L8:
            m.d("DiscoveryGroupRequestManager", "GetGroupTabRes respond error. code:" + r5 + " msg:" + r7, new Object[0]);
            com.yy.appbase.callback.b<j> r11 = this.d;
            if (u.O() == false) goto L11;
            r11.W8(-1, "getAllGroupTab respond error.", new Object[0]);
            return;
        L11:
            u.W(new RunnableC1744b(r11));
        }
    }

    public a() {
    }

    private final long r() {
        if (d1.e("key_first_enter_samecity_channel_time") == true) goto L7;
        return 0;
    L7:
        return d1.m("key_first_enter_samecity_channel_time");
    }

    private final c0 s() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PERFORMANCE_CONFIG);
        boolean r1 = true;
        if (r0 != null) goto L5;
    L24:
        e r2 = d.f(true);
        if (r2 == null) goto L32;
        double r4 = r2.f();
        double r6 = r2.e();
        String r8 = r2.a();
        Intrinsics.checkNotNullExpressionValue(r8, "it.city");
        String r9 = r2.b();
        Intrinsics.checkNotNullExpressionValue(r9, "it.country");
        return new c0(r4, r6, r8, r9);
    L32:
        return null;
    L5:
        if (r0.getBoolValue("samecity_list_city_from_geocoder", false) == false) goto L24;
        e r3 = d.f(true);
        if (r3 == null) goto L28;
        String r5 = r3.c();
        if (r5 != null) goto L11;
    L14:
        boolean r7 = true;
    L15:
        if (r7 == true) goto L29;
        String r10 = r3.d();
        if (r10 != null) goto L19;
    L22:
        if (r1 == true) goto L30;
        double r11 = r3.f();
        double r12 = r3.e();
        String r13 = r3.c();
        Intrinsics.checkNotNullExpressionValue(r13, "it.geocoderCity");
        String r14 = r3.d();
        Intrinsics.checkNotNullExpressionValue(r14, "it.geocoderCountry");
        return new c0(r11, r12, r13, r14);
    L30:
        return null;
    L19:
        if (h.C(r10) == true) goto L22;
        r1 = false;
        goto L22
    L29:
        return null;
    L11:
        if (h.C(r5) == true) goto L14;
        r7 = false;
        goto L15
    L28:
        return null;
    }

    public final void p(@NotNull com.yy.appbase.callback.b<List<j>> r6) {
        Intrinsics.checkNotNullParameter(r6, "callback");
        GetAllGroupTabsReq.Builder r0 = new GetAllGroupTabsReq.Builder();
        c0 r1 = s();
        if (r1 == null) goto L5;
        r0.longitude(Double.valueOf(r1.d())).latitude(Double.valueOf(r1.c())).city(r1.a()).country(r1.b());
    L5:
        r0.first_city_time(Long.valueOf(r()));
        String r2 = d1.p("key_deep_link", "");
        Intrinsics.checkNotNullExpressionValue(r2, "deepLink");
        if (r2.length() <= 0) goto L8;
        boolean r3 = true;
    L9:
        if (r3 == true) goto L16;
    L14:
        r.o().M(r0.build(), new C1741a(r6));
        return;
    L16:
        DeeplinkInfo.Builder r4 = new DeeplinkInfo.Builder();     // Catch: Exception -> L12
        r4.url = r2;     // Catch: Exception -> L12
        r0.deeplink = r4.build();     // Catch: Exception -> L12
    L12:
        e = move-exception;
        m.e("DiscoveryGroupRequestManager", e);
        goto L14
    L8:
        r3 = false;
        goto L9
    }

    public final void q(long r5, @NotNull Page r7, @NotNull com.yy.appbase.callback.b<j> r8) {
        Intrinsics.checkNotNullParameter(r7, "page");
        Intrinsics.checkNotNullParameter(r8, "callback");
        GetGroupTabReq.Builder r0 = new GetGroupTabReq.Builder();
        r0.page(r7);
        c0 r9 = s();
        if (r9 == null) goto L5;
        r0.longitude(Double.valueOf(r9.d())).latitude(Double.valueOf(r9.c())).city(r9.a()).country(r9.b());
    L5:
        r0.first_city_time(Long.valueOf(r())).tab_id(Long.valueOf(r5));
        String r6 = d1.p("key_deep_link", "");
        Intrinsics.checkNotNullExpressionValue(r6, "deepLink");
        if (r6.length() <= 0) goto L8;
        boolean r10 = true;
    L9:
        if (r10 == true) goto L16;
    L14:
        r.o().M(r0.build(), new b(r8));
        return;
    L16:
        DeeplinkInfo.Builder r11 = new DeeplinkInfo.Builder();     // Catch: Exception -> L12
        r11.url = r6;     // Catch: Exception -> L12
        r0.deeplink = r11.build();     // Catch: Exception -> L12
    L12:
        e = move-exception;
        m.e("DiscoveryGroupRequestManager", e);
        goto L14
    L8:
        r10 = false;
        goto L9
    }
}
