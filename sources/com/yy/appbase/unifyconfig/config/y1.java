package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.webservice.WebEnvSettings;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class y1 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private z1 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final String a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.TEAM_UP_DDL_CONFIG);
            if ((r0 instanceof y1) == false) goto L8;
            z1 r1 = ((y1) r0).a();
            if (r1 != null) goto L7;
            return null;
        L7:
            return r1.a();
        L8:
            return null;
        }

        public final void b() {
            String r0 = a();
            if (com.yy.base.utils.p1.E(r0) == false) goto L5;
            com.yy.base.logger.m.w("ChannelTeamUpDDLConfig", "toTeamUpChannel jumpUrl is empty", new Object[0]);
            return;
        L5:
            WebEnvSettings r1 = new WebEnvSettings();
            r1.url = r0;
            r1.isFullScreen = true;
            r1.disablePullRefresh = true;
            com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
            if (r2 == null) goto L12;
            com.yy.appbase.service.h0 r3 = (com.yy.appbase.service.h0) r2.U(com.yy.appbase.service.h0.class);
            if (r3 == null) goto L13;
            r3.loadUrl(r1);
            return;
        L13:
            return;
        }
    }

    static {
        b = new a(null);
    }

    public y1() {
    }

    @Nullable
    public final z1 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.TEAM_UP_DDL_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L17;
        this.a = (z1) com.yy.base.utils.json.a.j(r4, z1.class);     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("ChannelTeamUpDDLConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r4) == true) goto L8;
        r1 = false;
        goto L9
    }
}
