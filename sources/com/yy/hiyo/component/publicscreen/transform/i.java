package com.yy.hiyo.component.publicscreen.transform;

import android.text.TextUtils;
import biz.IMSecType;
import com.yy.appbase.unifyconfig.config.GroupChatClassificationData;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelCategorySettingGuideMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelInviteFriendsMsg;
import com.yy.hiyo.component.publicscreen.msg.ChannelRobotoIntroduceMsg;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class i extends d {
    public i() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12, types: [com.yy.hiyo.component.publicscreen.msg.ChannelCategorySettingGuideMsg] */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v8, types: [com.yy.hiyo.component.publicscreen.msg.ChannelInviteFriendsMsg] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v6, types: [com.yy.hiyo.channel.publicscreen.BaseImMsg] */
    private BaseImMsg g(String r8, BaseImMsg r9) {
        List<MsgSection> r10 = r9.getSections();
        if (r10 != null) goto L5;
    L32:
        r9.setValid(false);
        return r9;
    L5:
        if (r10.isEmpty() == true) goto L32;
        MsgSection r11 = r10.get(0);
        String r1 = r11.getContent();
        String r2 = r11.getExtention();
        int r12 = r11.getType();
        if (r12 != IMSecType.IST_CHANNEL_CATEGORY_SETTING_GUIDE_MSG.getValue()) goto L18;
        if (r9.getFrom() != com.yy.appbase.account.b.n()) goto L32;
        ?? r13 = new ChannelCategorySettingGuideMsg(r9);
        r13.setGid(r2);
        ?? r14 = r13;
        if (TextUtils.isEmpty(r1) == true) goto L38;
        r13.setCategoryList(com.yy.base.utils.json.a.i(r1, GroupChatClassificationData.class));     // Catch: Exception -> L14
        r14 = r13;
    L14:
        e = e;
    L15:
        e.printStackTrace();
        r14 = r13;
    L38:
        return r14;
    L18:
        if (r12 != IMSecType.IST_CHANNEL_INVITE_FRIENDS_MSG.getValue()) goto L28;
        if (r9.getFrom() != com.yy.appbase.account.b.n()) goto L32;
        r13 = new ChannelInviteFriendsMsg(r9);
        r13.setGid(r2);
        r14 = r13;
        if (TextUtils.isEmpty(r1) == true) goto L38;
        r13.setFriendsList(com.yy.base.utils.json.a.i(r1, com.yy.appbase.invite.a.class));     // Catch: Exception -> L25
        r14 = r13;
    L25:
        e = e;
        goto L15
    L28:
        if (r12 == IMSecType.IST_CHANNEL_ROBOTO_INTRODUCE_MSG.getValue()) goto L30;
        return r9;
    L30:
        if (r9.getFrom() != com.yy.appbase.account.b.n()) goto L32;
        r14 = new ChannelRobotoIntroduceMsg(r9);
        goto L38
    }

    public BaseImMsg f(String r2, BaseImMsg r3) {
        return g(r2, new BaseImMsg(r3));
    }
}
