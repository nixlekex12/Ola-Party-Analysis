package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PlanTicketMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.TicketContent;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class l extends d {
    public l() {
    }

    private final void g(PlanTicketMsg r3) {
        List<MsgSection> r0 = r3.getSections();
        Intrinsics.checkNotNullExpressionValue(r0, "sections");
        if ((!r0.isEmpty()) == false) goto L6;
        r3.setContent((TicketContent) com.yy.base.utils.json.a.j(r0.get(0).getContent(), TicketContent.class));
        return;
    }

    @NotNull
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        PlanTicketMsg r3 = new PlanTicketMsg(r2);
        g(r3);
        return r3;
    }
}
