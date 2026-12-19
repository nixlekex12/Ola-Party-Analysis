package com.yy.hiyo.component.publicscreen.publicscreen;

import com.yy.base.taskexecutor.u;
import com.yy.hiyo.mvp.base.callback.n;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes5.dex */
final class PublicScreenTranslatePresenter$postGuideMsg$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ PublicScreenTranslatePresenter this$0;

    PublicScreenTranslatePresenter$postGuideMsg$1(PublicScreenTranslatePresenter r1) {
        this.this$0 = r1;
        super(1);
    }

    public static /* synthetic */ void a(PublicScreenTranslatePresenter r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(PublicScreenTranslatePresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        PublicScreenTranslatePresenter.jf(r1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r3) {
        if (r3 == false) goto L5;
        final PublicScreenTranslatePresenter r4 = this.this$0;
        u.X(n.f(r4, new a(r4)), PublicScreenTranslatePresenter.kf(this.this$0));
        return;
    }
}
