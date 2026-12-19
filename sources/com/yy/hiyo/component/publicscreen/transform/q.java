package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.FamilyUpgradeMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class q extends d {

    @NotNull
    private final String a;

    public q() {
        this.a = "FamilyUpgradeMsgTransform";
    }

    private final void g(FamilyUpgradeMsg r6) {
        List<MsgSection> r0 = r6.getSections();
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
        if (r2 != null) goto L14;
    L17:
        if (r1 == false) goto L19;
        return;
    L19:
        com.yy.base.logger.m.l(this.a, "family upgrade content: " + r2, new Object[0]);
        JSONObject r4 = com.yy.base.utils.json.a.f(r2);
        String r5 = r4.optString("fid", "");
        int r7 = r4.optInt("lv", 0);
        Intrinsics.checkNotNullExpressionValue(r5, "familyId");
        r6.setFamilyId(r5);
        r6.setFamilyLevel(r7);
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
        FamilyUpgradeMsg r3 = new FamilyUpgradeMsg(r2);
        g(r3);
        return r3;
    }
}
