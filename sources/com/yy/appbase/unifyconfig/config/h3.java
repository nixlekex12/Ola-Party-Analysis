package com.yy.appbase.unifyconfig.config;

import android.os.Build;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class h3 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private nb a;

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

    public h3() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.DIRECT_RENDER_TO_SURFACE_BLACK;
    }

    public final boolean isBlackDevice() {
        nb r0 = this.a;
        if (r0 == null) goto L19;
        Iterator<T> r1 = r0.a().iterator();
    L6:
        if (r1.hasNext() == false) goto L19;
        p9.d r2 = (p9.d) r1.next();
        if (r2.d() != Build.VERSION.SDK_INT) goto L6;
        if (com.yy.base.utils.p1.n(Build.BRAND, r2.a()) == false) goto L6;
        String r3 = Build.MODEL;
        if (r3 == null) goto L16;
        Intrinsics.checkNotNullExpressionValue(r3, "MODEL");
        if (kotlin.text.h.U(r3, r2.c(), false, 2, null) != true) goto L16;
        boolean r4 = true;
    L17:
        if (r4 == false) goto L6;
        return true;
    L16:
        r4 = false;
    L19:
        return false;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (CommonExtensionsKt.k(r5) == true) goto L10;
        com.yy.base.logger.m.d("DirectRenderToSurfaceBlackConfig", "parseConfig error, configs is null or empty", new Object[0]);
        return;
    L10:
        this.a = (nb) com.yy.base.utils.json.a.j(r5, nb.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.d("DirectRenderToSurfaceBlackConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
    }
}
