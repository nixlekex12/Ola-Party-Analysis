package com.yy.hiyo.wallet.ad.config;

import androidx.annotation.Nullable;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.r;
import com.yy.socialplatformbase.data.AdPlatform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.appconfigcenter.AdvertiseDetail;
import net.ihago.money.api.appconfigcenter.CommonAdvertiseInfo;

/* JADX INFO: loaded from: classes9.dex */
public class e {

    @SerializedName("update_time")
    private long a;

    @SerializedName("location_type")
    private int b;

    @SerializedName("first_req")
    private int c;

    @SerializedName("req_interval")
    private int d;

    @SerializedName("show_times")
    private int e;

    @SerializedName("ui_schema")
    private String f;

    @SerializedName("line_no")
    private int g;

    @SerializedName("game_mins")
    private int h;

    @SerializedName("can_close")
    private boolean i;

    @SerializedName("ad_details")
    private List<f> j;

    @SerializedName("conf_id")
    private int k;

    @SerializedName("cache_gameids")
    private List<String> l;

    @SerializedName("ad_group_id")
    private long m;

    @SerializedName("strategy_id")
    private long n;

    @SerializedName("win_streak_time")
    private int o;

    @SerializedName("req_time")
    private int p;

    @SerializedName(RemoteMessageConst.Notification.URL)
    private String q;

    static /* synthetic */ class a {
    }

    public static final class b {
        private long a;
        private int b;
        private int c;
        private int d;
        private int e;
        private String f;
        private int g;
        private int h;
        private boolean i;
        private List<f> j;
        private int k;
        private long l;
        private List<String> m;
        private long n;
        private int o;
        private String p;
        private int q;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }

        static /* synthetic */ long a(b r2) {
            return r2.a;
        }

        static /* synthetic */ int b(b r0) {
            return r0.b;
        }

        static /* synthetic */ int c(b r0) {
            return r0.k;
        }

        static /* synthetic */ List d(b r0) {
            return r0.m;
        }

        static /* synthetic */ long e(b r2) {
            return r2.n;
        }

        static /* synthetic */ int f(b r0) {
            return r0.o;
        }

        static /* synthetic */ String g(b r0) {
            return r0.p;
        }

        static /* synthetic */ long h(b r2) {
            return r2.l;
        }

        static /* synthetic */ int i(b r0) {
            return r0.q;
        }

        static /* synthetic */ int j(b r0) {
            return r0.c;
        }

        static /* synthetic */ int k(b r0) {
            return r0.d;
        }

        static /* synthetic */ int l(b r0) {
            return r0.e;
        }

        static /* synthetic */ String m(b r0) {
            return r0.f;
        }

        static /* synthetic */ int n(b r0) {
            return r0.g;
        }

        static /* synthetic */ int o(b r0) {
            return r0.h;
        }

        static /* synthetic */ boolean p(b r0) {
            return r0.i;
        }

        static /* synthetic */ List q(b r0) {
            return r0.j;
        }

        public b r(List<f> r1) {
            this.j = r1;
            return this;
        }

        public b s(long r1) {
            this.n = r1;
            return this;
        }

        public e t() {
            return new e(this, null);
        }

        public b u(String r1) {
            this.p = r1;
            return this;
        }

        public b v(int r1) {
            this.c = r1;
            return this;
        }

        public b w(int r1) {
            this.b = r1;
            return this;
        }

        public b x(int r1) {
            this.d = r1;
            return this;
        }

        public b y(int r1) {
            this.q = r1;
            return this;
        }

        public b z(long r1) {
            this.l = r1;
            return this;
        }
    }

    public e() {
        this.p = -1;
    }

    private e(b r3) {
        this.p = -1;
        this.a = b.a(r3);
        this.b = b.b(r3);
        this.c = b.j(r3);
        this.d = b.k(r3);
        this.e = b.l(r3);
        this.f = b.m(r3);
        this.g = b.n(r3);
        this.h = b.o(r3);
        this.i = b.p(r3);
        this.j = b.q(r3);
        this.k = b.c(r3);
        this.l = b.d(r3);
        this.m = b.e(r3);
        this.o = b.f(r3);
        this.q = b.g(r3);
        this.n = b.h(r3);
        this.p = b.i(r3);
    }

    /* synthetic */ e(b r1, a r2) {
        this(r1);
    }

    static e a(CommonAdvertiseInfo r5) {
        e r0 = new e();
        r0.a = r5.update_time.longValue();
        r0.b = r5.location_type.intValue();
        r0.c = r5.first_req.intValue();
        r0.d = r5.req_interval.intValue();
        r0.e = r5.show_times.intValue();
        r0.f = r5.ui_schema;
        r0.g = r5.line_no.intValue();
        r0.h = r5.game_mins.intValue();
        r0.i = r5.can_close.booleanValue();
        r0.k = r5.conf_id.intValue();
        r0.l = r5.cache_gameids;
        r0.m = r5.ad_group_id.intValue();
        r0.o = r5.win_streak_times.intValue();
        r0.q = r5.url;
        r0.j = new ArrayList();
        int r1 = r5.location_type.intValue();
        if (r.f(r5.ad_details) == true) goto L12;
        Iterator<AdvertiseDetail> r6 = r5.ad_details.iterator();
    L6:
        if (r6.hasNext() == false) goto L12;
        f r2 = f.a(r6.next());
        if (r0.j.contains(r2) == true) goto L6;
        if (r2.d() == AdPlatform.topon) goto L6;
        r0.j.add(r2);
        r(r1, r2);
    L12:
        return r0;
    }

    public static b q() {
        return new b(null);
    }

    private static void r(int r0, f r1) {
    }

    @Nullable
    public List<f> b() {
        if (this.j != null) goto L5;
        return null;
    L5:
        return new ArrayList(this.j);
    }

    public long c() {
        return this.m;
    }

    @Nullable
    public List<String> d() {
        if (this.l != null) goto L5;
        return null;
    L5:
        return new ArrayList(this.l);
    }

    public int e() {
        return this.k;
    }

    public String f() {
        return this.q;
    }

    public int g() {
        return this.c;
    }

    public int h() {
        return this.h;
    }

    public int i() {
        return this.g;
    }

    public int j() {
        return this.b;
    }

    public int k() {
        return this.d;
    }

    public int l() {
        return this.p;
    }

    public long m() {
        return this.n;
    }

    public String n() {
        return this.f;
    }

    public int o() {
        return this.o;
    }

    public boolean p() {
        return this.i;
    }

    public String toString() {
        return "AdvertiseConfigInfo:updateTime=" + this.a + "，locationType=" + this.b + ", firstReq=" + this.c + ", reqInterval=" + this.d + ", showTimes=" + this.e + ", uiSchema=" + this.f + ", lineNo=" + this.g + ", gameMins=" + this.h + ", canClose=" + this.i + ", adDetails=" + this.j + ", winStreakTime=" + this.o + ", confId=" + this.k + ", cacheGameIds=" + this.l + ", adGroupId=" + this.m;
    }
}
