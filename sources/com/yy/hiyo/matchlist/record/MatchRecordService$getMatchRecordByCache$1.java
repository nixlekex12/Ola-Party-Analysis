package com.yy.hiyo.matchlist.record;

import com.yy.appbase.data.MatchRecord;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
final class MatchRecordService$getMatchRecordByCache$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ MatchRecord $record;
    final /* synthetic */ MatchRecordService this$0;

    MatchRecordService$getMatchRecordByCache$1(MatchRecord r1, MatchRecordService r2) {
        this.$record = r1;
        this.this$0 = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean r1) {
        invoke(r1.booleanValue());
        return Unit.a;
    }

    public final void invoke(boolean r5) {
        if (this.$record.isMatch() == false) goto L5;
        return;
    L5:
        if ((System.currentTimeMillis() - MatchRecordService.c(this.this$0)) <= 2000) goto L9;
        MatchRecordService.d(this.this$0);
        return;
    }
}
