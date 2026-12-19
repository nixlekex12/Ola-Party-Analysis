package com.yy.hiyo.matchlist;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.matchlistbase.matchsuccess.MatchSuccessItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.api.hmmatch.GetMatchHistoryResponse;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class MatchListService$getMatchHistory$1 extends Lambda implements Function1<GetMatchHistoryResponse, Unit> {
    final /* synthetic */ MatchListService this$0;

    MatchListService$getMatchHistory$1(MatchListService r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GetMatchHistoryResponse r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull GetMatchHistoryResponse r7) {
        Intrinsics.checkNotNullParameter(r7, CrashHianalyticsData.MESSAGE);
        com.yy.base.logger.m.l("MatchListService", "getMatchHistory message onSuccess", new Object[0]);
        ArrayList r0 = new ArrayList();
        List<GetMatchHistoryResponse.MatchItem> r8 = r7.history;
        Intrinsics.checkNotNullExpressionValue(r8, "message.history");
        MatchListService r1 = this.this$0;
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L10;
        GetMatchHistoryResponse.MatchItem r2 = (GetMatchHistoryResponse.MatchItem) r9.next();
        com.yy.hiyo.matchlistbase.user.a r3 = r1.i(r2.match_user);
        com.yy.hiyo.matchlistbase.user.a r4 = r1.i(r2.be_matched_user);
        if (r3 == null) goto L4;
        if (r4 == null) goto L4;
        MatchSuccessItem r5 = new MatchSuccessItem();
        r5.setMatchUser(r3);
        r5.setBeMatchUser(r4);
        Boolean r6 = r2.used_package;
        Intrinsics.checkNotNullExpressionValue(r6, "it.used_package");
        r5.setUsePay(r6.booleanValue());
        r0.add(r5);
        goto L4
    L10:
        if ((!r0.isEmpty()) == false) goto L20;
        MatchListService.d(this.this$0).getHistoryList().d(r0);
        return;
    }
}
