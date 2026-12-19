package com.yy.hiyo.component.publicscreen.transform;

import android.text.Spannable;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import biz.IMSecType;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.emotion.base.emoji.EmojiManager;
import com.yy.weight.span.ChainSpan;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class k0 extends d {

    class a implements Runnable {
        final /* synthetic */ PureTextMsg a;
        final /* synthetic */ long b;

        a(PureTextMsg r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.getIFuncBridge() == null) goto L6;
            this.a.getIFuncBridge().b(this.b, this.a);
            return;
        }
    }

    class b implements com.yy.base.callback.a<Spannable> {
        final /* synthetic */ PureTextMsg a;

        b(PureTextMsg r1) {
            this.a = r1;
        }

        public void a(Spannable r2) {
            this.a.setMsgText(r2);
        }

        @Override // com.yy.base.callback.a
        public /* bridge */ /* synthetic */ void onResponse(Spannable r1) {
            a(r1);
        }
    }

    public k0() {
    }

    private static boolean f(String r2) {
        if (p1.E(r2) == false) goto L5;
        return false;
    L5:
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L11;
        ChannelPluginData r3 = r0.tm(r2).R2().yf();
        if (r3 == null) goto L11;
        return r3.isParty3D();
    L11:
        return false;
    }

    private void h(String r1, PureTextMsg r2) {
        i(r2);
    }

    public static void i(PureTextMsg r15) {
        String r1 = "";
        List<MsgSection> r2 = r15.getSections();
        if (r2 != null) goto L5;
        return;
    L5:
        if (r2.isEmpty() == true) goto L52;
        boolean r3 = f(r15.getCid());
        ChainSpan r4 = ChainSpan.L();
        Iterator<MsgSection> r5 = r2.iterator();     // Catch: Exception -> L35
        String r7 = "";
    L36:
        if (r5.hasNext() == false) goto L33;
        MsgSection r8 = r5.next();     // Catch: Exception -> L31
        r7 = r8.getContent();     // Catch: Exception -> L31
        if (r8.getType() == IMSecType.IST_TEXT.getValue()) goto L13;
        if (r8.getType() == IMSecType.IST_TAT.getValue()) goto L20;
        if (r8.getType() != IMSecType.IST_SET_BULLETIN.getValue()) goto L36;
        String r9 = com.yy.base.utils.json.a.f(r7).optString("bulletin");     // Catch: Exception -> L31
        r4.append(p1.v(R.string.tips_notice, new Object[]{r9}));     // Catch: Exception -> L31
        r15.setSessionTips(com.yy.base.utils.x0.l(R.string.title_session_group_notice, new Object[]{r9}));     // Catch: Exception -> L31
        goto L36
    L20:
        JSONObject r10 = com.yy.base.utils.json.a.f(r7);     // Catch: Exception -> L31
        String r11 = r10.optString("nick");     // Catch: Exception -> L31
        long r12 = r10.optLong("uid");     // Catch: Exception -> L31
        String r13 = "@" + r11 + " ";     // Catch: Exception -> L31
        if (r12 != com.yy.appbase.account.b.n()) goto L24;
        r15.setAtMeMsg(true);     // Catch: Exception -> L31
    L24:
        if (TextUtils.isEmpty(r10.optString("robotId", "")) == true) goto L26;
        r15.setRobotMsgType(2);     // Catch: Exception -> L31
        com.yy.hiyo.channel.base.bean.r r14 = new com.yy.hiyo.channel.base.bean.r();     // Catch: Exception -> L31
        r14.g = r10.optString("robotId", "");     // Catch: Exception -> L31
        r15.setChannelRobotInfo(r14);     // Catch: Exception -> L31
    L26:
        r4.e().w(r13, new Object[]{new ForegroundColorSpan(com.yy.hiyo.component.publicscreen.e0.a.a())}).k(new a(r15, r12)).g();     // Catch: Exception -> L31
        goto L36
    L13:
        EmojiManager r16 = EmojiManager.INSTANCE;     // Catch: Exception -> L31
        if (r3 == false) goto L16;
        int r17 = EmojiManager.PARTY_3D_EMOJI_WIDTH;     // Catch: Exception -> L31
    L17:
        r4.append(r16.getExpressionString(r7, r17));     // Catch: Exception -> L31
        r15.setExtend(r8.getExtention());     // Catch: Exception -> L31
        r15.setLinkMap(r8.getLinkMap());     // Catch: Exception -> L31
        goto L36
    L16:
        r17 = EmojiManager.DEFAULT_EMOJI_WIDTH;     // Catch: Exception -> L31
    L33:
        r4.y(new b(r15));
        r4.build();
        return;
    L31:
        r1 = r7;
    L32:
        com.yy.base.logger.m.d("PureMsgTransform", "on parse error!!!content:%s", new Object[]{r1});
        goto L33
    }

    public PureTextMsg g(String r2, BaseImMsg r3) {
        PureTextMsg r0 = new PureTextMsg(r3);
        h(r2, r0);
        return r0;
    }
}
