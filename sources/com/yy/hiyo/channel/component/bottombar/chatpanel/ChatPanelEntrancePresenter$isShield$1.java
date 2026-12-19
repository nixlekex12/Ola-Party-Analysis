package com.yy.hiyo.channel.component.bottombar.chatpanel;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.s1;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
final class ChatPanelEntrancePresenter$isShield$1 extends Lambda implements Function1<Map<Long, Long>, Unit> {
    final /* synthetic */ ImMessageDBBean $bean;
    final /* synthetic */ Function1<Boolean, Unit> $callback;

    /* JADX WARN: Multi-variable type inference failed */
    ChatPanelEntrancePresenter$isShield$1(Function1<? super Boolean, Unit> r1, ImMessageDBBean r2) {
        this.$callback = r1;
        this.$bean = r2;
        super(1);
    }

    public static /* synthetic */ void a(Function1 r0, Map r1, ImMessageDBBean r2) {
        invoke$lambda$0(r0, r1, r2);
    }

    private static final void invoke$lambda$0(Function1 r4, Map r5, ImMessageDBBean r6) {
        Intrinsics.checkNotNullParameter(r4, "$callback");
        Intrinsics.checkNotNullParameter(r5, "$map");
        Intrinsics.checkNotNullParameter(r6, "$bean");
        long r0 = System.currentTimeMillis();
        Long r7 = (Long) r5.get(Long.valueOf(r6.getUid()));
        if (r7 == null) goto L5;
        long r8 = r7.longValue();
    L6:
        r4.invoke(Boolean.valueOf(s1.r(r0, r8)));
        return;
    L5:
        r8 = 0;
        goto L6
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Map<Long, Long> r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull final Map<Long, Long> r4) {
        Intrinsics.checkNotNullParameter(r4, "map");
        final Function1<Boolean, Unit> r0 = this.$callback;
        final ImMessageDBBean r1 = this.$bean;
        u.W(new b(r0, r4, r1));
    }
}
