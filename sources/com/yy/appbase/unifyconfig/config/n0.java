package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes5.dex */
public final class n0 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private List<String> a;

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

    public n0() {
    }

    @Nullable
    public final List<String> a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.BASIC_GROUP_ENTER_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r10) {
        if (r10 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L35;
        JSONArray r4 = com.yy.base.utils.json.a.f(r10).optJSONArray("copywritingLibrary");     // Catch: Exception -> L26
        if (r4 == null) goto L24;
        ArrayList r5 = new ArrayList();     // Catch: Exception -> L26
        int r6 = r4.length();     // Catch: Exception -> L26
        int r7 = 0;
    L13:
        if (r7 >= r6) goto L23;
        String r8 = r4.optString(r7);     // Catch: Exception -> L26
        if (r8 == null) goto L22;
        if (r8.length() <= 0) goto L19;
        boolean r9 = true;
    L20:
        if (r9 == false) goto L22;
        r5.add(r8);     // Catch: Exception -> L26
        goto L22
    L19:
        r9 = false;
    L22:
        r7 = r7 + 1;     // Catch: Exception -> L26
        goto L13
    L23:
        this.a = r5;     // Catch: Exception -> L26
    L24:
        com.yy.base.logger.m.l("BasicGroupEnterConfig", "config = " + r10, new Object[0]);     // Catch: Exception -> L26
        return;
    L26:
        e = move-exception;
        com.yy.base.logger.m.d("BasicGroupEnterConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L35:
        return;
    L5:
        if (kotlin.text.h.C(r10) == true) goto L8;
        r3 = false;
        goto L9
    }
}
