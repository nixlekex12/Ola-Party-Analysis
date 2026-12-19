package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class p8 extends com.yy.appbase.unifyconfig.config.a {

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

        private final b a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PK_RECOMMEND_CONFIG);
            if ((r0 instanceof p8) == false) goto L5;
            p8 r1 = (p8) r0;
        L6:
            if (r1 != null) goto L8;
            return null;
        L8:
            return r1.a();
        L5:
            r1 = null;
            goto L6
        }

        public final int b() {
            b r0 = a();
            if (r0 != null) goto L7;
            return 50;
        L7:
            return r0.a();
        }

        public final int c() {
            b r0 = a();
            if (r0 != null) goto L7;
            return 10;
        L7:
            return r0.b();
        }
    }

    public static final class b {

        @SerializedName("follow_num")
        private int a;

        @SerializedName("max_times")
        private int b;

        @SerializedName("pk_max_times")
        private int c;

        public b() {
            this.a = 50;
            this.b = 2;
            this.c = 10;
        }

        public final int a() {
            return this.a;
        }

        public final int b() {
            return this.c;
        }
    }

    static {
        b = new a(null);
    }

    public p8() {
    }

    @Nullable
    public final b a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.PK_RECOMMEND_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L17;
        this.a = (b) com.yy.base.utils.json.a.j(r4, b.class);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("FollowRecommendConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r4) == true) goto L8;
        r1 = false;
        goto L9
    }
}
