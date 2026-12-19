package com.yy.hiyo.mixmodule.feedback;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@Keep
public final class FeedbackService implements com.yy.appbase.service.r {
    public FeedbackService() {
    }

    public void reportBug(@NotNull com.yy.appbase.service.f r5) {
        Intrinsics.checkNotNullParameter(r5, "info");
        if (com.yy.base.utils.g.e() == false) goto L5;
    L8:
        com.yy.base.logger.m.l("FeedbackService", "reportBug info: " + r5, new Object[0]);
        com.yy.base.utils.m.l(Long.valueOf(System.currentTimeMillis()), com.yy.base.utils.xml.a.a("yyyy-MM-dd HH:mm:ss"));
        throw null;
    L5:
        if (com.yy.base.env.m.e == true) goto L8;
        com.yy.base.logger.m.d("FeedbackService", "reportBug: not in release env", new Object[0]);
    }
}
