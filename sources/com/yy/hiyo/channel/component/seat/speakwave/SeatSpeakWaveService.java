package com.yy.hiyo.channel.component.seat.speakwave;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.SeatData;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.speakwave.SeatSpeakWaveBean;
import com.yy.hiyo.channel.base.service.i1;
import com.yy.hiyo.proto.callback.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.micwave.CpEffect;
import net.ihago.money.api.micwave.EMicwaveBcType;
import net.ihago.money.api.micwave.EResourceType;
import net.ihago.money.api.micwave.GetMicwaveConfReq;
import net.ihago.money.api.micwave.GetMicwaveConfRsp;
import net.ihago.money.api.micwave.GetUserMicwaveReq;
import net.ihago.money.api.micwave.GetUserMicwaveRsp;
import net.ihago.money.api.micwave.MicwaveBcInfo;
import net.ihago.money.api.micwave.MicwaveConf;
import net.ihago.money.api.micwave.ResourceUrl;
import net.ihago.money.api.micwave.TakeOffMicwaveNotify;
import net.ihago.money.api.micwave.WearMicwaveNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class SeatSpeakWaveService extends com.yy.hiyo.channel.service.a implements i1 {

    @NotNull
    public static final a n = null;

    @NotNull
    private String d;

    @NotNull
    private final j f;

    @NotNull
    private final j g;
    private int h;
    private int i;

    @NotNull
    private final Map<Long, SeatSpeakWaveBean> j;

    @NotNull
    private final Map<Long, MicwaveConf> k;

    @NotNull
    private String l;

    @NotNull
    private final b m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements f<MicwaveBcInfo> {
        final /* synthetic */ SeatSpeakWaveService a;

        b(SeatSpeakWaveService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull MicwaveBcInfo r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            m.l("SeatSpeakWaveService", "uri: " + r4.uri, new Object[0]);
            Integer r0 = r4.uri;
            int r1 = EMicwaveBcType.TAKE_OFF.getValue();
            if (r0 != null) goto L6;
        L15:
            Integer r2 = r4.uri;
            int r3 = EMicwaveBcType.WEAR.getValue();
            if (r2 != null) goto L19;
        L21:
            Integer r5 = r4.uri;
            int r6 = EMicwaveBcType.SHOW_EFFECT.getValue();
            if (r5 != null) goto L25;
            return;
        L25:
            if (r5.intValue() != r6) goto L32;
            com.yy.hiyo.cp.base.a r7 = (com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class);
            List<CpEffect> r8 = r4.cp_effect.info;
            Intrinsics.checkNotNullExpressionValue(r8, "notify.cp_effect.info");
            r7.h6(r8);
            return;
        L32:
            return;
        L19:
            if (r2.intValue() != r3) goto L21;
            SeatSpeakWaveService.ci(this.a, r4);
            return;
        L6:
            if (r0.intValue() != r1) goto L15;
            TakeOffMicwaveNotify r9 = r4.take_off_info;
            if (r9 == null) goto L29;
            List<Long> r10 = r9.uids;
            if (r10 == null) goto L30;
            SeatSpeakWaveService r11 = this.a;
            Iterator<T> r12 = r10.iterator();
        L13:
            if (r12.hasNext() == false) goto L34;
            Long r13 = (Long) r12.next();
            Intrinsics.checkNotNullExpressionValue(r13, "it");
            SeatSpeakWaveService.bi(r11, r13.longValue());
            goto L13
        L34:
            return;
        L30:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.micwave";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((MicwaveBcInfo) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.hiyo.proto.callback.d<GetMicwaveConfRsp> {
        final /* synthetic */ SeatSpeakWaveService d;

        c(SeatSpeakWaveService r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, @Nullable String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetMicwaveConfRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetMicwaveConfRsp r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            m.l("SeatSpeakWaveService", "reqConfig code " + r5 + " msgTip " + r7, new Object[0]);
            if (r.u(r5) == false) goto L19;
            SeatSpeakWaveService.Th(this.d).clear();
            List<MicwaveConf> r6 = r4.info;
            if (r6 == null) goto L12;
            SeatSpeakWaveService r8 = this.d;
            Iterator<T> r9 = r6.iterator();
        L8:
            if (r9.hasNext() == false) goto L12;
            MicwaveConf r10 = (MicwaveConf) r9.next();
            if (r10 == null) goto L8;
            Intrinsics.checkNotNullExpressionValue(r10, "it");
            Map r0 = SeatSpeakWaveService.Th(r8);
            Long r1 = r10.id;
            Intrinsics.checkNotNullExpressionValue(r1, "it.id");
            r0.put(r1, r10);
        L12:
            SeatSpeakWaveService r11 = this.d;
            String r12 = r4.version;
            Intrinsics.checkNotNullExpressionValue(r12, "message.version");
            SeatSpeakWaveService.Wh(r11, r12);
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<GetUserMicwaveRsp> {
        final /* synthetic */ SeatSpeakWaveService d;

        d(SeatSpeakWaveService r1) {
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
        public /* bridge */ /* synthetic */ void l(GetUserMicwaveRsp r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetUserMicwaveRsp r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            super.l(r3, r4, r6);
            StringBuilder r0 = new StringBuilder();
            r0.append("reqUserConfig code ");
            r0.append(r4);
            r0.append(" msgTip ");
            r0.append(r6);
            r0.append(" size:");
            Map<Long, Long> r7 = r3.info;
            if (r7 == null) goto L5;
            Integer r8 = Integer.valueOf(r7.size());
        L6:
            r0.append(r8);
            m.l("SeatSpeakWaveService", r0.toString(), new Object[0]);
            if (r.u(r4) == false) goto L18;
            Map<Long, Long> r5 = r3.info;
            if (r5 == null) goto L20;
            Set<Map.Entry<Long, Long>> r9 = r5.entrySet();
            if (r9 == null) goto L21;
            Iterator<Map.Entry<Long, Long>> r10 = r9.iterator();
            if (r10 == null) goto L22;
            SeatSpeakWaveService r11 = this.d;
        L16:
            if (r10.hasNext() == false) goto L23;
            SeatSpeakWaveService.Zh(r11, r10.next());
            goto L16
        L23:
            return;
        L22:
            return;
        L21:
            return;
        L20:
            return;
        L18:
            return;
        L5:
            r8 = null;
            goto L6
        }
    }

    static {
        n = new a(null);
    }

    public SeatSpeakWaveService(@NotNull String r2, @NotNull com.yy.hiyo.channel.base.service.j r3) {
        Intrinsics.checkNotNullParameter(r2, "mChannelId");
        Intrinsics.checkNotNullParameter(r3, "channel");
        super(r3);
        this.d = r2;
        this.f = k.b(new SeatSpeakWaveService$kvoBinder$2(this));
        this.g = k.b(SeatSpeakWaveService$seatSpeakWaveBean$2.INSTANCE);
        this.i = -1;
        this.j = new LinkedHashMap();
        this.k = new LinkedHashMap();
        this.l = "";
        b r4 = new b(this);
        this.m = r4;
        fi().d(r3.T2().g6());
        r.o().B(r4);
        p0();
    }

    public static /* synthetic */ void Nh(SeatSpeakWaveService r0) {
        gi(r0);
    }

    public static final /* synthetic */ Map Th(SeatSpeakWaveService r0) {
        return r0.k;
    }

    public static final /* synthetic */ void Wh(SeatSpeakWaveService r0, String r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void Zh(SeatSpeakWaveService r0, Map.Entry r1) {
        r0.ki(r1);
    }

    public static final /* synthetic */ void bi(SeatSpeakWaveService r0, long r1) {
        r0.oi(r1);
    }

    public static final /* synthetic */ void ci(SeatSpeakWaveService r0, MicwaveBcInfo r1) {
        r0.si(r1);
    }

    private final com.yy.base.event.kvo.helper.a fi() {
        return (com.yy.base.event.kvo.helper.a) this.f.getValue();
    }

    private static final void gi(SeatSpeakWaveService r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.hi();
    }

    private final void hi() {
        ArrayList r0 = new ArrayList();
        List<m1> r1 = this.a.T2().g6().getSeatList();
        if (r1 == null) goto L10;
        Iterator<T> r2 = r1.iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        long r3 = ((m1) r2.next()).b;
        if (r3 <= 0) goto L6;
        r0.add(Long.valueOf(r3));
    L10:
        GetUserMicwaveReq r4 = new GetUserMicwaveReq.Builder().uids(r0).build();
        r.o().H(r4, new d(this));
    }

    private final void ki(Map.Entry<Long, Long> r6) {
        MicwaveConf r0 = Xd(r6.getValue().longValue());
        if (r0 == null) goto L32;
        List<ResourceUrl> r1 = r0.urls;
        if (r1 == null) goto L33;
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L18;
        Object r3 = r2.next();
        Integer r4 = ((ResourceUrl) r3).resource_type;
        int r5 = EResourceType.RESOURCE_SVGA.getValue();
        if (r4 != null) goto L13;
    L15:
        boolean r7 = false;
    L16:
        if (r7 == false) goto L8;
    L19:
        ResourceUrl r8 = (ResourceUrl) r3;
        if (r8 == null) goto L34;
        String r9 = r8.url;
        if (r9 == null) goto L35;
        m.l("SeatSpeakWaveService", "setWearData: " + r6, new Object[0]);
        SeatSpeakWaveBean r10 = C3(r6.getKey().longValue());
        if (r10 == null) goto L36;
        r10.setSvgaUrl(r9);
        r10.setCurrentStyle(2);
        return;
    L36:
        return;
    L35:
        return;
    L34:
        return;
    L13:
        if (r4.intValue() != r5) goto L15;
        r7 = true;
        goto L16
    L18:
        r3 = null;
        goto L19
    L33:
        return;
    }

    private final void oi(long r3) {
        SeatSpeakWaveBean r4 = this.j.get(Long.valueOf(r3));
        if (r4 == null) goto L10;
        m.l("SeatSpeakWaveService", "takeOff uid: " + r4, new Object[0]);
        r4.setSvgaUrl("");
        int r5 = this.i;
        if (r5 >= 0) goto L8;
        r5 = this.h;
    L8:
        r4.setCurrentStyle(r5);
        return;
    }

    private final void p0() {
        GetMicwaveConfReq r0 = new GetMicwaveConfReq.Builder().version(this.l).build();
        r.o().H(r0, new c(this));
    }

    private final void si(MicwaveBcInfo r2) {
        WearMicwaveNotify r3 = r2.wear_info;
        if (r3 == null) goto L13;
        Map<Long, Long> r4 = r3.info;
        if (r4 == null) goto L15;
        Set<Map.Entry<Long, Long>> r5 = r4.entrySet();
        if (r5 == null) goto L16;
        Iterator<Map.Entry<Long, Long>> r6 = r5.iterator();
        if (r6 != null) goto L11;
        return;
    L11:
        if (r6.hasNext() == false) goto L18;
        ki(r6.next());
        goto L11
    L18:
        return;
    L16:
        return;
    L15:
        return;
    }

    @Override // com.yy.hiyo.channel.base.service.i1
    @Nullable
    public SeatSpeakWaveBean C3(long r5) {
        m.l("SeatSpeakWaveService", "getDataByUid uid: " + r5, new Object[0]);
        if (r5 > 0) goto L7;
        return null;
    L7:
        if (this.j.containsKey(Long.valueOf(r5)) == true) goto L14;
        Map<Long, SeatSpeakWaveBean> r0 = this.j;
        Long r1 = Long.valueOf(r5);
        SeatSpeakWaveBean r2 = new SeatSpeakWaveBean();
        int r3 = this.i;
        if (r3 >= 0) goto L12;
        r3 = this.h;
    L12:
        r2.setCurrentStyle(r3);
        r0.put(r1, r2);
    L14:
        return this.j.get(Long.valueOf(r5));
    }

    @Override // com.yy.hiyo.channel.base.service.i1
    @Nullable
    public MicwaveConf Xd(long r2) {
        return this.k.get(Long.valueOf(r2));
    }

    @Override // com.yy.hiyo.channel.base.service.i1
    public void nH(int r4) {
        this.j.clear();
        this.i = -1;
        this.h = r4;
        u.X(new com.yy.hiyo.channel.component.seat.speakwave.a(this), 1000);
        m.l("SeatSpeakWaveService", "initDefaultWaveStyle styleType: " + r4, new Object[0]);
    }

    @Override // com.yy.hiyo.channel.base.service.i1
    public void oM() {
        m.l("SeatSpeakWaveService", "resetDefaultStyle defaultStyleType: " + this.h, new Object[0]);
        vN(this.h);
    }

    @Override // com.yy.hiyo.channel.service.a, com.yy.hiyo.channel.base.service.pluginservice.a, com.yy.hiyo.channel.base.service.f
    public void onDestroy() {
        super.onDestroy();
        this.h = 0;
        this.i = -1;
        fi().a();
        r.o().S(this.m);
    }

    @KvoMethodAnnotation(name = "isSeatChanged", sourceClass = SeatData.class, thread = 1)
    public final void onSeatChange(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        com.yy.base.event.kvo.e r9 = r8.t();
        Intrinsics.f(r9, "null cannot be cast to non-null type com.yy.hiyo.channel.base.bean.SeatData");
        List<Long> r10 = ((SeatData) r9).getSeatUidsList();
        LinkedHashMap r0 = new LinkedHashMap();
        Intrinsics.checkNotNullExpressionValue(r10, "seatUids");
        Iterator<T> r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L12;
        Long r1 = (Long) r11.next();
        Intrinsics.checkNotNullExpressionValue(r1, "it");
        if (r1.longValue() <= 0) goto L4;
        if (this.j.containsKey(r1) == false) goto L4;
        SeatSpeakWaveBean r2 = this.j.get(r1);
        if (r2 == null) goto L4;
        r0.put(r1, r2);
        goto L4
    L12:
        this.j.clear();
        this.j.putAll(r0);
    }

    @Override // com.yy.hiyo.channel.base.service.i1
    public void vN(int r5) {
        m.l("SeatSpeakWaveService", "updateAllWaveStyle styleType: " + r5, new Object[0]);
        this.i = r5;
        Iterator<Map.Entry<Long, SeatSpeakWaveBean>> r0 = this.j.entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L8;
        Map.Entry<Long, SeatSpeakWaveBean> r1 = r0.next();
        if (r1.getValue().getCurrentStyle() == 2) goto L4;
        r1.getValue().setCurrentStyle(r5);
        goto L4
    }
}
