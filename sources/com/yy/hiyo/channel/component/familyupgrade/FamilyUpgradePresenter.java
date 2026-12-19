package com.yy.hiyo.channel.component.familyupgrade;

import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.j;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.plugins.family.base.h;
import com.yy.hiyo.channel.plugins.family.base.n;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyUpgradePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a j = null;

    @Nullable
    private FamilyUpgradePanel h;

    @NotNull
    private final Runnable i;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements y.c {
        final /* synthetic */ FamilyUpgradePresenter a;

        public static final class a implements com.yy.appbase.callback.b<h> {
            final /* synthetic */ FamilyUpgradePresenter a;

            a(FamilyUpgradePresenter r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.callback.b
            public /* bridge */ /* synthetic */ void O1(h r1, Object[] r2) {
                a(r1, r2);
            }

            @Override // com.yy.appbase.callback.b
            public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r3, "ext");
            }

            public void a(@NotNull h r2, @NotNull Object... r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
                Intrinsics.checkNotNullParameter(r3, "ext");
                FamilyUpgradePresenter.kf(this.a, r2);
            }
        }

        b(FamilyUpgradePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r3, @Nullable ChannelDetailInfo r4) {
            boolean r5 = true;
            if (r4 == null) goto L9;
            ChannelInfo r6 = r4.baseInfo;
            if (r6 == null) goto L9;
            if (r6.isFamily() != true) goto L9;
        L10:
            if (r5 == false) goto L19;
            ChannelDetailInfo r7 = this.a.getChannel().x().a1();
            if (r7 == null) goto L20;
            ChannelInfo r8 = r7.baseInfo;
            if (r8 == null) goto L21;
            String r9 = r8.pid;
            if (r9 == null) goto L22;
            FamilyUpgradePresenter r10 = this.a;
            ((n) ServiceManagerProxy.getService(n.class)).pH(r9, new a(r10));
            return;
        L22:
            return;
        L21:
            return;
        L20:
            return;
        L19:
            return;
        L9:
            r5 = false;
            goto L10
        }
    }

    static {
        j = new a(null);
    }

    public FamilyUpgradePresenter() {
        this.i = new c(this);
    }

    public static /* synthetic */ void jf(FamilyUpgradePresenter r0) {
        mf(r0);
    }

    public static final /* synthetic */ void kf(FamilyUpgradePresenter r0, h r1) {
        r0.lf(r1);
    }

    private final void lf(h r4) {
        m.l("FamilyUpgradePresenter", "showUpgradePanel " + r4, new Object[0]);
        if (this.h != null) goto L5;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.h = new FamilyUpgradePanel(r1);
    L5:
        FamilyUpgradePanel r0 = this.h;
        if (r0 == null) goto L9;
        r0.z(r4, ef());
        return;
    }

    private static final void mf(FamilyUpgradePresenter r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        l r0 = (l) ServiceManagerProxy.getService(l.class);
        ChannelDetailInfo r1 = r2.getChannel().x().a1();
        if (r1 == null) goto L7;
        ChannelInfo r3 = r1.baseInfo;
        if (r3 == null) goto L7;
        String r4 = r3.pid;
    L8:
        j r5 = r0.tm(r4);
        if (r5 == null) goto L14;
        y r6 = r5.x();
        if (r6 == null) goto L15;
        r6.zb(new b(r2));
        return;
    L15:
        return;
    L14:
        return;
    L7:
        r4 = null;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c> r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.mo751if(r3);
        u.V(5000, this.i);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        FamilyUpgradePanel r0 = this.h;
        if (r0 == null) goto L5;
        r0.t(ef());
    L5:
        u.Z(this.i);
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }
}
