package com.yy.hiyo.user.profile.widget.profilesetting;

import com.yy.base.imageloader.view.RecycleImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
final class ProfileSettingPanel$initView$2 extends Lambda implements Function1<RecycleImageView, Unit> {
    final /* synthetic */ a this$0;

    ProfileSettingPanel$initView$2(a r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(RecycleImageView r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull RecycleImageView r2) {
        Intrinsics.checkNotNullParameter(r2, "it");
        a.U(this.this$0, 1);
    }
}
