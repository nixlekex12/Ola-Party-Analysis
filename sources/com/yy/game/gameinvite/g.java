package com.yy.game.gameinvite;

import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.game.base.GameNotificationDef;
import com.yy.hiyo.game.base.IMGameCancelReqBean;
import com.yy.hiyo.game.base.IMGameReqBean;
import com.yy.hiyo.game.base.IMGameResBean;
import com.yy.hiyo.game.base.IMPKAcceptReqBean;
import com.yy.hiyo.game.base.IMPKAcceptResBean;
import com.yy.hiyo.game.base.PkGameResource;
import com.yy.hiyo.game.service.callback.j;
import com.yy.hiyo.proto.r;
import common.Header;
import ikxd.pkgame.IKXDPKGameUri;
import ikxd.pkgame.IKXDPkGameProto;
import ikxd.pkgame.PPkGameImPkAcceptReq;
import ikxd.pkgame.PPkGameImPkAcceptRes;
import ikxd.pkgame.PPkGameImPkCancelReq;
import ikxd.pkgame.PPkGameImPkReq;
import ikxd.pkgame.PPkGameImPkRes;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    class a extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ j d;
        final /* synthetic */ IMGameReqBean f;
        final /* synthetic */ boolean g;
        final /* synthetic */ Map h;

        /* JADX INFO: renamed from: com.yy.game.gameinvite.g$a$a, reason: collision with other inner class name */
        class RunnableC0868a implements Runnable {
            final /* synthetic */ a a;

            RunnableC0868a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                a r0 = this.a;
                j r1 = r0.d;
                if (r1 == null) goto L6;
                r1.g(r0.f);
                return;
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ a b;

            b(a r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (this.a != 1017) goto L5;
                ToastUtils.r(x0.k(R.string.tips_cross_area_invite_fail));
            L5:
                a r0 = this.b;
                j r1 = r0.d;
                if (r1 == null) goto L9;
                r1.g(r0.f);
                return;
            }
        }

        a(j r1, IMGameReqBean r2, boolean r3, Map r4) {
            this.d = r1;
            this.f = r2;
            this.g = r3;
            this.h = r4;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, String r4, int r5) {
            m.l("PkGameProtocolHelper", "retryWhenError canRetry: " + r3 + ", reason: " + r4 + ", code: " + r5, new Object[0]);
            u.W(new b(this, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new RunnableC0868a(this));
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r7) {
            m.l("PkGameProtocolHelper", "gamePkRequest onResponse", new Object[0]);
            if (r7 != null) goto L9;
            m.d("PkGameProtocolHelper", "onResponse response is null", new Object[0]);
            j r8 = this.d;
            if (r8 == null) goto L25;
            r8.g(this.f);
            return;
        L25:
            return;
        L9:
            if (r7.uri != null) goto L14;
            m.d("PkGameProtocolHelper", "onResponse response uri is null", new Object[0]);
            j r9 = this.d;
            if (r9 == null) goto L26;
            r9.g(this.f);
            return;
        L26:
            return;
        L14:
            m.l("PkGameProtocolHelper", "onResponse response uri: " + r7.uri + ", code: " + r7.header.code, new Object[0]);
            if (r7.uri != IKXDPKGameUri.kUriIKXDPkGameImPkRes) goto L27;
            PPkGameImPkRes r0 = r7.im_pk_res;
            if (r7.header.code.longValue() != 1017) goto L22;
            ToastUtils.r(x0.k(R.string.tips_cross_area_invite_fail));
            j r10 = this.d;
            if (r10 == null) goto L28;
            r10.g(this.f);
            return;
        L28:
            return;
        L22:
            if (this.d == null) goto L30;
            this.d.e(IMGameResBean.newBuilder().fromType(r0.from_type.longValue()).gameId(r0.game_id).pk_id(r0.pk_id).reqTime(r0.req_time.longValue() * 1000).targetUid(r0.target_uid.longValue()).isGoldGame(r0.is_gold.booleanValue()).timeout(r0.timeout.longValue()).code(r7.header.code.longValue()).build(), this.g, this.h);
            return;
        L30:
            return;
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ j d;
        final /* synthetic */ IMGameReqBean f;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                b r0 = this.a;
                j r1 = r0.d;
                if (r1 == null) goto L6;
                r1.g(r0.f);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.game.gameinvite.g$b$b, reason: collision with other inner class name */
        class RunnableC0869b implements Runnable {
            final /* synthetic */ b a;

            RunnableC0869b(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                b r0 = this.a;
                j r1 = r0.d;
                if (r1 == null) goto L6;
                r1.g(r0.f);
                return;
            }
        }

        b(j r1, IMGameReqBean r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            u.W(new RunnableC0869b(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new a(this));
            return false;
        }

        public void m(@Nullable IKXDPkGameProto r7) {
            m.l("PkGameProtocolHelper", "gamePkRequest onResponse", new Object[0]);
            if (r7 != null) goto L8;
            j r8 = this.d;
            if (r8 == null) goto L13;
            r8.g(this.f);
            return;
        L13:
            return;
        L8:
            if (r7.uri != IKXDPKGameUri.kUriIKXDPkGameImPkRes) goto L15;
            m.l("PkGameProtocolHelper", "kUriIKXDPkGameImPkRes", new Object[0]);
            PPkGameImPkRes r0 = r7.im_pk_res;
            if (this.d == null) goto L16;
            IMGameResBean r9 = IMGameResBean.newBuilder().fromType(r0.from_type.longValue()).gameId(r0.game_id).pk_id(r0.pk_id).reqTime(r0.req_time.longValue() * 1000).targetUid(r0.target_uid.longValue()).isGoldGame(r0.is_gold.booleanValue()).timeout(r0.timeout.longValue()).coinGradeType(r0.gold_grade.intValue()).code(r7.header.code.longValue()).build();
            this.d.h(r9);
            return;
        L16:
            return;
        }
    }

    class c extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ j d;

        c(j r1) {
            this.d = r1;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        public void m(@Nullable IKXDPkGameProto r3) {
            if (r3 != null) goto L4;
            return;
        L4:
            if (r3.uri != IKXDPKGameUri.kUriIKXDPkGameImPkCancelRes) goto L10;
            m.l("PkGameProtocolHelper", "kUriIKXDPkGameImPkCancelRes", new Object[0]);
            j r4 = this.d;
            if (r4 == null) goto L11;
            r4.f();
            return;
        L11:
            return;
        }
    }

    class d extends com.yy.hiyo.proto.callback.d<IKXDPkGameProto> {
        final /* synthetic */ j d;
        final /* synthetic */ IMPKAcceptReqBean f;

        d(j r1, IMPKAcceptReqBean r2) {
            this.d = r1;
            this.f = r2;
        }

        @Override // com.yy.hiyo.proto.callback.d, com.yy.hiyo.proto.callback.b
        public /* bridge */ /* synthetic */ void e(@Nullable Object r1) {
            m((IKXDPkGameProto) r1);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            return true;
        }

        public void m(@Nullable IKXDPkGameProto r6) {
            if (r6 != null) goto L4;
            return;
        L4:
            if (r6.uri != IKXDPKGameUri.kUriIKXDPkGameImPkAcceptRes) goto L14;
            PPkGameImPkAcceptRes r0 = r6.im_pk_accept_res;
            m.l("PkGameProtocolHelper", "PkAcceptRes isGoldGame :%b", new Object[]{r0.is_gold});
            IMPKAcceptResBean r7 = IMPKAcceptResBean.newBuilder().accept(r0.accept.booleanValue()).gameId(r0.gameid).fromType(r0.from_type.longValue()).inviteUid(r0.invite_uid.longValue()).pkId(r0.pk_id).resource(PkGameResource.newBuilder().roomid(r0.resource.roomId).token(r0.resource.token.toByteArray()).url(r0.resource.url).payload(r0.resource.info_payload).build()).coinGradeType(r0.gold_grade.intValue()).isGoldGame(r0.is_gold.booleanValue()).code(r6.header.code.longValue()).build();
            j r1 = this.d;
            if (r1 == null) goto L9;
            r1.b(r7);
        L9:
            if (this.f.isAccept() == false) goto L11;
            z.i().l(y.b(GameNotificationDef.GAME_ACCEPT_INVITE, r0.invite_uid));
            return;
        L11:
            z.i().l(y.b(GameNotificationDef.GAME_REJECT_INVITE, r7));
            return;
        }
    }

    public static void a(IMPKAcceptReqBean r6, j r7) {
        if (r6 != null) goto L6;
        m.d("PkGameProtocolHelper", "gameReq null", new Object[0]);
        return;
    L6:
        PPkGameImPkAcceptReq r2 = new PPkGameImPkAcceptReq.Builder().accept(Boolean.valueOf(r6.isAccept())).my_nick(r6.getMyNick()).my_pic_url(r6.getMyPicUrl()).pk_id(r6.getPkId()).my_sex(Integer.valueOf(r6.getMySex())).gold_grade(Integer.valueOf(r6.getCoinGradeType())).is_new_user(Boolean.valueOf(com.yy.appbase.account.b.u())).refuse_type(0).game_ver(Long.valueOf(p1.P(r6.getGameVersion()))).is_gold(Boolean.valueOf(r6.isGoldGame())).build();
        Header r3 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r4 = new IKXDPkGameProto.Builder().header(r3).uri(IKXDPKGameUri.kUriIKXDPkGameImPkAcceptReq).im_pk_accept_req(r2).build();
        m.l("PkGameProtocolHelper", "gamePKAcceptReq==>seqid=%s", new Object[]{r3.seqid});
        r.o().G(r4, new d(r7, r6));
    }

    public static void b(IMGameCancelReqBean r3, j r4) {
        PPkGameImPkCancelReq r5 = new PPkGameImPkCancelReq.Builder().target_uid(Long.valueOf(r3.getTargetUid())).pk_id(r3.getPkId()).build();
        Header r0 = r.o().l("ikxd_pkgame_d");
        IKXDPkGameProto r6 = new IKXDPkGameProto.Builder().header(r0).uri(IKXDPKGameUri.kUriIKXDPkGameImPkCancelReq).im_pk_cancel_req(r5).build();
        r.o().G(r6, new c(r4));
    }

    public static void c(IMGameReqBean r6, Map<String, Integer> r7, j r8) {
        m.l("PkGameProtocolHelper", "gamePkRequest", new Object[0]);
        if (com.yy.base.g.f == false) goto L5;
        m.l("PkGameProtocolHelper", "gamePkRequest IMGameReqBean %s", new Object[]{new com.google.gson.e().u(r6)});
    L5:
        String r0 = r6.getGameId();
        String r1 = r6.getMyNick();
        String r2 = r6.getMyPicUrl();
        PPkGameImPkReq.Builder r3 = new PPkGameImPkReq.Builder().target_uid(Long.valueOf(r6.getTargetUid()));
        if (r0 != null) goto L8;
        r0 = "";
    L8:
        PPkGameImPkReq.Builder r4 = r3.game_id(r0);
        if (r1 != null) goto L11;
        r1 = "";
    L11:
        PPkGameImPkReq.Builder r5 = r4.my_nick(r1).is_new_user(Boolean.valueOf(com.yy.appbase.account.b.u()));
        if (r2 != null) goto L14;
        r2 = "";
    L14:
        PPkGameImPkReq.Builder r9 = r5.my_pic_url(r2).from_type(Long.valueOf(r6.getFromType())).my_sex(Integer.valueOf(r6.getMySex())).is_gold(Boolean.valueOf(r6.isGoldGame())).gold_grade(Integer.valueOf(r6.getCoinGradeType())).b_experiment(Boolean.valueOf(r6.isExperiment())).game_ver(Long.valueOf(p1.P(r6.getGameVersion())));
        if (r7.get(r6.getGameId()) == null) goto L17;
        r9.game_defeat_count(r7.get(r6.getGameId()));
    L17:
        r.o().G(new IKXDPkGameProto.Builder().header(r.o().l("ikxd_pkgame_d")).uri(IKXDPKGameUri.kUriIKXDPkGameImPkReq).im_pk_req(r9.build()).build(), new b(r8, r6));
    }

    public static void d(IMGameReqBean r6, Map<String, Integer> r7, j r8, boolean r9, Map<String, Object> r10) {
        m.l("PkGameProtocolHelper", "gamePkRequest", new Object[0]);
        if (com.yy.base.g.f == false) goto L5;
        m.l("PkGameProtocolHelper", "gamePkRequest IMGameReqBean %s", new Object[]{new com.google.gson.e().u(r6)});
    L5:
        String r0 = r6.getGameId();
        String r1 = r6.getMyNick();
        String r2 = r6.getMyPicUrl();
        PPkGameImPkReq.Builder r3 = new PPkGameImPkReq.Builder().target_uid(Long.valueOf(r6.getTargetUid()));
        if (r0 != null) goto L8;
        r0 = "";
    L8:
        PPkGameImPkReq.Builder r4 = r3.game_id(r0);
        if (r1 != null) goto L11;
        r1 = "";
    L11:
        PPkGameImPkReq.Builder r5 = r4.my_nick(r1).is_new_user(Boolean.valueOf(com.yy.appbase.account.b.u()));
        if (r2 != null) goto L14;
        r2 = "";
    L14:
        PPkGameImPkReq.Builder r11 = r5.my_pic_url(r2).from_type(Long.valueOf(r6.getFromType())).my_sex(Integer.valueOf(r6.getMySex())).is_gold(Boolean.valueOf(r6.isGoldGame())).b_experiment(Boolean.valueOf(r6.isExperiment())).game_ver(Long.valueOf(p1.P(r6.getGameVersion())));
        if (r7.get(r6.getGameId()) == null) goto L17;
        r11.game_defeat_count(r7.get(r6.getGameId()));
    L17:
        r.o().G(new IKXDPkGameProto.Builder().header(r.o().l("ikxd_pkgame_d")).uri(IKXDPKGameUri.kUriIKXDPkGameImPkReq).im_pk_req(r11.build()).build(), new a(r8, r6, r9, r10));
    }
}
