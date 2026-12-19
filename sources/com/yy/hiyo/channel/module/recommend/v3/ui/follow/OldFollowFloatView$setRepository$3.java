package com.yy.hiyo.channel.module.recommend.v3.ui.follow;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
final class OldFollowFloatView$setRepository$3 extends Lambda implements Function1<com.yy.hiyo.channel.module.recommend.base.j, Unit> {
    final /* synthetic */ OldFollowFloatView this$0;

    public static final class a implements com.yy.appbase.common.e<Boolean> {
        final /* synthetic */ OldFollowFloatView a;

        a(OldFollowFloatView r1) {
            this.a = r1;
        }

        public void a(@Nullable Boolean r2) {
            OldFollowFloatView.wc(this.a).e(com.yy.appbase.extension.a.a(r2));
            OldFollowFloatView r3 = this.a;
            OldFollowFloatView.pc(r3, OldFollowFloatView.wc(r3));
        }

        @Override // com.yy.appbase.common.e
        public /* bridge */ /* synthetic */ void onResult(Boolean r1) {
            a(r1);
        }
    }

    OldFollowFloatView$setRepository$3(OldFollowFloatView r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(com.yy.hiyo.channel.module.recommend.base.j r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull com.yy.hiyo.channel.module.recommend.base.j r3) {
        Intrinsics.checkNotNullParameter(r3, "$this$serviceOf");
        r3.Y6(new a(this.this$0));
    }
}
