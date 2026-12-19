package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class gc extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private hc a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a(@NotNull String r7) {
            Intrinsics.checkNotNullParameter(r7, "gid");
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_RANDOM_TITLE_CONFIG);
            if ((r0 instanceof gc) == false) goto L30;
            gc r1 = (gc) r0;
            hc r2 = gc.a(r1);
            List<String> r3 = null;
            if (r2 == null) goto L9;
            Map<String, List<String>> r4 = r2.b();
            if (r4 == null) goto L9;
            List<String> r8 = r4.get(r7);
        L10:
            boolean r5 = false;
            if (r8 != null) goto L13;
        L16:
            boolean r6 = true;
        L17:
            if (r6 == false) goto L22;
            hc r9 = gc.a(r1);
            if (r9 == null) goto L21;
            r3 = r9.a();
        L21:
            r8 = r3;
        L22:
            if (r8 != null) goto L24;
        L25:
            r5 = true;
        L26:
            if (r5 == false) goto L29;
            return "";
        L29:
            return (String) kotlin.collections.r.C0(r8, Random.Default);
        L24:
            if (r8.isEmpty() == false) goto L26;
        L13:
            if (r8.isEmpty() == true) goto L16;
            r6 = false;
        L9:
            r8 = null;
            goto L10
        L30:
            return "";
        }
    }

    static {
        b = new a(null);
    }

    public gc() {
    }

    public static final /* synthetic */ hc a(gc r0) {
        return r0.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.TEAM_UP_RANDOM_TITLE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == false) goto L18;
        com.yy.base.logger.m.l("TeamUpRandomTitleConfig", "parseConfig configs null", new Object[0]);
        return;
    L18:
        this.a = (hc) com.yy.base.utils.json.a.j(r5, hc.class);     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("TeamUpRandomTitleConfig", "parseConfig error, " + e, new Object[0]);
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r1 = false;
        goto L10
    }
}
