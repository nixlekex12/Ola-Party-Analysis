package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class mc extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private a a;

    public static final class a {

        @SerializedName("switch")
        private boolean a;

        @SerializedName("delay_time")
        private long b;

        @SerializedName("limit_per_day")
        private int c;

        public a() {
            this.b = 2;
            this.c = 6;
        }

        public final long a() {
            return this.b;
        }

        public final int b() {
            return this.c;
        }

        public final boolean c() {
            return this.a;
        }
    }

    public mc() {
    }

    @Nullable
    public final a a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.PUBLICSCREEN_TRANSLATE_GUIDE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (CommonExtensionsKt.k(r4) == true) goto L14;
        return;
    L14:
        a r5 = (a) com.yy.base.utils.json.a.j(r4, a.class);     // Catch: Exception -> L11
        this.a = r5;     // Catch: Exception -> L11
        if (r5 == null) goto L8;
        boolean r6 = r5.c();     // Catch: Exception -> L11
    L9:
        com.yy.base.utils.d1.u("key_translate_switch", r6);     // Catch: Exception -> L11
        return;
    L8:
        r6 = false;
    L11:
        e = move-exception;
        com.yy.base.logger.m.c("TranslateGuideConfig", "parseConfig error", e, new Object[0]);
    }
}
