package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class y3 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private z3 a;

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

    public y3() {
    }

    public final boolean a() {
        z3 r0 = this.a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.a();
    }

    public final boolean b() {
        z3 r0 = this.a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.b();
    }

    public final boolean c() {
        z3 r0 = this.a;
        if (r0 != null) goto L7;
        return false;
    L7:
        return r0.c();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.FLAG_SWITCH_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        this.a = (z3) com.yy.base.utils.json.a.j(r3, z3.class);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.l("FlagSwitchConfig", "parse config failed!", new Object[0]);
    }
}
