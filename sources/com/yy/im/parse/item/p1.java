package com.yy.im.parse.item;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class p1 extends com.yy.im.parse.a {

    @NotNull
    public static final a b = null;

    @NotNull
    private final com.yy.im.parse.b a;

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

    public p1(@NotNull com.yy.im.parse.b r2) {
        Intrinsics.checkNotNullParameter(r2, "ctlCallback");
        this.a = r2;
    }

    private final com.yy.hiyo.im.base.data.f b(com.yy.hiyo.im.base.o r9) {
        long r0 = r9.b();
        long r2 = r9.p();
        com.yy.hiyo.im.base.data.f r4 = com.yy.hiyo.im.base.data.f.F();
        long r5 = r9.l();
        r4.B0(r9.n()).z0(r5).j(r5).k(r9.d()).D(com.yy.base.utils.p1.P(r9.m())).E(95).l(22).E0(0).K0(r0).I0(r2).y0(false).S(false);
        return r4;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@NotNull com.yy.hiyo.im.base.o r5) {
        Intrinsics.checkNotNullParameter(r5, "item");
        JSONObject r0 = (JSONObject) com.yy.hiyo.im.p.c(r5).first;
        com.yy.hiyo.im.base.data.f r6 = b(r5);
        if (r0 == null) goto L15;
        JSONObject r1 = r0.optJSONObject("txt");
        if (r1 == null) goto L7;
        String r2 = r1.optString("txt");
    L8:
        boolean r3 = false;
        if (r1 == null) goto L11;
        r3 = r1.optBoolean("hide", false);
    L11:
        if (r6 == null) goto L13;
        r6.k(r2);
    L13:
        if (r6 == null) goto L15;
        r6.v(r3);
        goto L15
    L7:
        r2 = null;
    L15:
        return r6;
    }
}
