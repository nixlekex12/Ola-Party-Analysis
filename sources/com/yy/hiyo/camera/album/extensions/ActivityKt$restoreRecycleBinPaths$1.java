package com.yy.hiyo.camera.album.extensions;

import com.yy.hiyo.camera.album.activities.BaseSimpleActivity;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ActivityKt$restoreRecycleBinPaths$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $callback;
    final /* synthetic */ com.yy.hiyo.camera.base.ablum.interfaces.c $mediumDao;
    final /* synthetic */ ArrayList<String> $paths;
    final /* synthetic */ BaseSimpleActivity $this_restoreRecycleBinPaths;

    ActivityKt$restoreRecycleBinPaths$1(ArrayList<String> r1, BaseSimpleActivity r2, com.yy.hiyo.camera.base.ablum.interfaces.c r3, Function0<Unit> r4) {
        this.$paths = r1;
        this.$this_restoreRecycleBinPaths = r2;
        this.$mediumDao = r3;
        this.$callback = r4;
        super(0);
    }

    public static /* synthetic */ void a(Function0 r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(Function0 r1) {
        Intrinsics.checkNotNullParameter(r1, "$callback");
        r1.invoke();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ArrayList r3 = new ArrayList();
        Iterator<String> r2 = this.$paths.iterator();
    L4:
        if (r2.hasNext() == false) goto L42;
        String r0 = r2.next();
        Intrinsics.checkNotNullExpressionValue(r0, "source");
        String r4 = kotlin.text.h.y0(r0, ContextKt.L(this.$this_restoreRecycleBinPaths));
        long r11 = new File(r0).lastModified();
        if (this.$this_restoreRecycleBinPaths.p(r4, ActivityKt$restoreRecycleBinPaths$1$isShowingSAF$1.INSTANCE) == true) goto L7;
        FileInputStream r15 = null;
        OutputStream r5 = ActivityKt.z(this.$this_restoreRecycleBinPaths, r4, c0.r(r0), null, 4, null);     // Catch: Throwable -> L26 Exception -> L28
        FileInputStream r6 = ActivityKt.v(this.$this_restoreRecycleBinPaths, r0);     // Catch: Throwable -> L22 Exception -> L24
        Intrinsics.e(r5);     // Catch: Exception -> L20 Throwable -> L35
        kotlin.io.a.b(r6, r5, 0, 2, null);     // Catch: Exception -> L20 Throwable -> L35
    L12:
        if (new File(r0).length() != new File(r4).length()) goto L14;
        this.$mediumDao.k(kotlin.text.h.y0(r4, ContextKt.L(this.$this_restoreRecycleBinPaths)), 0, "recycle_bin" + r4);     // Catch: Exception -> L20 Throwable -> L35
    L14:
        r3.add(r4);     // Catch: Exception -> L20 Throwable -> L35
        if (ContextKt.m(this.$this_restoreRecycleBinPaths).h() == false) goto L17;
        new File(r4).setLastModified(r11);     // Catch: Exception -> L20 Throwable -> L35
    L17:
        if (r6 == null) goto L19;
        r6.close();
    L19:
        r5.close();
    L35:
        th = th;
        r15 = r6;
    L37:
        if (r15 == null) goto L39;
        r15.close();
    L39:
        if (r5 == null) goto L41;
        r5.close();
    L41:
        throw th;
    L20:
        e = e;
    L30:
        ContextKt.e0(this.$this_restoreRecycleBinPaths, e, 0, 2, null);     // Catch: Throwable -> L35
        if (r6 == null) goto L33;
        r6.close();
    L33:
        if (r5 == null) goto L4;
    L24:
        e = e;
        r6 = null;
    L22:
        th = th;
        goto L37
    L28:
        e = e;
        r5 = null;
        r6 = null;
    L26:
        th = th;
        r5 = null;
        goto L37
    L7:
        return;
    L42:
        BaseSimpleActivity r1 = this.$this_restoreRecycleBinPaths;
        final Function0<Unit> r7 = this.$callback;
        r1.runOnUiThread(new o(r7));
        ActivityKt.u(this.$this_restoreRecycleBinPaths, r3, false, null, 4, null);
    }
}
