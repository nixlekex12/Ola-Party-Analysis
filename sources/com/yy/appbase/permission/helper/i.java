package com.yy.appbase.permission.helper;

import android.app.Activity;
import com.yy.base.logger.m;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class i {

    @NotNull
    public static final i a = null;
    private static boolean b;
    private static boolean c;

    public static final class a extends j {
        final /* synthetic */ Function1<String[], Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function1<? super String[], Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            this.a.invoke(r2);
        }
    }

    public static final class b extends j {
        final /* synthetic */ Function1<String[], Unit> a;

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super String[], Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            this.a.invoke(r2);
        }
    }

    static {
        a = new i();
        b = true;
        c = true;
    }

    private i() {
    }

    private final void c(Activity r2, com.yy.appbase.permission.i r3, Function1<? super String[], Unit> r4) {
        e.C(r2, r3, new a(r4));
    }

    private final void d(Activity r2, Function1<? super String[], Unit> r3) {
        e.f(r2, new b(r3));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.Object[], java.lang.String[]] */
    public final void a(@NotNull Activity r5, @NotNull Function1<? super String[], Unit> r6) {
        Intrinsics.checkNotNullParameter(r5, "activity");
        Intrinsics.checkNotNullParameter(r6, "onPermissionGranted");
        ?? r0 = com.yy.appbase.permission.e.a;
        if (g.c(r5, (String[]) Arrays.copyOf(r0, r0.length)) == false) goto L7;
        m.l("PermissionSceneHelper", "checkDownloadScenePermission already has storage permission.", new Object[0]);
        Intrinsics.checkNotNullExpressionValue(r0, "STORAGE");
        r6.invoke(r0);
        return;
    L7:
        if (c == false) goto L10;
        m.l("PermissionSceneHelper", "checkDownloadScenePermission scene dialog has already shown.", new Object[0]);
        d(r5, r6);
        return;
    }

    public final void b(@NotNull Activity r2, @NotNull String[] r3, @Nullable com.yy.appbase.permission.i r4, @NotNull Function1<? super String[], Unit> r5) {
        Intrinsics.checkNotNullParameter(r2, "activity");
        Intrinsics.checkNotNullParameter(r3, "permissions");
        Intrinsics.checkNotNullParameter(r5, "onPermissionGranted");
        if (g.c(r2, (String[]) Arrays.copyOf(r3, r3.length)) == false) goto L6;
        m.l("PermissionSceneHelper", "checkUploadScenePermission already has permission.", new Object[0]);
        r5.invoke(r3);
        return;
    L6:
        boolean r6 = g.i(r3);
        if (b == false) goto L12;
        if (r6 == false) goto L10;
        d(r2, r5);
        return;
    L10:
        c(r2, r4, r5);
        return;
    }
}
