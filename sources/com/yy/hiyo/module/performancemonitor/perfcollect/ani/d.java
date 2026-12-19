package com.yy.hiyo.module.performancemonitor.perfcollect.ani;

import android.os.SystemClock;
import android.view.View;
import android.view.animation.Animation;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.unifyconfig.config.opt.OptStrategy;
import com.yy.appbase.unifyconfig.config.opt.ani.AniOptConfigItem;
import com.yy.appbase.unifyconfig.config.opt.general.monitor.GeneralMonitorConfigData;
import com.yy.appbase.util.i;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.g;
import com.yy.base.memoryrecycle.views.p;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.ui.r;
import com.yy.hiidostatis.api.StatisContent;

/* JADX INFO: loaded from: classes8.dex */
public class d {

    class a implements g.a {
        a() {
        }

        @Override // com.yy.base.memoryrecycle.views.g.a
        public void onStartAnimation(g r2, Animation r3) {
            if (r2.isAttachToWindow() == true) goto L5;
        L10:
            d.b(r2, true);
            return;
        L5:
            if (r2.isWindowInVisible() == true) goto L10;
            if (com.yy.base.utils.g.e() == false) goto L12;
            m.l("AniManager_ViewAnimation", "onStartAnimation:%s", new Object[]{r2.getTheRealView().getAnimation()});
            return;
        }

        @Override // com.yy.base.memoryrecycle.views.g.a
        public void onViewInvisible(g r2) {
            d.b(r2, false);
        }

        @Override // com.yy.base.memoryrecycle.views.g.a
        public void onViewVisible(g r1) {
            d.a(r1);
        }
    }

    class b implements com.yy.appbase.unifyconfig.config.opt.ani.a.b {
        final /* synthetic */ int a;
        final /* synthetic */ g b;
        final /* synthetic */ View c;
        final /* synthetic */ Animation d;

