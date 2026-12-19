package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeLv;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ChallengeResultMsg;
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
public final class g extends d {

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

    public g() {
    }

    private final ChallengeLv f(int r2) {
        if (r2 == 1) goto L9;
        if (r2 == 2) goto L11;
        return ChallengeLv.HIGH;
    L11:
        return ChallengeLv.MIDDLE;
    L9:
        return ChallengeLv.LOW;
    }

    private final void h(String r13, ChallengeResultMsg r14) {
        List<MsgSection> r0 = r14.getSections();
        if (r0 != null) goto L5;
        return;
    L5:
        if ((!r0.isEmpty()) == false) goto L26;
        Iterator<MsgSection> r1 = r0.iterator();
    L8:
        if (r1.hasNext() == false) goto L27;
        MsgSection r2 = r1.next();
        if (r2.getType() != IMSecType.IST_CLG_GAMERESULT.getValue()) goto L11;
        String r3 = r2.getContent();
        com.yy.base.logger.m.l("ChallengeResultTransform", "hide sys msg content:%s", new Object[]{r3});
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: JSONException -> L16
        long r7 = r4.optLong("winnerUid");     // Catch: JSONException -> L16
        int r5 = r4.optInt("winStreakNum");     // Catch: JSONException -> L16
        int r9 = r4.optInt("level", ChallengeLv.LOW.getIndex());     // Catch: JSONException -> L16
        String r10 = r4.optString("avatars");     // Catch: JSONException -> L16
        String r6 = r4.optString("gid");     // Catch: JSONException -> L16
        r14.setAvatarList(com.yy.base.utils.json.a.i(r10, String.class));     // Catch: JSONException -> L16
        Intrinsics.checkNotNullExpressionValue(r6, "gid");     // Catch: JSONException -> L16
        r14.setGid(r6);     // Catch: JSONException -> L16
        r14.setChallengeLv(f(r9));     // Catch: JSONException -> L16
        r14.setWinStreakNum(r5);     // Catch: JSONException -> L16
        r14.setWinnerUid(r7);     // Catch: JSONException -> L16
    L16:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("ChallengeResultTransform", "parse hide msg exception!!!content:%s", new Object[]{r3});
        goto L8
    L11:
        com.yy.base.logger.m.l("ChallengeResultTransform", "type is not withdraw!!!", new Object[0]);
        return;
    L27:
        return;
    }

    @NotNull
    public BaseImMsg g(@Nullable String r2, @Nullable BaseImMsg r3) {
        ChallengeResultMsg r0 = new ChallengeResultMsg(r3);
        h(r2, r0);
        return r0;
    }
}
