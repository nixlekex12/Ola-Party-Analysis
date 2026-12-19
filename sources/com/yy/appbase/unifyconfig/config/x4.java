package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class x4 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private r7 a;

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

    public x4() {
    }

    public final int a() {
        r7 r0 = this.a;
        if (r0 != null) goto L7;
        return 30;
    L7:
        return r0.a();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GENDER_MODIFY_INTERVAL_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        com.yy.base.logger.m.l("GenderModifyIntervalConfig", "configs %s", new Object[]{r5});
        this.a = (r7) com.yy.base.utils.json.a.j(r5, r7.class);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("GenderModifyIntervalConfig", "parseConfig exception, msg:" + e.getMessage(), new Object[0]);
    }
}
