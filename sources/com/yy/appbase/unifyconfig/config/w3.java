package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class w3 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private z2 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public w3() {
    }

    private final void a(String r5) {
        this.a = (z2) com.yy.base.utils.json.a.j(r5, z2.class);     // Catch: Exception -> L12
        if (com.yy.base.utils.g.e() == false) goto L6;
        com.yy.base.logger.m.l("FamilyFloatGuideConfig", "innerParseConfig " + r5, new Object[0]);     // Catch: Exception -> L12
        return;
    L6:
        Object[] r3 = new Object[1];     // Catch: Exception -> L12
        if (r5 == null) goto L9;
        Integer r6 = Integer.valueOf(r5.length());     // Catch: Exception -> L12
    L10:
        r3[0] = r6;     // Catch: Exception -> L12
        com.yy.base.logger.m.l("FamilyFloatGuideConfig", "innerParseConfig:%d", r3);     // Catch: Exception -> L12
        return;
    L9:
        r6 = null;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("FamilyFloatGuideConfig", "parseConfig error, " + e, new Object[0]);
    }

    public final int b() {
        z2 r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.a();
    }

    public final int c() {
        z2 r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.b();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.FAMILY_FLOAT_GUIDE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        com.yy.base.logger.m.l("FamilyFloatGuideConfig", "parseConfig configs null", new Object[0]);
        return;
    L12:
        a(r3);
        return;
    L5:
        if (kotlin.text.h.C(r3) == true) goto L8;
        r1 = false;
        goto L9
    }
}
