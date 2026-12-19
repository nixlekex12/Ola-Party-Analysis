package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class kb extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a c = null;
    private boolean a;
    private boolean b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SOCIAL_MATCH);
            if ((r0 instanceof kb) == true) goto L5;
            return false;
        L5:
            if (((kb) r0).a() == true) goto L7;
            return false;
        L7:
            com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
            if (r1 == null) goto L12;
            com.yy.appbase.service.f0 r2 = (com.yy.appbase.service.f0) r1.U(com.yy.appbase.service.f0.class);
            if (r2 == null) goto L12;
            Integer r3 = Integer.valueOf(r2.aC(com.yy.appbase.account.b.n()));
        L14:
            if (r3 != null) goto L17;
        L18:
            return true;
        L17:
            if (20 != r3.intValue()) goto L18;
            return false;
        L12:
            r3 = null;
            goto L14
        }
    }

    static {
        c = new a(null);
    }

    public kb() {
        this.b = true;
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.SOCIAL_MATCH;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 == null) goto L10;
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: Exception -> L5
        this.a = r4.optBoolean("hago_entrance_enable", false);     // Catch: Exception -> L5
        this.b = r4.optBoolean("protect_minor", true);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("SocialMatchConfig", e);
        return;
    }
}
