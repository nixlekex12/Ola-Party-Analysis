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
public final class b0 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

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
            return new b(kotlin.collections.r.m(), 2, 3);
        }
    }

    public static final class b {

        @SerializedName("games")
        @NotNull
        private List<String> a;

        @SerializedName("winThreshold")
        private int b;

        @SerializedName("countLimit")
        private int c;

        public b() {
            this(null, 0, 0, 7, null);
        }

        public b(@NotNull List<String> r2, int r3, int r4) {
            Intrinsics.checkNotNullParameter(r2, "games");
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        public /* synthetic */ b(List r2, int r3, int r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 1) == 0) goto L6;
            r2 = new ArrayList();
        L6:
            if ((r5 & 2) == 0) goto L9;
            r3 = 0;
        L9:
            if ((r5 & 4) == 0) goto L11;
            r4 = 0;
        L11:
            this(r2, r3, r4);
        }

        public final int a() {
            return this.c;
        }

        @NotNull
        public final List<String> b() {
            return this.a;
        }

        public final int c() {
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
            return "ConfigData(games=" + this.a + ", winThreshold=" + this.b + ", countLimit=" + this.c + ')';
        }
    }

    static {
        b = new a(null);
    }

    public b0() {
        this.a = b.a();
    }

    @NotNull
    public final b a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.ASSIST_GAME_JOIN_INVITE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == false) goto L18;
        com.yy.base.logger.m.l("AssistGameJoinInviteConfig", "parseConfig configs null", new Object[0]);
        return;
    L18:
        Object r6 = com.yy.base.utils.json.a.j(r5, b.class);     // Catch: Exception -> L15
        Intrinsics.checkNotNullExpressionValue(r6, "parseJsonObject(configs, ConfigData::class.java)");     // Catch: Exception -> L15
        this.a = (b) r6;     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("AssistGameJoinInviteConfig", "parseConfig error, " + e, new Object[0]);
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r1 = false;
        goto L10
    }
}
