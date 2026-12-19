package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final b b = null;

    @NotNull
    private a a;

    public static final class a {

        @SerializedName("follow_guide_delay_time")
        private int a;

        @SerializedName("show_dialog")
        private boolean b;

        @SerializedName("one_stay_time")
        private int c;

        @SerializedName("one_auto_show_invite")
        private boolean d;

        @SerializedName("multi_stay_time")
        private int e;

        @SerializedName("multi_auto_show_invite")
        private boolean f;

        public a() {
            this.a = 240;
            this.c = 5;
            this.e = 20;
        }

        public final int a() {
            return this.a;
        }

        public final boolean b() {
            return this.f;
        }

        public final int c() {
            return this.e;
        }

        public final boolean d() {
            return this.d;
        }

        public final int e() {
            return this.c;
        }

        public final boolean f() {
            return this.b;
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new b(null);
    }

    public m() {
        this.a = new a();
    }

    @NotNull
    public final a a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.AMONG_US_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L17;
        Object r3 = com.yy.base.utils.json.a.j(r5, a.class);     // Catch: Exception -> L12
        Intrinsics.checkNotNullExpressionValue(r3, "parseJsonObject(configs, AmongUsData::class.java)");     // Catch: Exception -> L12
        this.a = (a) r3;     // Catch: Exception -> L12
        com.yy.base.logger.m.l("AmongUsConfig", "config = " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("AmongUsConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r2 = false;
        goto L9
    }
}
