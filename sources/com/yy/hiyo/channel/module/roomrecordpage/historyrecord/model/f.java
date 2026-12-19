package com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.VoiceRoomHistoryDbBean;
import com.yy.appbase.data.j;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.o;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.m;
import com.yy.base.utils.network.g;
import com.yy.base.utils.x0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.v2;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.ihago.channel.srv.mgr.GetHistoryChannelReq;
import net.ihago.channel.srv.mgr.GetHistoryChannelRes;
import net.ihago.channel.srv.mgr.HistoryChannel;

/* JADX INFO: loaded from: classes7.dex */
public class f {
    private final c0 a;
    private final Map<String, Long> b;
    private final o c;

    class a extends k<GetHistoryChannelRes> {
        final /* synthetic */ long g;
        final /* synthetic */ com.yy.appbase.common.e h;
        final /* synthetic */ f i;

        a(f r1, long r2, com.yy.appbase.common.e r4) {
            this.i = r1;
            this.g = r2;
            this.h = r4;
        }

        private static /* synthetic */ void A(com.yy.appbase.common.e r1) {
            r1.onResult(null);
        }

        public static /* synthetic */ void x(com.yy.appbase.common.e r0) {
            z(r0);
        }

        public static /* synthetic */ void y(com.yy.appbase.common.e r0) {
            A(r0);
        }

        private static /* synthetic */ void z(com.yy.appbase.common.e r1) {
            r1.onResult(null);
        }

