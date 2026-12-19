package com.yy.hiyo.component.publicscreen.transform;

import android.annotation.SuppressLint;
import biz.IMSecType;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.AvatarContentMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class c extends d {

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

    public c() {
    }

    @SuppressLint({"LoopUsage"})
    private final void g(String r9, AvatarContentMsg r10) {
        List<MsgSection> r11 = r10.getSections();
        if (r11 != null) goto L5;
        return;
    L5:
        if ((!r11.isEmpty()) == false) goto L26;
        Iterator<MsgSection> r12 = r11.iterator();
    L8:
        if (r12.hasNext() == false) goto L27;
        MsgSection r0 = r12.next();
        if (r0.getType() != IMSecType.IST_AVATAR_TEXT.getValue()) goto L11;
        String r1 = r0.getContent();
        com.yy.base.logger.m.l("AvatarTextTransfotm", "hide sys msg content:%s", new Object[]{r1});
        JSONObject r2 = com.yy.base.utils.json.a.f(r1);     // Catch: JSONException -> L16
        r10.setUid(r2.optLong("uid", 0));     // Catch: JSONException -> L16
        r10.setFromType(r2.optInt("fromType", 0));     // Catch: JSONException -> L16
        r10.setCharSequence(r2.optString(RemoteMessageConst.Notification.CONTENT));     // Catch: JSONException -> L16
        r10.setIconUrl(r2.optString("avatars"));     // Catch: JSONException -> L16
    L16:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("ChallengeRankTransform", "parse hide msg exception!!!content:%s", new Object[]{r1});
        goto L8
    L11:
        com.yy.base.logger.m.l("AvatarTextTransfotm", "type is not withdraw!!!", new Object[0]);
        return;
    L27:
        return;
    }

    @NotNull
    public BaseImMsg f(@Nullable String r2, @Nullable BaseImMsg r3) {
        AvatarContentMsg r0 = new AvatarContentMsg(r3);
        g(r2, r0);
        return r0;
    }
}
