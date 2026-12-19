package com.yy.im.chatim.hiido;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.env.l;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.game.service.f;
import com.yy.hiyo.im.base.o;
import com.yy.yylite.commonbase.hiido.i;
import ikxd.msg.MsgInnerType;
import ikxd.msg.MsgTag;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class a {
    public a() {
    }

    private final String a() {
        String r0 = l.l();
        if (p1.E(r0) == true) goto L12;
        j r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r0);
        if (r1 == null) goto L13;
        d1 r2 = r1.t3();
        if (r2 == null) goto L14;
        String r3 = Integer.valueOf(r2.d4()).toString();
        if (r3 != null) goto L11;
        return "";
    L11:
        return r3;
    L14:
        return "";
    L13:
        return "";
    L12:
        return "";
    }

    private final int b(List<Integer> r6) {
        Integer r1 = null;
        Object r2 = null;
        if (r6 == null) goto L23;
        Iterator<T> r7 = r6.iterator();
    L6:
        if (r7.hasNext() == false) goto L22;
        Object r3 = r7.next();
        int r4 = ((Number) r3).intValue();
        if (r4 != MsgTag.kMsgTagTodayMatch.getValue()) goto L10;
    L19:
        boolean r5 = true;
    L20:
        if (r5 == false) goto L6;
        r2 = r3;
        goto L22
    L10:
        if (r4 == MsgTag.kMsgTagNearbyMatch.getValue()) goto L19;
        if (r4 == MsgTag.kMsgTagSoulMatch.getValue()) goto L19;
        if (r4 == MsgTag.kMsgTagMessageBottle.getValue()) goto L19;
        if (r4 == MsgTag.kMsgTagMaskMatch.getValue()) goto L19;
        r5 = false;
    L22:
        r1 = (Integer) r2;
    L23:
        int r8 = MsgTag.kMsgTagTodayMatch.getValue();
        if (r1 != null) goto L27;
    L29:
        int r9 = MsgTag.kMsgTagNearbyMatch.getValue();
        if (r1 != null) goto L33;
    L35:
        int r10 = MsgTag.kMsgTagSoulMatch.getValue();
        if (r1 != null) goto L39;
    L41:
        int r11 = MsgTag.kMsgTagMessageBottle.getValue();
        if (r1 != null) goto L45;
    L47:
        int r12 = MsgTag.kMsgTagMaskMatch.getValue();
        if (r1 != null) goto L51;
    L53:
        return -1;
    L51:
        if (r1.intValue() != r12) goto L53;
        return 5;
    L45:
        if (r1.intValue() != r11) goto L47;
        return 4;
    L39:
        if (r1.intValue() != r10) goto L41;
        return 3;
    L33:
        if (r1.intValue() != r9) goto L35;
        return 2;
    L27:
        if (r1.intValue() != r8) goto L29;
        return 1;
    }

    private final String c() {
        if (p1.E(l.l()) == true) goto L5;
        return "1";
    L5:
        f r0 = (f) ServiceManagerProxy.getService(f.class);
        if (r0 == null) goto L8;
        Boolean r1 = Boolean.valueOf(r0.isPlaying());
    L10:
        if (com.yy.appbase.extension.a.a(r1) == false) goto L12;
        return "2";
    L12:
        return "3";
    L8:
        r1 = null;
        goto L10
    }

    private final void e(o r5) {
        int r1 = (int) r5.e();
        if (r1 != MsgInnerType.kMsgInnerTxt.getValue()) goto L5;
    L24:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "receive_message").p(RemoteMessageConst.MSGTYPE, String.valueOf(r1)).p("act_uid", String.valueOf(r5.b())).p("message_match_type", String.valueOf(b(r5.o()))).p("room_state", c()).p("identity", a()));
        return;
    L5:
        if (r1 == MsgInnerType.kMsgInnerBigEmoji.getValue()) goto L24;
        if (r1 == MsgInnerType.kMsgInnerPic.getValue()) goto L24;
        if (r1 == MsgInnerType.kMsgInnerPK.getValue()) goto L24;
        if (r1 == MsgInnerType.kMsgInnerEm.getValue()) goto L24;
        if (r1 == MsgInnerType.kMsgInnerGif.getValue()) goto L24;
        if (r1 == MsgInnerType.kMsgInnerVoiceChatInvite.getValue()) goto L24;
        if (r1 == MsgInnerType.kMsgInnerChannelInvite.getValue()) goto L24;
        if (r1 == MsgInnerType.kMsgInnerVoice.getValue()) goto L24;
        if (r1 == MsgInnerType.kMsgInnerChannelMemberInivte.getValue()) goto L24;
        if (r1 == MsgInnerType.kMsgInnerBBSPost.getValue()) goto L24;
    }

    public final void d(@Nullable o r1) {
        if (r1 == null) goto L5;
        e(r1);
        return;
    }
}
