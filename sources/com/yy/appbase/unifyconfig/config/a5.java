package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a5 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private Map<String, a8> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.google.gson.reflect.a<Map<String, ? extends a8>> {
        b() {
        }
    }

    static {
        b = new a(null);
    }

    public a5() {
        this.a = new LinkedHashMap();
    }

    @NotNull
    public final Map<String, a8> a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GLOBAL_NATION_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        Map<? extends String, ? extends a8> r4 = (Map) com.yy.base.utils.json.a.k(r3, new b().getType());     // Catch: Exception -> L6
        if (r4 == null) goto L11;
        this.a.putAll(r4);     // Catch: Exception -> L6
        return;
    L11:
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.d("GlobalNationFlagConfig", "parse config error, " + e.getMessage(), new Object[0]);
    }
}
