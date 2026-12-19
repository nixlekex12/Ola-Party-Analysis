package com.yy.hiyo.channel.module.recommend.v6.viewholder;

import android.view.View;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
final class BaseAnimatableVH$playSvgaTask$2 extends Lambda implements Function0<Runnable> {
    final /* synthetic */ View $itemView;
    final /* synthetic */ BaseAnimatableVH<T> this$0;

    BaseAnimatableVH$playSvgaTask$2(BaseAnimatableVH<T> r1, View r2) {
        this.this$0 = r1;
        this.$itemView = r2;
        super(0);
    }

    public static /* synthetic */ void a(BaseAnimatableVH r0, View r1) {
        invoke$lambda$0(r0, r1);
    }

    private static final void invoke$lambda$0(BaseAnimatableVH r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$itemView");
        if (r1.x() == true) goto L5;
        return;
    L5:
        if (r1.isViewHide() == false) goto L7;
        return;
    L7:
        if (r2.getParent() == null) goto L12;
        r1.z();
        return;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Runnable invoke() {
        return invoke2();
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Runnable invoke2() {
        final BaseAnimatableVH<T> r0 = this.this$0;
        final View r1 = this.$itemView;
        return new a(r0, r1);
    }
}
