package com.hago.android.discover.modules.match.matchtool.mask;

import android.content.Context;
import com.yy.framework.core.ui.dialog.frame.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
final class MaskMatchPresenter$dialogManager$2 extends Lambda implements Function0<h> {
    final /* synthetic */ e this$0;

    MaskMatchPresenter$dialogManager$2(e r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final h invoke() {
        f r1 = e.n(this.this$0);
        if (r1 == null) goto L5;
        Context r2 = r1.getContext();
    L7:
        return new h(r2);
    L5:
        r2 = null;
        goto L7
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ h invoke() {
        return invoke();
    }
}
