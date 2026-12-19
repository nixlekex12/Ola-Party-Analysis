package com.hago.android.discover.modules.match.matchtool.matchlist.screening;

import com.yy.yylite.commonbase.hiido.i;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
final class ScreeningPanel$checkShowLocationDialog$1$2 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function0<Unit> $next;

    ScreeningPanel$checkShowLocationDialog$1$2(Function0<Unit> r1) {
        this.$next = r1;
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
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60131780").e("galaxy_lbs_popup_click").p("trigger_timing", "2").p("position", "1"));
    }
}
