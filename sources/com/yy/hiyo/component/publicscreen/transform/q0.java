package com.yy.hiyo.component.publicscreen.transform;

import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.RobotSystemMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class q0 extends d {
    public q0() {
    }

    private final void g(String r14, RobotSystemMsg r15) {
        List<MsgSection> r1 = r15.getSections();
        if (r1 != null) goto L5;
        return;
    L5:
        if ((!r1.isEmpty()) == true) goto L40;
        return;
    L40:
        Iterator<MsgSection> r2 = r1.iterator();     // Catch: JSONException -> L37
    L8:
        if (r2.hasNext() == false) goto L47;
        String r4 = r2.next().getContent();     // Catch: JSONException -> L37
        com.yy.base.logger.m.l("RobotSystemMsgTransform", "hide sys msg content:%s", new Object[]{r4});     // Catch: JSONException -> L37
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: JSONException -> L37
        String r6 = r5.optString("text", "");     // Catch: JSONException -> L37
        long r7 = r5.optLong("uid", 0);     // Catch: JSONException -> L37
        Intrinsics.checkNotNullExpressionValue(r6, "appendText");     // Catch: JSONException -> L37
        if (r6.length() <= 0) goto L13;
        boolean r8 = true;
    L14:
        if (r8 == false) goto L32;
        String r9 = com.yy.base.utils.x0.k(R.string.short_tips_mic_up_my_chance);     // Catch: JSONException -> L37
        if (r7 != com.yy.appbase.account.b.n()) goto L18;
        r6 = r9 + ' ' + r6;     // Catch: JSONException -> L37
    L31:
        r15.text = r6;     // Catch: JSONException -> L37
        goto L32
    L18:
        com.yy.appbase.service.g0 r10 = (com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class);     // Catch: JSONException -> L37
        String r11 = null;
        if (r10 == null) goto L21;
        UserInfoKS r12 = r10.u3(r7);     // Catch: JSONException -> L37
    L22:
        if (r12 == null) goto L24;
        String r13 = r12.nick;     // Catch: JSONException -> L37
    L26:
        if (CommonExtensionsKt.k(r13) == false) goto L31;
        StringBuilder r16 = new StringBuilder();     // Catch: JSONException -> L37
        if (r12 == null) goto L30;
        r11 = r12.nick;     // Catch: JSONException -> L37
    L30:
        r16.append(r11);     // Catch: JSONException -> L37
        r16.append(' ');     // Catch: JSONException -> L37
        r16.append(r6);     // Catch: JSONException -> L37
        r6 = r16.toString();     // Catch: JSONException -> L37
        goto L31
    L24:
        r13 = null;
        goto L26
    L21:
        r12 = null;
    L32:
        com.yy.framework.core.y r17 = com.yy.framework.core.y.a(com.yy.appbase.notify.a.a0);     // Catch: JSONException -> L37
        Intrinsics.checkNotNullExpressionValue(r17, "obtain(NotificationIdDef…NNEL_ROBOT_STATUS_CHANGE)");     // Catch: JSONException -> L37
        JSONObject r18 = r5.optJSONObject("robotIns");     // Catch: JSONException -> L37
        if (r18 == null) goto L35;
        com.yy.hiyo.channel.base.bean.r r19 = new com.yy.hiyo.channel.base.bean.r();     // Catch: JSONException -> L37
        r19.a = r18.optString("Tid", "");     // Catch: JSONException -> L37
        r19.c = r18.optString("Name", "");     // Catch: JSONException -> L37
        r19.d = r18.optString("Desc", "");     // Catch: JSONException -> L37
        r19.j = r18.optString("Cid", "");     // Catch: JSONException -> L37
        r19.g = r18.optString("InsID", "");     // Catch: JSONException -> L37
        r19.e = r18.optString("Avatar", "");     // Catch: JSONException -> L37
        r17.b = r19;     // Catch: JSONException -> L37
    L35:
        com.yy.framework.core.z.i().l(r17);     // Catch: JSONException -> L37
        goto L8
    L13:
        r8 = false;
        goto L14
    L47:
        return;
    L37:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("RobotSystemMsgTransform", "parse hide msg exception!!!content", new Object[0]);
    }

    @NotNull
    public BaseImMsg f(@Nullable String r2, @Nullable BaseImMsg r3) {
        RobotSystemMsg r0 = new RobotSystemMsg(r3);
        g(r2, r0);
        return r0;
    }
}
