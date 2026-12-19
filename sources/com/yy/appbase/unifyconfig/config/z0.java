package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class z0 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private a1 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.CALCULATOR_ITEM_SWITCH);
            if ((r0 instanceof z0) == false) goto L10;
            a1 r1 = z0.a((z0) r0);
            if (r1 != null) goto L7;
            return false;
        L7:
            if (r1.a() != true) goto L12;
            return true;
        L12:
            return false;
        L10:
            return false;
        }
    }

    static {
        b = new a(null);
    }

    public z0() {
    }

    public static final /* synthetic */ a1 a(z0 r0) {
        return r0.a;
    }

    private final void b(String r5) {
        this.a = (a1) com.yy.base.utils.json.a.j(r5, a1.class);     // Catch: Exception -> L12
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("CalculatorConfig", "CalculatorConfig " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L6:
        Object[] r3 = new Object[1];     // Catch: Exception -> L12
        if (r5 == null) goto L9;
        Integer r6 = Integer.valueOf(r5.length());     // Catch: Exception -> L12
    L10:
        r3[0] = r6;     // Catch: Exception -> L12
        com.yy.base.logger.m.l("CalculatorConfig", "CalculatorConfig:%d", r3);     // Catch: Exception -> L12
        return;
    L9:
        r6 = null;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("CalculatorConfig", "parseConfig error, " + e, new Object[0]);
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CALCULATOR_ITEM_SWITCH;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        com.yy.base.logger.m.l("CalculatorConfig", "parseConfig configs null", new Object[0]);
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
