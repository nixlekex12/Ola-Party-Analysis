package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeStateMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class h extends d {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public h() {
    }

    private final void g(String r9, ChallengeStateMsg r10) {
        List<MsgSection> r11 = r10.getSections();
        if (r11 != null) goto L5;
        return;
    L5:
        if ((!r11.isEmpty()) == false) goto L30;
        Iterator<MsgSection> r12 = r11.iterator();
    L8:
        if (r12.hasNext() == false) goto L31;
        MsgSection r0 = r12.next();
        if (r0.getType() != IMSecType.IST_CLG_STATECHANGE.getValue()) goto L11;
        String r1 = r0.getContent();
        com.yy.base.logger.m.l("ChallengeStateTransform", "hide sys msg content:%s", new Object[]{r1});
        JSONObject r2 = com.yy.base.utils.json.a.f(r1);     // Catch: JSONException -> L18
        r10.setCUid(r2.optLong("c_uid"));     // Catch: JSONException -> L18
        String r3 = r2.optString("team_id");     // Catch: JSONException -> L18
        Intrinsics.checkNotNullExpressionValue(r3, "jsonObject.optString(\"team_id\")");     // Catch: JSONException -> L18
        r10.setTeamId(r3);     // Catch: JSONException -> L18
        String r4 = r2.optString("card_id");     // Catch: JSONException -> L18
        Intrinsics.checkNotNullExpressionValue(r4, "jsonObject.optString(\"card_id\")");     // Catch: JSONException -> L18
        r10.setCardId(r4);     // Catch: JSONException -> L18
        r10.setChallengeState(r2.optInt("c_state", 0));     // Catch: JSONException -> L18
        long r5 = r10.getCUid();     // Catch: JSONException -> L18
        com.yy.appbase.kvomodule.module.c r6 = (com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class);     // Catch: JSONException -> L18
        if (r6 == null) goto L8;
        r6.p(r5, null);     // Catch: JSONException -> L18
    L18:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("ChallengeStateTransform", "parse hide msg exception!!!content:%s", new Object[]{r1});
        goto L8
    L11:
        com.yy.base.logger.m.l("ChallengeStateTransform", "type is not withdraw!!!", new Object[0]);
        return;
    L31:
        return;
    }

    @NotNull
    public BaseImMsg f(@Nullable String r2, @Nullable BaseImMsg r3) {
        ChallengeStateMsg r0 = new ChallengeStateMsg(r3);
        g(r2, r0);
        return r0;
    }
}
