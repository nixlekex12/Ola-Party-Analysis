package com.yy.hiyo.channel.base.db;

import com.yy.appbase.data.BaseCImMsgBean;
import com.yy.appbase.data.CMsgSectionBean;
import com.yy.appbase.data.ChannelMsgsBean;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.bean.MsgSection;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.hiyo.channel.publicscreen.BaseImMsgWrap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class b extends com.yy.appbase.db.b {
    private a f;

    public interface a {
        BaseImMsg a(String r1, BaseImMsg r2);
    }

    public b(long r1) {
        super(r1);
    }

    private BaseCImMsgBean B(BaseImMsg r4) {
        BaseCImMsgBean r0 = new BaseCImMsgBean();
        r0.msgState = r4.getMsgState();
        r0.msgId = r4.getMsgId();
        r0.cseq = r4.getCseq();
        r0.flags = r4.getFlags();
        r0.cid = r4.getCid();
        r0.role = r4.getRole();
        r0.ts = r4.getTs();
        r0.from = r4.getFrom();
        r0.pid = r4.getPid();
        r0.cname = r4.getChannelName();
        r0.avatar = r4.getAvatarUrl();
        r0.sex = r4.getSex();
        r0.nick = r4.getNick();
        if (r4.getSections() == null) goto L5;
        int r1 = r4.getSections().size();
    L6:
        if (r1 <= 0) goto L13;
        Iterator<MsgSection> r5 = r4.getSections().iterator();
    L9:
        if (r5.hasNext() == false) goto L13;
        CMsgSectionBean r2 = C(r5.next());
        if (r2 == null) goto L9;
        super.f(r0, r2);
    L13:
        return r0;
    L5:
        r1 = 0;
        goto L6
    }

    private CMsgSectionBean C(MsgSection r3) {
        if (r3 == null) goto L4;
        CMsgSectionBean r0 = new CMsgSectionBean();
        r0.color = r3.getColor();
        r0.content = r3.getContent();
        r0.extention = r3.getExtention();
        r0.jump = r3.getJump();
        r0.type = r3.getType();
        return r0;
    L4:
        return null;
    }

    private MsgSection D(CMsgSectionBean r3) {
        if (r3 == null) goto L4;
        MsgSection r0 = new MsgSection();
        r0.setColor(r3.color);
        r0.setContent(r3.content);
        r0.setExtention(r3.extention);
        r0.setJump(r3.jump);
        r0.setType(r3.type);
        return r0;
    L4:
        return null;
    }

    private BaseImMsg E(BaseCImMsgBean r5) {
        ArrayList r0 = new ArrayList();
        BaseImMsgWrap r1 = new BaseImMsgWrap();
        r1.setMsgState(r5.msgState);
        r1.setMsgId(r5.msgId);
        r1.setTs(r5.ts);
        r1.setCseq(r5.cseq);
        r1.setFlags(r5.flags);
        r1.setFrom(r5.from);
        r1.setCid(r5.cid);
        r1.setRole(r5.role);
        r1.setId(r5.id);
        r1.setPid(r5.pid);
        r1.setChannelName(r5.cname);
        r1.setNick(r5.nick);
        r1.setAvatarUrl(r5.avatar);
        r1.setSex(r5.sex);
        int r2 = k(r5);
        if (r2 <= 0) goto L14;
        List<CMsgSectionBean> r6 = l(r5, r2);
        if (r6 == null) goto L14;
        if (r6.size() <= 0) goto L14;
        Iterator<CMsgSectionBean> r7 = r6.iterator();
    L10:
        if (r7.hasNext() == false) goto L14;
        MsgSection r3 = D(r7.next());
        if (r3 == null) goto L10;
        r0.add(r3);
    L14:
        r1.setSections(r0);
        return r1;
    }

    public com.yy.hiyo.channel.base.db.a A(String r7) {
        ChannelMsgsBean r8 = h(r7);
        if (r8 != null) goto L35;
        return null;
    L35:
        com.yy.hiyo.channel.base.db.a r1 = new com.yy.hiyo.channel.base.db.a();     // Catch: Throwable -> L32
        r1.d = r8.lastMsgId;     // Catch: Throwable -> L32
        r1.e = r8.lastNotHiidenMsgId;     // Catch: Throwable -> L32
        r1.c = r8.lastReadMsgId;     // Catch: Throwable -> L32
        r1.f = r8.unreadNum;     // Catch: Throwable -> L32
        int r2 = super.j(r8);     // Catch: Throwable -> L32
        r1.b = r2;     // Catch: Throwable -> L32
        if (r2 > 0) goto L9;
        r1.a = new ArrayList();     // Catch: Throwable -> L32
        return r1;
    L9:
        int r3 = r2 - 50;     // Catch: Throwable -> L32
        if (r3 > 0) goto L13;
        r3 = 0;
    L13:
        List<BaseCImMsgBean> r9 = i(r8, r3, r2);     // Catch: Throwable -> L32
        if (r9 != null) goto L16;
    L30:
        r1.a = new ArrayList();     // Catch: Throwable -> L32
        return r1;
    L16:
        if (r9.size() <= 0) goto L30;
        r1.a = new ArrayList(r9.size());     // Catch: Throwable -> L32
        Iterator<BaseCImMsgBean> r10 = r9.iterator();     // Catch: Throwable -> L32
    L20:
        if (r10.hasNext() == false) goto L29;
        BaseCImMsgBean r4 = r10.next();     // Catch: Throwable -> L32
        if (r4 == null) goto L20;
        BaseImMsg r5 = E(r4);     // Catch: Throwable -> L32
        if (r5 == null) goto L20;
        a r6 = this.f;     // Catch: Throwable -> L32
        if (r6 == null) goto L20;
        r1.a.add(r6.a(r5.getMsgId(), r5));     // Catch: Throwable -> L32
        goto L20
    L29:
        return r1;
    L32:
        th = move-exception;
        m.e("ChannelMsgLocal", th);
        return null;
    }

    public BaseImMsg F(String r11, String r12, BaseImMsg r13) {
        ChannelMsgsBean r2 = h(r11);     // Catch: Throwable -> L36
        if (r2 != null) goto L6;
        return null;
    L6:
        int r3 = super.j(r2);     // Catch: Throwable -> L36
        if (r3 <= 0) goto L22;
        List<BaseCImMsgBean> r4 = super.i(r2, 0, r3);     // Catch: Throwable -> L36
        int r6 = -1;
        if (r4 != null) goto L11;
    L19:
        BaseCImMsgBean r8 = null;
    L20:
        if (r8 == null) goto L24;
        super.o(r2, r8);     // Catch: Throwable -> L36
        super.d(r2, r6, B(r13));     // Catch: Throwable -> L36
    L24:
        if (ChannelDefine.a == true) goto L30;
        Object[] r7 = new Object[3];     // Catch: Throwable -> L36
        r7[0] = r12;     // Catch: Throwable -> L36
        if (r8 == null) goto L28;
        String r14 = r8.toString();     // Catch: Throwable -> L36
    L29:
        r7[1] = r14;     // Catch: Throwable -> L36
        r7[2] = r13.toString();     // Catch: Throwable -> L36
        m.l("ChannelMsgLocal", "replace msgId:%s,item:%d,newItem:%s", r7);     // Catch: Throwable -> L36
        goto L30
    L28:
        r14 = "";
    L30:
        if (r8 == null) goto L32;
        r(r11, r2);     // Catch: Throwable -> L36
    L32:
        if (r8 == null) goto L35;
        return E(r8);
    L35:
        return null;
    L11:
        if (r4.size() <= 0) goto L19;
        r8 = null;
        r6 = r4.size() - 1;     // Catch: Throwable -> L36
        int r9 = -1;
    L13:
        if (r6 < 0) goto L18;
        r8 = r4.get(r6);     // Catch: Throwable -> L36
        if (p1.k(r8.msgId, r12) == true) goto L20;
        r9 = r6;
        r6 = r6 - 1;     // Catch: Throwable -> L36
        goto L13
    L18:
        r6 = r9;
        goto L20
    L22:
        r8 = null;
    L36:
        th = move-exception;
        m.e("ChannelMsgLocal", th);
        return null;
    }

    public void G(a r1) {
        this.f = r1;
    }

    public void H(String r9, com.yy.hiyo.channel.base.db.a r10) {
        if (h(r9) != null) goto L5;
        return;
    L5:
        super.t(r9, r10.f, r10.c, r10.d, r10.e);
    }

    public void I(String r17, BaseImMsg r18, String r19, long r20) {
        if (r18 == null) goto L45;
        if (r18.getDBId() < 0) goto L45;
        ChannelMsgsBean r5 = h(r17);     // Catch: Throwable -> L41
        if (r5 != null) goto L10;
        return;
    L10:
        int r6 = super.j(r5);     // Catch: Throwable -> L41
        if (r6 > 0) goto L14;
        return;
    L14:
        if (r18.getDBId() <= 0) goto L16;
        int r9 = super.m(r5, r18.getDBId());     // Catch: Throwable -> L41
    L17:
        if (r9 >= 0) goto L35;
        boolean r10 = p1.G(r19);     // Catch: Throwable -> L41
        List<BaseCImMsgBean> r3 = super.i(r5, 0, r6);     // Catch: Throwable -> L41
        if (r3 == null) goto L35;
        if (r3.size() <= 0) goto L35;
        int r7 = r3.size() - 1;     // Catch: Throwable -> L41
    L23:
        if (r7 < 0) goto L35;
        BaseCImMsgBean r2 = r3.get(r7);     // Catch: Throwable -> L41
        if (r10 == false) goto L32;
        if (r2.from != r18.getFrom()) goto L32;
        if (p1.k(r2.cseq, r18.getCseq()) == false) goto L32;
    L33:
        r9 = r7;
    L32:
        if (p1.k(r2.msgId, r18.getMsgId()) == true) goto L33;
        r7 = r7 - 1;     // Catch: Throwable -> L41
    L35:
        if (r9 < 0) goto L57;
        BaseCImMsgBean r4 = B(r18);     // Catch: Throwable -> L41
        q(r5, r9);     // Catch: Throwable -> L41
        super.d(r5, r9, r4);     // Catch: Throwable -> L41
        long r8 = r4.id;     // Catch: Throwable -> L41
        if (r8 <= 0) goto L39;
        r18.setId(r8);     // Catch: Throwable -> L41
    L39:
        r(r17, r5);     // Catch: Throwable -> L41
        return;
    L57:
        return;
    L16:
        r9 = -1;
    L41:
        th = move-exception;
        m.e("ChannelMsgLocal", th);
        return;
    L45:
        if (ChannelDefine.a == true) goto L59;
        Object[] r11 = new Object[2];
        if (r18 == null) goto L49;
        String r12 = r18.toString();
    L50:
        r11[0] = r12;
        r11[1] = String.valueOf(r18.getDBId());
        m.l("ChannelMsgLocal", "updateMsg msg:%s,dbID:%s", r11);
        return;
    L49:
        r12 = "";
        goto L50
    }

    @Override // com.yy.appbase.db.b
    public void g(String r1) {
        super.g(r1);
    }

    @Override // com.yy.appbase.db.b
    public void n() {
        super.n();
    }

    public void u(String r4, com.yy.hiyo.channel.base.db.a r5) {
        ChannelMsgsBean r0 = new ChannelMsgsBean();
        r0.lastNotHiidenMsgId = r5.e;
        r0.groupId = r4;
        r0.unreadNum = r5.f;
        r0.lastReadMsgId = r5.c;
        super.c(r4, r0);
    }

    public void v(String r10, BaseImMsg r11) {
        ChannelMsgsBean r0 = h(r10);     // Catch: Throwable -> L19
        if (r0 != null) goto L5;
        return;
    L5:
        int r1 = super.j(r0);     // Catch: Throwable -> L19
        if (r1 > 0) goto L8;
        return;
    L8:
        if (r1 <= 500) goto L17;
        long r3 = r0.unreadNum;     // Catch: Throwable -> L19
        if (r3 > 500) goto L13;
    L11:
        q(r0, 0);     // Catch: Throwable -> L19
        goto L17
    L13:
        if (r1 > r3) goto L11;
        if (r1 > 500) goto L11;
    L17:
        BaseCImMsgBean r2 = B(r11);     // Catch: Throwable -> L19
        super.e(r0, r2);     // Catch: Throwable -> L19
        r11.setId(r2.id);     // Catch: Throwable -> L19
        r(r10, r0);     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        m.e("ChannelMsgLocal", th);
    }

    public boolean w(String r6, long r7) {
        if (r7 >= 0) goto L23;
        return false;
    L23:
        ChannelMsgsBean r2 = h(r6);     // Catch: Throwable -> L20
        if (r2 != null) goto L9;
        return false;
    L9:
        if (super.j(r2) <= 0) goto L11;
        boolean r3 = super.p(r2, r7);     // Catch: Throwable -> L20
        super.r(r6, r2);     // Catch: Throwable -> L20
    L13:
        if (ChannelDefine.a == true) goto L19;
        Object[] r4 = new Object[2];     // Catch: Throwable -> L20
        r4[0] = Long.valueOf(r7);     // Catch: Throwable -> L20
        if (r3 == false) goto L17;
        int r8 = 1;
    L18:
        r4[1] = Integer.valueOf(r8);     // Catch: Throwable -> L20
        m.l("ChannelMsgLocal", "deleteMsg id:%s,result:%d", r4);     // Catch: Throwable -> L20
        goto L19
    L17:
        r8 = 0;
    L19:
        return r3;
    L11:
        r3 = false;
    L20:
        th = move-exception;
        m.e("ChannelMsgLocal", th);
        return false;
    }

    public boolean x(String r9, String r10) {
        ChannelMsgsBean r2 = h(r9);     // Catch: Throwable -> L31
        if (r2 != null) goto L6;
        return false;
    L6:
        int r3 = super.j(r2);     // Catch: Throwable -> L31
        if (r3 <= 0) goto L20;
        List<BaseCImMsgBean> r4 = super.i(r2, 0, r3);     // Catch: Throwable -> L31
        BaseCImMsgBean r5 = null;
        if (r4 != null) goto L11;
    L18:
        if (r5 == null) goto L20;
        super.o(r2, r5);     // Catch: Throwable -> L31
        boolean r6 = true;
    L22:
        if (ChannelDefine.a == true) goto L28;
        Object[] r7 = new Object[2];     // Catch: Throwable -> L31
        r7[0] = r10;     // Catch: Throwable -> L31
        if (r6 == false) goto L26;
        int r11 = 1;
    L27:
        r7[1] = Integer.valueOf(r11);     // Catch: Throwable -> L31
        m.l("ChannelMsgLocal", "deleteMsg msgId:%s,result:%d", r7);     // Catch: Throwable -> L31
        goto L28
    L26:
        r11 = 0;
    L28:
        if (r6 == false) goto L30;
        r(r9, r2);     // Catch: Throwable -> L31
    L30:
        return r6;
    L11:
        if (r4.size() <= 0) goto L18;
        int r8 = r4.size() - 1;     // Catch: Throwable -> L31
    L13:
        if (r8 < 0) goto L18;
        r5 = r4.get(r8);     // Catch: Throwable -> L31
        if (p1.k(r5.msgId, r10) == true) goto L18;
        r8 = r8 - 1;     // Catch: Throwable -> L31
    L20:
        r6 = false;
    L31:
        th = move-exception;
        m.e("ChannelMsgLocal", th);
        return false;
    }

    public BaseImMsg y(String r9, String r10) {
        ChannelMsgsBean r2 = h(r9);     // Catch: Throwable -> L30
        if (r2 != null) goto L6;
        return null;
    L6:
        int r3 = super.j(r2);     // Catch: Throwable -> L30
        if (r3 <= 0) goto L18;
        List<BaseCImMsgBean> r4 = super.i(r2, 0, r3);     // Catch: Throwable -> L30
        if (r4 == null) goto L18;
        if (r4.size() <= 0) goto L18;
        int r5 = r4.size() - 1;     // Catch: Throwable -> L30
        BaseCImMsgBean r6 = null;
    L13:
        if (r5 < 0) goto L20;
        r6 = r4.get(r5);     // Catch: Throwable -> L30
        if (p1.k(r6.msgId, r10) == true) goto L20;
        r5 = r5 - 1;     // Catch: Throwable -> L30
    L20:
        if (ChannelDefine.a == true) goto L26;
        Object[] r7 = new Object[3];     // Catch: Throwable -> L30
        r7[0] = r9;     // Catch: Throwable -> L30
        r7[1] = r10;     // Catch: Throwable -> L30
        if (r6 == null) goto L24;
        String r11 = r6.toString();     // Catch: Throwable -> L30
    L25:
        r7[2] = r11;     // Catch: Throwable -> L30
        m.l("ChannelMsgLocal", "find cid:%s, msgId:%s,item:%s", r7);     // Catch: Throwable -> L30
        goto L26
    L24:
        r11 = "";
    L26:
        if (r6 == null) goto L29;
        return E(r6);
    L29:
        return null;
    L18:
        r6 = null;
    L30:
        th = move-exception;
        m.e("ChannelMsgLocal", th);
        return null;
    }

    public List<BaseImMsg> z(String r6) {
        ArrayList r1 = new ArrayList();
        ChannelMsgsBean r2 = h(r6);     // Catch: Throwable -> L21
        if (r2 != null) goto L7;
        return null;
    L7:
        int r3 = super.j(r2);     // Catch: Throwable -> L21
        if (r3 <= 0) goto L18;
        List<BaseCImMsgBean> r4 = super.i(r2, 0, r3);     // Catch: Throwable -> L21
        if (r4 == null) goto L18;
        if (r4.isEmpty() == true) goto L18;
        Iterator r5 = new ArrayList(r4).iterator();     // Catch: Throwable -> L21
    L15:
        if (r5.hasNext() == false) goto L18;
        r1.add(E((BaseCImMsgBean) r5.next()));     // Catch: Throwable -> L21
    L18:
        if (ChannelDefine.a == true) goto L20;
        m.l("ChannelMsgLocal", "find cid:%s, item:%s", new Object[]{r6, ""});     // Catch: Throwable -> L21
    L20:
        return r1;
    L21:
        th = move-exception;
        m.e("ChannelMsgLocal", th);
        return r1;
    }
}
