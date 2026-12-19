package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class o4 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final String a;

    @Nullable
    private GameMatchAdData b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final GameMatchAdData a(@NotNull String r4) {
            Intrinsics.checkNotNullParameter(r4, "gid");
            com.yy.base.logger.m.l("GameMatchAdConfig", "getGameAdData:" + r4 + ' ', new Object[0]);
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_MATCH_AD);
            if ((r0 instanceof o4) == false) goto L11;
            o4 r1 = (o4) r0;
            GameMatchAdData r2 = r1.a();
            if (r2 == null) goto L10;
            if (r2.getBlockGames().contains(r4) == false) goto L10;
            return null;
        L10:
            return r1.a();
        L11:
            return null;
        }

        public final int b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAME_MATCH_AD);
            if ((r0 instanceof o4) == false) goto L8;
            GameMatchAdData r1 = ((o4) r0).a();
            if (r1 != null) goto L7;
            return 3;
        L7:
            return r1.getNewUserForbidTime();
        L8:
            return 3;
        }
    }

    static {
        c = new a(null);
    }

    public o4() {
        this.a = "GameMatchAdConfig";
    }

    @Nullable
    public final GameMatchAdData a() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GAME_MATCH_AD;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L22;
        this.b = (GameMatchAdData) com.yy.base.utils.json.a.j(r5, GameMatchAdData.class);     // Catch: Exception -> L15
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
