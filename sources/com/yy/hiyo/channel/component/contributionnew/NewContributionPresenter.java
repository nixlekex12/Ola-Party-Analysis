package com.yy.hiyo.channel.component.contributionnew;

import android.util.AttributeSet;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.yy.base.logger.m;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.context.e;
import com.yy.hiyo.proto.callback.f;
import com.yy.hiyo.proto.r;
import com.yy.weight.YYPlaceHolderView;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import net.ihago.money.api.partylive.EntranceInfo;
import net.ihago.money.api.partylive.GetEntranceInfoReq;
import net.ihago.money.api.partylive.NotifyUri;
import net.ihago.money.api.partylive.PartyLiveNotify;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public class NewContributionPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements e {

    @NotNull
    private static final a k = null;

    @Nullable
    private com.yy.hiyo.channel.component.contributionnew.a h;

    @NotNull
    private final j i;

    @NotNull
    private b j;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements f<PartyLiveNotify> {
        final /* synthetic */ NewContributionPresenter a;

        b(NewContributionPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull PartyLiveNotify r4) {
            Intrinsics.checkNotNullParameter(r4, "notify");
            m.l("NewContributionPresenter", "onNotify uri " + r4.uri, new Object[0]);
            Integer r0 = r4.uri;
            int r1 = NotifyUri.kUriEntranceInfoChange.getValue();
            if (r0 != null) goto L6;
            return;
        L6:
            if (r0.intValue() != r1) goto L9;
            NewContributionPresenter r2 = this.a;
            EntranceInfo r5 = r4.entrance_info;
            Intrinsics.checkNotNullExpressionValue(r5, "notify.entrance_info");
            r2.nf(r5);
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.partylive";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((PartyLiveNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    static {
        k = new a(null);
    }

    public NewContributionPresenter() {
        this.i = k.b(NewContributionPresenter$rpcService$2.INSTANCE);
        this.j = new b(this);
    }

    private final net.ihago.money.api.partylive.a lf() {
        return (net.ihago.money.api.partylive.a) this.i.getValue();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        r.o().B(this.j);
        jf(getChannel().R2().yf().isVideoMode());
        return;
    }

    public final void jf(boolean r4) {
        lf().a(new GetEntranceInfoReq(Integer.valueOf(B()), Boolean.valueOf(r4))).d(e()).a().a(new NewContributionPresenter$changeRadioVideoUI$1(this));
    }

    @Nullable
    protected final com.yy.hiyo.channel.component.contributionnew.a kf() {
        return this.h;
    }

    protected final void mf(@Nullable com.yy.hiyo.channel.component.contributionnew.a r1) {
        this.h = r1;
    }

    protected void nf(@NotNull EntranceInfo r2) {
        Intrinsics.checkNotNullParameter(r2, "info");
        com.yy.hiyo.channel.component.contributionnew.a r0 = this.h;
        if (r0 == null) goto L6;
        r0.setData(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        r.o().S(this.j);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yy.hiyo.channel.cbase.context.e
    public void ta(@NotNull View r6) {
        Intrinsics.checkNotNullParameter(r6, "container");
        if ((r6 instanceof YYPlaceHolderView) == false) goto L11;
        YYPlaceHolderView r7 = (YYPlaceHolderView) r6;
        if (r7.f() == true) goto L11;
        int r1 = 2;
        AttributeSet r3 = null;
        Object[] r4 = 0;
        Object[] r5 = 0;
        Object[] r8 = 0;
        if (getChannel().x().z0() == false) goto L9;
        FragmentActivity r9 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "mvpContext.context");
        com.yy.hiyo.channel.component.contributionnew.a r0 = new NewContributionView2(r9, r3, r1, r8 == true ? 1 : 0);
    L10:
        this.h = r0;
        Intrinsics.e(r0);
        r7.c(r0.getView());
        goto L11
    L9:
        FragmentActivity r10 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "mvpContext.context");
        r0 = new NewContributionView(r10, r5 == true ? 1 : 0, r1, r4 == true ? 1 : 0);
    L11:
        jf(getChannel().R2().yf().isVideoMode());
    }
}
