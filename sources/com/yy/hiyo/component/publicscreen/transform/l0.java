package com.yy.hiyo.component.publicscreen.transform;

import com.yy.appbase.data.FaceDbBean;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.BigFaceMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class l0 extends d {
    public l0() {
    }

    private final void g(BigFaceMsg r9) {
        if (r9 == null) goto L4;
        List<MsgSection> r0 = r9.getSections();
    L5:
        boolean r1 = true;
        int r2 = 0;
        if (r0 != null) goto L8;
    L10:
        r1 = false;
    L11:
        if (r1 == false) goto L22;
        JSONObject r3 = com.yy.base.utils.json.a.f(r0.get(0).getContent());
        r9.setFaceId(r3.optString("faceId"));
        FaceDbBean r4 = new FaceDbBean();
        r4.setFaceId(r9.getFaceId());
        JSONArray r5 = r3.optJSONArray("randoms");
        if (r5 == null) goto L17;
        int r6 = r5.length();
        int r7 = 0;
    L15:
        if (r7 >= r6) goto L17;
        r4.getRandoms().add((FaceDbBean.a) com.yy.base.utils.json.a.j(r5.getString(r7), FaceDbBean.a.class));
        r7 = r7 + 1;
    L17:
        JSONArray r8 = com.yy.base.utils.json.a.f(r0.get(0).getExtention()).optJSONArray("result");
        if (r8 == null) goto L25;
        int r10 = r8.length();
    L20:
        if (r2 >= r10) goto L26;
        r9.getResult().add((FaceDbBean.b) com.yy.base.utils.json.a.j(r8.getString(r2), FaceDbBean.b.class));
        r2 = r2 + 1;
        goto L20
    L26:
        return;
    L25:
        return;
    L22:
        return;
    L8:
        if ((!r0.isEmpty()) != true) goto L10;
    L4:
        r0 = null;
        goto L5
    }

    @NotNull
    public BaseImMsg f(@Nullable String r1, @Nullable BaseImMsg r2) {
        Intrinsics.e(r2);
        BigFaceMsg r3 = new BigFaceMsg(r2);
        g(r3);
        return r3;
    }
}
