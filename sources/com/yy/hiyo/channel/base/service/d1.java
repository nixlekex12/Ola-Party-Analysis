package com.yy.hiyo.channel.base.service;

import androidx.annotation.MainThread;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.paidlive.AuthorizationData;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.ihago.channel.srv.mgr.JoinApplyRes;

/* JADX INFO: loaded from: classes6.dex */
public interface d1 {

    public interface a {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, int r2);

        void c(String r1, String r2);

        void d(String r1, long r2);

        void e(String r1, String r2);

        void f(String r1, long r2);

        void g(String r1, long r2);

        void h(String r1, long r2);

        void i(String r1, String r2);

        void j(String r1, long r2);

        void l(String r1, long r2);

        void m(String r1, ChannelUser r2);

        void n(String r1, String r2);
    }

    public interface b {
        void a(com.yy.hiyo.channel.base.service.j r1, int r2, String r3, Exception r4);

        void b(com.yy.hiyo.channel.base.service.j r1, long r2, long r4);

        void c();
    }

    public interface c {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, ArrayList<ChannelUser> r2);
    }

    public interface d {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, com.yy.hiyo.proto.r.d r2, com.yy.hiyo.channel.base.bean.y0 r3);
    }

    public interface e {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, com.yy.hiyo.proto.r.d r2, com.yy.hiyo.channel.base.bean.a1 r3);
    }

    public interface f {
        void a(String r1, int r2, String r3, Exception r4);

        void onSuccess(String r1, int r2);
    }

    public interface g {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, HashMap<Long, ChannelUser> r2);
    }

    public interface h {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, HashMap<Long, Integer> r2);
    }

    public interface i {
        void a(com.yy.hiyo.channel.base.service.j r1, int r2, String r3, Exception r4);

        void b(com.yy.hiyo.channel.base.service.j r1, long r2, List<ChannelUser> r4);
    }

    public interface j {
        void a(String r1, long r2, long r4);
    }

    public interface k {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, int r2);

        void c(String r1);

        void k(String r1, String r2, ChannelUser r3);

        void l(String r1);

        void m(String r1);

        void n(String r1, String r2);

        void o(String r1);

        void p(String r1, JoinApplyRes r2);

        void q(String r1);
    }

    public interface l {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, String r2);

        void c(String r1, String r2);

        void d(String r1, long r2);

        void e(String r1, String r2);

        void f(String r1, long r2);

        void g(String r1, long r2);

        void h(String r1, long r2);

        void i(String r1, String r2);

        void j(String r1, long r2);

        void k(String r1, String r2, ChannelUser r3);

        void l(String r1, long r2);

        void m(String r1, long r2);

        void n(String r1, String r2);
    }

    public interface m {
        void onMemberListChanged(String r1, ArrayList<ChannelUser> r2);

        void onMyRoleChanged(String r1, int r2);

        void onRoleChanged(String r1, long r2, int r4);

        void onSpeakBanned(long r1, boolean r3);
    }

    public interface n {
        void a(int r1, String r2, Exception r3);

        void b(HashMap<Long, String> r1);

        void c(HashMap<Long, String> r1, List<Integer> r2);
    }

    public interface o {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, HashMap<Long, Boolean> r2);
    }

    public interface p {
        void a(String r1, int r2, String r3, Exception r4);

        void c(String r1);

        void d(String r1, long r2, boolean r4);

        void e(String r1);

        void f();

        void g(String r1);

        void h(String r1);

        void i();
    }

    public interface q {
        void a(String r1, int r2, String r3, Exception r4);

        void b(String r1, HashMap<Long, r> r2);

        void c(String r1);

        void e(String r1);
    }

    public static class r {
        public long a;
        public boolean b;
        public boolean c;
        public long d;

        public r() {
        }
    }

    void C2(long r1, int r3, String r4, p r5);

    void C9(int r1, int r2, i r3, boolean r4);

    @MainThread
    List<ChannelUser> D3(int r1, int r2);

    void E4(com.yy.hiyo.proto.r.d r1, d r2);

    boolean E5(long r1, j r3);

    boolean G8(long r1);

    int H1(long r1);

    void Ha(int r1, int r2, i r3);

    void Hd(String r1, boolean r2, a r3);

    boolean I8(long r1);

    boolean J();

    long K();

    List<ChannelUser> L2(int r1);

    boolean Le(long r1);

    void M2(com.yy.hiyo.proto.r.d r1, d r2);

    boolean N();

    long N5();

    void Na(m r1);

    boolean O(long r1);

    void R(com.yy.hiyo.linkmic.base.bean.b r1);

    boolean S1();

    void S2(long r1, long r3, b r5);

    void a2(com.yy.hiyo.proto.r.d r1, d r2);

    AuthorizationData a8();

    int d4();

    void f7();

    HashMap<Long, ChannelUser> f9(List<Long> r1, g r2);

    void g0(com.yy.hiyo.channel.base.bean.w0 r1, c r2);

    void i2(String r1, String r2, String r3, k r4);

    boolean ig(long r1);

    boolean j1(long r1);

    int jd();

    void kg(String r1, k r2);

    void l7(com.yy.hiyo.proto.r.d r1, e r2);

    long lc();

    void n2(m r1);

    int pa(long r1, f r3);

    HashMap<Long, Integer> sa(List<Long> r1, h r2);

    void t5(com.yy.hiyo.channel.base.bean.n0 r1, l r2);

    void vb(int r1, int r2, int r3, i r4);

    void vg(List<Long> r1, o r2);

    void w2(HashMap<Long, Integer> r1, String r2, q r3);

    void wd(f r1);

    boolean x4(long r1);

    com.yy.hiyo.linkmic.base.bean.b x6();
}
