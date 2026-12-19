package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class pc extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private qc a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final List<String> a(@NotNull String r5, @NotNull String r6) {
            Intrinsics.checkNotNullParameter(r5, "gid");
            Intrinsics.checkNotNullParameter(r6, "ver");
            boolean r1 = false;
            com.yy.base.logger.m.l("UpdateGameBriefConfig", "getBrief:" + r5 + " ver:" + r6, new Object[0]);
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.UPDATE_GAME_BRIEF_CONFIG);
            if ((r0 instanceof pc) == false) goto L23;
            qc r2 = ((pc) r0).a();
            if (r2 == null) goto L23;
            if (r2.c().get(r5) == null) goto L12;
            Map<String, List<String>> r3 = r2.c().get(r5);
            Intrinsics.e(r3);
            Map<String, List<String>> r4 = r3;
            if (r4.get(r6) == null) goto L12;
            List<String> r7 = r4.get(r6);
            Intrinsics.e(r7);
            return r7;
        L12:
            List<String> r8 = r2.b().get(r5);
            if (r8 != null) goto L15;
        L16:
            r1 = true;
        L17:
            if (r1 == true) goto L21;
            List<String> r9 = r2.b().get(r5);
            Intrinsics.e(r9);
            return r9;
        L21:
            return r2.a();
        L15:
            if (r8.isEmpty() == false) goto L17;
        L23:
            return new ArrayList();
        }
    }

    static {
        b = new a(null);
    }

    public pc() {
    }

    @Nullable
    public final qc a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.UPDATE_GAME_BRIEF_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (qc) com.yy.base.utils.json.a.j(r5, qc.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("UpdateGameBriefConfig", "UpdateGameBriefConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("UpdateGameBriefConfig", "UpdateGameBriefConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("UpdateGameBriefConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
