package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class y9 extends com.yy.appbase.unifyconfig.config.a {

    @Nullable
    private a a;

    public static final class a {

        @SerializedName("entryCountry")
        @Nullable
        private List<String> a;

        public a() {
        }

        @Nullable
        public final List<String> a() {
            return this.a;
        }
    }

    public y9() {
    }

    public final synchronized boolean a(@NotNull String r6) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r6, "countryCode");     // Catch: Throwable -> L20
        com.yy.base.logger.m.l("RechargeTipsConfig", "isClose countryCode: %s", new Object[]{r6});     // Catch: Throwable -> L20
        if (com.yy.base.utils.r.e(r6) == false) goto L7;
        monitor-exit(this);
        return false;
    L7:
        a r0 = this.a;     // Catch: Throwable -> L20
        if (r0 == null) goto L18;
        List<String> r1 = r0.a();     // Catch: Throwable -> L20
        if (r1 == null) goto L18;
        Iterator<T> r2 = r1.iterator();     // Catch: Throwable -> L20
    L13:
        if (r2.hasNext() == false) goto L18;
        if (com.yy.base.utils.p1.n(r6, (String) r2.next()) == false) goto L13;
        monitor-exit(this);
        return true;
    L18:
        monitor-exit(this);
        return false;
    L20:
        th = move-exception;
        throw th;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.RECHARGE_TIPS_SWITCH;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        this.a = (a) com.yy.base.utils.json.a.j(r2, a.class);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        return true;
    }
}
