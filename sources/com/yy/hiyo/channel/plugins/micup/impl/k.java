package com.yy.hiyo.channel.plugins.micup.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.a0;
import com.yy.framework.core.t;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.cbase.model.bean.RoomData;
import common.Header;
import common.Result;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.ihago.room.srv.micup.DataType;
import net.ihago.room.srv.micup.DeterminationNotify;
import net.ihago.room.srv.micup.DeterminationReq;
import net.ihago.room.srv.micup.DeterminationRes;
import net.ihago.room.srv.micup.ECode;
import net.ihago.room.srv.micup.ExtendInfo;
import net.ihago.room.srv.micup.ExtendKey;
import net.ihago.room.srv.micup.GetRoundInfoReq;
import net.ihago.room.srv.micup.GetRoundInfoRes;
import net.ihago.room.srv.micup.GetTheChanceNotify;
import net.ihago.room.srv.micup.GetTheChanceReq;
import net.ihago.room.srv.micup.GetTheChanceRes;
import net.ihago.room.srv.micup.MicUPNotify;
import net.ihago.room.srv.micup.NextRoundNotify;
import net.ihago.room.srv.micup.PlayerInfo;
import net.ihago.room.srv.micup.RoundStatus;
import net.ihago.room.srv.micup.SongInfo;
import net.ihago.room.srv.micup.Uri;
import net.ihago.room.srv.micup.WaitDetermineNotify;
import okio.ByteString;

/* JADX INFO: loaded from: classes7.dex */
public class k implements com.yy.hiyo.channel.plugins.micup.interfaces.i {
    private String a;
    private com.yy.hiyo.channel.plugins.micup.interfaces.b b;
    private boolean c;
    private com.yy.hiyo.channel.plugins.micup.interfaces.l d;
    private com.yy.hiyo.channel.plugins.micup.bean.c e;
    private com.yy.hiyo.channel.base.service.j f;
    private RoomData g;
    private com.yy.hiyo.channel.plugins.micup.interfaces.a h;
    private boolean i;
    private Runnable j;
    private com.yy.hiyo.proto.callback.f<MicUPNotify> k;
    private t l;

    class a implements com.yy.hiyo.proto.callback.f<MicUPNotify> {
        final /* synthetic */ k a;

        a(k r1) {
            this.a = r1;
        }

