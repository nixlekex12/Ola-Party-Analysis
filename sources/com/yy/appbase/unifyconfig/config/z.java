package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class z extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private a0 a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final long a() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.ASSIST_GAME_FOLLOW_MSG_CONFIG);
            if ((r0 instanceof z) == false) goto L8;
            a0 r1 = ((z) r0).a();
            if (r1 != null) goto L7;
            return 1;
        L7:
            return r1.a();
        L8:
            return 1;
        }

        public final long b() {
            com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.ASSIST_GAME_FOLLOW_MSG_CONFIG);
            if ((r0 instanceof z) == false) goto L8;
            a0 r1 = ((z) r0).a();
            if (r1 != null) goto L7;
            return 0;
        L7:
            return r1.b();
        L8:
            return 0;
        }
    }

    static {
        b = new a(null);
    }

    public z() {
    }

    @Nullable
    public final a0 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.ASSIST_GAME_FOLLOW_MSG_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == true) goto L22;
        this.a = (a0) com.yy.base.utils.json.a.j(r5, a0.class);     // Catch: Exception -> L15
        if (com.yy.base.utils.g.e() == false) goto L13;
        com.yy.base.logger.m.l("AssistGameFollowConfig", "AssistGameFollowConfig " + r5, new Object[0]);     // Catch: Exception -> L15
    L18:
        return;
    L13:
        com.yy.base.logger.m.l("AssistGameFollowConfig", "AssistGameFollowConfig:%d", new Object[]{Integer.valueOf(r5.length())});     // Catch: Exception -> L15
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
