package com.yy.hiyo.component.publicscreen.transform;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.SystemUtils;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.FamilyCommonClickMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class o extends d {

    @NotNull
    private final String a;

    public o() {
        this.a = "FamilyCommonClickMsgTransform";
    }

    private final void g(FamilyCommonClickMsg r8) {
        List<MsgSection> r0 = r8.getSections();
        boolean r1 = true;
        int r2 = 0;
        if (r0 != null) goto L5;
    L8:
        boolean r3 = true;
    L9:
        if (r3 == false) goto L11;
        return;
    L11:
        Intrinsics.checkNotNullExpressionValue(r0, "sections");
        String r4 = ((MsgSection) kotlin.collections.r.h0(r0)).getContent();
        if (r4 != null) goto L14;
    L17:
        if (r1 == false) goto L19;
        return;
    L19:
        com.yy.base.logger.m.l(this.a, "family common click msg content: " + r4, new Object[0]);
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: Exception -> L36
        r8.setIcon(r5.optString(RemoteMessageConst.Notification.ICON, null));     // Catch: Exception -> L36
        String r6 = SystemUtils.f();     // Catch: Exception -> L36
        Intrinsics.checkNotNullExpressionValue(r6, "getLang()");     // Catch: Exception -> L36
        String r7 = r6.toLowerCase();     // Catch: Exception -> L36
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toLowerCase()");     // Catch: Exception -> L36
        JSONObject r9 = com.yy.base.utils.json.a.f(r5.optString("title", null));     // Catch: Exception -> L36
        r8.setTitle(r9.optString(r7, null));     // Catch: Exception -> L36
        if (r8.getTitle() != null) goto L23;
        r8.setTitle(r9.optString("en", null));     // Catch: Exception -> L36
    L23:
        JSONObject r10 = com.yy.base.utils.json.a.f(r5.optString("desc", null));     // Catch: Exception -> L36
        r8.setDesc(r10.optString(r7, null));     // Catch: Exception -> L36
        if (r8.getDesc() != null) goto L26;
        r8.setDesc(r10.optString("en", null));     // Catch: Exception -> L36
    L26:
        JSONObject r11 = com.yy.base.utils.json.a.f(r5.optString("jump_text", null));     // Catch: Exception -> L36
        r8.setJumpText(r11.optString(r7, null));     // Catch: Exception -> L36
        if (r8.getJumpText() != null) goto L29;
        r8.setJumpText(r11.optString("en", null));     // Catch: Exception -> L36
    L29:
        r8.setImportant(r5.optBoolean("is_important", false));     // Catch: Exception -> L36
        JSONArray r12 = r5.optJSONArray("role_type");     // Catch: Exception -> L36
        r8.getRoleType().clear();     // Catch: Exception -> L36
        if (r12 == null) goto L34;
        int r13 = r12.length();     // Catch: Exception -> L36
    L32:
        if (r2 >= r13) goto L34;
        r8.getRoleType().add(Integer.valueOf(r12.getInt(r2)));     // Catch: Exception -> L36
        r2 = r2 + 1;     // Catch: Exception -> L36
    L34:
        r8.setJumpUri(r5.optString("uri", null));     // Catch: Exception -> L36
        r8.setJumpUrl(r5.optString("jump_url", null));     // Catch: Exception -> L36
        return;
    L36:
        e = move-exception;
        e.printStackTrace();
        return;
    L14:
        if (kotlin.text.h.C(r4) == true) goto L17;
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
        FamilyCommonClickMsg r3 = new FamilyCommonClickMsg(r2);
        g(r3);
        return r3;
    }
}
