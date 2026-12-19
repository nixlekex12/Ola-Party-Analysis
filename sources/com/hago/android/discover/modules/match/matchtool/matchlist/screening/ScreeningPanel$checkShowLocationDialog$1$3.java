package com.hago.android.discover.modules.match.matchtool.matchlist.screening;

import com.yy.base.utils.d1;
import com.yy.yylite.commonbase.hiido.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes3.dex */
final class ScreeningPanel$checkShowLocationDialog$1$3 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $next;
    final /* synthetic */ Ref$IntRef $skipTimes;

    ScreeningPanel$checkShowLocationDialog$1$3(Function0<Unit> r1, Ref$IntRef r2) {
        this.$next = r1;
        this.$skipTimes = r2;
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.$next.invoke();
        Ref$IntRef r0 = this.$skipTimes;
        int r1 = r0.element + 1;
        r0.element = r1;
        d1.w("key_skip_location_permit_times", r1);
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131780").e("galaxy_lbs_popup_click").p("trigger_timing", "2").p("position", "2"));
    }
}
