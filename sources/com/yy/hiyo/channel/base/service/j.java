package com.yy.hiyo.channel.base.service;

import android.app.Activity;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelLeaveResp;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import net.ihago.channel.srv.mgr.DisbandRes;

/* JADX INFO: loaded from: classes6.dex */
public interface j {

    public interface a {
        void a(int r1, String r2, Exception r3);

        void b(Long r1);

        void c(String r1);

        void d(com.yy.hiyo.channel.base.bean.create.a r1, String r2);

        void e(String r1);

        void f(String r1);

        void g(String r1);

        void h(ChannelDetailInfo r1);
    }

    public interface b {
        void a(String r1);

        void b(String r1, @Nullable DisbandRes r2, long r3, @NonNull String r5);

        void c(String r1);

        void onSuccess(String r1);
    }

    public interface c {
        void A(EnterParam r1, String r2, long r3, String r5);

        void B(EnterParam r1, long r2, String r4);

        void C(EnterParam r1, String r2, long r3, String r5);

        void D(long r1, String r3);

        void E(EnterParam r1, String r2, long r3, String r5);

        void a(EnterParam r1, String r2, long r3, String r5);

        void b(EnterParam r1, String r2, long r3, String r5);

        void c(EnterParam r1, String r2, long r3, String r5);

        void d(String r1, EnterParam r2, String r3, long r4, String r6);

        void e(EnterParam r1, ChannelDetailInfo r2, com.yy.hiyo.channel.base.bean.x r3);

        void f(EnterParam r1, String r2, long r3, String r5);

        void g(EnterParam r1, com.yy.hiyo.channel.base.bean.j r2, String r3, long r4, String r6);

        void h(EnterParam r1, String r2, long r3, String r5);

        void i(EnterParam r1, String r2, long r3, String r5);

        void j(EnterParam r1, String r2, long r3, String r5);

        void k(EnterParam r1, String r2, long r3, String r5);

        void l(EnterParam r1, String r2, long r3, String r5);

        void m(EnterParam r1, String r2, long r3, String r5);

        void n(EnterParam r1, long r2, String r4, long r5, String r7);

        void o(EnterParam r1, String r2, long r3, String r5);

        void p(EnterParam r1, int r2, String r3, Exception r4);

        void q(EnterParam r1, String r2, long r3, String r5);

        void r(EnterParam r1, String r2, long r3, String r5);

        void s(EnterParam r1, String r2, long r3, String r5);

        void t(EnterParam r1, String r2, long r3, String r5);

        void u(EnterParam r1, String r2, long r3, String r5);

        void v(EnterParam r1, String r2, long r3, String r5);

        void w(EnterParam r1, String r2, long r3, String r5);

        void x(EnterParam r1, String r2, long r3, String r5);

        void y(EnterParam r1, String r2, long r3, String r5);

        void z(EnterParam r1, String r2, long r3, String r5);
    }

    public interface d {
        void a(int r1, String r2, Exception r3);

        void b(String r1, long r2, long r4);
    }

    public interface e {
        void a(int r1, String r2, Exception r3);

        void b(String r1, ChannelLeaveResp r2);
    }

    public interface f {
        void onSuccess(String r1);
    }

    public static class g implements c {
        private final c a;

