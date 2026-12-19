package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyGetLuckyBagMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class p extends d {

    @NotNull
    private final String a;

    public p() {
        this.a = "FamilyGetLuckyBagMsgTransform";
    }

    private final void g(FamilyGetLuckyBagMsg r7) {
        List<MsgSection> r0 = r7.getSections();
        boolean r1 = true;
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        return;
    L11:
        Intrinsics.checkNotNullExpressionValue(r0, "sections");
        String r2 = ((MsgSection) kotlin.collections.r.h0(r0)).getContent();
        com.yy.base.logger.m.l(this.a, "msg content: " + r2, new Object[0]);
        if (r2 != null) goto L14;
    L17:
        if (r1 == false) goto L19;
        return;
    L19:
        JSONObject r4 = com.yy.base.utils.json.a.f(r2);
        String r5 = r4.optString("bagId", "");
        long r6 = r4.optLong("amount", 0);
        r7.setValue("bagId", r5);
        r7.setValue("totalAmount", Long.valueOf(r6));
        return;
    L14:
        if (kotlin.text.h.C(r2) == true) goto L17;
        r1 = false;
        goto L17
    L5:
        if (r0.isEmpty() == true) goto L8;
        r3 = false;
        goto L9
    }

    @NotNull
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        FamilyGetLuckyBagMsg r3 = new FamilyGetLuckyBagMsg(r2);
        g(r3);
        return r3;
    }
}
