package com.yy.hiyo.game.framework.msg.gamemsgproxy.gamecallapp;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.base.taskexecutor.u;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.game.framework.msg.gamemsgproxy.h;
import java.util.List;
import java.util.Map;
import java.util.Vector;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class a extends k {
    h a;
    String b;
    String c;

    /* JADX INFO: renamed from: com.yy.hiyo.game.framework.msg.gamemsgproxy.gamecallapp.a$a, reason: collision with other inner class name */
    class RunnableC1851a implements Runnable {
        final /* synthetic */ String a;
        final /* synthetic */ long b;
        final /* synthetic */ Vector c;
        final /* synthetic */ a d;

        RunnableC1851a(a r1, String r2, long r3, Vector r5) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.d.a.vO().FO(this.a, this.b, this.c);
        }
    }

    public a(m r1, h r2) {
        super(r1);
        this.a = r2;
    }

    public void AO(String r2, long r3, Vector<String> r5) {
        this.a.vO().DO(r2, r3, r5);
    }

    public void BO(String r8, long r9, Vector<String> r11) {
        u.q(new RunnableC1851a(this, r8, r9, r11));
    }

    public void CO(String r12, Map<String, Object> r13, int r14) {
        Object r15 = new Object();
        Vector<String> r0 = new Vector();
        String r1 = "";
        long r2 = 0;
        if (r13 == null) goto L8;
        String r16 = (String) r13.get("context");
        if (r13.get("seqId") == null) goto L7;
        r2 = ((Number) r13.get("seqId")).longValue();
    L7:
        long r9 = r2;
        String r3 = r16;
        r15 = r13.get("args");
        long r4 = r9;
    L10:
        if ((r15 instanceof List) == true) goto L82;
    L15:
        r12.hashCode();
        byte r17 = -1;
        switch(r12.hashCode()) {
            case -1114646904: goto L55;
            case -1003526081: goto L51;
            case -888252177: goto L47;
            case -873882726: goto L43;
            case -210770787: goto L39;
            case 34252801: goto L35;
            case 127670935: goto L31;
            case 1088703571: goto L27;
            case 1402195300: goto L23;
            case 1590948662: goto L19;
            default: goto L59;
        };
    L19:
        if (r12.equals("gameDownloadFile") == false) goto L59;
        r17 = 9;
        goto L59
    L23:
        if (r12.equals("gameSendData") == false) goto L59;
        r17 = 8;
        goto L59
    L27:
        if (r12.equals("getInfoFromApp") == false) goto L59;
        r17 = 7;
        goto L59
    L31:
        if (r12.equals("gameSaveDataToLocal") == false) goto L59;
        r17 = 6;
        goto L59
    L35:
        if (r12.equals("getGameInfoFromApp") == false) goto L59;
        r17 = 5;
        goto L59
    L39:
        if (r12.equals("getDeviceInfoFromApp") == false) goto L59;
        r17 = 4;
        goto L59
    L43:
        if (r12.equals("reportMetricsReturnCodeWithUri") == false) goto L59;
        r17 = 3;
        goto L59
    L47:
        if (r12.equals("getImageData") == false) goto L59;
        r17 = 2;
        goto L59
    L51:
        if (r12.equals("gameLoadDataFromLocal") == false) goto L59;
        r17 = 1;
        goto L59
    L55:
        if (r12.equals("getUserInfoFromApp") == false) goto L59;
        r17 = 0;
    L59:
        switch(r17) {
            case 0: goto L80;
            case 1: goto L79;
            case 2: goto L78;
            case 3: goto L77;
            case 4: goto L76;
            case 5: goto L75;
            case 6: goto L74;
            case 7: goto L73;
            case 8: goto L69;
            case 9: goto L61;
            default: goto L93;
        };
    L61:
        String r18 = (String) r13.get("fileUrl");
        String r19 = (String) r13.get("localFilePath");
        int r5 = 50;
        if ((r13.get(RemoteMessageConst.Notification.PRIORITY) instanceof Integer) == false) goto L68;
        int r110 = ((Integer) r13.get(RemoteMessageConst.Notification.PRIORITY)).intValue();
        if (r110 < 0) goto L67;
        r5 = r110;
    L67:
        com.yy.base.logger.m.b("GameCallAppProxy", "GAMEDOWNLOAD_FILE priority=%s", new Object[]{Integer.valueOf(r5)});
    L68:
        tO(r3, r18, r19, r5);
        return;
    L69:
        byte[] r111 = (byte[]) r13.get("header");
        byte[] r112 = (byte[]) r13.get("body");
        String r113 = this.b;
        if (r113 == null) goto L72;
        r1 = r113;
    L72:
        wO(r1, r111, r112, this.c);
        return;
    L73:
        AO(r3, r4, r0);
        return;
    L74:
        vO(r3, (String) r13.get("key"), (String) r13.get("jsonData"));
        return;
    L75:
        yO(r3, r4, r0);
        return;
    L76:
        xO(r3, r4, r0);
        return;
    L77:
        DO((String) r13.get("uri"), ((Number) r13.get(CrashHianalyticsData.TIME)).intValue(), ((Number) r13.get("returnCode")).intValue());
        return;
    L78:
        zO(r3, (String) r13.get("fileUrl"), ((Number) r13.get("scaleWidth")).intValue(), ((Number) r13.get("scaleHeight")).intValue());
        return;
    L79:
        uO(r3, (String) r13.get("objKey"));
        return;
    L80:
        BO(r3, r4, r0);
        return;
    L93:
        return;
    L82:
        r0.addAll((List) r15);     // Catch: Exception -> L13
    L13:
        e = move-exception;
        com.yy.base.logger.m.e("GameCallAppProxy", e);
        goto L15
    L8:
        r4 = 0;
        r3 = "";
        goto L10
    }

    public void DO(String r2, int r3, int r4) {
        this.a.tO().xO(r2, r3, r4);
    }

    public void EO(String r1) {
        this.c = r1;
    }

    public void FO(String r1) {
        this.b = r1;
    }

    public void tO(String r2, String r3, String r4, int r5) {
        this.a.wO().AO(r2, r3, r4, r5);
    }

    public void uO(String r2, String r3) {
        this.a.wO().BO(r2, r3);
    }

    public void vO(String r2, String r3, String r4) {
        this.a.wO().CO(r2, r3, r4);
    }

    public void wO(String r4, byte[] r5, byte[] r6, String r7) {
        if (com.yy.base.logger.m.o() == true) goto L5;
        com.yy.base.logger.m.b("GameCallAppProxy", "[gameSendData] context=%s || header=%s", new Object[]{r4, new String(r5)});
    L5:
        this.a.uO().wO(r4, r5, r6, r7);
    }

    public void xO(String r2, long r3, Vector<String> r5) {
        this.a.vO().BO(r2, r3, r5);
    }

    public void yO(String r2, long r3, Vector<String> r5) {
        this.a.vO().CO(r2, r3, r5);
    }

    public void zO(String r2, String r3, int r4, int r5) {
        this.a.wO().DO(r2, r3, r4, r5);
    }
}
