package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class e extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    private static final a a = null;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public e() {
    }

    private final void a(JSONObject r2, String r3, String r4) {
        if (r2.has(r3) == false) goto L6;
        com.yy.base.utils.d1.y(r4, r2.getString(r3));
        return;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.AB_TEST_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
    L7:
        th = move-exception;
        com.yy.base.logger.m.c("AbTestConfig", "parseConfig error", th, new Object[0]);
        return;
    L3:
        if (com.yy.base.utils.p1.E(r4) == false) goto L5;
        return;
    L5:
        Intrinsics.e(r4);     // Catch: Throwable -> L7
        a(new JSONObject(r4), "host", "ab_test_host");     // Catch: Throwable -> L7
    }
}
