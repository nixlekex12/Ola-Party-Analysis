package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class h5 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final f b = null;

    @NotNull
    private m a;

    public static final class a {

        @SerializedName("game_result_delay")
        private long a;

        @SerializedName("give_like_delay")
        private long b;

        @SerializedName("give_like_probability")
        private int c;

        @SerializedName("send_emoji_series")
        @NotNull
        private String d;

        public a() {
            this.a = 2000;
            this.b = 1000;
            this.c = 70;
            this.d = "3-7";
        }

        @NotNull
        public final String a() {
            return this.d;
        }

        public final long b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }

        public final long d() {
            return this.a;
        }
    }

    public static final class a0 {

        @SerializedName("no_action_delay")
        private int a;

        @SerializedName("no_action_countdown")
        private int b;

        @SerializedName("guide_game_id")
        @NotNull
        private String c;

        public a0() {
            this.a = 30;
            this.b = 120;
            this.c = "yangyangdazuozhan_yn";
        }
    }

    public static final class b {

        @SerializedName("userType")
        private int a;

        @SerializedName("maxCount")
        private int b;

        @SerializedName("triggerConfig")
        @NotNull
        private Map<String, Integer> c;

        public b() {
            this.c = kotlin.collections.j0.h();
        }

        public final int a() {
            return this.b;
        }

        @NotNull
        public final Map<String, Integer> b() {
            return this.c;
        }

        public final int c() {
            return this.a;
        }
    }

    public static final class b0 {

        @SerializedName("threshold")
        private int a;

        @SerializedName("limit")
        private int b;

        @SerializedName("switch_on")
        private boolean c;

        @SerializedName("game_id")
        @NotNull
        private String d;

        public b0() {
            this.a = 3;
            this.b = 3;
            this.c = true;
            this.d = "ludoduliyouxi_yn";
        }

        @NotNull
        public final String a() {
            return this.d;
        }

        public final int b() {
            return this.b;
        }

        public final boolean c() {
            return this.c;
        }

        public final int d() {
            return this.a;
        }

        public final void e(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "<set-?>");
            this.d = r2;
        }

        public final void f(int r1) {
            this.b = r1;
        }

        public final void g(boolean r1) {
            this.c = r1;
        }

        public final void h(int r1) {
            this.a = r1;
        }

        @NotNull
        public String toString() {
            return "{switch_on: " + this.c + ", game: '" + this.d + "', threshold: " + this.a + ", limit: " + this.b + '}';
        }
    }

    public static final class c {

        @SerializedName("low_phone_num")
        private int a;

        @SerializedName("middle_phone_num")
        private int b;

        @SerializedName("high_phone_num")
        private int c;

        public c() {
            this.b = 2;
            this.c = 5;
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.a;
        }

        public final int c() {
            return this.b;
        }
    }

    public static final class c0 {

        @SerializedName(RemoteMessageConst.Notification.CONTENT)
        @NotNull
        private final List<d0> a;

        /* JADX WARN: Multi-variable type inference failed */
        public c0() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public c0(@NotNull List<d0> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            this.a = r2;
        }

        public /* synthetic */ c0(List r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = new ArrayList();
        L5:
            this(r1);
        }

        @NotNull
        public final List<d0> a() {
            return this.a;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof c0) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.a, ((c0) r4).a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return "NotificationTestExpConfig(data=" + this.a + ')';
        }
    }

    public static final class d {

        @SerializedName("min_request_interval")
        private int a;

        public d() {
            this.a = 30;
        }

        public final int a() {
            return this.a;
        }
    }

    public static final class d0 {

        @SerializedName("item_id")
        private final int a;

        @SerializedName(RemoteMessageConst.Notification.PRIORITY)
        private final int b;

        @SerializedName("textI18n")
        @NotNull
        private final Map<String, String> c;

        @SerializedName("titleI18n")
        @NotNull
        private final Map<String, String> d;

        public d0() {
            this(0, 0, null, null, 15, null);
        }

        public d0(int r2, int r3, @NotNull Map<String, String> r4, @NotNull Map<String, String> r5) {
            Intrinsics.checkNotNullParameter(r4, "contentI18n");
            Intrinsics.checkNotNullParameter(r5, "titleI18n");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public /* synthetic */ d0(int r1, int r2, Map r3, Map r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 1) == 0) goto L6;
            r1 = 0;
        L6:
            if ((r5 & 2) == 0) goto L9;
            r2 = -1;
        L9:
            if ((r5 & 4) == 0) goto L12;
            r3 = new LinkedHashMap();
        L12:
            if ((r5 & 8) == 0) goto L14;
            r4 = new LinkedHashMap();
        L14:
            this(r1, r2, r3, r4);
        }

        @NotNull
        public final Map<String, String> a() {
            return this.c;
        }

        public final int b() {
            return this.a;
        }

        public final int c() {
            return this.b;
        }

        @NotNull
        public final Map<String, String> d() {
            return this.d;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof d0) == true) goto L8;
            return false;
        L8:
            d0 r6 = (d0) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.d, r6.d) == true) goto L20;
            return false;
        L20:
            return true;
        }

        public int hashCode() {
            return (((((this.a * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        @NotNull
        public String toString() {
            return "NotificationTestExpConfigItem(itemId=" + this.a + ", priority=" + this.b + ", contentI18n=" + this.c + ", titleI18n=" + this.d + ')';
        }
    }

    public static final class e {

        @SerializedName("coin_threshold")
        private long a;

        @SerializedName("day_times")
        private int b;

        @SerializedName("continue_days")
        private int c;

        @SerializedName("cool_days")
        private int d;

        public e() {
            this.a = 800;
            this.b = 1;
            this.c = 3;
            this.d = 7;
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.d;
        }

        public final int c() {
            return this.b;
        }

        public final long d() {
            return this.a;
        }
    }

    public static final class e0 {

        @SerializedName("guide_duration")
        private long a;

        public e0() {
            this.a = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
        }
    }

    public static final class f {
        private f() {
        }

        public /* synthetic */ f(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class f0 {

        @SerializedName("manufacturer")
        @NotNull
        private List<String> a;

        public f0() {
            this.a = kotlin.collections.r.m();
        }

        @NotNull
        public final List<String> a() {
            return this.a;
        }
    }

    public static final class g {

        @SerializedName("gids")
        @NotNull
        private final List<String> a;

        @SerializedName("show_limit")
        private final int b;

        /* JADX WARN: Multi-variable type inference failed */
        public g() {
            this(null, 0, 3, 0 == true ? 1 : 0);
        }

        public g(@NotNull List<String> r2, int r3) {
            Intrinsics.checkNotNullParameter(r2, "gids");
            this.a = r2;
            this.b = r3;
        }

        public /* synthetic */ g(List r1, int r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = new ArrayList();
        L6:
            if ((r3 & 2) == 0) goto L8;
            r2 = 2;
        L8:
            this(r1, r2);
        }

        @NotNull
        public final List<String> a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof g) == true) goto L8;
            return false;
        L8:
            g r6 = (g) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L14;
            return false;
        L14:
            return true;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b;
        }

        @NotNull
        public String toString() {
            return "D1ChannelImproveConfig(gids=" + this.a + ", showLimit=" + this.b + ')';
        }
    }

    public static final class g0 {

        @SerializedName("exit_recommend_total_times")
        private int a;

        @SerializedName("exit_recommend_stay_duration")
        private int b;

        public g0() {
            this.a = 3;
            this.b = 60;
        }
    }

    public static final class h {

        @SerializedName("enter_switch")
        private final boolean a;

        public h() {
            this(false, 1, null);
        }

        public h(boolean r1) {
            this.a = r1;
        }

        public /* synthetic */ h(boolean r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = false;
        L5:
            this(r1);
        }

        public final boolean a() {
            return this.a;
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof h) == true) goto L9;
            return false;
        L9:
            if (this.a == ((h) r4).a) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            boolean r0 = this.a;
            if (r0 == false) goto L6;
            return 1;
        L6:
            return r0 ? 1 : 0;
        }

        @NotNull
        public String toString() {
            return "DLGuestEnterRoomConfig(enterEnable=" + this.a + ')';
        }
    }

    public static final class h0 {

        @SerializedName("show")
        private boolean a;

        @SerializedName("jumpUrl")
        @NotNull
        private String b;

        public h0() {
            this.b = "";
        }

        @NotNull
        public final String a() {
            return this.b;
        }

        public final boolean b() {
            return this.a;
        }
    }

    public static final class i {

        @SerializedName("exit_recommend_total_times")
        private int a;

        @SerializedName("exit_recommend_stay_duration")
        private int b;

        public i() {
            this.a = 3;
            this.b = 60;
        }
    }

    public static final class i0 {

        @SerializedName("blacklist_uid")
        @NotNull
        private List<Long> a;

        @SerializedName("unread_ignore_threshold")
        private int b;

        @SerializedName("hide_entrance")
        private boolean c;

        public i0() {
            this.a = kotlin.collections.r.m();
            this.b = 1;
        }

        @NotNull
        public final List<Long> a() {
            return this.a;
        }

        public final boolean b() {
            return this.c;
        }

        public final int c() {
            return this.b;
        }
    }

    public static final class j {

        @SerializedName("refresh_limit")
        private long a;

        @SerializedName("refresh_timing")
        private long b;

        public j() {
            this.a = CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL;
            this.b = 120000;
        }

        public final long a() {
            return this.a;
        }

        public final long b() {
            return this.b;
        }
    }

    public static final class k {

        @SerializedName("day_frequency")
        private int a;

        @SerializedName("game_count")
        private int b;

        public k() {
            this.a = 5;
            this.b = 5;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }
    }

    public static final class l {

        @SerializedName("mainPageDelayTime")
        private int a;

        @SerializedName("minJoinGameTimes")
        private int b;

        @SerializedName("totalTimesWhenHomeStay")
        private int c;

        @SerializedName("totalTimesWhenBackPressed")
        private int d;

        public l() {
            this.a = 10;
            this.b = 5;
            this.c = 2;
            this.d = 2;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.d;
        }

        public final int d() {
            return this.c;
        }
    }

    public static final class m {

        @SerializedName("mlbb_user_guide")
        @NotNull
        private final v A;

        @SerializedName("enter_channel_agreement_switch")
        private boolean B;

        @SerializedName("deeplink_play_tab_config")
        @Nullable
        private o C;

        @SerializedName("play_live_guide_config")
        @NotNull
        private s D;

        @SerializedName("d1_channel_improve_config")
        @NotNull
        private g E;

        @SerializedName("dl_guest_enter_room_config")
        @NotNull
        private h F;

        @SerializedName("bbs_list_preload_config")
        @NotNull
        private c G;

        @SerializedName("penetration_guide_strategy")
        @NotNull
        private e0 a;

        @SerializedName("new_user_enter_room_strategy")
        @NotNull
        private y b;

        @SerializedName("low_act_day_two_strategy")
        @NotNull
        private u c;

        @SerializedName("new_user_ai_activate")
        @NotNull
        private w d;

        @SerializedName("exit_recommend_strategy")
        @NotNull
        private i e;

        @SerializedName("new_user_check_in")
        @NotNull
        private x f;

        @SerializedName("ai_game_result")
        @NotNull
        private a g;

        @SerializedName("coin_sys_guide")
        @NotNull
        private e h;

        @SerializedName("who_has_seen_me")
        @NotNull
        private i0 i;

        @SerializedName("new_user_path")
        @NotNull
        private z j;

        @SerializedName("guest_login_reward")
        @NotNull
        private n k;

        @SerializedName("wealth_level")
        @NotNull
        private h0 l;

        @SerializedName("push_badge_filter")
        @NotNull
        private f0 m;

        @SerializedName("auto_badger")
        @NotNull
        private b n;

        @SerializedName("game_pk_invite")
        @NotNull
        private l o;

        @SerializedName("game_guide_channel")
        @NotNull
        private k p;

        @SerializedName("launch_channel_page")
        @NotNull
        private t q;

        @SerializedName("follower_channel_online")
        @NotNull
        private j r;

        @SerializedName("channel_tab_icon")
        @NotNull
        private d s;

        @SerializedName("hago_exit_recommend_strategy")
        @NotNull
        private g0 t;

        @SerializedName("no_action_coin")
        @NotNull
        private a0 u;

        @SerializedName("home_game_distribute_strategy")
        @NotNull
        private q v;

        @SerializedName("no_action_ludo")
        @NotNull
        private b0 w;

        @SerializedName("home_game_dispatch")
        @NotNull
        private p x;

        @SerializedName("home_party_guide_config")
        @NotNull
        private r y;

        @SerializedName("notification_test_exp")
        @NotNull
        private c0 z;

        /* JADX WARN: Multi-variable type inference failed */
        public m() {
            this.a = new e0();
            this.b = new y();
            this.c = new u();
            this.d = new w();
            this.e = new i();
            this.f = new x();
            this.g = new a();
            this.h = new e();
            this.i = new i0();
            this.j = new z();
            this.k = new n();
            this.l = new h0();
            this.m = new f0();
            this.n = new b();
            this.o = new l();
            this.p = new k();
            this.q = new t();
            this.r = new j();
            this.s = new d();
            this.t = new g0();
            this.u = new a0();
            this.v = new q();
            this.w = new b0();
            this.x = new p();
            long r4 = 0;
            this.y = new r(0, r4, null, 7, null);
            int r2 = 1;
            this.z = new c0(null, r2, 0 == true ? 1 : 0);
            this.A = new v(r4, 0 == true ? 1 : 0, null, 0, 0, 31, null);
            this.B = !com.yy.base.utils.j.a();
            this.D = new s(false, 0, 0, null, 15, null);
            Object[] r1 = 0 == true ? 1 : 0;
            Object[] r3 = 0 == true ? 1 : 0;
            this.E = new g(r1, 0 == true ? 1 : 0, 3, r3);
            this.F = new h(0 == true ? 1 : 0, r2, 0 == true ? 1 : 0);
            this.G = new c();
        }

        @NotNull
        public final a a() {
            return this.g;
        }

        @NotNull
        public final b b() {
            return this.n;
        }

        @NotNull
        public final c c() {
            return this.G;
        }

        @NotNull
        public final d d() {
            return this.s;
        }

        @NotNull
        public final e e() {
            return this.h;
        }

        @NotNull
        public final g f() {
            return this.E;
        }

        @NotNull
        public final h g() {
            return this.F;
        }

        public final boolean h() {
            return this.B;
        }

        @NotNull
        public final j i() {
            return this.r;
        }

        @NotNull
        public final k j() {
            return this.p;
        }

        @NotNull
        public final l k() {
            return this.o;
        }

        @NotNull
        public final n l() {
            return this.k;
        }

        @NotNull
        public final p m() {
            return this.x;
        }

        @NotNull
        public final q n() {
            return this.v;
        }

        @NotNull
        public final r o() {
            return this.y;
        }

        @NotNull
        public final v p() {
            return this.A;
        }

        @NotNull
        public final z q() {
            return this.j;
        }

        @NotNull
        public final b0 r() {
            return this.w;
        }

        @NotNull
        public final c0 s() {
            return this.z;
        }

        @NotNull
        public final s t() {
            return this.D;
        }

        @NotNull
        public final f0 u() {
            return this.m;
        }

        @NotNull
        public final h0 v() {
            return this.l;
        }

        @NotNull
        public final i0 w() {
            return this.i;
        }
    }

    public static final class n {

        @SerializedName("isOpen")
        private boolean a;

        public n() {
        }

        public final boolean a() {
            return this.a;
        }
    }

    public static final class o {

        @SerializedName(RemoteMessageConst.Notification.CONTENT)
        @NotNull
        private final List<Object> a;

        /* JADX WARN: Multi-variable type inference failed */
        public o() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public o(@NotNull List<Object> r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            this.a = r2;
        }

        public /* synthetic */ o(List r1, int r2, DefaultConstructorMarker r3) {
            if ((r2 & 1) == 0) goto L5;
            r1 = new ArrayList();
        L5:
            this(r1);
        }

        public boolean equals(@Nullable Object r4) {
            if (this != r4) goto L6;
            return true;
        L6:
            if ((r4 instanceof o) == true) goto L9;
            return false;
        L9:
            if (Intrinsics.c(this.a, ((o) r4).a) == true) goto L11;
            return false;
        L11:
            return true;
        }

        public int hashCode() {
            return this.a.hashCode();
        }

        @NotNull
        public String toString() {
            return "HomeDeepLinkConfig(data=" + this.a + ')';
        }
    }

    public static final class p {

        @SerializedName("click_threshold")
        private int a;

        @SerializedName("page_threshold")
        private int b;

        public p() {
            this.a = 2;
            this.b = 2;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }
    }

    public static final class q {

        @SerializedName("top_limit")
        private int a;

        @SerializedName("top_depth")
        private int b;

        @SerializedName("experience_least")
        private int c;

        @SerializedName("exposure_least")
        private int d;

        @SerializedName("favourite_snapshot")
        private int e;

        public q() {
            this.a = 2;
            this.b = 5;
            this.c = 2;
            this.d = 3;
            this.e = 10;
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.d;
        }

        public final int c() {
            return this.e;
        }

        public final int d() {
            return this.b;
        }

        public final int e() {
            return this.a;
        }

        @NotNull
        public String toString() {
            return "{topLimit: " + this.a + ", topDepth: " + this.b + ", experienceLeast: " + this.c + ", exposureLeast: " + this.c + ", favouriteSnapshot: " + this.e + '}';
        }
    }

    public static final class r {

        @SerializedName("trigger_stay_time")
        private final long a;

        @SerializedName("trigger_time_interval")
        private final long b;

        @SerializedName("panel_alert_text")
        @NotNull
        private final Map<String, String> c;

        public r() {
            this(0, 0, null, 7, null);
        }

        public r(long r2, long r4, @NotNull Map<String, String> r6) {
            Intrinsics.checkNotNullParameter(r6, "tipsMap");
            this.a = r2;
            this.b = r4;
            this.c = r6;
        }

        public /* synthetic */ r(long r7, long r9, Map r11, int r12, DefaultConstructorMarker r13) {
            if ((r12 & 1) == 0) goto L5;
            r7 = 5000;
        L5:
            long r1 = r7;
            if ((r12 & 2) == 0) goto L8;
            r9 = 72;
        L8:
            long r3 = r9;
            if ((r12 & 4) == 0) goto L11;
            r11 = new LinkedHashMap();
        L11:
            this(r1, r3, r11);
        }

        public final long a() {
            return this.b;
        }

        public final long b() {
            return this.a;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof r) == true) goto L8;
            return false;
        L8:
            r r9 = (r) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r9.c) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c.hashCode();
        }

        @NotNull
        public String toString() {
            return "HomePartyGuideConfig(stayTime=" + this.a + ", intervalTime=" + this.b + ", tipsMap=" + this.c + ')';
        }
    }

    public static final class s {

        @SerializedName("enable")
        private final boolean a;

        @SerializedName("trigger_stay_time")
        private final long b;

        @SerializedName("trigger_time_interval")
        private final long c;

        @SerializedName("panel_alert_text")
        @NotNull
        private final Map<String, String> d;

        public s() {
            this(false, 0, 0, null, 15, null);
        }

        public s(boolean r2, long r3, long r5, @NotNull Map<String, String> r7) {
            Intrinsics.checkNotNullParameter(r7, "tipsMap");
            this.a = r2;
            this.b = r3;
            this.c = r5;
            this.d = r7;
        }

        public /* synthetic */ s(boolean r5, long r6, long r8, Map r10, int r11, DefaultConstructorMarker r12) {
            if ((r11 & 1) == 0) goto L6;
            r5 = false;
        L6:
            if ((r11 & 2) == 0) goto L8;
            r6 = 5000;
        L8:
            long r0 = r6;
            if ((r11 & 4) == 0) goto L11;
            r8 = 72;
        L11:
            long r2 = r8;
            if ((r11 & 8) == 0) goto L14;
            r10 = new LinkedHashMap();
        L14:
            boolean r7 = r5;
            this(r7, r0, r2, r10);
        }

        public final boolean a() {
            return this.a;
        }

        public final long b() {
            return this.c;
        }

        public final long c() {
            return this.b;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof s) == true) goto L8;
            return false;
        L8:
            s r9 = (s) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (this.b == r9.b) goto L15;
            return false;
        L15:
            if (this.c == r9.c) goto L18;
            return false;
        L18:
            if (Intrinsics.c(this.d, r9.d) == true) goto L20;
            return false;
        L20:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v8 */
        /* JADX WARN: Type inference failed for: r0v9 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = r0;
            if (r0 == false) goto L6;
            r1 = 1;
        L6:
            return (((((r1 * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + this.d.hashCode();
        }

        @NotNull
        public String toString() {
            return "HomePartyLiveGuideConfig(enable=" + this.a + ", stayTime=" + this.b + ", intervalTime=" + this.c + ", tipsMap=" + this.d + ')';
        }
    }

    public static final class t {

        @SerializedName("party_active_days")
        private int a;

        @SerializedName("live_active_days")
        private int b;

        @SerializedName("team_up_room_active_days")
        private int c;

        @SerializedName("targetUserSwitch")
        private int d;

        public t() {
            this.a = 3;
            this.b = 3;
            this.c = 3;
        }
    }

    public static final class u {

        @SerializedName("trigger_times")
        private int a;

        @SerializedName("invite_float_duration")
        private long b;

        public u() {
            this.a = 3;
            this.b = 10000;
        }
    }

    public static final class v {

        @SerializedName("trigger_delay")
        private final long a;

        @SerializedName("trigger_channel")
        @Nullable
        private final String b;

        @SerializedName("trigger_type")
        @Nullable
        private final String c;

        @SerializedName("no_click_days")
        private final int d;

        @SerializedName("reset_days")
        private final int e;

        public v() {
            this(0, null, null, 0, 0, 31, null);
        }

        public v(long r1, @Nullable String r3, @Nullable String r4, int r5, int r6) {
            this.a = r1;
            this.b = r3;
            this.c = r4;
            this.d = r5;
            this.e = r6;
        }

        public /* synthetic */ v(long r8, String r10, String r11, int r12, int r13, int r14, DefaultConstructorMarker r15) {
            if ((r14 & 1) == 0) goto L5;
            r8 = 5000;
        L5:
            long r1 = r8;
            if ((r14 & 2) == 0) goto L8;
            r10 = "C_1402583208419153052_V1_ID_881_ID";
        L8:
            String r3 = r10;
            if ((r14 & 4) == 0) goto L11;
            r11 = "gangup";
        L11:
            String r4 = r11;
            if ((r14 & 8) == 0) goto L14;
            int r5 = 3;
        L16:
            if ((r14 & 16) == 0) goto L18;
            int r6 = 30;
        L19:
            this(r1, r3, r4, r5, r6);
            return;
        L18:
            r6 = r13;
            goto L19
        L14:
            r5 = r12;
            goto L16
        }

        public final int a() {
            return this.d;
        }

        public final int b() {
            return this.e;
        }

        @Nullable
        public final String c() {
            return this.b;
        }

        public final long d() {
            return this.a;
        }

        @Nullable
        public final String e() {
            return this.c;
        }

        public boolean equals(@Nullable Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if ((r8 instanceof v) == true) goto L8;
            return false;
        L8:
            v r9 = (v) r8;
            if (this.a == r9.a) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r9.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r9.c) == true) goto L18;
            return false;
        L18:
            if (this.d == r9.d) goto L21;
            return false;
        L21:
            if (this.e == r9.e) goto L23;
            return false;
        L23:
            return true;
        }

        public int hashCode() {
            int r0 = androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31;
            String r1 = this.b;
            int r2 = 0;
            if (r1 != null) goto L5;
            int r3 = 0;
        L6:
            int r4 = (r0 + r3) * 31;
            String r5 = this.c;
            if (r5 == null) goto L11;
            r2 = r5.hashCode();
        L11:
            return ((((r4 + r2) * 31) + this.d) * 31) + this.e;
        L5:
            r3 = r1.hashCode();
            goto L6
        }

        @NotNull
        public String toString() {
            return "MlbbUserGuide(triggerDelay=" + this.a + ", triggerChannel=" + this.b + ", triggerType=" + this.c + ", noClickDays=" + this.d + ", resetDays=" + this.e + ')';
        }
    }

    public static final class w {

        @SerializedName("enter_duration")
        private long a;

        @SerializedName("reply_expire")
        private long b;

        @SerializedName("sys_notice_duration")
        private long c;

        @SerializedName("invite_sitdown_duration")
        private long d;

        @SerializedName("notice_after_duration")
        private long e;

        @SerializedName("change_ai_times")
        private int f;

        public w() {
            this.a = 3000;
            this.b = 20000;
            this.c = 5000;
            this.d = 60000;
            this.e = 10000;
            this.f = 2;
        }
    }

    public static final class x {

        @SerializedName("trigger_times")
        private int a;

        public x() {
            this.a = 3;
        }
    }

    public static final class y {

        @SerializedName("channel_in_stay")
        @Nullable
        private Map<String, Long> a;

        @SerializedName("channel_out_stay")
        @Nullable
        private Map<String, Long> b;

        @SerializedName("trigger_times")
        private int c;

        public y() {
            this.c = 2;
        }
    }

    public static final class z {

        @SerializedName("leastForegroundTimeYesterday")
        private int a;

        @SerializedName("dismissDelay")
        private int b;

        public z() {
            this.b = 20;
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            int r0 = this.a;
            if (r0 <= 0) goto L5;
            return r0;
        L5:
            if (com.yy.base.utils.j.d() == false) goto L8;
            return 13;
        L8:
            if (com.yy.base.utils.j.e() == false) goto L11;
        L9:
            return 20;
        L11:
            if (com.yy.base.utils.j.c() == false) goto L14;
            return 19;
        L14:
            if (com.yy.base.utils.j.h() == false) goto L17;
            return 14;
        L17:
            if (com.yy.base.utils.j.g() == false) goto L20;
            return 16;
        L20:
            if (com.yy.base.utils.e0.b() == false) goto L9;
            return 14;
        }
    }

    static {
        b = new f(null);
    }

    public h5() {
        this.a = new m();
    }

    @NotNull
    public final m a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GROWTH_BUSINESS;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.length() != 0) goto L6;
        boolean r0 = true;
    L7:
        if (r0 == false) goto L9;
        return;
    L9:
        m r3 = (m) com.yy.base.utils.json.a.j(r2, m.class);
        if (r3 == null) goto L14;
        this.a = r3;
        return;
    L14:
        return;
    L6:
        r0 = false;
        goto L7
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        return true;
    }
}
