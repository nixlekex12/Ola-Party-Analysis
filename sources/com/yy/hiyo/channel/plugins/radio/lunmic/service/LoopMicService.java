package com.yy.hiyo.channel.plugins.radio.lunmic.service;

import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.plugins.radio.lunmic.data.LoopMicModuleData;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.carousel.CloseShowReq;
import net.ihago.channel.srv.carousel.CloseShowRes;
import net.ihago.channel.srv.carousel.GetAnchorQueueReq;
import net.ihago.channel.srv.carousel.GetAnchorQueueRes;
import net.ihago.channel.srv.carousel.GetAnchorWaitCountReq;
import net.ihago.channel.srv.carousel.GetAnchorWaitCountRes;
import net.ihago.channel.srv.carousel.GetRoleReq;
import net.ihago.channel.srv.carousel.GetRoleRes;
import net.ihago.channel.srv.carousel.JoinAnchorQueueReq;
import net.ihago.channel.srv.carousel.JoinAnchorQueueRes;
import net.ihago.channel.srv.carousel.KickOffAnchorQueueReq;
import net.ihago.channel.srv.carousel.KickOffAnchorQueueRes;
import net.ihago.channel.srv.carousel.LeaveAnchorQueueReq;
import net.ihago.channel.srv.carousel.LeaveAnchorQueueRes;
import net.ihago.channel.srv.carousel.SortAnchorQueueReq;
import net.ihago.channel.srv.carousel.SortAnchorQueueRes;
import net.ihago.channel.srv.carousel.StartShowReq;
import net.ihago.channel.srv.carousel.StartShowRes;
import net.ihago.channel.srv.mgr.WearingInfo;
import net.ihago.money.api.medal.GetWearingInfosReq;
import net.ihago.money.api.medal.GetWearingInfosRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class LoopMicService implements com.yy.hiyo.channel.plugins.radio.lunmic.service.c {

    @NotNull
    private final kotlin.j a;

    @NotNull
    private final kotlin.j b;

    public static final class a extends k<JoinAnchorQueueRes> {
        final /* synthetic */ Function2<Long, String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function2<? super Long, ? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((JoinAnchorQueueRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("LoopMicModule_LoopMicService", "addQueue onError: " + r4 + ", " + r5, new Object[0]);
            Function2<Long, String, Unit> r0 = this.g;
            if (r0 == null) goto L6;
            r0.invoke(Long.valueOf(r5), r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((JoinAnchorQueueRes) r1, r2, r4);
        }

        public void x(@NotNull JoinAnchorQueueRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == false) goto L5;
            m.d("LoopMicModule_LoopMicService", "addQueue success", new Object[0]);
        L5:
            Function2<Long, String, Unit> r5 = this.g;
            if (r5 == null) goto L9;
            r5.invoke(Long.valueOf(r4), r6);
            return;
        }
    }

    public static final class b extends k<GetAnchorWaitCountRes> {
        final /* synthetic */ LoopMicService g;
        final /* synthetic */ String h;
        final /* synthetic */ n<Long, String, Long, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        b(LoopMicService r1, String r2, n<? super Long, ? super String, ? super Long, Unit> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetAnchorWaitCountRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("LoopMicModule_LoopMicService", "reqWaitingCount onError: " + r4 + ", " + r5, new Object[0]);
            n<Long, String, Long, Unit> r0 = this.i;
            if (r0 == null) goto L6;
            r0.invoke(Long.valueOf(r5), r4, 0L);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetAnchorWaitCountRes) r1, r2, r4);
        }

        public void x(@NotNull GetAnchorWaitCountRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, "res");
            super.w(r6, r7, r9);
            if (r.u(r7) == true) goto L5;
            m.d("LoopMicModule_LoopMicService", "reqWaitingCount onError: " + r6 + ", " + r7, new Object[0]);
        L6:
            n<Long, String, Long, Unit> r0 = this.i;
            if (r0 == null) goto L10;
            Long r8 = Long.valueOf(r7);
            Long r10 = r6.count;
            Intrinsics.checkNotNullExpressionValue(r10, "res.count");
            r0.invoke(r8, r9, r10);
            return;
        L10:
            return;
        L5:
            LoopMicService r1 = this.g;
            String r2 = this.h;
            Long r3 = r6.count;
            Intrinsics.checkNotNullExpressionValue(r3, "res.count");
            r1.Dx(r2, r3.longValue());
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class c extends k<GetWearingInfosRes> {
        final /* synthetic */ Function1<List<WearingInfo>, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        c(Function1<? super List<WearingInfo>, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetWearingInfosRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.g.invoke(null);
            m.l("LoopMicModule_LoopMicService", "GetWearingInfosReq error code=" + r4 + ", reason=" + r3, new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetWearingInfosRes) r1, r2, r4);
        }

        public void x(@NotNull GetWearingInfosRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            ArrayList r0 = new ArrayList();
            List<net.ihago.money.api.medal.WearingInfo> r7 = r5.infos;
            if (r7 == null) goto L8;
            Iterator<T> r9 = r7.iterator();
        L6:
            if (r9.hasNext() == false) goto L8;
            net.ihago.money.api.medal.WearingInfo r1 = (net.ihago.money.api.medal.WearingInfo) r9.next();
            WearingInfo r2 = new WearingInfo.Builder().uid(r1.uid).medal_ids(r1.medal_ids).build();
            Intrinsics.checkNotNullExpressionValue(r2, "channelWearInfo");
            r0.add(r2);
        L8:
            this.g.invoke(r0);
            if (r.u(r6) == true) goto L13;
            m.l("LoopMicModule_LoopMicService", "GetWearingInfosReq error code=" + r6 + ", reason=" + r8, new Object[0]);
            return;
        }
    }

    public static final class d extends k<LeaveAnchorQueueRes> {
        final /* synthetic */ Function2<Long, String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super Long, ? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((LeaveAnchorQueueRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("LoopMicModule_LoopMicService", "quitQueue onError: " + r4 + ", " + r5, new Object[0]);
            Function2<Long, String, Unit> r0 = this.g;
            if (r0 == null) goto L6;
            r0.invoke(Long.valueOf(r5), r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((LeaveAnchorQueueRes) r1, r2, r4);
        }

        public void x(@NotNull LeaveAnchorQueueRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == true) goto L5;
            m.d("LoopMicModule_LoopMicService", "quitQueue onError: " + r3 + ", " + r4, new Object[0]);
        L5:
            Function2<Long, String, Unit> r5 = this.g;
            if (r5 == null) goto L9;
            r5.invoke(Long.valueOf(r4), r6);
            return;
        }
    }

    public static final class e extends k<SortAnchorQueueRes> {
        final /* synthetic */ Function2<Long, String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super Long, ? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SortAnchorQueueRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("LoopMicModule_LoopMicService", "realignQueue onError: " + r4 + ", " + r5, new Object[0]);
            Function2<Long, String, Unit> r0 = this.g;
            if (r0 == null) goto L6;
            r0.invoke(Long.valueOf(r5), r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SortAnchorQueueRes) r1, r2, r4);
        }

        public void x(@NotNull SortAnchorQueueRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == true) goto L5;
            m.d("LoopMicModule_LoopMicService", "realignQueue onError: " + r3 + ", " + r4, new Object[0]);
        L5:
            Function2<Long, String, Unit> r5 = this.g;
            if (r5 == null) goto L9;
            r5.invoke(Long.valueOf(r4), r6);
            return;
        }
    }

    public static final class f extends k<KickOffAnchorQueueRes> {
        final /* synthetic */ Function2<Long, String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function2<? super Long, ? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((KickOffAnchorQueueRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("LoopMicModule_LoopMicService", "removeAnchor onError: " + r4 + ", " + r5, new Object[0]);
            Function2<Long, String, Unit> r0 = this.g;
            if (r0 == null) goto L6;
            r0.invoke(Long.valueOf(r5), r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((KickOffAnchorQueueRes) r1, r2, r4);
        }

        public void x(@NotNull KickOffAnchorQueueRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == true) goto L5;
            m.d("LoopMicModule_LoopMicService", "removeAnchor onError: " + r3 + ", " + r4, new Object[0]);
        L5:
            Function2<Long, String, Unit> r5 = this.g;
            if (r5 == null) goto L9;
            r5.invoke(Long.valueOf(r4), r6);
            return;
        }
    }

    public static final class g extends k<GetRoleRes> {
        final /* synthetic */ LoopMicService g;
        final /* synthetic */ String h;
        final /* synthetic */ n<Long, String, Boolean, Unit> i;

        /* JADX WARN: Multi-variable type inference failed */
        g(LoopMicService r1, String r2, n<? super Long, ? super String, ? super Boolean, Unit> r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRoleRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("LoopMicModule_LoopMicService", "reqCheckPermission onError: " + r4 + ", " + r5, new Object[0]);
            n<Long, String, Boolean, Unit> r0 = this.i;
            if (r0 == null) goto L6;
            r0.invoke(Long.valueOf(r5), r4, Boolean.FALSE);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRoleRes) r1, r2, r4);
        }

        public void x(@NotNull GetRoleRes r5, long r6, @Nullable String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            super.w(r5, r6, r8);
            if (r.u(r6) == true) goto L5;
            m.d("LoopMicModule_LoopMicService", "reqCheckPermission onError: " + r5 + ", " + r6, new Object[0]);
        L6:
            n<Long, String, Boolean, Unit> r0 = this.i;
            if (r0 == null) goto L10;
            Long r7 = Long.valueOf(r6);
            Boolean r9 = r5.is_anchor;
            Intrinsics.checkNotNullExpressionValue(r9, "res.is_anchor");
            r0.invoke(r7, r8, r9);
            return;
        L10:
            return;
        L5:
            LoopMicService r1 = this.g;
            String r2 = this.h;
            Boolean r3 = r5.is_anchor;
            Intrinsics.checkNotNullExpressionValue(r3, "res.is_anchor");
            r1.Kt(r2, r3.booleanValue());
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class h extends k<GetAnchorQueueRes> {
        final /* synthetic */ LoopMicService g;
        final /* synthetic */ String h;
        final /* synthetic */ boolean i;
        final /* synthetic */ n<Long, String, com.yy.hiyo.channel.plugins.radio.lunmic.data.b, Unit> j;

        /* JADX WARN: Multi-variable type inference failed */
        h(LoopMicService r1, String r2, boolean r3, n<? super Long, ? super String, ? super com.yy.hiyo.channel.plugins.radio.lunmic.data.b, Unit> r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 500;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetAnchorQueueRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("LoopMicModule_LoopMicService", "reqWaitingList onError: " + r4 + ", " + r5, new Object[0]);
            n<Long, String, com.yy.hiyo.channel.plugins.radio.lunmic.data.b, Unit> r0 = this.j;
            if (r0 == null) goto L6;
            r0.invoke(Long.valueOf(r5), r4, null);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetAnchorQueueRes) r1, r2, r4);
        }

        public void x(@NotNull GetAnchorQueueRes r12, long r13, @Nullable String r15) {
            Intrinsics.checkNotNullParameter(r12, "res");
            super.w(r12, r13, r15);
            com.yy.hiyo.channel.plugins.radio.lunmic.data.c r1 = null;
            if (r.u(r13) == false) goto L20;
            this.g.W2(this.h).setValue("kvo_cacheVersion", r12.version);
            if (this.i == false) goto L7;
            LoopMicService.c(this.g, this.h, r12, r13, r15, this.j);
        L19:
            this.g.Dx(this.h, r12.wait_anchors.size());
            return;
        L7:
            Long r0 = r12.show_anchor.uid;
            Intrinsics.checkNotNullExpressionValue(r0, "res.show_anchor.uid");
            if (r0.longValue() <= 0) goto L10;
            UserInfo r3 = r12.show_anchor;
            Intrinsics.checkNotNullExpressionValue(r3, "res.show_anchor");
            r1 = new com.yy.hiyo.channel.plugins.radio.lunmic.data.c(r3, null, false, false, 14, null);
        L10:
            ArrayList r2 = new ArrayList();
            List<UserInfo> r4 = r12.wait_anchors;
            Intrinsics.checkNotNullExpressionValue(r4, "res.wait_anchors");
            if ((!r4.isEmpty()) == false) goto L16;
            List<UserInfo> r5 = r12.wait_anchors;
            Intrinsics.checkNotNullExpressionValue(r5, "res.wait_anchors");
            Iterator<T> r6 = r5.iterator();
        L14:
            if (r6.hasNext() == false) goto L16;
            UserInfo r7 = (UserInfo) r6.next();
            Intrinsics.checkNotNullExpressionValue(r7, "it");
            r2.add(new com.yy.hiyo.channel.plugins.radio.lunmic.data.c(r7, null, false, false, 14, null));
        L16:
            com.yy.hiyo.channel.plugins.radio.lunmic.data.b r8 = new com.yy.hiyo.channel.plugins.radio.lunmic.data.b(r1, r2);
            this.g.W2(this.h).getWaitingAnchors().d(r2);
            n<Long, String, com.yy.hiyo.channel.plugins.radio.lunmic.data.b, Unit> r9 = this.j;
            if (r9 == null) goto L19;
            r9.invoke(Long.valueOf(r13), r15, r8);
            goto L19
        L20:
            m.d("LoopMicModule_LoopMicService", "reqWaitingList onError: " + r12 + ", " + r13, new Object[0]);
            n<Long, String, com.yy.hiyo.channel.plugins.radio.lunmic.data.b, Unit> r14 = this.j;
            if (r14 == null) goto L26;
            r14.invoke(Long.valueOf(r13), r15, null);
            return;
        }
    }

    public static final class i extends k<StartShowRes> {
        final /* synthetic */ Function2<Long, String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        i(Function2<? super Long, ? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((StartShowRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("LoopMicModule_LoopMicService", "startLive onError: " + r4 + ", " + r5, new Object[0]);
            Function2<Long, String, Unit> r0 = this.g;
            if (r0 == null) goto L6;
            r0.invoke(Long.valueOf(r5), r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((StartShowRes) r1, r2, r4);
        }

        public void x(@NotNull StartShowRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == true) goto L5;
            m.d("LoopMicModule_LoopMicService", "startLive onError: " + r3 + ", " + r4, new Object[0]);
        L5:
            Function2<Long, String, Unit> r5 = this.g;
            if (r5 == null) goto L9;
            r5.invoke(Long.valueOf(r4), r6);
            return;
        }
    }

    public static final class j extends k<CloseShowRes> {
        final /* synthetic */ Function2<Long, String, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        j(Function2<? super Long, ? super String, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CloseShowRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r4, int r5) {
            super.u(r4, r5);
            m.d("LoopMicModule_LoopMicService", "stopLive onError: " + r4 + ", " + r5, new Object[0]);
            Function2<Long, String, Unit> r0 = this.g;
            if (r0 == null) goto L6;
            r0.invoke(Long.valueOf(r5), r4);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CloseShowRes) r1, r2, r4);
        }

        public void x(@NotNull CloseShowRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == true) goto L5;
            m.d("LoopMicModule_LoopMicService", "stopLive onError: " + r3 + ", " + r4, new Object[0]);
        L5:
            Function2<Long, String, Unit> r5 = this.g;
            if (r5 == null) goto L9;
            r5.invoke(Long.valueOf(r4), r6);
            return;
        }
    }

    public LoopMicService() {
        this.a = kotlin.k.b(LoopMicService$mData$2.INSTANCE);
        this.b = kotlin.k.b(new LoopMicService$anchorScheduleService$2(this));
    }

    public static final /* synthetic */ List b(LoopMicService r0, long r1, List r3) {
        return r0.f(r1, r3);
    }

    public static final /* synthetic */ void c(LoopMicService r0, String r1, GetAnchorQueueRes r2, long r3, String r5, n r6) {
        r0.i(r1, r2, r3, r5, r6);
    }

    private final com.yy.hiyo.channel.plugins.radio.lunmic.service.a d() {
        return (com.yy.hiyo.channel.plugins.radio.lunmic.service.a) this.b.getValue();
    }

    private final LinkedHashMap<String, LoopMicModuleData> e() {
        return (LinkedHashMap) this.a.getValue();
    }

    private final List<Integer> f(long r5, List<WearingInfo> r7) {
        if (r7 == null) goto L13;
        Iterator<T> r8 = r7.iterator();
    L5:
        if (r8.hasNext() == false) goto L21;
        WearingInfo r0 = (WearingInfo) r8.next();
        Long r1 = r0.uid;
        if (r1 == null) goto L5;
        if (r5 != r1.longValue()) goto L5;
        return r0.medal_ids;
    L21:
        return null;
    L13:
        return null;
    }

    private final void h(List<Long> r3, Function1<? super List<WearingInfo>, Unit> r4) {
        GetWearingInfosReq r5 = new GetWearingInfosReq.Builder().uids(r3).build();
        r.o().M(r5, new c(r4));
    }

    /* JADX WARN: Type inference failed for: r2v10, types: [T, com.yy.hiyo.channel.plugins.radio.lunmic.data.c] */
    private final void i(final String r18, GetAnchorQueueRes r19, final long r20, final String r22, final n<? super Long, ? super String, ? super com.yy.hiyo.channel.plugins.radio.lunmic.data.b, Unit> r23) {
        final Ref$ObjectRef r1 = new Ref$ObjectRef();
        final ArrayList r3 = new ArrayList();
        ArrayList r9 = new ArrayList();
        Long r2 = r19.show_anchor.uid;
        Intrinsics.checkNotNullExpressionValue(r2, "res.show_anchor.uid");
        if (r2.longValue() <= 0) goto L5;
        UserInfo r11 = r19.show_anchor;
        Intrinsics.checkNotNullExpressionValue(r11, "res.show_anchor");
        r1.element = new com.yy.hiyo.channel.plugins.radio.lunmic.data.c(r11, null, false, false, 14, null);
        Long r4 = r19.show_anchor.uid;
        Intrinsics.checkNotNullExpressionValue(r4, "res.show_anchor.uid");
        r9.add(r4);
    L5:
        List<UserInfo> r0 = r19.wait_anchors;
        Intrinsics.checkNotNullExpressionValue(r0, "res.wait_anchors");
        int r5 = 0;
        Iterator<T> r6 = r0.iterator();
    L7:
        if (r6.hasNext() == false) goto L13;
        Object r7 = r6.next();
        int r8 = r5 + 1;
        if (r5 >= 0) goto L11;
        kotlin.collections.r.v();
    L11:
        UserInfo r10 = (UserInfo) r7;
        Intrinsics.checkNotNullExpressionValue(r10, "user");
        r3.add(new com.yy.hiyo.channel.plugins.radio.lunmic.data.c(r10, null, false, false, 14, null));
        Long r12 = r10.uid;
        Intrinsics.checkNotNullExpressionValue(r12, "user.uid");
        r9.add(r12);
        r5 = r8;
        goto L7
    L13:
        if (r9.isEmpty() == false) goto L18;
        W2(r18).getWaitingAnchors().clear();
        if (r23 == null) goto L23;
        r23.invoke(Long.valueOf(r20), r22, null);
    L23:
        return;
    L18:
        h(r9, new LoopMicService$reqWaitingList$4(r1, this, r3, r18, r23, r20, r22));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void Dx(@NotNull String r2, long r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        W2(r2).setValue("kvo_waitingCount", Long.valueOf(r3));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void J6(@NotNull String r2, @Nullable UserInfo r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        W2(r2).setValue("kvo_nextAnchor", r3);
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void Kt(@NotNull String r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CHANNEL_ID);
        W2(r2).setValue("kvo_isHasPermission", Boolean.valueOf(r3));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    @NotNull
    public com.yy.hiyo.channel.plugins.radio.lunmic.service.b LI() {
        return d();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public int NN(@NotNull String r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.Notification.CHANNEL_ID);
        Iterator<com.yy.hiyo.channel.plugins.radio.lunmic.data.c> r9 = W2(r8).getWaitingAnchors().iterator();
        int r0 = 0;
    L4:
        if (r9.hasNext() == false) goto L15;
        com.yy.hiyo.channel.plugins.radio.lunmic.data.c r1 = r9.next();
        int r2 = r0 + 1;
        if (r0 >= 0) goto L8;
        kotlin.collections.r.v();
    L8:
        Long r3 = r1.b().uid;
        long r4 = com.yy.appbase.account.b.n();
        if (r3 == null) goto L14;
        if (r3.longValue() != r4) goto L14;
        return r0;
    L14:
        r0 = r2;
        goto L4
    L15:
        return -1;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void Q0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        if (e().containsKey(r2) == false) goto L6;
        e().remove(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void Qu(@NotNull String r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        StartShowReq r0 = new StartShowReq.Builder().cid(r4).build();
        r.o().N(r4, r0, new i(r5));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    @NotNull
    public LoopMicModuleData W2(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        if (e().containsKey(r3) == true) goto L5;
        e().put(r3, new LoopMicModuleData());
    L5:
        LoopMicModuleData r4 = e().get(r3);
        Intrinsics.e(r4);
        return r4;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void Zg(long r2, @NotNull String r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        KickOffAnchorQueueReq r3 = new KickOffAnchorQueueReq.Builder().cid(r4).uid(Long.valueOf(r2)).build();
        r.o().N(r4, r3, new f(r5));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void eK(@NotNull String r4, @Nullable n<? super Long, ? super String, ? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        GetRoleReq r0 = new GetRoleReq.Builder().cid(r4).uid(Long.valueOf(com.yy.appbase.account.b.n())).build();
        r.o().N(r4, r0, new g(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void lE(@NotNull List<Long> r3, @NotNull String r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, "uids");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        SortAnchorQueueReq r6 = new SortAnchorQueueReq.Builder().cid(r4).version(W2(r4).getCacheVersion()).uids(r3).build();
        r.o().N(r4, r6, new e(r5));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void lk(@NotNull String r3, boolean r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        JoinAnchorQueueReq r6 = new JoinAnchorQueueReq.Builder().cid(r3).is_auto_show(Boolean.valueOf(r4)).build();
        r.o().N(r3, r6, new a(r5));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void pD(@NotNull String r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        LeaveAnchorQueueReq r0 = new LeaveAnchorQueueReq.Builder().cid(r4).build();
        r.o().N(r4, r0, new d(r5));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void pN(@NotNull String r4, @Nullable n<? super Long, ? super String, ? super Long, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        GetAnchorWaitCountReq r0 = new GetAnchorWaitCountReq.Builder().cid(r4).build();
        r.o().N(r4, r0, new b(this, r4, r5));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void ww(@NotNull String r4, @Nullable Function2<? super Long, ? super String, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        CloseShowReq r0 = new CloseShowReq.Builder().cid(r4).build();
        r.o().N(r4, r0, new j(r5));
    }

    @Override // com.yy.hiyo.channel.plugins.radio.lunmic.service.c
    public void xF(@NotNull String r4, boolean r5, @Nullable n<? super Long, ? super String, ? super com.yy.hiyo.channel.plugins.radio.lunmic.data.b, Unit> r6) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CHANNEL_ID);
        GetAnchorQueueReq r0 = new GetAnchorQueueReq.Builder().cid(r4).build();
        r.o().N(r4, r0, new h(this, r4, r5, r6));
    }
}
