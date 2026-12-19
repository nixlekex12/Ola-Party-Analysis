package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.SystemUtils;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class v5 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private static final BssCode c = null;

    @Nullable
    private HostReplaceConfigData a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final Pair<String, String> a(@NotNull String r10) {
            Intrinsics.checkNotNullParameter(r10, "oldHost");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(v5.a());
            if ((r0 instanceof v5) == false) goto L32;
            v5 r1 = (v5) r0;
            if (v5.b(r1) == null) goto L32;
            HostReplaceConfigData r2 = v5.b(r1);
            Intrinsics.e(r2);
            HashMap<String, HashMap<String, String>> r3 = r2.getWebReplaceConfig();
            if (r3 != null) goto L10;
            return null;
        L10:
            monitor-enter(r3);
            String r4 = SystemUtils.e();     // Catch: Throwable -> L29
            Iterator<String> r5 = r3.keySet().iterator();     // Catch: Throwable -> L29
        L13:
            if (r5.hasNext() == false) goto L26;
            String r6 = r5.next();     // Catch: Throwable -> L29
            if (com.yy.base.utils.p1.n(r6, r4) == false) goto L13;
            HashMap<String, String> r7 = r3.get(r6);     // Catch: Throwable -> L29
            if (r7 == null) goto L13;
            Iterator<String> r8 = r7.keySet().iterator();     // Catch: Throwable -> L29
        L20:
            if (r8.hasNext() == false) goto L13;
            String r9 = r8.next();     // Catch: Throwable -> L29
            Intrinsics.checkNotNullExpressionValue(r9, "key");     // Catch: Throwable -> L29
            if (kotlin.text.h.y(r10, r9, false, 2, null) == false) goto L20;
            String r11 = r7.get(r9);     // Catch: Throwable -> L29
            Intrinsics.e(r11);     // Catch: Throwable -> L29
            Pair<String, String> r12 = new Pair(r9, r11);     // Catch: Throwable -> L29
            monitor-exit(r3);
            return r12;
        L26:
            Unit r13 = Unit.a;     // Catch: Throwable -> L29
            monitor-exit(r3);
            return null;
        L29:
            th = move-exception;
            throw th;
        L32:
            return null;
        }
    }

    static {
        b = new a(null);
        c = BssCode.HOST_REPLACE_CONFIG;
    }

    public v5() {
    }

    public static final /* synthetic */ BssCode a() {
        return c;
    }

    public static final /* synthetic */ HostReplaceConfigData b(v5 r0) {
        return r0.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return c;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 == null) goto L12;
        HostReplaceConfigData r0 = (HostReplaceConfigData) com.yy.base.utils.json.a.j(r4, HostReplaceConfigData.class);     // Catch: Exception -> L7
        if (r0 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue(r0, "parseJsonObject(it, Host…ceConfigData::class.java)");     // Catch: Exception -> L7
        this.a = r0;     // Catch: Exception -> L7
        Unit r5 = Unit.a;     // Catch: Exception -> L7
        return;
    L13:
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.d("HostReplaceConfig", "parseConfig: " + r4 + ", error: " + e, new Object[0]);
        Unit r6 = Unit.a;
        return;
    }
}
