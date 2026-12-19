package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class d6 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a a = null;
    private static boolean b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a() {
            return d6.a();
        }
    }

    static {
        a = new a(null);
        b = true;
    }

    public d6() {
    }

    public static final /* synthetic */ boolean a() {
        return b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.IM_REVOKE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r6) {
        if (r6 != null) goto L10;
        return;
    L10:
        JSONObject r7 = com.yy.base.utils.json.a.f(r6);     // Catch: Exception -> L7
        boolean r2 = r7.optBoolean("func_open", false);     // Catch: Exception -> L7
        b = r7.optBoolean("show_delete", true);     // Catch: Exception -> L7
        com.yy.base.utils.d1.u("key_im_revoke_is_open", r2);     // Catch: Exception -> L7
        com.yy.base.logger.m.l("IMRevokeConfig", "parseConfig isOpen = " + r2, new Object[0]);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.w("IMRevokeConfig", e.toString(), new Object[0]);
    }
}
