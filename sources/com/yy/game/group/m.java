package com.yy.game.group;

import com.huawei.hms.push.constant.RemoteMessageConst;
import common.Page;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class m {

    @NotNull
    public static final m a = null;

    static {
        a = new m();
    }

    private m() {
    }

    public final <T> void a(boolean r6, @NotNull Page r7, @NotNull n<com.yy.appbase.page.a<T>> r8) {
        Intrinsics.checkNotNullParameter(r7, "reqPage");
        Intrinsics.checkNotNullParameter(r8, "callback");
        if (r6 == false) goto L10;
        Long r2 = r7.offset;
        if (r2 == null) goto L10;
        if (r2.longValue() != 0) goto L10;
        r8.h();
    L25:
        Long r9 = r7.offset;
        if (r9 != null) goto L29;
    L31:
        boolean r10 = false;
    L32:
        r8.g(r10);
        return;
    L29:
        if (r9.longValue() != 0) goto L31;
        r10 = true;
    L10:
        if (r6 == true) goto L17;
        Long r3 = r7.offset;
        if (r3 != null) goto L15;
    L16:
        r8.f();
        goto L25
    L15:
        if (r3.longValue() != 0) goto L16;
    L17:
        if (r6 == false) goto L24;
        Long r11 = r7.offset;
        if (r11 == null) goto L25;
        if (r11.longValue() != 0) goto L25;
    L24:
        r8.e();
        goto L25
    }

    public final <T> void b(boolean r7, boolean r8, @NotNull Page r9, @NotNull Page r10, @NotNull com.yy.appbase.page.a<T> r11, @NotNull n<com.yy.appbase.page.a<T>> r12, @NotNull Function0<Unit> r13) {
        Intrinsics.checkNotNullParameter(r9, "reqPage");
        Intrinsics.checkNotNullParameter(r10, "resPage");
        Intrinsics.checkNotNullParameter(r11, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r12, "callback");
        Intrinsics.checkNotNullParameter(r13, "replacePage");
        r11.e(r9);
        r11.f(r10);
        Long r14 = r9.offset;
        if (r14 != null) goto L6;
    L8:
        boolean r15 = false;
    L9:
        if (r7 == true) goto L15;
        if (r15 == false) goto L15;
        if (r8 == false) goto L15;
        r12.e();
    L13:
        r12.g(r15);
        return;
    L15:
        if (r15 == false) goto L19;
        if (r8 == false) goto L19;
        r12.h();
    L19:
        if ((!Intrinsics.c(r10.offset, r10.total)) == false) goto L26;
        if (r8 == true) goto L25;
        r13.invoke();
        if (r15 == false) goto L24;
        r12.b(r11, true);
    L32:
        r12.g(r15);
        return;
    L24:
        r12.d(r11);
        goto L32
    L25:
        r12.f();
        goto L32
    L26:
        if (r8 == true) goto L31;
        r13.invoke();
        if (r15 == false) goto L30;
        r12.b(r11, false);
        goto L32
    L30:
        r12.a(r11);
        goto L32
    L31:
        r12.c();
        goto L32
    L6:
        if (r14.longValue() != 0) goto L8;
        r15 = true;
        goto L9
    }
}
