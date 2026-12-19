package com.yy.hiyo.channel.base.service;

import androidx.annotation.NonNull;
import biz.IMMsgItem;
import com.yy.appbase.im.GameMessageModel;
import com.yy.hiyo.channel.base.bean.ChannelPushContent;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface v0 {

    public interface a {
        void a(BaseImMsg r1);
    }

    public interface b {
        void Hb(BaseImMsg r1, long r2, String r4);

        void He(BaseImMsg r1, BaseImMsg r2, int r3);

        void S(boolean r1);

        boolean Ud(String r1, BaseImMsg r2);

        void W(BaseImMsg r1, int r2);

        void af(String r1, long r2);

        void lg(String r1, String r2);

        boolean y(int r1);

        void ye(BaseImMsg r1);
    }

    public interface c {
        void a(String r1, BaseImMsg r2);
    }

    public interface d {
        void a(String r1, boolean r2, boolean r3, h r4, List<BaseImMsg> r5);

        BaseImMsg b(String r1, IMMsgItem r2, ChannelPushContent r3);

        boolean c(IMMsgItem r1);

        void onError(String r1, int r2, String r3);
    }

    public interface e {
        void a(String r1, long r2, int r4, List<BaseImMsg> r5);
    }

    public interface f {
        void d(String r1, long r2, boolean r4);
    }

    public interface g {
        void a(String r1, int r2, String r3, Exception r4);

        void c(String r1, boolean r2);
    }

    public static class h {
        private long a;
        private String b;
        private Object c;

        public h(long r1, String r3, Object r4) {
            this.c = r4;
            this.b = r3;
            this.a = r1;
        }

        public Object a() {
            return this.c;
        }

        public long b() {
            return this.a;
        }

        public void c(long r1) {
            this.a = r1;
        }
    }

    void C4();

    void C8(@NonNull com.yy.hiyo.channel.base.bean.d r1, @NonNull String r2, boolean r3);

    void Fb(a r1);

    void Fc(b r1);

    void Fd(boolean r1, g r2);

    void N4(h r1, int r2, boolean r3, d r4);

    void Sd(BaseImMsg r1);

    void Uf();

    void W1(BaseImMsg r1);

    void X4(BaseImMsg r1);

    BaseImMsg b(String r1, IMMsgItem r2, ChannelPushContent r3);

    boolean c(IMMsgItem r1);

    void g8();

    void l0(BaseImMsg r1);

    void m0(String r1, long r2, int r4, e r5);

    void n0(b r1);

    void q0(String r1, String r2);

    boolean u2(long r1, f r3);

    void yd(@NonNull GameMessageModel r1, @NonNull String r2, String r3);

    void za(List<BaseImMsg> r1);
}
