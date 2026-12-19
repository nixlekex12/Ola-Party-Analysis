package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class eb extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private fb a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final String a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "gid");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_SHARE_CONFIG);
            if ((r0 instanceof eb) == false) goto L10;
            fb r1 = ((eb) r0).a();
            if (r1 == null) goto L11;
            Map<String, String> r2 = r1.a();
            if (r2 != null) goto L9;
            return null;
        L9:
            return r2.get(r4);
        L11:
            return null;
        L10:
            return null;
        }
    }

    static {
        b = new a(null);
    }

    public eb() {
    }

    @Nullable
    public final fb a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.TEAM_UP_SHARE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L17;
        this.a = (fb) com.yy.base.utils.json.a.j(r4, fb.class);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("ShareTeamUpConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r4) == true) goto L8;
        r1 = false;
        goto L9
    }
}
