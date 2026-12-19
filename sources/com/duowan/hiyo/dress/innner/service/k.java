package com.duowan.hiyo.dress.innner.service;

import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w1;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.dressup.GetTabsRes;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
final class k {
    private long a;
    private final int b;

    @NotNull
    private String c;

    @Nullable
    private GetTabsRes d;
    private boolean e;

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ k a;

        public a(k r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            k r0 = this.a;
            k.c(r0, k.a(r0));
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ k a;
        final /* synthetic */ GetTabsRes b;

        public b(k r1, GetTabsRes r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            k.b(this.a, this.b);
        }
    }

    public k(long r1, int r3) {
        this.a = r1;
        this.b = r3;
        this.c = "";
    }

    public static final /* synthetic */ GetTabsRes a(k r0) {
        return r0.f();
    }

    public static final /* synthetic */ void b(k r0, GetTabsRes r1) {
        r0.g(r1);
    }

    public static final /* synthetic */ void c(k r0, GetTabsRes r1) {
        r0.d = r1;
    }

    private final String d() {
        String r0 = this.c;
        StringBuilder r1 = new StringBuilder();
        String r2 = File.separator;
        r1.append(r2);
        r1.append("uid");
        String r5 = null;
        if (kotlin.text.h.U(r0, r1.toString(), false, 2, null) == true) goto L5;
        File r3 = com.yy.base.utils.filestorage.b.l().g("dress" + r2 + this.b, true, true, true, 0);
        if (r3 == null) goto L9;
        r5 = r3.getAbsolutePath();
    L9:
        if (r5 != null) goto L12;
        r5 = "";
    L12:
        return r5 + r2 + "dress_tabs_res.data";
    L5:
        return this.c;
    }

    private final GetTabsRes f() {
        this.e = true;     // Catch: Exception -> L14
        byte[] r2 = w1.q0(d());     // Catch: Exception -> L14
        if (r2 != null) goto L6;
        return null;
    L6:
        if (r2.length != 0) goto L8;
        boolean r3 = true;
    L10:
        if ((true ^ r3) == false) goto L20;
        return GetTabsRes.ADAPTER.decode(r2);
    L20:
        return null;
    L8:
        r3 = false;
    L14:
        e = move-exception;
        com.yy.base.logger.m.e("FTDressTabsCache", e);
        return null;
    }

    private final void g(GetTabsRes r2) {
        w1.E0(r2.encode(), d());     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e("FTDressTabsCache", e);
    }

    @NotNull
    public final GetTabsRes e() {
        if (this.e == true) goto L10;
        if (this.d != null) goto L10;
        GetTabsRes r0 = f();
        if (this.d != null) goto L10;
        this.d = r0;
    L10:
        if (this.d != null) goto L12;
        this.d = GetTabsRes.ADAPTER.decode(ByteString.EMPTY);
    L12:
        GetTabsRes r1 = this.d;
        Intrinsics.e(r1);
        return r1;
    }

    public final void h(long r4) {
        if (r4 == this.a) goto L9;
        this.a = r4;
        this.d = null;
        this.e = false;
        if (u.O() == false) goto L7;
        u.S(new a(this));
        return;
    L7:
        c(this, a(this));
        return;
    }

    public final void i(@NotNull GetTabsRes r4) {
        Intrinsics.checkNotNullParameter(r4, "res");
        GetTabsRes r0 = this.d;
        if (r0 == null) goto L19;
        Long r1 = null;
        if (r0 == null) goto L7;
        net.ihago.money.api.dressup.MallTab r2 = r0.mall_tab;
    L8:
        if (r2 == null) goto L19;
        GetTabsRes.Builder r3 = r4.newBuilder();
        GetTabsRes r5 = this.d;
        if (r5 == null) goto L16;
        net.ihago.money.api.dressup.MallTab r6 = r5.mall_tab;
        if (r6 == null) goto L16;
        r1 = r6.ver;
    L16:
        if (Intrinsics.c(r1, r4.mall_tab.ver) == false) goto L18;
        GetTabsRes r7 = this.d;
        Intrinsics.e(r7);
        r3.mall_tab = r7.mall_tab;
    L18:
        this.d = r3.build();
    L21:
        if (u.O() == false) goto L23;
        u.S(new b(this, r4));
        return;
    L23:
        b(this, r4);
        return;
    L7:
        r2 = null;
    L19:
        this.d = r4;
        goto L21
    }
}
