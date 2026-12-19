package com.yy.appbase.unifyconfig.config;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class y extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private c0 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a(@Nullable String r6) {
            if (TextUtils.isEmpty(r6) == false) goto L5;
            return "";
        L5:
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.ASSIST_GAME_BTN_CONFIG);
            if ((r0 instanceof y) == false) goto L25;
            y r1 = (y) r0;
            c0 r2 = r1.a();
            boolean r3 = true;
            if (r2 == null) goto L14;
            Map<String, String> r4 = r2.a();
            if (r4 == null) goto L14;
            if (r4.containsKey(r6) != true) goto L14;
        L15:
            if (r3 == false) goto L26;
            c0 r5 = r1.a();
            if (r5 == null) goto L27;
            Map<String, String> r7 = r5.a();
            if (r7 == null) goto L28;
            String r8 = r7.get(r6);
            if (r8 != null) goto L24;
            return "";
        L24:
            return r8;
        L28:
            return "";
        L27:
            return "";
        L26:
            return "";
        L14:
            r3 = false;
            goto L15
        L25:
            return "";
        }
    }

    static {
        b = new a(null);
    }

    public y() {
    }

    @Nullable
    public final c0 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.ASSIST_GAME_BTN_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (c0) com.yy.base.utils.json.a.j(r5, c0.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("AssistGameFollowConfig", "AssistGameBtnConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("AssistGameFollowConfig", "AssistGameBtnConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
    L15:
        e = move-exception;
        com.yy.base.logger.m.d("AssistGameFollowConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L22:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r3 = false;
        goto L9
    }
}
