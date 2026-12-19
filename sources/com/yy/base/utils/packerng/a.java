package com.yy.base.utils.packerng;

import android.content.Context;
import com.yy.base.logger.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public interface a {

    /* JADX INFO: renamed from: com.yy.base.utils.packerng.a$a, reason: collision with other inner class name */
    public static final class C0850a {
        @NotNull
        public static String a(@NotNull a r1, @NotNull Context r2) {
            Intrinsics.checkNotNullParameter(r2, "context");
            String r3 = com.mcxiaoke.packer.helper.a.a(r2);     // Catch: Throwable -> L8
            if (r3 != null) goto L7;
            return "";
        L7:
            return r3;
        L8:
            th = move-exception;
            m.e("IPackNgWrap", th);
            return "";
        }
    }

    @NotNull
    String a(@NotNull Context r1);
}
