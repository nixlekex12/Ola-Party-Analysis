package com.yy.hiyo.channel.plugins.audiopk.invite.data;

import android.text.TextUtils;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.logger.m;
import com.yy.hiyo.proto.r;
import common.Page;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.roompk.AcceptReq;
import net.ihago.channel.srv.roompk.AcceptRes;
import net.ihago.channel.srv.roompk.CancelInviteReq;
import net.ihago.channel.srv.roompk.CancelInviteRes;
import net.ihago.channel.srv.roompk.CancelMatchReq;
import net.ihago.channel.srv.roompk.CancelMatchRes;
import net.ihago.channel.srv.roompk.GetConfigReq;
import net.ihago.channel.srv.roompk.GetEntryReq;
import net.ihago.channel.srv.roompk.GetEntryRes;
import net.ihago.channel.srv.roompk.InviteListReq;
import net.ihago.channel.srv.roompk.InviteListRes;
import net.ihago.channel.srv.roompk.InviteReq;
import net.ihago.channel.srv.roompk.InviteRes;
import net.ihago.channel.srv.roompk.MatchReq;
import net.ihago.channel.srv.roompk.MatchRes;
import net.ihago.channel.srv.roompk.Mode;
import net.ihago.channel.srv.roompk.RejectReq;
import net.ihago.channel.srv.roompk.RejectRes;
import net.ihago.channel.srv.roompk.SetMatchInviteSwitchReq;
import net.ihago.channel.srv.roompk.SetMatchInviteSwitchRes;
import net.ihago.money.api.pkreward.GetUserRewardInfoReq;
import net.ihago.money.api.pkreward.GetUserRewardInfoRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AudioPkInviteDataModel {

    @NotNull
    private final com.yy.hiyo.channel.plugins.audiopk.invite.data.c a;
    private int b;

    @NotNull
    private String c;

    @NotNull
    private final AudioPkInviteDataManager d;

    public static final class a implements t {
        final /* synthetic */ Function1<UserInfoKS, Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super UserInfoKS, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            this.a.invoke(null);
            m.l("FTAPkInviteDataModel", "getUserInfo is Empty!", new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfo");
            if ((!r3.isEmpty()) == false) goto L5;
            this.a.invoke(r3.get(0));
            return;
        L5:
            this.a.invoke(null);
            m.l("FTAPkInviteDataModel", "getUserInfo is Empty!", new Object[0]);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetUserRewardInfoRes> {
        final /* synthetic */ Function1<GetUserRewardInfoRes, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super GetUserRewardInfoRes, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetUserRewardInfoRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            this.g.invoke(null);
            m.d("FTAPkInviteDataModel", "getUserReward onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetUserRewardInfoRes) r1, r2, r4);
        }

        public void x(@NotNull GetUserRewardInfoRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            super.w(r4, r5, r7);
            m.l("FTAPkInviteDataModel", "getUserReward code: %d, msgTip: %s", new Object[]{Long.valueOf(r5), r7});
            if (r.u(r5) == false) goto L5;
            this.g.invoke(r4);
            return;
        L5:
            this.g.invoke(null);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<AcceptRes> {
        final /* synthetic */ String g;
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> h;
        final /* synthetic */ long i;

        c(String r1, com.yy.appbase.callback.b<Boolean> r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((AcceptRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            m.d("FTAPkInviteDataModel", "reqAcceptInvite onError code: %d, inviteId: %s, reason: %s", new Object[]{Integer.valueOf(r11), this.g, r10});
            com.yy.appbase.callback.b<Boolean> r0 = this.h;
            if (r0 == null) goto L5;
            r0.W8(r11, r10, new Object[0]);
        L5:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/accept", System.currentTimeMillis() - this.i, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((AcceptRes) r1, r2, r4);
        }

        public void x(@NotNull AcceptRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            m.l("FTAPkInviteDataModel", "reqAcceptInvite code: %d, inviteId: %s, msgTip: %s", new Object[]{Long.valueOf(r11), this.g, r13});
            if (q(r11) == false) goto L7;
            com.yy.appbase.callback.b<Boolean> r12 = this.h;
            if (r12 == null) goto L10;
            r12.O1(Boolean.TRUE, new Object[0]);
        L10:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/accept", System.currentTimeMillis() - this.i, q(r11), r11);
            return;
        L7:
            com.yy.appbase.callback.b<Boolean> r14 = this.h;
            if (r14 == null) goto L10;
            r14.W8((int) r11, r13, new Object[0]);
            goto L10
        }
    }

    public static final class d extends com.yy.hiyo.proto.callback.k<CancelInviteRes> {
        final /* synthetic */ String g;
        final /* synthetic */ Function1<Boolean, Unit> h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        d(String r1, Function1<? super Boolean, Unit> r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((CancelInviteRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r9, int r10) {
            m.d("FTAPkInviteDataModel", "reqCancelInvite onError code: %d, inviteId: %s, reason: %s", new Object[]{Integer.valueOf(r10), this.g, r9});
            this.h.invoke(Boolean.FALSE);
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/cancelInvite", System.currentTimeMillis() - this.i, false, r10);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CancelInviteRes) r1, r2, r4);
        }

        public void x(@NotNull CancelInviteRes r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, "res");
            m.l("FTAPkInviteDataModel", "reqCancelInvite code: %d, inviteId: %s, msgTip: %s", new Object[]{Long.valueOf(r9), this.g, r11});
            this.h.invoke(Boolean.valueOf(q(r9)));
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/cancelInvite", System.currentTimeMillis() - this.i, q(r9), r9);
        }
    }

    public static final class e extends com.yy.hiyo.proto.callback.k<CancelMatchRes> {
        final /* synthetic */ String g;
        final /* synthetic */ Function1<Boolean, Unit> h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        e(String r1, Function1<? super Boolean, Unit> r2, long r3) {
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
            x((CancelMatchRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r9, int r10) {
            m.d("FTAPkInviteDataModel", "reqCancelMatch onError code: %d, matchId: %s, reason: %s", new Object[]{Integer.valueOf(r10), this.g, r9});
            this.h.invoke(Boolean.FALSE);
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/cancelMatch", System.currentTimeMillis() - this.i, false, r10);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((CancelMatchRes) r1, r2, r4);
        }

        public void x(@NotNull CancelMatchRes r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, "res");
            m.l("FTAPkInviteDataModel", "reqCancelMatch code: %d, matchId: %s, msgTip: %s", new Object[]{Long.valueOf(r9), this.g, r11});
            this.h.invoke(Boolean.valueOf(q(r9)));
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/cancelMatch", System.currentTimeMillis() - this.i, q(r9), r9);
        }
    }

    public static final class f extends com.yy.hiyo.proto.callback.k<InviteListRes> {
        final /* synthetic */ AudioPkInviteDataModel g;
        final /* synthetic */ long h;

        f(AudioPkInviteDataModel r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((InviteListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r8, int r9) {
            super.u(r8, r9);
            m.d("FTAPkInviteDataModel", "getInviteConfig onError code: %d, reason: %s", new Object[]{Integer.valueOf(r9), r8});
            long r5 = r9;
            AudioPkInviteDataModel.a(this.g).e(r5, null);
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/inviteList", System.currentTimeMillis() - this.h, false, r5);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((InviteListRes) r1, r2, r4);
        }

        public void x(@NotNull InviteListRes r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, "res");
            super.w(r8, r9, r11);
            m.l("FTAPkInviteDataModel", "reqInviteConfig code: %d, msgTip: %s", new Object[]{Long.valueOf(r9), r11});
            AudioPkInviteDataModel.a(this.g).e(r9, r8);
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/inviteList", System.currentTimeMillis() - this.h, q(r9), r9);
        }
    }

    public static final class g extends com.yy.hiyo.proto.callback.k<InviteListRes> {
        final /* synthetic */ AudioPkInviteDataModel g;
        final /* synthetic */ Function1<Boolean, Unit> h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        g(AudioPkInviteDataModel r1, Function1<? super Boolean, Unit> r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((InviteListRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r8, int r9) {
            super.u(r8, r9);
            m.d("FTAPkInviteDataModel", "reqInviteListMore onError code: %d, reason: %s", new Object[]{Integer.valueOf(r9), r8});
            long r5 = r9;
            AudioPkInviteDataModel.a(this.g).e(r5, null);
            this.h.invoke(Boolean.TRUE);
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/inviteList", System.currentTimeMillis() - this.i, false, r5);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((InviteListRes) r1, r2, r4);
        }

        public void x(@NotNull InviteListRes r9, long r10, @Nullable String r12) {
            Intrinsics.checkNotNullParameter(r9, "res");
            super.w(r9, r10, r12);
            m.l("FTAPkInviteDataModel", "reqInviteListMore code: %d, msgTip: %s", new Object[]{Long.valueOf(r10), r12});
            AudioPkInviteDataModel.a(this.g).f(r10, r9, this.h);
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/inviteList", System.currentTimeMillis() - this.i, q(r10), r10);
        }
    }

    public static final class h extends com.yy.hiyo.proto.callback.k<InviteRes> {
        final /* synthetic */ com.yy.appbase.callback.b<String> g;
        final /* synthetic */ long h;

        h(com.yy.appbase.callback.b<String> r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 500;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((InviteRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            m.d("FTAPkInviteDataModel", "reqInviteOther onError code: %d, reason: %s", new Object[]{Integer.valueOf(r11), r10});
            com.yy.appbase.callback.b<String> r0 = this.g;
            if (r0 == null) goto L5;
            r0.W8(r11, r10, new Object[0]);
        L5:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/invite", System.currentTimeMillis() - this.h, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((InviteRes) r1, r2, r4);
        }

        public void x(@NotNull InviteRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            m.l("FTAPkInviteDataModel", "reqInviteConfig code: %d, invite_id: %s", new Object[]{Long.valueOf(r11), r10.invite_id});
            if (q(r11) == false) goto L7;
            com.yy.appbase.callback.b<String> r14 = this.g;
            if (r14 == null) goto L10;
            r14.O1(r10.invite_id, new Object[0]);
        L10:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/invite", System.currentTimeMillis() - this.h, q(r11), r11);
            return;
        L7:
            com.yy.appbase.callback.b<String> r12 = this.g;
            if (r12 == null) goto L10;
            r12.W8((int) r11, r13, new Object[0]);
            goto L10
        }
    }

    public static final class i extends com.yy.hiyo.proto.callback.k<MatchRes> {
        final /* synthetic */ com.yy.appbase.callback.b<String> g;
        final /* synthetic */ long h;

        i(com.yy.appbase.callback.b<String> r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 500;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((MatchRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            m.d("FTAPkInviteDataModel", "reqMatch onError code: %d, reason: %s", new Object[]{Integer.valueOf(r11), r10});
            com.yy.appbase.callback.b<String> r0 = this.g;
            if (r0 == null) goto L5;
            r0.W8(r11, r10, new Object[0]);
        L5:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/match", System.currentTimeMillis() - this.h, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((MatchRes) r1, r2, r4);
        }

        public void x(@NotNull MatchRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            m.l("FTAPkInviteDataModel", "reqMatch code: %d, match_id: %s, msgTip: %s", new Object[]{Long.valueOf(r11), r10.match_id, r13});
            if (q(r11) == false) goto L7;
            com.yy.appbase.callback.b<String> r14 = this.g;
            if (r14 == null) goto L10;
            r14.O1(r10.match_id, new Object[0]);
        L10:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/match", System.currentTimeMillis() - this.h, q(r11), r11);
            return;
        L7:
            com.yy.appbase.callback.b<String> r12 = this.g;
            if (r12 == null) goto L10;
            r12.W8((int) r11, r13, new Object[0]);
            goto L10
        }
    }

    public static final class j extends com.yy.hiyo.proto.callback.k<GetEntryRes> {
        final /* synthetic */ com.yy.appbase.callback.b<Boolean> g;
        final /* synthetic */ long h;

        j(com.yy.appbase.callback.b<Boolean> r1, long r2) {
            this.g = r1;
            this.h = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetEntryRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r10, int r11) {
            m.d("FTAPkInviteDataModel", "reqPkOpen onError code: %d, reason: %s", new Object[]{Integer.valueOf(r11), r10});
            com.yy.appbase.callback.b<Boolean> r0 = this.g;
            if (r0 == null) goto L5;
            r0.W8(r11, r10, new Object[0]);
        L5:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/entry", System.currentTimeMillis() - this.h, false, r11);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetEntryRes) r1, r2, r4);
        }

        public void x(@NotNull GetEntryRes r10, long r11, @Nullable String r13) {
            Intrinsics.checkNotNullParameter(r10, "res");
            m.l("FTAPkInviteDataModel", "reqPkOpen code: %d, msgTip: %s, show: %b", new Object[]{Long.valueOf(r11), r13, r10.show});
            if (q(r11) == false) goto L7;
            com.yy.appbase.callback.b<Boolean> r14 = this.g;
            if (r14 == null) goto L10;
            r14.O1(r10.show, new Object[0]);
        L10:
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/entry", System.currentTimeMillis() - this.h, q(r11), r11);
            return;
        L7:
            com.yy.appbase.callback.b<Boolean> r12 = this.g;
            if (r12 == null) goto L10;
            r12.W8((int) r11, r13, new Object[0]);
            goto L10
        }
    }

    public static final class k extends com.yy.hiyo.proto.callback.k<RejectRes> {
        final /* synthetic */ String g;
        final /* synthetic */ Function1<Boolean, Unit> h;
        final /* synthetic */ long i;

        /* JADX WARN: Multi-variable type inference failed */
        k(String r1, Function1<? super Boolean, Unit> r2, long r3) {
            this.g = r1;
            this.h = r2;
            this.i = r3;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((RejectRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r9, int r10) {
            m.d("FTAPkInviteDataModel", "reqRejectInvite onError code: %d, inviteId: %s, reason: %s", new Object[]{Integer.valueOf(r10), this.g, r9});
            this.h.invoke(Boolean.FALSE);
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/reject", System.currentTimeMillis() - this.i, false, r10);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((RejectRes) r1, r2, r4);
        }

        public void x(@NotNull RejectRes r8, long r9, @Nullable String r11) {
            Intrinsics.checkNotNullParameter(r8, "res");
            m.l("FTAPkInviteDataModel", "reqRejectInvite code: %d, inviteId: %s, msgTip: %s", new Object[]{Long.valueOf(r9), this.g, r11});
            this.h.invoke(Boolean.valueOf(q(r9)));
            com.yy.hiyo.channel.plugins.audiopk.a.a.a("audiopk/reject", System.currentTimeMillis() - this.i, q(r9), r9);
        }
    }

    public static final class l extends com.yy.hiyo.proto.callback.k<SetMatchInviteSwitchRes> {
        final /* synthetic */ Function1<Boolean, Unit> g;

        /* JADX WARN: Multi-variable type inference failed */
        l(Function1<? super Boolean, Unit> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public long j() {
            return 500;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetMatchInviteSwitchRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("FTAPkInviteDataModel", "switchMatchInviteStatus onError code: %d, reason: %s", new Object[]{Integer.valueOf(r4), r3});
            this.g.invoke(Boolean.FALSE);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetMatchInviteSwitchRes) r1, r2, r4);
        }

        public void x(@NotNull SetMatchInviteSwitchRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            m.l("FTAPkInviteDataModel", "switchMatchInviteStatus code: %d, reason: %s", new Object[]{Long.valueOf(r4), r6});
            this.g.invoke(Boolean.valueOf(q(r4)));
        }
    }

    public AudioPkInviteDataModel(@NotNull com.yy.hiyo.channel.plugins.audiopk.invite.data.c r3) {
        Intrinsics.checkNotNullParameter(r3, "modelCallback");
        this.a = r3;
        this.b = Mode.MODE_4v4.getValue();
        this.c = "room";
        this.d = new AudioPkInviteDataManager();
        m.l("FTAPkInviteDataModel", "AudioPkInviteDataModel channelId: %s", new Object[]{d()});
    }

    public static final /* synthetic */ AudioPkInviteDataManager a(AudioPkInviteDataModel r0) {
        return r0.d;
    }

    public static final /* synthetic */ void b(AudioPkInviteDataModel r0, long r1, Function1 r3) {
        r0.f(r1, r3);
    }

    public static final /* synthetic */ void c(AudioPkInviteDataModel r0, long r1, Function1 r3) {
        r0.g(r1, r3);
    }

    private final String d() {
        return this.a.e();
    }

    private final void f(long r3, Function1<? super UserInfoKS, Unit> r5) {
        ((g0) ServiceManagerProxy.getService(g0.class)).EB(r3, new a(r5));
    }

    private final void g(long r2, Function1<? super GetUserRewardInfoRes, Unit> r4) {
        s(new GetUserRewardInfoReq.Builder().uid(Long.valueOf(r2)).build(), new b(r4));
    }

    public static /* synthetic */ void o(AudioPkInviteDataModel r14, long r15, String r17, boolean r18, String r19, long r20, com.yy.appbase.callback.b r22, String r23, String r24, int r25, Object r26) {
        if ((r25 & 16) == 0) goto L5;
        long r9 = 0;
    L7:
        if ((r25 & 64) == 0) goto L9;
        String r12 = null;
    L11:
        if ((r25 & TJ.FLAG_FORCESSE3) == 0) goto L13;
        String r13 = null;
    L14:
        r14.n(r15, r17, r18, r19, r9, r22, r12, r13);
        return;
    L13:
        r13 = r24;
        goto L14
    L9:
        r12 = r23;
        goto L11
    L5:
        r9 = r20;
        goto L7
    }

    private final <REQ extends AndroidMessage<REQ, ?>, RES extends AndroidMessage<RES, ?>> void s(REQ r3, com.yy.hiyo.proto.callback.d<RES> r4) {
        r.o().N(d(), r3, r4);
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.audiopk.invite.data.h e() {
        return this.d.c();
    }

    public final void h(@NotNull String r5, @Nullable com.yy.appbase.callback.b<Boolean> r6) {
        Intrinsics.checkNotNullParameter(r5, "inviteId");
        m.l("FTAPkInviteDataModel", "reqAcceptInvite inviteId: %s", new Object[]{r5});
        s(new AcceptReq.Builder().invite_id(r5).build(), new c(r5, r6, System.currentTimeMillis()));
    }

    public final void i(@NotNull String r5, @NotNull Function1<? super Boolean, Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "inviteId");
        Intrinsics.checkNotNullParameter(r6, "callback");
        m.l("FTAPkInviteDataModel", "reqCancelInvite inviteId: %s", new Object[]{r5});
        s(new CancelInviteReq.Builder().invite_id(r5).build(), new d(r5, r6, System.currentTimeMillis()));
    }

    public final void j(@NotNull String r5, @NotNull Function1<? super Boolean, Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "matchId");
        Intrinsics.checkNotNullParameter(r6, "callback");
        m.l("FTAPkInviteDataModel", "reqCancelMatch matchId: %s", new Object[]{r5});
        s(new CancelMatchReq.Builder().cid(d()).match_id(r5).build(), new e(r5, r6, System.currentTimeMillis()));
    }

    public final void k() {
        final long r2 = com.yy.appbase.account.b.n();
        m.l("FTAPkInviteDataModel", "reqInviteConfig, ownerUid:" + r2, new Object[0]);
        GetConfigReq r6 = new GetConfigReq();
        final long r4 = System.currentTimeMillis();
        s(r6, new AudioPkInviteDataModel$reqInviteConfig$1(this, r2, r4));
    }

    public final void l() {
        m.l("FTAPkInviteDataModel", "reqInviteList", new Object[0]);
        InviteListReq.Builder r0 = new InviteListReq.Builder().cid(d()).mode(Integer.valueOf(this.b)).source(this.c);
        r0.page(new Page.Builder().snap(0L).build());
        long r1 = System.currentTimeMillis();
        s(r0.build(), new f(this, r1));
    }

    public final void m(@NotNull Function1<? super Boolean, Unit> r5) {
        Intrinsics.checkNotNullParameter(r5, "callback");
        m.l("FTAPkInviteDataModel", "reqInviteListMore", new Object[0]);
        InviteListReq.Builder r0 = new InviteListReq.Builder().cid(d()).mode(Integer.valueOf(this.b)).source(this.c);
        com.yy.hiyo.channel.plugins.audiopk.invite.data.f r1 = this.d.c().b().f();
        if (r1 == null) goto L7;
        r.d r2 = r1.a();
        if (r2 == null) goto L7;
        r0.page(r.z(r2));
    L7:
        long r3 = System.currentTimeMillis();
        s(r0.build(), new g(this, r5, r3));
    }

    public final void n(long r4, @NotNull String r6, boolean r7, @NotNull String r8, long r9, @Nullable com.yy.appbase.callback.b<String> r11, @Nullable String r12, @Nullable String r13) {
        Intrinsics.checkNotNullParameter(r6, "punishId");
        Intrinsics.checkNotNullParameter(r8, "otherCid");
        m.l("FTAPkInviteDataModel", "reqInviteOther uid: %d, punishId: %s, otherCid: %s, duration: %d", new Object[]{Long.valueOf(r4), r6, r8, Long.valueOf(r9)});
        InviteReq.Builder r10 = new InviteReq.Builder().cid(d()).mode(Integer.valueOf(this.b)).source(this.c).play_again(Boolean.valueOf(r7)).play_again_cid(r8);
        if (TextUtils.isEmpty(r13) == true) goto L5;
        r10.custom_punish_msg(r13);
    L7:
        if (r9 <= 0) goto L9;
        r10.pk_duration(Long.valueOf(r9));
    L9:
        if (r12 == null) goto L11;
        r10.to_cid(r12);
    L12:
        s(r10.build(), new h(r11, System.currentTimeMillis()));
        return;
    L11:
        r10.to_uid(Long.valueOf(r4));
        goto L12
    L5:
        r10.punish_id(r6);
        goto L7
    }

    public final void p(@NotNull String r4, @Nullable com.yy.appbase.callback.b<String> r5) {
        Intrinsics.checkNotNullParameter(r4, "punishId");
        m.l("FTAPkInviteDataModel", "reqMatch punishId: %s", new Object[]{r4});
        s(new MatchReq.Builder().cid(d()).mode(Integer.valueOf(this.b)).source(this.c).punish_id(r4).build(), new i(r5, System.currentTimeMillis()));
    }

    public final void q(@Nullable com.yy.appbase.callback.b<Boolean> r5) {
        m.l("FTAPkInviteDataModel", "reqPkOpen channelId: %s", new Object[]{d()});
        s(new GetEntryReq.Builder().cid(d()).build(), new j(r5, System.currentTimeMillis()));
    }

    public final void r(@NotNull String r5, @NotNull Function1<? super Boolean, Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "inviteId");
        Intrinsics.checkNotNullParameter(r6, "callback");
        m.l("FTAPkInviteDataModel", "reqRejectInvite inviteId: %s", new Object[]{r5});
        s(new RejectReq.Builder().invite_id(r5).build(), new k(r5, r6, System.currentTimeMillis()));
    }

    public final void t(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "source");
        this.b = r3;
        this.c = r2;
    }

    public final void u(boolean r2, @NotNull Function1<? super Boolean, Unit> r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        s(new SetMatchInviteSwitchReq.Builder().do_not_accept(Boolean.valueOf(r2)).build(), new l(r3));
    }
}