        public void B(@NonNull GetHistoryChannelRes r12, long r13, String r15) {
            super.w(r12, r13, r15);
            if (r.u(r13) == false) goto L15;
            com.yy.hiyo.channel.base.a.o("channel/gethistory", SystemClock.uptimeMillis() - this.g, true, r13);
            if (r12 == null) goto L14;
            List<HistoryChannel> r14 = r12.history_channels;
            if (r14 != null) goto L9;
        L13:
            this.h.onResult(Collections.emptyList());
            return;
        L9:
            if (r14.size() <= 0) goto L13;
            com.yy.base.featurelog.d.b("FTVoiceRoom", "VoiceRoomHistoryRepository getHistoryRoomServerDataRequestResult" + r14.size(), new Object[0]);
            List<Object> r16 = this.i.f(r14);
            com.yy.base.featurelog.d.b("FTVoiceRoom", "VoiceRoomHistoryRepository getHistoryRoomServerDataRequestResult" + r16.size(), new Object[0]);
            if (r16.size() <= 0) goto L13;
            this.h.onResult(r16);
            return;
        L14:
            this.h.onResult(null);
            return;
        L15:
            this.h.onResult(null);
            com.yy.hiyo.channel.base.a.o("channel/gethistory", SystemClock.uptimeMillis() - this.g, false, r13);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.b
        public boolean f(boolean r11, String r12, int r13) {
            com.yy.hiyo.channel.base.a.o("channel/gethistory", SystemClock.uptimeMillis() - this.g, false, r13);
            final com.yy.appbase.common.e r0 = this.h;
            u.W(new e(r0));
            return super.f(r11, r12, r13);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.b
        public boolean g(boolean r11) {
            com.yy.hiyo.channel.base.a.o("channel/gethistory", SystemClock.uptimeMillis() - this.g, false, 99);
            final com.yy.appbase.common.e r0 = this.h;
            u.W(new d(r0));
            return super.g(r11);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            B((GetHistoryChannelRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            B((GetHistoryChannelRes) r1, r2, r4);
        }
    }

    class b implements j.l<VoiceRoomHistoryDbBean> {
        final /* synthetic */ List a;
        final /* synthetic */ com.yy.appbase.common.e b;
        final /* synthetic */ f c;

        b(f r1, List r2, com.yy.appbase.common.e r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // com.yy.appbase.data.j.l
        public void a(ArrayList<VoiceRoomHistoryDbBean> r7) {
            Collections.sort(r7);
            int r1 = 0;
            com.yy.base.featurelog.d.b("FTVoiceRoom", "VoiceRoomHistoryRepositorygetHistoryRoomDbDataResult" + r7.size(), new Object[0]);
            ArrayList r8 = f.c(this.c, r7);
            com.yy.base.featurelog.d.b("FTVoiceRoom", "VoiceRoomHistoryRepositorygetHistoryRoomDbDataResultMax" + r8.size(), new Object[0]);
            ArrayList r9 = f.d(this.c, r8);
            com.yy.base.featurelog.d.b("FTVoiceRoom", "VoiceRoomHistoryRepositorygetHistoryRoomDbDataSeven" + r9.size(), new Object[0]);
            if (r9.size() > 0) goto L5;
        L7:
            this.b.onResult(this.a);
            return;
        L5:
            if (r1 >= r9.size()) goto L7;
            VoiceRoomHistoryDbBean r0 = (VoiceRoomHistoryDbBean) r9.get(r1);
            String r2 = r0.getRoomId();
            this.a.add(r2);
            f.e(this.c).put(r2, Long.valueOf(r0.getTimestamp()));
            r1 = r1 + 1;
            goto L5
        }
    }

    public f(c0 r2) {
        this.b = new ConcurrentHashMap();
        this.a = r2;
        this.c = (o) r2.U(o.class);
    }

    public static /* synthetic */ void a(f r0, com.yy.appbase.common.e r1, List r2) {
        r0.u(r1, r2);
    }

    public static /* synthetic */ void b(com.yy.appbase.common.e r0, ArrayList r1) {
        v(r0, r1);
    }

    static /* synthetic */ ArrayList c(f r0, ArrayList r1) {
        return r0.p(r1);
    }

    static /* synthetic */ ArrayList d(f r0, ArrayList r1) {
        return r0.q(r1);
    }

    static /* synthetic */ Map e(f r0) {
        return r0.b;
    }

    private void g(Calendar r5, int... r6) {
        int r0 = r6.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        r5.set(r6[r2], 0);
        r2 = r2 + 1;
        goto L3
    }

    private com.yy.hiyo.channel.module.roomrecordpage.historyrecord.bean.a k(long r2) {
        if (m.s(Calendar.getInstance(), r2) == false) goto L7;
        int r3 = R.string.short_summary_today;
    L5:
        String r4 = x0.k(r3);
    L14:
        com.yy.hiyo.channel.module.roomrecordpage.historyrecord.bean.a r5 = new com.yy.hiyo.channel.module.roomrecordpage.historyrecord.bean.a();
        r5.b(r4);
        return r5;
    L7:
        if (t(Calendar.getInstance(), r2) == false) goto L10;
        r3 = R.string.short_summary_yestoday;
        goto L5
    L10:
        if (m.r(Calendar.getInstance(), r2) == false) goto L12;
        String r0 = "MMdd";
    L13:
        r4 = x(r2, r0);
        goto L14
    L12:
        r0 = "yyyyMMdd";
        goto L13
    }

    private ArrayList<VoiceRoomHistoryDbBean> p(ArrayList<VoiceRoomHistoryDbBean> r5) {
        if (r5.size() <= 100) goto L8;
        ArrayList<VoiceRoomHistoryDbBean> r0 = new ArrayList();
        int r2 = 0;
    L5:
        if (r2 >= 100) goto L7;
        r0.add(r5.get(r2));
        r2 = r2 + 1;
        goto L5
    L7:
        return r0;
    L8:
        return r5;
    }

    private ArrayList<VoiceRoomHistoryDbBean> q(ArrayList<VoiceRoomHistoryDbBean> r6) {
        ArrayList<VoiceRoomHistoryDbBean> r0 = new ArrayList();
        int r1 = 0;
    L4:
        if (r1 >= r6.size()) goto L9;
        VoiceRoomHistoryDbBean r2 = r6.get(r1);
        if (s(r2.getTimestamp()) == false) goto L8;
        r0.add(r2);
    L8:
        r1 = r1 + 1;
        goto L4
    L9:
        return r0;
    }

    private boolean r(Date r4, Date r5) {
        if (r4 != null) goto L6;
        if (r5 != null) goto L6;
        return true;
    L6:
        if (r4 == null) goto L11;
        if (r5 == null) goto L13;
        SimpleDateFormat r1 = new SimpleDateFormat("yyyy-MM-dd");
        if (r1.format(r4).equals(r1.format(r5)) == false) goto L14;
        return true;
    L14:
        return false;
    L13:
        return false;
    L11:
        return false;
    }

    private boolean s(long r3) {
        if (((int) ((System.currentTimeMillis() - r3) / 86400000)) >= 7) goto L5;
        return true;
    L5:
        return false;
    }

    private boolean t(Calendar r4, long r5) {
        g(r4, new int[]{11, 12, 13, 14});
        r4.add(5, -1);
        long r1 = r4.getTimeInMillis();
        r4.setTimeInMillis(r5);
        g(r4, new int[]{11, 12, 13, 14});
        if (r1 != r4.getTimeInMillis()) goto L5;
        return true;
    L5:
        return false;
    }

    private /* synthetic */ void u(com.yy.appbase.common.e r2, List r3) {
        if (r3.size() <= 0) goto L5;
        m(r2, r3);
        return;
    L5:
        r2.onResult(Collections.emptyList());
    }

    private static /* synthetic */ void v(com.yy.appbase.common.e r0, ArrayList r1) {
        r0.onResult(Integer.valueOf(r1.size()));
    }

    private void w(com.yy.appbase.common.e<List<Object>> r5, List<String> r6) {
        long r0 = SystemClock.uptimeMillis();
        GetHistoryChannelReq r7 = new GetHistoryChannelReq.Builder().cids(r6).ret_top_onlines(Boolean.TRUE).build();
        r.o().M(r7, new a(this, r0, r5));
    }

    public List<Object> f(List<HistoryChannel> r10) {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
        Long r2 = this.b.get(r10.get(0).cid);
        if (r2 == null) goto L5;
        long r5 = r2.longValue();
        r0.add(k(r5));
    L6:
        Date r3 = new Date(r5);
    L8:
        if (r1 >= r10.size()) goto L18;
        HistoryChannel r6 = r10.get(r1);
        Long r7 = this.b.get(r6.cid);
        if (r7 != null) goto L12;
        long r8 = 0;
    L14:
        if (r(r3, new Date(r8)) == false) goto L16;
        r0.add(r6);
    L17:
        r1 = r1 + 1;
        goto L8
    L16:
        r0.add(k(r8));
        r0.add(r6);
        r3 = new Date(r8);
        goto L17
    L12:
        r8 = r7.longValue();
        goto L14
    L18:
        r0.add(new com.yy.hiyo.channel.module.roomrecordpage.historyrecord.bean.a());
        return r0;
    L5:
        r5 = 0;
        goto L6
    }

    public void h() {
        this.b.clear();
    }

    public void i() {
        j r0 = ((o) this.a.U(o.class)).Pk(VoiceRoomHistoryDbBean.class);
        if (r0 == null) goto L6;
        r0.w();
        z.i().l(y.a(v2.j));
        return;
    }

    public void j(String r5) {
        com.yy.base.featurelog.d.b("FTVoiceRoom", "VoiceRoomHistoryRepositorydeleteLocalVoiceRoomHistory " + r5, new Object[0]);
        j r0 = this.c.Pk(VoiceRoomHistoryDbBean.class);
        if (r0 == null) goto L6;
        r0.z(new VoiceRoomHistoryDbBean(r5, System.currentTimeMillis()));
        return;
    }

    public void l(final com.yy.appbase.common.e<List<Object>> r4) {
        com.yy.base.featurelog.d.b("FTVoiceRoom", "VoiceRoomHistoryRepositorygetHistoryRoomDbDataStart", new Object[0]);
        n(new com.yy.hiyo.channel.module.roomrecordpage.historyrecord.model.b(this, r4));
    }

    public void m(com.yy.appbase.common.e<List<Object>> r4, List<String> r5) {
        if (g.N(com.yy.base.g.b) == true) goto L6;
        r4.onResult(null);
        return;
    L6:
        com.yy.base.featurelog.d.b("FTVoiceRoom", "VoiceRoomHistoryRepositorygetHistoryRoomServerDataRequestStart" + r5.size(), new Object[0]);
        w(r4, r5);
    }

    public void n(com.yy.appbase.common.e<List<String>> r4) {
        ArrayList r0 = new ArrayList();
        j r1 = this.c.Pk(VoiceRoomHistoryDbBean.class);
        if (r1 != null) goto L6;
        r4.onResult(r0);
        return;
    L6:
        r1.F(new b(this, r0, r4));
    }

    public void o(final com.yy.appbase.common.e<Integer> r3) {
        j r0 = this.c.Pk(VoiceRoomHistoryDbBean.class);
        if (r0 != null) goto L6;
        r3.onResult(0);
        return;
    L6:
        r0.F(new c(r3));
    }

    public String x(long r3, String r5) {
        if (r5 != null) goto L4;
    L5:
        r5 = "yyyyMMdd";
    L7:
        return com.yy.base.utils.d.a.b(new Date(r3), r5);
    L4:
        if (r5.isEmpty() == false) goto L7;
        goto L5
    }

    public void y(String r5) {
        com.yy.base.featurelog.d.b("FTVoiceRoom", "VoiceRoomHistoryRepositoryupdateLocalVoiceRoomHistory " + r5, new Object[0]);
        j r0 = this.c.Pk(VoiceRoomHistoryDbBean.class);
        if (r0 == null) goto L6;
        r0.U(new VoiceRoomHistoryDbBean(r5, System.currentTimeMillis()), true);
        return;
    }
}
