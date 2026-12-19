package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public final class v0 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a d = null;
    private static final int e = 0;

    @NotNull
    private final String a;

    @NotNull
    private final String b;
    private int c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final int a() {
            return v0.a();
        }
    }

    static {
        d = new a(null);
        e = 12;
    }

    public v0() {
        this.a = "BirthdayRegConfig";
        this.b = "defaultAge";
        this.c = e;
    }

    public static final /* synthetic */ int a() {
        return e;
    }

    public final int b() {
        return this.c;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.BIRTHDAY_REG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "config");
        if (com.yy.base.utils.p1.E(r3) == false) goto L5;
        return;
    L5:
        this.mConfigContent = r3;
        this.c = com.yy.base.utils.json.a.f(r3).optInt(this.b, e);     // Catch: JSONException -> L8
        return;
    L8:
        e = move-exception;
        com.yy.base.logger.m.e(this.a, e);
    }
}
