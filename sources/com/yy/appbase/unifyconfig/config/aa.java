package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class aa extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private a a;

    public static final class a {

        @SerializedName("fans_count")
        private int a;

        @SerializedName("not_party_day")
        private long b;

        @SerializedName("day_reminder_count")
        private int c;

        @SerializedName("reminder_total")
        private int d;

        @SerializedName("is_reminder")
        private boolean e;

        public a() {
            this.b = 1;
            this.c = 1;
            this.d = 3;
            this.e = true;
        }

        public final int a() {
            return this.c;
        }

        public final int b() {
            return this.a;
        }

        public final long c() {
            return this.b;
        }

        public final int d() {
            return this.d;
        }

        public final boolean e() {
            return this.e;
        }
    }

    public aa() {
    }

    @Nullable
    public final a a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.REMINDER_GUIDE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L17;
        this.a = (a) com.yy.base.utils.json.a.j(r5, a.class);     // Catch: Exception -> L12
        com.yy.base.logger.m.l("ReminderPartyGuideConfig", "ReminderPartyGuideConfig " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("ReminderPartyGuideConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r2 = false;
        goto L9
    }
}
