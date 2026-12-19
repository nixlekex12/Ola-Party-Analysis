package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class u4 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a c = null;

    @NotNull
    private final String a;

    @Nullable
    private GameResultCfgData b;

    @SourceDebugExtension
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final GameResultCfgData.ResultBannerBean a(@NotNull String r5) {
            Intrinsics.checkNotNullParameter(r5, "gid");
            com.yy.base.logger.m.l("UpdateGameBriefConfig", "getGameResultAdData:" + r5 + ' ', new Object[0]);
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAMERESULT_AD);
            Object r2 = null;
            if ((r0 instanceof u4) == false) goto L17;
            GameResultCfgData r1 = ((u4) r0).a();
            if (r1 == null) goto L18;
            Iterator<T> r3 = r1.getBannerConfig().iterator();
        L8:
            if (r3.hasNext() == false) goto L13;
            Object r4 = r3.next();
            if (Intrinsics.c(((GameResultCfgData.ResultBannerBean) r4).getGameId(), r5) == false) goto L8;
            r2 = r4;
        L13:
            return (GameResultCfgData.ResultBannerBean) r2;
        L18:
            return null;
        L17:
            return null;
        }

        public final int b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.GAMERESULT_AD);
            if ((r0 instanceof u4) == false) goto L8;
            GameResultCfgData r1 = ((u4) r0).a();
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

    public u4() {
        this.a = "GameResultAdConfig";
    }

    @Nullable
    public final GameResultCfgData a() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GAMERESULT_AD;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == true) goto L22;
        this.b = (GameResultCfgData) com.yy.base.utils.json.a.j(r5, GameResultCfgData.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l(this.a, "GameResultCfgData " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l(this.a, "GameResultCfgData:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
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
