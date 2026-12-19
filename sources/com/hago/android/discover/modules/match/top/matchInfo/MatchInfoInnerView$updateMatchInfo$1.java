package com.hago.android.discover.modules.match.top.matchInfo;

import android.text.Spannable;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
final class MatchInfoInnerView$updateMatchInfo$1 extends Lambda implements Function1<Spannable, Unit> {
    final /* synthetic */ a this$0;

    MatchInfoInnerView$updateMatchInfo$1(a r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Spannable r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull Spannable r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        a.r3(this.this$0);
        throw null;
    }
}
