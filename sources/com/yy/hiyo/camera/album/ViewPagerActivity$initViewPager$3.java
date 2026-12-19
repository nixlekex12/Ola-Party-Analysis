package com.yy.hiyo.camera.album;

import android.os.Handler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes6.dex */
final class ViewPagerActivity$initViewPager$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ ViewPagerActivity this$0;

    ViewPagerActivity$initViewPager$3(ViewPagerActivity r1) {
        this.this$0 = r1;
        super(0);
    }

    public static /* synthetic */ void a(ViewPagerActivity r0) {
        invoke$lambda$0(r0);
    }

    private static final void invoke$lambda$0(ViewPagerActivity r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.e();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Handler r0 = new Handler();
        final ViewPagerActivity r1 = this.this$0;
        r0.postDelayed(new a0(r1), 500);
    }
}
