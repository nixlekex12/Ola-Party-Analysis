package com.yy.hiyo.component.publicscreen.transform;

import biz.IMSecType;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ChallengeRankMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class f extends d {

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

    public f() {
    }

    private final void g(String r13, ChallengeRankMsg r14) {
        List<MsgSection> r15 = r14.getSections();
        if (r15 != null) goto L5;
        return;
    L5:
        if ((!r15.isEmpty()) == false) goto L26;
        Iterator<MsgSection> r16 = r15.iterator();
    L8:
        if (r16.hasNext() == false) goto L27;
        MsgSection r0 = r16.next();
        if (r0.getType() != IMSecType.IST_CLG_GAMERANK.getValue()) goto L11;
        String r1 = r0.getContent();
        com.yy.base.logger.m.l("ChallengeRankTransform", "hide sys msg content:%s", new Object[]{r1});
        JSONObject r2 = com.yy.base.utils.json.a.f(r1);     // Catch: JSONException -> L16
        long r6 = r2.optLong("rank");     // Catch: JSONException -> L16
        long r8 = r2.optLong("streakWins");     // Catch: JSONException -> L16
        long r3 = r2.optLong("uid", 0);     // Catch: JSONException -> L16
        r14.setRank(r6);     // Catch: JSONException -> L16
        r14.setStreakWins(r8);     // Catch: JSONException -> L16
        r14.setUid(r3);     // Catch: JSONException -> L16
    L16:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.d("ChallengeRankTransform", "parse hide msg exception!!!content:%s", new Object[]{r1});
        goto L8
    L11:
        com.yy.base.logger.m.l("ChallengeRankTransform", "type is not withdraw!!!", new Object[0]);
        return;
    L27:
        return;
    }

    @NotNull
    public BaseImMsg f(@Nullable String r2, @Nullable BaseImMsg r3) {
        ChallengeRankMsg r0 = new ChallengeRankMsg(r3);
        g(r2, r0);
        return r0;
    }
}
