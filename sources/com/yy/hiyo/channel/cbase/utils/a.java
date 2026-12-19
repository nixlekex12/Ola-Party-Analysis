package com.yy.hiyo.channel.cbase.utils;

import android.os.SystemClock;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.p1;
import com.yy.hiyo.channel.cbase.context.pagelifecycle.d;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.proto.r;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class a {
    public static void a(Class r8) {
        if (g.f == false) goto L20;
        Class<?>[] r0 = r8.getInterfaces();
        if (r0.length == 0) goto L7;
    L9:
        int r1 = r0.length;
        int r3 = 0;
        boolean r4 = false;
    L11:
        if (r3 >= r1) goto L16;
        if (p1.k(r0[r3].getName(), d.class.getName()) == false) goto L15;
        r4 = true;
    L15:
        r3 = r3 + 1;
        goto L11
    L16:
        if (r4 == false) goto L19;
        return;
    L19:
        throw new IllegalStateException(String.format("reuse view error, class %s", new Object[]{r8}));
    L7:
        if (r8.getSuperclass() == null) goto L9;
        r0 = r8.getSuperclass().getInterfaces();
        goto L9
    }

    public static long b() {
        long r0 = SystemClock.elapsedRealtime() - r.o().h();
        return r.o().r() + r0;
    }

    public static int c(@Nullable GameInfo r7) {
        byte r1 = 1;
        if (r7 != null) goto L5;
    L104:
        m.w("ChannelUtils", "getMode gameInfo is bull", new Object[0]);
        return 1;
    L5:
        if (com.yy.base.utils.r.e(r7.gid) == true) goto L104;
        m.l("ChannelUtils", "getMode gid: %s isOutterGame: %s", new Object[]{r7.gid, Boolean.valueOf(r7.getIsOutterGame())});
        if (r7.is3DParty() == false) goto L12;
        return 19;
    L12:
        if (r7.isLiveCloudGame() == false) goto L16;
        return LocationRequest.PRIORITY_LOW_POWER;
    L16:
        if (r7.getIsOutterGame() == false) goto L20;
        return 400;
    L20:
        if (r7.isRoomCheesGame() == false) goto L24;
        return 100;
    L24:
        if (r7.isRoomBocaiGame() == false) goto L28;
        return LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
    L28:
        if (r7.isRoomAssistGame() == false) goto L31;
        return 300;
    L31:
        String r8 = r7.gid;
        r8.hashCode();
        switch(r8.hashCode()) {
            case -1354573888: goto L78;
            case -988477063: goto L75;
            case 106541: goto L71;
            case 3052376: goto L67;
            case 21675644: goto L63;
            case 103890722: goto L59;
            case 108270587: goto L55;
            case 609067029: goto L51;
            case 964783371: goto L47;
            case 1075250543: goto L43;
            case 1270520546: goto L39;
            case 1432511431: goto L35;
            default: goto L33;
        };
    L33:
        r1 = -1;
    L81:
        switch(r1) {
            case 0: goto L102;
            case 1: goto L100;
            case 2: goto L99;
            case 3: goto L98;
            case 4: goto L96;
            case 5: goto L94;
            case 6: goto L92;
            case 7: goto L90;
            case 8: goto L88;
            case 9: goto L90;
            case 10: goto L86;
            case 11: goto L84;
            default: goto L82;
        };
    L82:
        return CrashConfig.DEFAULT_MAX_NO_OF_LINES;
    L84:
        return 22;
    L86:
        return 15;
    L88:
        return 18;
    L90:
        return 103;
    L92:
        return 14;
    L94:
        return 12;
    L96:
        return 101;
    L98:
        return 10;
    L99:
        return 11;
    L100:
        return 13;
    L102:
        return 21;
    L35:
        if (r8.equals("celebrate") == false) goto L33;
        r1 = 11;
        goto L81
    L39:
        if (r8.equals("multivideo") == false) goto L33;
        r1 = 10;
        goto L81
    L43:
        if (r8.equals("wangguojizhan_yuyinfang") == false) goto L33;
        r1 = 9;
        goto L81
    L47:
        if (r8.equals("sharescreen") == false) goto L33;
        r1 = 8;
        goto L81
    L51:
        if (r8.equals("duomaomao_yuyinfang") == false) goto L33;
        r1 = 7;
        goto L81
    L55:
        if (r8.equals("radio") == false) goto L33;
        r1 = 6;
        goto L81
    L59:
        if (r8.equals("micup") == false) goto L33;
        r1 = 5;
        goto L81
    L63:
        if (r8.equals("dayingjia") == false) goto L33;
        r1 = 4;
        goto L81
    L67:
        if (r8.equals("chat") == false) goto L33;
        r1 = 3;
        goto L81
    L71:
        if (r8.equals("ktv") == false) goto L33;
        r1 = 2;
        goto L81
    L75:
        if (r8.equals("pickme") == true) goto L81;
    L78:
        if (r8.equals("couple") == false) goto L33;
        r1 = 0;
        goto L81
    }

    public static boolean d(@Nullable GameInfo r4) {
        if (r4 != null) goto L5;
    L45:
        return false;
    L5:
        if (com.yy.base.utils.r.e(r4.gid) == true) goto L45;
        if (r4.isRoomCheesGame() == false) goto L11;
        return true;
    L11:
        if (r4.isRoomAssistGame() == false) goto L14;
        return true;
    L14:
        if (r4.getIsOutterGame() == false) goto L16;
        return true;
    L16:
        String r5 = r4.gid;
        r5.hashCode();
        byte r1 = -1;
        switch(r5.hashCode()) {
            case -988477063: goto L40;
            case 106541: goto L36;
            case 3052376: goto L32;
            case 103890722: goto L28;
            case 108270587: goto L24;
            case 1270520546: goto L20;
            default: goto L43;
        };
    L43:
        switch(r1) {
            case 0: goto L45;
            case 1: goto L45;
            case 2: goto L45;
            case 3: goto L45;
            case 4: goto L45;
            case 5: goto L45;
            default: goto L44;
        };
    L44:
        return true;
    L20:
        if (r5.equals("multivideo") == false) goto L43;
        r1 = 5;
        goto L43
    L24:
        if (r5.equals("radio") == false) goto L43;
        r1 = 4;
        goto L43
    L28:
        if (r5.equals("micup") == false) goto L43;
        r1 = 3;
        goto L43
    L32:
        if (r5.equals("chat") == false) goto L43;
        r1 = 2;
        goto L43
    L36:
        if (r5.equals("ktv") == false) goto L43;
        r1 = 1;
        goto L43
    L40:
        if (r5.equals("pickme") == false) goto L43;
        r1 = 0;
        goto L43
    }
}
