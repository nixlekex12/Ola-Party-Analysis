package com.yy.hiyo.channel.service.assistgame;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.GameOperationData;
import com.yy.hiyo.channel.base.service.j0;
import com.yy.hiyo.proto.l;
import com.yy.hiyo.proto.p0;
import com.yy.hiyo.proto.r;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.base.srv.apigateway.IsHaveFriendOnlineReq;
import net.ihago.base.srv.apigateway.IsHaveFriendOnlineRes;
import net.ihago.room.api.rrec.GameConveneStatus;
import net.ihago.room.api.rrec.GetGameConveneStatusReq;
import net.ihago.room.api.rrec.GetGameConveneStatusRes;
import net.ihago.room.api.rrec.QuickMatchOne4ClientReq;
import net.ihago.room.api.rrec.QuickMatchOne4ClientRes;
import net.ihago.room.api.rrec.ReportGameConveneStatusReq;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class GameOperationService extends com.yy.hiyo.channel.service.a implements j0 {

    @NotNull
    public static final a f = null;

    @NotNull
    private final j d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.d<QuickMatchOne4ClientRes> {
        final /* synthetic */ com.yy.base.callback.a<String> d;

        b(com.yy.base.callback.a<String> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.callback.a<String> r5 = this.d;
            if (r5 == null) goto L5;
            r5.onResponse("-1");
        L5:
            m.d("GameOperationModel", "changeRoom: error: " + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.callback.a<String> r5 = this.d;
            if (r5 == null) goto L5;
            r5.onResponse("-1");
        L5:
            m.d("GameOperationModel", "changeRoom: timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(QuickMatchOne4ClientRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull QuickMatchOne4ClientRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.l(r6, r7, r9);
            m.l("GameOperationModel", "changeRoom: code=" + r7, new Object[0]);
            if (r7 != 0) goto L7;
            m.l("GameOperationModel", "changeRoom: matchCid: " + r6.cid, new Object[0]);
            com.yy.base.callback.a<String> r8 = this.d;
            if (r8 == null) goto L11;
            r8.onResponse(r6.cid);
            return;
        L11:
            return;
        L7:
            com.yy.base.callback.a<String> r10 = this.d;
            if (r10 == null) goto L13;
            r10.onResponse("-1");
            return;
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.d<GetGameConveneStatusRes> {
        final /* synthetic */ com.yy.base.callback.a<Boolean> d;

        c(com.yy.base.callback.a<Boolean> r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            com.yy.base.callback.a<Boolean> r5 = this.d;
            if (r5 == null) goto L5;
            r5.onResponse(Boolean.FALSE);
        L5:
            m.d("GameOperationModel", "queryMatchStatus: error: " + r4, new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.callback.a<Boolean> r5 = this.d;
            if (r5 == null) goto L5;
            r5.onResponse(Boolean.FALSE);
        L5:
            m.d("GameOperationModel", "queryMatchStatus: timeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(GetGameConveneStatusRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull GetGameConveneStatusRes r6, long r7, @Nullable String r9) {
            Intrinsics.checkNotNullParameter(r6, CrashHianalyticsData.MESSAGE);
            super.l(r6, r7, r9);
            boolean r0 = false;
            m.l("GameOperationModel", "queryMatchStatus: code=" + r7, new Object[0]);
            if (r7 != 0) goto L13;
            m.l("GameOperationModel", "queryMatchStatus: status=" + r6.game_convene_status, new Object[0]);
            com.yy.base.callback.a<Boolean> r8 = this.d;
            if (r8 == null) goto L17;
            Integer r10 = r6.game_convene_status;
            int r11 = GameConveneStatus.GAME_CONVENE_STATUS_CONVENING.getValue();
            if (r10 != null) goto L10;
        L12:
            r8.onResponse(Boolean.valueOf(r0));
            return;
        L10:
            if (r10.intValue() != r11) goto L12;
            r0 = true;
            goto L12
        L17:
            return;
        L13:
            com.yy.base.callback.a<Boolean> r12 = this.d;
            if (r12 == null) goto L19;
            r12.onResponse(Boolean.FALSE);
            return;
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.d<IsHaveFriendOnlineRes> {
        final /* synthetic */ GameOperationService d;

        d(GameOperationService r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, @Nullable String r3, int r4) {
            m.d("GameOperationModel", "queryOnlineFriendChannelStatus: retryWhenError code:" + r4, new Object[0]);
            GameOperationService.Nh(this.d).setInviteStatus(0);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            GameOperationService.Nh(this.d).setInviteStatus(0);
            m.d("GameOperationModel", "queryOnlineFriendChannelStatus: retryWhenTimeout", new Object[0]);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(IsHaveFriendOnlineRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NotNull IsHaveFriendOnlineRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, CrashHianalyticsData.MESSAGE);
            super.l(r4, r5, r7);
            m.l("GameOperationModel", "queryOnlineFriendChannelStatus onResponse: " + r5 + " hasFriend:" + r4.is_have_friend, new Object[0]);
            if (r5 != 0) goto L7;
            Boolean r6 = r4.is_have_friend;
            Intrinsics.checkNotNullExpressionValue(r6, "message.is_have_friend");
            if (r6.booleanValue() == false) goto L7;
            GameOperationService.Nh(this.d).setInviteStatus(1);
            return;
        L7:
            GameOperationService.Nh(this.d).setInviteStatus(0);
        }
    }

    static {
        f = new a(null);
    }

    public GameOperationService(@NotNull com.yy.hiyo.channel.base.service.j r2) {
        Intrinsics.checkNotNullParameter(r2, "channel");
        super(r2);
        this.d = k.b(GameOperationService$mData$2.INSTANCE);
    }

    public static final /* synthetic */ GameOperationData Nh(GameOperationService r0) {
        return r0.Wh();
    }

    private final GameOperationData Wh() {
        return (GameOperationData) this.d.getValue();
    }

    @Override // com.yy.hiyo.channel.base.service.j0
    public void Fr() {
        IsHaveFriendOnlineReq r0 = new IsHaveFriendOnlineReq.Builder().build();
        r.o().M(r0, new d(this));
    }

    public final void Th(@Nullable String r4, @Nullable String r5, @Nullable com.yy.base.callback.a<String> r6) {
        m.l("GameOperationModel", "changeRoom cid " + r4 + ", gid:" + r5, new Object[0]);
        r.o().N(r4, new QuickMatchOne4ClientReq.Builder().match_gid(r5).source_entry(163).build(), new b(r6));
    }

    public final void Zh(@Nullable String r4, @Nullable String r5, @Nullable com.yy.base.callback.a<Boolean> r6) {
        m.l("GameOperationModel", "queryMatchStatus cid " + r5 + ", gid:" + r4, new Object[0]);
        r.o().N(r5, new GetGameConveneStatusReq.Builder().game_id(r4).cid(r5).build(), new c(r6));
    }

    @Override // com.yy.hiyo.channel.base.service.j0
    @NotNull
    public GameOperationData a() {
        return Wh();
    }

    public final void bi(boolean r4, @Nullable String r5, @Nullable String r6, @Nullable final com.yy.base.callback.a<Boolean> r7) {
        m.l("GameOperationModel", "startOrCancelMatch cid " + r6 + ", gid:" + r5 + ", isStart:" + r4, new Object[0]);
        if (r4 == false) goto L5;
        GameConveneStatus r8 = GameConveneStatus.GAME_CONVENE_STATUS_CONVENING;
    L6:
        ReportGameConveneStatusReq r9 = new ReportGameConveneStatusReq.Builder().game_id(r5).game_convene_status(Integer.valueOf(r8.getValue())).cid(r6).build();
        p0.a r10 = p0.a;
        Object r11 = net.ihago.room.api.rrec.b.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r11, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r9, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.room.api.rrec.b) ((l) r11)).n(r9).d(r6).a().a(new GameOperationService$startOrCancelMatch$1(r7)).a(new GameOperationService$startOrCancelMatch$2(r7));
        return;
    L5:
        r8 = GameConveneStatus.GAME_CONVENE_STATUS_NOT_CONVENE;
        goto L6
    }

    @Override // com.yy.hiyo.channel.base.service.j0
    public void yI() {
        Wh().setInviteStatus(-1);
    }
}
