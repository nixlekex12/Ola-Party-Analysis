package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class LaunchPositionTabConfig extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private y6 a;

    @Retention(RetentionPolicy.RUNTIME)
    public @interface LaunchUserType {
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final float a(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "type");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LAUNCH_POSITION_TAB_CONFIG);
            if ((r0 instanceof LaunchPositionTabConfig) == false) goto L13;
            y6 r1 = LaunchPositionTabConfig.a((LaunchPositionTabConfig) r0);
            if (r1 == null) goto L9;
            Map<String, wc> r2 = r1.b();
            if (r2 == null) goto L9;
            wc r3 = r2.get(r5);
        L10:
            if (r3 == null) goto L13;
            return r3.a();
        L9:
            r3 = null;
        L13:
            float r4 = com.yy.base.utils.d1.i("key_launch_position_tab_active" + r5);
            com.yy.base.logger.m.l("LaunchPositionTabConfig", "getActiveConfigValue " + r4, new Object[0]);
            if (r4 <= 0.0f) goto L17;
            return r4;
        L17:
            switch(r5.hashCode()) {
                case -1439287363: goto L27;
                case 3016401: goto L25;
                case 3322092: goto L22;
                case 106437350: goto L20;
                default: goto L28;
            };
        L22:
            String r6 = "live";
        L23:
            r5.equals(r6);
            goto L28
        L27:
            r6 = "team_up";
        L28:
            return 0.6f;
        L20:
            if (r5.equals("party") == false) goto L28;
            return 0.8f;
        L25:
            if (r5.equals("base") == false) goto L28;
            return 0.8f;
        }

        public final int b(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "type");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LAUNCH_POSITION_TAB_CONFIG);
            if ((r0 instanceof LaunchPositionTabConfig) == false) goto L13;
            y6 r1 = LaunchPositionTabConfig.a((LaunchPositionTabConfig) r0);
            if (r1 == null) goto L9;
            Map<String, wc> r2 = r1.b();
            if (r2 == null) goto L9;
            wc r4 = r2.get(r3);
        L10:
            if (r4 == null) goto L13;
            return r4.b();
        L9:
            r4 = null;
        L13:
            int r5 = com.yy.base.utils.d1.k("key_launch_position_tab_min" + r3);
            if (r5 <= 0) goto L17;
            return r5;
        L17:
            switch(r3.hashCode()) {
                case -1439287363: goto L27;
                case 3016401: goto L25;
                case 3322092: goto L22;
                case 106437350: goto L19;
                default: goto L33;
            };
        L19:
            String r6 = "party";
        L20:
            r3.equals(r6);
            return 10;
        L25:
            r6 = "base";
            goto L20
        L33:
            return 10;
        L22:
            if (r3.equals("live") == false) goto L34;
            return 5;
        L34:
            return 10;
        L27:
            if (r3.equals("team_up") == false) goto L35;
            return 2;
        L35:
            return 10;
        }

        @NotNull
        public final String c(@NotNull String r3) {
            Intrinsics.checkNotNullParameter(r3, "type");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.LAUNCH_POSITION_TAB_CONFIG);
            if ((r0 instanceof LaunchPositionTabConfig) == false) goto L12;
            y6 r1 = LaunchPositionTabConfig.a((LaunchPositionTabConfig) r0);
            if (r1 == null) goto L9;
            Map<String, String> r2 = r1.a();
            if (r2 == null) goto L9;
            String r4 = r2.get(r3);
        L10:
            if (r4 == null) goto L12;
            return r4;
        L9:
            r4 = null;
        L12:
            String r5 = com.yy.base.utils.d1.p("key_launch_position_type_to_tab" + r3, "");
            if (TextUtils.isEmpty(r5) == true) goto L16;
            Intrinsics.checkNotNullExpressionValue(r5, "value");
            return r5;
        L16:
            return "today";
        }
    }

    static {
        b = new a(null);
    }

    public LaunchPositionTabConfig() {
    }

    public static final /* synthetic */ y6 a(LaunchPositionTabConfig r0) {
        return r0.a;
    }

    private final void b(y6 r6) {
        com.yy.base.logger.m.l("LaunchPositionTabConfig", "getAndSaveConfig", new Object[0]);
        d(r6, "party");
        d(r6, "live");
        d(r6, "team_up");
        d(r6, "base");
        d(r6, "other");
        f(r6, "party");
        f(r6, "live");
        f(r6, "team_up");
        f(r6, "base");
        f(r6, "other");
        e(r6, "party");
        e(r6, "live");
        e(r6, "team_up");
        e(r6, "base");
        e(r6, "other");
    }

    private final void c(String r5) {
        this.a = (y6) com.yy.base.utils.json.a.j(r5, y6.class);     // Catch: Exception -> L12
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("LaunchPositionTabConfig", "LaunchPositionTabConfig " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L6:
        Object[] r3 = new Object[1];     // Catch: Exception -> L12
        if (r5 == null) goto L9;
        Integer r6 = Integer.valueOf(r5.length());     // Catch: Exception -> L12
    L10:
        r3[0] = r6;     // Catch: Exception -> L12
        com.yy.base.logger.m.l("LaunchPositionTabConfig", "LaunchPositionTabConfig:%d", r3);     // Catch: Exception -> L12
        return;
    L9:
        r6 = null;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("LaunchPositionTabConfig", "parseConfig error, " + e, new Object[0]);
    }

    private final void d(y6 r3, String r4) {
        if (r3 == null) goto L13;
        String r0 = "key_launch_position_tab_active" + r4;
        wc r1 = r3.b().get(r4);
        if (r1 == null) goto L6;
        float r2 = r1.a();
    L7:
        com.yy.base.utils.d1.v(r0, r2);
        StringBuilder r5 = new StringBuilder();
        r5.append("saveActiveConfig SettingFlagBaseKeys:");
        wc r6 = r3.b().get(r4);
        if (r6 == null) goto L10;
        Float r7 = Float.valueOf(r6.a());
    L11:
        r5.append(r7);
        com.yy.base.logger.m.l("LaunchPositionTabConfig", r5.toString(), new Object[0]);
        return;
    L10:
        r7 = null;
        goto L11
    L6:
        r2 = -1.0f;
        goto L7
    }

    private final void e(y6 r3, String r4) {
        if (r3 == null) goto L5;
        com.yy.base.utils.d1.y("key_launch_position_type_to_tab" + r4, r3.a().get(r4));
        com.yy.base.logger.m.l("LaunchPositionTabConfig", "saveTypeToTabConfig SettingFlagBaseKeys:" + r3.a().get(r4), new Object[0]);
        return;
    }

    private final void f(y6 r3, String r4) {
        if (r3 == null) goto L13;
        String r0 = "key_launch_position_tab_min" + r4;
        wc r1 = r3.b().get(r4);
        if (r1 == null) goto L6;
        int r2 = r1.b();
    L7:
        com.yy.base.utils.d1.w(r0, r2);
        StringBuilder r5 = new StringBuilder();
        r5.append("saveUseMinConfig SettingFlagBaseKeys:");
        wc r6 = r3.b().get(r4);
        if (r6 == null) goto L10;
        Integer r7 = Integer.valueOf(r6.b());
    L11:
        r5.append(r7);
        com.yy.base.logger.m.l("LaunchPositionTabConfig", r5.toString(), new Object[0]);
        return;
    L10:
        r7 = null;
        goto L11
    L6:
        r2 = -1;
        goto L7
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.LAUNCH_POSITION_TAB_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        com.yy.base.logger.m.l("LaunchPositionTabConfig", "parseConfig configs null", new Object[0]);
        return;
    L12:
        c(r3);
        b(this.a);
        return;
    L5:
        if (kotlin.text.h.C(r3) == true) goto L8;
        r1 = false;
        goto L9
    }
}
