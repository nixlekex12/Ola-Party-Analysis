package com.yy.hiyo.channel.plugins.radio.video.top;

import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.degrade.DiscardResult;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.h0;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.component.topbar.TopPresenter;
import com.yy.hiyo.channel.plugins.radio.RadioNewPresenter;
import com.yy.hiyo.channel.plugins.radio.video.top.gift.VideoGiftContributionView;
import com.yy.hiyo.mvp.base.BasePresenter;
import com.yy.hiyo.proto.callback.k;
import com.yy.hiyo.proto.r;
import com.yy.pushsvc.BuildConfig;
import com.yy.webservice.WebEnvSettings;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.anchorlevel.AnchorNotify;
import net.ihago.money.api.anchorlevel.ECharmViewerUpdateType;
import net.ihago.money.api.anchorlevel.EGuidanceType;
import net.ihago.money.api.anchorlevel.EShowAnchorRankType;
import net.ihago.money.api.anchorlevel.GetShowAnchorHistoryCharmReq;
import net.ihago.money.api.anchorlevel.GetShowAnchorHistoryCharmRes;
import net.ihago.money.api.anchorlevel.GuidanceInfo;
import net.ihago.money.api.anchorlevel.Uri;
import net.ihago.money.api.anchorlevel.ViewerInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class VideoGiftContributionPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> implements com.yy.hiyo.channel.plugins.radio.video.top.gift.a {

    @NotNull
    private static final a y = null;

    @Nullable
    private VideoGiftContributionView h;

    @Nullable
    private String i;

    @Nullable
    private String j;

    @Nullable
    private String k;

    @Nullable
    private b l;
    private long m;
    private int n;

    @Nullable
    private String o;
    private boolean p;

    @Nullable
    private GuidanceInfo q;

    @Nullable
    private GuidanceInfo r;

    @Nullable
    private Runnable s;

    @Nullable
    private Runnable t;

    @Nullable
    private Runnable u;

    @Nullable
    private Runnable v;

    @NotNull
    private final e w;

    @NotNull
    private final kotlin.j x;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    private final class b implements com.yy.hiyo.proto.callback.f<AnchorNotify> {
        final /* synthetic */ VideoGiftContributionPresenter a;

        public b(VideoGiftContributionPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ long Yz() {
            return com.yy.hiyo.proto.notify.a.c(this);
        }

        public void a(@NotNull AnchorNotify r7) {
            Intrinsics.checkNotNullParameter(r7, "notify");
            if (this.a.isDestroyed() == false) goto L5;
            return;
        L5:
            Uri r0 = r7.uri;
            if (r0 != Uri.UriAnchorCharmNotify) goto L39;
            Integer r1 = r7.charm_notify.viewer_update_type;
            int r2 = ECharmViewerUpdateType.UPDATE_NOTHING.getValue();
            if (r1 != null) goto L11;
        L15:
            int r3 = ECharmViewerUpdateType.UPDATE_REGET.getValue();
            if (r1 != null) goto L19;
        L21:
            int r4 = ECharmViewerUpdateType.UPDATE_OVERRIDE.getValue();
            if (r1 != null) goto L25;
        L27:
            int r5 = ECharmViewerUpdateType.UPDATE_INCR.getValue();
            if (r1 != null) goto L31;
            return;
        L31:
            if (r1.intValue() != r5) goto L48;
            List<ViewerInfo> r6 = r7.charm_notify.add_infos;
            Intrinsics.checkNotNullExpressionValue(r6, "notify.charm_notify.add_infos");
            if ((!r6.isEmpty()) == false) goto L35;
            VideoGiftContributionPresenter r8 = this.a;
            int r9 = VideoGiftContributionPresenter.uf(r8);
            List<ViewerInfo> r10 = r7.charm_notify.add_infos;
            Intrinsics.checkNotNullExpressionValue(r10, "notify.charm_notify.add_infos");
            r8.Ff(r9, r10);
        L35:
            List<ViewerInfo> r11 = r7.charm_notify.del_infos;
            Intrinsics.checkNotNullExpressionValue(r11, "notify.charm_notify.del_infos");
            if ((!r11.isEmpty()) == false) goto L49;
            VideoGiftContributionPresenter r12 = this.a;
            List<ViewerInfo> r13 = r7.charm_notify.del_infos;
            Intrinsics.checkNotNullExpressionValue(r13, "notify.charm_notify.del_infos");
            r12.Tf(r13);
            return;
        L49:
            return;
        L48:
            return;
        L25:
            if (r1.intValue() != r4) goto L27;
            VideoGiftContributionPresenter r14 = this.a;
            int r15 = VideoGiftContributionPresenter.uf(r14);
            List<ViewerInfo> r16 = r7.charm_notify.top_infos;
            Intrinsics.checkNotNullExpressionValue(r16, "notify.charm_notify.top_infos");
            r14.Wf(r15, r16, true);
            VideoGiftContributionPresenter r17 = this.a;
            Long r18 = r7.charm_notify.charm;
            Intrinsics.checkNotNullExpressionValue(r18, "notify.charm_notify.charm");
            VideoGiftContributionPresenter.Ef(r17, r18.longValue());
            return;
        L19:
            if (r1.intValue() != r3) goto L21;
            com.yy.hiyo.channel.plugins.radio.video.top.gift.a.C1653a.a(this.a, false, 1, null);
            return;
        L11:
            if (r1.intValue() != r2) goto L15;
            VideoGiftContributionPresenter r19 = this.a;
            Long r20 = r7.charm_notify.charm;
            Intrinsics.checkNotNullExpressionValue(r20, "notify.charm_notify.charm");
            VideoGiftContributionPresenter.Ef(r19, r20.longValue());
            List<ViewerInfo> r21 = r7.charm_notify.add_infos;
            Intrinsics.checkNotNullExpressionValue(r21, "notify.charm_notify.add_infos");
            if ((!r21.isEmpty()) == false) goto L44;
            VideoGiftContributionPresenter r22 = this.a;
            int r23 = VideoGiftContributionPresenter.uf(r22);
            List<ViewerInfo> r24 = r7.charm_notify.add_infos;
            Intrinsics.checkNotNullExpressionValue(r24, "notify.charm_notify.add_infos");
            r22.Ff(r23, r24);
            return;
        L44:
            return;
        L39:
            if (r0 != Uri.UriAnchorGuidanceNotify) goto L51;
            GuidanceInfo r25 = r7.guidance_info;
            if (r25 == null) goto L52;
            VideoGiftContributionPresenter.nf(this.a, r25);
            return;
        L52:
            return;
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean g0() {
            return com.yy.hiyo.proto.callback.e.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        @NotNull
        public String h1() {
            return "net.ihago.money.api.anchorlevel";
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ boolean od() {
            return com.yy.hiyo.proto.notify.a.a(this);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* bridge */ /* synthetic */ void u(Object r1) {
            a((AnchorNotify) r1);
        }

        @Override // com.yy.hiyo.proto.notify.b
        public /* synthetic */ Class zJ() {
            return com.yy.hiyo.proto.notify.a.b(this);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ GuidanceInfo a;
        final /* synthetic */ VideoGiftContributionPresenter b;

        public c(GuidanceInfo r1, VideoGiftContributionPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Integer r0 = this.a.guidance_type;
            int r1 = EGuidanceType.GUIDANCE_NORMAL_RANK.getValue();
            if (r0 != null) goto L6;
        L24:
            int r2 = EGuidanceType.GUIDANCE_NORMAL_DIFF.getValue();
            if (r0 != null) goto L28;
        L34:
            int r3 = EGuidanceType.GUIDANCE_SPRINT.getValue();
            if (r0 != null) goto L38;
            return;
        L38:
            if (r0.intValue() != r3) goto L79;
            long r4 = com.yy.hiyo.channel.cbase.utils.a.b() / ((long) 1000);
            Integer r5 = this.a.rank_type;
            int r6 = EShowAnchorRankType.CHARMRANK_CHARMDAILY.getValue();
            if (r5 != null) goto L43;
        L57:
            int r7 = EShowAnchorRankType.CHARMRANK_CHARMWEEKLY.getValue();
            if (r5 != null) goto L61;
        L74:
            Integer r8 = this.a.rank;
            Intrinsics.checkNotNullExpressionValue(r8, "info.rank");
            if (r8.intValue() > 0) goto L76;
        L33:
            VideoGiftContributionPresenter.pf(this.b);
            return;
        L76:
            VideoGiftContributionPresenter.Bf(this.b, this.a);
            VideoGiftContributionPresenter.qf(this.b);
            return;
        L61:
            if (r5.intValue() != r7) goto L74;
            Long r9 = this.a.param;
            Intrinsics.checkNotNullExpressionValue(r9, "info.param");
            if (r9.longValue() <= 0) goto L74;
            Long r10 = this.a.param;
            Intrinsics.checkNotNullExpressionValue(r10, "info.param");
            if (r10.longValue() <= r4) goto L74;
            long r11 = this.a.param.longValue() - r4;
            if (r11 <= 0) goto L74;
            VideoGiftContributionView r12 = VideoGiftContributionPresenter.vf(this.b);
            if (r12 == null) goto L72;
            String r13 = x0.l(R.string.radio_gift_guidance_info_week_surplus_time, new Object[]{VideoGiftContributionPresenter.xf(this.b, r11)});
            Intrinsics.checkNotNullExpressionValue(r13, "getString(R.string.radio…      getTime(delayTime))");
            r12.D(R.drawable.bg_99f53a52_20dp, r13);
        L72:
            if (TextUtils.isEmpty(VideoGiftContributionPresenter.sf(this.b)) == true) goto L74;
            VideoGiftContributionPresenter r14 = this.b;
            StringBuilder r15 = new StringBuilder();
            r15.append(VideoGiftContributionPresenter.sf(this.b));
            String r16 = "&period=week";
        L56:
            r15.append(r16);
            VideoGiftContributionPresenter.Cf(r14, r15.toString());
            goto L74
        L43:
            if (r5.intValue() != r6) goto L57;
            Long r17 = this.a.param;
            Intrinsics.checkNotNullExpressionValue(r17, "info.param");
            if (r17.longValue() <= 0) goto L74;
            Long r18 = this.a.param;
            Intrinsics.checkNotNullExpressionValue(r18, "info.param");
            if (r18.longValue() <= r4) goto L74;
            long r19 = this.a.param.longValue() - r4;
            if (r19 <= 0) goto L74;
            VideoGiftContributionView r20 = VideoGiftContributionPresenter.vf(this.b);
            if (r20 == null) goto L54;
            String r21 = x0.l(R.string.radio_gift_guidance_info_today_surplus_time, new Object[]{VideoGiftContributionPresenter.xf(this.b, r19)});
            Intrinsics.checkNotNullExpressionValue(r21, "getString(R.string.radio…      getTime(delayTime))");
            r20.D(R.drawable.bg_99f53a52_20dp, r21);
        L54:
            if (TextUtils.isEmpty(VideoGiftContributionPresenter.sf(this.b)) == true) goto L74;
            r14 = this.b;
            r15 = new StringBuilder();
            r15.append(VideoGiftContributionPresenter.sf(this.b));
            r16 = "&period=day";
            goto L56
        L79:
            return;
        L28:
            if (r0.intValue() != r2) goto L34;
            VideoGiftContributionView r22 = VideoGiftContributionPresenter.vf(this.b);
            if (r22 == null) goto L33;
            String r23 = x0.l(R.string.radio_gift_guidance_info_surplus_value, new Object[]{this.a.param});
            Intrinsics.checkNotNullExpressionValue(r23, "getString(R.string.radio…              info.param)");
        L32:
            r22.D(R.drawable.bg_99f5a623_20dp, r23);
            goto L33
        L6:
            if (r0.intValue() != r1) goto L24;
            Integer r24 = this.a.rank_type;
            int r25 = EShowAnchorRankType.CHARMRANK_CHARMDAILY.getValue();
            if (r24 != null) goto L11;
        L16:
            int r26 = EShowAnchorRankType.CHARMRANK_CHARMWEEKLY.getValue();
            if (r24 == null) goto L33;
            if (r24.intValue() != r26) goto L33;
            r22 = VideoGiftContributionPresenter.vf(this.b);
            if (r22 == null) goto L33;
            r23 = x0.l(R.string.radio_gift_guidance_info_week_ranking, new Object[]{this.a.rank});
        L15:
            Intrinsics.checkNotNullExpressionValue(r23, "getString(R.string.radio…               info.rank)");
            goto L32
        L11:
            if (r24.intValue() != r25) goto L16;
            r22 = VideoGiftContributionPresenter.vf(this.b);
            if (r22 == null) goto L33;
            r23 = x0.l(R.string.radio_gift_guidance_info_today_ranking, new Object[]{this.a.rank});
            goto L15
        }
    }

    public static final class d extends k<GetShowAnchorHistoryCharmRes> {
        final /* synthetic */ VideoGiftContributionPresenter g;

        d(VideoGiftContributionPresenter r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(VideoGiftContributionPresenter r0) {
            z(r0);
        }

        private static final void z(VideoGiftContributionPresenter r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            VideoGiftContributionPresenter.yf(r1, null);
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetShowAnchorHistoryCharmRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r3, int r4) {
            super.u(r3, r4);
            m.d("VideoGiftContributionPresenter", "GetShowAnchorHistoryCharmReq code:" + r4 + ", reason:" + r3 + ", channelID:" + VideoGiftContributionPresenter.rf(this.g), new Object[0]);
            VideoGiftContributionPresenter.yf(this.g, null);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((GetShowAnchorHistoryCharmRes) r1, r2, r4);
        }

        public void y(@NotNull GetShowAnchorHistoryCharmRes r3, long r4, @Nullable String r6) {
            Intrinsics.checkNotNullParameter(r3, "res");
            super.w(r3, r4, r6);
            if (r.u(r4) == true) goto L5;
        L13:
            m.d("VideoGiftContributionPresenter", "GetShowAnchorHistoryCharmReq code:" + r4 + ", msg:" + r6 + ", view isDestroyed: " + this.g.isDestroyed() + ", channelID:" + this.g.getChannel().e(), new Object[0]);
            VideoGiftContributionPresenter.yf(this.g, null);
            return;
        L5:
            if (this.g.isDestroyed() == true) goto L13;
            VideoGiftContributionPresenter r5 = this.g;
            Long r7 = r3.charm;
            Intrinsics.checkNotNullExpressionValue(r7, "res.charm");
            VideoGiftContributionPresenter.Ef(r5, r7.longValue());
            VideoGiftContributionPresenter.Af(this.g, r3.jump_url);
            VideoGiftContributionPresenter.zf(this.g, r3.guidance_jump_url);
            VideoGiftContributionPresenter r8 = this.g;
            VideoGiftContributionPresenter.Cf(r8, VideoGiftContributionPresenter.tf(r8));
            VideoGiftContributionPresenter r9 = this.g;
            Integer r10 = r3.top;
            Intrinsics.checkNotNullExpressionValue(r10, "res.top");
            VideoGiftContributionPresenter.Df(r9, r10.intValue());
            if (VideoGiftContributionPresenter.uf(this.g) >= 3) goto L9;
            VideoGiftContributionPresenter.Df(this.g, 3);
        L9:
            VideoGiftContributionPresenter r11 = this.g;
            Integer r12 = r3.top;
            Intrinsics.checkNotNullExpressionValue(r12, "res.top");
            int r13 = r12.intValue();
            List<ViewerInfo> r14 = r3.top_infos;
            Intrinsics.checkNotNullExpressionValue(r14, "res.top_infos");
            r11.Wf(r13, r14, false);
            GuidanceInfo r15 = r3.guidance_info;
            if (r15 == null) goto L12;
            VideoGiftContributionPresenter.nf(this.g, r15);
        L12:
            final VideoGiftContributionPresenter r16 = this.g;
            u.X(new j(r16), 3000);
        }
    }

    public static final class e implements com.yy.appbase.degrade.c<Long> {
        final /* synthetic */ VideoGiftContributionPresenter a;

        e(VideoGiftContributionPresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.degrade.c
        public void a() {
            com.yy.appbase.degrade.c.a.d(this);
        }

        @Override // com.yy.appbase.degrade.c
        public void b() {
            com.yy.appbase.degrade.c.a.e(this);
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ DiscardResult c(Long r7, float r8, int r9, int r10) {
            return j(r7.longValue(), r8, r9, r10);
        }

        @Override // com.yy.appbase.degrade.c
        @Nullable
        public List<Long> d(@NotNull List<? extends Long> r1, float r2, int r3, int r4) {
            return com.yy.appbase.degrade.c.a.b(this, r1, r2, r3, r4);
        }

        @Override // com.yy.appbase.degrade.c
        public boolean e() {
            return true;
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ boolean f(Long r3) {
            return h(r3.longValue());
        }

        @Override // com.yy.appbase.degrade.c
        public /* bridge */ /* synthetic */ void g(Long r3) {
            i(r3.longValue());
        }

        public boolean h(long r1) {
            return false;
        }

        public void i(long r2) {
            VideoGiftContributionView r0 = VideoGiftContributionPresenter.vf(this.a);
            if (r0 == null) goto L6;
            r0.setCharmCount(r2);
            return;
        }

        @NotNull
        public DiscardResult j(long r1, float r3, int r4, int r5) {
            return com.yy.appbase.degrade.c.a.c(this, Long.valueOf(r1), r3, r4, r5);
        }
    }

    static {
        y = new a(null);
    }

    public VideoGiftContributionPresenter() {
        this.n = 3;
        this.s = new f(this);
        this.t = new g(this);
        this.u = new h(this);
        this.v = new i(this);
        this.w = new e(this);
        this.x = kotlin.k.b(new VideoGiftContributionPresenter$sceneOptLimiter$2(this));
    }

    public static final /* synthetic */ void Af(VideoGiftContributionPresenter r0, String r1) {
        r0.i = r1;
    }

    public static final /* synthetic */ void Bf(VideoGiftContributionPresenter r0, GuidanceInfo r1) {
        r0.r = r1;
    }

    public static final /* synthetic */ void Cf(VideoGiftContributionPresenter r0, String r1) {
        r0.k = r1;
    }

    public static final /* synthetic */ void Df(VideoGiftContributionPresenter r0, int r1) {
        r0.n = r1;
    }

    public static final /* synthetic */ void Ef(VideoGiftContributionPresenter r0, long r1) {
        r0.Vf(r1);
    }

    private final void Gf(GuidanceInfo r2) {
        this.q = r2;
        if (this.p == true) goto L6;
        this.p = true;
        If(false);
        If(true);
        return;
    }

    private final void Hf(GuidanceInfo r4) {
        u.X(new c(r4, this), 0);
    }

    private final void If(boolean r3) {
        if (r3 == false) goto L6;
        Runnable r4 = this.t;
        if (r4 == null) goto L11;
        long r0 = 60000;
    L9:
        u.r(r4, r0);
        return;
    L11:
        return;
    L6:
        r4 = this.s;
        if (r4 == null) goto L12;
        r0 = 300000;
        goto L9
    }

    private final void Jf() {
        Runnable r0 = this.u;
        if (r0 == null) goto L6;
        u.X(r0, 10000);
        return;
    }

    private final void Kf() {
        Runnable r0 = this.v;
        if (r0 == null) goto L6;
        u.X(r0, 10000);
        return;
    }

    private final com.yy.appbase.degrade.b<Long> Lf() {
        return (com.yy.appbase.degrade.b) this.x.getValue();
    }

    private final String Mf(long r8) {
        long r0 = BuildConfig.VERSION_CODE;
        long r2 = r8 / r0;
        long r9 = r8 - (r0 * r2);
        long r1 = 60;
        long r4 = r9 / r1;
        long r10 = r9 - (r1 * r4);
        if (r2 <= 0) goto L7;
        return r2 + x0.k(R.string.common_abbreviation_hour);
    L7:
        if (r4 <= 0) goto L11;
        return r4 + x0.k(R.string.common_abbreviation_minute);
    L11:
        return r10 + x0.k(R.string.common_abbreviation_second);
    }

    private final void Nf(String r3) {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = r3;
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = 0;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((h0) ServiceManagerProxy.c().U(h0.class)).loadUrl(r0);
    }

    private static final void Of(VideoGiftContributionPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        GuidanceInfo r0 = r3.q;
        if (r0 == null) goto L17;
        monitor-enter(r0);
        Integer r1 = r0.guidance_type;     // Catch: Throwable -> L14
        int r2 = EGuidanceType.GUIDANCE_SPRINT.getValue();     // Catch: Throwable -> L14
        if (r1 != null) goto L9;
    L10:
        r3.Hf(r0);     // Catch: Throwable -> L14
    L11:
        Unit r4 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r0);
        goto L17
    L9:
        if (r1.intValue() == r2) goto L11;
    L14:
        th = move-exception;
        throw th;
    L17:
        r3.If(false);
    }

    private static final void Pf(VideoGiftContributionPresenter r8) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        GuidanceInfo r0 = r8.r;
        if (r0 == null) goto L21;
        Integer r1 = r0.rank_type;
        int r2 = EShowAnchorRankType.CHARMRANK_CHARMDAILY.getValue();
        if (r1 != null) goto L8;
    L13:
        int r3 = EShowAnchorRankType.CHARMRANK_CHARMWEEKLY.getValue();
        if (r1 == null) goto L21;
        if (r1.intValue() != r3) goto L21;
        VideoGiftContributionView r4 = r8.h;
        if (r4 == null) goto L21;
        String r5 = x0.l(R.string.radio_gift_guidance_info_week_ranking, new Object[]{r0.rank});
    L12:
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.radio…                 it.rank)");
        r4.D(R.drawable.bg_99f53a52_20dp, r5);
        goto L21
    L8:
        if (r1.intValue() != r2) goto L13;
        r4 = r8.h;
        if (r4 == null) goto L21;
        r5 = x0.l(R.string.radio_gift_guidance_info_today_ranking, new Object[]{r0.rank});
    L21:
        r8.r = null;
        r8.Jf();
    }

    private static final void Qf(VideoGiftContributionPresenter r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.k = r1.i;
        VideoGiftContributionView r2 = r1.h;
        if (r2 == null) goto L6;
        r2.C();
        return;
    }

    private static final void Rf(VideoGiftContributionPresenter r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        GuidanceInfo r0 = r3.q;
        if (r0 == null) goto L17;
        monitor-enter(r0);
        Integer r1 = r0.guidance_type;     // Catch: Throwable -> L14
        int r2 = EGuidanceType.GUIDANCE_SPRINT.getValue();     // Catch: Throwable -> L14
        if (r1 != null) goto L9;
    L11:
        Unit r4 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(r0);
        goto L17
    L9:
        if (r1.intValue() != r2) goto L11;
        r3.Hf(r0);     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L17:
        r3.If(true);
    }

    private final void Uf(boolean r2) {
        Runnable r0 = this.s;
        if (r0 == null) goto L5;
        u.Z(r0);
    L5:
        Runnable r1 = this.t;
        if (r1 == null) goto L8;
        u.Z(r1);
    L8:
        this.p = false;
        Runnable r3 = this.u;
        if (r3 == null) goto L11;
        u.Y(r3);
    L11:
        Runnable r4 = this.v;
        if (r4 == null) goto L14;
        u.Y(r4);
    L14:
        if (r2 == false) goto L17;
        this.t = null;
        this.u = null;
        this.s = null;
        this.v = null;
        return;
    }

    private final void Vf(long r2) {
        Lf().a(Long.valueOf(r2), 0);
    }

    public static /* synthetic */ void jf(VideoGiftContributionPresenter r0) {
        Rf(r0);
    }

    public static /* synthetic */ void kf(VideoGiftContributionPresenter r0) {
        Qf(r0);
    }

    public static /* synthetic */ void lf(VideoGiftContributionPresenter r0) {
        Of(r0);
    }

    public static /* synthetic */ void mf(VideoGiftContributionPresenter r0) {
        Pf(r0);
    }

    public static final /* synthetic */ void nf(VideoGiftContributionPresenter r0, GuidanceInfo r1) {
        r0.Gf(r1);
    }

    public static final /* synthetic */ void pf(VideoGiftContributionPresenter r0) {
        r0.Jf();
    }

    public static final /* synthetic */ void qf(VideoGiftContributionPresenter r0) {
        r0.Kf();
    }

    public static final /* synthetic */ String rf(VideoGiftContributionPresenter r0) {
        return r0.o;
    }

    public static final /* synthetic */ String sf(VideoGiftContributionPresenter r0) {
        return r0.j;
    }

    public static final /* synthetic */ String tf(VideoGiftContributionPresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ int uf(VideoGiftContributionPresenter r0) {
        return r0.n;
    }

    public static final /* synthetic */ VideoGiftContributionView vf(VideoGiftContributionPresenter r0) {
        return r0.h;
    }

    public static final /* synthetic */ e wf(VideoGiftContributionPresenter r0) {
        return r0.w;
    }

    public static final /* synthetic */ String xf(VideoGiftContributionPresenter r0, long r1) {
        return r0.Mf(r1);
    }

    public static final /* synthetic */ void yf(VideoGiftContributionPresenter r0, String r1) {
        r0.o = r1;
    }

    public static final /* synthetic */ void zf(VideoGiftContributionPresenter r0, String r1) {
        r0.j = r1;
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.channel.cbase.context.d
    public void Fc(@NotNull com.yy.hiyo.channel.cbase.c r2, boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "page");
        super.Fc(r2, r3);
        if (r3 == true) goto L6;
        Sf();
        com.yy.hiyo.channel.plugins.radio.video.top.gift.a.C1653a.a(this, false, 1, null);
        return;
    }

    public void Ff(int r3, @NotNull List<ViewerInfo> r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        if ((getPresenter(TopPresenter.class) instanceof RadioTopBarPresenter) == false) goto L6;
        BasePresenter r0 = getPresenter(TopPresenter.class);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter");
        ((RadioTopBarPresenter) r0).Dg(r3, r4);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.top.gift.a
    public void S5(boolean r5) {
        long r0 = ((RadioNewPresenter) getPresenter(RadioNewPresenter.class)).Df();
        if (r5 == false) goto L5;
    L7:
        boolean r6 = false;
    L9:
        if (TextUtils.isEmpty(this.o) == false) goto L11;
    L14:
        this.m = r0;
        this.o = getChannel().e();
        GetShowAnchorHistoryCharmReq r7 = new GetShowAnchorHistoryCharmReq.Builder().build();
        r.o().N(getChannel().e(), r7, new d(this));
        return;
    L11:
        if (Intrinsics.c(this.o, getChannel().e()) == false) goto L14;
        if (r6 == false) goto L14;
        return;
    L5:
        if (this.m != r0) goto L7;
        r6 = true;
        goto L9
    }

    public void Sf() {
        if (this.l != null) goto L6;
        this.l = new b(this);
        r.o().B(this.l);
        return;
    }

    public void Tf(@NotNull List<ViewerInfo> r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if ((getPresenter(TopPresenter.class) instanceof RadioTopBarPresenter) == false) goto L6;
        BasePresenter r0 = getPresenter(TopPresenter.class);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter");
        ((RadioTopBarPresenter) r0).Vg(r3);
        return;
    }

    public void Wf(int r3, @NotNull List<ViewerInfo> r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        if ((getPresenter(TopPresenter.class) instanceof RadioTopBarPresenter) == false) goto L12;
        BasePresenter r0 = getPresenter(TopPresenter.class);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.plugins.radio.video.top.RadioTopBarPresenter");
        RadioTopBarPresenter r1 = (RadioTopBarPresenter) r0;
        if (r4.size() <= r3) goto L8;
        if (r3 <= 0) goto L8;
        r1.eh(r4.subList(0, r3));
    L9:
        if (r5 == true) goto L13;
        com.yy.hiyo.channel.cbase.channelhiido.f.a.p();
        return;
    L13:
        return;
    L8:
        r1.eh(r4);
        goto L9
    }

    @Override // com.yy.hiyo.channel.cbase.context.BaseChannelPresenter, com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        if (this.l == null) goto L5;
        r.o().S(this.l);
    L5:
        this.l = null;
        Lf().destroy();
        Uf(true);
        if (ff() == false) goto L10;
        VideoGiftContributionView r1 = this.h;
        if (r1 == null) goto L10;
        r1.ec();
    L10:
        this.h = null;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.video.top.gift.a
    public void v7() {
        if (TextUtils.isEmpty(this.k) == true) goto L6;
        String r0 = this.k;
        Intrinsics.e(r0);
    L5:
        Nf(r0);
    L9:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.y();
        return;
    L6:
        r0 = this.i;
        if (r0 == null) goto L9;
        goto L9
    }
}
