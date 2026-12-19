package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.DontProguardClass;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@DontProguardClass
public final class HomeTownConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private static final List<String> DEFAULT_COUNTRY_CODES = null;

    @Nullable
    private HomeTownData data;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new a(null);
        DEFAULT_COUNTRY_CODES = kotlin.collections.r.p(new String[]{"sa", "eg", "ae", "kw", "iq", "jo", "in", "pk", "ye", "gb", "us"});
    }

    public HomeTownConfig() {
    }

    public static final /* synthetic */ List access$getDEFAULT_COUNTRY_CODES$cp() {
        return DEFAULT_COUNTRY_CODES;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.HOME_TOWN_CONFIG;
    }

    @NotNull
    public final List<String> getCountryCodes() {
        HomeTownData r0 = this.data;
        if (r0 == null) goto L5;
        List<String> r1 = r0.getAppEntryCountry();
    L7:
        if (com.yy.base.utils.r.f(r1) == true) goto L11;
        Intrinsics.e(r1);
        return r1;
    L11:
        return DEFAULT_COUNTRY_CODES;
    L5:
        r1 = null;
        goto L7
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l(com.yy.appbase.extensions.b.a(this), "configs:" + r5, new Object[0]);
        if (r5 == null) goto L11;
        this.data = (HomeTownData) com.yy.base.utils.json.a.j(r5, HomeTownData.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.c(com.yy.appbase.extensions.b.a(this), "parse HomeTownConfig failed!", e, new Object[0]);
        return;
    }
}
