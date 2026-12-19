package com.yy.hiyo.channel.plugins.pickme.ui.dialog;

import android.app.Dialog;
import com.yy.base.memoryrecycle.views.YYImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class CPRuleHelperDialog$init$1$2 extends Lambda implements Function1<YYImageView, Unit> {
    final /* synthetic */ Dialog $dialog;

    CPRuleHelperDialog$init$1$2(Dialog r1) {
        this.$dialog = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(YYImageView r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull YYImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        Dialog r3 = this.$dialog;
        if (r3 == null) goto L6;
        r3.dismiss();
        return;
    }
}
