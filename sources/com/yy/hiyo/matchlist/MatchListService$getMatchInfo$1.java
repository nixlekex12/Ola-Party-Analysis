package com.yy.hiyo.matchlist;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.yy.hiyo.matchlistbase.MatchInfoData;
import com.yy.hiyo.matchlistbase.card.MatchModuleCard;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.ymicro.api.hmmatch.GetMatchInfoResponse;
import net.ihago.ymicro.api.hmmatch.MatchCard;
import net.ihago.ymicro.api.hmmatch.MatchType;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class MatchListService$getMatchInfo$1 extends Lambda implements Function1<GetMatchInfoResponse, Unit> {
    final /* synthetic */ MatchListService this$0;

    MatchListService$getMatchInfo$1(MatchListService r1) {
        this.this$0 = r1;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(GetMatchInfoResponse r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull GetMatchInfoResponse r9) {
        Intrinsics.checkNotNullParameter(r9, CrashHianalyticsData.MESSAGE);
        MatchInfoData r0 = MatchListService.d(this.this$0);
        Boolean r1 = r9.has_auth;
        Intrinsics.checkNotNullExpressionValue(r1, "message.has_auth");
        r0.setNewDiscoverAuth(r1.booleanValue());
        List<MatchCard> r2 = r9.match_list;
        Intrinsics.checkNotNullExpressionValue(r2, "message.match_list");
        MatchListService r3 = this.this$0;
        Iterator<T> r4 = r2.iterator();
    L4:
        if (r4.hasNext() == false) goto L36;
        MatchCard r5 = (MatchCard) r4.next();
        Integer r6 = r5.match_type;
        int r7 = MatchType.MATCH_TYPE_SOUL.getValue();
        if (r6 != null) goto L9;
    L12:
        int r8 = MatchType.MATCH_TYPE_NEARBY.getValue();
        if (r6 != null) goto L16;
    L18:
        int r10 = MatchType.MATCH_TYPE_VOICE.getValue();
        if (r6 != null) goto L22;
    L24:
        int r11 = MatchType.MATCH_TYPE_DRIFT.getValue();
        if (r6 != null) goto L28;
    L30:
        int r12 = MatchType.Match_TYPE_MASK.getValue();
        if (r6 == null) goto L4;
        if (r6.intValue() != r12) goto L4;
        MatchModuleCard r13 = MatchListService.d(r3).getMaskMatchCard();
    L11:
        Intrinsics.checkNotNullExpressionValue(r5, "it");
        MatchListService.e(r3, r13, r5);
        goto L4
    L28:
        if (r6.intValue() != r11) goto L30;
        r13 = MatchListService.d(r3).getDriftMatchCard();
        goto L11
    L22:
        if (r6.intValue() != r10) goto L24;
        r13 = MatchListService.d(r3).getSecretMatchCard();
        goto L11
    L16:
        if (r6.intValue() != r8) goto L18;
        r13 = MatchListService.d(r3).getNearbyMatchCard();
        goto L11
    L9:
        if (r6.intValue() != r7) goto L12;
        r13 = MatchListService.d(r3).getSoulMatchCard();
        goto L11
    L36:
        MatchListService r14 = this.this$0;
        List<MatchCard> r15 = r9.match_list;
        Intrinsics.checkNotNullExpressionValue(r15, "message.match_list");
        MatchListService.h(r14, r15);
    }
}
