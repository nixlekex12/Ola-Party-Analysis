package com.yy.hiyo.channel.plugins.bocai.data.proto;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.money.api.spinach.AutoStartInfo;
import net.ihago.money.api.spinach.CancelInfo;
import net.ihago.money.api.spinach.CloseInfo;
import net.ihago.money.api.spinach.JoinInfo;
import net.ihago.money.api.spinach.MemberResult;
import net.ihago.money.api.spinach.NotPaidInfo;
import net.ihago.money.api.spinach.OpenInfo;
import net.ihago.money.api.spinach.ResultInfo;
import net.ihago.money.api.spinach.SpinachNotify;
import net.ihago.money.api.spinach.Uri;

/* JADX INFO: loaded from: classes7.dex */
public class d {
    private a a;

    public d(a r1) {
        this.a = r1;
    }

    public void a(SpinachNotify r15) {
        if (r15 != null) goto L7;
        com.yy.base.featurelog.d.b("FTWealth", "handle notify null", new Object[0]);
        return;
    L7:
        if (this.a != null) goto L10;
        com.yy.base.featurelog.d.b("FTWealth", "handle listener null", new Object[0]);
        return;
    L10:
        com.yy.base.featurelog.d.b("FTWealth", "receive notify:%s", new Object[]{r15.uri});
        Uri r3 = r15.uri;
        if (r3 != Uri.UriAutoStart) goto L16;
        AutoStartInfo r16 = r15.auto_start_info;
        if (r16 == null) goto L58;
        this.a.m(r16.rid, r16.record_id.longValue(), com.yy.hiyo.channel.plugins.bocai.data.bean.d.b(r16.diamond.intValue(), r16.conf_id.intValue()));
        return;
    L58:
        return;
    L16:
        if (r3 != Uri.UriCancel) goto L19;
        CancelInfo r17 = r15.cancel_info;
        com.yy.base.featurelog.d.b("FTWealth", "WealthNotifyHandler handle cancel, roomId:%s, recordId:%s, result:%s", new Object[]{r17.rid, r17.record_id, r17.members});
        this.a.k(r17.rid, r17.uid.longValue(), r17.record_id.longValue(), r17.members);
        return;
    L19:
        if (r3 != Uri.UriClose) goto L24;
        CloseInfo r18 = r15.close_info;
        if (r18 == null) goto L61;
        this.a.i(r18.rid, r18.record_id.longValue());
        return;
    L61:
        return;
    L24:
        if (r3 != Uri.UriJoin) goto L27;
        JoinInfo r19 = r15.join_info;
        com.yy.base.featurelog.d.b("FTWealth", "WealthNotifyHandler handle join, roomId:%s, recordId:%s, result:%s", new Object[]{r19.rid, r19.record_id, r19.members});
        this.a.h(r19.rid, r19.uid.longValue(), r19.record_id.longValue(), r19.members);
        return;
    L27:
        if (r3 != Uri.UriNotPaid) goto L30;
        NotPaidInfo r110 = r15.not_paid_info;
        com.yy.base.featurelog.d.b("FTWealth", "WealthNotifyHandler handle notPaid, uri:%s", new Object[]{r110.type});
        this.a.f(r110.rid, r110.record_id.longValue(), r110.uid.longValue(), r110.getTypeValue());
        return;
    L30:
        if (r3 != Uri.UriOpen) goto L35;
        OpenInfo r111 = r15.open_info;
        if (r111 == null) goto L65;
        this.a.j(r111.rid, r111.record_id.longValue(), com.yy.hiyo.channel.plugins.bocai.data.bean.d.b(r111.diamond.intValue(), r111.conf_id.intValue()));
        return;
    L65:
        return;
    L35:
        if (r3 != Uri.UriResult) goto L67;
        ResultInfo r112 = r15.result_info;
        if (r112 == null) goto L68;
        ArrayList r11 = new ArrayList();
        List<MemberResult> r4 = r112.results;
        if (r4 == null) goto L47;
        Iterator<MemberResult> r5 = r4.iterator();
    L42:
        if (r5.hasNext() == false) goto L47;
        MemberResult r6 = r5.next();
        if (r6 == null) goto L42;
        r11.add(com.yy.hiyo.channel.plugins.bocai.data.bean.a.a(r6));
    L47:
        com.yy.base.featurelog.d.b("FTWealth", "WealthNotifyHandler handle result, roomId:%s, recordId:%s, result:%s", new Object[]{r112.rid, r112.record_id, r11});
        if (r11.size() != 0) goto L51;
        com.yy.base.featurelog.d.b("FTWealth", "WealthNotifyHandler handle result, roomId:%s, recordId:%s, result null", new Object[]{r112.rid, r112.record_id});
        return;
    L51:
        this.a.g(r112.rid, r112.record_id.longValue(), r11, r112.time.longValue());
        return;
    L68:
        return;
    }
}