        private boolean a(@NonNull MicUPNotify r6) {
            if (r6 != null) goto L6;
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "notify null!!!", new Object[0]);
            return true;
        L6:
            Header r7 = r6.header;
            String r3 = "";
            if (r7 == null) goto L9;
            String r8 = r7.roomid;
        L11:
            if (k.j(this.a) == null) goto L14;
            r3 = k.j(this.a).getRoomId();
        L14:
            if (p1.G(r8) == true) goto L16;
        L20:
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "notify room id not equal!!!,cur:%s, notify:%s", new Object[]{r3, r8});
            return true;
        L16:
            if (p1.G(r3) == false) goto L20;
            if (r8.equals(r3) == false) goto L20;
            return false;
        L9:
            r8 = "";
            goto L11
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void b(@NonNull MicUPNotify r3) {
            if (a(r3) == false) goto L6;
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "onNotify", new Object[0]);
            return;
        L6:
            Uri r0 = r3.uri;
            if (r0 != Uri.kUriNextRound) goto L10;
            k.d(this.a, r3.next_round);
            return;
        L10:
            if (r0 != Uri.kUriGetTheChance) goto L13;
            k.e(this.a, r3.get_the_chance);
            return;
        L13:
            if (r0 != Uri.kUriDetermination) goto L16;
            k.h(this.a, r3.determination);
            return;
        L16:
            if (r0 != Uri.kUriWaitDetermine) goto L22;
            k.i(this.a, r3.wait_determine);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public String h1() {
            return "net.ihago.room.srv.micup";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(@NonNull Object r1) {
            b((MicUPNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    class b extends com.yy.hiyo.proto.callback.d<GetTheChanceRes> {
        final /* synthetic */ int d;
        final /* synthetic */ int f;
        final /* synthetic */ com.yy.base.callback.a g;
        final /* synthetic */ k h;

        b(k r1, int r2, int r3, com.yy.base.callback.a r4) {
            this.h = r1;
            this.d = r2;
            this.f = r3;
            this.g = r4;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "tryGetTheChance retryWhenError,round:%d, term:%d", new Object[]{Integer.valueOf(this.d), Integer.valueOf(this.f)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "tryGetTheChance retryWhenTimeout,round:%d, term:%d", new Object[]{Integer.valueOf(this.d), Integer.valueOf(this.f)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetTheChanceRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetTheChanceRes r5, long r6, String r8) {
            super.l(r5, r6, r8);
            if (r5 != null) goto L6;
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "tryGetTheChance response null!!!,round:%d, term:%d", new Object[]{Integer.valueOf(this.d), Integer.valueOf(this.f)});
            return;
        L6:
            boolean r1 = r5.is_success.booleanValue();
            com.yy.base.logger.m.l("FTMicUpDataFetcher", "tryGetTheChance isSuccess:%b", new Object[]{Boolean.valueOf(r1)});
            Result r7 = r5.res;
            com.yy.base.callback.a r9 = this.g;
            if (r9 == null) goto L9;
            r9.onResponse(Boolean.valueOf(r1));
        L9:
            k.p(p1.p("tryGetTheChance round:%d, term:%d", new Object[]{Integer.valueOf(this.d), Integer.valueOf(this.f)}), r7);
        }
    }

    class c extends com.yy.hiyo.proto.callback.d<DeterminationRes> {
        final /* synthetic */ String d;
        final /* synthetic */ k f;

        c(k r1, String r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "retryWhenError %s,can retry:%s, reason:%s, code:%d", new Object[]{this.d, Boolean.valueOf(r4), r5, Integer.valueOf(r6)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "retryWhenTimeout %s,can retry:%s", new Object[]{this.d, Boolean.valueOf(r4)});
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull DeterminationRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull DeterminationRes r1, long r2, String r4) {
            super.l(r1, r2, r4);
            if (r1 != null) goto L6;
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "identifyAudio response null!!!", new Object[0]);
            return;
        L6:
            k.p(r4, r1.res);
        }
    }

    class d extends com.yy.hiyo.proto.callback.d<GetRoundInfoRes> {
        final /* synthetic */ boolean d;
        final /* synthetic */ k f;

        d(k r1, boolean r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r3, String r4, int r5) {
            com.yy.base.logger.m.d("FTMicUpDataFetcher", p1.p("fetchRoundInfos retryWhenError!!! canRetry:%b, reason:%s, code:%d ,need retry%b", new Object[]{Boolean.valueOf(r3), r4, Integer.valueOf(r5), Boolean.valueOf(this.d)}), new Object[0]);
            if (this.d == true) goto L5;
        L8:
            return false;
        L5:
            if (com.yy.hiyo.proto.r.o().v() == false) goto L7;
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "ws connect and retry!!!", new Object[0]);
            k.g(this.f, false);
            goto L8
        L7:
            k.k(this.f, true);
            goto L8
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r5) {
            com.yy.base.logger.m.d("FTMicUpDataFetcher", p1.p("fetchRoundInfos retryWhenTimeout !!!need retry:%b", new Object[]{Boolean.valueOf(this.d)}), new Object[0]);
            if (this.d == true) goto L5;
        L8:
            return false;
        L5:
            if (com.yy.hiyo.proto.r.o().v() == false) goto L7;
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "ws connect and retry!!!", new Object[0]);
            k.g(this.f, false);
            goto L8
        L7:
            k.k(this.f, true);
            goto L8
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetRoundInfoRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetRoundInfoRes r17, long r18, String r20) {
            super.l(r17, r18, r20);
            if (r17 != null) goto L6;
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "fetchRoundInfos response null!!!", new Object[0]);
            return;
        L6:
            k.k(this.f, false);
            k.l(this.f, true);
            k.p("fetchRoundInfos", r17.res);
            List<PlayerInfo> r4 = r17.players;
            int r6 = r17.term.intValue();
            int r7 = r17.round.intValue();
            RoundStatus r8 = r17.status;
            ArrayList r9 = new ArrayList();
            if (r4 != null) goto L9;
        L17:
            List<SongInfo> r5 = r17.songs;
            ArrayList r10 = new ArrayList();
            if (r5 != null) goto L20;
        L29:
            int r11 = this.f.v0().b().b();
            if (r7 <= r11) goto L32;
            this.f.v0().u(r7);
        L32:
            com.yy.hiyo.channel.plugins.micup.bean.e r12 = this.f.v0().b();
            if (r8 == null) goto L35;
            int r13 = r17.getStatusValue();
        L36:
            r12.j(r13);
            this.f.v0().b().m(r17.max_round.intValue());
            this.f.v0().o(r17.uid.longValue(), r17.round.intValue());
            this.f.v0().p(r9);
            this.f.v0().s(r6);
            if (r8 != null) goto L39;
        L45:
            if (r7 <= 0) goto L51;
            if (r8 == null) goto L51;
            if (r8 == RoundStatus.GameOver) goto L51;
            k.m(this.f);
        L51:
            if (k.n(this.f) == null) goto L54;
            k.n(this.f).b(r9, 0, "");
        L54:
            if (k.o(this.f) != null) goto L56;
        L58:
            if (r8 != null) goto L60;
        L62:
            com.yy.base.logger.m.l("FTMicUpDataFetcher", "fetchRoundInfos success,pre:%d, round:%d, status:%s, players:%d, term:%d, songlist:%s", new Object[]{Integer.valueOf(r11), Integer.valueOf(r7), r8, Integer.valueOf(r9.size()), Integer.valueOf(r6), r10});
            return;
        L60:
            if (r8 != RoundStatus.GameOver) goto L62;
            k.f(this.f);
            goto L62
        L56:
            if (k.o(this.f).b() == null) goto L58;
            k.o(this.f).b().c(r9, 0, "");
            goto L58
        L39:
            if (r17.getStatusValue() != 5) goto L45;
            com.yy.hiyo.channel.plugins.micup.bean.c r14 = this.f.v0();
            if (r17.is_success.booleanValue() == false) goto L43;
            int r15 = 2;
        L44:
            r14.w(r15, r17.round.intValue(), r17.uid.longValue());
            goto L45
        L43:
            r15 = 3;
            goto L44
        L35:
            r13 = 0;
            goto L36
        L20:
            if (r5.size() <= 0) goto L29;
            Iterator<SongInfo> r16 = r5.iterator();
        L23:
            if (r16.hasNext() == false) goto L28;
            SongInfo r19 = r16.next();
            com.yy.hiyo.channel.plugins.micup.bean.f r110 = new com.yy.hiyo.channel.plugins.micup.bean.f();
            r110.a = r19.song_id;
            r110.d = r19.title;
            r110.e = r19.audio_url;
            ExtendInfo r111 = r19.extra;
            if (r111 == null) goto L27;
            r110.c = r111.Avatar;
            r110.f = r111.Duration.intValue();
        L27:
            r110.h = r19.post_lyric;
            r110.g = r19.pre_lyric;
            r110.b = r19.singer;
            r10.add(r110);
            goto L23
        L28:
            this.f.v0().q(r10);
            goto L29
        L9:
            if (r4.isEmpty() == true) goto L17;
            Iterator<PlayerInfo> r21 = r4.iterator();
        L12:
            if (r21.hasNext() == false) goto L17;
            PlayerInfo r112 = r21.next();
            com.yy.hiyo.channel.plugins.micup.bean.PlayerInfo r113 = new com.yy.hiyo.channel.plugins.micup.bean.PlayerInfo();
            r113.setTotal(r112.total.intValue());
            r113.setSuccess(r112.success.intValue());
            r113.setLife(r112.life.intValue());
            r113.setUid(r112.uid.longValue());
            r113.setIndex(r112.seat.intValue());
            r113.setScore(r112.score.intValue());
            ExtendInfo r114 = r112.extra;
            if (r114 == null) goto L16;
            r113.setNick(r114.Nick);
            r113.setAvatar(r114.Avatar);
        L16:
            r9.add(r113);
            goto L12
        }
    }

    class e extends com.yy.hiyo.proto.callback.d<GetRoundInfoRes> {
        final /* synthetic */ k d;

        e(k r1) {
            this.d = r1;
        }

        public static /* synthetic */ void m(boolean r0, String r1, int r2) {
            o(r0, r1, r2);
        }

        public static /* synthetic */ void n() {
            p();
        }

        private static /* synthetic */ void o(boolean r2, String r3, int r4) {
            com.yy.base.logger.m.d("FTMicUpDataFetcher", p1.p("fetchRoundInfos retryWhenError!!! canRetry:%b, reason:%s, code:%d ", new Object[]{Boolean.valueOf(r2), r3, Integer.valueOf(r4)}), new Object[0]);
        }

        private static /* synthetic */ void p() {
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "fetchRoundInfos retryWhenTimeout !!!", new Object[0]);
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(final boolean r2, final String r3, final int r4) {
            u.W(new l(r2, r3, r4));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            u.W(new m());
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetRoundInfoRes r1, long r2, String r4) {
            q(r1, r2, r4);
        }

        public void q(@NonNull GetRoundInfoRes r9, long r10, String r12) {
            super.l(r9, r10, r12);
            int r11 = 0;
            if (r9 != null) goto L6;
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "fetchRoundInfoWhenAfterNetWorkAvalible response null!!!", new Object[0]);
            return;
        L6:
            k.p("fetchRoundInfoWhenAfterNetWorkAvalible", r9.res);
            int r13 = r9.term.intValue();
            int r0 = r9.round.intValue();
            RoundStatus r7 = r9.status;
            int r1 = this.d.v0().b().b();
            if (r0 >= r1) goto L10;
            com.yy.base.logger.m.d("FTMicUpDataFetcher", "fetch late!!!", new Object[0]);
            return;
        L10:
            List<PlayerInfo> r14 = r9.players;
            ArrayList r2 = new ArrayList();
            if (r14 != null) goto L13;
        L21:
            this.d.v0().p(r2);
            if (r0 <= r1) goto L31;
            this.d.v0().u(r0);
            if (k.n(this.d) == null) goto L27;
            k.n(this.d).g(r0);
        L27:
            if (k.o(this.d) == null) goto L31;
            if (k.o(this.d).b() == null) goto L31;
            k.o(this.d).b().b(r0);
        L31:
            int r15 = this.d.v0().b().c();
            if (r7 == null) goto L34;
            r11 = r9.getStatusValue();
        L34:
            this.d.v0().b().j(r11);
            if (r15 == r11) goto L69;
            int r16 = 3;
            if (r11 != 3) goto L47;
            this.d.v0().o(r9.uid.longValue(), r0);
            if (k.n(this.d) == null) goto L42;
            k.n(this.d).h(r9.uid.longValue(), r0, this.d.v0().c(r9.uid.longValue()).getAvatar(), this.d.v0().c(r9.uid.longValue()).getNick());
        L42:
            if (k.o(this.d) == null) goto L69;
            if (k.o(this.d).b() == null) goto L69;
            k.o(this.d).b().f(r9.uid.longValue(), r0, this.d.v0().c(r9.uid.longValue()).getAvatar(), this.d.v0().c(r9.uid.longValue()).getNick());
            goto L69
        L47:
            if (r11 != 4) goto L57;
            this.d.v0().o(r9.uid.longValue(), r0);
            this.d.v0().b().k(1);
            if (k.n(this.d) == null) goto L52;
            k.n(this.d).e(r0, r13);
        L52:
            if (k.o(this.d) == null) goto L69;
            if (k.o(this.d).b() == null) goto L69;
            k.o(this.d).b().d(r0, r13);
            goto L69
        L57:
            if (r11 != 5) goto L69;
            this.d.v0().o(r9.uid.longValue(), r0);
            com.yy.hiyo.channel.plugins.micup.bean.e r17 = this.d.v0().b();
            if (r9.is_success.booleanValue() == false) goto L61;
            r16 = 2;
        L61:
            r17.k(r16);
            if (k.n(this.d) == null) goto L65;
            k.n(this.d).a(this.d.v0().b());
        L65:
            if (k.o(this.d) == null) goto L69;
            if (k.o(this.d).b() == null) goto L69;
            k.o(this.d).b().a(this.d.v0().b());
        L69:
            if (r7 != null) goto L71;
            return;
        L71:
            if (r7 != RoundStatus.GameOver) goto L78;
            k.f(this.d);
            return;
        L78:
            return;
        L13:
            if (r14.isEmpty() == true) goto L21;
            Iterator<PlayerInfo> r18 = r14.iterator();
        L16:
            if (r18.hasNext() == false) goto L21;
            PlayerInfo r3 = r18.next();
            com.yy.hiyo.channel.plugins.micup.bean.PlayerInfo r4 = new com.yy.hiyo.channel.plugins.micup.bean.PlayerInfo();
            r4.setTotal(r3.total.intValue());
            r4.setSuccess(r3.success.intValue());
            r4.setLife(r3.life.intValue());
            r4.setUid(r3.uid.longValue());
            r4.setIndex(r3.seat.intValue());
            r4.setScore(r3.score.intValue());
            ExtendInfo r5 = r3.extra;
            if (r5 == null) goto L20;
            r4.setNick(r5.Nick);
            r4.setAvatar(r5.Avatar);
        L20:
            r2.add(r4);
            goto L16
        }
    }

