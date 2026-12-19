package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class r9 {

    @NotNull
    public static final a x = null;

    @NotNull
    private static final r9 y = null;

    @SerializedName("anchorCanSwitchQuality")
    private boolean a;

    @SerializedName("anchorDefaultQuality")
    private int b;

    @SerializedName("audienceCanSwitchQuality")
    private boolean c;

    @SerializedName("audienceDefaultQuality")
    private int d;

    @SerializedName("anchorCanCartonTip")
    private boolean e;

    @SerializedName("audienceCanCartonTip")
    private boolean f;

    @SerializedName("cartonContinuousTime")
    private int g;

    @SerializedName("cartonHoldingTime")
    private int h;

    @SerializedName("cartonCheckTotalTime")
    private int i;

    @SerializedName("cartonRecoveryDuration")
    private int j;

    @SerializedName("simpleCartonContinuousMillis")
    private int k;

    @SerializedName("radioDefaultCodeRate")
    @NotNull
    private List<b> l;

    @SerializedName("liveHeartBeatTimeoutTimes")
    private final int m;

    @SerializedName("radioPreload")
    private boolean n;

    @SerializedName("liveWeakLock")
    private boolean o;

    @SerializedName("dynamicBeauty")
    private boolean p;

    @SerializedName("loadFlvTimeout")
    private long q;

    @SerializedName("loadDashTimeout")
    private long r;

    @SerializedName("loopMicSeatUidSet")
    private boolean s;

    @SerializedName("enable_secure_screen")
    private boolean t;

    @SerializedName("enable_cdn_h265")
    private boolean u;

    @SerializedName("enable_delay_handle_cdn_end")
    private long v;

    @SerializedName("black_surface_workaround_api_31")
    private boolean w;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final r9 a() {
            return r9.a();
        }
    }

    public static final class b {
        private int a;

        @NotNull
        private String b;

        public static final class a {
        }

        public b() {
            this.b = "";
        }

        public final int a() {
            return this.a;
        }

        @Nullable
        public final a b() {
            return null;
        }

        @NotNull
        public String toString() {
            return "LiveCodeRate(codeRate=" + this.a + ", streamId='" + this.b + "', mediaInfo=null)";
        }
    }

    static {
        x = new a(null);
        y = new r9();
    }

    public r9() {
        this.b = 2;
        this.d = 1;
        this.e = true;
        this.f = true;
        this.g = 8;
        this.h = 10;
        this.i = 20;
        this.j = 20;
        this.k = 1000;
        this.l = new ArrayList();
        this.m = 8;
        this.n = true;
        this.o = true;
        this.p = true;
        this.q = 8000;
        this.r = 8000;
        this.t = true;
        this.u = true;
        this.v = 3000;
    }

    public static final /* synthetic */ r9 a() {
        return y;
    }

    public final boolean b() {
        return this.e;
    }

    public final boolean c() {
        return this.a;
    }

    public final int d() {
        return this.b;
    }

    public final boolean e() {
        return this.f;
    }

    public final boolean f() {
        return this.c;
    }

    public final int g() {
        return this.d;
    }

    public final boolean h() {
        return this.w;
    }

    public final boolean i() {
        return this.p;
    }

    public final boolean j() {
        return this.u;
    }

    public final boolean k() {
        return this.t;
    }

    public final long l() {
        return this.v;
    }

    public final int m() {
        return this.m;
    }

    public final boolean n() {
        return this.o;
    }

    public final long o() {
        return this.r;
    }

    public final long p() {
        return this.q;
    }

    public final boolean q() {
        return this.s;
    }

    @NotNull
    public final List<b> r() {
        return this.l;
    }

    public final boolean s() {
        return this.n;
    }

    public final int t() {
        return this.k;
    }

    @NotNull
    public String toString() {
        return "RadioLiveConfigData(anchorCanSwitchQuality=" + this.a + ", anchorDefaultQuality=" + this.b + ", audienceCanSwitchQuality=" + this.c + ", audienceDefaultQuality=" + this.d + ", anchorCanCartonTip=" + this.e + ", audienceCanCartonTip=" + this.f;
    }
}
