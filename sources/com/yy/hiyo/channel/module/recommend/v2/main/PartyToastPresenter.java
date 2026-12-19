package com.yy.hiyo.channel.module.recommend.v2.main;

import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.aa;
import com.yy.base.utils.d1;
import com.yy.hiyo.mvp.base.BasePresenter;
import java.util.Calendar;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes7.dex */
public final class PartyToastPresenter extends BasePresenter<com.yy.hiyo.mvp.base.h> {
    private long a;
    private boolean b;
    private int c;
    private int d;
    private int f;
    private boolean g;

    public PartyToastPresenter() {
        this.b = true;
        this.c = 1;
        this.d = 3;
        this.f = 3;
    }

    public static final /* synthetic */ boolean Xe(PartyToastPresenter r0) {
        return r0.g;
    }

    public static final /* synthetic */ int Ye(PartyToastPresenter r0) {
        return r0.f;
    }

    public static final /* synthetic */ void Ze(PartyToastPresenter r0, boolean r1) {
        r0.g = r1;
    }

    public final void showToast(int r14) {
        if (d1.g("key_party_create_tips_show", false) == false) goto L6;
        com.yy.base.logger.m.l("PartyToastPresenter", "showToast createTipsShow", new Object[0]);
        return;
    L6:
        long r5 = d1.n("key_party_start_day", 0);
        if (r5 != 0) goto L11;
        d1.x("key_party_start_day", System.currentTimeMillis());
        com.yy.base.logger.m.l("PartyToastPresenter", "showToast, startDay 0", new Object[0]);
        return;
    L11:
        if (this.g == false) goto L15;
        com.yy.base.logger.m.l("PartyToastPresenter", "showToast hasShow", new Object[0]);
        return;
    L15:
        if (r14 == 1) goto L19;
        if (r14 == 5) goto L19;
        com.yy.base.logger.m.l("PartyToastPresenter", "showToast type not right, type:%s", new Object[]{Integer.valueOf(r14)});
        return;
    L19:
        long r8 = (System.currentTimeMillis() - r5) / ((long) 86400000);
        if (r8 != 0) goto L23;
        com.yy.base.logger.m.l("PartyToastPresenter", "showToast dayDivider 0", new Object[0]);
        return;
    L23:
        aa r6 = (aa) UnifyConfig.INSTANCE.getConfigData(BssCode.REMINDER_GUIDE);
        if (r6 == null) goto L28;
        aa.a r7 = r6.a();
        if (r7 == null) goto L28;
        this.a = r7.c();
        this.b = r7.e();
        this.c = r7.a();
        this.d = r7.d();
        this.f = r7.b();
    L28:
        com.yy.base.logger.m.l("PartyToastPresenter", "showToast, maxDayDivider:%s, isRemindShow:%s, maxReminderCount:%s, maxReminderMax:%s, maxFansCount:%s, dayDivider:%s", new Object[]{Long.valueOf(this.a), Boolean.valueOf(this.b), Integer.valueOf(this.c), Integer.valueOf(this.d), Integer.valueOf(this.f), Long.valueOf(r8)});
        if (this.b == true) goto L32;
        com.yy.base.logger.m.l("PartyToastPresenter", "showToast, isRemindShow false", new Object[0]);
        return;
    L32:
        if (r8 != 0) goto L34;
    L37:
        final Ref$IntRef r15 = new Ref$IntRef();
        r15.element = d1.l("key_party_reminder_show_count", 0);
        final Ref$IntRef r0 = new Ref$IntRef();
        r0.element = d1.l("key_party_reminder_show_total", 0);
        com.yy.base.logger.m.l("PartyToastPresenter", "showToast, reminderCount:%s, reminderTotal:%s", new Object[]{Integer.valueOf(r15.element), Integer.valueOf(r0.element)});
        if (r0.element < this.d) goto L42;
        com.yy.base.logger.m.l("PartyToastPresenter", "showToast, reminderTotal max", new Object[0]);
        return;
    L42:
        if (com.yy.base.utils.m.s(Calendar.getInstance(), d1.n("key_party_reminder_show_time", 0)) == true) goto L45;
        com.yy.base.logger.m.l("PartyToastPresenter", "showToast, is not today", new Object[0]);
        r15.element = 0;
    L45:
        if (r15.element < this.c) goto L48;
        com.yy.base.logger.m.l("PartyToastPresenter", "showToast, reminderCount max", new Object[0]);
        return;
    L48:
        com.yy.hiyo.relation.base.a r2 = (com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class);
        if (r2 == null) goto L52;
        com.yy.hiyo.relation.base.a.C2277a.d(r2, com.yy.appbase.account.b.n(), new AnonymousClass2(this, r15, r0), null, 4, null);
        return;
    L52:
        return;
    L34:
        if (r8 >= (this.a - 1)) goto L37;
        com.yy.base.logger.m.l("PartyToastPresenter", "showToast, dayDivider is small", new Object[0]);
    }
}
