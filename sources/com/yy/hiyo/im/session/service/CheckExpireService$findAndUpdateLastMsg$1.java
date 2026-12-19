package com.yy.hiyo.im.session.service;

import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.j;
import com.yy.base.logger.m;
import com.yy.hiyo.im.session.model.ChatSession;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
final class CheckExpireService$findAndUpdateLastMsg$1 extends Lambda implements Function2<ChatSession<?>, ImMessageDBBean, Unit> {
    final /* synthetic */ Function1<ImMessageDBBean, Unit> $delete;
    final /* synthetic */ List<ImMessageDBBean> $expired;
    final /* synthetic */ Function2<ChatSession<?>, ImMessageDBBean, Unit> $update;
    final /* synthetic */ CheckExpireService this$0;

    /* JADX WARN: Multi-variable type inference failed */
    CheckExpireService$findAndUpdateLastMsg$1(CheckExpireService r1, Function1<? super ImMessageDBBean, Unit> r2, Function2<? super ChatSession<?>, ? super ImMessageDBBean, Unit> r3, List<? extends ImMessageDBBean> r4) {
        this.this$0 = r1;
        this.$delete = r2;
        this.$update = r3;
        this.$expired = r4;
        super(2);
    }

    public static /* synthetic */ void a(Function1 r0, ImMessageDBBean r1, Function2 r2, ChatSession r3, List r4, CheckExpireService r5, ArrayList r6) {
        invoke$lambda$2(r0, r1, r2, r3, r4, r5, r6);
    }

    private static final void invoke$lambda$2(Function1 r6, ImMessageDBBean r7, Function2 r8, ChatSession r9, final List r10, CheckExpireService r11, ArrayList r12) {
        Intrinsics.checkNotNullParameter(r6, "$delete");
        Intrinsics.checkNotNullParameter(r7, "$last");
        Intrinsics.checkNotNullParameter(r8, "$update");
        Intrinsics.checkNotNullParameter(r9, "$chatSession");
        Intrinsics.checkNotNullParameter(r10, "$expired");
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Function1<ImMessageDBBean, Boolean> r0 = new CheckExpireService$findAndUpdateLastMsg$1$1$isExpired$1(r10);
        Intrinsics.checkNotNullExpressionValue(r12, "list");
        List r13 = r.e0(r12);
        ArrayList r14 = new ArrayList();
        Iterator r15 = r13.iterator();
    L3:
        boolean r2 = false;
        if (r15.hasNext() == false) goto L14;
        Object r1 = r15.next();
        ImMessageDBBean r3 = (ImMessageDBBean) r1;
        if (Intrinsics.c(r3.getSessionId(), r7.getSessionId()) == true) goto L8;
    L12:
        if (r2 == false) goto L3;
        r14.add(r1);
        goto L3
    L8:
        if (CheckExpireService.e(r11, r3, r7) == true) goto L12;
        if (r0.invoke(r3).booleanValue() == true) goto L12;
        r2 = true;
        goto L12
    L14:
        Iterator r16 = r14.iterator();
        if (r16.hasNext() == true) goto L17;
        Object r17 = null;
    L27:
        ImMessageDBBean r18 = (ImMessageDBBean) r17;
        if (r18 != null) goto L30;
        r6.invoke(r7);     // Catch: Exception -> L32
    L35:
        return;
    L30:
        r8.invoke(r9, r18);     // Catch: Exception -> L32
    L32:
        e = move-exception;
        m.c("CheckExpireService", "findAndUpdateLastMsg", e, new Object[0]);
        return;
    L17:
        Object r19 = r16.next();
        if (r16.hasNext() == true) goto L20;
    L19:
        r17 = r19;
        goto L27
    L20:
        long r4 = ((ImMessageDBBean) r19).getSendTime();
    L21:
        Object r110 = r16.next();
        long r5 = ((ImMessageDBBean) r110).getSendTime();
        if (r4 >= r5) goto L25;
        r19 = r110;
        r4 = r5;
    L25:
        if (r16.hasNext() == true) goto L21;
        goto L19
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(ChatSession<?> r1, ImMessageDBBean r2) {
        invoke2(r1, r2);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull final ChatSession<?> r10, @NotNull final ImMessageDBBean r11) {
        Intrinsics.checkNotNullParameter(r10, "chatSession");
        Intrinsics.checkNotNullParameter(r11, "last");
        j r0 = CheckExpireService.c(this.this$0);
        if (r0 == null) goto L6;
        final Function1<ImMessageDBBean, Unit> r2 = this.$delete;
        final Function2<ChatSession<?>, ImMessageDBBean, Unit> r4 = this.$update;
        final List<ImMessageDBBean> r6 = this.$expired;
        final CheckExpireService r7 = this.this$0;
        r0.F(new b(r2, r11, r4, r10, r6, r7));
        return;
    }
}
