package com.yy.hiyo.channel.component.profile.fanslv;

import androidx.lifecycle.t;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.b0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.mvp.base.callback.k;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.fans.FansNotify;
import net.ihago.money.api.fans.GetLvConfsReq;
import net.ihago.money.api.fans.GetLvConfsRes;
import net.ihago.money.api.fans.GetTypeConfsReq;
import net.ihago.money.api.fans.GetTypeConfsRes;
import net.ihago.money.api.fans.GetWearingFansGroupInfoReq;
import net.ihago.money.api.fans.GetWearingFansGroupInfoRes;
import net.ihago.money.api.fans.GroupInfo;
import net.ihago.money.api.fans.LvConf;
import net.ihago.money.api.fans.TypeConf;
import net.ihago.money.api.fans.Uri;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FansLvPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a m = null;

    @NotNull
    private final Map<Integer, Map<Integer, t<com.yy.hiyo.channel.component.profile.fanslv.a>>> h;

    @NotNull
    private final List<com.yy.hiyo.channel.component.profile.fanslv.a.C1332a> i;

    @NotNull
    private final List<com.yy.hiyo.channel.component.profile.fanslv.a.b> j;

    @NotNull
    private b0 k;

    @NotNull
    private e l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b extends com.yy.hiyo.proto.callback.d<GetLvConfsRes> {
        final /* synthetic */ FansLvPresenter d;

        b(FansLvPresenter r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetLvConfsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetLvConfsRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.l(r5, r6, r8);
            FansLvPresenter.jf(this.d).clear();
            List<LvConf> r7 = r5.confs;
            if (r7 == null) goto L8;
            FansLvPresenter r9 = this.d;
            Iterator<T> r10 = r7.iterator();
        L6:
            if (r10.hasNext() == false) goto L8;
            LvConf r11 = (LvConf) r10.next();
            List r12 = FansLvPresenter.jf(r9);
            Integer r1 = r11.type_id;
            Intrinsics.checkNotNullExpressionValue(r1, "it.type_id");
            int r2 = r1.intValue();
            Integer r3 = r11.lv;
            Intrinsics.checkNotNullExpressionValue(r3, "it.lv");
            int r4 = r3.intValue();
            String r13 = r11.icon;
            Intrinsics.checkNotNullExpressionValue(r13, "it.icon");
            r12.add(new com.yy.hiyo.channel.component.profile.fanslv.a.C1332a(r2, r4, r13));
        L8:
            FansLvPresenter.lf(this.d);
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.hiyo.proto.callback.d<GetTypeConfsRes> {
        final /* synthetic */ FansLvPresenter d;

        c(FansLvPresenter r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetTypeConfsRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetTypeConfsRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, CrashHianalyticsData.MESSAGE);
            super.l(r5, r6, r8);
            FansLvPresenter.kf(this.d).clear();
            List<TypeConf> r7 = r5.confs;
            if (r7 == null) goto L8;
            FansLvPresenter r9 = this.d;
            Iterator<T> r10 = r7.iterator();
        L6:
            if (r10.hasNext() == false) goto L8;
            TypeConf r11 = (TypeConf) r10.next();
            List r12 = FansLvPresenter.kf(r9);
            Integer r1 = r11.type_id;
            Intrinsics.checkNotNullExpressionValue(r1, "it.type_id");
            int r2 = r1.intValue();
            String r3 = r11.url;
            Intrinsics.checkNotNullExpressionValue(r3, "it.url");
            Boolean r13 = r11.is_only_show;
            Intrinsics.checkNotNullExpressionValue(r13, "it.is_only_show");
            r12.add(new com.yy.hiyo.channel.component.profile.fanslv.a.b(r2, r3, r13.booleanValue()));
        L8:
            FansLvPresenter.lf(this.d);
        }
    }

    @SourceDebugExtension
    public static final class d extends com.yy.hiyo.proto.callback.d<GetWearingFansGroupInfoRes> {
        final /* synthetic */ FansLvPresenter d;
        final /* synthetic */ long f;
        final /* synthetic */ com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.fanslv.b> g;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;
            final /* synthetic */ int b;
            final /* synthetic */ String c;

            public a(com.yy.appbase.callback.b r1, int r2, String r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.appbase.callback.b r0 = this.a;
                if (r0 == null) goto L6;
                r0.W8(this.b, this.c, new Object[0]);
                return;
            }
        }

        @SourceDebugExtension
        public static final class b implements Runnable {
            final /* synthetic */ com.yy.appbase.callback.b a;

            public b(com.yy.appbase.callback.b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public final void run() {
                com.yy.appbase.callback.b r0 = this.a;
                if (r0 == null) goto L6;
                r0.W8(0, "", new Object[0]);
                return;
            }
        }

        d(FansLvPresenter r1, long r2, com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.fanslv.b> r4) {
            this.d = r1;
            this.f = r2;
            this.g = r4;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            u.X(new a(this.g, r4, r3), 0);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            u.X(new b(this.g), 0);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetWearingFansGroupInfoRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetWearingFansGroupInfoRes r2, long r3, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r2, CrashHianalyticsData.MESSAGE);
            super.l(r2, r3, r5);
            FansLvPresenter r4 = this.d;
            GroupInfo r6 = r2.group_info;
            Intrinsics.checkNotNullExpressionValue(r6, "message.group_info");
            com.yy.hiyo.channel.component.profile.fanslv.b r7 = FansLvPresenter.mf(r4, r6, this.f);
            com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.fanslv.b> r8 = this.g;
            if (r8 == null) goto L6;
            r8.O1(r7, new Object[0]);
            return;
        }
    }

    public static final class e implements f<FansNotify> {
        final /* synthetic */ FansLvPresenter a;

        e(FansLvPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull FansNotify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            if (r4.getUriValue() != Uri.UriWearingUpdated.getValue()) goto L6;
            m.l("FansLvPresenter", "onNotify", new Object[0]);
            FansLvPresenter r0 = this.a;
            GroupInfo r5 = r4.group_info;
            Intrinsics.checkNotNullExpressionValue(r5, "notify.group_info");
            FansLvPresenter.mf(r0, r5, com.yy.appbase.account.b.n());
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.fans";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((FansNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        m = new a(null);
    }

    public FansLvPresenter() {
        this.h = new LinkedHashMap();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new b0();
        this.l = new e(this);
    }

    public static final /* synthetic */ List jf(FansLvPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ List kf(FansLvPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ void lf(FansLvPresenter r0) {
        r0.sf();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.component.profile.fanslv.b mf(FansLvPresenter r0, GroupInfo r1, long r2) {
        return r0.tf(r1, r2);
    }

    private final void pf() {
        GetLvConfsReq r0 = new GetLvConfsReq.Builder().build();
        r.o().M(r0, k.r(this, new b(this)));
    }

    private final void qf() {
        GetTypeConfsReq r0 = new GetTypeConfsReq.Builder().build();
        r.o().M(r0, k.r(this, new c(this)));
    }

    private final void sf() {
        Iterator<T> r0 = this.i.iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        com.yy.hiyo.channel.component.profile.fanslv.a.C1332a r1 = (com.yy.hiyo.channel.component.profile.fanslv.a.C1332a) r0.next();
        Iterator<T> r2 = this.j.iterator();
    L7:
        if (r2.hasNext() == false) goto L4;
        com.yy.hiyo.channel.component.profile.fanslv.a.b r3 = (com.yy.hiyo.channel.component.profile.fanslv.a.b) r2.next();
        if (r1.c() != r3.b()) goto L7;
        nf(r1.b(), r1.c()).q(new com.yy.hiyo.channel.component.profile.fanslv.a(r1, r3));
        m.l("FansLvPresenter", "updateCacheFansGroupMap it: " + r1 + " type:" + r3, new Object[0]);
        goto L4
    }

    private final com.yy.hiyo.channel.component.profile.fanslv.b tf(GroupInfo r12, long r13) {
        m.l("FansLvPresenter", "updateFansGroupData type_id:" + r12.type_id + ", lv:" + r12.lv, new Object[0]);
        Integer r1 = r12.type_id;
        Intrinsics.checkNotNullExpressionValue(r1, "data.type_id");
        int r4 = r1.intValue();
        Long r2 = r12.anchor_id;
        Intrinsics.checkNotNullExpressionValue(r2, "data.anchor_id");
        long r5 = r2.longValue();
        Integer r3 = r12.lv;
        Intrinsics.checkNotNullExpressionValue(r3, "data.lv");
        int r7 = r3.intValue();
        String r8 = r12.name;
        Intrinsics.checkNotNullExpressionValue(r8, "data.name");
        Integer r6 = r12.lv;
        Intrinsics.checkNotNullExpressionValue(r6, "data.lv");
        int r9 = r6.intValue();
        Integer r10 = r12.type_id;
        Intrinsics.checkNotNullExpressionValue(r10, "data.type_id");
        com.yy.hiyo.channel.component.profile.fanslv.b r0 = new com.yy.hiyo.channel.component.profile.fanslv.b(r4, r5, r7, r8, nf(r9, r10.intValue()));
        if (r13 != com.yy.appbase.account.b.n()) goto L5;
        this.k.a(r12.anchor_id);
        b0 r14 = this.k;
        Integer r15 = r12.type_id;
        Intrinsics.checkNotNullExpressionValue(r15, "data.type_id");
        r14.d(r15.intValue());
        b0 r16 = this.k;
        Integer r17 = r12.lv;
        Intrinsics.checkNotNullExpressionValue(r17, "data.lv");
        r16.b(r17.intValue());
        this.k.c(r12.name);
    L5:
        return r0;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L5;
        pf();
        qf();
        rf(com.yy.appbase.account.b.n(), null);
    L5:
        r.o().B(this.l);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r2) {
        super.la(r2);
        r.o().S(this.l);
    }

    @NotNull
    public final t<com.yy.hiyo.channel.component.profile.fanslv.a> nf(int r4, int r5) {
        if (this.h.get(Integer.valueOf(r4)) != null) goto L5;
        Integer r0 = Integer.valueOf(r4);
        this.h.put(r0, new LinkedHashMap());
    L5:
        Map<Integer, t<com.yy.hiyo.channel.component.profile.fanslv.a>> r1 = this.h.get(Integer.valueOf(r4));
        if (r1 == null) goto L8;
        t<com.yy.hiyo.channel.component.profile.fanslv.a> r2 = r1.get(Integer.valueOf(r5));
    L9:
        if (r2 != null) goto L12;
        t<com.yy.hiyo.channel.component.profile.fanslv.a> r3 = new t();
        Integer r6 = Integer.valueOf(r5);
        Map<Integer, t<com.yy.hiyo.channel.component.profile.fanslv.a>> r7 = this.h.get(Integer.valueOf(r4));
        Intrinsics.e(r7);
        r7.put(r6, r3);
        return r3;
    L12:
        return r2;
    L8:
        r2 = null;
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        r.o().S(this.l);
    }

    public final void rf(long r4, @Nullable com.yy.appbase.callback.b<com.yy.hiyo.channel.component.profile.fanslv.b> r6) {
        GetWearingFansGroupInfoReq r0 = new GetWearingFansGroupInfoReq.Builder().uid(Long.valueOf(r4)).build();
        r.o().M(r0, k.r(this, new d(this, r4, r6)));
    }
}
