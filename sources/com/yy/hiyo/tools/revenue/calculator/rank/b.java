package com.yy.hiyo.tools.revenue.calculator.rank;

import androidx.annotation.NonNull;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.proto.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.ihago.room.api.calculator.ContributorsRank;
import net.ihago.room.api.calculator.GetCharmContributorsRankReq;
import net.ihago.room.api.calculator.GetCharmContributorsRankRes;

/* JADX INFO: loaded from: classes9.dex */
public class b {

    class a extends com.yy.hiyo.proto.callback.d<GetCharmContributorsRankRes> {
        final /* synthetic */ long d;
        final /* synthetic */ InterfaceC2368b f;
        final /* synthetic */ b g;

        /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.calculator.rank.b$a$a, reason: collision with other inner class name */
        class RunnableC2366a implements Runnable {
            final /* synthetic */ a a;

            RunnableC2366a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.f.a();
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.calculator.rank.b$a$b, reason: collision with other inner class name */
        class RunnableC2367b implements Runnable {
            final /* synthetic */ a a;

            RunnableC2367b(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.f.a();
            }
        }

        a(b r1, long r2, InterfaceC2368b r4) {
            this.g = r1;
            this.d = r2;
            this.f = r4;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r2, String r3, int r4) {
            com.yy.base.featurelog.d.b("FTCalculator", "CalculatorRankModel getRank 结果:%s", new Object[]{Integer.valueOf(r4)});
            u.W(new RunnableC2367b(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r4) {
            com.yy.base.featurelog.d.b("FTCalculator", "CalculatorRankModel getRank 结果: timeout", new Object[0]);
            u.W(new RunnableC2366a(this));
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetCharmContributorsRankRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetCharmContributorsRankRes r10, long r11, String r13) {
            super.l(r10, r11, r13);
            int r14 = 1;
            com.yy.base.featurelog.d.b("FTCalculator", "CalculatorRankModel getRank 结果:%s", new Object[]{Long.valueOf(r11)});
            if (r.u(r11) == false) goto L9;
            ArrayList r12 = new ArrayList();
            Iterator<ContributorsRank> r15 = r10.ranks.iterator();
        L6:
            if (r15.hasNext() == false) goto L8;
            ContributorsRank r0 = r15.next();
            com.yy.hiyo.tools.revenue.calculator.rank.a r8 = new com.yy.hiyo.tools.revenue.calculator.rank.a(r0.avatar, r0.charm_value.longValue(), r0.nick, r0.uid.longValue());
            r8.h(r14);
            r8.g(this.d);
            r12.add(r8);
            r14 = r14 + 1;
            goto L6
        L8:
            this.f.c(r10.charm_value.longValue(), r12);
            return;
        L9:
            this.f.a();
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.tools.revenue.calculator.rank.b$b, reason: collision with other inner class name */
    public interface InterfaceC2368b {
        void a();

        void c(long r1, List<com.yy.hiyo.tools.revenue.calculator.rank.a> r3);
    }

    public b() {
    }

    public void a(String r4, long r5, long r7, InterfaceC2368b r9) {
        com.yy.base.featurelog.d.b("FTCalculator", "CalculatorRankModel getRank: roomid:%s, uid:%s", new Object[]{r4, Long.valueOf(r5)});
        r.o().N(r4, new GetCharmContributorsRankReq.Builder().uid(Long.valueOf(r5)).limit(100).build(), new a(this, r7, r9));
    }
}
