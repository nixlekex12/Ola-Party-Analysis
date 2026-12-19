package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class cc extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private dc a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "gid");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_LIST_MATCH_WIN_CONFIG);
            if ((r0 instanceof cc) == false) goto L15;
            dc r1 = ((cc) r0).a();
            if (r1 == null) goto L16;
            Map<String, z9> r2 = r1.a();
            if (r2 == null) goto L17;
            z9 r5 = r2.get(r4);
            if (r5 == null) goto L18;
            String r6 = r5.a();
            if (r6 != null) goto L14;
            return "";
        L14:
            return r6;
        L18:
            return "";
        L17:
            return "";
        L16:
            return "";
        L15:
            return "";
        }
    }

    static {
        b = new a(null);
    }

    public cc() {
    }

    @Nullable
    public final dc a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.TEAM_UP_LIST_MATCH_WIN_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (dc) com.yy.base.utils.json.a.j(r5, dc.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("TeamUpMatchWinConfig", "TeamUpMatchWinConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("TeamUpMatchWinConfig", "TeamUpMatchWinConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("TeamUpMatchWinConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
