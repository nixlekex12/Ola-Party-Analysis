package com.yy.hiyo.component.publicscreen.publicscreen;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.mc;
import com.yy.base.logger.m;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.dialog.frame.h;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.y;
import com.yy.hiyo.channel.cbase.c;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.msg.PureTextMsg;
import com.yy.hiyo.component.publicscreen.PublicScreenPresenter;
import com.yy.hiyo.component.publicscreen.publicscreen.widget.g;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class PublicScreenTranslatePresenter extends BaseChannelPresenter<c, com.yy.hiyo.channel.cbase.context.c<c>> {

    @NotNull
    public static final a m = null;

    @NotNull
    private final j h;
    private boolean i;
    private long j;
    private int k;
    private boolean l;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements y.c {
        final /* synthetic */ Function1<Boolean, Unit> a;

        public static final class a implements t {
            final /* synthetic */ Function1<Boolean, Unit> a;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function1<? super Boolean, Unit> r1) {
                this.a = r1;
            }

            @Override // com.yy.appbase.service.callback.t
            public void a(@Nullable String r1, long r2) {
            }

            @Override // com.yy.appbase.service.callback.t
            public void b(@NotNull List<? extends UserInfoKS> r4) {
                Intrinsics.checkNotNullParameter(r4, "userInfo");
                if (r4.size() <= 1) goto L6;
                this.a.invoke(Boolean.valueOf(!p1.k(r4.get(0).country, r4.get(1).country)));
                return;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(Function1<? super Boolean, Unit> r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
        }

        @Override // com.yy.hiyo.channel.base.service.y.c
        public void b(@Nullable String r5, @Nullable ChannelDetailInfo r6) {
            if (r6 == null) goto L6;
            ChannelInfo r7 = r6.baseInfo;
            if (r7 == null) goto L6;
            Long r8 = Long.valueOf(r7.ownerUid);
        L7:
            if (r8 != null) goto L9;
            return;
        L9:
            if (r8.longValue() == 0) goto L13;
            ((g0) ServiceManagerProxy.getService(g0.class)).O6(r.g(new Long[]{r8, Long.valueOf(com.yy.appbase.account.b.n())}), new a(this.a));
            return;
        L13:
            return;
        L6:
            r8 = null;
            goto L7
        }
    }

    static {
        m = new a(null);
    }

    public PublicScreenTranslatePresenter() {
        this.h = k.b(new PublicScreenTranslatePresenter$dialogLinkManager$2(this));
    }

    private final h getDialogLinkManager() {
        return (h) this.h.getValue();
    }

    public static final /* synthetic */ void jf(PublicScreenTranslatePresenter r0) {
        r0.lf();
    }

    public static final /* synthetic */ long kf(PublicScreenTranslatePresenter r2) {
        return r2.j;
    }

    private final void lf() {
        PublicScreenPresenter r0 = (PublicScreenPresenter) getPresenter(PublicScreenPresenter.class);
        if (r0 != null) goto L5;
        return;
    L5:
        if (this.l == true) goto L9;
        String r1 = x0.k(R.string.tips_translate_guide);
        int r2 = x0.b(R.color.color_fed77a);
        SpannableString r3 = new SpannableString(r1);
        r3.setSpan(new ForegroundColorSpan(r2), 0, r1.length(), 17);
        PureTextMsg r4 = com.yy.hiyo.component.publicscreen.j.F(getChannel().e(), r3, 0, 0);
        r4.setMsgState(1);
        Intrinsics.checkNotNullExpressionValue(r4, "sysTextMsg");
        r0.b8(r4);
        sf();
        return;
    }

    private final void mf(Function1<? super Boolean, Unit> r7) {
        if (this.i == true) goto L5;
        return;
    L5:
        if (this.j > 0) goto L7;
        return;
    L7:
        if (this.k > 0) goto L10;
        return;
    L10:
        if (B() != 1) goto L13;
        return;
    L13:
        if (d1.g("key_translate_used", false) == false) goto L16;
        return;
    L16:
        if (s1.r(d1.m("key_last_translate_guide_showed_time"), System.currentTimeMillis()) == true) goto L19;
        d1.w("key_translate_guide_showed_times", 0);
    L19:
        if (d1.l("key_translate_guide_showed_times", 0) < this.k) goto L21;
        return;
    L21:
        getChannel().x().zb(new b(r7));
    }

    private final void nf() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.PUBLICSCREEN_TRANSLATE_GUIDE_CONFIG);
        if ((r0 instanceof mc) == false) goto L5;
        mc r1 = (mc) r0;
    L6:
        if (r1 == null) goto L11;
        mc.a r2 = r1.a();
        if (r2 == null) goto L12;
        this.i = r2.c();
        this.j = s1.d.c(r2.a());
        this.k = r2.b();
        m.l("PublicScreenTranslatePresenter_TAG", "parseConfig switch:%s delayTime:%s, limitPerDay:%s", new Object[]{Boolean.valueOf(this.i), Long.valueOf(r2.a()), Integer.valueOf(this.k)});
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r1 = null;
        goto L6
    }

    private final void pf() {
        mf(new PublicScreenTranslatePresenter$postGuideMsg$1(this));
    }

    private final void qf(PureTextMsg r4, boolean r5) {
        getDialogLinkManager().x(new g((com.yy.hiyo.channel.cbase.context.c) getMvpContext(), r4, r5));
        tf();
        com.yy.hiyo.component.publicscreen.publicscreen.b.a.h();
    }

    private final void sf() {
        this.l = true;
        d1.w("key_translate_guide_showed_times", d1.l("key_translate_guide_showed_times", 0) + 1);
        d1.x("key_last_translate_guide_showed_time", System.currentTimeMillis());
    }

    private final void tf() {
        if (d1.g("key_translate_used", false) == true) goto L6;
        d1.u("key_translate_used", true);
        return;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        pf();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter
    /* JADX INFO: renamed from: if */
    public void mo751if(@NotNull com.yy.hiyo.channel.cbase.context.c<c> r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.mo751if(r2);
        nf();
        this.l = false;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        getDialogLinkManager().a();
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        mo751if((com.yy.hiyo.channel.cbase.context.c) r1);
    }

    public void rf(@NotNull PureTextMsg r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        qf(r2, r3);
    }
}
