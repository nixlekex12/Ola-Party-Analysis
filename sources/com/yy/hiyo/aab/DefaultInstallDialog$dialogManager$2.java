package com.yy.hiyo.aab;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class DefaultInstallDialog$dialogManager$2 extends Lambda implements Function0<com.yy.framework.core.ui.dialog.frame.h> {
    final /* synthetic */ DefaultInstallDialog this$0;

    DefaultInstallDialog$dialogManager$2(DefaultInstallDialog r1) {
        this.this$0 = r1;
        super(0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final com.yy.framework.core.ui.dialog.frame.h invoke() {
        return new com.yy.framework.core.ui.dialog.frame.h(DefaultInstallDialog.f(this.this$0));
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ com.yy.framework.core.ui.dialog.frame.h invoke() {
        return invoke();
    }
}
