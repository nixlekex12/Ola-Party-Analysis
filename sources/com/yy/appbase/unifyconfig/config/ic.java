package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ic extends com.yy.appbase.unifyconfig.config.a {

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

        @Nullable
        public final b a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_TOOLS_CONFIG);
            if ((r0 instanceof ic) == true) goto L5;
            return null;
        L5:
            return ((ic) r0).a();
        }
    }

    public static final class b {

        @SerializedName("teamUpCard")
        @Nullable
        private c a;

        @SerializedName("teamUpPic")
        @Nullable
        private c b;

        @SerializedName("teamUpCode")
        @Nullable
        private c c;

        @SerializedName("teamUpFeedback")
        @Nullable
        private c d;

        public b() {
        }

        @Nullable
        public final c a() {
            return this.a;
        }

        @Nullable
        public final c b() {
            return this.c;
        }

        @Nullable
        public final c c() {
            return this.d;
        }

        @Nullable
        public final c d() {
            return this.b;
        }
    }

    public static final class c {

        @SerializedName("show")
        private boolean a;

        @SerializedName("supportGids")
        @Nullable
        private List<String> b;

        @SerializedName("position")
        private int c;

        public final int a() {
            return this.c;
        }

        public final boolean b() {
            return this.a;
        }

        @Nullable
        public final List<String> c() {
            return this.b;
        }
    }

    static {
        b = new a(null);
    }

    public ic() {
    }

    @Nullable
    public final b a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.TEAM_UP_TOOLS_CONFIG;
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
        com.yy.base.logger.m.d("TeamUpToolsConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r4) == true) goto L8;
        r1 = false;
        goto L9
    }
}
