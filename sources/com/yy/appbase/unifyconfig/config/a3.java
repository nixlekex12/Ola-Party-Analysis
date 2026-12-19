package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class a3 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    private final String a;

    @Nullable
    private a b;

    private static final class a {

        @SerializedName("list")
        @Nullable
        private List<b> a;

        public a() {
        }

        @Nullable
        public final List<b> a() {
            return this.a;
        }
    }

    public static final class b {

        @SerializedName("code")
        @NotNull
        private String a;

        @SerializedName("deeplink")
        @NotNull
        private String b;

        @SerializedName(UserInfoKS.kvo_scene)
        @NotNull
        private String c;

        public b() {
            this.a = "";
            this.b = "";
            this.c = "";
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.b;
        }

        @NotNull
        public final String c() {
            return this.c;
        }
    }

    public a3() {
        this.a = "DeeplinkConfig";
    }

    @Nullable
    public final b a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, "code");
        a r0 = this.b;
        if (r0 == null) goto L12;
        List<b> r1 = r0.a();
        if (r1 == null) goto L17;
        Iterator<T> r2 = r1.iterator();
    L8:
        if (r2.hasNext() == false) goto L18;
        b r3 = (b) r2.next();
        if (Intrinsics.c(r3.a(), r4) == false) goto L8;
        return r3;
    L18:
        return null;
    L17:
        return null;
    L12:
        return null;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CAMPAIGN_DP;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (com.yy.base.utils.p1.G(r4) == false) goto L11;
        this.b = (a) com.yy.base.utils.json.a.j(r4, a.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.c(this.a, "parse config error: %s", e, new Object[0]);
        return;
    }
}
