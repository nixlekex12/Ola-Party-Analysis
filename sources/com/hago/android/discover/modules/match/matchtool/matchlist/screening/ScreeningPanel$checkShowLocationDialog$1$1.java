package com.hago.android.discover.modules.match.matchtool.matchlist.screening;

import com.live.party.R;
import com.yy.base.utils.x0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
final class ScreeningPanel$checkShowLocationDialog$1$1 extends Lambda implements Function1<com.hago.android.discover.databinding.a, Unit> {
    public static final ScreeningPanel$checkShowLocationDialog$1$1 INSTANCE = null;

    static {
        INSTANCE = new ScreeningPanel$checkShowLocationDialog$1$1();
    }

    ScreeningPanel$checkShowLocationDialog$1$1() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(com.hago.android.discover.databinding.a r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull com.hago.android.discover.databinding.a r2) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        r2.g.setText(x0.k(R.string.new_discover_request_location_nearby_desc));
    }
}
