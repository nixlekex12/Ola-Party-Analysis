package com.yy.hiyo.channel.component.profile.profilecard.voiceroom;

import androidx.annotation.NonNull;
import net.ihago.money.api.charm.GetUserCharmContributionReq;
import net.ihago.money.api.charm.GetUserCharmContributionRes;
import net.ihago.money.api.charm.RetCode;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    class a extends com.yy.hiyo.proto.callback.d<GetUserCharmContributionRes> {
        final /* synthetic */ b d;
        final /* synthetic */ d f;

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.profile.profilecard.voiceroom.d$a$a, reason: collision with other inner class name */
        class RunnableC1334a implements Runnable {
            final /* synthetic */ a a;

            RunnableC1334a(a r1) {
                this.a = r1;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.d.R(-1);
            }
        }

        class b implements Runnable {
            final /* synthetic */ int a;
            final /* synthetic */ a b;

            b(a r1, int r2) {
                this.b = r1;
                this.a = r2;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.b.d.R(this.a);
            }
        }

        a(d r1, b r2) {
            this.f = r1;
            this.d = r2;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean f(boolean r1, String r2, int r3) {
            if (this.d == null) goto L7;
            com.yy.base.taskexecutor.u.W(new b(this, r3));
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.b
        public boolean g(boolean r1) {
            if (this.d == null) goto L7;
            com.yy.base.taskexecutor.u.W(new RunnableC1334a(this));
            return false;
        L7:
            return false;
        }

        @Override // com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(@NonNull GetUserCharmContributionRes r1, long r2, String r4) {
            m(r1, r2, r4);
        }

        public void m(@NonNull GetUserCharmContributionRes r3, long r4, String r6) {
            super.l(r3, r4, r6);
            com.yy.base.logger.m.l("ProfileCardDataModel", "获取魅力值/贡献值 code=%s", new Object[]{Long.valueOf(r4)});
            if (r4 != RetCode.kRetCodeOk.getValue()) goto L7;
            b r5 = this.d;
            if (r5 == null) goto L11;
            r5.a(r3.charm_value.longValue(), r3.contribution.longValue());
            return;
        L11:
            return;
        L7:
            b r7 = this.d;
            if (r7 == null) goto L13;
            r7.R(r4);
            return;
        }
    }

    public interface b {
        void R(long r1);

        void a(long r1, long r3);
    }

    public d() {
    }

    public void a(String r4, long r5, b r7) {
        com.yy.base.logger.m.l("ProfileCardDataModel", "获取魅力值/贡献值", new Object[0]);
        GetUserCharmContributionReq r6 = new GetUserCharmContributionReq.Builder().uid(Long.valueOf(r5)).build();
        com.yy.hiyo.proto.r.o().N(r4, r6, new a(this, r7));
    }
}
