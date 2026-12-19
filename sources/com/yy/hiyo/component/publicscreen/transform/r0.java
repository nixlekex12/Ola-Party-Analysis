package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.hiyo.channel.base.bean.ChannelUser;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.RobotTextImageMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class r0 extends d {
    public r0() {
    }

    private final void f(RobotTextImageMsg r10, long r11) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);
        boolean r1 = false;
        if (r0 == null) goto L16;
        com.yy.hiyo.channel.base.service.j r2 = r0.tm(r10.getCid());
        if (r2 == null) goto L16;
        d1 r3 = r2.t3();
        if (r3 == null) goto L16;
        List<ChannelUser> r4 = r3.D3(Integer.MAX_VALUE, 0);
        if (r4 == null) goto L16;
        Iterator<T> r5 = r4.iterator();
        int r6 = 0;
    L12:
        if (r5.hasNext() == false) goto L18;
        ChannelUser r7 = (ChannelUser) r5.next();
        if (r7.uid != com.yy.appbase.account.b.n()) goto L12;
        r6 = r7.roleType;
    L18:
        if (r11 != com.yy.appbase.account.b.n()) goto L20;
    L23:
        r1 = true;
    L24:
        r10.setValid(r1);
        return;
    L20:
        if (r6 == 10) goto L23;
        if (r6 != 15) goto L24;
    L16:
        r6 = 0;
        goto L18
    }

    private final void h(String r13, RobotTextImageMsg r14) {
        List<MsgSection> r1 = r14.getSections();
        if (r1 != null) goto L5;
        return;
    L5:
        if ((!r1.isEmpty()) == true) goto L51;
        return;
    L51:
        Iterator<MsgSection> r2 = r1.iterator();     // Catch: JSONException -> L48
    L8:
        if (r2.hasNext() == false) goto L60;
        MsgSection r4 = r2.next();     // Catch: JSONException -> L48
        String r5 = r4.getContent();     // Catch: JSONException -> L48
        com.yy.base.logger.m.l("RobotTextImageMsgTransform", "hide sys msg content:%s", new Object[]{r5});     // Catch: JSONException -> L48
        JSONObject r6 = com.yy.base.utils.json.a.f(r5);     // Catch: JSONException -> L48
        r14.uid = r6.optLong("uid", 0);     // Catch: JSONException -> L48
        r14.text = r6.optString("text", "");     // Catch: JSONException -> L48
        r14.photoURL = r6.optString("photoURL", "");     // Catch: JSONException -> L48
        r14.insId = r6.optString("insId", "");     // Catch: JSONException -> L48
        String r7 = r6.optString("nick", "");     // Catch: JSONException -> L48
        if (r4.getType() != IMSecType.IST_CHANNEL_MANAGER_ROBOT_WELCOME_MSG.getValue()) goto L13;
        f(r14, r14.uid);     // Catch: JSONException -> L48
    L13:
        Intrinsics.checkNotNullExpressionValue(r7, "nickName");     // Catch: JSONException -> L48
        if (r7.length() != 0) goto L16;
        boolean r8 = true;
    L17:
        if (r8 == false) goto L39;
        com.yy.appbase.service.g0 r9 = (com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class);     // Catch: JSONException -> L48
        String r10 = null;
        if (r9 == null) goto L21;
        UserInfoKS r11 = r9.u3(r14.uid);     // Catch: JSONException -> L48
    L23:
        if (r14.uid <= 0) goto L38;
        if (r11 == null) goto L26;
        String r12 = r11.nick;     // Catch: JSONException -> L48
    L28:
        if (CommonExtensionsKt.k(r12) == false) goto L38;
        if (r11 == null) goto L31;
        r10 = r11.nick;     // Catch: JSONException -> L48
    L31:
        if (r10 != null) goto L33;
        r10 = "";
    L33:
        r14.mentionNickName = r10;     // Catch: JSONException -> L48
        if (r14.uid != com.yy.appbase.account.b.n()) goto L36;
        boolean r15 = true;
    L37:
        r14.setAtMeMsg(r15);     // Catch: JSONException -> L48
        r14.isShowAt = true;     // Catch: JSONException -> L48
    L44:
        JSONObject r16 = r6.optJSONObject("robotIns");     // Catch: JSONException -> L48
        if (r16 == null) goto L8;
        com.yy.hiyo.channel.base.bean.r r17 = r14.mChannelRobotInfo;     // Catch: JSONException -> L48
        r17.c = r16.optString("Name", "");     // Catch: JSONException -> L48
        r17.g = r16.optString("InsID", "");     // Catch: JSONException -> L48
        r17.b = r16.optString("TType", "");     // Catch: JSONException -> L48
        r17.d = r16.optString("Desc", "");     // Catch: JSONException -> L48
        r17.e = r16.optString("Avatar", "");     // Catch: JSONException -> L48
        r17.h = r16.optString("Owner", "");     // Catch: JSONException -> L48
        r17.k = r16.optInt("Status", 0);     // Catch: JSONException -> L48
        r17.j = r16.optString("Cid", "");     // Catch: JSONException -> L48
        r17.a = r16.optString("Tid", "");     // Catch: JSONException -> L48
        goto L8
    L36:
        r15 = false;
        goto L37
    L26:
        r12 = null;
    L38:
        r14.mentionNickName = "";     // Catch: JSONException -> L48
        r14.setAtMeMsg(false);     // Catch: JSONException -> L48
        r14.isShowAt = false;     // Catch: JSONException -> L48
        goto L44
    L21:
        r11 = null;
        goto L23
    L39:
        r14.isShowAt = true;     // Catch: JSONException -> L48
        r14.mentionNickName = r7;     // Catch: JSONException -> L48
        if (r14.uid != com.yy.appbase.account.b.n()) goto L42;
        boolean r18 = true;
    L43:
        r14.setAtMeMsg(r18);     // Catch: JSONException -> L48
        goto L44
    L42:
        r18 = false;
        goto L43
    L16:
        r8 = false;
        goto L17
    L60:
        return;
    L48:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("RobotTextImageMsgTransform", "parse hide msg exception!!!content", new Object[0]);
    }

    @NotNull
    public BaseImMsg g(@Nullable String r2, @Nullable BaseImMsg r3) {
        RobotTextImageMsg r0 = new RobotTextImageMsg(r3);
        h(r2, r0);
        return r0;
    }
}
