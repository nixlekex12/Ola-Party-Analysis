package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.webservice.WebEnvSettings;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i1 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private j1 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final String a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_LEVEL_CONFIG);
            if ((r0 instanceof i1) == false) goto L8;
            j1 r1 = ((i1) r0).a();
            if (r1 != null) goto L7;
            return null;
        L7:
            return r1.a();
        L8:
            return null;
        }

        @Nullable
        public final String b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CHANNEL_LEVEL_CONFIG);
            if ((r0 instanceof i1) == false) goto L8;
            j1 r1 = ((i1) r0).a();
            if (r1 != null) goto L7;
            return null;
        L7:
            return r1.b();
        L8:
            return null;
        }

        public final void c(@NotNull String r7, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r7, "cid");
            Intrinsics.checkNotNullParameter(r8, "vid");
            String r0 = a();
            if (com.yy.base.utils.p1.E(r0) == false) goto L5;
            com.yy.base.logger.m.w("ChannelLevelConfig", "toTeamUpChannel jumpUrl is empty", new Object[0]);
            return;
        L5:
            WebEnvSettings r1 = new WebEnvSettings();
            kotlin.jvm.internal.d0 r3 = kotlin.jvm.internal.d0.a;
            Locale r4 = Locale.ENGLISH;
            Intrinsics.e(r0);
            String r9 = String.format(r4, r0, Arrays.copyOf(new Object[]{com.yy.base.utils.t1.c(r7), com.yy.base.utils.t1.c(r8)}, 2));
            Intrinsics.checkNotNullExpressionValue(r9, "format(locale, format, *args)");
            r1.url = r9;
            r1.isFullScreen = false;
            r1.disablePullRefresh = true;
            com.yy.appbase.service.c0 r10 = ServiceManagerProxy.d();
            if (r10 == null) goto L12;
            com.yy.appbase.service.h0 r11 = (com.yy.appbase.service.h0) r10.U(com.yy.appbase.service.h0.class);
            if (r11 == null) goto L13;
            r11.loadUrl(r1);
            return;
        L13:
            return;
        }

        public final void d(@NotNull String r7, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r7, "cid");
            Intrinsics.checkNotNullParameter(r8, "vid");
            String r0 = b();
            if (com.yy.base.utils.p1.E(r0) == false) goto L5;
            com.yy.base.logger.m.w("ChannelLevelConfig", "toTeamUpChannel jumpUrl is empty", new Object[0]);
            return;
        L5:
            WebEnvSettings r1 = new WebEnvSettings();
            kotlin.jvm.internal.d0 r3 = kotlin.jvm.internal.d0.a;
            Locale r4 = Locale.ENGLISH;
            Intrinsics.e(r0);
            String r9 = String.format(r4, r0, Arrays.copyOf(new Object[]{com.yy.base.utils.t1.c(r7), com.yy.base.utils.t1.c(r8)}, 2));
            Intrinsics.checkNotNullExpressionValue(r9, "format(locale, format, *args)");
            r1.url = r9;
            r1.isFullScreen = true;
            r1.disablePullRefresh = true;
            com.yy.appbase.service.c0 r10 = ServiceManagerProxy.d();
            if (r10 == null) goto L12;
            com.yy.appbase.service.h0 r11 = (com.yy.appbase.service.h0) r10.U(com.yy.appbase.service.h0.class);
            if (r11 == null) goto L13;
            r11.loadUrl(r1);
            return;
        L13:
            return;
        }
    }

    static {
        b = new a(null);
    }

    public i1() {
    }

    @Nullable
    public final j1 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_LEVEL_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L17;
        this.a = (j1) com.yy.base.utils.json.a.j(r4, j1.class);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("ChannelLevelConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r4) == true) goto L8;
        r1 = false;
        goto L9
    }
}
