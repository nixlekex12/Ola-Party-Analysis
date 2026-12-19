package com.yy.hiyo.channel.component.contribution;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.squareup.wire.AndroidMessage;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import common.Result;
import java.util.List;
import net.ihago.money.api.contribrank.GetContribInfoReq;
import net.ihago.money.api.contribrank.GetContribInfoRes;
import net.ihago.money.api.contribrank.GetWeekContributionsReq;
import net.ihago.money.api.contribrank.GetWeekContributionsRes;

/* JADX INFO: loaded from: classes6.dex */
public class b {
    private com.yy.hiyo.mvp.base.callback.a a;

    class a extends k<GetWeekContributionsRes> {
        final /* synthetic */ h g;
        final /* synthetic */ b h;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.contribution.b$a$a, reason: collision with other inner class name */
        class RunnableC1278a implements Runnable {
            final /* synthetic */ String a;
            final /* synthetic */ int b;
            final /* synthetic */ a c;

            RunnableC1278a(a r1, String r2, int r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                m.l("GiftContributionModel", "getWeekContributions retryWhenError reason and code :" + this.a + "," + this.b, new Object[0]);
                h r0 = this.c.g;
                if (r0 == null) goto L6;
                r0.onError(this.b, this.a);
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.contribution.b$a$b, reason: collision with other inner class name */
        class RunnableC1279b implements Runnable {
            final /* synthetic */ a a;

            RunnableC1279b(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                h r0 = this.a.g;
                if (r0 == null) goto L6;
                r0.onError(-1, "time out");
                return;
            }
        }

        a(b r1, h r2) {
            this.h = r1;
            this.g = r2;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            u.W(new RunnableC1278a(this, r3, r4));
            return super.f(r2, r3, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("GiftContributionModel", "getWeekContributions retryWhenTimeout reason and code time out", new Object[0]);
            u.W(new RunnableC1279b(this));
            return super.g(r4);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull Object r1, long r2, String r4) {
            x((GetWeekContributionsRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(@NonNull AndroidMessage r1, long r2, String r4) {
            x((GetWeekContributionsRes) r1, r2, r4);
        }

        public void x(@NonNull GetWeekContributionsRes r4, long r5, String r7) {
            super.w(r4, r5, r7);
            m.l("GiftContributionModel", "getWeekContributions onResponse code: " + r5, new Object[0]);
            if (r.u(r5) == false) goto L7;
            long r6 = r4.contributions.longValue();
            h r8 = this.g;
            if (r8 == null) goto L9;
            r8.u1(r6);
            return;
        L9:
            return;
        L7:
            Result r9 = r4.result;
            m.l("GiftContributionModel", "getWeekContributions errorCode:%s, errorInfo:%s", new Object[]{r9.errcode, r9.errmsg});
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.contribution.b$b, reason: collision with other inner class name */
    class C1280b extends com.yy.hiyo.proto.callback.d<GetContribInfoRes> {
        String d;
        final /* synthetic */ String f;
        final /* synthetic */ j g;
        final /* synthetic */ b h;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.contribution.b$b$a */
        class a implements Runnable {
            final /* synthetic */ C1280b a;

            a(C1280b r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                j r0 = this.a.g;
                if (r0 == null) goto L6;
                r0.b(-1, "timeout");
                return;
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.contribution.b$b$b, reason: collision with other inner class name */
        class RunnableC1281b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ String b;
            final /* synthetic */ C1280b c;

            RunnableC1281b(C1280b r1, int r2, String r3) {
                this.c = r1;
                this.a = r2;
                this.b = r3;
            }

            @Override // java.lang.Runnable
            public void run() {
                j r0 = this.c.g;
                if (r0 == null) goto L6;
                r0.b(this.a, this.b);
                return;
            }
        }

        C1280b(b r1, String r2, j r3) {
            this.h = r1;
            this.f = r2;
            this.g = r3;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r4, String r5, int r6) {
            m.l("GiftContributionModel", "getContributionsInfo error, reason:" + r5 + "code:" + r6, new Object[0]);
            u.W(new RunnableC1281b(this, r6, r5));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            m.l("GiftContributionModel", "getContributionsInfo timeout", new Object[0]);
            u.W(new a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetContribInfoRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetContribInfoRes r6, long r7, String r9) {
            super.l(r6, r7, r9);
            int r1 = 0;
            if (TextUtils.isEmpty(this.d) == true) goto L9;
            if (this.d.equals(this.f) == true) goto L9;
            m.l("GiftContributionModel", "getContributionsInfo roomId not right", new Object[0]);
            return;
        L9:
            if (r.u(r7) == false) goto L22;
            List<Long> r8 = r6.top_day_uids;
            List<Long> r10 = r6.top_week_uids;
            m.l("GiftContributionModel", "getContributionsInfo topDay:" + r8 + ", topWeek:" + r10, new Object[0]);
            int r11 = r8.size();
            int r0 = 0;
        L11:
            if (r0 >= r11) goto L13;
            ContributionDataManager.Instance.addDayTopUser(r8.get(r0).longValue(), r0);
            r0 = r0 + 1;
            goto L11
        L13:
            int r12 = r10.size();
        L14:
            if (r1 >= r12) goto L16;
            ContributionDataManager.Instance.addWeekTopUser(r10.get(r1).longValue(), r1);
            r1 = r1 + 1;
            goto L14
        L16:
            j r13 = this.g;
            if (r13 == null) goto L23;
            r13.c(r6.day_contributions.longValue(), r8);
            return;
        L23:
            return;
        }
    }

    b(com.yy.hiyo.mvp.base.callback.a r1) {
        this.a = r1;
    }

    public void a(String r5, j r6) {
        GetContribInfoReq r0 = new GetContribInfoReq.Builder().rid(r5).build();
        r.o().M(r0, com.yy.hiyo.mvp.base.callback.k.r(this.a, new C1280b(this, r5, r6)));
    }

    public void b(String r4, h r5) {
        GetWeekContributionsReq r6 = new GetWeekContributionsReq.Builder().rid(r4).build();
        m.l("GiftContributionModel", "getWeekContributions request start", new Object[0]);
        r.o().H(r6, com.yy.hiyo.mvp.base.callback.k.r(this.a, new a(this, r5)));
    }
}
