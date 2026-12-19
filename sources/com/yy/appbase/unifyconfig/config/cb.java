package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class cb extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private a a;

    public static final class a {

        @SerializedName(CrashHianalyticsData.TIME)
        private long a;

        @SerializedName("master_time")
        private long b;

        @SerializedName("audience_limit_per_day")
        private int c;

        @SerializedName("master_limit_per_day")
        private int d;

        public a() {
            this.a = 60;
            this.b = 60;
            this.c = 3;
            this.d = 3;
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.d;
        }

        public final long c() {
            return this.b;
        }

        public final long d() {
            return this.a;
        }
    }

    public cb() {
    }

    @Nullable
    public final a a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.SHARE_GUIDE_TIME;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (CommonExtensionsKt.k(r4) == false) goto L11;
        this.a = (a) com.yy.base.utils.json.a.j(r4, a.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.c("ShareGuideTimeConfig", "parseConfig error", e, new Object[0]);
        return;
    }
}
