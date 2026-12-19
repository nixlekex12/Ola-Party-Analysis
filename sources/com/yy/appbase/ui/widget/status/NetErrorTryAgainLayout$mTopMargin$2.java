package com.yy.appbase.ui.widget.status;

import com.yy.base.g;
import com.yy.base.utils.w0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class NetErrorTryAgainLayout$mTopMargin$2 extends Lambda implements Function0<Integer> {
    public static final NetErrorTryAgainLayout$mTopMargin$2 INSTANCE = null;

    static {
        INSTANCE = new NetErrorTryAgainLayout$mTopMargin$2();
    }

    NetErrorTryAgainLayout$mTopMargin$2() {
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final Integer invoke() {
        return Integer.valueOf((int) (((double) w0.g(g.b)) * 0.1d));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Integer invoke() {
        return invoke();
    }
}
