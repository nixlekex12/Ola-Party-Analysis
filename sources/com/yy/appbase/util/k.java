package com.yy.appbase.util;

import androidx.annotation.WorkerThread;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.n5;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class k implements com.yy.yylite.commonbase.hiido.i.m {

    @NotNull
    private final String a;

    public k() {
        this.a = "HiidoInterceptor";
    }

    @Override // com.yy.yylite.commonbase.hiido.i.m
    @WorkerThread
    public boolean a(@NotNull com.yy.yylite.commonbase.hiido.a r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.HIIDO_EVENT_FILTER);
        if ((r0 instanceof n5) == false) goto L13;
        Map<String, String> r1 = r5.i();
        if (r1 == null) goto L14;
        String r2 = r1.get("function_id");
        if (r2 != null) goto L9;
        r2 = "";
    L9:
        n5 r3 = (n5) r0;
        Object r6 = r3.getValue(r3.a(r5.h(), r2));
        if ((r6 instanceof Boolean) == true) goto L12;
        return false;
    L12:
        return ((Boolean) r6).booleanValue();
    L14:
        return false;
    L13:
        return false;
    }
}