        public g(c r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void A(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.A(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onFailByOnlineLimit:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void B(EnterParam r2, long r3, String r5) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.B(r2, r3, r5);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void C(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.C(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onFailByInviteClickMaxLimit:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void D(long r2, String r4) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.D(r2, r4);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void E(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.E(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onFailClientHardwareBad:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void a(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.a(r7, r8, r9, r11);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void b(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.b(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onFailEnterMultiVideoRoom:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void c(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.c(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onPrivateChannel:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void d(String r8, EnterParam r9, String r10, long r11, String r13) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.d(r8, r9, r10, r11, r13);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onRetryUnBannedChannel:%s", new Object[]{r8});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void e(EnterParam r4, ChannelDetailInfo r5, com.yy.hiyo.channel.base.bean.x r6) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.e(r4, r5, r6);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", r5.baseInfo.gid + ",join success requestParams:%s,info:%s, data:%s", new Object[]{r4, r5, r6});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void f(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.f(r7, r8, r9, r11);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void g(EnterParam r8, com.yy.hiyo.channel.base.bean.j r9, String r10, long r11, String r13) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.g(r8, r9, r10, r11, r13);
        L5:
            Object[] r12 = new Object[2];
            r12[0] = r8.toString();
            if (r9 == null) goto L8;
            String r14 = r9.toString();
        L9:
            r12[1] = r14;
            com.yy.base.logger.m.l("FTRoomGroup", "join onChannelBanned:%s,bannedData:%s", r12);
            return;
        L8:
            r14 = "";
            goto L9
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void h(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.h(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onKickOffFrozenError:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void i(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.i(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onFailByInviteExpire:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void j(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.j(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onFailChannelAllDisBand:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void k(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.k(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onFailByNeedPassword:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void l(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.l(r7, r8, r9, r11);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void m(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.m(r7, r8, r9, r11);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void n(EnterParam r9, long r10, String r12, long r13, String r15) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.n(r9, r10, r12, r13, r15);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void o(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.o(r7, r8, r9, r11);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void p(EnterParam r2, int r3, String r4, Exception r5) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.p(r2, r3, r4, r5);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onError errorCode:%d,errorTips:%s,requestParams:%s", new Object[]{Integer.valueOf(r3), r4, r2.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void q(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.q(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onFailByChannelNotExist:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void r(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.r(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onFailByPasswordError:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void s(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.s(r7, r8, r9, r11);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void t(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.t(r7, r8, r9, r11);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void u(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.u(r7, r8, r9, r11);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void v(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.v(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onFailByPasswordTryTooFrequently:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void w(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.w(r7, r8, r9, r11);
            return;
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void x(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.x(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onFailChannelMatchFail:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void y(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L5;
            r0.y(r7, r8, r9, r11);
        L5:
            com.yy.base.logger.m.l("FTRoomGroup", "join onCrossRegionNotAllow:%s", new Object[]{r7.toString()});
        }

        @Override // com.yy.hiyo.channel.base.service.j.c
        public void z(EnterParam r7, String r8, long r9, String r11) {
            c r0 = this.a;
            if (r0 == null) goto L6;
            r0.z(r7, r8, r9, r11);
            return;
        }
    }

    i1 A3();

    void B3();

    k0 C3();

    t0 D3();

    g0 E3();

    void J0(EnterParam r1, c r2);

    Object L2();

    s1 M2();

    q0 N2();

    void O2(long r1, d r3, int r4);

    p0 P2();

    w Q();

    com.yy.hiyo.channel.base.service.g Q2();

    com.yy.hiyo.channel.base.service.plugin.a R2();

    void S2(String r1);

    h1 T2();

    u U2();

    s V2();

    com.yy.hiyo.channel.base.service.c W2();

    com.yy.hiyo.channel.base.service.channelzone.a X2();

    j0 Y2();

    void Z2(e r1);

    <T extends com.yy.hiyo.channel.base.service.pluginservice.a> void a3(Class<T> r1, com.yy.hiyo.channel.base.service.pluginservice.b<T> r2);

    void b3(EnterParam r1);

    <T extends com.yy.hiyo.channel.base.service.pluginservice.a> T c3(Class<T> r1);

    s0 d3();

    String e();

    void e3(com.yy.hiyo.mvp.base.j.a r1);

    t1 f3();

    com.yy.hiyo.channel.base.service.f g3();

    Activity getContext();

    void h3(String r1, b r2);

    com.yy.hiyo.channel.base.bean.x i3();

    void j3(f r1);

    void k3(com.yy.hiyo.mvp.base.j.a r1);

    y0 l3();

    com.yy.hiyo.channel.base.service.certification.a m3();

    void n3(boolean r1, EnterParam r2, ChannelDetailInfo r3, com.yy.hiyo.channel.base.bean.x r4);

    void o3(EnterParam r1, c r2);

    com.yy.hiyo.channel.base.rolepermission.a p3();

    long q3(ChannelPluginData r1);

    o r3();

    p1 s3();

    d1 t3();

    k u();

    v0 u3();

    EnterParam v();

    o0 v3();

    l1 w3();

    @NonNull
    y x();

    @Nullable
    String x3();

    boolean y();

    com.yy.hiyo.channel.base.l y3();

    void z3(e r1);
}
