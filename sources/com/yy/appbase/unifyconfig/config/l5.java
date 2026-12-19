package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l5 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private m5 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.HIGH_POTENTIAL_CONFIG);
            if ((r0 instanceof l5) == false) goto L12;
            m5 r1 = l5.a((l5) r0);
            if (r1 == null) goto L7;
            Boolean r2 = Boolean.valueOf(r1.a());
        L8:
            if (r2 != null) goto L14;
            return true;
        L14:
            return r2.booleanValue();
        L7:
            r2 = null;
            goto L8
        L12:
            return false;
        }

        public final int b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.HIGH_POTENTIAL_CONFIG);
            if ((r0 instanceof l5) == false) goto L11;
            m5 r1 = l5.a((l5) r0);
            if (r1 == null) goto L7;
            Integer r2 = Integer.valueOf(r1.b());
        L8:
            if (r2 != null) goto L10;
            return 3;
        L10:
            return r2.intValue();
        L7:
            r2 = null;
            goto L8
        L11:
            return 3;
        }
    }

    static {
        b = new a(null);
    }

    public l5() {
    }

    public static final /* synthetic */ m5 a(l5 r0) {
        return r0.a;
    }

    private final void b(String r5) {
        this.a = (m5) com.yy.base.utils.json.a.j(r5, m5.class);     // Catch: Exception -> L12
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("HighPotentialConfig", "HighPotentialConfig " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L6:
        Object[] r3 = new Object[1];     // Catch: Exception -> L12
        if (r5 == null) goto L9;
        Integer r6 = Integer.valueOf(r5.length());     // Catch: Exception -> L12
    L10:
        r3[0] = r6;     // Catch: Exception -> L12
        com.yy.base.logger.m.l("HighPotentialConfig", "HighPotentialConfig:%d", r3);     // Catch: Exception -> L12
        return;
    L9:
        r6 = null;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("HighPotentialConfig", "parseConfig error, " + e, new Object[0]);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.HIGH_POTENTIAL_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        com.yy.base.logger.m.l("HighPotentialConfig", "parseConfig configs null", new Object[0]);
        return;
    L12:
        b(r3);
        return;
    L5:
        if (kotlin.text.h.C(r3) == true) goto L8;
        r1 = false;
        goto L9
    }
}
