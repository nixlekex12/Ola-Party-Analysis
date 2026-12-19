package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class i7 extends a {

    @NotNull
    private String a;

    public i7() {
        this.a = "";
        com.yy.base.taskexecutor.u.q(new h7(this));
    }

    public static /* synthetic */ void a(String r0, i7 r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void b(i7 r0) {
        c(r0);
    }

    private static final void c(i7 r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.a.length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L9;
        r1.a = r1.g();
        return;
    L9:
        return;
    L5:
        r0 = false;
        goto L6
    }

    private final String d() {
        return "login_bg_" + SystemUtils.f() + '_' + com.yy.appbase.envsetting.a.j().h() + ".json";
    }

    private final String e() {
        return com.yy.base.utils.filestorage.b.l().a("login").getAbsolutePath() + '/' + d();
    L4:
        e = move-exception;
        com.yy.base.logger.m.c("LoginBgConfig", "get filePath error", e, new Object[0]);
        return "";
    }

    private final String g() {
        String r0 = com.yy.base.utils.w1.s0(e());
        if (r0 != null) goto L6;
        return "{}";
    L6:
        return r0;
    }

    private final void h(final String r2) {
        com.yy.base.taskexecutor.u.q(new g7(r2, this));
    }

    private static final void i(String r1, i7 r2) {
        Intrinsics.checkNotNullParameter(r1, "$json");
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.utils.w1.D0(r1, r2.e());
    }

    @NotNull
    public final JSONObject f() {
        return new JSONObject(this.a);
    L4:
        e = move-exception;
        com.yy.base.logger.m.c("LoginBgConfig", "get json error, " + this.a, e, new Object[0]);
        return new JSONObject();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.LOGIN_BG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r1) {
        if (r1 != null) goto L4;
        r1 = "{}";
    L4:
        this.a = r1;
        h(r1);
    }
}
