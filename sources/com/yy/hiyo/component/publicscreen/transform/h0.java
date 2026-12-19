package com.yy.hiyo.component.publicscreen.transform;

import com.yy.base.utils.p1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.LinkTagGuideMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class h0 extends d {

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

    public h0() {
    }

    private final void g(JSONObject r7, LinkTagGuideMsg r8) {
        TagBean.a r0 = TagBean.Companion.a();
        String r1 = r7.optString("mId", "");
        Intrinsics.checkNotNullExpressionValue(r1, "jsonObject.optString(\"mId\", \"\")");
        TagBean.a r2 = r0.Y(r1);
        String r3 = r7.optString("mText", "");
        Intrinsics.checkNotNullExpressionValue(r3, "jsonObject.optString(\"mText\", \"\")");
        TagBean.a r4 = r2.o0(r3);
        String r5 = r7.optString("mImage", "");
        Intrinsics.checkNotNullExpressionValue(r5, "jsonObject.optString(\"mImage\", \"\")");
        TagBean.a r6 = r4.Z(r5);
        String r9 = r7.optString("mDesc", "");
        Intrinsics.checkNotNullExpressionValue(r9, "jsonObject.optString(\"mDesc\", \"\")");
        TagBean.a r10 = r6.l(r9).n0(r7.optInt("mStatus", 0));
        String r11 = r7.optString("mTopicId", "");
        Intrinsics.checkNotNullExpressionValue(r11, "jsonObject.optString(\"mTopicId\", \"\")");
        TagBean.a r12 = r10.q0(r11).f(r7.optBoolean("isAvailable", false)).d0(r7.optBoolean("isOperation", false)).j0(r7.optBoolean("isOperationalTag", false));
        String r13 = r7.optString("mAid", "");
        Intrinsics.checkNotNullExpressionValue(r13, "jsonObject.optString(\"mAid\", \"\")");
        TagBean.a r14 = r12.e(r13);
        String r15 = r7.optString("mIcon", "");
        Intrinsics.checkNotNullExpressionValue(r15, "jsonObject.optString(\"mIcon\", \"\")");
        TagBean.a r16 = r14.X(r15);
        String r17 = r7.optString("mActionIcon", "");
        Intrinsics.checkNotNullExpressionValue(r17, "jsonObject.optString(\"mActionIcon\", \"\")");
        TagBean.a r18 = r16.a(r17);
        String r19 = r7.optString("mJumpUrl", "");
        Intrinsics.checkNotNullExpressionValue(r19, "jsonObject.optString(\"mJumpUrl\", \"\")");
        r8.setTagBean(r18.g0(r19).t0(r7.optInt("mType", 0)).l0(r7.optLong("postCount", 0)).v0(r7.optInt("useCount", 0)).h());
    }

    private final void h(String r8, LinkTagGuideMsg r9) {
        if (r9 == null) goto L5;
        List<MsgSection> r0 = r9.getSections();
    L6:
        if (r0 != null) goto L8;
        return;
    L8:
        if ((!r0.isEmpty()) == true) goto L21;
        return;
    L21:
        String r1 = r0.get(0).getContent();     // Catch: Exception -> L17
        com.yy.base.logger.m.l("LinkTagTransform", "hide sys msg content:%s", new Object[]{r1});     // Catch: Exception -> L17
        if (r9.getFrom() == com.yy.appbase.account.b.n()) goto L13;
        r9.setValid(false);     // Catch: Exception -> L17
    L20:
        return;
    L13:
        if (p1.G(r1) == false) goto L20;
        g(new JSONObject(r1), r9);     // Catch: Exception -> L17
    L17:
        e = move-exception;
        com.yy.base.logger.m.d("LinkTagTransform", "parse json error:" + e, new Object[0]);
        return;
    L5:
        r0 = null;
        goto L6
    }

    @NotNull
    public BaseImMsg f(@Nullable String r2, @Nullable BaseImMsg r3) {
        LinkTagGuideMsg r0 = new LinkTagGuideMsg(r3);
        h(r2, r0);
        return r0;
    }
}
