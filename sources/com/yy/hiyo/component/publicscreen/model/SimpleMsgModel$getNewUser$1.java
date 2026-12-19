package com.yy.hiyo.component.publicscreen.model;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.logger.m;
import com.yy.base.utils.i;
import com.yy.hiyo.component.publicscreen.callback.c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.h;
import net.ihago.money.api.newcomerguide.LabelInfo;
import net.ihago.money.api.newcomerguide.NewComerEnterRoomRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
final class SimpleMsgModel$getNewUser$1 extends Lambda implements Function1<NewComerEnterRoomRes, Unit> {
    final /* synthetic */ c $callback;
    final /* synthetic */ SimpleMsgModel this$0;

    SimpleMsgModel$getNewUser$1(SimpleMsgModel r1, c r2) {
        this.this$0 = r1;
        this.$callback = r2;
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NewComerEnterRoomRes r1) {
        invoke2(r1);
        return Unit.a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull NewComerEnterRoomRes r20) {
        Intrinsics.checkNotNullParameter(r20, "res");
        StringBuilder r2 = new StringBuilder();
        r2.append("getNewUser, onResponse, isNewComer=");
        Long r3 = r20.is_new_comer;
        if (r3 != null) goto L6;
    L8:
        boolean r4 = false;
    L9:
        r2.append(r4);
        r2.append(", is_white_user ");
        r2.append(r20.is_white_user);
        r2.append(", label_id ");
        r2.append(r20.label_id);
        r2.append(", label_list ");
        r2.append(r20.label_list.size());
        m.l("SimpleMsgModel", r2.toString(), new Object[0]);
        this.this$0.getData().setMeInWhiteList(com.yy.appbase.extension.a.a(r20.is_white_user));
        com.yy.base.event.kvo.list.a<b> r5 = this.this$0.getData().getLabels();
        List<LabelInfo> r6 = r20.label_list;
        if (r6 != null) goto L12;
        r6 = r.m();
    L12:
        ArrayList r8 = new ArrayList(r.w(r6, 10));
        Iterator<T> r7 = r6.iterator();
    L13:
        String r10 = null;
        String r11 = "";
        if (r7.hasNext() == false) goto L36;
        LabelInfo r9 = (LabelInfo) r7.next();
        long r13 = CommonExtensionsKt.p(r9.label_id);
        String r12 = r9.label_text;
        if (r12 != null) goto L18;
        String r16 = "";
    L19:
        String r14 = r9.toast_msg;
        if (r14 != null) goto L22;
        String r17 = "";
    L23:
        String r15 = r9.label_icon;
        if (r15 != null) goto L26;
        String r18 = "";
    L27:
        String r19 = r9.text_color;
        if (r19 == null) goto L32;
        r11 = r19;
    L32:
        if (h.P(r11, "#", false, 2, null) == false) goto L34;
        String r21 = r9.text_color;
    L35:
        r8.add(new b(r13, r16, r17, r18, i.f(r21, -1)));
        goto L13
    L34:
        r21 = '#' + r9.text_color;
        goto L35
    L26:
        r18 = r15;
        goto L27
    L22:
        r17 = r14;
        goto L23
    L18:
        r16 = r12;
        goto L19
    L36:
        r5.d(r8);
        this.this$0.getData().setDataChangedFlag(System.currentTimeMillis());
        c r22 = this.$callback;
        if (r22 == null) goto L56;
        Long r23 = r20.is_new_comer;
        if (r23 != null) goto L42;
    L44:
        boolean r24 = false;
    L45:
        Long r25 = r20.label_id;
        if (r25 == null) goto L48;
        r10 = String.valueOf(r25);
    L48:
        if (r10 == null) goto L51;
        r11 = r10;
    L51:
        Boolean r1 = r20.is_white_user;
        Intrinsics.checkNotNullExpressionValue(r1, "res.is_white_user");
        r22.a(r24, r11, r1.booleanValue(), this.this$0.getData().getLabels());
        return;
    L42:
        if (r23.longValue() != 1) goto L44;
        r24 = true;
        goto L45
    L56:
        return;
    L6:
        if (r3.longValue() != 1) goto L8;
        r4 = true;
        goto L9
    }
}
