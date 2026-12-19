package com.yy.hiyo.component.publicscreen.transform;

import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyCallMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class m extends d {

    @NotNull
    private final String a;

    public m() {
        this.a = "FamilyCallMsgTransform";
    }

    private final void g(FamilyCallMsg r14) {
        List<MsgSection> r0 = r14.getSections();
        boolean r1 = false;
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
    L15:
        r1 = true;
    L16:
        if (r1 == false) goto L18;
        return;
    L18:
        JSONObject r4 = com.yy.base.utils.json.a.f(r2);
        String r5 = r4.optString("roomId", "");
        String r6 = r4.optString("owner_avatar", "");
        String r7 = r4.optString("owner_nick", "");
        String r8 = r4.optString("desc", "");
        long r11 = r4.optLong("start_time", 0);
        long r9 = r4.optLong("end_time", 0);
        String r10 = r4.optString("fid", "");
        Intrinsics.checkNotNullExpressionValue(r5, "roomId");
        r14.setRoomId(r5);
        Intrinsics.checkNotNullExpressionValue(r6, "ownerAvatar");
        r14.setOwnerAvatar(r6);
        Intrinsics.checkNotNullExpressionValue(r7, "ownerNick");
        r14.setOwnerNick(r7);
        Intrinsics.checkNotNullExpressionValue(r8, "desc");
        r14.setDesc(r8);
        r14.setStartTime(r11);
        r14.setEndTime(r9);
        Intrinsics.checkNotNullExpressionValue(r10, "fid");
        r14.setFid(r10);
        return;
    L14:
        if (kotlin.text.h.C(r2) == false) goto L16;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r3 = false;
        goto L9
    }

    @NotNull
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        FamilyCallMsg r3 = new FamilyCallMsg(r2);
        g(r3);
        return r3;
    }
}
