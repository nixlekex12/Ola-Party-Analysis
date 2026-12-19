package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class f4 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final String a;

    @Nullable
    private AdData b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final AdData a(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "gid");
            com.yy.base.logger.m.l("GameMatchAdConfig", "getGameAdData:" + r5 + ' ', new Object[0]);
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_EXIT_DIALOG_AD);
            if ((r0 instanceof f4) == false) goto L14;
            f4 r1 = (f4) r0;
            AdData r2 = r1.a();
            if (r2 == null) goto L13;
            if (r2.getEnable() == false) goto L10;
            return null;
        L10:
            if (r2.getBlockGames().contains(r5) == false) goto L13;
            return null;
        L13:
            return r1.a();
        L14:
            return null;
        }
    }

    static {
        c = new a(null);
    }

    public f4() {
        this.a = "GameMatchAdConfig";
    }

    @Nullable
    public final AdData a() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GAME_EXIT_DIALOG_AD;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L22;
        this.b = (AdData) com.yy.base.utils.json.a.j(r5, AdData.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l(this.a, "parseConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l(this.a, "parseConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d(this.a, "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r2 = false;
        goto L9
    }
}
