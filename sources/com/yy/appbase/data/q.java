package com.yy.appbase.data;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.nc;
import java.util.Locale;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class q {

    @NotNull
    public static final q a = null;

    static {
        a = new q();
    }

    private q() {
    }

    @JvmStatic
    @NotNull
    public static final String a(long r4) {
        if (r4 <= 0) goto L13;
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.UID_BELONG_SERVICE);
        if ((r1 instanceof nc) == false) goto L14;
        String r5 = ((nc) r1).a(r4);
        if (r5 == null) goto L15;
        String r6 = r5.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).toUpperCase(Locale.ROOT)");
        if (r6 != null) goto L12;
        return "";
    L12:
        return r6;
    L15:
        return "";
    L14:
        return "";
    L13:
        return "";
    }
}
