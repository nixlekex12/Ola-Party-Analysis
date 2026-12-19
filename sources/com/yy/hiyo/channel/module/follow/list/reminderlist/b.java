package com.yy.hiyo.channel.module.follow.list.reminderlist;

import androidx.annotation.NonNull;
import com.inmobi.commons.core.configs.AdConfig;
import com.yy.appbase.data.n;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.callback.a0;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.base.bean.i1;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.ihago.channel.srv.edge.NoticeChannelInfo;
import net.ihago.channel.srv.edge.PullNoticeChannelListReq;
import net.ihago.channel.srv.edge.PullNoticeChannelListRes;
import net.ihago.channel.srv.edge.PullNoticeSource;

/* JADX INFO: loaded from: classes7.dex */
public class b implements com.yy.hiyo.channel.module.follow.list.reminderlist.c {
    private List<Long> a;
    private int b;
    private int c;

    class a extends com.yy.hiyo.proto.callback.d<PullNoticeChannelListRes> {
        final /* synthetic */ com.yy.hiyo.channel.follow.a d;
        final /* synthetic */ b f;

        a(b r1, com.yy.hiyo.channel.follow.a r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            com.yy.hiyo.channel.module.follow.protocol.a.b(this.d, r3, r2);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r3) {
            com.yy.hiyo.channel.module.follow.protocol.a.b(this.d, 400, "timeOut");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull PullNoticeChannelListRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull PullNoticeChannelListRes r4, long r5, String r7) {
            super.l(r4, r5, r7);
            StringBuilder r8 = new StringBuilder();
            r8.append("ListRefresh onResponse size = ");
            List<NoticeChannelInfo> r0 = r4.list;
            if (r0 == null) goto L5;
            int r1 = r0.size();
        L6:
            r8.append(r1);
            m.l("ReminderListModel", r8.toString(), new Object[0]);
            if (r.u(r5) == false) goto L18;
            b.d(this.f, r4.uids);
            b.f(this.f, com.yy.base.utils.r.p(r4.page_size));
            List<NoticeChannelInfo> r6 = r4.list;
            n r9 = new n();
            r9.h(0);
            if (b.c(this.f) != null) goto L11;
        L17:
            r9.g(false);
            r9.i(0);
            b.h(this.f, 0);
            com.yy.hiyo.channel.module.follow.protocol.a.c(this.d, r9);
            return;
        L11:
            if (b.c(this.f).size() <= 0) goto L17;
            if (b.c(this.f).size() >= b.e(this.f)) goto L15;
            r9.g(false);
        L16:
            r9.i(b.c(this.f).size());
            b.g(this.f, r6, r9, r4.token, this.d);
            return;
        L15:
            r9.g(true);
            goto L16
        L18:
            com.yy.hiyo.channel.module.follow.protocol.a.b(this.d, 500, "onResponseError");
            return;
        L5:
            r1 = 0;
            goto L6
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.follow.list.reminderlist.b$b, reason: collision with other inner class name */
    class C1399b extends com.yy.hiyo.proto.callback.d<PullNoticeChannelListRes> {
        final /* synthetic */ n d;
        final /* synthetic */ com.yy.hiyo.channel.follow.a f;
        final /* synthetic */ b g;

        C1399b(b r1, n r2, com.yy.hiyo.channel.follow.a r3) {
            this.g = r1;
            this.d = r2;
            this.f = r3;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            m.l("ReminderListModel", "NextPage retryWhenError canRetry = " + r4 + " reason = " + r5 + " code = " + r6, new Object[0]);
            com.yy.hiyo.channel.module.follow.protocol.a.b(this.f, r6, r5);
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("ReminderListModel", "NextPage retryWhenTimeout canRetry = " + r4, new Object[0]);
            com.yy.hiyo.channel.module.follow.protocol.a.b(this.f, 400, "timeOut");
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull PullNoticeChannelListRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull PullNoticeChannelListRes r4, long r5, String r7) {
            super.l(r4, r5, r7);
            m.l("ReminderListModel", "NextPage onResponse code = " + r5, new Object[0]);
            if (r.u(r5) == false) goto L9;
            StringBuilder r6 = new StringBuilder();
            r6.append("NextPage onResponse 这是开播列表, size= ");
            List<NoticeChannelInfo> r8 = r4.list;
            if (r8 == null) goto L7;
            int r9 = r8.size();
        L8:
            r6.append(r9);
            m.l("ReminderListModel", r6.toString(), new Object[0]);
            b.g(this.g, r4.list, this.d, r4.token, this.f);
            return;
        L7:
            r9 = 0;
            goto L8
        L9:
            com.yy.hiyo.channel.module.follow.protocol.a.b(this.f, 500, "onResponseError");
        }
    }

    class c implements a0 {
        final /* synthetic */ List a;
        final /* synthetic */ String b;
        final /* synthetic */ n c;
        final /* synthetic */ com.yy.hiyo.channel.follow.a d;
        final /* synthetic */ b f;

        c(b r1, List r2, String r3, n r4, com.yy.hiyo.channel.follow.a r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // com.yy.appbase.service.callback.a0
        public void a(int r1, String r2, String r3) {
            com.yy.hiyo.channel.module.follow.protocol.a.a(this.d, AdConfig.DEFAULT_AD_QUALITY_RETRY_INTERVAL, r2);
        }

        @Override // com.yy.appbase.service.callback.a0
        public void b(int r5, List<UserInfoKS> r6) {
            HashMap r7 = new HashMap();
            if (r6 == null) goto L11;
            Iterator<UserInfoKS> r8 = r6.iterator();
        L6:
            if (r8.hasNext() == false) goto L11;
            UserInfoKS r0 = r8.next();
            if (r0 == null) goto L6;
            r7.put(Long.valueOf(r0.uid), r0);
        L11:
            ArrayList r9 = new ArrayList();
            Iterator r1 = this.a.iterator();
        L13:
            if (r1.hasNext() == false) goto L15;
            NoticeChannelInfo r2 = (NoticeChannelInfo) r1.next();
            i1 r3 = new i1();
            r3.f((UserInfoKS) r7.get(r2.uid));
            r3.d(r2);
            r3.e(this.b);
            r9.add(r3);
            goto L13
        L15:
            b.h(this.f, this.c.b());
            this.c.f(r9);
            com.yy.hiyo.channel.module.follow.protocol.a.c(this.d, this.c);
        }

        @Override // com.yy.appbase.service.callback.a0
        public int id() {
            return 0;
        }
    }

    public b() {
        this.b = 50;
    }

    static /* synthetic */ List c(b r0) {
        return r0.a;
    }

    static /* synthetic */ List d(b r0, List r1) {
        r0.a = r1;
        return r1;
    }

    static /* synthetic */ int e(b r0) {
        return r0.b;
    }

    static /* synthetic */ int f(b r0, int r1) {
        r0.b = r1;
        return r1;
    }

    static /* synthetic */ void g(b r0, List r1, n r2, String r3, com.yy.hiyo.channel.follow.a r4) {
        r0.j(r1, r2, r3, r4);
    }

    static /* synthetic */ int h(b r0, int r1) {
        r0.c = r1;
        return r1;
    }

    private void i(List<Long> r4, n<i1> r5, com.yy.hiyo.channel.follow.a<n<i1>> r6) {
        PullNoticeChannelListReq.Builder r0 = new PullNoticeChannelListReq.Builder();
        Boolean r1 = Boolean.FALSE;
        PullNoticeChannelListReq.Builder r2 = r0.need_friends(r1);
        r2.limit(20);
        r2.source(Integer.valueOf(PullNoticeSource.PULL_NOTICE_SOURCE_INDEX.getValue()));
        r2.uids(r4);
        r2.pull_not_onshow(r1);
        r2.ab_val("3");
        r.o().M(r2.build(), new C1399b(this, r5, r6));
    }

    private void j(List<NoticeChannelInfo> r10, n<i1> r11, String r12, com.yy.hiyo.channel.follow.a<n<i1>> r13) {
        if (r10 != null) goto L4;
    L10:
        this.c = r11.b();
        com.yy.hiyo.channel.module.follow.protocol.a.c(r13, r11);
        return;
    L4:
        if (r10.size() <= 0) goto L10;
        ArrayList r0 = new ArrayList();
        Iterator<NoticeChannelInfo> r1 = r10.iterator();
    L7:
        if (r1.hasNext() == false) goto L9;
        r0.add(r1.next().uid);
        goto L7
    L9:
        ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).z(r0, new c(this, r10, r12, r11, r13));
    }

    @Override // com.yy.hiyo.channel.module.follow.list.reminderlist.c
    public void a(com.yy.hiyo.channel.follow.a<n<i1>> r4) {
        PullNoticeChannelListReq.Builder r0 = new PullNoticeChannelListReq.Builder().limit(20).source(Integer.valueOf(PullNoticeSource.PULL_NOTICE_SOURCE_INDEX.getValue())).need_friends(Boolean.TRUE);
        r0.ab_val("3");
        r.o().M(r0.build(), new a(this, r4));
    }

    @Override // com.yy.hiyo.channel.module.follow.list.reminderlist.c
    public void b(com.yy.hiyo.channel.follow.a<n<i1>> r8) {
        int r0 = this.c + 1;
        ArrayList r2 = new ArrayList();
        n<i1> r3 = new n();
        r3.h(r0);
        List<Long> r4 = this.a;
        if (r4 == null) goto L12;
        r3.i(r4.size());
        int r5 = this.b;
        int r1 = r0 * r5;
        int r6 = r5 + r1;
    L6:
        if (r1 >= this.a.size()) goto L10;
        if (r1 > r6) goto L10;
        r2.add(this.a.get(r1));
        r1 = r1 + 1;
    L10:
        if (r1 >= this.a.size()) goto L13;
        r3.g(true);
    L15:
        if (r2.size() <= 0) goto L17;
        i(r2, r3, r8);
        return;
    L17:
        this.c = r3.b();
        com.yy.hiyo.channel.module.follow.protocol.a.c(r8, r3);
        return;
    L13:
        r3.g(false);
        goto L15
    L12:
        r3.i(0);
        goto L13
    }
}
