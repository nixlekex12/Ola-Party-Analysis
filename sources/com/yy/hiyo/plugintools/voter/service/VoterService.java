package com.yy.hiyo.plugintools.voter.service;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import com.facebook.ads.AdError;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.appbase.service.callback.z;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.framework.core.v;
import com.yy.hiyo.plugintools.voter.data.VoterData;
import com.yy.hiyo.plugintools.voter.data.VoterStatus;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.elastic.SearchRoomUserReq;
import net.ihago.channel.srv.mgr.GetOnlinesReq;
import net.ihago.channel.srv.mgr.GetOnlinesRes;
import net.ihago.channel.srv.mgr.WearingInfo;
import net.ihago.money.api.vote.CloseVoteReq;
import net.ihago.money.api.vote.CreateVoteReq;
import net.ihago.money.api.vote.DataReport;
import net.ihago.money.api.vote.ERetCode;
import net.ihago.money.api.vote.GetConfigReq;
import net.ihago.money.api.vote.GetVoteReq;
import net.ihago.money.api.vote.OptionStatItem;
import net.ihago.money.api.vote.SettleVoteReq;
import net.ihago.money.api.vote.VoteItem;
import net.ihago.money.api.vote.VoteReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class VoterService extends com.yy.hiyo.plugintools.voter.service.a {

    @NotNull
    private final String d;
    private final long f;

    @Nullable
    private e g;

    @NotNull
    private final j h;

    @NotNull
    private final j i;
    private long j;
    private long k;

    public static final class a extends k<GetOnlinesRes> {
        final /* synthetic */ VoterService g;
        final /* synthetic */ boolean h;

        a(VoterService r1, boolean r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetOnlinesRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r8, int r9) {
            super.u(r8, r9);
            VoterService.ui(this.g, new ArrayList(), this.h, true, null, 8, null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetOnlinesRes) r1, r2, r4);
        }

        public void x(@NotNull GetOnlinesRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, "res");
            super.w(r9, r10, r12);
            if (r.u(r10) == false) goto L12;
            r.d r11 = r.y(r9.page);
            Intrinsics.checkNotNullExpressionValue(r11, "obtainPage(res.page)");
            if (r11.d > 0) goto L7;
            r11.d = r9.uids.size();
        L7:
            VoterService.hi(this.g, r11.a);
            VoterService r13 = this.g;
            VoterService.gi(r13, VoterService.Th(r13) + ((long) r9.uids.size()));
            List<Long> r14 = r9.uids;
            Intrinsics.checkNotNullExpressionValue(r14, "res.uids");
            List r15 = kotlin.collections.r.X0(r14);
            VoterService.fi(this.g, r15);
            VoterService r16 = this.g;
            boolean r0 = this.h;
            if (VoterService.Th(r16) >= r11.d) goto L10;
            boolean r17 = true;
        L11:
            VoterService.Wh(r16, r15, r0, r17, r9.uid_wears);
            return;
        L10:
            r17 = false;
            goto L11
        L12:
            VoterService.ui(this.g, new ArrayList(), this.h, true, null, 8, null);
        }
    }

    @SourceDebugExtension
    public static final class b implements a0 {
        final /* synthetic */ VoterService a;
        final /* synthetic */ boolean b;
        final /* synthetic */ boolean c;
        final /* synthetic */ List<WearingInfo> d;

        b(VoterService r1, boolean r2, boolean r3, List<WearingInfo> r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r7, @Nullable String r8, @Nullable String r9) {
            m.l(VoterService.Nh(this.a), "getUserInfos is Empty!", new Object[0]);
            VoterService.Hi(this.a, this.b, this.c, null, 4, null);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r9, @Nullable List<UserInfoKS> r10) {
            if (r10 != null) goto L5;
        L8:
            boolean r0 = true;
        L9:
            if (r0 == true) goto L15;
            ArrayList r11 = new ArrayList();
            VoterService r1 = this.a;
            List<WearingInfo> r2 = this.d;
            Iterator<T> r12 = r10.iterator();
        L12:
            if (r12.hasNext() == false) goto L14;
            UserInfoKS r3 = (UserInfoKS) r12.next();
            r11.add(new com.yy.hiyo.plugintools.voter.data.a(r3, VoterService.Zh(r1, r3.uid, r2)));
            goto L12
        L14:
            VoterService.ci(this.a, this.b, this.c, r11);
            return;
        L15:
            VoterService.Hi(this.a, this.b, this.c, null, 4, null);
            m.l(VoterService.Nh(this.a), "getUserInfo is Empty!", new Object[0]);
            return;
        L5:
            if (r10.isEmpty() == true) goto L8;
            r0 = false;
            goto L9
        }

        @Override // com.yy.appbase.service.callback.a0
        public /* synthetic */ int id() {
            return z.a(this);
        }
    }

    public static final class c implements com.yy.hiyo.plugintools.voter.service.c {
        final /* synthetic */ VoterService a;

        c(VoterService r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.plugintools.voter.service.c
        public void a(@NotNull VoteItem r2) {
            Intrinsics.checkNotNullParameter(r2, "info");
            this.a.getData().updateInfo(r2);
        }

        @Override // com.yy.hiyo.plugintools.voter.service.c
        public void b() {
            this.a.getData().clear();
        }

        @Override // com.yy.hiyo.plugintools.voter.service.c
        public void c() {
            this.a.getData().setStatus(VoterStatus.END);
            this.a.getData().sortVoteList();
            this.a.getData().setVoteEndTime(0);
        }

        @Override // com.yy.hiyo.plugintools.voter.service.c
        public void d(@NotNull List<OptionStatItem> r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "items");
            VoterData r0 = this.a.getData();
            r0.updateOptionStat(r2);
            r0.setVoterTotal(r3);
        }
    }

    public VoterService(@NotNull com.yy.hiyo.channel.base.service.j r3) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        super(r3);
        this.d = "VoterService";
        this.f = 20;
        this.h = kotlin.k.b(VoterService$rpcService$2.INSTANCE);
        this.i = kotlin.k.b(VoterService$mData$2.INSTANCE);
    }

    private final void Bi(int r2) {
        if (r2 != ERetCode.RET_SENSITIVE_ERR.getValue()) goto L7;
        Context r3 = g.b;
        int r0 = R.string.tips_room_name_containt_sensitive_word;
    L5:
        ToastUtils.l(r3, r0);
        return;
    L7:
        if (r2 != ERetCode.RET_ALREADY_VOTE_ERR.getValue()) goto L10;
        r3 = g.b;
        r0 = R.string.tips_vote_create_error;
        goto L5
    L10:
        if (r2 != ERetCode.RET_INVALID_VOTE_ERR.getValue()) goto L12;
        r3 = g.b;
        r0 = R.string.tips_vote_error;
        goto L5
    L12:
        r3 = g.b;
        r0 = R.string.tips_refresh_again;
        goto L5
    }

    private final void Fi(boolean r9, boolean r10, List<com.yy.hiyo.plugintools.voter.data.a> r11) {
        com.yy.hiyo.plugintools.voter.data.b r0 = getData().getOnLineUserListPage();
        if (r0 == null) goto L6;
        List<com.yy.hiyo.plugintools.voter.data.a> r1 = r0.c();
        if (r1 == null) goto L6;
    L7:
        List r4 = r1;
        if (r11 != null) goto L10;
        r11 = new ArrayList();
    L10:
        List<com.yy.hiyo.plugintools.voter.data.a> r5 = r11;
        if ((!r5.isEmpty()) == false) goto L13;
        r4.addAll(r5);
    L13:
        getData().setOnLineUserListPage(new com.yy.hiyo.plugintools.voter.data.b(System.currentTimeMillis(), r4, r5, r9, r10));
        return;
    L6:
        r1 = new ArrayList();
        goto L7
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void Hi(VoterService r0, boolean r1, boolean r2, List r3, int r4, Object r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        r0.Fi(r1, r2, r3);
    }

    private final void Mi(List<Long> r4) {
        Iterator<Long> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L10;
        long r0 = r5.next().longValue();
        if (SystemUtils.r(r0) == true) goto L9;
        if (this.a.T2().Fa(r0) == false) goto L4;
    L9:
        r5.remove();
        goto L4
    }

    public static final /* synthetic */ String Nh(VoterService r0) {
        return r0.d;
    }

    public static final /* synthetic */ long Th(VoterService r2) {
        return r2.k;
    }

    public static final /* synthetic */ void Wh(VoterService r0, List r1, boolean r2, boolean r3, List r4) {
        r0.si(r1, r2, r3, r4);
    }

    public static final /* synthetic */ List Zh(VoterService r0, long r1, List r3) {
        return r0.vi(r1, r3);
    }

    public static final /* synthetic */ void bi(VoterService r0, int r1) {
        r0.Bi(r1);
    }

    public static final /* synthetic */ void ci(VoterService r0, boolean r1, boolean r2, List r3) {
        r0.Fi(r1, r2, r3);
    }

    public static final /* synthetic */ void fi(VoterService r0, List r1) {
        r0.Mi(r1);
    }

    public static final /* synthetic */ void gi(VoterService r0, long r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void hi(VoterService r0, long r1) {
        r0.j = r1;
    }

    private final VoterData ki() {
        return (VoterData) this.i.getValue();
    }

    private final net.ihago.money.api.vote.a oi() {
        return (net.ihago.money.api.vote.a) this.h.getValue();
    }

    private final void si(List<Long> r8, boolean r9, boolean r10, List<WearingInfo> r11) {
        if (r8.isEmpty() == false) goto L5;
        Hi(this, r9, r10, null, 4, null);
    L5:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r8, new b(this, r9, r10, r11));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void ui(VoterService r0, List r1, boolean r2, boolean r3, List r4, int r5, Object r6) {
        if ((r5 & 8) == 0) goto L5;
        r4 = null;
    L5:
        r0.si(r1, r2, r3, r4);
    }

    private final List<Integer> vi(long r5, List<WearingInfo> r7) {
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

    @Override // com.yy.hiyo.plugintools.voter.service.b
    public void M1(@NotNull String r3, final boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "voteId");
        GetVoteReq r5 = new GetVoteReq.Builder().cid(this.a.e()).vote_id(r3).simple(Boolean.valueOf(r4)).build();
        net.ihago.money.api.vote.a r0 = oi();
        Intrinsics.checkNotNullExpressionValue(r5, HiAnalyticsConstant.Direction.REQUEST);
        r0.d(r5).d(this.a.e()).a().a(new VoterService$reqVoteInfo$1(this, r4)).a(new VoterService$reqVoteInfo$2(this));
    }

    @Override // com.yy.hiyo.plugintools.voter.service.b
    public void U4(@Nullable final Function2<? super Integer, ? super String, Unit> r4) {
        VoteItem r0 = getData().getInfo();
        if (r0 == null) goto L5;
        String r1 = r0.vote_id;
    L6:
        if (r1 != null) goto L9;
        r1 = "";
    L9:
        if (TextUtils.isEmpty(r1) == false) goto L12;
        m.d(this.d, "reqSettleVote error, voteId error", new Object[0]);
        return;
    L12:
        SettleVoteReq r2 = new SettleVoteReq.Builder().vote_id(r1).build();
        net.ihago.money.api.vote.a r3 = oi();
        Intrinsics.checkNotNullExpressionValue(r2, HiAnalyticsConstant.Direction.REQUEST);
        r3.e(r2).d(this.a.e()).a().a(new VoterService$reqSettleVote$1(r4)).a(new VoterService$reqSettleVote$2(this, r4));
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.plugintools.voter.service.b
    public void d() {
        Message r0 = Message.obtain();
        Bundle r1 = new Bundle();
        String r2 = this.a.R2().yf().getPluginId();
        r1.putString("gid", r2);
        r1.putString("gameId", r2);
        r1.putString("roomId", this.a.e());
        r1.putInt("plugin_type", this.a.R2().yf().mode);
        r1.putBoolean("is_on_seat", this.a.T2().W8());
        r1.putInt("fromType", AdError.INTERNAL_ERROR_2004);
        r1.putInt("recharge_dialog_act_type", 1);
        r0.setData(r1);
        r0.what = com.yy.appbase.a.a;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.plugintools.voter.service.b
    @NotNull
    public VoterData getData() {
        return ki();
    }

    @Override // com.yy.hiyo.plugintools.voter.service.b
    public void h7() {
        com.yy.hiyo.plugintools.voter.service.b.a.a(this, null, true, 1, null);
    }

    @Override // com.yy.hiyo.plugintools.voter.service.b
    public void i() {
        e r0 = this.g;
        if (r0 == null) goto L5;
        r.o().S(r0);
    L5:
        this.g = null;
        getData().clear();
    }

    @Override // com.yy.hiyo.plugintools.voter.service.b
    /* JADX INFO: renamed from: if, reason: not valid java name */
    public void mo789if(int r7, @NotNull List<Long> r8, long r9, @Nullable final Function2<? super Integer, ? super String, Unit> r11) {
        Intrinsics.checkNotNullParameter(r8, "ids");
        VoteItem r0 = getData().getInfo();
        if (r0 == null) goto L5;
        String r1 = r0.vote_id;
    L6:
        if (r1 != null) goto L9;
        r1 = "";
    L9:
        if (TextUtils.isEmpty(r1) == false) goto L12;
        m.d(this.d, "reqVote error, voteId error", new Object[0]);
        return;
    L12:
        long r2 = System.currentTimeMillis() / ((long) 1000);
        VoteReq r10 = new VoteReq.Builder().seq(Long.valueOf(r2)).vote_id(r1).stat_way(Integer.valueOf(r7)).diamond(Long.valueOf(r9)).option_ids(r8).data_report(new DataReport.Builder().cid(this.a.e()).mode(Long.valueOf(this.a.R2().yf().mode)).gid(this.a.R2().yf().getPluginId()).build()).build();
        net.ihago.money.api.vote.a r12 = oi();
        Intrinsics.checkNotNullExpressionValue(r10, HiAnalyticsConstant.Direction.REQUEST);
        r12.f(r10).d(this.a.e()).a().a(new VoterService$reqVote$1(r11, this)).a(new VoterService$reqVote$2(this, r11));
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.hiyo.plugintools.voter.service.b
    public void m() {
        if (this.g != null) goto L5;
        this.g = new e(new c(this));
    L5:
        r.o().B(this.g);
    }

    @Override // com.yy.hiyo.plugintools.voter.service.b
    public void p0() {
        GetConfigReq r0 = new GetConfigReq.Builder().build();
        net.ihago.money.api.vote.a r1 = oi();
        Intrinsics.checkNotNullExpressionValue(r0, HiAnalyticsConstant.Direction.REQUEST);
        r1.c(r0).d(this.a.e()).a().a(new VoterService$reqConfig$1(this)).a(new VoterService$reqConfig$2(this));
    }

    @Override // com.yy.hiyo.plugintools.voter.service.b
    public void p4(boolean r5) {
        if (r5 == false) goto L4;
        this.j = 0;
        this.k = 0;
    L4:
        r.d r0 = new r.d();
        r0.a = this.j;
        r0.b = this.k;
        r0.c = this.f;
        GetOnlinesReq r1 = new GetOnlinesReq.Builder().cid(this.a.e()).page(r.z(r0)).build();
        r.o().N(this.a.e(), r1, new a(this, r5));
    }

    @Override // com.yy.hiyo.plugintools.voter.service.b
    public void q(long r3, @NotNull final Function1<? super com.yy.hiyo.plugintools.voter.data.a, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        SearchRoomUserReq r4 = new SearchRoomUserReq.Builder().cid(this.a.e()).vid(Long.valueOf(r3)).build();
        r.o().H(r4, new VoterService$fetchOnlineUser$1(this, r5));
    }

    @Override // com.yy.hiyo.plugintools.voter.service.b
    public void t9(int r3, int r4, boolean r5, long r6, @NotNull String r8, @Nullable List<Long> r9, @Nullable List<String> r10, @Nullable final Function2<? super Integer, ? super String, Unit> r11) {
        Intrinsics.checkNotNullParameter(r8, "theme");
        CreateVoteReq.Builder r7 = new CreateVoteReq.Builder().cid(this.a.e()).mode(Integer.valueOf(r3)).stat_way(Integer.valueOf(r4)).multi(Boolean.valueOf(r5)).vote_time(Long.valueOf(r6)).is_video(Boolean.valueOf(this.a.R2().yf().isVideoMode())).theme(r8);
        boolean r12 = false;
        if (r10 != null) goto L5;
    L8:
        boolean r13 = true;
    L9:
        if (r13 == true) goto L11;
        r7.text_list(r10);
    L11:
        if (r9 != null) goto L13;
    L14:
        r12 = true;
    L15:
        if (r12 == true) goto L17;
        r7.uid_list(r9);
    L17:
        net.ihago.money.api.vote.a r14 = oi();
        CreateVoteReq r15 = r7.build();
        Intrinsics.checkNotNullExpressionValue(r15, "req.build()");
        r14.b(r15).d(this.a.e()).a().a(new VoterService$reqCreateVote$1(r11)).a(new VoterService$reqCreateVote$2(this, r11));
        return;
    L13:
        if (r9.isEmpty() == false) goto L15;
    L5:
        if (r10.isEmpty() == true) goto L8;
        r13 = false;
        goto L9
    }

    @Override // com.yy.hiyo.plugintools.voter.service.b
    public void w4(@Nullable final Function2<? super Integer, ? super String, Unit> r4) {
        VoteItem r0 = getData().getInfo();
        if (r0 == null) goto L5;
        String r1 = r0.vote_id;
    L6:
        if (r1 != null) goto L9;
        r1 = "";
    L9:
        if (TextUtils.isEmpty(r1) == false) goto L12;
        m.d(this.d, "reqCloseVote error, voteId error", new Object[0]);
        return;
    L12:
        CloseVoteReq r2 = new CloseVoteReq.Builder().vote_id(r1).build();
        net.ihago.money.api.vote.a r3 = oi();
        Intrinsics.checkNotNullExpressionValue(r2, HiAnalyticsConstant.Direction.REQUEST);
        r3.a(r2).d(this.a.e()).a().a(new VoterService$reqCloseVote$1(r4)).a(new VoterService$reqCloseVote$2(this, r4));
        return;
    L5:
        r1 = null;
        goto L6
    }
}
