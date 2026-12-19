package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c3 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private d3 a;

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

    public c3() {
        this.a = new d3(null, null, null, 7, null);
    }

    @NotNull
    public final d3 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.DEFAULT_GENDER_DRESS;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("configs = ");
        if (r5 != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        r0.append(", country: ");
        r0.append(SystemUtils.e());
        com.yy.base.logger.m.l("DefaultGenderDressConfig", r0.toString(), new Object[0]);
        if (r5 != null) goto L9;
    L12:
        boolean r2 = true;
    L13:
        if (r2 == false) goto L20;
        return;
    L20:
        Object r6 = com.yy.base.utils.json.a.j(r5, d3.class);     // Catch: Exception -> L17
        Intrinsics.checkNotNullExpressionValue(r6, "parseJsonObject(configs,…derDressData::class.java)");     // Catch: Exception -> L17
        this.a = (d3) r6;     // Catch: Exception -> L17
        return;
    L17:
        e = move-exception;
        com.yy.base.logger.m.c("DefaultGenderDressConfig", "parseConfig error", e, new Object[0]);
        return;
    L9:
        if (kotlin.text.h.C(r5) == true) goto L12;
        r2 = false;
        goto L13
    L5:
        r1 = r5;
        goto L6
    }
}
