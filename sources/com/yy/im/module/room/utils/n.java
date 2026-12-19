package com.yy.im.module.room.utils;

import com.yy.im.chatim.OfficialContext;
import com.yy.im.module.room.holder.ChannelActNoticeHolder;
import com.yy.im.module.room.holder.ChatBindPermissionHolder;
import com.yy.im.module.room.holder.ChatHelpCenterHolder;
import com.yy.im.module.room.holder.ChatLocalSystemMessageHolder;
import com.yy.im.module.room.holder.ChatOfficialGamePushHolder;
import com.yy.im.module.room.holder.ChatProfileHolder;
import com.yy.im.module.room.holder.ChatReceivedMessageHolder;
import com.yy.im.module.room.holder.ChatRechargeResultHolder;
import com.yy.im.module.room.holder.ChatRecommendFriendHolder;
import com.yy.im.module.room.holder.ChatReportMessageHolder;
import com.yy.im.module.room.holder.ChatSentMessageHolder;
import com.yy.im.module.room.holder.ChatSysNoticeHolder;
import com.yy.im.module.room.holder.ChatSysTxtHolder;
import com.yy.im.module.room.holder.FamilyRankMessageHolder;
import com.yy.im.module.room.holder.OfficialGameChannelGuideHolder;
import com.yy.im.module.room.holder.OfficialSocialHolder;
import com.yy.im.module.room.holder.WinnerMessageHolder;
import com.yy.im.module.room.holder.WinningStreakNoticeHolder;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class n {
    public n() {
    }

    public static /* synthetic */ Class a(OfficialContext r0, int r1, com.yy.im.model.a r2) {
        return c(r0, r1, r2);
    }

    private static final Class c(OfficialContext r1, int r2, com.yy.im.model.a r3) {
        Intrinsics.checkNotNullParameter(r1, "$context");
        Intrinsics.checkNotNullParameter(r3, "chatMessageData");
        int r4 = r3.a.getMsgType();
        if (r4 == 0) goto L62;
        if (r4 != 1) goto L7;
    L59:
        Object r5 = ChatSysNoticeHolder.getBinder(r1);
    L65:
        return r5.getClass();
    L7:
        if (r4 != 3) goto L9;
        r5 = ChatProfileHolder.getBinder(r1);
        goto L65
    L9:
        if (r4 != 8) goto L11;
    L57:
        r5 = ChatReportMessageHolder.getBinder(r1);
        goto L65
    L11:
        if (r4 == 10) goto L57;
        if (r4 != 31) goto L15;
        r5 = WinnerMessageHolder.getBinder(r1);
        goto L65
    L15:
        if (r4 != 44) goto L17;
        r5 = ChatHelpCenterHolder.getBinder(r1);
        goto L65
    L17:
        if (r4 != 46) goto L19;
        r5 = OfficialSocialHolder.getBinder(r1);
        goto L65
    L19:
        if (r4 != 49) goto L21;
        r5 = OfficialGameChannelGuideHolder.Companion.a(r1);
        goto L65
    L21:
        if (r4 != 97) goto L23;
        r5 = ChannelActNoticeHolder.Companion.a(r1);
        goto L65
    L23:
        if (r4 == 14) goto L62;
        if (r4 != 15) goto L27;
        r5 = WinningStreakNoticeHolder.getBinder(r1);
        goto L65
    L27:
        if (r4 != 20) goto L29;
        r5 = ChatOfficialGamePushHolder.getBinder(r1);
        goto L65
    L29:
        if (r4 == 21) goto L59;
        if (r4 != 38) goto L33;
        r5 = ChatRecommendFriendHolder.getBinder(r1);
        goto L65
    L33:
        if (r4 != 39) goto L35;
        r5 = ChatBindPermissionHolder.getBinder(r1);
        goto L65
    L35:
        if (r4 == 66) goto L62;
        if (r4 != 67) goto L39;
        r5 = FamilyRankMessageHolder.Companion.a(r1);
        goto L65
    L39:
        if (r4 != 90) goto L41;
        r5 = com.yy.im.parse.item.f.c.a(r1);
        goto L65
    L41:
        if (r4 == 91) goto L45;
        switch(r4) {
            case 26: goto L44;
            case 27: goto L62;
            case 28: goto L57;
            default: goto L43;
        };
    L43:
        r5 = ChatLocalSystemMessageHolder.getBinder(r1);
        goto L65
    L44:
        r5 = ChatRechargeResultHolder.getBinder(r1);
        goto L65
    L45:
        r5 = ChatSysTxtHolder.getBinder(r1);
    L62:
        if (r3.a.isSendByMe() == false) goto L64;
        r5 = ChatSentMessageHolder.getBinder(r1);
        goto L65
    L64:
        r5 = ChatReceivedMessageHolder.getBinder(r1);
        goto L65
    }

    public final void b(@NotNull me.drakeet.multitype.f r4, @NotNull final OfficialContext r5) {
        Intrinsics.checkNotNullParameter(r4, "chatMessageAdapter");
        Intrinsics.checkNotNullParameter(r5, "context");
        r4.v(com.yy.im.model.a.class).c(new me.drakeet.multitype.d[]{ChatProfileHolder.getBinder(r5), ChatSentMessageHolder.getBinder(r5), ChatReceivedMessageHolder.getBinder(r5), ChatSysNoticeHolder.getBinder(r5), ChannelActNoticeHolder.Companion.a(r5), ChatSysTxtHolder.getBinder(r5), ChatReportMessageHolder.getBinder(r5), WinningStreakNoticeHolder.getBinder(r5), ChatRechargeResultHolder.getBinder(r5), ChatOfficialGamePushHolder.getBinder(r5), WinnerMessageHolder.getBinder(r5), OfficialSocialHolder.getBinder(r5), ChatBindPermissionHolder.getBinder(r5), ChatRecommendFriendHolder.getBinder(r5), ChatLocalSystemMessageHolder.getBinder(r5), ChatHelpCenterHolder.getBinder(r5), OfficialGameChannelGuideHolder.Companion.a(r5), FamilyRankMessageHolder.Companion.a(r5), com.yy.im.parse.item.f.c.a(r5)}).b(new m(r5));
    }
}
