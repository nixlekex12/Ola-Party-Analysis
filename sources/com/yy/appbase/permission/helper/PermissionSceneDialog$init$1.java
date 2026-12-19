package com.yy.appbase.permission.helper;

import android.app.Dialog;
import com.yy.base.memoryrecycle.views.YYImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
final class PermissionSceneDialog$init$1 extends Lambda implements Function1<YYImageView, Unit> {
    final /* synthetic */ Dialog $dialog;
    final /* synthetic */ h this$0;

    PermissionSceneDialog$init$1(h r1, Dialog r2) {
        this.$dialog = r2;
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
        throw null;
    }
}
