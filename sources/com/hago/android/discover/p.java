package com.hago.android.discover;

import com.yy.appbase.envsetting.EnvSettingType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class p {

    @NotNull
    public static final p a = null;
    private static final boolean b = false;

    static {
        a = new p();
        if (com.yy.appbase.envsetting.a.j().h() != EnvSettingType.Product) goto L5;
        boolean r0 = true;
    L6:
        b = r0;
        return;
    L5:
        r0 = false;
        goto L6
    }

    private p() {
    }

    @NotNull
    public final String a() {
        if (b == false) goto L5;
        return "https://www.olaparty.com/a/rank-aggregation/index.html?page=party&type=charm";
    L5:
        return "https://test.olaparty.com/a/rank-aggregation/index.html?page=party&type=charm";
    }

    @NotNull
    public final String b() {
        if (b == false) goto L5;
        return "https://www.olaparty.com/a/rank-aggregation/index.html?page=party&type=contribution";
    L5:
        return "https://test.olaparty.com/a/rank-aggregation/index.html?page=party&type=contribution";
    }

    @NotNull
    public final String c() {
        if (b == false) goto L5;
        return "https://www.olaparty.com/a/talent-rank/index.html?tab=1";
    L5:
        return "https://test.olaparty.com/a/talent-rank/index.html?tab=1";
    }

    @NotNull
    public final String d() {
        if (b == false) goto L5;
        return "https://www.olaparty.com/a/talent-rank/index.html?tab=3";
    L5:
        return "https://test.olaparty.com/a/talent-rank/index.html?tab=3";
    }

    @NotNull
    public final String e() {
        if (b == false) goto L5;
        return "https://www.olaparty.com/a/user-growth/index.html";
    L5:
        return "https://test.olaparty.com/a/user-growth/index.html";
    }

    @NotNull
    public final String f() {
        if (b == false) goto L5;
        return "https://www.olaparty.com/a/talent-rank/index.html?tab=2";
    L5:
        return "https://test.olaparty.com/a/talent-rank/index.html?tab=2";
    }

    @NotNull
    public final String g() {
        if (b == false) goto L5;
        return "https://www.olaparty.com/a/talent-rank/index.html?tab=5";
    L5:
        return "https://test.olaparty.com/a/talent-rank/index.html?tab=5";
    }
}
