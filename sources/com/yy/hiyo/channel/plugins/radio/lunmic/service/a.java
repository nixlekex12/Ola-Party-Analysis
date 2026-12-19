package com.yy.hiyo.channel.plugins.radio.lunmic.service;

import biz.UserInfo;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.CInterregion;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.AnchorScheduleInfo;
import com.yy.hiyo.proto.callback.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.carousel.ClientScheduleItem;
import net.ihago.channel.srv.carousel.ClientScheduleItemFlag;
import net.ihago.channel.srv.carousel.DetailScheduleItem;
import net.ihago.channel.srv.carousel.ECode;
import net.ihago.channel.srv.carousel.GetScheduleReq;
import net.ihago.channel.srv.carousel.GetScheduleRes;
import net.ihago.channel.srv.carousel.ScheduleItem;
import net.ihago.channel.srv.carousel.UpdateScheduleReq;
import net.ihago.channel.srv.carousel.UpdateScheduleRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a implements com.yy.hiyo.channel.plugins.radio.lunmic.service.b {

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.lunmic.service.c a;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.radio.lunmic.service.a$a, reason: collision with other inner class name */
    public static final class C1638a extends k<UpdateScheduleRes> {
        final /* synthetic */ Function1<Boolean, Unit> g;
        final /* synthetic */ a h;

        /* JADX WARN: Multi-variable type inference failed */
        C1638a(Function1<? super Boolean, Unit> r1, a r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((UpdateScheduleRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.d("AnchorScheduleService", "addSchedule onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            this.g.invoke(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((UpdateScheduleRes) r1, r2, r4);
        }

        public void x(@NotNull UpdateScheduleRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            m.l("AnchorScheduleService", "addSchedule code: %d, msgTip: %s", new Object[]{Long.valueOf(r4), r6});
            this.g.invoke(Boolean.valueOf(q(r4)));
            a.j(this.h, r4);
        }
    }

    public static final class b extends k<UpdateScheduleRes> {
        final /* synthetic */ Function1<Boolean, Unit> g;
        final /* synthetic */ a h;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Boolean, Unit> r1, a r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((UpdateScheduleRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.d("AnchorScheduleService", "deleteSchedule onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            this.g.invoke(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((UpdateScheduleRes) r1, r2, r4);
        }

        public void x(@NotNull UpdateScheduleRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            m.l("AnchorScheduleService", "deleteSchedule code: %d, msgTip: %s", new Object[]{Long.valueOf(r4), r6});
            this.g.invoke(Boolean.valueOf(q(r4)));
            a.j(this.h, r4);
        }
    }

    @SourceDebugExtension
    public static final class c extends k<GetScheduleRes> {
        final /* synthetic */ a g;
        final /* synthetic */ String h;

        c(a r1, String r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetScheduleRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.d("AnchorScheduleService", "fetchAnchorProgram onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            a.i(this.g).W2(this.h).getAnchorProgramList().clear();
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetScheduleRes) r1, r2, r4);
        }

        public void x(@NotNull GetScheduleRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            m.l("AnchorScheduleService", "fetchAnchorProgram code: %d, msgTip: %s, schedule size: %d", new Object[]{Long.valueOf(r4), r6, Integer.valueOf(r3.detail_schedule.size())});
            com.yy.base.event.kvo.list.a<AnchorScheduleInfo> r5 = a.i(this.g).W2(this.h).getAnchorProgramList();
            List<DetailScheduleItem> r7 = r3.detail_schedule;
            Intrinsics.checkNotNullExpressionValue(r7, "res.detail_schedule");
            a r8 = this.g;
            ArrayList r9 = new ArrayList(r.w(r7, 10));
            Iterator<T> r10 = r7.iterator();
        L4:
            if (r10.hasNext() == false) goto L6;
            DetailScheduleItem r0 = (DetailScheduleItem) r10.next();
            Intrinsics.checkNotNullExpressionValue(r0, "it");
            r9.add(a.f(r8, r0));
            goto L4
        L6:
            r5.d(r9);
        }
    }

    @SourceDebugExtension
    public static final class d extends k<GetScheduleRes> {
        final /* synthetic */ a g;
        final /* synthetic */ String h;

        d(a r1, String r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetScheduleRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.d("AnchorScheduleService", "fetchAnchorSchedule onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            a.i(this.g).W2(this.h).getAnchorProgramList().clear();
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetScheduleRes) r1, r2, r4);
        }

        public void x(@NotNull GetScheduleRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            m.l("AnchorScheduleService", "fetchAnchorSchedule code: %d, msgTip: %s, schedule size: %d, limit: %d", new Object[]{Long.valueOf(r4), r6, Integer.valueOf(r3.detail_schedule.size()), r3.page.limit});
            ArrayList r5 = new ArrayList();
            List<DetailScheduleItem> r7 = r3.detail_schedule;
            Intrinsics.checkNotNullExpressionValue(r7, "res.detail_schedule");
            a r8 = this.g;
            Iterator<T> r9 = r7.iterator();
        L4:
            if (r9.hasNext() == false) goto L6;
            DetailScheduleItem r0 = (DetailScheduleItem) r9.next();
            Intrinsics.checkNotNullExpressionValue(r0, "it");
            r5.addAll(a.g(r8, r0));
            goto L4
        L6:
            com.yy.hiyo.channel.plugins.radio.lunmic.data.a r10 = new com.yy.hiyo.channel.plugins.radio.lunmic.data.a((int) r3.page.limit.longValue(), r5);
            a.i(this.g).W2(this.h).setValue("kvo_anchorScheduleData", r10);
            a.h(this.g, this.h, r10);
        }
    }

    public static final class e extends k<UpdateScheduleRes> {
        final /* synthetic */ Function1<Boolean, Unit> g;
        final /* synthetic */ a h;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function1<? super Boolean, Unit> r1, a r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((UpdateScheduleRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            m.d("AnchorScheduleService", "updateSchedule onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            this.g.invoke(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((UpdateScheduleRes) r1, r2, r4);
        }

        public void x(@NotNull UpdateScheduleRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            m.l("AnchorScheduleService", "updateSchedule code: %d, msgTip: %s", new Object[]{Long.valueOf(r4), r6});
            this.g.invoke(Boolean.valueOf(q(r4)));
            a.j(this.h, r4);
        }
    }

    public a(@NotNull com.yy.hiyo.channel.plugins.radio.lunmic.service.c r2) {
        Intrinsics.checkNotNullParameter(r2, "parentService");
        this.a = r2;
    }

    public static final /* synthetic */ AnchorScheduleInfo f(a r0, DetailScheduleItem r1) {
        return r0.k(r1);
    }

    public static final /* synthetic */ List g(a r0, DetailScheduleItem r1) {
        return r0.l(r1);
    }

    public static final /* synthetic */ void h(a r0, String r1, com.yy.hiyo.channel.plugins.radio.lunmic.data.a r2) {
        r0.m(r1, r2);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.lunmic.service.c i(a r0) {
        return r0.a;
    }

    public static final /* synthetic */ void j(a r0, long r1) {
        r0.q(r1);
    }

    private final AnchorScheduleInfo k(DetailScheduleItem r13) {
        String r1 = r13.id;
        Intrinsics.checkNotNullExpressionValue(r1, "item.id");
        Long r0 = r13.uid;
        Intrinsics.checkNotNullExpressionValue(r0, "item.uid");
        long r2 = r0.longValue();
        UserInfo r4 = r13.uinfo;
        Intrinsics.checkNotNullExpressionValue(r4, "item.uinfo");
        Long r3 = r13.begin;
        Intrinsics.checkNotNullExpressionValue(r3, "item.begin");
        long r6 = r3.longValue();
        Long r14 = r13.end;
        Intrinsics.checkNotNullExpressionValue(r14, "item.end");
        return new AnchorScheduleInfo(r1, r2, r4, new com.yy.hiyo.channel.plugins.radio.lunmic.data.e(r6, r14.longValue()), null, 16, null);
    }

    private final List<AnchorScheduleInfo> l(DetailScheduleItem r17) {
        ArrayList r1 = new ArrayList();
        long r5 = 1000;
        long r2 = AnchorScheduleUtils.a.a(r17.begin.longValue() * r5);
    L3:
        Long r4 = r17.end;
        Intrinsics.checkNotNullExpressionValue(r4, "item.end");
        if (r2 >= r4.longValue()) goto L7;
        String r9 = r17.id;
        Intrinsics.checkNotNullExpressionValue(r9, "item.id");
        Long r8 = r17.uid;
        Intrinsics.checkNotNullExpressionValue(r8, "item.uid");
        long r10 = r8.longValue();
        UserInfo r12 = r17.uinfo;
        Intrinsics.checkNotNullExpressionValue(r12, "item.uinfo");
        Long r11 = r17.begin;
        Intrinsics.checkNotNullExpressionValue(r11, "item.begin");
        long r14 = r11.longValue();
        Long r13 = r17.end;
        Intrinsics.checkNotNullExpressionValue(r13, "item.end");
        r1.add(new AnchorScheduleInfo(r9, r10, r12, new com.yy.hiyo.channel.plugins.radio.lunmic.data.e(r14, r13.longValue()), new com.yy.hiyo.channel.plugins.radio.lunmic.data.d(r2)));
        r2 = AnchorScheduleUtils.a.m(r2 * r5);
        goto L3
    L7:
        if (r1.size() == 1) goto L9;
        m.l("AnchorScheduleService", "convertDetailScheduleItemList size: %d", new Object[]{Integer.valueOf(r1.size())});
    L9:
        return r1;
    }

    private final void m(String r8, com.yy.hiyo.channel.plugins.radio.lunmic.data.a r9) {
        long r0 = System.currentTimeMillis();
        com.yy.hiyo.channel.plugins.radio.lunmic.data.e r6 = new com.yy.hiyo.channel.plugins.radio.lunmic.data.e(r0 / ((long) 1000), AnchorScheduleUtils.a.b(r0));
        com.yy.base.event.kvo.list.a<AnchorScheduleInfo> r10 = this.a.W2(r8).getAnchorProgramList();
        List<AnchorScheduleInfo> r11 = r9.b(r0);
        if (r11 == null) goto L17;
        ArrayList r1 = new ArrayList();
        Iterator<T> r12 = r11.iterator();
    L6:
        if (r12.hasNext() == false) goto L10;
        Object r2 = r12.next();
        if (AnchorScheduleUtils.a.l(((AnchorScheduleInfo) r2).getTimeSection(), r6) == false) goto L6;
        r1.add(r2);
        goto L6
    L10:
        m.l("AnchorScheduleService", "filterTodayAnchor todayList.size: %d， section: %s", new Object[]{Integer.valueOf(r1.size()), r6});
        r10.d(r1);
        return;
    }

    private final CInterregion n(String r5) {
        CInterregion r1 = null;
        ArrayList<MyJoinChannelItem> r0 = ((l) ServiceManagerProxy.getService(l.class)).s7(null, false);
        if (r0 == null) goto L14;
        Iterator<T> r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        Object r3 = r2.next();
        if (Intrinsics.c(((MyJoinChannelItem) r3).cid, r5) == false) goto L6;
    L11:
        MyJoinChannelItem r4 = (MyJoinChannelItem) r3;
        if (r4 == null) goto L14;
        r1 = r4.region;
        goto L14
    L10:
        r3 = null;
    L14:
        if (r1 == null) goto L16;
        return r1;
    L16:
        return new CInterregion();
    }

    private final UpdateScheduleReq o(ClientScheduleItemFlag r6, String r7, long r8, List<com.yy.hiyo.channel.plugins.radio.lunmic.data.e> r10, String r11) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r12 = r10.iterator();
    L4:
        if (r12.hasNext() == false) goto L6;
        com.yy.hiyo.channel.plugins.radio.lunmic.data.e r1 = (com.yy.hiyo.channel.plugins.radio.lunmic.data.e) r12.next();
        ScheduleItem r2 = new ScheduleItem.Builder().cid(r7).uid(Long.valueOf(r8)).begin(Long.valueOf(r1.a())).end(Long.valueOf(r1.b())).id(r11).build();
        ClientScheduleItem r3 = new ClientScheduleItem.Builder().item(r2).flag(Integer.valueOf(r6.getValue())).build();
        Intrinsics.checkNotNullExpressionValue(r3, "clientItem");
        r0.add(r3);
        goto L4
    L6:
        CInterregion r9 = n(r7);
        UpdateScheduleReq r13 = new UpdateScheduleReq.Builder().region(r9.region).country(r9.countryCode).client_schedule(r0).build();
        Intrinsics.checkNotNullExpressionValue(r13, "Builder()\n            .r…ist)\n            .build()");
        return r13;
    }

    static /* synthetic */ UpdateScheduleReq p(a r7, ClientScheduleItemFlag r8, String r9, long r10, List r12, String r13, int r14, Object r15) {
        if ((r14 & 16) == 0) goto L6;
        r13 = "";
    L6:
        return r7.o(r8, r9, r10, r12, r13);
    }

    private final void q(long r4) {
        if (r4 != 0) goto L5;
        return;
    L5:
        int r5 = (int) r4;
        if (r5 != ECode.ERR_SCHEDULE_TIME_OVERLAP.getValue()) goto L10;
        int r6 = R.string.short_tips_repetition_time;
    L8:
        s(r6);
        return;
    L10:
        if (r5 != ECode.ERR_SCHEDULE_SHOWER_CONFLICT.getValue()) goto L13;
        r6 = R.string.short_tips_anchor_had_schedule;
        goto L8
    L13:
        if (r5 != ECode.ERR_SCHEDULE_EXPIRE.getValue()) goto L15;
        r6 = R.string.short_tips_anchor_had_out_date;
        goto L8
    L15:
        r6 = R.string.tips_unknown_error;
        goto L8
    }

    private final List<com.yy.hiyo.channel.plugins.radio.lunmic.data.e> r(List<com.yy.hiyo.channel.plugins.radio.lunmic.data.e> r12) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r13 = r12.iterator();
        long r3 = 0;
        long r5 = 0;
    L4:
        if (r13.hasNext() == false) goto L14;
        com.yy.hiyo.channel.plugins.radio.lunmic.data.e r7 = (com.yy.hiyo.channel.plugins.radio.lunmic.data.e) r13.next();
        if (r3 != 0) goto L10;
    L7:
        r3 = r7.a();
    L8:
        r5 = r7.b();
        goto L4
    L10:
        if (r5 == r7.a()) goto L8;
        r0.add(new com.yy.hiyo.channel.plugins.radio.lunmic.data.e(r3, r5));
        goto L7
    L14:
        if (r3 != 0) goto L16;
    L18:
        return r0;
    L16:
        if (r5 == 0) goto L18;
        r0.add(new com.yy.hiyo.channel.plugins.radio.lunmic.data.e(r3, r5));
        goto L18
    }

    private final void s(int r3) {
        ToastUtils.q(g.b, x0.k(r3), 0);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.b
    public void a(@NotNull String r11, long r12, @NotNull List<com.yy.hiyo.channel.plugins.radio.lunmic.data.e> r14, @NotNull Function1<? super Boolean, Unit> r15) {
        Intrinsics.checkNotNullParameter(r11, "cid");
        Intrinsics.checkNotNullParameter(r14, "selectedList");
        Intrinsics.checkNotNullParameter(r15, "callback");
        List<com.yy.hiyo.channel.plugins.radio.lunmic.data.e> r6 = r(r14);
        m.l("AnchorScheduleService", "addSchedule cid: %s, selected size: %d, mergeList.size: %d", new Object[]{r11, Integer.valueOf(r14.size()), Integer.valueOf(r6.size())});
        com.yy.hiyo.proto.r.o().N(r11, p(this, ClientScheduleItemFlag.CSIF_ADD, r11, r12, r6, null, 16, null), new C1638a(r15, this));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.b
    public void b(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        long r0 = System.currentTimeMillis();
        long r2 = r0 / ((long) 1000);
        long r1 = AnchorScheduleUtils.a.b(r0);
        m.l("AnchorScheduleService", "fetchAnchorProgram cid: %s, begin: %d, end: %s", new Object[]{r8, Long.valueOf(r2), Long.valueOf(r1)});
        CInterregion r4 = n(r8);
        com.yy.hiyo.proto.r.o().N(r8, new GetScheduleReq.Builder().cid(r8).region(r4.region).country(r4.countryCode).start_begin(Long.valueOf(r2)).start_end(Long.valueOf(r1)).build(), new c(this, r8));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.b
    public void c(@NotNull String r9, @NotNull AnchorScheduleInfo r10, @NotNull List<com.yy.hiyo.channel.plugins.radio.lunmic.data.e> r11, @NotNull Function1<? super Boolean, Unit> r12) {
        Intrinsics.checkNotNullParameter(r9, "cid");
        Intrinsics.checkNotNullParameter(r10, "info");
        Intrinsics.checkNotNullParameter(r11, "selectedList");
        Intrinsics.checkNotNullParameter(r12, "callback");
        List<com.yy.hiyo.channel.plugins.radio.lunmic.data.e> r6 = r(r11);
        m.l("AnchorScheduleService", "updateSchedule cid: %s, id: %s, selectedList: %d, mergeList.size: %d", new Object[]{r9, r10.getId(), Integer.valueOf(r11.size()), Integer.valueOf(r6.size())});
        com.yy.hiyo.proto.r.o().N(r9, o(ClientScheduleItemFlag.CSIF_UPDATE, r9, r10.getUid(), r6, r10.getId()), new e(r12, this));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.b
    public void d(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        m.l("AnchorScheduleService", "fetchAnchorSchedule cid: %s", new Object[]{r4});
        CInterregion r0 = n(r4);
        com.yy.hiyo.proto.r.o().N(r4, new GetScheduleReq.Builder().cid(r4).region(r0.region).country(r0.countryCode).build(), new d(this, r4));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.b
    public void e(@NotNull String r13, @NotNull AnchorScheduleInfo r14, @NotNull Function1<? super Boolean, Unit> r15) {
        Intrinsics.checkNotNullParameter(r13, "cid");
        Intrinsics.checkNotNullParameter(r14, "info");
        Intrinsics.checkNotNullParameter(r15, "callback");
        m.l("AnchorScheduleService", "deleteSchedule cid: %s, id: %s", new Object[]{r13, r14.getId()});
        com.yy.hiyo.proto.r.o().N(r13, o(ClientScheduleItemFlag.CSIF_DEL, r13, r14.getUid(), r.r(new com.yy.hiyo.channel.plugins.radio.lunmic.data.e[]{r14.getTimeSection()}), r14.getId()), new b(r15, this));
    }
}
