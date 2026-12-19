package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ac extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private bc a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_MATCH_CONFIG);
            if ((r0 instanceof ac) == false) goto L8;
            bc r1 = ((ac) r0).a();
            if (r1 != null) goto L7;
            return 0;
        L7:
            return r1.a();
        L8:
            return 0;
        }

        public final long b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_MATCH_CONFIG);
            if ((r0 instanceof ac) == false) goto L8;
            bc r1 = ((ac) r0).a();
            if (r1 != null) goto L7;
            return 5000;
        L7:
            return r1.b();
        L8:
            return 5000;
        }
    }

    static {
        b = new a(null);
    }

    public ac() {
    }

    @Nullable
    public final bc a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.TEAM_UP_MATCH_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (bc) com.yy.base.utils.json.a.j(r5, bc.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("TeamUpMatchConfig", "TeamUpMatchConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("TeamUpMatchConfig", "TeamUpMatchConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("TeamUpMatchConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
