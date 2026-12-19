package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class j3 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private k3 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.DISCOVER_MATCH_CONFIG);
            if ((r0 instanceof j3) == false) goto L8;
            k3 r1 = ((j3) r0).a();
            if (r1 != null) goto L7;
            return 14000;
        L7:
            return r1.a();
        L8:
            return 14000;
        }

        public final long b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.DISCOVER_MATCH_CONFIG);
            if ((r0 instanceof j3) == false) goto L8;
            k3 r1 = ((j3) r0).a();
            if (r1 != null) goto L7;
            return 3000;
        L7:
            return r1.b();
        L8:
            return 3000;
        }
    }

    static {
        b = new a(null);
    }

    public j3() {
    }

    @Nullable
    public final k3 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.DISCOVER_MATCH_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (k3) com.yy.base.utils.json.a.j(r5, k3.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("DiscoverMatchConfig", "DiscoverMatchConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("DiscoverMatchConfig", "DiscoverMatchConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("DiscoverMatchConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
