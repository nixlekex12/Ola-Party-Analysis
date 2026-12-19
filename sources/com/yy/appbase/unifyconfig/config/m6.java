package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class m6 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private n6 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.IM_SHARE_SMALL_CARD_CONFIG);
            if ((r0 instanceof m6) == false) goto L8;
            n6 r1 = m6.a((m6) r0);
            if (r1 != null) goto L7;
            return true;
        L7:
            return r1.a();
        L8:
            return true;
        }
    }

    static {
        b = new a(null);
    }

    public m6() {
    }

    public static final /* synthetic */ n6 a(m6 r0) {
        return r0.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.IM_SHARE_SMALL_CARD_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (kotlin.text.h.C(r3) == true) goto L13;
        this.a = (n6) com.yy.base.utils.json.a.j(r3, n6.class);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.d("ImShareSmallCardConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    }
}