        b(int r1, g r2, View r3, Animation r4) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public boolean a() {
            Animation r0 = this.d;
            if (r0 != null) goto L5;
            return false;
        L5:
            if (r0.getRepeatCount() != (-1)) goto L10;
            return true;
        L10:
            return false;
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public int b() {
            View r0 = this.c;
            if (r0 != null) goto L7;
            return -1;
        L7:
            return r0.getId();
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public /* synthetic */ String c() {
            return com.yy.appbase.unifyconfig.config.opt.ani.b.a(this);
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public String d() {
            return "";
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public String getId() {
            if (this.c != null) goto L6;
            return "";
        L6:
            if (p1.E("") == true) goto L8;
        L13:
            String r0 = "";
        L14:
            if (r0 != null) goto L17;
            return "";
        L17:
            return r0;
        L8:
            if (b() <= 0) goto L13;
            r0 = this.c.getResources().getResourceEntryName(this.c.getId());     // Catch: Throwable -> L11
        L11:
            th = move-exception;
            m.e("AniManager", th);
            goto L13
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public String getTag() {
            return "";
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public int getType() {
            return this.a;
        }

        @Override // com.yy.appbase.unifyconfig.config.opt.ani.a.b
        public String getWindowName() {
            String r0 = this.b.getWindowName();
            if (this.c != null) goto L5;
        L9:
            if (r0 != null) goto L12;
            return "";
        L12:
            return r0;
        L5:
            if (p1.E(r0) == false) goto L9;
            AbstractWindow r1 = r.getHisWidow(this.c);
            if (r1 == null) goto L9;
            r0 = r1.getWindowName();
            goto L9
        }
    }

    static /* synthetic */ void a(g r0) {
        e(r0);
    }

    static /* synthetic */ void b(g r0, boolean r1) {
        d(r0, r1);
    }

    private static com.yy.appbase.unifyconfig.config.opt.ani.a.b c(g r2, Animation r3, int r4) {
        return new b(r4, r2, r2.getTheRealView(), r3);
    }

    private static void d(g r9, boolean r10) {
        if (r9 != null) goto L4;
        return;
    L4:
        if (r9.getTheRealView() != null) goto L6;
        return;
    L6:
        if (r9.getTheRealView().getAnimation() != null) goto L8;
        return;
    L8:
        if (r9.getTheRealView().getAnimation().hasEnded() == false) goto L11;
        return;
    L11:
        if (r9.getTheRealView().getAnimation().hasEnded() == true) goto L13;
        Animation r0 = r9.getTheRealView().getAnimation();
        int r4 = 2;
        if (r10 == false) goto L21;
        int r5 = 1;
    L22:
        com.yy.appbase.unifyconfig.config.opt.ani.a.b r1 = c(r9, r0, r5);
        OptStrategy r6 = com.yy.appbase.unifyconfig.config.opt.ani.a.c("viewAnimation", r1);
        if (r6 != null) goto L25;
    L26:
        if (r6 != null) goto L43;
        if (r1.a() == false) goto L43;
    L29:
        r9.getTheRealView().getAnimation().cancel();
        r9.getTheRealView().setTag(R.id.yy_animation_auto_pause_id, Boolean.TRUE);
        if (r6 == null) goto L32;
        r9.getTheRealView().setTag(R.id.yy_animation_auto_pause_time, Long.valueOf(SystemClock.elapsedRealtime()));
    L32:
        if (r10 == true) goto L34;
    L36:
        String r11 = "ViewAnimation_AutoPause";
    L37:
        i.a(r11);
        Object[] r12 = new Object[2];
        r12[0] = r9.getTheRealView().getAnimation();
        if (r6 == null) goto L41;
        r4 = 1;
    L41:
        r12[1] = Integer.valueOf(r4);
        m.l("AniManager_ViewAnimation", "opt viewAni pause ani:%s, %d", r12);
        return;
    L34:
        if (r9.isWindowInVisible() == false) goto L36;
        r11 = "ViewAnimation_StartHold";
    L43:
        if (com.yy.base.utils.g.e() == false) goto L45;
        m.l("AniManager_ViewAnimation", "opt viewAni not pause ani:%s", new Object[]{r9.getTheRealView().getAnimation()});
    L45:
        i(0, r1, 2, "ani_invisible");
        return;
    L25:
        if (r6.type == 2) goto L29;
    L21:
        r5 = 2;
        goto L22
    L13:
        if (com.yy.base.utils.g.e() == true) goto L15;
        return;
    L15:
        if (d1.g("key_force_log_perf_stack", false) == false) goto L48;
        m.l("AniManager_ViewAnimation", "handleViewInVisible animation hasEnd:%s", new Object[]{r9.getTheRealView().getAnimation()});
        return;
    }

    private static void e(g r13) {
        if (r13 != null) goto L4;
        return;
    L4:
        if (r13.getTheRealView() != null) goto L6;
        return;
    L6:
        if (r13.getTheRealView().getAnimation() == null) goto L47;
        Object r0 = r13.getTheRealView().getTag(R.id.yy_animation_auto_pause_id);
        if ((r0 instanceof Boolean) == true) goto L11;
        return;
    L11:
        if (((Boolean) r0).booleanValue() == false) goto L42;
        Animation r2 = r13.getTheRealView().getAnimation();
        if (r2.getRepeatCount() != (-1)) goto L18;
        if (g(r2) == false) goto L18;
        r2.reset();
        r2.start();
        r13.getTheRealView().setTag(R.id.yy_animation_auto_pause_id, Boolean.FALSE);
        r13.getTheRealView().setTag(R.id.yy_animation_auto_pause_time, 0L);
        m.l("AniManager_ViewAnimation", "opt viewAni resumeAnimation1: %s", new Object[]{r2});
        return;
    L18:
        if (g(r2) == false) goto L36;
        Object r3 = r13.getTheRealView().getTag(R.id.yy_animation_auto_pause_time);
        if ((r0 instanceof Long) == false) goto L22;
        long r4 = ((Long) r3).longValue();
    L23:
        r13.getTheRealView().setTag(R.id.yy_animation_auto_pause_id, Boolean.FALSE);
        r13.getTheRealView().setTag(R.id.yy_animation_auto_pause_time, 0L);
        int r14 = r2.getRepeatCount();
        long r1 = r2.getDuration() * ((long) (r14 + 1));
        long r11 = SystemClock.elapsedRealtime() - r4;
        if (r1 > 0) goto L26;
    L34:
        m.l("AniManager_ViewAnimation", "opt viewAni not resumeAnimation: %s", new Object[]{r2});
        return;
    L26:
        if (r4 <= 0) goto L34;
        if (r1 <= r11) goto L34;
        if (r14 < 0) goto L33;
        int r15 = r14 - ((int) (r11 / r2.getDuration()));
        if (r15 < 0) goto L33;
        r2.setRepeatCount(r15);
    L33:
        r2.reset();
        r2.start();
        m.l("AniManager_ViewAnimation", "opt viewAni resumeAnimation2: %s", new Object[]{r2});
        return;
    L22:
        r4 = 0;
        goto L23
    L36:
        if (com.yy.base.utils.g.e() == false) goto L46;
        m.l("AniManager_ViewAnimation", "opt viewAni not resumeAnimation2: %s", new Object[]{r2});
        return;
    L46:
        return;
    L42:
        return;
    }

    public static void f() {
        p.v(new a());
    }

    private static boolean g(@NonNull Animation r4) {
        if (r4.getStartTime() != Long.MIN_VALUE) goto L5;
        return true;
    L5:
        return false;
    }

    public static void h() {
    }

    static void i(int r3, com.yy.appbase.unifyconfig.config.opt.ani.a.b r4, int r5, String r6) {
        AniOptConfigItem r0 = com.yy.appbase.unifyconfig.config.opt.ani.a.b("viewAnimation");
        if (r0 == null) goto L14;
        GeneralMonitorConfigData r1 = r0.stat;
        if (r1 != null) goto L7;
        return;
    L7:
        if (r1.isPerfSwitchOn(r5, -1, r6, null) == false) goto L16;
        StatisContent r2 = new StatisContent();
        r2.h("act", "hagoperfmonitor");
        r2.f("perftype", 6);
        r2.f("subtype", 3);
        r2.f("hyat", r5);
        if (p1.G(r4.getTag()) == false) goto L11;
        StringBuilder r7 = new StringBuilder();
        r7.append(r6);
        r7.append("_");
        r7.append(r4.getWindowName());
        r7.append("_");
        r7.append(r4.b());
        r7.append("_");
        String r8 = r4.getTag();
    L12:
        r7.append(r8);
        r2.h("hyid", r7.toString());
        r2.h("hyw", com.yy.base.g.u);
        r2.f("hyfg", r3);
        com.yy.yylite.commonbase.hiido.i.M(r2);
        return;
    L11:
        r7 = new StringBuilder();
        r7.append(r6);
        r7.append("_");
        r7.append(r4.getWindowName());
        r7.append("_");
        r7.append(r4.b());
        r7.append("_");
        r8 = r4.d();
        goto L12
    L16:
        return;
    }
}
