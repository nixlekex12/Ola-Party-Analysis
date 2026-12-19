package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class xa extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private ya a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SECRET_CALL_NET_QUALITY_CONFIG);
            if ((r0 instanceof xa) == false) goto L8;
            ya r1 = xa.a((xa) r0);
            if (r1 != null) goto L7;
            return 1;
        L7:
            return r1.a();
        L8:
            return 1;
        }

        public final int b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SECRET_CALL_NET_QUALITY_CONFIG);
            if ((r0 instanceof xa) == false) goto L8;
            ya r1 = xa.a((xa) r0);
            if (r1 != null) goto L7;
            return 4;
        L7:
            return r1.c();
        L8:
            return 4;
        }

        public final long c() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.SECRET_CALL_NET_QUALITY_CONFIG);
            if ((r0 instanceof xa) == false) goto L8;
            ya r1 = xa.a((xa) r0);
            if (r1 != null) goto L7;
            return 30;
        L7:
            return r1.b();
        L8:
            return 30;
        }
    }

    static {
        b = new a(null);
    }

    public xa() {
    }

    public static final /* synthetic */ ya a(xa r0) {
        return r0.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.SECRET_CALL_NET_QUALITY_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == false) goto L18;
        com.yy.base.logger.m.l("SecretCallNetQualityConfig", "parseConfig configs null", new Object[0]);
        return;
    L18:
        this.a = (ya) com.yy.base.utils.json.a.j(r5, ya.class);     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("SecretCallNetQualityConfig", "parseConfig error, " + e, new Object[0]);
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r1 = false;
        goto L10
    }
}
