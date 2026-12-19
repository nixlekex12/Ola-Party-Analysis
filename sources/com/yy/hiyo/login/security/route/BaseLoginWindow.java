package com.yy.hiyo.login.security.route;

import android.annotation.SuppressLint;
import com.yy.appbase.service.EmptyWindow;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.d;
import com.yy.appbase.service.h;
import com.yy.framework.core.m;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SuppressLint({"ViewConstructor"})
@SourceDebugExtension
public class BaseLoginWindow extends EmptyWindow implements b {
    public BaseLoginWindow(@NotNull String r2, @NotNull m r3, @Nullable Integer r4, @NotNull d r5) {
        Intrinsics.checkNotNullParameter(r2, "name");
        Intrinsics.checkNotNullParameter(r3, "env");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r2, r3, r4, r5);
    }

    public /* synthetic */ BaseLoginWindow(String r1, m r2, Integer r3, d r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 2) == 0) goto L6;
        r2 = ((h) ServiceManagerProxy.getService(h.class)).mN();
    L6:
        if ((r5 & 4) == 0) goto L9;
        r3 = -1;
    L9:
        if ((r5 & 8) == 0) goto L11;
        r4 = new d(r2);
    L11:
        this(r1, r2, r3, r4);
    }
}
