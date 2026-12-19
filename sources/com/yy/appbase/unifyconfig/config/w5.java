package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class w5 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private x5 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final String a(@NotNull String r6, int r7) {
            Intrinsics.checkNotNullParameter(r6, "toUrl");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.HYPER_LINK_INTERCEPT_CONFIG);
            if ((r0 instanceof w5) == false) goto L10;
            x5 r1 = ((w5) r0).a();
            if (r1 == null) goto L12;
            String r2 = r1.c();
            if (r2 == null) goto L13;
            kotlin.jvm.internal.d0 r3 = kotlin.jvm.internal.d0.a;
            String r8 = String.format(Locale.ENGLISH, r2, Arrays.copyOf(new Object[]{com.yy.base.utils.t1.c(r6), Integer.valueOf(r7)}, 2));
            Intrinsics.checkNotNullExpressionValue(r8, "format(locale, format, *args)");
            return r8;
        L13:
            return null;
        L12:
            return null;
        L10:
            return null;
        }

        public final boolean b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.HYPER_LINK_INTERCEPT_CONFIG);
            if ((r0 instanceof w5) == false) goto L8;
            x5 r1 = ((w5) r0).a();
            if (r1 != null) goto L7;
            return false;
        L7:
            return r1.b();
        L8:
            return false;
        }
    }

    static {
        b = new a(null);
    }

    public w5() {
    }

    @Nullable
    public final x5 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.HYPER_LINK_INTERCEPT_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L17;
        this.a = (x5) com.yy.base.utils.json.a.j(r5, x5.class);     // Catch: Exception -> L12
        com.yy.base.logger.m.l("HyperLinkConfig", "HyperLinkConfigData " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("HyperLinkConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r2 = false;
        goto L9
    }
}
