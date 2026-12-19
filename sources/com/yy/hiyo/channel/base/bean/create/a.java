package com.yy.hiyo.channel.base.bean.create;

import androidx.annotation.Nullable;
import com.yy.base.utils.p1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.SameCityInfo;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import net.ihago.channel.srv.mgr.EntryPoint;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public long A;
    public boolean B;
    public int C;
    public int D;
    public boolean E;
    public String F;
    public boolean G;

    @Nullable
    public String H;
    public boolean I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public String f927J;
    public EnterParam.d K;
    public String L;
    public Integer M;
    public boolean N;
    public boolean O;
    public String P;
    public int a;
    public String b;
    public String c;
    public TagBean d;
    public long e;
    public long f;
    public String g;
    public boolean h;
    public SameCityInfo i;
    public int j;
    public long k;
    public boolean l;
    public boolean m;
    public String n;
    public ChannelPluginData o;
    public String p;
    public int q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public String v;
    public int w;
    public long x;
    public long y;
    public long z;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.base.bean.create.a$a, reason: collision with other inner class name */
    public static class C1206a {
        private int a;
        private String b;
        private String c;
        private TagBean d;
        private String e;
        private boolean f;
        private SameCityInfo g;
        public String h;
        private int i;
        private int j;
        private long k;
        private boolean l;
        private String m;
        private int n;
        private String o;
        private boolean p;
        private boolean q;
        private String r;
        private String s;
        private boolean t;
        private String u;
        private EnterParam.d v;

        public C1206a() {
            this.h = "";
            this.m = "";
            this.r = "-1";
            this.u = "";
        }

        public C1206a a(String r1) {
            this.h = r1;
            return this;
        }

        public C1206a b(int r1) {
            this.n = r1;
            return this;
        }

        public a c() {
            a r0 = a.a();
            r0.a = this.a;
            r0.c = this.c;
            r0.d = this.d;
            r0.b = this.b;
            r0.g = this.e;
            r0.n = this.h;
            r0.h = this.f;
            r0.i = this.g;
            r0.j = this.i;
            r0.t = this.j;
            r0.k = this.k;
            r0.l = this.l;
            r0.w = this.n;
            r0.v = this.m;
            String r1 = this.o;
            r0.F = r1;
            boolean r2 = this.p;
            r0.G = r2;
            r0.N = this.q;
            r0.f927J = this.r;
            r0.H = this.s;
            r0.I = this.t;
            r0.P = this.u;
            r0.K = this.v;
            if (r2 == true) goto L5;
        L9:
            return r0;
        L5:
            if (p1.E(r1) == false) goto L9;
            throw new IllegalArgumentException("从群组创建，必须指定群组cid");
        }

        public C1206a d(EnterParam.d r1) {
            this.v = r1;
            return this;
        }

        public C1206a e(long r1) {
            this.k = r1;
            return this;
        }

        public C1206a f(int r1) {
            this.j = r1;
            return this;
        }

        public C1206a g(String r1) {
            this.r = r1;
            return this;
        }

        public C1206a h(int r1) {
            this.i = r1;
            return this;
        }

        public C1206a i(String r1) {
            this.s = r1;
            return this;
        }

        public C1206a j(String r1) {
            this.o = r1;
            return this;
        }

        public C1206a k(boolean r1) {
            this.t = r1;
            return this;
        }

        public C1206a l(boolean r1) {
            this.p = r1;
            return this;
        }

        public C1206a m(String r1) {
            this.b = r1;
            return this;
        }

        public C1206a n(String r1) {
            this.e = r1;
            return this;
        }

        public C1206a o(String r1) {
            this.m = r1;
            return this;
        }

        public C1206a p(int r1) {
            this.a = r1;
            return this;
        }
    }

    public static class b {
        public static final int a = 0;
        public static final int b = 0;
        public static final int c = 0;
        public static final int d = 0;
        public static final int e = 0;
        public static final int f = 0;
        public static final int g = 0;
        public static final int h = 0;
        public static final int i = 0;
        public static final int j = 0;
        public static final int k = 0;
        public static final int l = 0;
        public static final int m = 0;
        public static final int n = 0;
        public static final int o = 0;
        public static final int p = 0;
        public static final int q = 0;
        public static final int r = 0;
        public static final int s = 0;
        public static final int t = 0;
        public static final int u = 0;
        public static final int v = 0;
        public static final int w = 0;
        public static final int x = 0;
        public static final int y = 0;

        static {
            a = EntryPoint.None.getValue();
            b = EntryPoint.CHANNEL_FROM_AGGREGATION.getValue();
            c = EntryPoint.CHANNEL_FROM_SOCIAL.getValue();
            d = EntryPoint.CHANNEL_FROM_IM.getValue();
            e = EntryPoint.CHANNEL_FROM_MY.getValue();
            f = EntryPoint.CHANNEL_FROM_BBS.getValue();
            g = EntryPoint.CHANNEL_FROM_SAME_CITY.getValue();
            h = EntryPoint.CHANNEL_FROM_H5.getValue();
            i = EntryPoint.CHOOSE_SHARE_PAGE.getValue();
            j = EntryPoint.IM_MORE_OPTION.getValue();
            k = EntryPoint.DISCOVERY_GROUP.getValue();
            l = EntryPoint.SELECT_GROUP.getValue();
            m = EntryPoint.PARTY_CHANNEL_LIST.getValue();
            n = EntryPoint.TOOL_CREATE_GROUP.getValue();
            o = EntryPoint.FAMILY_DISCOVER_LIST.getValue();
            p = EntryPoint.HIIDO_UPGRADE_CREATE_BY_MYSHOW.getValue();
            q = EntryPoint.HIIDO_UPGRADE_CREATE_BY_CHANNELSHOW.getValue();
            r = EntryPoint.HIIDO_UPGRADE_CREATE_BY_CHANNELNEWTOP.getValue();
            s = EntryPoint.HIIDO_PLAY_WITH_FRIENDS.getValue();
            t = EntryPoint.HIIDO_BOTTOM_ADD.getValue();
            u = EntryPoint.BOTTOM_PLUS_CREATE.getValue();
            v = EntryPoint.BOTTOM_LIST_CREATE.getValue();
            w = EntryPoint.CHANNEL_CHOOSE_CREATE.getValue();
            x = EntryPoint.IM_SIDEBAR_CREATE.getValue();
            y = EntryPoint.BOTTOM_PLUS_CHANNEL_SWITCH_PANEL.getValue();
        }
    }

    private a() {
        this.e = com.yy.appbase.account.b.n();
        this.f = com.yy.appbase.account.b.n();
        this.n = "";
        this.p = "";
        this.q = 1;
        this.r = false;
        this.s = 1;
        this.u = 1;
        this.v = "";
        this.z = 0;
        this.A = 0;
        this.B = false;
        this.E = true;
        this.G = false;
        this.I = false;
        this.f927J = "-1";
        this.K = null;
        this.L = "";
        this.M = null;
        this.N = false;
        this.O = false;
        this.P = "";
    }

    public static a a() {
        return new a();
    }

    public static a b(String r1, int r2) {
        return new C1206a().n(r1).h(r2).c();
    }

    public static a c(String r1, int r2, long r3) {
        return new C1206a().n(r1).h(r2).e(r3).c();
    }

    public String toString() {
        return "CreateChannelParams{type=" + this.a + ", name='" + this.b + "', tagId='" + this.c + "', extraTagBean=" + this.d + ", ownUid=" + this.e + ", creatorUid=" + this.f + ", parentCid='" + this.g + "', isSameCity=" + this.h + ", sameCityInfo=" + this.i + ", from=" + this.j + ", cardId=" + this.k + ", mustSelectTag=" + this.l + ", needCheckPermit=" + this.m + ", avatar='" + this.n + "', channelPluginData=" + this.o + ", password='" + this.p + "', joinMode=" + this.q + ", isShowGamePanel=" + this.r + ", createType=" + this.s + ", createFrom=" + this.t + ", lockEnterMode=" + this.u + ", source='" + this.v + "', beRoleMode=" + this.w + ", joinPayLevel=" + this.x + ", joinActiveTime=" + this.y + ", joinActiveMic=" + this.A + ", joinActiveDays=" + this.z + ", joinConditionOr=" + this.B + ", firstType=" + this.C + ", secondType=" + this.D + ", channelTemplateId=" + this.P + '}';
    }
}
