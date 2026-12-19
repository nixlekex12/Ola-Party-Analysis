package com.yy.hiyo.channel;

import android.os.SystemClock;
import androidx.annotation.MainThread;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.r;
import com.yy.hiidostatis.api.StatisContent;
import com.yy.hiyo.voice.base.mediav1.bean.StreamSubType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class w2 {

    @NotNull
    public static final a i = null;
    private static final int j = 0;
    private static final int k = 0;
    private long a;
    private long b;
    private long c;
    private long d;
    private long e;
    private boolean f;

    @Nullable
    private StreamSubType g;

    @NotNull
    private String h;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[StreamSubType.values().length];
            r0[StreamSubType.STREAM_SUBTYPE_THUNDER_RAW.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[StreamSubType.STREAM_SUBTYPE_CDN_FLV.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[StreamSubType.STREAM_SUBTYPE_CDN_DASH.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[StreamSubType.STREAM_SUBTYPE_THUNDER_TRANS.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    static {
        i = new a(null);
        j = com.yy.base.utils.w0.i();
        k = com.yy.base.utils.w0.f();
    }

    public w2() {
        this.h = "";
    }

    private final String a(int r2) {
        if (r2 != 24) goto L5;
        return "/1";
    L5:
        return "/0";
    }

    private final void h() {
        this.a = 0;
        this.b = 0;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.g = null;
    }

    @MainThread
    public final void b() {
        if (this.f == false) goto L5;
        return;
    L5:
        if (this.a <= 0) goto L10;
        this.c = SystemClock.elapsedRealtime();
        com.yy.base.timing.b.a(this.h, "onChannelPageFirstFrame");
        return;
    }

    @MainThread
    public final void c() {
        if (this.f == false) goto L5;
        return;
    L5:
        if (this.a <= 0) goto L10;
        this.b = SystemClock.elapsedRealtime();
        com.yy.base.timing.b.a(this.h, "onJoinChannelRequestEnd");
        return;
    }

    @MainThread
    public final void d(@NotNull StreamSubType r6) {
        Intrinsics.checkNotNullParameter(r6, "streamSubType");
        if (this.f == false) goto L5;
        return;
    L5:
        if (this.a <= 0) goto L10;
        this.g = r6;
        this.e = SystemClock.elapsedRealtime();
        com.yy.base.timing.b.a(this.h, "onJoinLiveRoomEnd");
        return;
    }

    public final void e(int r11, boolean r12, int r13, int r14) {
        String r15 = a(r14);
        if (r11 == 14) goto L7;
        if (r11 != 15) goto L9;
        String r0 = "channel/multivideoleave";
    L10:
        long r2 = this.a;
        if (r2 <= 0) goto L25;
        long r7 = this.e;
        if (r7 <= 0) goto L15;
        long r8 = r7 - r2;
        String r3 = "0";
    L17:
        if (r.e(r0) == true) goto L19;
        com.yy.yylite.commonbase.hiido.i.I(r0, r8, r3);
    L19:
        long r4 = SystemClock.elapsedRealtime() - this.a;
        if (r13 == (-1)) goto L25;
        if (r4 <= 60000) goto L25;
        ChannelListLocalStatHelper.a.n(r13);
        goto L25
    L15:
        r8 = SystemClock.elapsedRealtime() - this.a;
        r3 = "1";
    L25:
        if (this.b > 0) goto L27;
    L36:
        this.b = 0;
        return;
    L27:
        if (this.e > 0) goto L36;
        long r5 = SystemClock.elapsedRealtime() - this.a;
        if (r5 <= 15000) goto L31;
        r5 = 15000;
    L31:
        if (r11 != 15) goto L34;
        String r16 = "channel/multivideostart";
    L33:
        com.yy.yylite.commonbase.hiido.i.I(r16, r5, "1");
        goto L36
    L34:
        if (r12 == false) goto L36;
        r16 = "channel/videostart/2" + r15;
    L9:
        r0 = "";
        goto L10
    L7:
        if (r12 == false) goto L9;
        r0 = "channel/leavevideo" + r15;
        goto L10
    }

    @MainThread
    public final void f() {
        if (this.f == false) goto L5;
        return;
    L5:
        if (this.a <= 0) goto L10;
        this.d = SystemClock.elapsedRealtime();
        com.yy.base.timing.b.a(this.h, "onVideoStreamOpen");
        return;
    }

    @MainThread
    public final void g(int r10, @Nullable String r11, boolean r12, int r13) {
        com.yy.base.timing.b.c(this.h);
        if (this.f == false) goto L5;
        return;
    L5:
        if (this.a <= 0) goto L51;
        this.f = true;
        StatisContent r1 = new StatisContent();
        r1.h("act", "hagoperf");
        r1.h("perftype", "channel_time");
        if (r11 != null) goto L10;
        r11 = "";
    L10:
        r1.h("sfield", r11);
        String r14 = "1";
        if (r12 == false) goto L13;
        String r15 = "1";
    L14:
        r1.h("sfieldtwo", r15);
        long r5 = this.b;
        if (r5 <= 0) goto L17;
        r1.g("ifield", r5 - this.a);
    L17:
        long r6 = this.c;
        if (r6 <= 0) goto L20;
        r1.g("ifieldtwo", r6 - this.a);
    L20:
        long r7 = this.d;
        if (r7 <= 0) goto L23;
        r1.g("ifieldthree", r7 - this.a);
    L23:
        StreamSubType r16 = this.g;
        if (r16 != null) goto L26;
        int r17 = -1;
    L27:
        if (r17 != 1) goto L29;
        r14 = "0";
    L38:
        r1.h("sfieldfive", r14);
        r1.f("ifieldfive", r13);
        long r8 = this.e;
        if (r8 <= 0) goto L48;
        long r9 = r8 - this.a;
        if (r9 <= 15000) goto L43;
        r9 = 15000;
    L43:
        r1.g("ifieldfour", r9);
        if (r10 != 15) goto L46;
        String r18 = "channel/multivideostart";
    L47:
        com.yy.yylite.commonbase.hiido.i.I(r18, r9, "0");
        r1.f("sfieldthree", j);
        r1.f("sfieldfour", k);
        goto L48
    L46:
        r18 = "channel/videostart/2" + a(r13) + '/' + r14;
    L48:
        com.yy.yylite.commonbase.hiido.i.M(r1);
        return;
    L29:
        if (r17 == 2) goto L38;
        if (r17 != 3) goto L33;
        r14 = "2";
        goto L38
    L33:
        if (r17 == 4) goto L35;
        r14 = "-1";
        goto L38
    L35:
        r14 = "3";
        goto L38
    L26:
        r17 = b.a[r16.ordinal()];
        goto L27
    L13:
        r15 = "0";
        goto L14
    }

    @MainThread
    public final void i(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.CHANNEL_ID);
        h();
        this.a = SystemClock.elapsedRealtime();
        String r4 = "Channel:" + r3;
        this.h = r4;
        com.yy.base.timing.b.b(r4);
        com.yy.base.timing.b.a(this.h, "enterChannel");
    }
}
