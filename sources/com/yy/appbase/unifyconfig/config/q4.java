package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class q4 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private b a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_PROCESS_CONFIG);
            b r2 = null;
            if ((r0 instanceof q4) == false) goto L5;
            q4 r1 = (q4) r0;
        L6:
            if (r1 == null) goto L8;
            r2 = r1.a();
        L8:
            if (r2 != null) goto L12;
            return 0;
        L12:
            return r2.h();
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class b {

        @SerializedName("mul_min_support_device_level")
        private final int a;

        @SerializedName("default_process")
        private final int b;

        @SerializedName("config_items")
        @Nullable
        private final List<c> c;

        @SerializedName("pre_create_service_device_level")
        private final int d;

        @SerializedName("device_default_process_config")
        @Nullable
        private final Map<String, d> e;

        @SerializedName("game_process_pool_config")
        @Nullable
        private final e f;

        @SerializedName("release_process_delay")
        private final int g;

        @SerializedName("enable_cocos_process_514")
        @Nullable
        private final Boolean h;

        @SerializedName("default_cocos_process")
        @Nullable
        private final Integer i;

        @Nullable
        public final Integer a() {
            return this.i;
        }

        public final int b() {
            return this.b;
        }

        @Nullable
        public final Map<String, d> c() {
            return this.e;
        }

        public final int d() {
            return this.a;
        }

        @Nullable
        public final e e() {
            return this.f;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L18;
            return false;
        L18:
            if (this.d == r6.d) goto L21;
            return false;
        L21:
            if (Intrinsics.c(this.e, r6.e) == true) goto L24;
            return false;
        L24:
            if (Intrinsics.c(this.f, r6.f) == true) goto L27;
            return false;
        L27:
            if (this.g == r6.g) goto L30;
            return false;
        L30:
            if (Intrinsics.c(this.h, r6.h) == true) goto L33;
            return false;
        L33:
            if (Intrinsics.c(this.i, r6.i) == true) goto L35;
            return false;
        L35:
            return true;
        }

        @Nullable
        public final List<c> f() {
            return this.c;
        }

        public final int g() {
            return this.d;
        }

        public final int h() {
            return this.g;
        }

        public int hashCode() {
            int r0 = ((this.a * 31) + this.b) * 31;
            List<c> r1 = this.c;
            int r2 = 0;
            if (r1 != null) goto L5;
            int r3 = 0;
        L6:
            int r4 = (((r0 + r3) * 31) + this.d) * 31;
            Map<String, d> r5 = this.e;
            if (r5 != null) goto L9;
            int r6 = 0;
        L10:
            int r7 = (r4 + r6) * 31;
            e r8 = this.f;
            if (r8 != null) goto L13;
            int r9 = 0;
        L14:
            int r10 = (((r7 + r9) * 31) + this.g) * 31;
            Boolean r11 = this.h;
            if (r11 != null) goto L17;
            int r12 = 0;
        L18:
            int r13 = (r10 + r12) * 31;
            Integer r14 = this.i;
            if (r14 == null) goto L23;
            r2 = r14.hashCode();
        L23:
            return r13 + r2;
        L17:
            r12 = r11.hashCode();
            goto L18
        L13:
            r9 = r8.hashCode();
            goto L14
        L9:
            r6 = r5.hashCode();
            goto L10
        L5:
            r3 = r1.hashCode();
            goto L6
        }

        @Nullable
        public final Boolean i() {
            return this.h;
        }

        @NotNull
        public String toString() {
            return "GameProcessConfig(deviceLevel=" + this.a + ", defaultUnityProcess=" + this.b + ", items=" + this.c + ", preCreateDeviceLevel=" + this.d + ", deviceDefaultProcessConfig=" + this.e + ", gameProcessPoolConfig=" + this.f + ", releaseProcessDelay=" + this.g + ", isEnableYYRTProcess=" + this.h + ", defaultCocosProcess=" + this.i + ')';
        }
    }

    public static final class c {

        @SerializedName("game_id")
        @NotNull
        private final String a;

        @SerializedName("use_main_process")
        private final boolean b;

        /* JADX WARN: Multi-variable type inference failed */
        public c() {
            this(null, false, 3, 0 == true ? 1 : 0);
        }

        public c(@NotNull String r2, boolean r3) {
            Intrinsics.checkNotNullParameter(r2, "gameId");
            this.a = r2;
            this.b = r3;
        }

        public /* synthetic */ c(String r1, boolean r2, int r3, DefaultConstructorMarker r4) {
            if ((r3 & 1) == 0) goto L6;
            r1 = "";
        L6:
            if ((r3 & 2) == 0) goto L8;
            r2 = true;
        L8:
            this(r1, r2);
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        public final boolean b() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof c) == true) goto L8;
            return false;
        L8:
            c r6 = (c) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L14;
            return false;
        L14:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        /* JADX WARN: Type inference failed for: r1v3 */
        public int hashCode() {
            int r0 = this.a.hashCode() * 31;
            boolean r1 = this.b;
            ?? r2 = r1;
            if (r1 == false) goto L6;
            r2 = 1;
        L6:
            return r0 + r2;
        }

        @NotNull
        public String toString() {
            return "GameProcessConfigItem(gameId=" + this.a + ", useMainProcess=" + this.b + ')';
        }
    }

    public static final class d {

        @SerializedName("default_process")
        private final int a;

        @SerializedName("default_cocos_process")
        private final int b;

        @SerializedName("config_items")
        @Nullable
        private final List<c> c;

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.a;
        }

        @Nullable
        public final List<c> c() {
            return this.c;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof d) == true) goto L8;
            return false;
        L8:
            d r6 = (d) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            int r0 = ((this.a * 31) + this.b) * 31;
            List<c> r1 = this.c;
            if (r1 != null) goto L5;
            int r2 = 0;
        L7:
            return r0 + r2;
        L5:
            r2 = r1.hashCode();
            goto L7
        }

        @NotNull
        public String toString() {
            return "GameProcessDeviceConfigItem(defaultUnityProcess=" + this.a + ", defaultCocosProcess=" + this.b + ", items=" + this.c + ')';
        }
    }

    public static final class e {

        @SerializedName("recycler_game_ids")
        @Nullable
        private final List<String> a;

        @SerializedName("need_start_new_process_ids")
        @Nullable
        private final List<String> b;

        @SerializedName("not_recycle_exception_items")
        @Nullable
        private final List<Object> c;

        @SerializedName("max_use_time")
        private final int d;

        public e() {
            this(null, null, null, 0, 15, null);
        }

        public e(@Nullable List<String> r1, @Nullable List<String> r2, @Nullable List<Object> r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public /* synthetic */ e(List r2, List r3, List r4, int r5, int r6, DefaultConstructorMarker r7) {
            if ((r6 & 1) == 0) goto L6;
            r2 = null;
        L6:
            if ((r6 & 2) == 0) goto L9;
            r3 = null;
        L9:
            if ((r6 & 4) == 0) goto L12;
            r4 = null;
        L12:
            if ((r6 & 8) == 0) goto L14;
            r5 = Integer.MAX_VALUE;
        L14:
            this(r2, r3, r4, r5);
        }

        public final int a() {
            return this.d;
        }

        @Nullable
        public final List<String> b() {
            return this.a;
        }

        @Nullable
        public final List<String> c() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof e) == true) goto L8;
            return false;
        L8:
            e r6 = (e) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L18;
            return false;
        L18:
            if (this.d == r6.d) goto L20;
            return false;
        L20:
            return true;
        }

        public int hashCode() {
            List<String> r0 = this.a;
            int r1 = 0;
            if (r0 != null) goto L5;
            int r2 = 0;
        L6:
            int r3 = r2 * 31;
            List<String> r4 = this.b;
            if (r4 != null) goto L9;
            int r5 = 0;
        L10:
            int r6 = (r3 + r5) * 31;
            List<Object> r7 = this.c;
            if (r7 == null) goto L15;
            r1 = r7.hashCode();
        L15:
            return ((r6 + r1) * 31) + this.d;
        L9:
            r5 = r4.hashCode();
            goto L10
        L5:
            r2 = r0.hashCode();
            goto L6
        }

        @NotNull
        public String toString() {
            return "GameProcessPoolConfig(needRecycleGameServiceIds=" + this.a + ", needStartProcessIds=" + this.b + ", items=" + this.c + ", maxUseTime=" + this.d + ')';
        }
    }

    static {
        b = new a(null);
    }

    public q4() {
    }

    @Nullable
    public final b a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GAME_PROCESS_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        this.a = (b) com.yy.base.utils.json.a.j(r2, b.class);
    }
}
