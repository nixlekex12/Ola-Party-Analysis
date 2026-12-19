package com.yy.im.parse.item;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public class r0 extends com.yy.im.parse.a {
    private com.yy.im.parse.b a;

    public r0(com.yy.im.parse.b r1) {
        this.a = r1;
    }

    public static /* synthetic */ void b(String r0, String r1, com.yy.appbase.data.j r2, ArrayList r3) {
        c(r0, r1, r2, r3);
    }

    private static /* synthetic */ void c(String r4, String r5, com.yy.appbase.data.j r6, ArrayList r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        if (r7.size() <= 0) goto L29;
        Iterator r8 = r7.iterator();
    L7:
        if (r8.hasNext() == false) goto L30;
        ImMessageDBBean r0 = (ImMessageDBBean) r8.next();
        if (r0.getContentType() != 2) goto L7;
        if (r0.getMsgType() != 0) goto L7;
        String r1 = r0.getContent();
        if (r0.getStatus() == 3) goto L7;
        if (com.yy.base.utils.p1.k(r4, r1) == false) goto L7;
        r0.setStatus(3);
        r0.setViolatingMsg(r5);
        r6.U(r0, false);
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.r, r0));
        goto L7
    L30:
        return;
    }

    private void d(final String r3, final String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (TextUtils.isEmpty(r4) == false) goto L8;
        r4 = com.yy.base.utils.x0.k(R.string.tips_im_img_violating);
    L8:
        final com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) this.a.getServiceManager().U(com.yy.appbase.service.o.class)).Pk(ImMessageDBBean.class);
        if (r0 != null) goto L11;
        return;
    L11:
        r0.F(new q0(r3, r4, r0));
    }

    @Override // com.yy.im.parse.a
    @Nullable
    public com.yy.hiyo.im.base.data.f a(com.yy.hiyo.im.base.o r6) {
        JSONObject r1 = (JSONObject) com.yy.hiyo.im.p.c(r6).first;
        com.yy.hiyo.im.base.data.f r2 = com.yy.hiyo.im.base.data.f.F();
        JSONObject r3 = r1.optJSONObject("notify");
        if (r3 == null) goto L5;
        d(r3.optString("illegal_image"), r3.optString("violating_tips"));
    L5:
        String r4 = r6.h();
        if (TextUtils.isEmpty(r4) == false) goto L16;
    L14:
        return r2;
    L16:
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: JSONException -> L12
        String r7 = r5.optString("push_source");     // Catch: JSONException -> L12
        if (r5.has("display_front") == false) goto L10;
        boolean r0 = r5.optBoolean("display_front");     // Catch: JSONException -> L12
        this.a.a(r6, r7, r0);     // Catch: JSONException -> L12
    L15:
        goto L14
    L10:
        this.a.a(r6, r7, false);     // Catch: JSONException -> L12
    L12:
        e = move-exception;
        com.yy.base.logger.m.e("MsgInnerImImgIllegalNotify", e);
        goto L14
    }
}
