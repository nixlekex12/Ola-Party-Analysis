package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class ua extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private String[] a;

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

    public ua() {
    }

    @Nullable
    public final String[] a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.SEARCH_TAB_ORDER;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r7) {
        StringBuilder r0 = new StringBuilder();
        r0.append("configs = ");
        if (r7 != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        r0.append(", country: ");
        r0.append(SystemUtils.e());
        com.yy.base.logger.m.l("SearchTabOrderConfig", r0.toString(), new Object[0]);
        if (com.yy.base.utils.p1.E(r7) == false) goto L17;
        return;
    L17:
        Object[] r8 = com.yy.base.utils.json.a.g(r7, Object.class);     // Catch: Exception -> L14
        Intrinsics.checkNotNullExpressionValue(r8, "parseJsonArray(configs, Object::class.java)");     // Catch: Exception -> L14
        ArrayList r2 = new ArrayList(r8.length);     // Catch: Exception -> L14
        int r3 = r8.length;     // Catch: Exception -> L14
        int r4 = 0;
    L10:
        if (r4 >= r3) goto L12;
        r2.add(r8[r4].toString());     // Catch: Exception -> L14
        r4 = r4 + 1;     // Catch: Exception -> L14
        goto L10
    L12:
        this.a = (String[]) r2.toArray(new String[0]);     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        com.yy.base.logger.m.c("SearchTabOrderConfig", "parseConfig error", e, new Object[0]);
        return;
    L5:
        r1 = r7;
        goto L6
    }
}
