package com.yy.hiyo.channel.plugins.teamup.push;

import com.squareup.wire.AndroidMessage;
import com.yy.hiyo.proto.r;
import com.yy.hiyo.teamup.base.push.bean.TeamUpRecommendRoomBean;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.srv.teamupmatch.GetRecommendTeamReq;
import net.ihago.room.srv.teamupmatch.GetRecommendTeamRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements com.yy.hiyo.teamup.base.push.a {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetRecommendTeamRes> {
        final /* synthetic */ com.yy.appbase.callback.b<TeamUpRecommendRoomBean> g;

        b(com.yy.appbase.callback.b<TeamUpRecommendRoomBean> r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetRecommendTeamRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@NotNull String r5, int r6) {
            Intrinsics.checkNotNullParameter(r5, "reason");
            com.yy.base.logger.m.l("TeamUpNotifyService", "error code = " + r6, new Object[0]);
            com.yy.appbase.callback.b<TeamUpRecommendRoomBean> r0 = this.g;
            if (r0 == null) goto L6;
            r0.W8(r6, r5, new Object[0]);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetRecommendTeamRes) r1, r2, r4);
        }

        public void x(@NotNull GetRecommendTeamRes r4, long r5, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r4, "res");
            if (q(r5) == true) goto L5;
        L11:
            com.yy.base.logger.m.l("TeamUpNotifyService", "fail code = " + r5, new Object[0]);
            com.yy.appbase.callback.b<TeamUpRecommendRoomBean> r6 = this.g;
            if (r6 == null) goto L17;
            r6.W8((int) r5, "", new Object[0]);
            return;
        L17:
            return;
        L5:
            if (r4.__isDefaultInstance() == true) goto L11;
            if (r4.team.__isDefaultInstance() == true) goto L11;
            TeamUpRecommendRoomBean r8 = new TeamUpRecommendRoomBean();
            String r9 = r4.team.from_cid;
            Intrinsics.checkNotNullExpressionValue(r9, "res.team.from_cid");
            r8.setCid(r9);
            String r10 = r4.team.gid;
            Intrinsics.checkNotNullExpressionValue(r10, "res.team.gid");
            r8.setGid(r10);
            List<Long> r11 = r8.getUids();
            List<Long> r12 = r4.team.seat_users;
            Intrinsics.checkNotNullExpressionValue(r12, "res.team.seat_users");
            r11.addAll(r12);
            com.yy.base.logger.m.l("TeamUpNotifyService", "res = " + r4, new Object[0]);
            com.yy.appbase.callback.b<TeamUpRecommendRoomBean> r13 = this.g;
            if (r13 == null) goto L15;
            r13.O1(r8, new Object[0]);
            return;
        }
    }

    static {
        a = new a(null);
    }

    public k() {
    }

    @Override // com.yy.hiyo.teamup.base.push.a
    public void Kk(@Nullable com.yy.appbase.callback.b<TeamUpRecommendRoomBean> r4) {
        GetRecommendTeamReq r0 = new GetRecommendTeamReq.Builder().build();
        r.o().H(r0, new b(r4));
    }
}
