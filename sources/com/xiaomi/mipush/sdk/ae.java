package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import com.xiaomi.push.av;
import com.xiaomi.push.aw;
import com.xiaomi.push.bg;
import com.xiaomi.push.cz;
import com.xiaomi.push.df;
import com.xiaomi.push.dh;
import com.xiaomi.push.di;
import com.xiaomi.push.dj;
import com.xiaomi.push.dl;
import com.xiaomi.push.dm;
import com.xiaomi.push.dp;
import com.xiaomi.push.dq;
import com.xiaomi.push.dr;
import com.xiaomi.push.ds;
import com.xiaomi.push.dt;
import com.xiaomi.push.dv;
import com.xiaomi.push.dx;
import com.xiaomi.push.dz;
import com.xiaomi.push.eb;
import com.xiaomi.push.ed;
import com.xiaomi.push.ee;
import com.xiaomi.push.ef;
import com.xiaomi.push.ej;
import com.xiaomi.push.service.at;
import com.xiaomi.push.service.au;
import com.xiaomi.push.service.bd;
import com.xiaomi.push.service.bj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class ae {
    private static ae a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Object f42a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Queue<String> f43a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f44a;

    static {
        f42a = new Object();
    }

    private ae(Context r2) {
        Context r0 = r2.getApplicationContext();
        this.f44a = r0;
        if (r0 != null) goto L6;
        this.f44a = r2;
        return;
    }

    public static Intent a(Context r0, String r1, Map<String, String> r2, int r3) {
        return com.xiaomi.push.service.ag.b(r0, r1, r2, r3);
    }

    private PushMessageHandler.a a(dq r17, boolean r18, byte[] r19, String r20, int r21, Intent r22) {
        MiPushMessage r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        ArrayList r7 = null;
        ArrayList r8 = null;
        r6 = null;
        ArrayList r9 = null;
        r6 = null;
        ef r10 = aa.a(this.f44a, r17);     // Catch: ej -> L324 o -> L327
        if (r10 != null) goto L7;
        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-recognized message. " + r17.f416a);     // Catch: ej -> L324 o -> L327
        n.c(this.f44a, r17, r18);     // Catch: ej -> L324 o -> L327
        return null;
    L7:
        cz r11 = r17.a();
        com.xiaomi.channel.commonutils.logger.b.m189a("processing a message, action=" + r11);
        switch(af.a[r11.ordinal()]) {
            case 1: goto L238;
            case 2: goto L216;
            case 3: goto L209;
            case 4: goto L200;
            case 5: goto L192;
            case 6: goto L149;
            case 7: goto L11;
            default: goto L323;
        };
    L149:
        dp r12 = (dp) r10;
        String r0 = r12.b();
        List<String> r2 = r12.m489a();
        if (r12.f404a == 0) goto L152;
    L190:
        com.xiaomi.channel.commonutils.logger.b.e("resp-cmd:" + r0 + ", " + r12.a());
        return PushMessageHelper.generateCommandMessage(r0, r2, r12.f404a, r12.f412d, r12.c());
    L152:
        if (TextUtils.equals(r0, bg.i.f190a) == false) goto L164;
        if (r2 == null) goto L164;
        if (r2.size() <= 1) goto L164;
        MiPushClient.addAcceptTime(this.f44a, r2.get(0), r2.get(1));
        if ("00:00".equals(r2.get(0)) == true) goto L159;
    L161:
        a.m195a(this.f44a).a(false);
    L162:
        r2 = a(TimeZone.getTimeZone("GMT+08"), TimeZone.getDefault(), r2);
        goto L190
    L159:
        if ("00:00".equals(r2.get(1)) == false) goto L161;
        a.m195a(this.f44a).a(true);
    L164:
        if (TextUtils.equals(r0, bg.c.f190a) == false) goto L170;
        if (r2 == null) goto L170;
        if (r2.size() <= 0) goto L170;
        MiPushClient.addAlias(this.f44a, r2.get(0));
    L170:
        if (TextUtils.equals(r0, bg.d.f190a) == false) goto L176;
        if (r2 == null) goto L176;
        if (r2.size() <= 0) goto L176;
        MiPushClient.removeAlias(this.f44a, r2.get(0));
    L176:
        if (TextUtils.equals(r0, bg.e.f190a) == false) goto L182;
        if (r2 == null) goto L182;
        if (r2.size() <= 0) goto L182;
        MiPushClient.addAccount(this.f44a, r2.get(0));
    L182:
        if (TextUtils.equals(r0, bg.f.f190a) == false) goto L188;
        if (r2 == null) goto L188;
        if (r2.size() <= 0) goto L188;
        MiPushClient.removeAccount(this.f44a, r2.get(0));
    L188:
        if (TextUtils.equals(r0, bg.j.f190a) == false) goto L190;
        return null;
    L192:
        ed r13 = (ed) r10;
        if (r13.f575a != 0) goto L196;
        MiPushClient.removeTopic(this.f44a, r13.b());
    L196:
        if (TextUtils.isEmpty(r13.b()) == true) goto L198;
        r7 = new ArrayList();
        r7.add(r13.b());
    L198:
        StringBuilder r1 = new StringBuilder();
        r1.append("resp-cmd:");
        bg r3 = bg.h;
        r1.append(r3);
        r1.append(", ");
        r1.append(r13.a());
        com.xiaomi.channel.commonutils.logger.b.e(r1.toString());
        return PushMessageHelper.generateCommandMessage(r3.f190a, r7, r13.f575a, r13.f581d, r13.c());
    L200:
        dz r14 = (dz) r10;
        if (r14.f530a != 0) goto L204;
        MiPushClient.addTopic(this.f44a, r14.b());
    L204:
        if (TextUtils.isEmpty(r14.b()) == true) goto L206;
        r8 = new ArrayList();
        r8.add(r14.b());
    L206:
        StringBuilder r4 = new StringBuilder();
        r4.append("resp-cmd:");
        bg r5 = bg.g;
        r4.append(r5);
        r4.append(", ");
        r4.append(r14.a());
        com.xiaomi.channel.commonutils.logger.b.e(r4.toString());
        return PushMessageHelper.generateCommandMessage(r5.f190a, r8, r14.f530a, r14.f536d, r14.c());
    L216:
        dv r15 = (dv) r10;
        String r16 = a.m195a(this.f44a).f35a;
        if (TextUtils.isEmpty(r16) == false) goto L219;
    L235:
        com.xiaomi.channel.commonutils.logger.b.m189a("bad Registration result:");
        return null;
    L219:
        if (TextUtils.equals(r16, r15.m524a()) == false) goto L235;
        long r23 = ag.a(this.f44a).m222a();
        if (r23 > 0) goto L224;
    L227:
        a.m195a(this.f44a).f35a = null;
        if (r15.f479a != 0) goto L231;
        a.m195a(this.f44a).b(r15.f489e, r15.f490f, r15.f496l);
        FCMPushHelper.persistIfXmsfSupDecrypt(this.f44a);
    L231:
        if (TextUtils.isEmpty(r15.f489e) == true) goto L233;
        r9 = new ArrayList();
        r9.add(r15.f489e);
    L233:
        MiPushCommandMessage r24 = PushMessageHelper.generateCommandMessage(bg.a.f190a, r9, r15.f479a, r15.f488d, null);
        ag.a(this.f44a).m229d();
        return r24;
    L224:
        if ((SystemClock.elapsedRealtime() - r23) <= 900000) goto L227;
        com.xiaomi.channel.commonutils.logger.b.m189a("The received registration result has expired.");
        aw.a(this.f44a).a(this.f44a.getPackageName(), av.a(r21), r20, "26");
        return null;
    L323:
        return r6;
    L11:
        if ((r10 instanceof dm) == false) goto L75;
        dm r25 = (dm) r10;
        String r26 = r25.a();
        com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + r25.b() + ", code:" + r25.f376a + ", " + r26);
        if (df.E.f298a.equalsIgnoreCase(r25.f383d) == false) goto L43;
        if (r25.f376a != 0) goto L28;
        monitor-enter(x.class);
    L24:
        th = move-exception;
        throw th;
    L18:
        if (x.a(this.f44a).m245a(r26) == false) goto L22;
        x.a(this.f44a).c(r26);     // Catch: Throwable -> L24
        x r27 = x.a(this.f44a);     // Catch: Throwable -> L24
        am r28 = am.a;     // Catch: Throwable -> L24
        if ("syncing".equals(r27.a(r28)) == false) goto L22;
        x.a(this.f44a).a(r28, "synced");     // Catch: Throwable -> L24
        MiPushClient.clearNotification(this.f44a);     // Catch: Throwable -> L24
        MiPushClient.clearLocalNotificationType(this.f44a);     // Catch: Throwable -> L24
        PushMessageHandler.a();     // Catch: Throwable -> L24
        ag.a(this.f44a).m226b();     // Catch: Throwable -> L24
    L22:
        monitor-exit(x.class);     // Catch: Throwable -> L24
        goto L323
    L28:
        if ("syncing".equals(x.a(this.f44a).a(am.a)) == false) goto L41;
        monitor-enter(x.class);
    L38:
        th = move-exception;
        throw th;
    L31:
        if (x.a(this.f44a).m245a(r26) == true) goto L33;
    L36:
        monitor-exit(x.class);     // Catch: Throwable -> L38
        goto L323
    L33:
        if (x.a(this.f44a).a(r26) >= 10) goto L35;
        x.a(this.f44a).b(r26);     // Catch: Throwable -> L38
        ag.a(this.f44a).a(true, r26);     // Catch: Throwable -> L38
        goto L36
    L35:
        x.a(this.f44a).c(r26);     // Catch: Throwable -> L38
    L41:
        x.a(this.f44a).c(r26);
        goto L323
    L43:
        if (df.F.f298a.equalsIgnoreCase(r25.f383d) == false) goto L72;
        if (r25.f376a != 0) goto L58;
        monitor-enter(x.class);
    L54:
        th = move-exception;
        throw th;
    L48:
        if (x.a(this.f44a).m245a(r26) == false) goto L52;
        x.a(this.f44a).c(r26);     // Catch: Throwable -> L54
        x r29 = x.a(this.f44a);     // Catch: Throwable -> L54
        am r30 = am.b;     // Catch: Throwable -> L54
        if ("syncing".equals(r29.a(r30)) == false) goto L52;
        x.a(this.f44a).a(r30, "synced");     // Catch: Throwable -> L54
    L52:
        monitor-exit(x.class);     // Catch: Throwable -> L54
        goto L323
    L58:
        if ("syncing".equals(x.a(this.f44a).a(am.b)) == false) goto L41;
        monitor-enter(x.class);
    L68:
        th = move-exception;
        throw th;
    L61:
        if (x.a(this.f44a).m245a(r26) == true) goto L63;
    L66:
        monitor-exit(x.class);     // Catch: Throwable -> L68
        goto L323
    L63:
        if (x.a(this.f44a).a(r26) >= 10) goto L65;
        x.a(this.f44a).b(r26);     // Catch: Throwable -> L68
        ag.a(this.f44a).a(false, r26);     // Catch: Throwable -> L68
        goto L66
    L65:
        x.a(this.f44a).c(r26);     // Catch: Throwable -> L68
        goto L66
    L72:
        if (df.N.f298a.equalsIgnoreCase(r25.f383d) == false) goto L323;
        a(r25);
        goto L323
    L75:
        if ((r10 instanceof dt) == false) goto L323;
        dt r31 = (dt) r10;
        if ("registration id expired".equalsIgnoreCase(r31.f440d) == false) goto L94;
        List<String> r32 = MiPushClient.getAllAlias(this.f44a);
        List<String> r33 = MiPushClient.getAllTopic(this.f44a);
        List<String> r34 = MiPushClient.getAllUserAccount(this.f44a);
        String r35 = MiPushClient.getAcceptTime(this.f44a);
        com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + r31.f440d + ", " + r31.m510a());
        MiPushClient.reInitialize(this.f44a, dj.a);
        Iterator<String> r36 = r32.iterator();
    L80:
        if (r36.hasNext() == false) goto L82;
        String r37 = r36.next();
        MiPushClient.removeAlias(this.f44a, r37);
        MiPushClient.setAlias(this.f44a, r37, null);
        goto L80
    L82:
        Iterator<String> r38 = r33.iterator();
    L84:
        if (r38.hasNext() == false) goto L86;
        String r39 = r38.next();
        MiPushClient.removeTopic(this.f44a, r39);
        MiPushClient.subscribe(this.f44a, r39, null);
        goto L84
    L86:
        Iterator<String> r40 = r34.iterator();
    L88:
        if (r40.hasNext() == false) goto L90;
        String r41 = r40.next();
        MiPushClient.removeAccount(this.f44a, r41);
        MiPushClient.setUserAccount(this.f44a, r41, null);
        goto L88
    L90:
        String[] r42 = r35.split(",");
        if (r42.length != 2) goto L323;
        MiPushClient.removeAcceptTime(this.f44a);
        MiPushClient.addAcceptTime(this.f44a, r42[0], r42[1]);
        goto L323
    L94:
        if (df.h.f298a.equalsIgnoreCase(r31.f440d) == false) goto L334;
        if (r31.m511a() == null) goto L323;
        if (r31.m511a().containsKey("app_version") == false) goto L323;
        a.m195a(this.f44a).m198a(r31.m511a().get("app_version"));
        goto L323
    L334:
        if (df.n.f298a.equalsIgnoreCase(r31.f440d) == false) goto L106;
        ds r43 = new ds();
        ee.a(r43, r31.m516a());     // Catch: ej -> L330
        au.a(at.a(this.f44a), r43);     // Catch: ej -> L330
    L333:
        goto L323
    L106:
        if (df.o.f298a.equalsIgnoreCase(r31.f440d) == false) goto L111;
        dr r44 = new dr();
        ee.a(r44, r31.m516a());     // Catch: ej -> L330
        au.a(at.a(this.f44a), r44);     // Catch: ej -> L330
        goto L333
    L111:
        if (df.w.f298a.equalsIgnoreCase(r31.f440d) == false) goto L114;
        an.a(this.f44a, r31);
        goto L323
    L114:
        if (df.C.f298a.equals(r31.f440d) == false) goto L339;
        com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + r31.f440d + ", " + r31.m510a());
        if (r31.m511a() == null) goto L135;
        int r45 = -2;
        if (r31.m511a().containsKey(bd.N) == false) goto L126;
        String r46 = r31.m511a().get(bd.N);
        if (TextUtils.isEmpty(r46) == true) goto L126;
        r45 = Integer.parseInt(r46);     // Catch: NumberFormatException -> L123
    L123:
        e = move-exception;
        e.printStackTrace();
    L126:
        if (r45 < (-1)) goto L128;
        MiPushClient.clearNotification(this.f44a, r45);
        goto L135
    L128:
        String r47 = "";
        String r48 = "";
        if (r31.m511a().containsKey(bd.L) == false) goto L132;
        r47 = r31.m511a().get(bd.L);
    L132:
        if (r31.m511a().containsKey(bd.M) == false) goto L134;
        r48 = r31.m511a().get(bd.M);
    L134:
        MiPushClient.clearNotification(this.f44a, r47, r48);
    L135:
        a(r31);
        goto L323
    L339:
        if (df.K.f298a.equals(r31.f440d) == false) goto L143;
        dv r49 = new dv();     // Catch: ej -> L140
        ee.a(r49, r31.m516a());     // Catch: ej -> L140
        MiPushClient4Hybrid.onReceiveRegisterResult(this.f44a, r49);     // Catch: ej -> L140
    L338:
        goto L323
    L143:
        if (df.M.f298a.equals(r31.f440d) == false) goto L147;
        eb r50 = new eb();     // Catch: ej -> L140
        ee.a(r50, r31.m516a());     // Catch: ej -> L140
        MiPushClient4Hybrid.onReceiveUnregisterResult(this.f44a, r50);     // Catch: ej -> L140
        goto L338
    L147:
        if (com.xiaomi.push.service.i.a(r31) == false) goto L323;
        com.xiaomi.channel.commonutils.logger.b.b("receive notification handle by cpra");
    L140:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        goto L323
    L209:
        if (r17.m503b() == true) goto L213;
        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt message(UnRegistration).");
        return null;
    L213:
        if (((eb) r10).f555a != 0) goto L215;
        a.m195a(this.f44a).m197a();
        MiPushClient.clearExtras(this.f44a);
    L215:
        PushMessageHandler.a();
        goto L323
    L238:
        if (r17.m503b() == true) goto L242;
        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt message(SendMessage).");
        return null;
    L242:
        if (a.m195a(this.f44a).m206e() == false) goto L246;
        if (r18 == true) goto L246;
        com.xiaomi.channel.commonutils.logger.b.m189a("receive a message in pause state. drop it");
        return null;
    L246:
        dx r51 = (dx) r10;
        dh r52 = r51.a();
        if (r52 != null) goto L250;
        com.xiaomi.channel.commonutils.logger.b.d("receive an empty message without push content, drop it");
        n.d(this.f44a, r17, r18);
        return null;
    L250:
        int r53 = r22.getIntExtra("notification_click_button", 0);
        if (r18 == true) goto L253;
    L263:
        if (r18 == false) goto L265;
    L274:
        di r54 = r17.f417a;
        if (r54 != null) goto L277;
    L279:
        String r55 = null;
    L280:
        String r110 = r55;
        if (TextUtils.isEmpty(r55) == false) goto L283;
        r55 = r52.m456a();
    L283:
        if (r18 == false) goto L285;
    L287:
        MiPushMessage r111 = PushMessageHelper.generateMessage(r51, r17.m495a(), r18);
        if (r111.getPassThrough() != 0) goto L294;
        if (r18 == true) goto L294;
        if (com.xiaomi.push.service.ag.m627a(r111.getExtra()) == false) goto L294;
        com.xiaomi.push.service.ag.m622a(this.f44a, r17, r19);
        return null;
    L294:
        com.xiaomi.channel.commonutils.logger.b.m189a("receive a message, msgid=" + r52.m456a() + ", jobkey=" + r55 + ", btn=" + r53);
        String r56 = com.xiaomi.push.service.ag.a(r111.getExtra(), r53);
        if (r18 == true) goto L297;
    L318:
        r6 = r111;
    L320:
        if (r17.m495a() != null) goto L323;
        if (r18 == true) goto L323;
        a(r51, r17);
        goto L323
    L297:
        if (r111.getExtra() == null) goto L318;
        if (TextUtils.isEmpty(r56) == true) goto L318;
        Map<String, String> r57 = r111.getExtra();
        if (r53 == 0) goto L306;
        if (r17.m495a() == null) goto L306;
        ag.a(this.f44a).a(r17.m495a().c(), r53);
    L306:
        if (com.xiaomi.push.service.ag.m626a(r17) == false) goto L311;
        Intent r58 = a(this.f44a, r17.f423b, r57, r53);
        r58.putExtra("eventMessageType", r21);
        r58.putExtra("messageId", r20);
        r58.putExtra("jobkey", r110);
        String r59 = r52.c();
        if (TextUtils.isEmpty(r59) == true) goto L310;
        r58.putExtra("payload", r59);
    L310:
        this.f44a.startActivity(r58);
        n.a(this.f44a, r17);
    L317:
        return null;
    L311:
        Context r60 = this.f44a;
        Intent r61 = a(r60, r60.getPackageName(), r57, r53);
        if (r61 == null) goto L317;
        if (r56.equals(bd.c) == true) goto L316;
        r61.putExtra("key_message", r111);
        r61.putExtra("eventMessageType", r21);
        r61.putExtra("messageId", r20);
        r61.putExtra("jobkey", r110);
    L316:
        this.f44a.startActivity(r61);
        n.a(this.f44a, r17);
        com.xiaomi.channel.commonutils.logger.b.m189a("start activity succ");
        r56.equals(bd.c);
        goto L317
    L285:
        if (m211a(this.f44a, r55) == false) goto L287;
        com.xiaomi.channel.commonutils.logger.b.m189a("drop a duplicate message, key=" + r55);
        goto L320
    L277:
        if (r54.m465a() == null) goto L279;
        r55 = r17.f417a.f333a.get("jobkey");
        goto L280
    L265:
        if (TextUtils.isEmpty(r51.d()) == true) goto L270;
        if (MiPushClient.aliasSetTime(this.f44a, r51.d()) >= 0) goto L270;
        MiPushClient.addAlias(this.f44a, r51.d());
    L270:
        if (TextUtils.isEmpty(r51.c()) == true) goto L274;
        if (MiPushClient.topicSubscribedTime(this.f44a, r51.c()) >= 0) goto L274;
        MiPushClient.addTopic(this.f44a, r51.c());
        goto L274
    L253:
        if (com.xiaomi.push.service.ag.m626a(r17) == false) goto L256;
        MiPushClient.reportIgnoreRegMessageClicked(this.f44a, r52.m456a(), r17.m495a(), r17.f423b, r52.b());
        goto L263
    L256:
        if (r17.m495a() == null) goto L258;
        di r62 = new di(r17.m495a());
    L260:
        if (r62.m465a() != null) goto L262;
        r62.a(new HashMap());
    L262:
        r62.m465a().put("notification_click_button", String.valueOf(r53));
        MiPushClient.reportMessageClicked(this.f44a, r52.m456a(), r62, r52.b());
        goto L263
    L258:
        r62 = new di();
    L327:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        a(r17);
        n.c(this.f44a, r17, r18);
        return null;
    L324:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        com.xiaomi.channel.commonutils.logger.b.d("receive a message which action string is not valid. is the reg expired?");
        n.c(this.f44a, r17, r18);
        return null;
    }

    private PushMessageHandler.a a(dq r5, byte[] r6) {
        String r7 = null;
        ef r0 = aa.a(this.f44a, r5);     // Catch: ej -> L25 o -> L27
        if (r0 != null) goto L7;
        com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an un-recognized message. " + r5.f416a);     // Catch: ej -> L25 o -> L27
        return null;
    L7:
        cz r1 = r5.a();
        com.xiaomi.channel.commonutils.logger.b.m189a("message arrived: processing an arrived message, action=" + r1);
        if (af.a[r1.ordinal()] == 1) goto L11;
        return null;
    L11:
        if (r5.m503b() == true) goto L15;
        String r8 = "message arrived: receiving an un-encrypt message(SendMessage).";
    L13:
        com.xiaomi.channel.commonutils.logger.b.d(r8);
        return null;
    L15:
        dx r2 = (dx) r0;
        dh r3 = r2.a();
        if (r3 != null) goto L18;
        r8 = "message arrived: receive an empty message without push content, drop it";
        goto L13
    L18:
        di r4 = r5.f417a;
        if (r4 != null) goto L21;
    L23:
        MiPushMessage r9 = PushMessageHelper.generateMessage(r2, r5.m495a(), false);
        r9.setArrivedMessage(true);
        com.xiaomi.channel.commonutils.logger.b.m189a("message arrived: receive a message, msgid=" + r3.m456a() + ", jobkey=" + r7);
        return r9;
    L21:
        if (r4.m465a() == null) goto L23;
        r7 = r5.f417a.f333a.get("jobkey");
    L27:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        r8 = "message arrived: receive a message but decrypt failed. report when click.";
    L25:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        r8 = "message arrived: receive a message which action string is not valid. is the reg expired?";
        goto L13
    }

    public static ae a(Context r1) {
        if (a != null) goto L6;
        a = new ae(r1);
    L6:
        return a;
    }

    private void a() {
        SharedPreferences r0 = this.f44a.getSharedPreferences("mipush_extra", 0);
        long r1 = System.currentTimeMillis();
        if (Math.abs(r1 - r0.getLong("last_reinitialize", 0)) <= 1800000) goto L6;
        MiPushClient.reInitialize(this.f44a, dj.b);
        r0.edit().putLong("last_reinitialize", r1).commit();
        return;
    }

    public static void a(Context r2, String r3) {
        Object r0 = f42a;
        monitor-enter(r0);
        f43a.remove(r3);     // Catch: Throwable -> L7
        a.m195a(r2);     // Catch: Throwable -> L7
        SharedPreferences r4 = a.a(r2);     // Catch: Throwable -> L7
        String r5 = com.xiaomi.push.ad.a(f43a, ",");     // Catch: Throwable -> L7
        SharedPreferences.Editor r6 = r4.edit();     // Catch: Throwable -> L7
        r6.putString("pref_msg_ids", r5);     // Catch: Throwable -> L7
        com.xiaomi.channel.commonutils.android.h.a(r6);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    private void a(dm r6) {
        com.xiaomi.channel.commonutils.logger.b.c("ASSEMBLE_PUSH : " + r6.toString());
        String r0 = r6.a();
        Map<String, String> r1 = r6.m479a();
        if (r1 == null) goto L19;
        String r2 = r1.get("RegInfo");
        if (TextUtils.isEmpty(r2) == false) goto L7;
        return;
    L7:
        if (r2.contains("brand:" + y.c.name()) == false) goto L11;
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : receive fcm token sync ack");
        Context r3 = this.f44a;
        c r4 = c.b;
    L9:
        g.b(r3, r4, r2);
        a(r0, r6.f376a, r4);
        return;
    L11:
        if (r2.contains("brand:" + y.a.name()) == false) goto L14;
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : receive hw token sync ack");
        r3 = this.f44a;
        r4 = c.a;
        goto L9
    L14:
        if (r2.contains("brand:" + y.d.name()) == false) goto L17;
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : receive COS token sync ack");
        r3 = this.f44a;
        r4 = c.c;
        goto L9
    L17:
        if (r2.contains("brand:" + y.e.name()) == false) goto L22;
        com.xiaomi.channel.commonutils.logger.b.m189a("ASSEMBLE_PUSH : receive FTOS token sync ack");
        r3 = this.f44a;
        r4 = c.d;
        goto L9
    L22:
        return;
    }

    private void a(dq r5) {
        com.xiaomi.channel.commonutils.logger.b.m189a("receive a message but decrypt failed. report now.");
        dt r0 = new dt(r5.m495a().f331a, false);
        r0.c(df.u.f298a);
        r0.b(r5.m496a());
        r0.d(r5.f423b);
        HashMap r6 = new HashMap();
        r0.f435a = r6;
        r6.put("regid", MiPushClient.getRegId(this.f44a));
        ag.a(this.f44a).a(r0, cz.i, false, null);
    }

    private void a(dt r11) {
        dm r1 = new dm();
        r1.c(df.D.f298a);
        r1.a(r11.m510a());
        r1.a(r11.a());
        r1.b(r11.b());
        r1.e(r11.c());
        r1.a(0);
        r1.d("success clear push message.");
        ag.a(this.f44a).a(r1, cz.i, false, true, null, false, this.f44a.getPackageName(), a.m195a(this.f44a).m196a(), false);
    }

    private void a(dx r5, dq r6) {
        di r0 = r6.m495a();
        if (r0 == null) goto L5;
        r0 = bj.a(r0.m463a());
    L5:
        dl r1 = new dl();
        r1.b(r5.b());
        r1.a(r5.m532a());
        r1.a(r5.a().a());
        if (TextUtils.isEmpty(r5.c()) == true) goto L9;
        r1.c(r5.c());
    L9:
        if (TextUtils.isEmpty(r5.d()) == true) goto L11;
        r1.d(r5.d());
    L11:
        r1.a(ee.a(this.f44a, r6));
        ag.a(this.f44a).a(r1, cz.f, r0);
    }

    private void a(String r6, long r7, c r9) {
        am r1 = j.a(r9);
        if (r1 != null) goto L6;
        return;
    L6:
        if (r7 != 0) goto L19;
        monitor-enter(x.class);
    L15:
        th = move-exception;
        throw th;
    L9:
        if (x.a(this.f44a).m245a(r6) == false) goto L13;
        x.a(this.f44a).c(r6);     // Catch: Throwable -> L15
        if ("syncing".equals(x.a(this.f44a).a(r1)) == false) goto L13;
        x.a(this.f44a).a(r1, "synced");     // Catch: Throwable -> L15
    L13:
        monitor-exit(x.class);     // Catch: Throwable -> L15
        return;
    L19:
        if ("syncing".equals(x.a(this.f44a).a(r1)) == false) goto L32;
        monitor-enter(x.class);
    L29:
        th = move-exception;
        throw th;
    L22:
        if (x.a(this.f44a).m245a(r6) == true) goto L24;
    L27:
        monitor-exit(x.class);     // Catch: Throwable -> L29
        return;
    L24:
        if (x.a(this.f44a).a(r6) >= 10) goto L26;
        x.a(this.f44a).b(r6);     // Catch: Throwable -> L29
        ag.a(this.f44a).a(r6, r1, r9);     // Catch: Throwable -> L29
        goto L27
    L26:
        x.a(this.f44a).c(r6);     // Catch: Throwable -> L29
        goto L27
    L32:
        x.a(this.f44a).c(r6);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m211a(Context r7, String r8) {
        Object r0 = f42a;
        monitor-enter(r0);
        a.m195a(r7);     // Catch: Throwable -> L20
        SharedPreferences r9 = a.a(r7);     // Catch: Throwable -> L20
        if (f43a != null) goto L10;
        String[] r1 = r9.getString("pref_msg_ids", "").split(",");     // Catch: Throwable -> L20
        f43a = new LinkedList();     // Catch: Throwable -> L20
        int r3 = r1.length;     // Catch: Throwable -> L20
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L10;
        String r5 = r1[r4];     // Catch: Throwable -> L20
        f43a.add(r5);     // Catch: Throwable -> L20
        r4 = r4 + 1;     // Catch: Throwable -> L20
    L10:
        if (f43a.contains(r8) == false) goto L14;
        monitor-exit(r0);     // Catch: Throwable -> L20
        return true;
    L14:
        f43a.add(r8);     // Catch: Throwable -> L20
        if (f43a.size() <= 25) goto L17;
        f43a.poll();     // Catch: Throwable -> L20
    L17:
        String r10 = com.xiaomi.push.ad.a(f43a, ",");     // Catch: Throwable -> L20
        SharedPreferences.Editor r11 = r9.edit();     // Catch: Throwable -> L20
        r11.putString("pref_msg_ids", r10);     // Catch: Throwable -> L20
        com.xiaomi.channel.commonutils.android.h.a(r11);     // Catch: Throwable -> L20
        monitor-exit(r0);     // Catch: Throwable -> L20
        return false;
    L20:
        th = move-exception;
        throw th;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m212a(dq r3) {
        if (r3.m495a() != null) goto L5;
        Map<String, String> r4 = null;
    L7:
        if (r4 != null) goto L9;
        return false;
    L9:
        String r5 = r4.get("push_server_action");
        if (TextUtils.equals(r5, "hybrid_message") == false) goto L12;
        return true;
    L12:
        if (TextUtils.equals(r5, "platform_message") == true) goto L17;
        return false;
    L17:
        return true;
    L5:
        r4 = r3.m495a().m465a();
        goto L7
    }

    private void b(dq r5) {
        di r0 = r5.m495a();
        if (r0 == null) goto L5;
        r0 = bj.a(r0.m463a());
    L5:
        dl r1 = new dl();
        r1.b(r5.m496a());
        r1.a(r0.m464a());
        r1.a(r0.m462a());
        if (TextUtils.isEmpty(r0.m469b()) == true) goto L8;
        r1.c(r0.m469b());
    L8:
        r1.a(ee.a(this.f44a, r5));
        ag.a(this.f44a).a(r1, cz.f, false, r0);
    }

    public PushMessageHandler.a a(Intent r18) {
        String r1 = r18.getAction();
        com.xiaomi.channel.commonutils.logger.b.m189a("receive an intent from server, action=" + r1);
        String r3 = r18.getStringExtra("mrt");
        if (r3 != null) goto L5;
        r3 = Long.toString(System.currentTimeMillis());
    L5:
        String r5 = r18.getStringExtra("messageId");
        int r6 = r18.getIntExtra("eventMessageType", -1);
        if ("com.xiaomi.mipush.RECEIVE_MESSAGE".equals(r1) == false) goto L88;
        byte[] r4 = r18.getByteArrayExtra("mipush_payload");
        boolean r7 = r18.getBooleanExtra("mipush_notified", false);
        if (r4 != null) goto L12;
        String r0 = "receiving an empty message, drop";
    L10:
        com.xiaomi.channel.commonutils.logger.b.d(r0);
        return null;
    L12:
        dq r11 = new dq();
        ee.a(r11, r4);     // Catch: Exception -> L83 Throwable -> L85
        a r2 = a.m195a(this.f44a);     // Catch: Exception -> L83 Throwable -> L85
        di r12 = r11.m495a();     // Catch: Exception -> L83 Throwable -> L85
        cz r13 = r11.a();     // Catch: Exception -> L83 Throwable -> L85
        cz r14 = cz.e;     // Catch: Exception -> L83 Throwable -> L85
        if (r13 != r14) goto L24;
        if (r12 == null) goto L24;
        if (r2.m206e() == true) goto L24;
        if (r7 == true) goto L24;
        r12.a("mrt", r3);     // Catch: Exception -> L83 Throwable -> L85
        r12.a("mat", Long.toString(System.currentTimeMillis()));     // Catch: Exception -> L83 Throwable -> L85
        if (m212a(r11) == true) goto L22;
        b(r11);     // Catch: Exception -> L83 Throwable -> L85
        goto L24
    L22:
        com.xiaomi.channel.commonutils.logger.b.b("this is a mina's message, ack later");     // Catch: Exception -> L83 Throwable -> L85
        r12.a("__hybrid_message_ts", String.valueOf(r12.m462a()));     // Catch: Exception -> L83 Throwable -> L85
        r12.a("__hybrid_device_status", String.valueOf(ee.a(this.f44a, r11)));     // Catch: Exception -> L83 Throwable -> L85
    L24:
        String r8 = "";
        if (r11.a() != r14) goto L42;
        if (r11.m503b() == true) goto L42;
        if (com.xiaomi.push.service.ag.m626a(r11) == false) goto L35;
        Object[] r9 = new Object[2];     // Catch: Exception -> L83 Throwable -> L85
        r9[0] = r11.b();     // Catch: Exception -> L83 Throwable -> L85
        if (r12 == null) goto L33;
        r8 = r12.m464a();     // Catch: Exception -> L83 Throwable -> L85
    L33:
        r9[1] = r8;     // Catch: Exception -> L83 Throwable -> L85
        String r10 = String.format("drop an un-encrypted wake-up messages. %1$s, %2$s", r9);     // Catch: Exception -> L83 Throwable -> L85
    L34:
        com.xiaomi.channel.commonutils.logger.b.m189a(r10);     // Catch: Exception -> L83 Throwable -> L85
        n.a(this.f44a, r11, r7);     // Catch: Exception -> L83 Throwable -> L85
        return null;
    L35:
        Object[] r15 = new Object[2];     // Catch: Exception -> L83 Throwable -> L85
        r15[0] = r11.b();     // Catch: Exception -> L83 Throwable -> L85
        if (r12 == null) goto L38;
        r8 = r12.m464a();     // Catch: Exception -> L83 Throwable -> L85
    L38:
        r15[1] = r8;     // Catch: Exception -> L83 Throwable -> L85
        r10 = String.format("drop an un-encrypted messages. %1$s, %2$s", r15);     // Catch: Exception -> L83 Throwable -> L85
    L42:
        if (r11.a() != r14) goto L60;
        if (r11.m503b() == false) goto L60;
        if (com.xiaomi.push.service.ag.m626a(r11) == false) goto L60;
        if (r7 == false) goto L54;
        if (r12 == null) goto L54;
        if (r12.m465a() == null) goto L54;
        if (r12.m465a().containsKey("notify_effect") == true) goto L60;
    L54:
        Object[] r16 = new Object[2];     // Catch: Exception -> L83 Throwable -> L85
        r16[0] = r11.b();     // Catch: Exception -> L83 Throwable -> L85
        if (r12 == null) goto L57;
        r8 = r12.m464a();     // Catch: Exception -> L83 Throwable -> L85
    L57:
        r16[1] = r8;     // Catch: Exception -> L83 Throwable -> L85
        com.xiaomi.channel.commonutils.logger.b.m189a(String.format("drop a wake-up messages which not has 'notify_effect' attr. %1$s, %2$s", r16));     // Catch: Exception -> L83 Throwable -> L85
        n.b(this.f44a, r11, r7);     // Catch: Exception -> L83 Throwable -> L85
        return null;
    L60:
        if (r2.m204c() == true) goto L71;
        if (r11.f416a == cz.a) goto L71;
        if (com.xiaomi.push.service.ag.m626a(r11) == true) goto L66;
        n.e(this.f44a, r11, r7);     // Catch: Exception -> L83 Throwable -> L85
        boolean r17 = r2.m205d();     // Catch: Exception -> L83 Throwable -> L85
        com.xiaomi.channel.commonutils.logger.b.d("receive message without registration. need re-register!registered?" + r17);     // Catch: Exception -> L83 Throwable -> L85
        if (r17 == false) goto L117;
        a();     // Catch: Exception -> L83 Throwable -> L85
    L117:
        return null;
    L66:
        return a(r11, r7, r4, r5, r6, r18);
    L71:
        if (r2.m204c() == false) goto L82;
        if (r2.m207f() == false) goto L82;
        if (r11.f416a == cz.b) goto L77;
        n.e(this.f44a, r11, r7);     // Catch: Exception -> L83 Throwable -> L85
        MiPushClient.unregisterPush(this.f44a);     // Catch: Exception -> L83 Throwable -> L85
        goto L117
    L77:
        if (r11.m503b() == false) goto L79;
        r2.m197a();     // Catch: Exception -> L83 Throwable -> L85
        MiPushClient.clearExtras(this.f44a);     // Catch: Exception -> L83 Throwable -> L85
        PushMessageHandler.a();     // Catch: Exception -> L83 Throwable -> L85
        goto L117
    L79:
        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt unregistration message");     // Catch: Exception -> L83 Throwable -> L85
    L82:
        return a(r11, r7, r4, r5, r6, r18);
    L85:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.a(e);
        goto L117
    L88:
        if ("com.xiaomi.mipush.ERROR".equals(r1) == false) goto L96;
        MiPushCommandMessage r19 = new MiPushCommandMessage();
        dq r20 = new dq();
        byte[] r21 = r18.getByteArrayExtra("mipush_payload");     // Catch: ej -> L118
        if (r21 == null) goto L93;
        ee.a(r20, r21);     // Catch: ej -> L118
    L93:
        r19.setCommand(String.valueOf(r20.a()));
        r19.setResultCode(r18.getIntExtra("mipush_error_code", 0));
        r19.setReason(r18.getStringExtra("mipush_error_msg"));
        com.xiaomi.channel.commonutils.logger.b.d("receive a error message. code = " + r18.getIntExtra("mipush_error_code", 0) + ", msg= " + r18.getStringExtra("mipush_error_msg"));
        return r19;
    L96:
        if ("com.xiaomi.mipush.MESSAGE_ARRIVED".equals(r1) == false) goto L117;
        byte[] r22 = r18.getByteArrayExtra("mipush_payload");
        if (r22 != null) goto L100;
        r0 = "message arrived: receiving an empty message, drop";
        goto L10
    L100:
        dq r23 = new dq();
        ee.a(r23, r22);     // Catch: Exception -> L115
        a r24 = a.m195a(this.f44a);     // Catch: Exception -> L115
        if (com.xiaomi.push.service.ag.m626a(r23) == false) goto L106;
        String r25 = "message arrived: receive ignore reg message, ignore!";
    L104:
        com.xiaomi.channel.commonutils.logger.b.d(r25);     // Catch: Exception -> L115
        goto L117
    L106:
        if (r24.m204c() == true) goto L109;
        r25 = "message arrived: receive message without registration. need unregister or re-register!";
        goto L104
    L109:
        if (r24.m204c() == false) goto L114;
        if (r24.m207f() == false) goto L114;
        r25 = "message arrived: app info is invalidated";
    L114:
        return a(r23, r22);
    L115:
        e = move-exception;
        com.xiaomi.channel.commonutils.logger.b.d("fail to deal with arrived message. " + e);
        goto L117
    }

    public List<String> a(TimeZone r18, TimeZone r19, List<String> r20) {
        if (r18.equals(r19) == false) goto L5;
        return r20;
    L5:
        long r3 = ((r18.getRawOffset() - r19.getRawOffset()) / 1000) / 60;
        long r8 = Long.parseLong(r20.get(0).split(":")[0]);
        long r9 = ((((r8 * 60) + Long.parseLong(r20.get(0).split(":")[1])) - r3) + 1440) % 1440;
        long r13 = ((((Long.parseLong(r20.get(1).split(":")[0]) * 60) + Long.parseLong(r20.get(1).split(":")[1])) - r3) + 1440) % 1440;
        ArrayList r0 = new ArrayList();
        r0.add(String.format("%1$02d:%2$02d", new Object[]{Long.valueOf(r9 / 60), Long.valueOf(r9 % 60)}));
        r0.add(String.format("%1$02d:%2$02d", new Object[]{Long.valueOf(r13 / 60), Long.valueOf(r13 % 60)}));
        return r0;
    }
}
