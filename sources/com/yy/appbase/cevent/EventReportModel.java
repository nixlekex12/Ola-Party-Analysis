package com.yy.appbase.cevent;

import com.yy.weight.extensions.k;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.money.api.cevent.BatchPublishRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class EventReportModel {
    public EventReportModel() {
    }

    public final void a(@NotNull final a r2) {
        Intrinsics.checkNotNullParameter(r2, "event");
        k.u(this, new EventReportModel$reportEvent$1(r2));
    }

    public final void b(@NotNull final ArrayList<a> r2, @Nullable final Function1<? super BatchPublishRes, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "eventList");
        k.u(this, new EventReportModel$reportEvent$2(r2, r3));
    }
}
