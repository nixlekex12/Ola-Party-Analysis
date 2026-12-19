package com.yy.hiyo.channel.plugins.pickme.ui.dialog;

import android.app.Dialog;
import android.view.View;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class CPRuleHelperDialog$init$1$1 extends Lambda implements Function1<YYTextView, Unit> {
    final /* synthetic */ Dialog $dialog;
    final /* synthetic */ a this$0;

    CPRuleHelperDialog$init$1$1(a r1, Dialog r2) {
        this.$dialog = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(YYTextView r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull YYTextView r2) {
        Intrinsics.checkNotNullParameter(r2, "view");
        View.OnClickListener r0 = a.w(null);
        if (r0 == null) goto L5;
        r0.onClick(r2);
    L5:
        Dialog r3 = this.$dialog;
        if (r3 == null) goto L9;
        r3.dismiss();
        return;
    }
}
