package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a6 extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private b a;

    public static final class a {

        @SerializedName("lang")
        @NotNull
        private String a;

        @SerializedName("source")
        @Nullable
        private List<String> b;

        public a() {
            this.a = "es";
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        @Nullable
        public final List<String> b() {
            return this.b;
        }
    }

    public static final class b {

        @SerializedName("list")
        @Nullable
        private List<a> a;

        public b() {
        }

        @Nullable
        public final List<a> a() {
            return this.a;
        }
    }

    public a6() {
    }

    @Nullable
    public final b a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.IM_INVITE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        this.a = (b) com.yy.base.utils.json.a.j(r2, b.class);
    }
}
