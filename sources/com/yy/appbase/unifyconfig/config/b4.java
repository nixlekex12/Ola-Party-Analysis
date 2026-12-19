package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b4 extends com.yy.appbase.unifyconfig.config.a {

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

        private final b b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.FOLLOW_RECOMMEND_CONFIG);
            if ((r0 instanceof b4) == false) goto L5;
            b4 r1 = (b4) r0;
        L6:
            if (r1 != null) goto L8;
            return null;
        L8:
            return r1.a();
        L5:
            r1 = null;
            goto L6
        }

        public final long a() {
            b r0 = b();
            if (r0 == null) goto L5;
            long r1 = r0.a();
        L7:
            return com.yy.base.utils.s1.f.c(r1);
        L5:
            r1 = 120;
            goto L7
        }

        public final int c() {
            b r0 = b();
            if (r0 != null) goto L7;
            return 50;
        L7:
            return r0.b();
        }

        public final int d() {
            b r0 = b();
            if (r0 != null) goto L7;
            return 2;
        L7:
            return r0.c();
        }
    }

    public static final class b {

        @SerializedName("at_least_time")
        private long a;

        @SerializedName("follow_num")
        private int b;

        @SerializedName("max_times")
        private int c;

        public b() {
            this.a = 120;
            this.b = 50;
            this.c = 2;
        }

        public final long a() {
            return this.a;
        }

        public final int b() {
            return this.b;
        }

        public final int c() {
            return this.c;
        }
    }

    static {
        b = new a(null);
    }

    public b4() {
    }

    @Nullable
    public final b a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.FOLLOW_RECOMMEND_CONFIG;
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
