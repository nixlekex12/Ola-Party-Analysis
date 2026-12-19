package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class v3 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public v3() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.FAMILY_CHAT_BG_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L10;
        return;
    L10:
        boolean r6 = com.yy.base.utils.json.a.f(r5).optBoolean("is_gif_enable", false);     // Catch: Exception -> L7
        com.yy.base.utils.d1.u("key_is_family_chat_bg_gif_enable", r6);     // Catch: Exception -> L7
        com.yy.base.logger.m.l("FamilyChatBgConfig", "parseConfig isOpen = " + r6, new Object[0]);     // Catch: Exception -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.w("FamilyChatBgConfig", e.toString(), new Object[0]);
    }
}
