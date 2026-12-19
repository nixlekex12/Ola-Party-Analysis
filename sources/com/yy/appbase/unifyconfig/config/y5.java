package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.base.utils.SystemUtils;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class y5 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private final Map<String, String> a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final String a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "id");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.I18N_STRING_COMMON_CONFIG);
            if ((r0 instanceof y5) == false) goto L5;
            y5 r1 = (y5) r0;
        L6:
            if (r1 != null) goto L8;
            return null;
        L8:
            return y5.a(r1, r4);
        L5:
            r1 = null;
            goto L6
        }
    }

    static {
        b = new a(null);
    }

    public y5() {
        this.a = new LinkedHashMap();
    }

    public static final /* synthetic */ String a(y5 r0, String r1) {
        return r0.b(r1);
    }

    private final String b(String r2) {
        String r3 = this.a.get(r2);
        if (r3 != null) goto L6;
        return "";
    L6:
        return r3;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.I18N_STRING_COMMON_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r7) {
        List r8 = com.yy.base.utils.json.a.i(r7, I18NStringItem.class);     // Catch: Exception -> L20
        String r1 = SystemUtils.n();     // Catch: Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r1, "getSystemLanguage()");     // Catch: Exception -> L20
        Locale r2 = Locale.getDefault();     // Catch: Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r2, "getDefault()");     // Catch: Exception -> L20
        String r3 = r1.toLowerCase(r2);     // Catch: Exception -> L20
        Intrinsics.checkNotNullExpressionValue(r3, "this as java.lang.String).toLowerCase(locale)");     // Catch: Exception -> L20
        this.a.clear();     // Catch: Exception -> L20
        Iterator r9 = r8.iterator();     // Catch: Exception -> L20
    L4:
        if (r9.hasNext() == false) goto L31;
        I18NStringItem r4 = (I18NStringItem) r9.next();     // Catch: Exception -> L20
        if (r4.getId().length() <= 0) goto L9;
        boolean r5 = true;
    L10:
        if (r5 == false) goto L4;
        if (r4.getValues() == null) goto L4;
        Map<String, String> r6 = this.a;     // Catch: Exception -> L20
        String r10 = r4.getId();     // Catch: Exception -> L20
        String r11 = r4.getValues().get(r3);     // Catch: Exception -> L20
        if (r11 != null) goto L18;
        r11 = r4.getValues().get("default");     // Catch: Exception -> L20
        if (r11 != null) goto L18;
        r11 = "";
    L18:
        r6.put(r10, r11);     // Catch: Exception -> L20
        goto L4
    L9:
        r5 = false;
        goto L10
    L31:
        return;
    L20:
        com.yy.base.logger.m.l("I18NStringConfig", "parse i18n string error", new Object[0]);
    }
}
