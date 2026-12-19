package com.yy.hiyo.component.publicscreen.transform;

import android.os.Message;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.annotation.NonNull;
import biz.IMSecType;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.p1;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.base.bean.NotifyDataDefine;
import com.yy.hiyo.channel.cbase.publicscreen.msg.SysTextMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.weight.span.ChainSpan;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class x0 extends d {
    private static final int[] a = null;
    private static final int[] b = null;

    class a implements com.yy.hiyo.bbs.base.callback.g {
        final /* synthetic */ String a;
        final /* synthetic */ SysTextMsg b;
        final /* synthetic */ x0 c;

        a(x0 r1, String r2, SysTextMsg r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        public static /* synthetic */ void b(String r0, SysTextMsg r1) {
            c(r0, r1);
        }

        private static /* synthetic */ void c(String r2, SysTextMsg r3) {
            Message r0 = Message.obtain();
            r0.what = com.yy.hiyo.channel.base.bean.a.x;
            r0.obj = r2;
            r3.getIFuncBridge().a(r0);
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void a(@NotNull TagBean r7) {
            StringBuilder r0 = new StringBuilder();
            r0.append("#");
            if (r7 == null) goto L5;
            String r1 = r7.getMText();
        L6:
            r0.append(r1);
            String r2 = r0.toString();
            String r3 = com.yy.base.utils.x0.l(R.string.short_tips_channel_tag_changed, new Object[]{r2});
            int r4 = r3.indexOf(r2);
            int r5 = r2.length() + r4;
            if (r4 < 0) goto L15;
            if (r5 < 0) goto L15;
            if (r4 > r5) goto L15;
            if (r5 > (r3.length() - 1)) goto L15;
            SpannableString r8 = new SpannableString(r3);
            r8.setSpan(com.yy.weight.span.f.d().a(true).c(-16739841).e(12).b(), r4, r5, 17);
            final String r6 = this.a;
            final SysTextMsg r9 = this.b;
            r8.setSpan(ChainSpan.ClickSpan.a(new w0(r6, r9)), r4, r5, 17);
            this.b.setSysMsg(r8);
            return;
        L15:
            com.yy.base.logger.m.d("SysMsgTransform", "inflateTagUpdated text:%s, tagBean:%s, start:%s,end:%s", new Object[]{r3, r7, Integer.valueOf(r4), Integer.valueOf(r5)});
            return;
        L5:
            r1 = "";
            goto L6
        }

        @Override // com.yy.hiyo.bbs.base.callback.g
        public void onError() {
            this.b.setValid(false);
        }
    }

    private static class b extends ClickableSpan {
        long a;
        BaseImMsg b;

        public b(long r1, BaseImMsg r3) {
            this.a = r1;
            this.b = r3;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(@NonNull View r4) {
            BaseImMsg r5 = this.b;
            if (r5 != null) goto L5;
            return;
        L5:
            if (r5.getIFuncBridge() == null) goto L9;
            this.b.getIFuncBridge().b(this.a, this.b);
            return;
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(@NonNull TextPaint r2) {
            super.updateDrawState(r2);
            r2.setUnderlineText(false);
        }
    }

    static {
        a = new int[]{R.string.short_tips_clg, R.string.short_tips_clg1};
        b = new int[]{R.string.short_tips_no_clg, R.string.short_tips_no_clg1, R.string.short_tips_no_clg2, R.string.short_tips_no_clg3};
    }

    public x0() {
    }

    public static void f(String r1, long r2, SpannableString r4, BaseImMsg r5) {
        if (p1.E(r1) == true) goto L12;
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.length() == 0) goto L15;
        b r0 = new b(r2, r5);
        int r3 = r4.toString().indexOf(r1);
        if (r3 < 0) goto L14;
        int r6 = r1.length() + r3;
        r4.setSpan(r0, r3, r6, 17);
        r4.setSpan(new ForegroundColorSpan(com.yy.hiyo.component.publicscreen.e0.a.b()), r3, r6, 17);
        return;
    L14:
        return;
    L15:
        return;
    }

    private String g(BaseImMsg r3) {
        if (r3 != null) goto L6;
        return "";
    L6:
        if (r3.isShowChannelNick() == true) goto L9;
        return "";
    L9:
        return r3.getChannelNick();
    }

    private void h(SysTextMsg r5, String r6) {
        JSONArray r2 = com.yy.base.utils.json.a.f(r6).optJSONArray("tags");     // Catch: Exception -> L18
        if (r2 != null) goto L6;
    L16:
        r5.setValid(false);     // Catch: Exception -> L18
        return;
    L6:
        if (r2.length() <= 0) goto L16;
        String r3 = r2.optString(0, "");     // Catch: Exception -> L18
        if (com.yy.base.utils.r.e(r3) == false) goto L11;
    L15:
        r5.setValid(false);     // Catch: Exception -> L18
        return;
    L11:
        if (ServiceManagerProxy.e() == false) goto L15;
        if (ServiceManagerProxy.d().b(com.yy.hiyo.bbs.base.service.j.class) == false) goto L15;
        ((com.yy.hiyo.bbs.base.service.j) ServiceManagerProxy.d().U(com.yy.hiyo.bbs.base.service.j.class)).tD(r3, new a(this, r3, r5));     // Catch: Exception -> L18
        return;
    L18:
        e = move-exception;
        com.yy.base.logger.m.c("SysMsgTransform", "msg %s, content %s", e, new Object[]{r5, r6});
        r5.setValid(false);
    }

    public static NotifyDataDefine.Extention i(String r1) {
        NotifyDataDefine.Extention r2 = (NotifyDataDefine.Extention) com.yy.base.utils.json.a.j(r1, NotifyDataDefine.Extention.class);
        if (r2 != null) goto L6;
        r2 = new NotifyDataDefine.Extention();
    L6:
        if (r2.nick != null) goto L8;
        r2.nick = "";
    L8:
        return r2;
    }

    private void k(String r13, SysTextMsg r14) {
        List<MsgSection> r15 = r14.getSections();
        if (r15 != null) goto L5;
    L191:
        r14.setValid(false);
        return;
    L5:
        if (r15.isEmpty() == true) goto L191;
        MsgSection r16 = r15.get(0);
        String r1 = r16.getContent();
        String r2 = r16.getExtention();
        int r3 = r16.getType();
        if (com.yy.base.env.l.E() == false) goto L9;
    L10:
        com.yy.base.logger.m.l("SysMsgTransform", "type:%d, content:%s, extends:%s", new Object[]{Integer.valueOf(r3), r1, r2});
    L12:
        if (r3 != IMSecType.IST_TEXT.getValue()) goto L15;
    L13:
        r14.setSysMsg(r1);
        return;
    L15:
        if (r3 != IMSecType.IST_SET_NAME.getValue()) goto L26;
        NotifyDataDefine.SetName r17 = (NotifyDataDefine.SetName) com.yy.base.utils.json.a.j(r1, NotifyDataDefine.SetName.class);
        NotifyDataDefine.Extention r4 = i(r2);
        String r5 = r4.nick;
        String r6 = g(r14);
        if (com.yy.base.utils.r.e(r6) == true) goto L19;
        r5 = r6;
    L19:
        if (r17 == null) goto L191;
        if (r17.type == 1) goto L191;
        SpannableString r0 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_channel_rename_group_msg, new Object[]{r5, r17.name}));
    L23:
        long r7 = r4.uid;
    L24:
        f(r5, r7, r0, r14);
        r14.setSysMsg(r0);
        return;
    L26:
        if (r3 != IMSecType.IST_SET_BULLETIN.getValue()) goto L32;
        r14.setSysMsg(com.yy.base.utils.json.a.f(r16.getContent()).optString("bulletin"));     // Catch: JSONException -> L29
        return;
    L29:
        e = move-exception;
        e.printStackTrace();
        goto L191
    L32:
        if (r3 != IMSecType.IST_RISK_TIPS.getValue()) goto L37;
        if (r14.getFrom() != com.yy.appbase.account.b.n()) goto L191;
    L37:
        if (r3 != IMSecType.IST_BANNED.getValue()) goto L64;
        NotifyDataDefine.SpeakBan r18 = (NotifyDataDefine.SpeakBan) com.yy.base.utils.json.a.j(r1, NotifyDataDefine.SpeakBan.class);
        r4 = i(r2);
        r5 = r4.nick;
        String r8 = g(r14);
        if (com.yy.base.utils.r.e(r8) == true) goto L41;
        r5 = r8;
    L41:
        if (r18 == null) goto L191;
        if (r18.uid != com.yy.appbase.account.b.n()) goto L50;
        if (r18.banned == false) goto L47;
        int r19 = R.string.tips_channel_has_been_baned;
    L48:
        r0 = new SpannableString(com.yy.base.utils.x0.l(r19, new Object[]{r5}));
        goto L23
    L47:
        r19 = R.string.tips_channel_has_been_unbaned;
        goto L48
    L50:
        if (r4.uid != com.yy.appbase.account.b.n()) goto L58;
        if (r18.banned == false) goto L54;
        int r9 = R.string.tips_channel_band_someone;
    L55:
        SpannableString r10 = new SpannableString(com.yy.base.utils.x0.l(r9, new Object[]{r18.nick}));
        String r11 = r18.nick;
        long r12 = r18.uid;
    L56:
        f(r11, r12, r10, r14);
        r14.setSysMsg(r10);
        return;
    L54:
        r9 = R.string.tips_channel_unband_someone;
        goto L55
    L58:
        if (r18.banned == false) goto L60;
        int r20 = R.string.tips_channel_someone_baned;
    L61:
        SpannableString r21 = new SpannableString(com.yy.base.utils.x0.l(r20, new Object[]{r18.nick, r5}));
        f(r18.nick, r18.uid, r21, r14);
        f(r5, r4.uid, r21, r14);
    L62:
        r14.setSysMsg(r21);
        return;
    L60:
        r20 = R.string.tips_channel_someone_unbaned;
        goto L61
    L64:
        if (r3 != IMSecType.IST_KICKOFF.getValue()) goto L71;
        NotifyDataDefine.KickOff r110 = (NotifyDataDefine.KickOff) com.yy.base.utils.json.a.j(r1, NotifyDataDefine.KickOff.class);
        NotifyDataDefine.Extention r22 = i(r2);
        String r23 = r22.nick;
        String r24 = g(r14);
        if (com.yy.base.utils.r.e(r24) == true) goto L68;
        r23 = r24;
    L68:
        if (r110 == null) goto L191;
        r21 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_channel_kickooff_msg, new Object[]{r23, r110.nick}));
        f(r23, r22.uid, r21, r14);
        f(r110.nick, r110.uid, r21, r14);
        goto L62
    L71:
        if (r3 != IMSecType.IST_SET_SPEAKMODE.getValue()) goto L84;
        NotifyDataDefine.SetSpeakMode r111 = (NotifyDataDefine.SetSpeakMode) com.yy.base.utils.json.a.j(r1, NotifyDataDefine.SetSpeakMode.class);
        r4 = i(r2);
        r5 = r4.nick;
        String r25 = g(r14);
        if (com.yy.base.utils.r.e(r25) == true) goto L75;
        r5 = r25;
    L75:
        if (r111 == null) goto L191;
        int r112 = r111.mode;
        if (r112 != 1) goto L79;
        r0 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_channel_speak_not_ban, new Object[]{r5}));
        goto L23
    L79:
        if (r112 != 3) goto L81;
        r0 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_channel_speak_ban_all, new Object[]{r5}));
        goto L23
    L81:
        if (r112 != 2) goto L191;
        r0 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_channel_speak_ban_tourist, new Object[]{r5}));
        goto L23
    L84:
        if (r3 != IMSecType.IST_SET_JOINMODE.getValue()) goto L102;
        NotifyDataDefine.SetJoinChannelMode r113 = (NotifyDataDefine.SetJoinChannelMode) com.yy.base.utils.json.a.j(r1, NotifyDataDefine.SetJoinChannelMode.class);
        r4 = i(r2);
        r5 = r4.nick;
        String r26 = g(r14);
        if (com.yy.base.utils.r.e(r26) == true) goto L88;
        r5 = r26;
    L88:
        if (r113 == null) goto L191;
        int r114 = r113.mode;
        if (r114 == 2) goto L92;
        if (r114 != 1) goto L191;
        if (r4.uid != com.yy.appbase.account.b.n()) goto L100;
        int r115 = R.string.tips_channel_join_mode_you_close;
    L94:
        r14.setSysMsg(com.yy.base.utils.x0.k(r115));
        return;
    L100:
        r0 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_channel_join_mode_someone_close, new Object[]{r5}));
        goto L23
    L92:
        if (r4.uid != com.yy.appbase.account.b.n()) goto L95;
        r115 = R.string.tips_channel_join_mode_you_open;
        goto L94
    L95:
        r0 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_channel_join_mode_someone_open, new Object[]{r5}));
        goto L23
    L102:
        if (r3 == IMSecType.IST_ACCEPT_ROLE.getValue()) goto L191;
        r5 = "";
        if (r3 != IMSecType.IST_USER_ROLE_CHANGE.getValue()) goto L126;
        NotifyDataDefine.UserRoleChange r116 = (NotifyDataDefine.UserRoleChange) com.yy.base.utils.json.a.j(r1, NotifyDataDefine.UserRoleChange.class);
        if (r116 == null) goto L191;
        if (r116.oldRoleType != 1) goto L191;
        if (r116.roleType != 5) goto L191;
        if (com.yy.appbase.account.b.n() != r116.uid) goto L115;
        r14.setSysMsg(com.yy.base.utils.x0.k(R.string.tips_you_has_join));
        r14.setType(1);
        return;
    L115:
        r7 = 0;
        NotifyDataDefine.NotifyUserInfo r27 = r116.changedUserInfo;
        if (r27 == null) goto L118;
        r5 = r27.nick;
        r7 = r27.uid;
    L118:
        r14.setType(1);
        if ("3".equals(r116.type) == false) goto L124;
        long r28 = com.yy.appbase.account.b.n();
        NotifyDataDefine.NotifyUserInfo r29 = r116.operatorUserInfo;
        if (r28 != r29.uid) goto L123;
        r0 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_channel_invite_by_your, new Object[]{r5}));
        goto L24
    L123:
        r10 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_channel_invite_by_member, new Object[]{r5, r29.nick}));
        f(r5, r7, r10, r14);
        NotifyDataDefine.NotifyUserInfo r117 = r116.operatorUserInfo;
        r11 = r117.nick;
        r12 = r117.uid;
        goto L56
    L124:
        r0 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_someone_has_join, new Object[]{r5}));
        goto L24
    L126:
        if (r3 != IMSecType.IST_JOIN_APPROVE.getValue()) goto L140;
        NotifyDataDefine.JoinApprove r118 = (NotifyDataDefine.JoinApprove) com.yy.base.utils.json.a.j(r1, NotifyDataDefine.JoinApprove.class);
        if (r118 == null) goto L138;
        NotifyDataDefine.NotifyUserInfo r30 = r118.applyUserInfo;
        if (r30 == null) goto L191;
        r5 = r30.nick;
        boolean r119 = r118.accept;
        r7 = r30.uid;
        if (r119 == true) goto L191;
        if (r7 != com.yy.appbase.account.b.n()) goto L137;
        r115 = R.string.tips_channel_you_join_reject;
        goto L94
    L137:
        r0 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_channel_join_reject, new Object[]{r5}));
        goto L24
    L138:
        r14.setValid(false);
        com.yy.base.logger.m.d("SysMsgTransform", "ESTJoinApprove!!!", new Object[0]);
        return;
    L140:
        if (r3 != IMSecType.IST_WITHDRAW.getValue()) goto L158;
        JSONObject r120 = com.yy.base.utils.json.a.f(r1);     // Catch: JSONException -> L155
        r120.optString("sid");     // Catch: JSONException -> L155
        String r31 = r120.optString("msgid");     // Catch: JSONException -> L155
        int r32 = r120.optInt("wtype", 0);     // Catch: JSONException -> L155
        if (r32 != 2) goto L145;
        r5 = r120.optString("nick", "");     // Catch: JSONException -> L155
    L145:
        if (p1.E(r31) == false) goto L148;
        r14.setValid(false);     // Catch: JSONException -> L155
        return;
    L148:
        if (r32 != 1) goto L150;
    L149:
        r14.setValid(false);     // Catch: JSONException -> L155
        return;
    L150:
        if (r32 != 0) goto L152;
        r14.setSysMsg(com.yy.base.utils.x0.k(R.string.tips_group_report_withdraw_msg));     // Catch: JSONException -> L155
        return;
    L152:
        if (r32 != 2) goto L149;
        SpannableString r33 = new SpannableString(com.yy.base.utils.x0.l(R.string.tips_group_user_withdraw_msg, new Object[]{r5}));     // Catch: JSONException -> L155
        f(r5, r14.getFrom(), r33, r14);     // Catch: JSONException -> L155
        r14.setSysMsg(r33);     // Catch: JSONException -> L155
        return;
    L155:
        e = move-exception;
        e.printStackTrace();
        r14.setValid(false);
        com.yy.base.logger.m.d("FTRoomGroupSigNotify", "parse hide msg exception!!!content:%s", new Object[]{r1});
        return;
    L158:
        if (r3 != IMSecType.IST_CLG_LABELTIP.getValue()) goto L182;
        NotifyDataDefine.Challenge r121 = (NotifyDataDefine.Challenge) com.yy.base.utils.json.a.j(r1, NotifyDataDefine.Challenge.class);
        if (r121 == null) goto L191;
        int r34 = r121.type;
        if (r34 != 2) goto L167;
        GameInfo r35 = ((com.yy.hiyo.game.service.i) ServiceManagerProxy.d().U(com.yy.hiyo.game.service.i.class)).getGameInfoByGid(r121.gid);
        if (r35 == null) goto L166;
        r5 = r35.getGname();
    L166:
        String r36 = com.yy.base.utils.x0.l(R.string.short_tips_clg_result, new Object[]{com.yy.appbase.util.z.a(r121.nick), r5, com.yy.appbase.util.z.a(r121.fNick)});
    L180:
        r10 = new SpannableString(r36);
        f(com.yy.appbase.util.z.a(r121.nick), r121.uid, r10, r14);
        r11 = com.yy.appbase.util.z.a(r121.fNick);
        r12 = r121.fUid;
        goto L56
    L167:
        if (r34 != 0) goto L172;
        double r37 = Math.random();
        int[] r38 = a;
        int r39 = (int) (r37 * ((double) r38.length));
        if (r39 >= r38.length) goto L171;
        int r40 = r38[r39];
    L174:
        if (r121.type != 1) goto L179;
        double r41 = Math.random();
        int[] r42 = b;
        int r43 = (int) (r41 * ((double) r42.length));
        if (r43 >= r42.length) goto L178;
        r40 = r42[r43];
        goto L179
    L178:
        r40 = R.string.short_tips_no_clg;
    L179:
        r36 = com.yy.base.utils.x0.l(r40, new Object[]{com.yy.appbase.util.z.a(r121.nick)});
        goto L180
    L171:
        r40 = R.string.short_tips_clg;
        goto L174
    L172:
        r40 = 0;
        goto L174
    L182:
        if (r3 != IMSecType.IST_SET_TAGS.getValue()) goto L187;
        if (com.yy.base.utils.r.e(r1) == true) goto L206;
        h(r14, r1);
        return;
    L206:
        return;
    L187:
        if (r3 != IMSecType.IST_GAME_CHANNEL_BULLETIN_MSG.getValue()) goto L191;
        if (com.yy.base.utils.r.e(r1) == true) goto L191;
    L9:
        if (com.yy.base.logger.m.o() == true) goto L12;
        goto L10
    }

    public SysTextMsg j(String r2, BaseImMsg r3) {
        SysTextMsg r0 = new SysTextMsg(r3);
        k(r2, r0);
        return r0;
    }
}
