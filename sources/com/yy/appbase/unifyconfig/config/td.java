package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class td extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private ud a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.WAIT_MIC_COMMON_CONFIG);
            if ((r0 instanceof td) == false) goto L8;
            ud r1 = td.a((td) r0);
            if (r1 != null) goto L7;
            return 50;
        L7:
            return r1.a();
        L8:
            return 50;
        }
    }

    static {
        b = new a(null);
    }

    public td() {
    }

    public static final /* synthetic */ ud a(td r0) {
        return r0.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.WAIT_MIC_COMMON_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L10:
        if (r1 == false) goto L18;
        com.yy.base.logger.m.l("WaitMicCommonConfig", "parseConfig configs null", new Object[0]);
        return;
    L18:
        this.a = (ud) com.yy.base.utils.json.a.j(r5, ud.class);     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("WaitMicCommonConfig", "parseConfig error, " + e, new Object[0]);
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r1 = false;
        goto L10
    }
}
