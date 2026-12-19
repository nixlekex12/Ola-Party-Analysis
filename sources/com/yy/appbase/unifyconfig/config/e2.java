package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class e2 extends com.yy.appbase.unifyconfig.config.a {
    private a a;

    @NotNull
    private final String b;

    public static final class a {

        @SerializedName("high_active")
        @NotNull
        private final String a;

        @SerializedName("mid_active")
        @NotNull
        private final String b;

        @SerializedName("low_active")
        @NotNull
        private final String c;

        public a() {
            this(null, null, null, 7, null);
        }

        public a(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
            Intrinsics.checkNotNullParameter(r2, "highActive");
            Intrinsics.checkNotNullParameter(r3, "midActive");
            Intrinsics.checkNotNullParameter(r4, "lowActive");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public /* synthetic */ a(String r1, String r2, String r3, int r4, DefaultConstructorMarker r5) {
            if ((r4 & 1) == 0) goto L6;
            r1 = "#ffb202";
        L6:
            if ((r4 & 2) == 0) goto L9;
            r2 = "#ba5dd7";
        L9:
            if ((r4 & 4) == 0) goto L11;
            r3 = "#18c893";
        L11:
            this(r1, r2, r3);
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.c;
        }

        @NotNull
        public final String c() {
            return this.b;
        }

        public boolean equals(@Nullable Object r5) {
            if (this != r5) goto L6;
            return true;
        L6:
            if ((r5 instanceof a) == true) goto L8;
            return false;
        L8:
            a r6 = (a) r5;
            if (Intrinsics.c(this.a, r6.a) == true) goto L12;
            return false;
        L12:
            if (Intrinsics.c(this.b, r6.b) == true) goto L15;
            return false;
        L15:
            if (Intrinsics.c(this.c, r6.c) == true) goto L17;
            return false;
        L17:
            return true;
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChannelTitleBgData(highActive=" + this.a + ", midActive=" + this.b + ", lowActive=" + this.c + ')';
        }
    }

    public e2() {
        this.b = "ChannelTitleBgConfig";
    }

    @Nullable
    public final a a() {
        a r0 = this.a;
        if (r0 == null) goto L7;
        if (r0 != null) goto L8;
        Intrinsics.x("channelTitleBg");
        goto L7
    L8:
        return r0;
    L7:
        return null;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_TITLE_BG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        Object r6 = com.yy.base.utils.json.a.j(r5, a.class);     // Catch: Exception -> L8
        Intrinsics.checkNotNullExpressionValue(r6, "parseJsonObject(configs,…lTitleBgData::class.java)");     // Catch: Exception -> L8
        a r7 = (a) r6;     // Catch: Exception -> L8
        this.a = r7;     // Catch: Exception -> L8
        String r1 = this.b;     // Catch: Exception -> L8
        Object[] r3 = new Object[1];     // Catch: Exception -> L8
        if (r7 != null) goto L6;
        Intrinsics.x("channelTitleBg");     // Catch: Exception -> L8
        r7 = null;
    L6:
        r3[0] = r7;     // Catch: Exception -> L8
        com.yy.base.logger.m.l(r1, "ChannelTitleBgConfig:%s", r3);     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.d(this.b, "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
