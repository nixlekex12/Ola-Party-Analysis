package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e1 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final b c = null;

    @NotNull
    private b a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final b a() {
            return e1.a();
        }
    }

    public static final class b {

        @SerializedName("ktvConfig")
        @NotNull
        private d a;

        @SerializedName("pickMeConfig")
        @NotNull
        private f b;

        @SerializedName("micUpConfig")
        @NotNull
        private e c;

        @SerializedName("gameConfig")
        @NotNull
        private c d;

        public b() {
            this(null, null, null, null, 15, null);
        }

        public b(@NotNull d r2, @NotNull f r3, @NotNull e r4, @NotNull c r5) {
            Intrinsics.checkNotNullParameter(r2, "ktvConfig");
            Intrinsics.checkNotNullParameter(r3, "pickMeConfig");
            Intrinsics.checkNotNullParameter(r4, "micUpConfig");
            Intrinsics.checkNotNullParameter(r5, "gameConfig");
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        public /* synthetic */ b(d r2, f r3, e r4, c r5, int r6, DefaultConstructorMarker r7) {
            if ((r6 & 1) == 0) goto L6;
            r2 = new d(true, 60, 1, 1);
        L6:
            if ((r6 & 2) == 0) goto L9;
            r3 = new f(true, 1, 1);
        L9:
            if ((r6 & 4) == 0) goto L12;
            r4 = new e(true, 1, 1);
        L12:
            if ((r6 & 8) == 0) goto L14;
            r5 = new c(kotlin.collections.r.m(), 1, 1);
        L14:
            this(r2, r3, r4, r5);
        }

        @NotNull
        public final c a() {
            return this.d;
        }

        @NotNull
        public final d b() {
            return this.a;
        }

        @NotNull
        public final e c() {
            return this.c;
        }

        @NotNull
        public final f d() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof b) == true) goto L8;
            return false;
        L8:
            b r6 = (b) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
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
            return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        @NotNull
        public String toString() {
            return "ConfigData(ktvConfig=" + this.a + ", pickMeConfig=" + this.b + ", micUpConfig=" + this.c + ", gameConfig=" + this.d + ')';
        }
    }

    public static final class c {

        @SerializedName("games")
        @NotNull
        private List<String> a;

        @SerializedName("countLimit")
        private int b;

        @SerializedName("followLess")
        private int c;

        public c() {
            this(null, 0, 0, 7, null);
        }

        public c(@NotNull List<String> r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "games");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public /* synthetic */ c(List r2, int r3, int r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 1) == 0) goto L6;
            r2 = new ArrayList();
        L6:
            if ((r5 & 2) == 0) goto L9;
            r3 = 1;
        L9:
            if ((r5 & 4) == 0) goto L11;
            r4 = 1;
        L11:
            this(r2, r3, r4);
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.c;
        }

        @NotNull
        public final List<String> c() {
            return this.a;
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
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
        }

        @NotNull
        public String toString() {
            return "GameConfig(games=" + this.a + ", countLimit=" + this.b + ", followLess=" + this.c + ')';
        }
    }

    public static final class d {

        @SerializedName("showGuide")
        private boolean a;

        @SerializedName("stayTime")
        private int b;

        @SerializedName("countLimit")
        private int c;

        @SerializedName("followLess")
        private int d;

        public d() {
            this(false, 0, 0, 0, 15, null);
        }

        public d(boolean r1, int r2, int r3, int r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        public /* synthetic */ d(boolean r2, int r3, int r4, int r5, int r6, DefaultConstructorMarker r7) {
            if ((r6 & 1) == 0) goto L6;
            r2 = true;
        L6:
            if ((r6 & 2) == 0) goto L9;
            r3 = 60;
        L9:
            if ((r6 & 4) == 0) goto L12;
            r4 = 1;
        L12:
            if ((r6 & 8) == 0) goto L14;
            r5 = 1;
        L14:
            this(r2, r3, r4, r5);
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.d;
        }

        public final boolean c() {
            return this.a;
        }

        public final int d() {
            return this.b;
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
            if (this.c == r6.c) goto L18;
            return false;
        L18:
            if (this.d == r6.d) goto L20;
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
            return (((((r1 * 31) + this.b) * 31) + this.c) * 31) + this.d;
        }

        @NotNull
        public String toString() {
            return "KTVConfig(showGuide=" + this.a + ", stayTime=" + this.b + ", countLimit=" + this.c + ", followLess=" + this.d + ')';
        }
    }

    public static final class e {

        @SerializedName("showGuide")
        private boolean a;

        @SerializedName("countLimit")
        private int b;

        @SerializedName("followLess")
        private int c;

        public e() {
            this(false, 0, 0, 7, null);
        }

        public e(boolean r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public /* synthetic */ e(boolean r2, int r3, int r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 1) == 0) goto L6;
            r2 = true;
        L6:
            if ((r5 & 2) == 0) goto L9;
            r3 = 1;
        L9:
            if ((r5 & 4) == 0) goto L11;
            r4 = 1;
        L11:
            this(r2, r3, r4);
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.c;
        }

        public final boolean c() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof e) == true) goto L8;
            return false;
        L8:
            e r6 = (e) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L17;
            return false;
        L17:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = r0;
            if (r0 == false) goto L6;
            r1 = 1;
        L6:
            return (((r1 * 31) + this.b) * 31) + this.c;
        }

        @NotNull
        public String toString() {
            return "MicUpConfig(showGuide=" + this.a + ", countLimit=" + this.b + ", followLess=" + this.c + ')';
        }
    }

    public static final class f {

        @SerializedName("showGuide")
        private boolean a;

        @SerializedName("countLimit")
        private int b;

        @SerializedName("followLess")
        private int c;

        public f() {
            this(false, 0, 0, 7, null);
        }

        public f(boolean r1, int r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        public /* synthetic */ f(boolean r2, int r3, int r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 1) == 0) goto L6;
            r2 = true;
        L6:
            if ((r5 & 2) == 0) goto L9;
            r3 = 1;
        L9:
            if ((r5 & 4) == 0) goto L11;
            r4 = 1;
        L11:
            this(r2, r3, r4);
        }

        public final int a() {
            return this.b;
        }

        public final int b() {
            return this.c;
        }

        public final boolean c() {
            return this.a;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof f) == true) goto L8;
            return false;
        L8:
            f r6 = (f) r5;
            if (this.a == r6.a) goto L12;
            return false;
        L12:
            if (this.b == r6.b) goto L15;
            return false;
        L15:
            if (this.c == r6.c) goto L17;
            return false;
        L17:
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        public int hashCode() {
            boolean r0 = this.a;
            ?? r1 = r0;
            if (r0 == false) goto L6;
            r1 = 1;
        L6:
            return (((r1 * 31) + this.b) * 31) + this.c;
        }

        @NotNull
        public String toString() {
            return "PickMeConfig(showGuide=" + this.a + ", countLimit=" + this.b + ", followLess=" + this.c + ')';
        }
    }

    static {
        b = new a(null);
        c = new b(new d(true, 60, 1, 1), new f(true, 1, 1), new e(true, 1, 1), new c(kotlin.collections.r.m(), 1, 1));
    }

    public e1() {
        this.a = c;
    }

    public static final /* synthetic */ b a() {
        return c;
    }

    @NotNull
    public final b b() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_FOLLOW_GUIDE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == false) goto L18;
        com.yy.base.logger.m.l("ChannelFollowGuideConfig", "parseConfig configs null", new Object[0]);
        return;
    L18:
        Object r6 = com.yy.base.utils.json.a.j(r5, b.class);     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r6, "parseJsonObject(configs, ConfigData::class.java)");     // Catch: Exception -> L15
        this.a = (b) r6;     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("ChannelFollowGuideConfig", "parseConfig error, " + e, new Object[0]);
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r1 = false;
        goto L10
    }
}
