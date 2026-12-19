package com.yy.hiyo.bbs.bussiness.tag.topicsquare.squares;

import android.app.Activity;
import android.content.Context;
import com.yy.hiyo.bbs.base.bean.TagBean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class TagSquarePresenter$toCreateTag$1 extends Lambda implements Function1<TagBean, Unit> {
    final /* synthetic */ TagSquarePresenter this$0;

    TagSquarePresenter$toCreateTag$1(TagSquarePresenter r1) {
        this.this$0 = r1;
        super(1);
    }

    public static /* synthetic */ void a(TagSquarePresenter r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(TagSquarePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Context r2 = r1.getMvpContext().getContext();
        Intrinsics.f(r2, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) r2).onBackPressed();
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TagBean r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull TagBean r4) {
        Intrinsics.checkNotNullParameter(r4, "it");
        TagSquarePresenter.af(this.this$0).q(r4);
        TagSquarePresenter.bf(this.this$0, new Pair(null, r4));
        final TagSquarePresenter r5 = this.this$0;
        com.yy.base.taskexecutor.u.X(new a0(r5), 500);
    }
}
