package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a4 extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private a a;

    public static final class a {

        @SerializedName("not_enter_channel_interl_limt")
        private long a;

        @SerializedName("stay_home_duration_limit")
        private long b;

        @SerializedName("notify_time_in_a_day_limit")
        private int c;

        public a() {
            this.a = Long.MAX_VALUE;
            this.b = Long.MAX_VALUE;
        }

        public final long a() {
            return this.a;
        }

        public final int b() {
            return this.c;
        }

        @NotNull
        public String toString() {
            return "FollowMostActiveLiveNotifyData(notEnterChannelInternalLimit=" + this.a + ", stayHomeDurationLimit=" + this.b + ", notifyTimeInDayLimit=" + this.c + ')';
        }
    }

    public a4() {
    }

    @Nullable
    public final a a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.USER_REMAIN_ACTIVE_NOTIFY;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (CommonExtensionsKt.k(r4) == false) goto L11;
        this.a = (a) com.yy.base.utils.json.a.j(r4, a.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.c("FollowMostActiveLiveNotifyData", "parseConfig error", e, new Object[0]);
        return;
    }
}