    public k(com.yy.hiyo.channel.base.service.j r2, RoomData r3) {
        this.a = "";
        this.k = new a(this);
        this.l = new i(this);
        this.f = r2;
        this.g = r3;
    }

    private void A(GetTheChanceNotify r11) {
        if (r11 != null) goto L6;
        com.yy.base.logger.m.d("FTMicUpDataFetcher", "onUserGetTheChance null!!!", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("FTMicUpDataFetcher", "onUserGetTheChance, uid:%d, round:%d, isOver:%b, nick:%s, avatar:%s", new Object[]{r11.uid, r11.round, r11.is_over, r11.nick, r11.avatar});
        v0().o(r11.uid.longValue(), r11.round.intValue());
        v0().b().j(3);
        com.yy.hiyo.channel.plugins.micup.interfaces.b r4 = this.b;
        if (r4 == null) goto L9;
        r4.h(r11.uid.longValue(), r11.round.intValue(), r11.avatar, r11.nick);
    L9:
        com.yy.hiyo.channel.plugins.micup.interfaces.a r0 = this.h;
        if (r0 == null) goto L15;
        if (r0.b() == null) goto L15;
        this.h.b().f(r11.uid.longValue(), r11.round.intValue(), r11.avatar, r11.nick);
    L15:
        if (r11.is_over.booleanValue() == false) goto L18;
        w();
        return;
    }

    private void B(WaitDetermineNotify r5) {
        if (r5 != null) goto L6;
        com.yy.base.logger.m.d("FTMicUpDataFetcher", "waitDetermine null!!!", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("FTMicUpDataFetcher", "onWaitDetermine ,round:%d, term:%d", new Object[]{r5.round, r5.term});
        v0().b().k(1);
        v0().b().j(4);
        com.yy.hiyo.channel.plugins.micup.interfaces.b r0 = this.b;
        if (r0 == null) goto L9;
        r0.e(r5.round.intValue(), r5.term.intValue());
    L9:
        com.yy.hiyo.channel.plugins.micup.interfaces.a r1 = this.h;
        if (r1 != null) goto L12;
        return;
    L12:
        if (r1.b() == null) goto L16;
        this.h.b().d(r5.round.intValue(), r5.term.intValue());
        return;
    }

    private void C() {
        if (v0().n() == true) goto L5;
        return;
    L5:
        int r0 = v0().b().c();
        int r1 = v0().b().d();
        if (r0 != 3) goto L18;
        if (r1 != 0) goto L19;
        com.yy.hiyo.channel.plugins.micup.bean.f r2 = v0().b().e();
        com.yy.hiyo.channel.plugins.micup.interfaces.a r3 = this.h;
        if (r3 != null) goto L11;
        return;
    L11:
        r3.f(r2);
        com.yy.hiyo.channel.plugins.micup.bean.a r4 = this.h.d(r2);
        if (r4 == null) goto L20;
        byte[] r5 = r4.d;
        if (r5 == null) goto L21;
        w0(r5, r5.length, "audio", r4.b.a, v0().k());
        return;
    L21:
        return;
    L20:
        return;
    L19:
        return;
    }

    public static /* synthetic */ void b(k r0, com.yy.hiyo.channel.plugins.micup.bean.c r1, com.yy.hiyo.channel.plugins.micup.interfaces.l r2) {
        r0.v(r1, r2);
    }

    public static /* synthetic */ void c(k r0, y r1) {
        r0.u(r1);
    }

    static /* synthetic */ void d(k r0, NextRoundNotify r1) {
        r0.y(r1);
    }

    static /* synthetic */ void e(k r0, GetTheChanceNotify r1) {
        r0.A(r1);
    }

    static /* synthetic */ void f(k r0) {
        r0.w();
    }

    static /* synthetic */ void g(k r0, boolean r1) {
        r0.s(r1);
    }

    static /* synthetic */ void h(k r0, DeterminationNotify r1) {
        r0.z(r1);
    }

    static /* synthetic */ void i(k r0, WaitDetermineNotify r1) {
        r0.B(r1);
    }

    static /* synthetic */ RoomData j(k r0) {
        return r0.t();
    }

    static /* synthetic */ boolean k(k r0, boolean r1) {
        r0.i = r1;
        return r1;
    }

    static /* synthetic */ boolean l(k r0, boolean r1) {
        r0.c = r1;
        return r1;
    }

    static /* synthetic */ void m(k r0) {
        r0.x();
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.micup.interfaces.b n(k r0) {
        return r0.b;
    }

    static /* synthetic */ com.yy.hiyo.channel.plugins.micup.interfaces.a o(k r0) {
        return r0.h;
    }

    public static void p(String r4, Result r5) {
        if (r5 == null) goto L27;
        long r0 = r5.errcode.longValue();
        if (r0 != ECode.kRetErrAlreadyOut.getValue()) goto L7;
        String r6 = "kRetErrAlreadyOut.getValue()";
    L29:
        if (p1.G(r6) == false) goto L32;
        com.yy.base.logger.m.d("FTMicUpDataFetcher", "%s is not normal. error:%s !!!", new Object[]{r4, r6});
        return;
    L32:
        return;
    L7:
        if (r0 != ECode.kRetErrWrongDataType.getValue()) goto L10;
        r6 = "kRetErrWrongDataType.getValue()";
        goto L29
    L10:
        if (r0 != ECode.kRetErrChanceMissed.getValue()) goto L13;
        r6 = "kRetErrChanceMissed.getValue()";
        goto L29
    L13:
        if (r0 != ECode.kRetErrGameOver.getValue()) goto L16;
        r6 = "kRetErrGameOver.getValue()";
        goto L29
    L16:
        if (r0 != ECode.kRetErrNotExist.getValue()) goto L19;
        r6 = "kRetErrNotExist.getValue()";
        goto L29
    L19:
        if (r0 != ECode.kRetErrS2SError.getValue()) goto L22;
        r6 = "kRetErrS2SError.getValue()";
        goto L29
    L22:
        if (r0 != ECode.kRetErrAPIError.getValue()) goto L25;
        r6 = "kRetErrAPIError.getValue()";
        goto L29
    L25:
        if (com.yy.hiyo.proto.r.u(r0) == true) goto L27;
        r6 = "UNKNOWN ERROR CODE:" + r0;
    L27:
        r6 = "";
        goto L29
    }

    private void q() {
        com.yy.base.logger.m.l("FTMicUpDataFetcher", "fetchRoundInfoWhenAfterNetWorkAvalible roomId:%s", new Object[]{this.a});
        com.yy.hiyo.proto.r.o().N(this.a, new GetRoundInfoReq.Builder().keys(Arrays.asList(new ExtendKey[]{ExtendKey.Avatar, ExtendKey.Nick, ExtendKey.Duration})).build(), new e(this));
    }

    private void r() {
        s(true);
    }

    private void s(boolean r7) {
        com.yy.base.logger.m.l("FTMicUpDataFetcher", "fetchRoundInfos roomId:%s, fetch:%b", new Object[]{this.a, Boolean.valueOf(this.c)});
        if (this.c == false) goto L5;
        return;
    L5:
        com.yy.hiyo.proto.r.o().N(this.a, new GetRoundInfoReq.Builder().keys(Arrays.asList(new ExtendKey[]{ExtendKey.Avatar, ExtendKey.Nick, ExtendKey.Duration})).build(), new d(this, r7));
    }

    private RoomData t() {
        return this.g;
    }

    private /* synthetic */ void u(y r5) {
        if (r5 != null) goto L4;
    L14:
        if (r5 != null) goto L16;
        return;
    L16:
        if (r5.a != a0.D) goto L26;
        com.yy.base.logger.m.l("FTMicUpDataFetcher", "ws connected!,needRefetchStartGameInfo %b, state:%d", new Object[]{Boolean.valueOf(this.i), Integer.valueOf(v0().j())});
        if (this.i == true) goto L20;
    L22:
        q();
        return;
    L20:
        if (v0().j() == 1) goto L22;
        s(false);
        return;
    L26:
        return;
    L4:
        if (r5.a != com.yy.hiyo.voice.base.bean.j.b) goto L14;
        com.yy.hiyo.channel.plugins.micup.interfaces.b r6 = this.b;
        if (r6 == null) goto L8;
        r6.f();
    L8:
        com.yy.hiyo.channel.plugins.micup.interfaces.a r7 = this.h;
        if (r7 != null) goto L11;
    L13:
        C();
        return;
    L11:
        if (r7.b() == null) goto L13;
        this.h.b().e();
        goto L13
    }

    private /* synthetic */ void v(com.yy.hiyo.channel.plugins.micup.bean.c r5, com.yy.hiyo.channel.plugins.micup.interfaces.l r6) {
        com.yy.base.logger.m.l("FTMicUpDataFetcher", "notifyGameEnded", new Object[0]);
        if (r5.j() != 3) goto L6;
        com.yy.base.logger.m.d("FTMicUpDataFetcher", "notifyGameEnded context is destroy", new Object[0]);
        return;
    L6:
        r5.r(3);
        com.yy.hiyo.channel.plugins.micup.interfaces.b r7 = this.b;
        if (r7 == null) goto L9;
        r7.d();
    L9:
        com.yy.hiyo.channel.plugins.micup.interfaces.a r8 = this.h;
        if (r8 == null) goto L12;
        r8.a(0);
        this.h = null;
    L12:
        this.b = null;
        com.yy.base.featurelog.d.b("FTMicUpPanel", "data service dataCallback = null.", new Object[0]);
        if (r6 == null) goto L16;
        r6.a();
        return;
    }

    private void w() {
        final com.yy.hiyo.channel.plugins.micup.bean.c r0 = v0();
        if (r0 != null) goto L5;
    L7:
        com.yy.base.logger.m.d("FTMicUpDataFetcher", "notifyGameEnded error!!!,datacontext:%s", new Object[]{r0});
        return;
    L5:
        if (r0.j() == 3) goto L7;
        final com.yy.hiyo.channel.plugins.micup.interfaces.l r1 = this.d;
        u.Z(this.j);
        Runnable r2 = new j(this, r0, r1);
        this.j = r2;
        u.X(r2, 3000);
    }

    private void x() {
        com.yy.hiyo.channel.plugins.micup.bean.c r0 = v0();
        if (r0 != null) goto L5;
    L18:
        com.yy.base.logger.m.d("FTMicUpDataFetcher", "notifyGameStarted error!!!datacontext:%s", new Object[]{r0});
        return;
    L5:
        if (r0.j() != 0) goto L7;
    L8:
        r0.r(1);
        com.yy.base.logger.m.l("FTMicUpDataFetcher", "notifyGameStarted", new Object[0]);
        if (this.h != null) goto L11;
        this.h = new com.yy.hiyo.channel.plugins.micup.impl.b(v0());
    L11:
        this.h.g(this.b.getMvpContext());
        com.yy.hiyo.channel.plugins.micup.interfaces.b r1 = this.b;
        if (r1 == null) goto L14;
        r1.c();
    L14:
        com.yy.hiyo.channel.plugins.micup.interfaces.l r2 = this.d;
        if (r2 == null) goto L17;
        r2.b();
    L17:
        z.i().p(com.yy.hiyo.voice.base.bean.j.b, this.l);
        z.i().p(a0.D, this.l);
        return;
    L7:
        if (r0.j() != 2) goto L18;
        goto L8
    }

    private void y(NextRoundNotify r5) {
        if (r5 != null) goto L6;
        com.yy.base.logger.m.d("FTMicUpDataFetcher", "next round null!!!", new Object[0]);
        return;
    L6:
        com.yy.base.logger.m.l("FTMicUpDataFetcher", "onNextRound:%d,term:%d", new Object[]{r5.round, r5.term});
        v0().u(r5.round.intValue());
        v0().b().j(1);
        v0().b().m(r5.max_round.intValue());
        r();
        com.yy.hiyo.channel.plugins.micup.interfaces.b r0 = this.b;
        if (r0 == null) goto L9;
        r0.g(r5.round.intValue());
    L9:
        com.yy.hiyo.channel.plugins.micup.interfaces.a r1 = this.h;
        if (r1 != null) goto L12;
        return;
    L12:
        if (r1.b() == null) goto L16;
        this.h.b().b(r5.round.intValue());
        return;
    }

    private void z(DeterminationNotify r15) {
        if (r15 != null) goto L6;
        com.yy.base.logger.m.d("FTMicUpDataFetcher", "onSongIdentifyResult null!!!", new Object[0]);
        return;
    L6:
        PlayerInfo r2 = r15.player;
        Object[] r4 = new Object[5];
        r4[0] = r15.is_success;
        r4[1] = r15.is_out;
        int r5 = 2;
        r4[2] = r15.is_over;
        r4[3] = r15.round;
        if (r2 == null) goto L9;
        long r7 = r2.uid.longValue();
    L10:
        r4[4] = Long.valueOf(r7);
        com.yy.base.logger.m.l("FTMicUpDataFetcher", "onSongIdentifyResult success:%b,out:%b, over:%b,round:%d, player:%d", r4);
        if (r15.code != ECode.kRetErrAPIError) goto L13;
        v0().w(4, r15.round.intValue(), r15.uid.longValue());
    L18:
        v0().b().j(5);
        if (r2 != null) goto L21;
    L23:
        com.yy.hiyo.channel.plugins.micup.interfaces.b r0 = this.b;
        if (r0 == null) goto L26;
        r0.a(v0().b());
    L26:
        com.yy.hiyo.channel.plugins.micup.interfaces.a r1 = this.h;
        if (r1 == null) goto L32;
        if (r1.b() == null) goto L32;
        this.h.b().a(v0().b());
    L32:
        if (r15.is_over.booleanValue() == false) goto L35;
        w();
        return;
    L35:
        return;
    L21:
        if (r15.uid.longValue() == (-1)) goto L23;
        v0().v(r2.uid.longValue(), r2.life.intValue(), r2.score.intValue(), r2.success.intValue(), r2.seat.intValue(), r2.total.intValue());
        goto L23
    L13:
        com.yy.hiyo.channel.plugins.micup.bean.c r3 = v0();
        if (r15.is_success.booleanValue() == true) goto L17;
        r5 = 3;
    L17:
        r3.w(r5, r15.round.intValue(), r15.uid.longValue());
        goto L18
    L9:
        r7 = 0;
        goto L10
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.i
    public void a(int r5) {
        com.yy.base.logger.m.l("FTMicUpDataFetcher", "onDestroy:%d", new Object[]{Integer.valueOf(r5)});
        if (r5 != 0) goto L8;
        com.yy.hiyo.proto.r.o().S(this.k);
        z.i().t(com.yy.hiyo.voice.base.bean.j.b, this.l);
        z.i().t(a0.D, this.l);
        this.c = false;
        com.yy.hiyo.channel.plugins.micup.interfaces.a r6 = this.h;
        if (r6 == null) goto L7;
        r6.a(0);
        this.h = null;
    L7:
        u.Z(this.j);
    L8:
        this.d = null;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.i
    public com.yy.hiyo.channel.plugins.micup.interfaces.a s0() {
        return this.h;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.i
    public void t0(com.yy.hiyo.channel.plugins.micup.interfaces.b r1) {
        this.b = r1;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.i
    public void u0(com.yy.hiyo.channel.plugins.micup.interfaces.l r7, boolean r8) {
        this.d = r7;
        if (t() == null) goto L5;
        String r9 = t().getRoomId();
    L6:
        this.a = r9;
        com.yy.hiyo.proto.r.o().B(this.k);
        com.yy.hiyo.channel.plugins.micup.bean.c r10 = v0();
        Object[] r1 = new Object[3];
        r1[0] = Boolean.valueOf(r8);
        if (r10 == null) goto L9;
        int r4 = r10.j();
    L10:
        r1[1] = Integer.valueOf(r4);
        r1[2] = this.a;
        com.yy.base.logger.m.l("FTMicUpDataFetcher", "onPrepare, started:%b, state:%d roomId:%s", r1);
        if (r10 != null) goto L13;
    L15:
        if (r8 == false) goto L24;
        if (r10 != null) goto L18;
    L22:
        r();
        return;
    L18:
        if (r10.j() != 2) goto L22;
        if (this.c == false) goto L22;
        x();
        return;
    L24:
        return;
    L13:
        if (r10.j() != 3) goto L15;
        r10.r(0);
        goto L15
    L9:
        r4 = 0;
        goto L10
    L5:
        r9 = "";
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.i
    public com.yy.hiyo.channel.plugins.micup.bean.c v0() {
        if (this.e != null) goto L6;
        com.yy.hiyo.channel.plugins.micup.bean.c r0 = new com.yy.hiyo.channel.plugins.micup.bean.c();
        this.e = r0;
        r0.t(this.f);
    L6:
        return this.e;
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.i
    public void w0(byte[] r5, int r6, String r7, String r8, int r9) {
        String r10 = p1.p("identifyAudio size:%d, dataType:%s, songId:%s, term:%d", new Object[]{Integer.valueOf(r6), r7, r8, Integer.valueOf(r9)});
        com.yy.base.logger.m.l("FTMicUpDataFetcher", r10, new Object[0]);
        v0().b().j(4);
        com.yy.hiyo.proto.r r0 = com.yy.hiyo.proto.r.o();
        String r1 = this.a;
        DeterminationReq.Builder r11 = new DeterminationReq.Builder().sample(ByteString.of(r5));
        if (r7.equals("audio") == false) goto L5;
        DataType r12 = DataType.Audio;
    L6:
        r0.N(r1, r11.data_type(DataType.fromValue(r12.getValue())).song_id(r8).term(Integer.valueOf(r9)).build(), new c(this, r10));
        return;
    L5:
        r12 = DataType.FingerPrint;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.micup.interfaces.i
    public void x0(int r5, int r6, @Nullable com.yy.base.callback.a<Boolean> r7) {
        com.yy.base.logger.m.l("FTMicUpDataFetcher", "tryGetTheChance round:%d, term:%d", new Object[]{Integer.valueOf(r5), Integer.valueOf(r6)});
        com.yy.hiyo.proto.r.o().N(this.a, new GetTheChanceReq.Builder().round(Integer.valueOf(r5)).term(Integer.valueOf(r6)).build(), new b(this, r5, r6, r7));
    }
}
