package com.yy.hiyo.channel.module.main.enter;

import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.f1;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.ChannelDefine;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.bean.h1;
import com.yy.hiyo.channel.base.bean.j1;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.base.bean.x;
import com.yy.hiyo.channel.base.e0;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.module.main.z;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.j0;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
public class h {

    class a implements y.c {
        final /* synthetic */ com.yy.hiyo.channel.base.service.j a;
        final /* synthetic */ EnterParam b;

        a(com.yy.hiyo.channel.base.service.j r1, EnterParam r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(String r1, int r2, String r3, Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(String r40, ChannelDetailInfo r41) {
            ChannelDetailInfo r1 = r41;
            String r2 = this.a.e();
            ChannelPluginData r3 = this.a.R2().yf();
            if (r3 == null) goto L7;
            String r4 = r3.getPluginId();
            if (p1.E(r4) == false) goto L8;
            r4 = h.e(r3.getMode());
        L8:
            String r9 = (String) this.b.getExtra("follow_uid", "");
            if (r1 != null) goto L11;
        L13:
            String r12 = "2";
        L14:
            if (r1 != null) goto L16;
        L18:
            String r13 = "2";
        L19:
            long r6 = System.currentTimeMillis();
            EnterParam r8 = this.b;
            int r10 = r8.entry;
            Boolean r11 = Boolean.FALSE;
            boolean r14 = ((Boolean) r8.getExtra("IS_GUIDE_ENTER", r11)).booleanValue();
            boolean r5 = ((Boolean) this.b.getExtra("IS_ENTER_BY_PWD", r11)).booleanValue();
            String r16 = "1";
            String r17 = r13;
            j1 r19 = (j1) this.b.getExtra("ROOM_LIST_EVENT", null);
            if (r10 != 3) goto L22;
            Boolean r20 = Boolean.valueOf(r14);
        L23:
            boolean r15 = ((Boolean) this.b.getExtra("from_radio_video", r11)).booleanValue();
            if (this.b.entry == 24) goto L28;
            if (r15 == true) goto L28;
            String r25 = "2";
        L29:
            long r22 = 0;
            String r18 = "0";
            if (r1 != null) goto L32;
        L59:
            String r32 = r2;
            String r30 = "0";
            String r31 = r9;
            String r26 = r12;
            String r7 = "";
            int r29 = 0;
        L60:
            boolean r21 = com.yy.appbase.permission.helper.e.v(this.a.getContext());
            if (r19 == null) goto L63;
            String r23 = r19.x();
        L65:
            if (TextUtils.isEmpty(r23) == false) goto L67;
            r23 = (String) this.b.getExtra("token", "");
        L67:
            String r33 = r23;
            boolean r34 = ((Boolean) this.b.getExtra("key_if_screen", Boolean.FALSE)).booleanValue();
            j1 r24 = (j1) this.b.getExtra("ROOM_LIST_EVENT", null);
            if (r24 == null) goto L70;
            String r35 = r24.d();
        L71:
            RoomTrack r27 = RoomTrack.INSTANCE;
            String r28 = String.valueOf(r10);
            String r110 = (String) this.b.getExtra("enter_room_push", "");
            String r36 = String.valueOf(r6);
            if (com.yy.base.utils.r.e(r4) == true) goto L75;
            r30 = r4;
        L75:
            if (r5 == false) goto L77;
            String r111 = r16;
        L78:
            String r37 = (String) this.b.getExtra("JOIN_SESSION", "");
            if (r21 == true) goto L83;
            r16 = "2";
        L83:
            if (r41 == null) goto L85;
            r22 = r41.dynamicInfo.onlines;
        L85:
            Long r112 = Long.valueOf(r22);
            EnterParam r38 = this.b;
            r27.onEnterVoiceRoom(r28, r110, r36, r32, r30, r31, r20, r111, r26, r17, r37, r25, r16, r19, r112, r7, r29, r33, r38.preSource, r38.entryInfo, r38.roomDistributeType, r34, r35, (Map) r38.getExtra("key_hiido_extra", j0.h()));
            com.yy.base.logger.m.l("EnterStatsHelper", "trackEnterChannel.getChannelDetailInfo getChannelId %s, roomId %s, sessionId %s", new Object[]{this.a.e(), r32, this.b.getExtra("JOIN_SESSION", "")});
            h.a(r32, (String) this.b.getExtra("JOIN_SESSION", ""));
            return;
        L77:
            r111 = "2";
            goto L78
        L70:
            r35 = "";
            goto L71
        L63:
            r23 = null;
            goto L65
        L32:
            if (this.a.T2() == null) goto L59;
            if (this.a.t3() == null) goto L59;
            StringBuilder r113 = new StringBuilder();
            Iterator<m1> r114 = this.a.T2().E().iterator();
            int r210 = 0;
        L37:
            if (r114.hasNext() == false) goto L54;
            m1 r115 = r114.next();
            String r211 = r12;
            Iterator<m1> r212 = r114;
            if (r115.b <= 0) goto L41;
            r210 = r210 + 1;
        L41:
            r113.append(ContainerUtils.FIELD_DELIMITER);
            String r39 = r18;
            String r116 = r9;
            r113.append(r115.b);
            r113.append(ContainerUtils.FIELD_DELIMITER);
            String r310 = r2;
            if (r115.b != r1.baseInfo.ownerUid) goto L44;
            String r42 = r16;
        L45:
            r113.append(r42);
            r113.append(ContainerUtils.FIELD_DELIMITER);
            if (e0.f(r115.c) == false) goto L48;
            String r43 = r39;
        L49:
            r113.append(r43);
            r113.append(ContainerUtils.FIELD_DELIMITER);
            if (e0.c(r115.c) == false) goto L52;
            String r44 = r16;
        L53:
            r113.append(r44);
            r1 = r41;
            r12 = r211;
            r114 = r212;
            r18 = r39;
            r9 = r116;
            r2 = r310;
            goto L37
        L52:
            r44 = r39;
            goto L53
        L48:
            r43 = r16;
            goto L49
        L44:
            r42 = r39;
            goto L45
        L54:
            r32 = r2;
            r30 = r18;
            r31 = r9;
            r26 = r12;
            if (r113.length() <= 0) goto L57;
            r7 = r113.substring(1);
        L58:
            r29 = r210;
            goto L60
        L57:
            r7 = "";
        L28:
            r25 = r16;
            goto L29
        L22:
            r20 = null;
            goto L23
        L16:
            if (r1.baseInfo.isOffcial == false) goto L18;
            r13 = "1";
            goto L19
        L11:
            if (r1.baseInfo.isSameCity == false) goto L13;
            r12 = "1";
            goto L14
        L7:
            r4 = "";
            goto L8
        }
    }

    public static class b extends com.yy.base.env.l.c {
        private static com.yy.hiyo.channel.base.service.plugin.a.b E;

        class a implements Runnable {
            final /* synthetic */ b a;

            a(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.appbase.thirdreport.h.a.i();
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.main.enter.h$b$b, reason: collision with other inner class name */
        class C1414b implements com.yy.hiyo.channel.base.service.plugin.a.b {
            final /* synthetic */ b a;

            C1414b(b r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.plugin.a.b
            public /* synthetic */ void JI(boolean r1, ChannelDetailInfo r2, x r3) {
                com.yy.hiyo.channel.base.service.plugin.b.a(this, r1, r2, r3);
            }

            @Override // com.yy.hiyo.channel.base.service.plugin.a.b
            public void fh(String r1, ChannelPluginData r2) {
            }

            @Override // com.yy.hiyo.channel.base.service.plugin.a.b
            public /* synthetic */ void n9(String r1, boolean r2) {
                com.yy.hiyo.channel.base.service.plugin.b.d(this, r1, r2);
            }

            @Override // com.yy.hiyo.channel.base.service.plugin.a.b
            public void q5(String r1, ChannelPluginData r2, ChannelPluginData r3) {
                if (r2 == null) goto L5;
                h.b(r1, r2.getPluginId());
                return;
            }
        }

        class c implements Runnable {
            final /* synthetic */ b a;

            c(b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                com.yy.appbase.thirdreport.h.a.n();
            }
        }

        public b(com.yy.hiyo.channel.base.service.j r11, EnterParam r12, x r13) {
            ChannelPluginData r0 = r11.R2().yf();
            if (r0 == null) goto L8;
            String r3 = r0.getPluginId();
            if (p1.E(r3) == false) goto L7;
            r3 = h.e(r0.getMode());
        L7:
            boolean r5 = r0.isVideoMode();
        L9:
            ChannelDetailInfo r4 = r11.x().a1();
            if (r4 == null) goto L12;
            boolean r6 = r4.baseInfo.isSameCity;
        L13:
            h1 r7 = (h1) r12.getExtra("from_recommend_info", null);
            if (r7 != null) goto L16;
        L20:
            String r8 = "";
        L21:
            if (r4 == null) goto L42;
            ChannelInfo r1 = r4.baseInfo;
            if (r1 == null) goto L42;
            String r2 = r1.source;
            if ("hago.family".equals(r2) == false) goto L29;
            String r9 = "1";
        L27:
            String r10 = r9;
        L43:
            int r14 = 1;
            if (r4 == null) goto L55;
            ChannelInfo r15 = r4.baseInfo;
            if (r15 == null) goto L55;
            int r16 = r15.enterMode;
            if (r0 != null) goto L50;
        L56:
            u.z(new a(this));
            N(r11.e(), (String) r12.getExtra("JOIN_SESSION", ""), r3, r11.x().F0(), r5, r6, r8, r10, r16);
            EntryInfo r17 = r12.entryInfo;
            if (r17 == null) goto L67;
            if (r17.getFirstEntType() == null) goto L67;
            this.z = r12.entryInfo.getFirstEntType().getValue();
            if (r12.entryInfo.getSecondEntType() == null) goto L64;
            this.A = r12.entryInfo.getSecondEntType();
        L64:
            if (r12.entryInfo.getThirdEntType() == null) goto L67;
            this.B = r12.entryInfo.getThirdEntType();
        L67:
            if (E != null) goto L69;
            E = new C1414b(this);
        L69:
            r11.R2().Y2(E);
            return;
        L50:
            if (r0.mode != 1) goto L56;
            if (r15.isPrivate == false) goto L54;
            r14 = 2;
        L54:
            r16 = r14;
        L55:
            r16 = 1;
            goto L56
        L29:
            if ("hago.game".equals(r2) == false) goto L32;
            r9 = "2";
            goto L27
        L32:
            if ("crawler".equals(r2) == false) goto L35;
            r9 = "4";
            goto L27
        L35:
            if (ChannelDefine.d(r2) == false) goto L40;
            if ("base".equals(r3) == false) goto L42;
            r9 = "3";
            goto L27
        L40:
            if ("hago.indiegame".equals(r2) == false) goto L42;
            r9 = "5";
        L42:
            r10 = "";
            goto L43
        L16:
            if (p1.G(r7.a()) == false) goto L20;
            r8 = com.yy.base.utils.json.a.f(r7.a()).optString("dispatch_id");     // Catch: JSONException -> L19
        L19:
            com.yy.base.logger.m.d("EnterStatsHelper", "recommendEnterData parse error", new Object[0]);
            goto L20
        L12:
            r6 = false;
            goto L13
        L8:
            r3 = "";
            r5 = false;
            goto L9
        }

        private void N(String r5, String r6, String r7, String r8, boolean r9, boolean r10, String r11, String r12, int r13) {
            com.yy.base.logger.m.l("EnterStatsHelper", "setCId CId %s, joinSession %s, pluginId %s, tagId %s, subType:%s", new Object[]{r5, r6, r7, r8, r12});
            this.a = r5;
            this.b = r6;
            this.c = r7;
            this.d = r8;
            this.e = r11;
            this.g = r9;
            this.h = r10;
            this.i = r12;
            this.n = r13;
            if (p1.E(r5) == false) goto L6;
            com.yy.base.env.l.q0(r5, false);
            com.yy.base.env.l.j0(r5, -1);
            return;
        }

        public void M(com.yy.hiyo.channel.base.service.j r4, EnterParam r5) {
            if (r4 != null) goto L4;
        L12:
            u.z(new c(this));
            return;
        L4:
            if (p1.k(r4.e(), this.a) == false) goto L12;
            r4.R2().k1(E);
            ChannelPluginData r6 = r4.R2().yf();
            if (r5 == null) goto L12;
            if (r6 == null) goto L12;
            Object r0 = r5.extra.get("tab_type");
            int r1 = -1;
            if ((r0 instanceof Integer) == false) goto L11;
            r1 = ((Integer) r0).intValue();
        L11:
            r5.mChannelTimingStat.e(r6.getMode(), r6.isVideoMode(), r1, r5.entry);
            goto L12
        }
    }

    static /* synthetic */ void a(String r0, String r1) {
        l(r0, r1);
    }

    static /* synthetic */ void b(String r0, String r1) {
        k(r0, r1);
    }

    private static boolean c(com.yy.hiyo.channel.base.service.j r1, EnterParam r2, x r3) {
        com.yy.base.env.l.c r0 = com.yy.base.env.l.m(r1.e());
        if (r0 != null) goto L6;
        com.yy.base.env.l.i(new b(r1, r2, r3));
        return true;
    L6:
        com.yy.base.env.l.i(r0);
        return false;
    }

    private static b d(String r2) {
        if (p1.E(r2) == false) goto L6;
        return null;
    L6:
        if ((com.yy.base.env.l.m(r2) instanceof b) == true) goto L8;
        return null;
    L8:
        return (b) com.yy.base.env.l.m(r2);
    }

    public static String e(int r1) {
        if (r1 != 100) goto L5;
        return "baijiale_yn";
    L5:
        if (r1 != 101) goto L7;
        return "dayingjia";
    L7:
        if (r1 == 300) goto L21;
        switch(r1) {
            case 10: goto L19;
            case 11: goto L17;
            case 12: goto L15;
            case 13: goto L13;
            case 14: goto L11;
            default: goto L9;
        };
    L9:
        return "";
    L11:
        return "radio";
    L13:
        return "pickme";
    L15:
        return "micup";
    L17:
        return "ktv";
    L19:
        return "chat";
    L21:
        return "yangyangxiaochu";
    }

    public static void f(com.yy.hiyo.channel.base.service.j r5, EnterParam r6) {
        if (d1.e("key_first_enter_channel_time") == true) goto L6;
        long r3 = s1.k();
        d1.x("key_first_enter_channel_time", r3);
        com.yy.base.logger.m.l("EnterStatsHelper", "set firstEnterChannelTime=" + r3, new Object[0]);
    L6:
        if (d1.e("key_first_enter_samecity_channel_time") == false) goto L8;
        return;
    L8:
        if (r5.x().a1() != null) goto L10;
        return;
    L10:
        if (r5.x().a1().baseInfo.isSameCity == false) goto L15;
        long r4 = s1.k();
        d1.x("key_first_enter_samecity_channel_time", r4);
        com.yy.base.logger.m.l("EnterStatsHelper", "set firstEnterSameCityChannelTime=" + r4, new Object[0]);
        return;
    }

    public static void g(com.yy.hiyo.channel.base.service.j r4, com.yy.hiyo.channel.base.service.j r5, EnterParam r6, x r7, com.yy.hiyo.channel.base.service.j r8, EnterParam r9, x r10) {
        if (r6 == null) goto L7;
        if (r6.savingStatesForTeamUp == false) goto L7;
        return;
    L7:
        if (r5 == null) goto L9;
        com.yy.base.logger.m.l("EnterStatsHelper", "onEntered:" + r5.e(), new Object[0]);
    L10:
        if (r4 != r5) goto L15;
        if (r5 == null) goto L15;
        if (c(r5, r6, r7) == false) goto L21;
        m(r5, r6);
        return;
    L21:
        return;
    L15:
        if (r4 != r8) goto L23;
        if (r8 != null) goto L18;
        return;
    L18:
        if (c(r8, r9, r10) == false) goto L25;
        m(r8, r9);
        return;
    L25:
        return;
    L23:
        return;
    L9:
        com.yy.base.logger.m.l("EnterStatsHelper", "onEntered", new Object[0]);
        goto L10
    }

    public static void h(z r7, x r8, String r9, EnterParam r10, com.yy.hiyo.channel.base.service.j r11) {
        if (p1.G(r9) == false) goto L5;
        com.yy.hiyo.channel.base.service.j r12 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).tm(r9);
    L6:
        com.yy.hiyo.channel.base.service.j r4 = r12;
        if (r4 == null) goto L20;
        if (r7.Y3() == null) goto L20;
        if (r7.Y3().getChannel() == null) goto L20;
        if (r4 == r7.Y3().getChannel()) goto L20;
        if (com.yy.base.utils.g.e() == false) goto L20;
        throw new RuntimeException("从当前进入频道获取到的Channel不等于通过cid获取的Channel:" + r4 + ", " + r7.Y3().getChannel().toString());
    L20:
        if (f1.b.b() == true) goto L22;
    L25:
        if (r4 != null) goto L27;
        EnterParam r2 = r7.qL();
        r4 = null;
        EnterParam r5 = null;
        x r6 = null;
    L41:
        g(r11, r11, r2, r8, r4, r5, r6);
        return;
    L27:
        if (r4.R2().yf() == null) goto L32;
        if (r4.R2().yf().mode == 1) goto L32;
    L30:
        r2 = r7.qL();
        r6 = r4.i3();
        r5 = r10;
    L32:
        if (com.yy.base.utils.g.e() == true) goto L39;
        if (com.yy.base.env.m.b != 1) goto L30;
        if (com.yy.base.env.m.c == false) goto L30;
    L39:
        throw new RuntimeException("目前的频道共存，只有当前是语音房，再进入文字房可以共存；其他的不能共存； 而现在出现了非语音房+文字房/语音房的组合");
    L22:
        if (r7.isDestroyed() == false) goto L25;
        com.yy.base.logger.m.d("EnterStatsHelper", "cid:%s 已经销毁，不添加心跳 ", new Object[]{r7.e()});
        return;
    L5:
        r12 = null;
        goto L6
    }

    public static void i(com.yy.hiyo.channel.base.service.j r3, EnterParam r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r4 != null) goto L6;
    L8:
        com.yy.base.logger.m.l("EnterStatsHelper", "onExited:" + r3.e(), new Object[0]);
        b r0 = d(r3.e());
        if (r0 == null) goto L12;
        com.yy.base.env.l.k(r0);
        r0.M(r3, r4);
    L12:
        if (EnterParam.useTextChannelAndVoiceCoexistence() == true) goto L15;
        com.yy.base.env.l.j();
        return;
    L15:
        return;
    L6:
        if (r4.savingStatesForTeamUp == false) goto L8;
    }

    public static void j(String r1, String r2) {
        if (p1.k(com.yy.base.env.l.z(), r1) == false) goto L6;
        com.yy.base.env.l.Y(r1, r2);
        return;
    }

    private static void k(String r3, String r4) {
        if (p1.k(com.yy.base.env.l.z(), r3) == false) goto L6;
        com.yy.base.logger.m.l("EnterStatsHelper", "setCPId CId:%s, pluginID:%s", new Object[]{r3, r4});
        com.yy.base.env.l.X(r3, r4);
        return;
    }

    private static void l(String r3, String r4) {
        if (com.yy.base.g.f == true) goto L7;
        if (com.yy.base.utils.g.e() == true) goto L7;
        return;
    L7:
        if (com.yy.base.utils.r.e(r3) == false) goto L9;
    L11:
        RuntimeException r0 = new RuntimeException("roomId " + r3 + ", sessionId " + r4 + ", invalid");
        com.yy.base.logger.m.e("EnterStatsHelper", r0);
        throw r0;
    L9:
        if (com.yy.base.utils.r.e(r4) == true) goto L11;
    }

    private static void m(com.yy.hiyo.channel.base.service.j r5, EnterParam r6) {
        if (r6 == null) goto L7;
        if (r5 == null) goto L8;
        com.yy.base.logger.m.l("EnterStatsHelper", "trackEnterChannel getChannelId %s, sessionId %s", new Object[]{r5.e(), r6.getExtra("JOIN_SESSION", "")});
        l(r5.e(), (String) r6.getExtra("JOIN_SESSION", ""));
        r5.x().U5(new a(r5, r6));
        return;
    L8:
        return;
    }
}
