package com.yy.hiyo.plugintools.budredhead;

import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.ToolsID;
import com.yy.hiyo.channel.base.bean.e;
import com.yy.hiyo.channel.base.service.t;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.profile.profilecard.base.ProfileCardPresenter;
import com.yy.hiyo.plugintools.budredhead.ui.BudRedheadOperatePanel;
import com.yy.hiyo.proto.RoomPluginType;
import com.yy.hiyo.user.base.profilecard.OpenProfileFrom;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.money.api.truthordare.PlayGameRsp;
import net.ihago.money.api.truthordare.ReportEndRsp;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class BudRedheadOperatePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> implements com.yy.hiyo.plugintools.budredhead.callback.a {

    @NotNull
    private final j h;

    @NotNull
    private final j i;

    @Nullable
    private BudRedheadOperatePanel j;

    public static final class a implements com.yy.appbase.push.pushhiido.a<PlayGameRsp> {
        final /* synthetic */ BudRedheadOperatePresenter a;

        a(BudRedheadOperatePresenter r1) {
            this.a = r1;
        }

        public void a(@Nullable PlayGameRsp r3) {
            com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
            if (r3 == null) goto L5;
            boolean r4 = true;
        L6:
            r0.Q0(r4, BudRedheadOperatePresenter.jf(this.a).Nh().isCpType());
            return;
        L5:
            r4 = false;
            goto L6
        }

        @Override // com.yy.appbase.push.pushhiido.a
        public /* bridge */ /* synthetic */ void onSuccess(PlayGameRsp r1) {
            a(r1);
        }
    }

    public static final class b implements x {
        final /* synthetic */ BudRedheadOperatePresenter a;

        public static final class a implements com.yy.appbase.push.pushhiido.a<ReportEndRsp> {
            final /* synthetic */ BudRedheadOperatePresenter a;

            a(BudRedheadOperatePresenter r1) {
                this.a = r1;
            }

            public void a(@Nullable ReportEndRsp r3) {
                com.yy.hiyo.channel.cbase.channelhiido.a r0 = com.yy.hiyo.channel.cbase.channelhiido.a.a;
                if (r3 == null) goto L5;
                boolean r4 = true;
            L6:
                r0.P0(r4, BudRedheadOperatePresenter.jf(this.a).Nh().isCpType());
                return;
            L5:
                r4 = false;
                goto L6
            }

            @Override // com.yy.appbase.push.pushhiido.a
            public /* bridge */ /* synthetic */ void onSuccess(ReportEndRsp r1) {
                a(r1);
            }
        }

        b(BudRedheadOperatePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            BudRedheadOperatePresenter.jf(this.a).bi(new a(this.a));
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
        }
    }

    public BudRedheadOperatePresenter() {
        this.h = k.b(new BudRedheadOperatePresenter$service$2(this));
        this.i = k.b(new BudRedheadOperatePresenter$dialogManager$2(this));
    }

    public static final /* synthetic */ com.yy.hiyo.plugintools.budredhead.service.a jf(BudRedheadOperatePresenter r0) {
        return r0.mf();
    }

    private final h kf() {
        return (h) this.i.getValue();
    }

    private final BudRedheadOperatePanel lf() {
        if (this.j != null) goto L5;
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        this.j = new BudRedheadOperatePanel(r1, this);
    L5:
        BudRedheadOperatePanel r0 = this.j;
        Intrinsics.e(r0);
        return r0;
    }

    private final com.yy.hiyo.plugintools.budredhead.service.a mf() {
        return (com.yy.hiyo.plugintools.budredhead.service.a) this.h.getValue();
    }

    private final void nf() {
        e r0 = ((t) ServiceManagerProxy.getService(t.class)).ep(ToolsID.PluginTools.getId(), RoomPluginType.RPT_TRUTHORDARE.getValue());
        e0 r1 = new e0();
        Object[] r2 = new Object[1];
        if (r0 == null) goto L6;
        String r3 = r0.o();
        if (r3 == null) goto L6;
    L7:
        r2[0] = r3;
        String r4 = x0.l(R.string.tips_play_close, r2);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_…ttomItemBean?.text ?: \"\")");
        r1.q(r4);
        String r5 = x0.k(R.string.dialog_ok);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.dialog_ok)");
        r1.s(r5);
        String r6 = x0.k(R.string.dialog_btn_no);
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.dialog_btn_no)");
        r1.o(r6);
        r1.n(new b(this));
        kf().x(r1);
        return;
    L6:
        r3 = "";
        goto L7
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.a
    public void K6() {
        nf();
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.a
    public void d(long r3) {
        if (isDestroyed() == true) goto L6;
        ((ProfileCardPresenter) getPresenter(ProfileCardPresenter.class)).Af(r3, OpenProfileFrom.FROM_OTHER);
        return;
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.a
    public void g() {
        this.j = null;
    }

    public final void pf() {
        lf().setManager(mf().Nh().isManager());
        lf().J3(ef(), mf().Nh());
        com.yy.hiyo.channel.cbase.channelhiido.a.a.R0(mf().Nh().isCpType());
    }

    @Override // com.yy.hiyo.plugintools.budredhead.callback.a
    public void y() {
        mf().Zh(new a(this));
    }
}
