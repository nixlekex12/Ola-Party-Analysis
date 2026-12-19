package com.yy.hiyo.linkmic.data.model;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.t;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.hiyo.proto.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.AcceptJoinMicReq;
import net.ihago.channel.srv.mgr.AcceptJoinMicRes;
import net.ihago.channel.srv.mgr.AddJoinMicQueueReq;
import net.ihago.channel.srv.mgr.AddJoinMicQueueRes;
import net.ihago.channel.srv.mgr.ChangeJoinMicTypeReq;
import net.ihago.channel.srv.mgr.ChangeJoinMicTypeRes;
import net.ihago.channel.srv.mgr.ColseJoinMicReq;
import net.ihago.channel.srv.mgr.ColseJoinMicRes;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.channel.srv.mgr.GetJoinMicConfigReq;
import net.ihago.channel.srv.mgr.GetJoinMicConfigRes;
import net.ihago.channel.srv.mgr.GetJoinMicQueueReq;
import net.ihago.channel.srv.mgr.GetJoinMicQueueRes;
import net.ihago.channel.srv.mgr.GetJoinMicStatusReq;
import net.ihago.channel.srv.mgr.GetJoinMicStatusRes;
import net.ihago.channel.srv.mgr.GetOnlinesReq;
import net.ihago.channel.srv.mgr.GetOnlinesRes;
import net.ihago.channel.srv.mgr.InviteJoinMicReq;
import net.ihago.channel.srv.mgr.InviteJoinMicRes;
import net.ihago.channel.srv.mgr.JoinMicStatus;
import net.ihago.channel.srv.mgr.JoinMicType;
import net.ihago.channel.srv.mgr.RejectJoinMicReq;
import net.ihago.channel.srv.mgr.RejectJoinMicRes;
import net.ihago.channel.srv.mgr.RemoveJoinMicQueueReq;
import net.ihago.channel.srv.mgr.RemoveJoinMicQueueRes;
import net.ihago.channel.srv.mgr.SelectJoinMicQueueReq;
import net.ihago.channel.srv.mgr.SelectJoinMicQueueRes;
import net.ihago.channel.srv.mgr.SetJoinMicConfigReq;
import net.ihago.channel.srv.mgr.SetJoinMicConfigRes;
import net.ihago.channel.srv.mgr.WearingInfo;
import net.ihago.money.api.medal.GetWearingInfosReq;
import net.ihago.money.api.medal.GetWearingInfosRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LinkMicModelImpl implements com.yy.hiyo.linkmic.data.model.b {

    @NotNull
    public static final a o = null;

    @Nullable
    private WeakReference<androidx.lifecycle.n> a;

    @NotNull
    private final kotlin.j b;

    @NotNull
    private final kotlin.j c;

    @NotNull
    private final kotlin.j d;

    @NotNull
    private final kotlin.j e;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final List<Long> g;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Long> h;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Set<Long>> i;

    @NotNull
    private final com.yy.appbase.safelivedata.a<Long> j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final kotlin.j l;
    private long m;
    private long n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<SelectJoinMicQueueRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;
        final /* synthetic */ LinkMicModelImpl h;
        final /* synthetic */ String i;
        final /* synthetic */ long j;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function2<? super Integer, ? super String, Unit> r1, LinkMicModelImpl r2, String r3, long r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SelectJoinMicQueueRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            this.g.invoke(Integer.valueOf(r11), r10);
            LinkMicModelImpl.O(this.h, r11, r10, "SelectJoinMicQueueRes");
            com.yy.appbase.h.a.a("linkmic/selectJoinMicQueue", System.currentTimeMillis() - this.j, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SelectJoinMicQueueRes) r1, r2, r4);
        }

        public void x(@NotNull SelectJoinMicQueueRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, "res");
            super.w(r9, r10, r12);
            int r0 = (int) r10;
            this.g.invoke(Integer.valueOf(r0), r12);
            if (r.u(r10) == true) goto L7;
            LinkMicModelImpl.O(this.h, r0, r12, "SelectJoinMicQueueRes");
            if (r0 != ECode.JOIN_MIC_BALANCE_BELOW.getValue()) goto L7;
            LinkMicModelImpl.U(this.h, true, this.i);
        L7:
            com.yy.appbase.h.a.a("linkmic/selectJoinMicQueue", System.currentTimeMillis() - this.j, q(r10), r10);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<AcceptJoinMicRes> {
        final /* synthetic */ kotlin.jvm.functions.n<Integer, String, Long, Unit> g;
        final /* synthetic */ LinkMicModelImpl h;
        final /* synthetic */ String i;
        final /* synthetic */ long j;

        /* JADX WARN: Multi-variable type inference failed */
        c(kotlin.jvm.functions.n<? super Integer, ? super String, ? super Long, Unit> r1, LinkMicModelImpl r2, String r3, long r4) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r4;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((AcceptJoinMicRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            this.g.invoke(Integer.valueOf(r11), r10, 0L);
            LinkMicModelImpl.O(this.h, r11, r10, "AcceptJoinMicReq");
            com.yy.appbase.h.a.a("linkmic/acceptJoinMic", System.currentTimeMillis() - this.j, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((AcceptJoinMicRes) r1, r2, r4);
        }

        public void x(@NotNull AcceptJoinMicRes r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, "res");
            super.w(r8, r9, r11);
            kotlin.jvm.functions.n<Integer, String, Long, Unit> r0 = this.g;
            int r1 = (int) r9;
            Integer r2 = Integer.valueOf(r1);
            Long r3 = r8.price;
            Intrinsics.checkNotNullExpressionValue(r3, "res.price");
            r0.invoke(r2, r11, r3);
            if (r.u(r9) == true) goto L10;
            LinkMicModelImpl.O(this.h, r1, r11, "AcceptJoinMicReq");
            if (r1 != ECode.JOIN_MIC_BALANCE_BELOW.getValue()) goto L8;
            LinkMicModelImpl.U(this.h, false, this.i);
            goto L10
        L8:
            if (r1 != ECode.JOIN_MIC_PRICE_DIFFERENT.getValue()) goto L10;
            this.h.V().q(r8.price);
            ToastUtils.l(com.yy.base.g.b, R.string.tips_link_mic_pay_price_changed_error);
        L10:
            com.yy.appbase.h.a.a("linkmic/acceptJoinMic", System.currentTimeMillis() - this.j, q(r9), r9);
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<AddJoinMicQueueRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;
        final /* synthetic */ LinkMicModelImpl h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super Integer, ? super String, Unit> r1, LinkMicModelImpl r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((AddJoinMicQueueRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            this.g.invoke(Integer.valueOf(r11), r10);
            LinkMicModelImpl.O(this.h, r11, r10, "AddJoinMicQueueReq");
            com.yy.appbase.h.a.a("linkmic/addJoinMicQueue", System.currentTimeMillis() - this.i, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((AddJoinMicQueueRes) r1, r2, r4);
        }

        public void x(@NotNull AddJoinMicQueueRes r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, "res");
            super.w(r8, r9, r11);
            int r1 = (int) r9;
            this.g.invoke(Integer.valueOf(r1), r11);
            if (r.u(r9) == true) goto L7;
            LinkMicModelImpl.O(this.h, r1, r11, "AddJoinMicQueueReq");
            if (r1 != ECode.JOIN_MIC_PRICE_DIFFERENT.getValue()) goto L7;
            this.h.V().q(r8.price);
            ToastUtils.l(com.yy.base.g.b, R.string.tips_link_mic_pay_price_changed_error);
        L7:
            com.yy.appbase.h.a.a("linkmic/addJoinMicQueue", System.currentTimeMillis() - this.i, q(r9), r9);
            boolean r10 = com.yy.base.g.a;
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<RemoveJoinMicQueueRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;
        final /* synthetic */ LinkMicModelImpl h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function2<? super Integer, ? super String, Unit> r1, LinkMicModelImpl r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((RemoveJoinMicQueueRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            this.g.invoke(Integer.valueOf(r11), r10);
            LinkMicModelImpl.O(this.h, r11, r10, "RemoveJoinMicQueueReq");
            com.yy.appbase.h.a.a("linkmic/removeJoinMicQueue", System.currentTimeMillis() - this.i, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((RemoveJoinMicQueueRes) r1, r2, r4);
        }

        public void x(@NotNull RemoveJoinMicQueueRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            super.w(r10, r11, r13);
            int r0 = (int) r11;
            this.g.invoke(Integer.valueOf(r0), r13);
            if (r.u(r11) == true) goto L5;
            LinkMicModelImpl.O(this.h, r0, r13, "RemoveJoinMicQueueReq");
        L5:
            com.yy.appbase.h.a.a("linkmic/removeJoinMicQueue", System.currentTimeMillis() - this.i, q(r11), r11);
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<ChangeJoinMicTypeRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;
        final /* synthetic */ LinkMicModelImpl h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function2<? super Integer, ? super String, Unit> r1, LinkMicModelImpl r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ChangeJoinMicTypeRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            this.g.invoke(Integer.valueOf(r11), r10);
            LinkMicModelImpl.O(this.h, r11, r10, "ChangeJoinMicTypeReq");
            com.yy.appbase.h.a.a("linkmic/changeJoinMicType", System.currentTimeMillis() - this.i, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ChangeJoinMicTypeRes) r1, r2, r4);
        }

        public void x(@NotNull ChangeJoinMicTypeRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            super.w(r10, r11, r13);
            int r0 = (int) r11;
            this.g.invoke(Integer.valueOf(r0), r13);
            if (r.u(r11) == true) goto L5;
            LinkMicModelImpl.O(this.h, r0, r13, "ChangeJoinMicTypeReq");
        L5:
            com.yy.appbase.h.a.a("linkmic/changeJoinMicType", System.currentTimeMillis() - this.i, q(r11), r11);
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<ColseJoinMicRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;
        final /* synthetic */ LinkMicModelImpl h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        g(Function2<? super Integer, ? super String, Unit> r1, LinkMicModelImpl r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((ColseJoinMicRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            Function2<Integer, String, Unit> r0 = this.g;
            if (r0 == null) goto L5;
            r0.invoke(Integer.valueOf(r11), r10);
        L5:
            LinkMicModelImpl.O(this.h, r11, r10, "ColseJoinMicReq");
            com.yy.appbase.h.a.a("linkmic/closeJoinMic", System.currentTimeMillis() - this.i, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((ColseJoinMicRes) r1, r2, r4);
        }

        public void x(@NotNull ColseJoinMicRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            super.w(r10, r11, r13);
            Function2<Integer, String, Unit> r12 = this.g;
            if (r12 == null) goto L6;
            r12.invoke(Integer.valueOf((int) r11), r13);
        L6:
            if (r.u(r11) == true) goto L8;
            LinkMicModelImpl.O(this.h, (int) r11, r13, "ColseJoinMicReq");
        L8:
            com.yy.appbase.h.a.a("linkmic/closeJoinMic", System.currentTimeMillis() - this.i, q(r11), r11);
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<GetOnlinesRes> {
        final /* synthetic */ LinkMicModelImpl g;
        final /* synthetic */ boolean h;

        h(LinkMicModelImpl r1, boolean r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetOnlinesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r9, int r10) {
            super.u(r9, r10);
            LinkMicModelImpl.g0(this.g, new ArrayList(), true, this.h, true, null, 16, null);
            LinkMicModelImpl.O(this.g, r10, r9, "GetOnlinesReq");
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetOnlinesRes) r1, r2, r4);
        }

        public void x(@NotNull GetOnlinesRes r20, long r21, @Nullable String r23) {
            Intrinsics.checkNotNullParameter(r20, "res");
            super.w(r20, r21, r23);
            if (r.u(r21) == false) goto L12;
            r.d r2 = r.y(r20.page);
            Intrinsics.checkNotNullExpressionValue(r2, "obtainPage(res.page)");
            if (r2.d > 0) goto L7;
            r2.d = r20.uids.size();
        L7:
            LinkMicModelImpl.T(this.g, r2.a);
            LinkMicModelImpl r3 = this.g;
            LinkMicModelImpl.S(r3, LinkMicModelImpl.J(r3) + ((long) r20.uids.size()));
            List<Long> r4 = r20.uids;
            Intrinsics.checkNotNullExpressionValue(r4, "res.uids");
            List r6 = kotlin.collections.r.X0(r4);
            LinkMicModelImpl.R(this.g, r6);
            LinkMicModelImpl r5 = this.g;
            boolean r8 = this.h;
            if (LinkMicModelImpl.J(r5) >= r2.d) goto L10;
            boolean r9 = true;
        L11:
            LinkMicModelImpl.K(r5, r6, true, r8, r9, r20.uid_wears);
            return;
        L10:
            r9 = false;
            goto L11
        L12:
            LinkMicModelImpl.g0(this.g, new ArrayList(), true, this.h, true, null, 16, null);
            LinkMicModelImpl.O(this.g, (int) r21, r23, "GetOnlinesReq");
        }
    }

    public static final class i extends com.yy.hiyo.proto.callback.k<GetJoinMicConfigRes> {
        final /* synthetic */ LinkMicModelImpl g;
        final /* synthetic */ kotlin.jvm.functions.o<Boolean, List<Long>, Long, List<Long>, Unit> h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        i(LinkMicModelImpl r1, kotlin.jvm.functions.o<? super Boolean, ? super List<Long>, ? super Long, ? super List<Long>, Unit> r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetJoinMicConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            this.g.V().q(0L);
            this.h.invoke(Boolean.FALSE, null, 0L, kotlin.collections.r.m());
            LinkMicModelImpl.O(this.g, r11, r10, "GetJoinMicConfigReq");
            com.yy.appbase.h.a.a("linkmic/getJoinMicConfig", System.currentTimeMillis() - this.i, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetJoinMicConfigRes) r1, r2, r4);
        }

        public void x(@NotNull GetJoinMicConfigRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            super.w(r10, r11, r13);
            this.g.V().q(r10.price);
            kotlin.jvm.functions.o<Boolean, List<Long>, Long, List<Long>, Unit> r0 = this.h;
            Boolean r1 = r10.open;
            Intrinsics.checkNotNullExpressionValue(r1, "res.open");
            List<Long> r2 = r10.uids;
            Long r3 = r10.price;
            Intrinsics.checkNotNullExpressionValue(r3, "res.price");
            List<Long> r12 = r10.predefine_price;
            Intrinsics.checkNotNullExpressionValue(r12, "res.predefine_price");
            r0.invoke(r1, r2, r3, r12);
            if (r.u(r11) == true) goto L5;
            LinkMicModelImpl.O(this.g, (int) r11, r13, "SetJoinMicConfigReq");
        L5:
            com.yy.appbase.h.a.a("linkmic/getJoinMicConfig", System.currentTimeMillis() - this.i, q(r11), r11);
        }
    }

    public static final class j extends com.yy.hiyo.proto.callback.k<GetJoinMicQueueRes> {
        final /* synthetic */ LinkMicModelImpl g;
        final /* synthetic */ int h;
        final /* synthetic */ long i;

        j(LinkMicModelImpl r1, int r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 500;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetJoinMicQueueRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            LinkMicModelImpl.k0(this.g, this.h, true, null, 4, null);
            LinkMicModelImpl.O(this.g, r11, r10, "GetJoinMicQueueReq");
            com.yy.appbase.h.a.a("linkmic/getJoinMicQueue", System.currentTimeMillis() - this.i, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetJoinMicQueueRes) r1, r2, r4);
        }

        public void x(@NotNull GetJoinMicQueueRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, "res");
            super.w(r9, r10, r12);
            if (r.u(r10) == false) goto L5;
            LinkMicModelImpl.M(this.g, this.h, true, r9.uids);
        L6:
            boolean r11 = com.yy.base.g.a;
            com.yy.appbase.h.a.a("linkmic/getJoinMicQueue", System.currentTimeMillis() - this.i, q(r10), r10);
            return;
        L5:
            LinkMicModelImpl.k0(this.g, this.h, true, null, 4, null);
            LinkMicModelImpl.O(this.g, (int) r10, r12, "GetJoinMicQueueReq");
            goto L6
        }
    }

    public static final class k extends com.yy.hiyo.proto.callback.k<GetJoinMicStatusRes> {
        final /* synthetic */ LinkMicModelImpl g;
        final /* synthetic */ Function2<Long, com.yy.hiyo.linkmic.data.entity.e, Unit> h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        k(LinkMicModelImpl r1, Function2<? super Long, ? super com.yy.hiyo.linkmic.data.entity.e, Unit> r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetJoinMicStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r12, int r13) {
            super.u(r12, r13);
            LinkMicModelImpl.O(this.g, r13, r12, "GetJoinMicStatusReq");
            com.yy.hiyo.linkmic.data.entity.e r14 = new com.yy.hiyo.linkmic.data.entity.e(JoinMicStatus.JOIN_MIC_STATUS_NONE.getValue(), null, null, JoinMicType.JOIN_MIC_TYPE_NONE.getValue(), null, null, 48, null);
            LinkMicModelImpl.P(this.g, r14);
            Function2<Long, com.yy.hiyo.linkmic.data.entity.e, Unit> r0 = this.h;
            if (r0 == null) goto L5;
            r0.invoke(Long.valueOf(r13), r14);
        L5:
            com.yy.appbase.h.a.a("linkmic/getJoinMicStatus", System.currentTimeMillis() - this.i, false, r13);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetJoinMicStatusRes) r1, r2, r4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void x(@NotNull GetJoinMicStatusRes r12, long r13, @Nullable String r15) {
            Intrinsics.checkNotNullParameter(r12, CrashHianalyticsData.MESSAGE);
            super.w(r12, r13, r15);
            if (r.u(r13) == false) goto L20;
            com.yy.base.logger.m.l("LinkMicModelImpl", "getJoinMicStatus " + r12.status, new Object[0]);
            Integer r0 = r12.status;
            Intrinsics.checkNotNullExpressionValue(r0, "message.status");
            int r3 = r0.intValue();
            Long r4 = r12.anchor_uid;
            Long r5 = r12.join_uid;
            Integer r1 = r12.join_mic_type;
            Intrinsics.checkNotNullExpressionValue(r1, "message.join_mic_type");
            com.yy.hiyo.linkmic.data.entity.e r16 = new com.yy.hiyo.linkmic.data.entity.e(r3, r4, r5, r1.intValue(), null, r12.mic_seqid, 16, null);
            com.yy.hiyo.linkmic.data.entity.e r2 = (com.yy.hiyo.linkmic.data.entity.e) LinkMicModelImpl.I(this.g).f();
            if (r2 == null) goto L17;
            LinkMicModelImpl r6 = this.g;
            int r7 = r2.e();
            Integer r8 = r12.join_mic_type;
            if (r8 != null) goto L10;
        L11:
            Integer r9 = r12.join_mic_type;
            int r10 = JoinMicType.JOIN_MIC_TYPE_NONE.getValue();
            if (r9 != null) goto L15;
        L16:
            Long r11 = r12.anchor_uid;
            Intrinsics.checkNotNullExpressionValue(r11, "message.anchor_uid");
            long r14 = r11.longValue();
            Integer r17 = r12.join_mic_type;
            Intrinsics.checkNotNullExpressionValue(r17, "message.join_mic_type");
            r6.i(new com.yy.hiyo.linkmic.data.entity.b(r14, r17.intValue(), r12.join_uid));
            goto L17
        L15:
            if (r9.intValue() == r10) goto L17;
        L10:
            if (r7 != r8.intValue()) goto L11;
        L17:
            LinkMicModelImpl.P(this.g, r16);
            Function2<Long, com.yy.hiyo.linkmic.data.entity.e, Unit> r18 = this.h;
            if (r18 == null) goto L23;
            r18.invoke(Long.valueOf(r13), r16);
        L23:
            com.yy.appbase.h.a.a("linkmic/getJoinMicStatus", System.currentTimeMillis() - this.i, q(r13), r13);
            return;
        L20:
            LinkMicModelImpl.O(this.g, (int) r13, r15, "GetJoinMicStatusReq");
            com.yy.hiyo.linkmic.data.entity.e r19 = new com.yy.hiyo.linkmic.data.entity.e(JoinMicStatus.JOIN_MIC_STATUS_NONE.getValue(), null, null, JoinMicType.JOIN_MIC_TYPE_NONE.getValue(), null, null, 48, null);
            LinkMicModelImpl.P(this.g, r19);
            Function2<Long, com.yy.hiyo.linkmic.data.entity.e, Unit> r110 = this.h;
            if (r110 == null) goto L23;
            r110.invoke(Long.valueOf(r13), r19);
            goto L23
        }
    }

    public static final class l implements a0 {
        final /* synthetic */ Function1<UserInfoKS, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        l(Function1<? super UserInfoKS, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, @Nullable String r2, @Nullable String r3) {
            this.a.invoke(null);
            com.yy.base.logger.m.l("FTLinkMic_Data", "getUserInfos is Empty!", new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r2, @Nullable List<UserInfoKS> r3) {
            if (r3 != null) goto L5;
        L7:
            this.a.invoke(null);
            com.yy.base.logger.m.l("FTLinkMic_Data", "getUserInfo is Empty!", new Object[0]);
            return;
        L5:
            if ((!r3.isEmpty()) == false) goto L7;
            this.a.invoke(r3.get(0));
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    @SourceDebugExtension
    public static final class m implements a0 {
        final /* synthetic */ LinkMicModelImpl a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ boolean d;
        final /* synthetic */ List<WearingInfo> f;

        m(LinkMicModelImpl r1, boolean r2, boolean r3, boolean r4, List<WearingInfo> r5) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.f = r5;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r8, @Nullable String r9, @Nullable String r10) {
            com.yy.base.logger.m.l("FTLinkMic_Data", "getUserInfos is Empty!", new Object[0]);
            LinkMicModelImpl.p0(this.a, this.b, this.c, this.d, null, 8, null);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r11, @Nullable List<UserInfoKS> r12) {
            if (r12 != null) goto L4;
        L10:
            LinkMicModelImpl.p0(this.a, this.b, this.c, this.d, null, 8, null);
            com.yy.base.logger.m.l("FTLinkMic_Data", "getUserInfo is Empty!", new Object[0]);
            return;
        L4:
            if ((!r12.isEmpty()) == false) goto L10;
            ArrayList r13 = new ArrayList();
            LinkMicModelImpl r0 = this.a;
            List<WearingInfo> r1 = this.f;
            Iterator<T> r14 = r12.iterator();
        L7:
            if (r14.hasNext() == false) goto L9;
            UserInfoKS r4 = (UserInfoKS) r14.next();
            r13.add(new com.yy.hiyo.linkmic.data.entity.f(r4, false, LinkMicModelImpl.L(r0, r4.uid, r1), null, 10, null));
            goto L7
        L9:
            LinkMicModelImpl.Q(this.a, this.b, this.c, this.d, r13);
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    @SourceDebugExtension
    public static final class n extends com.yy.hiyo.proto.callback.k<GetWearingInfosRes> {
        final /* synthetic */ Function1<List<WearingInfo>, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        n(Function1<? super List<WearingInfo>, Unit> r1) {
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
            com.yy.base.logger.m.l("FTLinkMic_Data", "GetWearingInfosReq error code=" + r4 + ", reason=" + r3, new Object[0]);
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
            com.yy.base.logger.m.l("FTLinkMic_Data", "GetWearingInfosReq error code=" + r6 + ", reason=" + r8, new Object[0]);
            return;
        }
    }

    public static final class o extends com.yy.hiyo.proto.callback.k<InviteJoinMicRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;
        final /* synthetic */ LinkMicModelImpl h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        o(Function2<? super Integer, ? super String, Unit> r1, LinkMicModelImpl r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((InviteJoinMicRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            this.g.invoke(Integer.valueOf(r11), r10);
            LinkMicModelImpl.O(this.h, r11, r10, "InviteJoinMicReq");
            com.yy.appbase.h.a.a("linkmic/inviteJoinMic", System.currentTimeMillis() - this.i, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((InviteJoinMicRes) r1, r2, r4);
        }

        public void x(@NotNull InviteJoinMicRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            super.w(r10, r11, r13);
            int r0 = (int) r11;
            this.g.invoke(Integer.valueOf(r0), r13);
            if (r.u(r11) == true) goto L5;
            LinkMicModelImpl.O(this.h, r0, r13, "InviteJoinMicReq");
        L5:
            com.yy.appbase.h.a.a("linkmic/inviteJoinMic", System.currentTimeMillis() - this.i, q(r11), r11);
        }
    }

    public static final class p extends com.yy.hiyo.proto.callback.k<RejectJoinMicRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;
        final /* synthetic */ LinkMicModelImpl h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        p(Function2<? super Integer, ? super String, Unit> r1, LinkMicModelImpl r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((RejectJoinMicRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            this.g.invoke(Integer.valueOf(r11), r10);
            LinkMicModelImpl.O(this.h, r11, r10, "RejectJoinMicReq");
            com.yy.appbase.h.a.a("linkmic/rejectJoinMic", System.currentTimeMillis() - this.i, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((RejectJoinMicRes) r1, r2, r4);
        }

        public void x(@NotNull RejectJoinMicRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            super.w(r10, r11, r13);
            int r0 = (int) r11;
            this.g.invoke(Integer.valueOf(r0), r13);
            if (r.u(r11) == true) goto L5;
            LinkMicModelImpl.O(this.h, r0, r13, "RejectJoinMicReq");
        L5:
            com.yy.appbase.h.a.a("linkmic/rejectJoinMic", System.currentTimeMillis() - this.i, q(r11), r11);
        }
    }

    public static final class q extends com.yy.hiyo.proto.callback.k<SetJoinMicConfigRes> {
        final /* synthetic */ Function2<Integer, String, Unit> g;
        final /* synthetic */ LinkMicModelImpl h;
        final /* synthetic */ long i;
        final /* synthetic */ long j;

        /* JADX WARN: Multi-variable type inference failed */
        q(Function2<? super Integer, ? super String, Unit> r1, LinkMicModelImpl r2, long r3, long r5) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
            this.j = r5;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetJoinMicConfigRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            super.u(r10, r11);
            this.g.invoke(Integer.valueOf(r11), r10);
            LinkMicModelImpl.O(this.h, r11, r10, "SetJoinMicConfigReq");
            com.yy.appbase.h.a.a("linkmic/setJoinMicConfig", System.currentTimeMillis() - this.j, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetJoinMicConfigRes) r1, r2, r4);
        }

        public void x(@NotNull SetJoinMicConfigRes r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, "res");
            super.w(r8, r9, r11);
            int r0 = (int) r9;
            this.g.invoke(Integer.valueOf(r0), r11);
            if (r.u(r9) == true) goto L5;
            LinkMicModelImpl.O(this.h, r0, r11, "SetJoinMicConfigReq");
        L6:
            com.yy.appbase.h.a.a("linkmic/setJoinMicConfig", System.currentTimeMillis() - this.j, q(r9), r9);
            return;
        L5:
            this.h.V().q(Long.valueOf(this.i));
            goto L6
        }
    }

    static {
        o = new a(null);
    }

    public LinkMicModelImpl() {
        this.b = kotlin.k.b(LinkMicModelImpl$mLinkMicStatusData$2.INSTANCE);
        this.c = kotlin.k.b(LinkMicModelImpl$mAnchorInviteData$2.INSTANCE);
        this.d = kotlin.k.b(LinkMicModelImpl$mChangeJoinMicTypeData$2.INSTANCE);
        this.e = kotlin.k.b(LinkMicModelImpl$mJoinMicOperationData$2.INSTANCE);
        this.f = kotlin.k.b(LinkMicModelImpl$mOnlineOperationData$2.INSTANCE);
        this.g = new ArrayList();
        this.h = new com.yy.appbase.safelivedata.a();
        this.i = new com.yy.appbase.safelivedata.a();
        this.j = new com.yy.appbase.safelivedata.a();
        this.k = kotlin.k.b(LinkMicModelImpl$mWaitingUserData$2.INSTANCE);
        this.l = kotlin.k.b(LinkMicModelImpl$mOnlineUserData$2.INSTANCE);
    }

    public static final /* synthetic */ t H(LinkMicModelImpl r0) {
        return r0.Z();
    }

    public static final /* synthetic */ t I(LinkMicModelImpl r0) {
        return r0.a0();
    }

    public static final /* synthetic */ long J(LinkMicModelImpl r2) {
        return r2.n;
    }

    public static final /* synthetic */ void K(LinkMicModelImpl r0, List r1, boolean r2, boolean r3, boolean r4, List r5) {
        r0.f0(r1, r2, r3, r4, r5);
    }

    public static final /* synthetic */ List L(LinkMicModelImpl r0, long r1, List r3) {
        return r0.h0(r1, r3);
    }

    public static final /* synthetic */ void M(LinkMicModelImpl r0, int r1, boolean r2, List r3) {
        r0.j0(r1, r2, r3);
    }

    public static final /* synthetic */ void N(LinkMicModelImpl r0, List r1, Function1 r2) {
        r0.l0(r1, r2);
    }

    public static final /* synthetic */ void O(LinkMicModelImpl r0, int r1, String r2, String r3) {
        r0.m0(r1, r2, r3);
    }

    public static final /* synthetic */ void P(LinkMicModelImpl r0, com.yy.hiyo.linkmic.data.entity.e r1) {
        r0.n0(r1);
    }

    public static final /* synthetic */ void Q(LinkMicModelImpl r0, boolean r1, boolean r2, boolean r3, List r4) {
        r0.o0(r1, r2, r3, r4);
    }

    public static final /* synthetic */ void R(LinkMicModelImpl r0, List r1) {
        r0.q0(r1);
    }

    public static final /* synthetic */ void S(LinkMicModelImpl r0, long r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void T(LinkMicModelImpl r0, long r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void U(LinkMicModelImpl r0, boolean r1, String r2) {
        r0.s0(r1, r2);
    }

    private final t<com.yy.hiyo.linkmic.data.entity.a> X() {
        return (t) this.c.getValue();
    }

    private final t<com.yy.hiyo.linkmic.data.entity.b> Y() {
        return (t) this.d.getValue();
    }

    private final t<com.yy.hiyo.linkmic.data.entity.d> Z() {
        return (t) this.e.getValue();
    }

    private final t<com.yy.hiyo.linkmic.data.entity.e> a0() {
        return (t) this.b.getValue();
    }

    private final t<com.yy.hiyo.linkmic.data.entity.g> b0() {
        return (t) this.f.getValue();
    }

    private final t<com.yy.hiyo.linkmic.data.entity.i> c0() {
        return (t) this.l.getValue();
    }

    private final t<com.yy.hiyo.linkmic.data.entity.i> d0() {
        return (t) this.k.getValue();
    }

    private final void e0(long r3, Function1<? super UserInfoKS, Unit> r5) {
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p(r3, new l(r5));
    }

    private final void f0(List<Long> r9, boolean r10, boolean r11, boolean r12, List<WearingInfo> r13) {
        if (r9.isEmpty() == false) goto L5;
        p0(this, r10, r11, r12, null, 8, null);
    L5:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r9, new m(this, r10, r11, r12, r13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void g0(LinkMicModelImpl r6, List r7, boolean r8, boolean r9, boolean r10, List r11, int r12, Object r13) {
        if ((r12 & 16) == 0) goto L5;
        r11 = null;
    L5:
        r6.f0(r7, r8, r9, r10, r11);
    }

    private final List<Integer> h0(long r5, List<WearingInfo> r7) {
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

    private final void j0(int r10, final boolean r11, List<Long> r12) {
        if (r12 == null) goto L5;
        this.g.clear();
        this.g.addAll(r12);
        i0().n(kotlin.collections.r.Z0(this.g));
    L5:
        if (this.g.size() > r10) goto L8;
        com.yy.hiyo.linkmic.data.entity.i r13 = new com.yy.hiyo.linkmic.data.entity.i(System.currentTimeMillis(), new ArrayList(), r11, false, 8, null);
        d0().q(r13);
        return;
    L8:
        final ArrayList r1 = new ArrayList();
    L10:
        if (r10 >= this.g.size()) goto L14;
        if (r10 >= 10) goto L14;
        r1.add(this.g.get(r10));
        r10 = r10 + 1;
    L14:
        if (r12 != null) goto L16;
    L18:
        g0(this, r1, false, r11, true, null, 16, null);
        return;
    L16:
        if (r12.size() <= 0) goto L18;
        l0(r12, new LinkMicModelImpl$getWaitingUsers$2(this, r1, r11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void k0(LinkMicModelImpl r0, int r1, boolean r2, List r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.j0(r1, r2, r3);
    }

    private final void l0(List<Long> r3, Function1<? super List<WearingInfo>, Unit> r4) {
        GetWearingInfosReq r5 = new GetWearingInfosReq.Builder().uids(r3).build();
        r.o().M(r5, new n(r4));
    }

    private final void m0(int r3, String r4, String r5) {
        com.yy.base.logger.m.l("LinkMicModelImpl", r5 + " error code=" + r3 + ", reason=" + r4, new Object[0]);
        if (r3 != ECode.NOT_OPEN_JOIN_MIC.getValue()) goto L7;
        Context r6 = com.yy.base.g.b;
        int r0 = R.string.tips_not_link_mic_permission;
    L5:
        ToastUtils.q(r6, x0.k(r0), 0);
    L16:
        if (com.yy.base.g.f == true) goto L19;
        return;
    L19:
        if (r3 != ECode.NOT_EXIST_INVITE_JOIN_MIC.getValue()) goto L23;
        Context r7 = com.yy.base.g.b;
        String r8 = "不存在主播邀请连麦的记录";
    L21:
        ToastUtils.q(r7, r8, 0);
        return;
    L23:
        if (r3 != ECode.NO_RADIO_VIDEO.getValue()) goto L26;
        r7 = com.yy.base.g.b;
        r8 = "当前玩法不是秀场视频";
        goto L21
    L26:
        if (r3 != ECode.WRONG_ANCHOR.getValue()) goto L29;
        r7 = com.yy.base.g.b;
        r8 = "传了错误的主播";
        goto L21
    L29:
        if (r3 != ECode.NO_IN_JOIN_MIC_QUEUE.getValue()) goto L32;
        r7 = com.yy.base.g.b;
        r8 = "不在连麦的等待队列中";
        goto L21
    L32:
        if (r3 != ECode.NO_JOIN_MIC_USER.getValue()) goto L35;
        r7 = com.yy.base.g.b;
        r8 = "当前操作用户不在连麦中";
        goto L21
    L35:
        return;
    L7:
        if (r3 != ECode.JOIN_MIC_ING.getValue()) goto L10;
        r6 = com.yy.base.g.b;
        r0 = R.string.tips_anchor_linking;
        goto L5
    L10:
        if (r3 != ECode.NO_ARROW_JOIN_MIC_WHEN_PK.getValue()) goto L13;
        ToastUtils.m(com.yy.base.g.b, R.string.short_tips_link_mic_not_allow_in_pk, 0);
        goto L16
    L13:
        if (r3 != ECode.FORBID_AGE.getValue()) goto L16;
        r0();
        goto L16
    }

    private final void n0(com.yy.hiyo.linkmic.data.entity.e r2) {
        a0().q(r2);
    }

    private final void o0(boolean r7, boolean r8, boolean r9, List<com.yy.hiyo.linkmic.data.entity.f> r10) {
        if (r10 != null) goto L4;
        r10 = new ArrayList();
    L4:
        List<com.yy.hiyo.linkmic.data.entity.f> r3 = r10;
        if (r7 == false) goto L7;
        t<com.yy.hiyo.linkmic.data.entity.i> r11 = c0();
        com.yy.hiyo.linkmic.data.entity.i r12 = new com.yy.hiyo.linkmic.data.entity.i(System.currentTimeMillis(), r3, r8, r9);
    L8:
        r11.q(r12);
        return;
    L7:
        r11 = d0();
        r12 = new com.yy.hiyo.linkmic.data.entity.i(System.currentTimeMillis(), r3, r8, r9);
        goto L8
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void p0(LinkMicModelImpl r0, boolean r1, boolean r2, boolean r3, List r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        r0.o0(r1, r2, r3, r4);
    }

    private final void q0(List<Long> r6) {
        Iterator<Long> r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L10;
        long r0 = r7.next().longValue();
        if (SystemUtils.r(r0) == true) goto L9;
        if (r0 != com.yy.appbase.account.b.n()) goto L4;
    L9:
        r7.remove();
        goto L4
    }

    private final void r0() {
        com.yy.appbase.ui.toast.h.j(x0.k(R.string.tips_teenager_link_mic_age_limited), x0.b(R.color.error_toast_bg), 4000, 20, 0.0f, false);
    }

    private final void s0(boolean r2, String r3) {
        if (r2 == false) goto L4;
        ToastUtils.n(com.yy.base.g.b, x0.k(R.string.tips_link_mic_pay_anchor_link_error));
        return;
    L4:
        ToastUtils.n(com.yy.base.g.b, x0.k(R.string.tips_link_mic_pay_link_error));
        ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class)).openRechargeDialog(r3);
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void A(@NotNull String r6, @Nullable Function2<? super Integer, ? super String, Unit> r7) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        ColseJoinMicReq r0 = new ColseJoinMicReq.Builder().cid(r6).build();
        long r1 = System.currentTimeMillis();
        r.o().N(r6, r0, new g(r7, this, r1));
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void B(@NotNull String r10, boolean r11, long r12, @NotNull Function2<? super Integer, ? super String, Unit> r14) {
        Intrinsics.checkNotNullParameter(r10, "cid");
        Intrinsics.checkNotNullParameter(r14, "callback");
        SetJoinMicConfigReq r0 = new SetJoinMicConfigReq.Builder().open(Boolean.valueOf(r11)).price(Long.valueOf(r12)).build();
        long r6 = System.currentTimeMillis();
        com.yy.base.logger.m.l("LinkMicModelImpl", "setJoinMicConfigRequest" + r11 + ", " + r12, new Object[0]);
        r.o().N(r10, r0, new q(r14, this, r12, r6));
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    public void C(@NotNull com.yy.hiyo.linkmic.data.entity.a r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        X().q(r2);
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    public /* bridge */ /* synthetic */ LiveData D() {
        return W();
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void E(@NotNull String r5, int r6, @NotNull Function2<? super Integer, ? super String, Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "cid");
        Intrinsics.checkNotNullParameter(r7, "callback");
        ChangeJoinMicTypeReq r8 = new ChangeJoinMicTypeReq.Builder().cid(r5).join_mic_type(Integer.valueOf(r6)).build();
        long r0 = System.currentTimeMillis();
        r.o().N(r5, r8, new f(r7, this, r0));
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void F(long r4, @NotNull String r6, @NotNull Function2<? super Integer, ? super String, Unit> r7) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        Intrinsics.checkNotNullParameter(r7, "callback");
        InviteJoinMicReq r5 = new InviteJoinMicReq.Builder().join_uid(Long.valueOf(r4)).cid(r6).build();
        long r0 = System.currentTimeMillis();
        r.o().N(r6, r5, new o(r7, this, r0));
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void G(@NotNull String r5, @NotNull String r6, @NotNull Function2<? super Integer, ? super String, Unit> r7) {
        Intrinsics.checkNotNullParameter(r5, "inviteId");
        Intrinsics.checkNotNullParameter(r6, "cid");
        Intrinsics.checkNotNullParameter(r7, "callback");
        RejectJoinMicReq r8 = new RejectJoinMicReq.Builder().invite_id(r5).cid(r6).build();
        long r0 = System.currentTimeMillis();
        r.o().N(r6, r8, new p(r7, this, r0));
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Long> V() {
        return this.j;
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Long> W() {
        return this.h;
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void a() {
        WeakReference<androidx.lifecycle.n> r0 = this.a;
        if (r0 == null) goto L8;
        androidx.lifecycle.n r1 = r0.get();
        if (r1 == null) goto L9;
        a0().p(r1);
        X().p(r1);
        Y().p(r1);
        Z().p(r1);
        b0().p(r1);
        d0().p(r1);
        c0().p(r1);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    public void b(@NotNull androidx.lifecycle.n r2) {
        Intrinsics.checkNotNullParameter(r2, "owner");
        this.a = new WeakReference(r2);
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    @NotNull
    public LiveData<com.yy.hiyo.linkmic.data.entity.e> c() {
        return a0();
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void d(@NotNull String r6, @Nullable Function2<? super Long, ? super com.yy.hiyo.linkmic.data.entity.e, Unit> r7) {
        Intrinsics.checkNotNullParameter(r6, "cid");
        GetJoinMicStatusReq r0 = new GetJoinMicStatusReq.Builder().cid(r6).build();
        long r1 = System.currentTimeMillis();
        r.o().N(r6, r0, new k(this, r7, r1));
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    @NotNull
    public LiveData<com.yy.hiyo.linkmic.data.entity.d> e() {
        return Z();
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    @NotNull
    public LiveData<com.yy.hiyo.linkmic.data.entity.b> f() {
        return Y();
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void g(@NotNull String r3, long r4, @NotNull kotlin.jvm.functions.o<? super Boolean, ? super List<Long>, ? super Long, ? super List<Long>, Unit> r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r6, "callback");
        GetJoinMicConfigReq r5 = new GetJoinMicConfigReq.Builder().cid(r3).uid(Long.valueOf(r4)).ret_queue(Boolean.valueOf(r7)).build();
        long r0 = System.currentTimeMillis();
        r.o().N(r3, r5, new i(this, r6, r0));
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void h(@NotNull String r12, int r13) {
        Intrinsics.checkNotNullParameter(r12, "cid");
        if (r13 != 0) goto L5;
        GetJoinMicQueueReq r0 = new GetJoinMicQueueReq.Builder().cid(r12).build();
        long r1 = System.currentTimeMillis();
        r.o().N(r12, r0, new j(this, r13, r1));
        return;
    L5:
        k0(this, r13, false, null, 4, null);
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    public void i(@NotNull com.yy.hiyo.linkmic.data.entity.b r11) {
        Intrinsics.checkNotNullParameter(r11, "info");
        com.yy.hiyo.linkmic.data.entity.e r1 = a0().f();
        if (r1 != null) goto L5;
    L7:
        Y().q(r11);
        return;
    L5:
        if (r1.e() == r11.a()) goto L7;
        a0().q(com.yy.hiyo.linkmic.data.entity.e.b(r1, 0, null, null, r11.a(), null, null, 55, null));
        goto L7
    }

    @NotNull
    public com.yy.appbase.safelivedata.a<Set<Long>> i0() {
        return this.i;
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void j(@NotNull String r2, long r3, long r5, int r7, @NotNull Function2<? super Integer, ? super String, Unit> r8) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r8, "callback");
        AddJoinMicQueueReq r4 = new AddJoinMicQueueReq.Builder().cid(r2).anchor_uid(Long.valueOf(r3)).price(Long.valueOf(r5)).join_mic_type(Integer.valueOf(r7)).build();
        long r6 = System.currentTimeMillis();
        r.o().N(r2, r4, new d(r8, this, r6));
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    @NotNull
    public List<Long> k() {
        return this.g;
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    public /* bridge */ /* synthetic */ LiveData l() {
        return V();
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    public void m(@NotNull UserInfoKS r9) {
        Intrinsics.checkNotNullParameter(r9, "user");
        b0().q(new com.yy.hiyo.linkmic.data.entity.g(r9, true, null, 4, null));
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    public void n(@NotNull final com.yy.hiyo.linkmic.data.entity.d r6) {
        Intrinsics.checkNotNullParameter(r6, "info");
        if (r6.a() == false) goto L14;
        if (this.g.contains(Long.valueOf(r6.b())) == false) goto L12;
        this.g.remove(Long.valueOf(r6.b()));
        i0().n(kotlin.collections.r.Z0(this.g));
        long r0 = r6.b();
        Long r2 = W().f();
        if (r2 == null) goto L12;
        if (r0 != r2.longValue()) goto L12;
        W().n(0L);
    L12:
        Z().q(r6);
        return;
    L14:
        if (this.g.size() <= 10) goto L17;
        this.g.add(Long.valueOf(r6.b()));
        i0().n(kotlin.collections.r.Z0(this.g));
        W().n(Long.valueOf(r6.b()));
        return;
    L17:
        if (this.g.contains(Long.valueOf(r6.b())) == true) goto L19;
        this.g.add(Long.valueOf(r6.b()));
        i0().n(kotlin.collections.r.Z0(this.g));
        W().n(Long.valueOf(r6.b()));
    L19:
        e0(r6.b(), new LinkMicModelImpl$updateJoinMicOperation$1(this, r6));
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void o(@NotNull String r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        if (r5 == false) goto L5;
        this.m = 0;
        this.n = 0;
    L5:
        r.d r0 = new r.d();
        r0.a = this.m;
        r0.b = this.n;
        r0.c = 10;
        GetOnlinesReq r1 = new GetOnlinesReq.Builder().cid(r4).page(r.z(r0)).build();
        r.o().N(r4, r1, new h(this, r5));
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    public void p(@NotNull com.yy.hiyo.linkmic.data.entity.h r11) {
        Intrinsics.checkNotNullParameter(r11, "info");
        n0(new com.yy.hiyo.linkmic.data.entity.e(JoinMicStatus.JOIN_MIC_GOING.getValue(), Long.valueOf(r11.a()), Long.valueOf(r11.d()), r11.c(), null, Long.valueOf(r11.b()), 16, null));
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    public void q(@NotNull com.yy.hiyo.linkmic.data.entity.c r11) {
        Intrinsics.checkNotNullParameter(r11, "info");
        com.yy.hiyo.linkmic.data.entity.e r0 = a0().f();
        if (r11.a() == com.yy.appbase.account.b.n()) goto L24;
        boolean r1 = true;
        if (r0 == null) goto L12;
        Long r3 = r0.f();
        long r4 = com.yy.appbase.account.b.n();
        if (r3 == null) goto L12;
        if (r3.longValue() != r4) goto L12;
        boolean r5 = true;
    L13:
        if (r5 == true) goto L23;
        if (r0 == null) goto L21;
        Long r6 = r0.c();
        long r7 = com.yy.appbase.account.b.n();
        if (r6 == null) goto L21;
        if (r6.longValue() != r7) goto L21;
    L22:
        if (r1 == false) goto L24;
    L21:
        r1 = false;
    L23:
        ToastUtils.l(com.yy.base.g.b, R.string.tips_other_stop_linkmic);
    L12:
        r5 = false;
    L24:
        int r8 = JoinMicStatus.JOIN_MIC_STATUS_NONE.getValue();
        if (r0 == null) goto L27;
        Long r9 = r0.c();
    L28:
        if (r0 == null) goto L30;
        Long r10 = r0.f();
    L31:
        int r12 = JoinMicType.JOIN_MIC_TYPE_NONE.getValue();
        Long r13 = Long.valueOf(r11.a());
        if (r0 == null) goto L34;
        Long r14 = r0.d();
    L35:
        a0().q(new com.yy.hiyo.linkmic.data.entity.e(r8, r9, r10, r12, r13, r14));
        return;
    L34:
        r14 = null;
        goto L35
    L30:
        r10 = null;
        goto L31
    L27:
        r9 = null;
        goto L28
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    public /* bridge */ /* synthetic */ LiveData r() {
        return i0();
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void s(@NotNull String r3, long r4, boolean r6, @NotNull Function2<? super Integer, ? super String, Unit> r7) {
        Intrinsics.checkNotNullParameter(r3, "cid");
        Intrinsics.checkNotNullParameter(r7, "callback");
        RemoveJoinMicQueueReq r5 = new RemoveJoinMicQueueReq.Builder().cid(r3).by_anchor(Boolean.valueOf(r6)).uid(Long.valueOf(r4)).build();
        long r8 = System.currentTimeMillis();
        r.o().N(r3, r5, new e(r7, this, r8));
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void t(@NotNull String r7, @NotNull String r8, long r9, int r11, @NotNull kotlin.jvm.functions.n<? super Integer, ? super String, ? super Long, Unit> r12) {
        Intrinsics.checkNotNullParameter(r7, "inviteId");
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r12, "callback");
        AcceptJoinMicReq r10 = new AcceptJoinMicReq.Builder().invite_id(r7).join_mic_type(Integer.valueOf(r11)).price(Long.valueOf(r9)).cid(r8).build();
        long r4 = System.currentTimeMillis();
        r.o().N(r8, r10, new c(r12, this, r8, r4));
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    @NotNull
    public LiveData<com.yy.hiyo.linkmic.data.entity.g> u() {
        return b0();
    }

    @Override // com.yy.hiyo.linkmic.data.model.b
    public void v(@NotNull String r8, long r9, @NotNull Function2<? super Integer, ? super String, Unit> r11) {
        Intrinsics.checkNotNullParameter(r8, "cid");
        Intrinsics.checkNotNullParameter(r11, "callback");
        SelectJoinMicQueueReq r10 = new SelectJoinMicQueueReq.Builder().cid(r8).join_uid(Long.valueOf(r9)).build();
        long r4 = System.currentTimeMillis();
        r.o().N(r8, r10, new b(r11, this, r8, r4));
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    @NotNull
    public LiveData<com.yy.hiyo.linkmic.data.entity.i> w() {
        return d0();
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    public void x(long r2) {
        V().q(Long.valueOf(r2));
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    @NotNull
    public LiveData<com.yy.hiyo.linkmic.data.entity.i> y() {
        return c0();
    }

    @Override // com.yy.hiyo.linkmic.data.model.a
    @NotNull
    public LiveData<com.yy.hiyo.linkmic.data.entity.a> z() {
        return X();
    }
}
