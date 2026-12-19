package com.yy.im.parse.item;

import android.text.TextUtils;
import android.util.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
public final class q extends com.yy.im.parse.a {

    @NotNull
    private final com.yy.im.parse.b a;

    public q(@NotNull com.yy.im.parse.b r2) {
        Intrinsics.checkNotNullParameter(r2, "ctrlCallback");
        this.a = r2;
    }

    @Override // com.yy.im.parse.a
    @Nullable
    protected com.yy.hiyo.im.base.data.f a(@NotNull com.yy.hiyo.im.base.o r10) {
        Intrinsics.checkNotNullParameter(r10, "item");
        Pair<JSONObject, JSONObject> r1 = com.yy.hiyo.im.p.c(r10);
        JSONObject r2 = ((JSONObject) r1.first).optJSONObject("notify");
        if (r2 != null) goto L6;
        com.yy.base.logger.m.d("IImMsgParse", "format is incorrect, notify is null. contentToPayload: " + r1, new Object[0]);
        return null;
    L6:
        r2.put("postid", r10.m());
        r2.put("ts", r10.l() / 1000);
        com.yy.base.logger.m.l("IImMsgParse", "msg " + r1, new Object[0]);
        com.yy.hiyo.im.base.data.f r3 = com.yy.hiyo.im.base.data.f.F().k(r2.toString()).j(r10.l()).z0(r10.l()).y0(false);
        String r4 = r10.m();
        Intrinsics.checkNotNullExpressionValue(r4, "item.seq");
        com.yy.hiyo.im.base.data.f r5 = r3.D(Long.parseLong(r4)).B0(r10.n()).E(42).K0(r10.b());
        String r6 = r10.h();
    L14:
        e = move-exception;
        com.yy.base.logger.m.d("IImMsgParse", "MsgInnerBbsNotice error:%s", new Object[]{r6});
        com.yy.base.logger.m.e("IImMsgParse", e);
    L17:
        if (com.yy.im.utils.a.a() == false) goto L19;
        com.yy.im.utils.a.b(false);
    L19:
        return r5;
    L8:
        if (TextUtils.isEmpty(r6) == true) goto L20;
        JSONObject r7 = com.yy.base.utils.json.a.f(r6);     // Catch: JSONException -> L14
        String r8 = r7.optString("push_source");     // Catch: JSONException -> L14
        if (r7.has("display_front") == false) goto L12;
        this.a.a(r10, r8, r7.optBoolean("display_front"));     // Catch: JSONException -> L14
        goto L20
    L12:
        this.a.a(r10, r8, false);     // Catch: JSONException -> L14
    L20:
        goto L17
    }
}
