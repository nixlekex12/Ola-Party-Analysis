package com.yy.hiyo.component.publicscreen.transform;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.cbase.publicscreen.msg.ImageMsg;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.publicscreen.HideMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareBbsCardMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareBigCardMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareChannelMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareFamilyMsg;
import com.yy.hiyo.component.publicscreen.msg.ShareSmallCardMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class v0 extends d {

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

    public v0() {
    }

    private final ShareBigCardMsg f(JSONObject r4, BaseImMsg r5) {
        ShareBigCardMsg r0 = new ShareBigCardMsg(r5);
        r0.setSource(r4.optInt("source", 0));
        String r6 = r4.optString("type");
        Intrinsics.checkNotNullExpressionValue(r6, "jsonObject.optString(\"type\")");
        r0.setType(r6);
        String r7 = r4.optString("id");
        Intrinsics.checkNotNullExpressionValue(r7, "jsonObject.optString(\"id\")");
        r0.setId(r7);
        String r8 = r4.optString("title");
        Intrinsics.checkNotNullExpressionValue(r8, "jsonObject.optString(\"title\")");
        r0.setTitle(r8);
        String r9 = r4.optString("sub_title");
        Intrinsics.checkNotNullExpressionValue(r9, "jsonObject.optString(\"sub_title\")");
        r0.setSubTitle(r9);
        String r10 = r4.optString(RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullExpressionValue(r10, "jsonObject.optString(\"content\")");
        r0.setContent(r10);
        String r11 = r4.optString("imgUrl");
        Intrinsics.checkNotNullExpressionValue(r11, "jsonObject.optString(\"imgUrl\")");
        r0.setImgUrl(r11);
        String r12 = r4.optString("jump_url");
        Intrinsics.checkNotNullExpressionValue(r12, "jsonObject.optString(\"jump_url\")");
        r0.setJumpUrl(r12);
        String r13 = r4.optString("button_text");
        Intrinsics.checkNotNullExpressionValue(r13, "jsonObject.optString(\"button_text\")");
        r0.setButtonText(r13);
        r0.setShowBtn(r4.optBoolean("show_button", false));
        return r0;
    }

    private final BaseImMsg g(JSONObject r2, BaseImMsg r3) {
        ShareFamilyMsg r0 = new ShareFamilyMsg(r3);
        if (r2 == null) goto L5;
        r0.setChannelId(r2.optString("channel_id"));
    L5:
        return r0;
    }

    private final ImageMsg h(String r4, JSONObject r5, BaseImMsg r6) {
        ImageMsg r0 = new ImageMsg(r6);
        int r7 = r5.optInt("width");
        int r1 = r5.optInt("height");
        boolean r8 = r5.optBoolean("shareImage");
        r0.setLocalPath(r4);
        r0.setImageUrl(r4);
        r0.setWidth(r7);
        r0.setHigh(r1);
        r0.setScale(com.yy.hiyo.component.publicscreen.j.q0(r7, r1));
        r0.setShareImage(r8);
        return r0;
    }

    private final PureTextMsg i(String r2, BaseImMsg r3) {
        PureTextMsg r0 = new PureTextMsg(r3);
        r0.setMsgText(r2);
        return r0;
    }

    private final BaseImMsg j(JSONObject r2, BaseImMsg r3) {
        ShareChannelMsg r0 = new ShareChannelMsg(r3);
        if (r2 == null) goto L5;
        r0.setChannelId(r2.optString("channel_id"));
        r0.getJoinChannelState().setCid(r0.getChannelId());
    L5:
        return r0;
    }

    private final BaseImMsg l(String r10, BaseImMsg r11) {
        if (r11 == null) goto L5;
        List<MsgSection> r0 = r11.getSections();
    L6:
        if (r0 == null) goto L64;
        if ((!r0.isEmpty()) == false) goto L64;
        Iterator<MsgSection> r1 = r0.iterator();     // Catch: Exception -> L61
    L12:
        if (r1.hasNext() == false) goto L64;
        MsgSection r3 = r1.next();     // Catch: Exception -> L61
        String r4 = r3.getContent();     // Catch: Exception -> L61
        com.yy.base.logger.m.l("ShareTransform", "hide sys msg content:%s", new Object[]{r4});     // Catch: Exception -> L61
        String r5 = r3.getExtention();     // Catch: Exception -> L61
        if (p1.G(r5) == false) goto L12;
        JSONObject r6 = com.yy.base.utils.json.a.f(r5);     // Catch: Exception -> L61
        String r7 = r6.optString("share_ui_type", "");     // Catch: Exception -> L61
        if (r7 == null) goto L12;
        switch(r7.hashCode()) {
            case -1865076890: goto L57;
            case -1656428893: goto L52;
            case -1321712147: goto L47;
            case -219859864: goto L42;
            case 51308169: goto L37;
            case 93436687: goto L32;
            case 423498424: goto L27;
            case 1580610431: goto L22;
            default: goto L12;
        };
    L22:
        if (r7.equals("share_ui_pure_image") == false) goto L12;
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.Notification.CONTENT);     // Catch: Exception -> L61
        Intrinsics.checkNotNullExpressionValue(r6, "expandJson");     // Catch: Exception -> L61
        return h(r4, r6, r11);
    L27:
        if (r7.equals("share_ui_channel") == false) goto L12;
        JSONObject r2 = com.yy.base.utils.json.a.f(r4);     // Catch: Exception -> L61
        Intrinsics.checkNotNullExpressionValue(r2, "obtainJSONObject(content)");     // Catch: Exception -> L61
        return j(r2, r11);
    L32:
        if (r7.equals("share_ui_family") == false) goto L12;
        JSONObject r8 = com.yy.base.utils.json.a.f(r4);     // Catch: Exception -> L61
        Intrinsics.checkNotNullExpressionValue(r8, "obtainJSONObject(content)");     // Catch: Exception -> L61
        return g(r8, r11);
    L37:
        if (r7.equals("share_ui_pure_text") == false) goto L12;
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.Notification.CONTENT);     // Catch: Exception -> L61
        return i(r4, r11);
    L42:
        if (r7.equals("share_ui_bbs") == false) goto L12;
        JSONObject r9 = com.yy.base.utils.json.a.f(r4);     // Catch: Exception -> L61
        Intrinsics.checkNotNullExpressionValue(r9, "obtainJSONObject(content)");     // Catch: Exception -> L61
        return m(r9, r11);
    L47:
        if (r7.equals("share_ui_type_small") == false) goto L12;
        JSONObject r12 = com.yy.base.utils.json.a.f(r4);     // Catch: Exception -> L61
        Intrinsics.checkNotNullExpressionValue(r12, "obtainJSONObject(content)");     // Catch: Exception -> L61
        return n(r12, r11);
    L52:
        if (r7.equals("share_ui_type_small_multi_video") == false) goto L12;
        JSONObject r13 = com.yy.base.utils.json.a.f(r4);     // Catch: Exception -> L61
        Intrinsics.checkNotNullExpressionValue(r13, "obtainJSONObject(content)");     // Catch: Exception -> L61
        return n(r13, r11);
    L57:
        if (r7.equals("share_ui_type_big") == false) goto L12;
        JSONObject r14 = com.yy.base.utils.json.a.f(r4);     // Catch: Exception -> L61
        Intrinsics.checkNotNullExpressionValue(r14, "obtainJSONObject(content)");     // Catch: Exception -> L61
        return f(r14, r11);
    L61:
        e = move-exception;
        com.yy.base.logger.m.d("ShareTransform", "parse json error:" + e, new Object[0]);
    L64:
        return new HideMsg();
    L5:
        r0 = null;
        goto L6
    }

    private final ShareBbsCardMsg m(JSONObject r4, BaseImMsg r5) {
        ShareBbsCardMsg r0 = new ShareBbsCardMsg(r5);
        r0.setSource(r4.optInt("source", 0));
        String r6 = r4.optString("type");
        Intrinsics.checkNotNullExpressionValue(r6, "jsonObject.optString(\"type\")");
        r0.setType(r6);
        String r7 = r4.optString("id");
        Intrinsics.checkNotNullExpressionValue(r7, "jsonObject.optString(\"id\")");
        r0.setId(r7);
        String r8 = r4.optString("title");
        Intrinsics.checkNotNullExpressionValue(r8, "jsonObject.optString(\"title\")");
        r0.setTitle(r8);
        String r9 = r4.optString("sub_title");
        Intrinsics.checkNotNullExpressionValue(r9, "jsonObject.optString(\"sub_title\")");
        r0.setSubTitle(r9);
        String r10 = r4.optString(RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullExpressionValue(r10, "jsonObject.optString(\"content\")");
        r0.setContent(r10);
        String r11 = r4.optString("imgUrl");
        Intrinsics.checkNotNullExpressionValue(r11, "jsonObject.optString(\"imgUrl\")");
        r0.setImgUrl(r11);
        String r12 = r4.optString("jump_url");
        Intrinsics.checkNotNullExpressionValue(r12, "jsonObject.optString(\"jump_url\")");
        r0.setJumpUrl(r12);
        r0.setShowCircleIcon(r4.optBoolean("circle_icon"));
        String r13 = r4.optString("plugin_id", "");
        Intrinsics.checkNotNullExpressionValue(r13, "jsonObject.optString(\"plugin_id\", \"\")");
        r0.setPluginId(r13);
        String r14 = r4.optString("smallUrl", "");
        Intrinsics.checkNotNullExpressionValue(r14, "jsonObject.optString(\"smallUrl\", \"\")");
        r0.setSmallImageUrl(r14);
        String r15 = r4.optString("extra", "");
        Intrinsics.checkNotNullExpressionValue(r15, "jsonObject.optString(\"extra\", \"\")");
        r0.setExtra(r15);
        String r16 = r4.optString("reverse", "");
        Intrinsics.checkNotNullExpressionValue(r16, "jsonObject.optString(\"reverse\", \"\")");
        r0.setReverse(r16);
        return r0;
    }

    private final ShareSmallCardMsg n(JSONObject r4, BaseImMsg r5) {
        ShareSmallCardMsg r0 = new ShareSmallCardMsg(r5);
        r0.setSource(r4.optInt("source", 0));
        String r6 = r4.optString("type");
        Intrinsics.checkNotNullExpressionValue(r6, "jsonObject.optString(\"type\")");
        r0.setType(r6);
        String r7 = r4.optString("id");
        Intrinsics.checkNotNullExpressionValue(r7, "jsonObject.optString(\"id\")");
        r0.setId(r7);
        String r8 = r4.optString("title");
        Intrinsics.checkNotNullExpressionValue(r8, "jsonObject.optString(\"title\")");
        r0.setTitle(r8);
        String r9 = r4.optString("sub_title");
        Intrinsics.checkNotNullExpressionValue(r9, "jsonObject.optString(\"sub_title\")");
        r0.setSubTitle(r9);
        String r10 = r4.optString(RemoteMessageConst.Notification.CONTENT);
        Intrinsics.checkNotNullExpressionValue(r10, "jsonObject.optString(\"content\")");
        r0.setContent(r10);
        String r11 = r4.optString("imgUrl");
        Intrinsics.checkNotNullExpressionValue(r11, "jsonObject.optString(\"imgUrl\")");
        r0.setImgUrl(r11);
        String r12 = r4.optString("jump_url");
        Intrinsics.checkNotNullExpressionValue(r12, "jsonObject.optString(\"jump_url\")");
        r0.setJumpUrl(r12);
        r0.setShowCircleIcon(r4.optBoolean("circle_icon"));
        String r13 = r4.optString("plugin_id", "");
        Intrinsics.checkNotNullExpressionValue(r13, "jsonObject.optString(\"plugin_id\", \"\")");
        r0.setPluginId(r13);
        String r14 = r4.optString("smallUrl", "");
        Intrinsics.checkNotNullExpressionValue(r14, "jsonObject.optString(\"smallUrl\", \"\")");
        r0.setSmallImageUrl(r14);
        return r0;
    }

    @NotNull
    public BaseImMsg k(@Nullable String r1, @Nullable BaseImMsg r2) {
        return l(r1, r2);
    }
}
