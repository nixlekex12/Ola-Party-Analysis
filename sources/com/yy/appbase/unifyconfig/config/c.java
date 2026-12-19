package com.yy.appbase.unifyconfig.config;

import android.os.Build;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class c extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a b = null;

    @Nullable
    private d a;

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

    public c() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.AV_SYNC_CONFIG;
    }

    public final boolean isBlackDevice() {
        d r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        if (r0.b() == true) goto L7;
        return true;
    L7:
        List<p9.d> r1 = r0.a();
        if (r1 == null) goto L38;
        Iterator<T> r2 = r1.iterator();
    L11:
        if (r2.hasNext() == false) goto L39;
        p9.d r3 = (p9.d) r2.next();
        if (r3.d() == Build.VERSION.SDK_INT) goto L17;
        if (r3.d() != (-1)) goto L11;
    L17:
        if (com.yy.base.utils.p1.n(Build.DEVICE, r3.b()) == true) goto L21;
        if (com.yy.base.utils.p1.n(r3.b(), "*") == false) goto L11;
    L21:
        if (com.yy.base.utils.p1.n(Build.BRAND, r3.a()) == true) goto L24;
        if (com.yy.base.utils.p1.n(r3.a(), "*") == false) goto L11;
    L24:
        return true;
    L39:
        return false;
    L38:
        return false;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (CommonExtensionsKt.k(r5) == true) goto L10;
        com.yy.base.logger.m.d("AVSyncConfig", "parseConfig error, configs is null or empty", new Object[0]);
        return;
    L10:
        this.a = (d) com.yy.base.utils.json.a.j(r5, d.class);     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        com.yy.base.logger.m.d("AVSyncConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
    }
}
