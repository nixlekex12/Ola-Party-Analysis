package com.hago.android.discover;

import com.yy.base.utils.d1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
final class DiscoverTabModule$canReleasePage$2 extends Lambda implements Function0<Boolean> {
    public static final DiscoverTabModule$canReleasePage$2 INSTANCE = null;

    static {
        INSTANCE = new DiscoverTabModule$canReleasePage$2();
    }

    DiscoverTabModule$canReleasePage$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Boolean invoke() {
        if (com.yy.base.utils.g.e() == false) goto L13;
        int r0 = d1.l("page_auto_recycle_when_low_mem", 0);
        if (r0 == 3) goto L12;
        if (r0 == 2) goto L12;
        if (r0 == 0) goto L13;
        return Boolean.FALSE;
    L12:
        return Boolean.TRUE;
    L13:
        int r1 = d1.l("hometabrecycle", 0);
        if (r1 == 1) goto L20;
        if (r1 == 2) goto L20;
        if (r1 == 3) goto L20;
        return Boolean.FALSE;
    L20:
        return Boolean.TRUE;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Boolean invoke() {
        return invoke();
    }
}
