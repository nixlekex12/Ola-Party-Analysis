package com.yy.hiyo.channel.component.topbar;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.config.d9;
import com.yy.base.utils.d1;
import com.yy.base.utils.s1;
import com.yy.hiyo.channel.base.bean.MyChannelControlConfig;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.channel.base.service.j1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PotentialRedDotPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a l = null;
    private boolean h;
    private boolean i;

    @NotNull
    private Handler j;

    @NotNull
    private final j1 k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        l = new a(null);
    }

    public PotentialRedDotPresenter() {
        this.j = new Handler(Looper.getMainLooper(), new b(this));
        this.k = new c(this);
    }

    public static /* synthetic */ void jf(PotentialRedDotPresenter r0, MyChannelControlConfig r1) {
        nf(r0, r1);
    }

    public static /* synthetic */ void kf(PotentialRedDotPresenter r0, List r1) {
        qf(r0, r1);
    }

    public static /* synthetic */ boolean lf(PotentialRedDotPresenter r0, Message r1) {
        return pf(r0, r1);
    }

    private final void mf() {
        ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).SJ(new d(this));
    }

    private static final void nf(PotentialRedDotPresenter r4, MyChannelControlConfig r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r4.isDestroyed() == false) goto L6;
        return;
    L6:
        if (r5.canShowPotential == false) goto L17;
        int r6 = d1.l("key_potential_tab_showed_times", 0);
        d9.a r1 = d9.b;
        if (r6 < r1.b()) goto L12;
        com.yy.base.logger.m.l("PotentialRedDotPresenter", "超过展示次数 showedTime: " + r6 + ", maxTimes: " + r1.b(), new Object[0]);
        return;
    L12:
        if (r1.a() > 0) goto L15;
        com.yy.base.logger.m.l("PotentialRedDotPresenter", "配置关闭", new Object[0]);
        return;
    L15:
        r4.getChannel().T2().o2(r4.k);
        return;
    }

    private static final boolean pf(PotentialRedDotPresenter r1, Message r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "it");
        if (r2.what != 1) goto L7;
        r1.h = true;
        if (r1.getChannel().T2().W8() == false) goto L7;
        r1.rf();
    L7:
        return true;
    }

    private static final void qf(PotentialRedDotPresenter r5, List r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        Iterator r7 = r6.iterator();
    L4:
        if (r7.hasNext() == false) goto L16;
        if (((m1) r7.next()).b != com.yy.appbase.account.b.n()) goto L4;
        if (r5.i == true) goto L4;
        if (r5.h == true) goto L12;
        if (r5.j.hasMessages(1) == true) goto L4;
        r5.j.sendEmptyMessageDelayed(1, s1.d.c(d9.b.a()));
        goto L4
    L12:
        r5.rf();
        goto L4
    }

    private final void rf() {
        if (isDestroyed() == false) goto L5;
        return;
    L5:
        this.i = true;
        ((TopPresenter) getPresenter(TopPresenter.class)).sg(true);
        d1.w("key_potential_tab_showed_times", d1.l("key_potential_tab_showed_times", 0) + 1);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        mf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        this.j.removeCallbacksAndMessages(null);
        getChannel().T2().Q6(this.k);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
