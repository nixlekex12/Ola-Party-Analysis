package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class t6 extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private a a;

    public static final class a {

        @SerializedName("switch")
        private boolean a;

        @SerializedName("list")
        @NotNull
        private List<b> b;

        public a() {
            List<b> r0 = Collections.emptyList();
            Intrinsics.checkNotNullExpressionValue(r0, "emptyList()");
            this.b = r0;
        }

        @NotNull
        public final List<b> a() {
            return this.b;
        }

        public final boolean b() {
            return this.a;
        }

        @NotNull
        public String toString() {
            return "GiftData(switch=" + this.a + ", list=" + this.b + ')';
        }
    }

    public static final class b {

        @SerializedName("props_id")
        private int a;

        @SerializedName("desc")
        @NotNull
        private String b;

        public b() {
            this.b = "";
        }

        public final int a() {
            return this.a;
        }

        @NotNull
        public String toString() {
            return "GiftItem(propsId=" + this.a + ", desc='" + this.b + "')";
        }
    }

    public t6() {
    }

    @Nullable
    public final a a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.KTV_GIFT_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (CommonExtensionsKt.k(r4) == false) goto L11;
        this.a = (a) com.yy.base.utils.json.a.l(r4, a.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.c("KtvGiftConfig", "parseConfig error", e, new Object[0]);
        return;
    }
}
