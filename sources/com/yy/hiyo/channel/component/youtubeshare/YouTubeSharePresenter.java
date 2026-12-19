package com.yy.hiyo.channel.component.youtubeshare;

import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.yd;
import com.yy.base.logger.m;
import com.yy.base.utils.x0;
import com.yy.framework.core.t;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.channel.base.bean.ShareLinkBean;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.e0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class YouTubeSharePresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements ShareLinkInputDialog.a {

    @NotNull
    public static final a k = null;

    @NotNull
    private final com.yy.hiyo.channel.component.youtubeshare.model.a h;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h i;

    @NotNull
    private final t j;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        k = new a(null);
    }

    public YouTubeSharePresenter() {
        this.h = new com.yy.hiyo.channel.component.youtubeshare.model.a();
        this.j = new h(this);
    }

    public static /* synthetic */ void jf(YouTubeSharePresenter r0, y r1) {
        lf(r0, r1);
    }

    public static final /* synthetic */ void kf(YouTubeSharePresenter r0, ShareLinkBean r1) {
        r0.mf(r1);
    }

    private static final void lf(final YouTubeSharePresenter r2, y r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3.a != com.yy.appbase.notify.a.J0) goto L13;
        Object r4 = r3.b;
        if ((r4 instanceof String) == false) goto L14;
        Intrinsics.f(r4, "null cannot be cast to non-null type kotlin.String");
        final String r5 = (String) r4;
        if (r5.length() <= 0) goto L9;
        boolean r0 = true;
    L10:
        if (r0 == false) goto L15;
        r2.j7(r5, new YouTubeSharePresenter$iNotify$1$1(r2, r5));
        return;
    L15:
        return;
    L9:
        r0 = false;
        goto L10
    L14:
        return;
    }

    private final void mf(ShareLinkBean r4) {
        m.l("YouTubeSharePresenter", "sendShareLinkMsg obj : " + r4, new Object[0]);
        com.yy.hiyo.channel.cbase.publicscreen.callback.g r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
        String r1 = e();
        e0 r2 = getChannel();
        if (r2 == null) goto L7;
        d1 r3 = r2.t3();
        if (r3 == null) goto L7;
        int r5 = r3.d4();
    L8:
        BaseImMsg r6 = r0.z(r1, r5, r4);
        j r7 = ((IPublicScreenModulePresenter) getPresenter(IPublicScreenModulePresenter.class)).pf();
        if (r7 == null) goto L12;
        r7.w6(r6);
        return;
    L12:
        return;
    L7:
        r5 = 1;
        goto L8
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        this.i = new com.yy.framework.core.ui.dialog.frame.h(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext());
        z.i().p(com.yy.appbase.notify.a.J0, this.j);
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.ShareLinkInputDialog.a
    public void Y6() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.YOUTUBE_SHARE);
        if ((r0 instanceof yd) == false) goto L17;
        yd.a r1 = ((yd) r0).a();
        if (r1 == null) goto L7;
        String r2 = r1.a();
    L8:
        m.l("YouTubeSharePresenter", "gotoSearch openLink: " + r2, new Object[0]);
        if (r2 != null) goto L11;
    L14:
        boolean r3 = true;
    L15:
        if (r3 == true) goto L17;
    L18:
        v.r().d(com.yy.appbase.a.d.r0, getChannel().t3().d4(), 0, r2);
        return;
    L11:
        if (r2.length() == 0) goto L14;
        r3 = false;
        goto L15
    L7:
        r2 = null;
    L17:
        r2 = "https://www.youtube.com/";
        goto L18
    }

    @Override // com.yy.hiyo.channel.component.youtubeshare.ShareLinkInputDialog.a
    public void j7(@NotNull String r7, @NotNull final Function2<? super ShareLinkBean, ? super String, Unit> r8) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r8, "block");
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.YOUTUBE_SHARE);
        boolean r3 = false;
        if ((r0 instanceof yd) == false) goto L22;
        yd.a r1 = ((yd) r0).a();
        if (r1 == null) goto L7;
        List<String> r2 = r1.c();
    L9:
        if (r2 != null) goto L11;
    L14:
        boolean r4 = true;
    L15:
        if (r4 == true) goto L22;
        Iterator<T> r5 = r2.iterator();
    L18:
        if (r5.hasNext() == false) goto L22;
        if (kotlin.text.h.P(r7, (String) r5.next(), false, 2, null) == false) goto L18;
        this.h.a(r7, new YouTubeSharePresenter$doShare$1$1$1(this, r8));
        r3 = true;
        goto L22
    L11:
        if (r2.isEmpty() == true) goto L14;
        r4 = false;
        goto L15
    L7:
        r2 = null;
    L22:
        if (r3 == true) goto L28;
        String r9 = x0.k(R.string.tips_parse_share_link_fail);
        Intrinsics.checkNotNullExpressionValue(r9, "getString(R.string.tips_parse_share_link_fail)");
        r8.invoke(null, r9);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void la(@Nullable com.yy.hiyo.channel.cbase.c r3) {
        super.la(r3);
        z.i().t(com.yy.appbase.notify.a.J0, this.j);
    }

    public final void nf() {
        FragmentActivity r1 = ((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "mvpContext.context");
        ShareLinkInputDialog r0 = new ShareLinkInputDialog(r1, getChannel().t3().d4(), this);
        com.yy.framework.core.ui.dialog.frame.h r2 = this.i;
        if (r2 == null) goto L6;
        r2.x(r0);
        return;
    }
}
