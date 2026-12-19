package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class i8 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private j8 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public i8() {
    }

    @Nullable
    public final j8 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.NO_POST_BTN_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r6) {
        j8 r7 = (j8) com.yy.base.utils.json.a.j(r6, j8.class);     // Catch: Exception -> L12
        if (r7 == null) goto L18;
        j8 r0 = new j8();     // Catch: Exception -> L12
        r0.d(r7.a());     // Catch: Exception -> L12
        LinkedHashMap r1 = new LinkedHashMap();     // Catch: Exception -> L12
        Map<String, String> r8 = r7.c();     // Catch: Exception -> L12
        if (r8 == null) goto L10;
        Iterator<Map.Entry<String, String>> r9 = r8.entrySet().iterator();     // Catch: Exception -> L12
    L8:
        if (r9.hasNext() == false) goto L10;
        Map.Entry<String, String> r2 = r9.next();     // Catch: Exception -> L12
        String r3 = r2.getKey();     // Catch: Exception -> L12
        String r4 = r2.getValue();     // Catch: Exception -> L12
        String r5 = r3.toLowerCase(Locale.ROOT);     // Catch: Exception -> L12
        Intrinsics.checkNotNullExpressionValue(r5, "this as java.lang.String).toLowerCase(Locale.ROOT)");     // Catch: Exception -> L12
        r1.put(r5, r4);     // Catch: Exception -> L12
    L10:
        r0.e(r1);     // Catch: Exception -> L12
        this.a = r0;     // Catch: Exception -> L12
        return;
    L18:
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("NoPostBtnConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
    }
}
