package com.yy.hiyo.channel.base.utils;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.b8;
import com.yy.appbase.unifyconfig.config.uc;
import com.yy.appbase.unifyconfig.config.vc;
import com.yy.base.utils.p1;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class m {

    @NotNull
    public static final m a = null;

    static {
        a = new m();
    }

    private m() {
    }

    @NotNull
    public final String a(@Nullable String r7) {
        if (p1.E(r7) == false) goto L5;
        return "";
    L5:
        if (r7 == null) goto L22;
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.USER_NATION_FLAG);
        if ((r0 instanceof uc) == false) goto L9;
        uc r1 = (uc) r0;
    L10:
        if (r1 == null) goto L22;
        vc r2 = r1.a();
        if (r2 == null) goto L22;
        List<b8> r3 = r2.a();
        if (r3 == null) goto L22;
        Iterator<b8> r4 = r3.iterator();
    L17:
        if (r4.hasNext() == false) goto L22;
        b8 r5 = r4.next();
        String r6 = r5.a();
        Locale r8 = Locale.ROOT;
        String r9 = r6.toLowerCase(r8);
        Intrinsics.checkNotNullExpressionValue(r9, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        String r10 = r7.toLowerCase(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        if (Intrinsics.c(r9, r10) == false) goto L17;
        return r5.b();
    L9:
        r1 = null;
    L22:
        return "";
    }
}
