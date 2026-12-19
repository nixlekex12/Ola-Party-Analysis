package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Message;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import biz.PluginInfo;
import biz.PluginType;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.live.party.R;
import com.opensource.svgaplayer.SVGADynamicEntity;
import com.opensource.svgaplayer.SVGAImageView;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.nation.GlobalNationManager;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.j0;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.o0;
import com.yy.appbase.unifyconfig.config.p0;
import com.yy.appbase.user.UserBBSMedalInfo;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.appbase.util.i0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p1;
import com.yy.base.utils.t1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.hiyo.bbs.b1;
import com.yy.hiyo.bbs.base.bean.ChannelPostInfo;
import com.yy.hiyo.bbs.base.bean.TagBean;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.image.RoundConerImageView;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.medal.srv.mgr.MedalInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public class TopView extends BaseBasicView implements View.OnClickListener {

    @NotNull
    public static final a o0 = null;

    @NotNull
    private static final String p0 = null;
    private static final String q0 = null;
    private YYTextView A;

    @Nullable
    private YYTextView B;
    private YYRelativeLayout C;
    private YYTextView D;
    private RoundImageView E;
    private RecycleImageView F;

    @Nullable
    private RecycleImageView G;
    private YYImageView H;
    private RecycleImageView I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private RecycleImageView f913J;
    private YYTextView K;
    private YYTextView L;
    private YYTextView M;

    @Nullable
    private YYLinearLayout N;
    private YYLinearLayout O;
    private RecycleImageView P;

    @Nullable
    private YYLinearLayout Q;

    @Nullable
    private YYRelativeLayout R;

    @Nullable
    private YYRelativeLayout S;

    @Nullable
    private YYLinearLayout T;

    @Nullable
    private YYImageView U;

    @Nullable
    private YYTextView V;
    private RoundConerImageView W;
    private RecycleImageView a0;

    @Nullable
    private BasePostInfo b;
    private YYTextView b0;

    @NotNull
    private ShowStyle c;
    private YYTextView c0;

    @Nullable
    private UserBBSMedalInfo d;
    private RecycleImageView d0;
    private RecycleImageView e0;

    @NotNull
    private final com.yy.base.event.kvo.helper.a f;
    private RecycleImageView f0;

    @Nullable
    private ChannelPostInfo g;
    private YYTextView g0;

    @Nullable
    private AttributeSet h;
    private HagoOfficialLabel h0;

    @Nullable
    private String i;

    @Nullable
    private YYLinearLayout i0;
    private boolean j;

    @Nullable
    private YYTextView j0;
    private int k;

    @Nullable
    private RecycleImageView k0;
    private boolean l;

    @Nullable
    private YYTextView l0;
    private YYConstraintLayout m;

    @NotNull
    private final kotlin.j m0;
    private YYConstraintLayout n;

    @NotNull
    private final kotlin.j n0;
    private YYTextView o;
    private YYTextView p;
    private YYTextView q;

    @Nullable
    private YYTextView r;

    @Nullable
    private YYTextView s;
    private YYTextView t;
    private YYTextView u;
    private RecycleImageView v;
    private HeadFrameImageView w;
    private SVGAImageView x;
    private RecycleImageView y;
    private RecycleImageView z;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final String a() {
            return TopView.L();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ShowStyle.values().length];
            r0[ShowStyle.NORMAL.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[ShowStyle.FOLLOW_TAG.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    public static final class c implements com.yy.appbase.service.callback.d {
        final /* synthetic */ TopView a;
        final /* synthetic */ com.yy.base.event.kvo.b b;

        c(TopView r1, com.yy.base.event.kvo.b r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            if (TopView.V(this.a) == false) goto L5;
            return;
        L5:
            if (r2 == false) goto L7;
            TopView.X(this.a);
            return;
        L7:
            TopView.Y(this.a, this.b);
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            TopView.Y(this.a, this.b);
        }
    }

    public static final class d implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ TopView a;

        public static final class a implements com.yy.base.imageloader.g.d {
            final /* synthetic */ TopView a;
            final /* synthetic */ com.opensource.svgaplayer.z b;

            a(TopView r1, com.opensource.svgaplayer.z r2) {
                this.a = r1;
                this.b = r2;
            }

            private final void a(Bitmap r8) {
                com.yy.base.logger.m.l("TopView", "startAnim", new Object[0]);
                SVGAImageView r1 = TopView.K(this.a);
                HeadFrameImageView r4 = null;
                if (r1 != null) goto L5;
                Intrinsics.x("avatarSvga");
                r1 = null;
            L5:
                r1.setVisibility(4);
                SVGADynamicEntity r2 = new SVGADynamicEntity();
                if (r8 == null) goto L8;
                r2.n(r8, "img_56");
            L8:
                com.opensource.svgaplayer.h r9 = new com.opensource.svgaplayer.h(this.b, r2);
                SVGAImageView r3 = TopView.K(this.a);
                if (r3 != null) goto L11;
                Intrinsics.x("avatarSvga");
                r3 = null;
            L11:
                r3.setImageDrawable(r9);
                com.yy.base.logger.m.l("TopView", "isShowing = " + TopView.U(this.a) + ", and mAttacthPage = " + TopView.M(this.a), new Object[0]);
                SVGAImageView r10 = TopView.K(this.a);
                if (r10 != null) goto L14;
                Intrinsics.x("avatarSvga");
                r10 = null;
            L14:
                r10.A();
                SVGAImageView r11 = TopView.K(this.a);
                if (r11 != null) goto L17;
                Intrinsics.x("avatarSvga");
                r11 = null;
            L17:
                r11.setVisibility(0);
                HeadFrameImageView r12 = TopView.J(this.a);
                if (r12 != null) goto L20;
                Intrinsics.x("avatarIv");
            L21:
                r4.getCircleImageView().setVisibility(4);
                return;
            L20:
                r4 = r12;
                goto L21
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(@NotNull Exception r2) {
                Intrinsics.checkNotNullParameter(r2, "e");
                if (this.a.isAttachToWindow() == true) goto L5;
                return;
            L5:
                a(null);
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(@Nullable Bitmap r1) {
                a(r1);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.yy.base.imageloader.g.d
            public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                com.yy.base.imageloader.k.a(this, r1, r2, r3);
            }

            @Override // com.hiyo.hgimage.api.g
            public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
                com.yy.base.imageloader.k.b(this, r1, r2, r3);
            }
        }

        d(TopView r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable com.opensource.svgaplayer.z r5) {
            if (r5 != null) goto L4;
            return;
        L4:
            Context r0 = this.a.getContext();
            StringBuilder r1 = new StringBuilder();
            BasePostInfo r2 = TopView.N(this.a);
            if (r2 == null) goto L7;
            String r3 = r2.getCreatorAvatar();
        L8:
            r1.append(r3);
            r1.append(TopView.o0.a());
            com.yy.base.imageloader.g.H(r0, r1.toString(), new a(this.a, r5));
            return;
        L7:
            r3 = null;
            goto L8
        }
    }

    public static final class e implements j0 {
        final /* synthetic */ TopView a;

        e(TopView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@Nullable List<Integer> r9) {
            if (TopView.O(this.a) == ShowStyle.FOLLOW_TAG) goto L28;
            BasePostInfo r0 = TopView.N(this.a);
            boolean r2 = false;
            HeadFrameImageView r3 = null;
            if (r0 == null) goto L15;
            HeadFrameImageView r4 = TopView.J(this.a);
            if (r4 != null) goto L9;
            Intrinsics.x("avatarIv");
            r4 = null;
        L9:
            long r5 = r4.getUid();
            Long r1 = r0.getCreatorUid();
            if (r1 == null) goto L15;
            if (r5 != r1.longValue()) goto L15;
            r2 = true;
        L15:
            if (r2 == false) goto L30;
            if (r9 == null) goto L19;
            Integer r10 = (Integer) kotlin.collections.r.j0(r9);
        L20:
            TopView r6 = this.a;
            if (r10 == null) goto L29;
            HeadFrameImageView r7 = TopView.J(r6);
            if (r7 != null) goto L25;
            Intrinsics.x("avatarIv");
        L26:
            r3.setHeadFrame(((com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class)).JD(r10.intValue()));
            return;
        L25:
            r3 = r7;
            goto L26
        L29:
            return;
        L19:
            r10 = null;
            goto L20
        L30:
            return;
        }
    }

    public static final class f implements com.yy.appbase.service.callback.t {
        final /* synthetic */ TopView a;

        f(TopView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            boolean r1 = true;
            if ((!r4.isEmpty()) == true) goto L6;
            r1 = false;
        L6:
            if (r1 == false) goto L12;
            String r5 = i0.a.a(r4.get(0).birthday);
            YYTextView r0 = TopView.P(this.a);
            if (r0 == null) goto L13;
            r0.setText(r5);
            return;
        L13:
            return;
        }
    }

    static {
        o0 = new a(null);
        String r1 = x1.j(75);
        Intrinsics.checkNotNullExpressionValue(r1, "getCircleThumbnailPostfi…ils.THUMBNAIL_SMALL_SIZE)");
        p0 = r1;
        q0 = x1.s(75);
    }

    public TopView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.c = ShowStyle.NORMAL;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.m0 = kotlin.k.b(TopView$greenRightArrowDrawable$2.INSTANCE);
        this.n0 = kotlin.k.b(TopView$yellowRightArrowDrawable$2.INSTANCE);
        this.h = r3;
        initView();
    }

    public TopView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.c = ShowStyle.NORMAL;
        this.f = new com.yy.base.event.kvo.helper.a(this);
        this.m0 = kotlin.k.b(TopView$greenRightArrowDrawable$2.INSTANCE);
        this.n0 = kotlin.k.b(TopView$yellowRightArrowDrawable$2.INSTANCE);
        this.h = r3;
        initView();
    }

    public static /* synthetic */ void A(TopView r0, Long r1, View r2) {
        D0(r0, r1, r2);
    }

    private static final void A0(TopView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f.d(r1.d);
    }

    public static /* synthetic */ void B(TopView r0, RelationInfo r1) {
        d0(r0, r1);
    }

    private final void B0() {
        YYTextView r0 = this.B;
        int r1 = 8;
        if (r0 == null) goto L7;
        r0.setVisibility(8);
    L7:
        if (this.c != ShowStyle.NORMAL) goto L140;
        BasePostInfo r2 = this.b;
        boolean r3 = true;
        if (r2 == null) goto L16;
        Integer r4 = r2.getPublishStatus();
        if (r4 == null) goto L16;
        if (r4.intValue() != 1) goto L16;
        boolean r5 = true;
    L17:
        if (r5 == true) goto L141;
        BasePostInfo r6 = this.b;
        if (r6 == null) goto L26;
        Integer r7 = r6.getPublishStatus();
        if (r7 == null) goto L26;
        if (r7.intValue() != 2) goto L26;
        boolean r8 = true;
    L27:
        if (r8 == true) goto L145;
        com.yy.base.logger.m.l("TopView", "setAvatarAnimation", new Object[0]);
        BasePostInfo r9 = this.b;
        YYTextView r10 = null;
        if (r9 == null) goto L32;
        String r11 = r9.getCid();
    L34:
        if (TextUtils.isEmpty(r11) == false) goto L36;
    L123:
        SVGAImageView r12 = this.x;
        if (r12 != null) goto L126;
        Intrinsics.x("avatarSvga");
        r12 = null;
    L126:
        r12.setImageDrawable(null);
        SVGAImageView r13 = this.x;
        if (r13 != null) goto L129;
        Intrinsics.x("avatarSvga");
        r13 = null;
    L129:
        r13.setVisibility(8);
        HeadFrameImageView r14 = this.w;
        if (r14 != null) goto L132;
        Intrinsics.x("avatarIv");
        r14 = null;
    L132:
        r14.setVisibility(0);
        YYImageView r15 = this.H;
        if (r15 != null) goto L135;
        Intrinsics.x("viewOnline");
        r15 = null;
    L135:
        r15.setImageDrawable(null);
        return;
    L36:
        if (getAttachPage() == 10) goto L123;
        com.yy.base.logger.m.l("TopView", "DyResLoader.loadSvga", new Object[0]);
        DyResLoader r16 = DyResLoader.a;
        SVGAImageView r17 = this.x;
        if (r17 != null) goto L41;
        Intrinsics.x("avatarSvga");
        r17 = null;
    L41:
        com.yy.hiyo.dyres.inner.d r18 = com.yy.hiyo.channel.base.h.a;
        Intrinsics.checkNotNullExpressionValue(r18, "avatar_in_channel_wave");
        r16.k(r17, r18, new d(this));
        SVGAImageView r19 = this.x;
        if (r19 != null) goto L44;
        Intrinsics.x("avatarSvga");
        r19 = null;
    L44:
        r19.setVisibility(0);
        YYImageView r20 = this.H;
        if (r20 != null) goto L47;
        Intrinsics.x("viewOnline");
        r20 = null;
    L47:
        r20.setVisibility(0);
        BasePostInfo r21 = this.b;
        if (r21 == null) goto L142;
        PluginInfo r22 = r21.getPluginInfo();
        if (r22 == null) goto L143;
        Integer r23 = r22.type;
        int r24 = PluginType.PLUGIN_TYPE_NONE.getValue();
        if (r23 != null) goto L55;
    L57:
        StringBuilder r25 = new StringBuilder();
        r25.append("uid ");
        BasePostInfo r26 = this.b;
        if (r26 == null) goto L60;
        Long r27 = r26.getCreatorUid();
    L61:
        r25.append(r27);
        r25.append(", nick = ");
        BasePostInfo r28 = this.b;
        if (r28 == null) goto L64;
        String r29 = r28.getCreatorNick();
    L65:
        r25.append(r29);
        r25.append("， ");
        r25.append(r22.type);
        r25.append(" ext is : ");
        r25.append(r22.ext);
        com.yy.base.logger.m.l("TopView", r25.toString(), new Object[0]);
        Integer r30 = r22.type;
        int r31 = PluginType.PT_RADIO.getValue();
        if (r30 != null) goto L69;
    L79:
        Integer r32 = r22.type;
        int r33 = PluginType.PT_ROOMPK.getValue();
        if (r32 != null) goto L83;
    L85:
        setAvatarAnimation$lambda$27$inPartyStyle(this);
    L86:
        YYTextView r34 = this.B;
        if (r34 == null) goto L101;
        Intrinsics.e(r34);
        CharSequence r35 = r34.getText();
        if (r35 != null) goto L92;
    L95:
        boolean r36 = true;
    L97:
        if ((!r36) == false) goto L99;
        int r37 = 0;
    L100:
        r34.setVisibility(r37);
        goto L101
    L99:
        r37 = 8;
        goto L100
    L92:
        if (r35.length() == 0) goto L95;
        r36 = false;
    L101:
        YYTextView r38 = this.L;
        if (r38 != null) goto L104;
        Intrinsics.x("contentTv");
        r38 = null;
    L104:
        YYTextView r39 = this.B;
        Intrinsics.e(r39);
        if (r39.getVisibility() != 0) goto L107;
        boolean r40 = true;
    L108:
        if (r40 == true) goto L119;
        YYTextView r41 = this.L;
        if (r41 != null) goto L112;
        Intrinsics.x("contentTv");
    L114:
        if (r10.getVisibility() != 0) goto L116;
        boolean r42 = true;
    L117:
        if (r42 == false) goto L119;
    L120:
        if (r3 == false) goto L122;
        r1 = 0;
    L122:
        r38.setVisibility(r1);
        return;
    L116:
        r42 = false;
        goto L117
    L112:
        r10 = r41;
    L119:
        r3 = false;
        goto L120
    L107:
        r40 = false;
        goto L108
    L83:
        if (r32.intValue() != r33) goto L85;
        setAvatarAnimation$lambda$27$inLiveStyle(this);
        goto L86
    L69:
        if (r30.intValue() != r31) goto L79;
        com.yy.base.logger.m.l("TopView", "The radio ext = " + r22.ext, new Object[0]);
        if (com.yy.base.utils.r.e(r22.ext) == true) goto L86;
    L77:
        e = move-exception;
        com.yy.base.logger.m.d("TopView", "parse ext occurs exception " + Log.getStackTraceString(e), new Object[0]);
        goto L86
    L73:
        if (com.yy.base.utils.json.a.f(r22.ext).optBoolean("is_video_open", true) == false) goto L75;
        setAvatarAnimation$lambda$27$inLiveStyle(this);     // Catch: Exception -> L77
    L137:
        goto L86
    L75:
        setAvatarAnimation$lambda$27$inPartyStyle(this);     // Catch: Exception -> L77
        goto L137
    L64:
        r29 = null;
        goto L65
    L60:
        r27 = null;
        goto L61
    L55:
        if (r23.intValue() != r24) goto L57;
        return;
    L143:
        return;
    L142:
        return;
    L32:
        r11 = null;
        goto L34
    L145:
        return;
    L26:
        r8 = false;
        goto L27
    L141:
        return;
    L16:
        r5 = false;
        goto L17
    }

    public static /* synthetic */ void C(TopView r0) {
        S0(r0);
    }

    private final boolean C0() {
        View r0 = findViewById(R.id.honorLayout);
        if (r0 != null) goto L5;
        return false;
    L5:
        View r2 = findViewById(R.id.constraintLayout);
        if (r2 != null) goto L8;
        return false;
    L8:
        YYTextView r5 = null;
        if (r0.getWidth() > 0) goto L11;
    L24:
        YYTextView r1 = this.o;
        if (r1 != null) goto L27;
        Intrinsics.x("nickTv");
    L28:
        r5.setMaxWidth(Integer.MAX_VALUE);
        return true;
    L27:
        r5 = r1;
        goto L28
    L11:
        if (this.b == null) goto L24;
        int r3 = r2.getWidth() - r0.getWidth();
        YYTextView r4 = this.o;
        if (r4 != null) goto L16;
        Intrinsics.x("nickTv");
        r4 = null;
    L16:
        if (r4.getMaxWidth() == r3) goto L23;
        YYTextView r6 = this.o;
        if (r6 != null) goto L20;
        Intrinsics.x("nickTv");
    L21:
        r5.setMaxWidth(r3);
        return true;
    L20:
        r5 = r6;
        goto L21
    L23:
        return false;
    }

    public static /* synthetic */ void D(TopView r0, BasePostInfo r1, View r2) {
        H0(r0, r1, r2);
    }

    private static final void D0(TopView r2, Long r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (com.yy.hiyo.bbs.bussiness.family.d.c == true) goto L5;
    L7:
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L12;
        com.yy.hiyo.relation.base.a r6 = (com.yy.hiyo.relation.base.a) r5.U(com.yy.hiyo.relation.base.a.class);
        if (r6 == null) goto L12;
        RelationInfo r7 = r6.zE(r3.longValue());
    L13:
        boolean r8 = true;
        if (r7 != null) goto L16;
    L18:
        r8 = false;
    L19:
        if (r8 == false) goto L21;
        r2.P0();
        return;
    L21:
        r2.l0();
        if (r2.v0() == false) goto L27;
        b1.a.w1("1");
        return;
    L27:
        return;
    L16:
        if (r7.isFollow() != true) goto L18;
    L12:
        r7 = null;
        goto L13
    L5:
        if (com.yy.hiyo.bbs.bussiness.family.d.f >= 5) goto L7;
        new com.yy.hiyo.bbs.bussiness.family.c(r2.getContext(), com.yy.hiyo.bbs.bussiness.family.d.d.baseInfo.gid).show();
    }

    public static /* synthetic */ void E(TopView r0) {
        u0(r0);
    }

    public static /* synthetic */ void F(TopView r0, View r1) {
        s0(r0, r1);
    }

    private static final void G0(TopView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.hiyo.bbs.bussiness.family.d.c == true) goto L5;
    L7:
        BasePostInfo r3 = r1.b;
        if (r3 == null) goto L10;
        Long r4 = r3.getCreatorUid();
    L11:
        r1.y0(r4);
    L12:
        b1.a.w1("2");
        return;
    L10:
        r4 = null;
        goto L11
    L5:
        if (com.yy.hiyo.bbs.bussiness.family.d.f >= 5) goto L7;
        new com.yy.hiyo.bbs.bussiness.family.c(r1.getContext(), com.yy.hiyo.bbs.bussiness.family.d.d.baseInfo.gid).show();
        goto L12
    }

    public static /* synthetic */ void H(TopView r0, BasePostInfo r1) {
        J0(r0, r1);
    }

    private static final void H0(TopView r2, BasePostInfo r3, View r4) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        Intrinsics.checkNotNullParameter(r3, "$data");
        if (com.yy.hiyo.bbs.bussiness.family.d.c == true) goto L5;
    L7:
        com.yy.appbase.service.c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L12;
        com.yy.hiyo.relation.base.a r6 = (com.yy.hiyo.relation.base.a) r5.U(com.yy.hiyo.relation.base.a.class);
        if (r6 == null) goto L12;
        Long r7 = r3.getCreatorUid();
        Intrinsics.e(r7);
        RelationInfo r8 = r6.zE(r7.longValue());
    L13:
        boolean r9 = true;
        if (r8 != null) goto L16;
    L18:
        r9 = false;
    L19:
        if (r9 == false) goto L21;
        r2.P0();
        return;
    L21:
        r2.l0();
        return;
    L16:
        if (r8.isFollow() != true) goto L18;
    L12:
        r8 = null;
        goto L13
    L5:
        if (com.yy.hiyo.bbs.bussiness.family.d.f >= 5) goto L7;
        new com.yy.hiyo.bbs.bussiness.family.c(r2.getContext(), com.yy.hiyo.bbs.bussiness.family.d.d.baseInfo.gid).show();
    }

    public static final /* synthetic */ HeadFrameImageView J(TopView r0) {
        return r0.w;
    }

    private static final void J0(TopView r1, BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$data");
        HeadFrameImageView r3 = r1.w;
        if (r3 != null) goto L5;
        Intrinsics.x("avatarIv");
        r3 = null;
    L5:
        com.yy.base.imageloader.g.R(r3.getCircleImageView(), r2.getCreatorAvatar() + q0, R.drawable.icon_avatar_default_male);
    }

    public static final /* synthetic */ SVGAImageView K(TopView r0) {
        return r0.x;
    }

    private final void K0() {
        View r0 = findViewById(R.id.pbLoading);
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.Y(r0);
    L5:
        View r1 = findViewById(R.id.ivFollow);
        if (r1 == null) goto L9;
        com.yy.weight.extensions.k.E(r1);
        return;
    }

    public static final /* synthetic */ String L() {
        return p0;
    }

    public static final /* synthetic */ String M(TopView r0) {
        return r0.i;
    }

    private final void M0() {
        if (w0() == false) goto L5;
        return;
    L5:
        RecycleImageView r0 = this.y;
        HagoOfficialLabel r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("vpt_bbs_logo");
        r0 = null;
    L8:
        r0.setVisibility(8);
        RecycleImageView r2 = this.z;
        if (r2 != null) goto L11;
        Intrinsics.x("vipIv");
        r2 = null;
    L11:
        r2.setVisibility(8);
        HagoOfficialLabel r3 = this.h0;
        if (r3 != null) goto L14;
        Intrinsics.x("hagoOfficialIv");
    L15:
        r1.setVisibility(0);
        return;
    L14:
        r1 = r3;
        goto L15
    }

    public static final /* synthetic */ BasePostInfo N(TopView r0) {
        return r0.b;
    }

    private final void N0(com.yy.base.event.kvo.b r9) {
        if (w0() == false) goto L5;
        return;
    L5:
        HagoOfficialLabel r0 = this.h0;
        RecycleImageView r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("hagoOfficialIv");
        r0 = null;
    L8:
        r0.setVisibility(8);
        if (f0() == false) goto L12;
        return;
    L12:
        if (e0() == false) goto L14;
        return;
    L14:
        List r10 = (List) r9.o();
        if (r10 != null) goto L17;
    L30:
        RecycleImageView r11 = this.y;
        if (r11 != null) goto L33;
        Intrinsics.x("vpt_bbs_logo");
    L34:
        r1.setVisibility(8);
        g0();
        return;
    L33:
        r1 = r11;
        goto L34
    L17:
        if (r10.isEmpty() == true) goto L30;
        RecycleImageView r3 = this.y;
        if (r3 != null) goto L22;
        Intrinsics.x("vpt_bbs_logo");
        r3 = null;
    L22:
        r3.setVisibility(0);
        RecycleImageView r4 = this.z;
        if (r4 != null) goto L25;
        Intrinsics.x("vipIv");
        r4 = null;
    L25:
        r4.setVisibility(8);
        RecycleImageView r2 = this.y;
        if (r2 != null) goto L28;
        Intrinsics.x("vpt_bbs_logo");
    L29:
        com.yy.base.imageloader.g.Q(r1, CommonExtensionsKt.C(((MedalInfo) r10.get(0)).url, 12, 0, false, 6, null));
        return;
    L28:
        r1 = r2;
        goto L29
    }

    public static final /* synthetic */ ShowStyle O(TopView r0) {
        return r0.c;
    }

    public static final /* synthetic */ YYTextView P(TopView r0) {
        return r0.s;
    }

    private final void P0() {
        BasePostInfo r0 = this.b;
        if (r0 == null) goto L21;
        Long r1 = r0.getCreatorUid();
        if (r1 == null) goto L22;
        long r3 = r1.longValue();
        K0();
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).sO(r3, new TopView$unFollow$1$1(this), new TopView$unFollow$1$2(this));
        String r2 = "";
        if (getAttachPage() != 10) goto L19;
        com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
        String r5 = null;
        if (r4 == null) goto L13;
        com.yy.hiyo.bbs.base.service.b r6 = (com.yy.hiyo.bbs.base.service.b) r4.U(com.yy.hiyo.bbs.base.service.b.class);
        if (r6 == null) goto L13;
        com.yy.hiyo.bbs.base.bean.a0 r7 = r6.Z7();
    L14:
        if (r7 == null) goto L16;
        r5 = r7.b;
    L16:
        if (r5 == null) goto L19;
        Intrinsics.checkNotNullExpressionValue(r5, "interProfilePost?.interP…fileHeadClickPostId ?: \"\"");
        r2 = r5;
    L13:
        r7 = null;
    L19:
        com.yy.hiyo.bbs.base.a.a.x(this.b, r3, "9", getAttachPage(), this.k, r2);
        return;
    L22:
        return;
    }

    private final void R0(RelationInfo r5) {
        BasePostInfo r0 = this.b;
        if (r0 == null) goto L6;
        r0.setRelation(r5);
    L6:
        o0();
        YYTextView r1 = null;
        if (r5.isFollow() == false) goto L28;
        if (this.c != ShowStyle.NORMAL) goto L38;
        YYTextView r6 = this.A;
        if (r6 != null) goto L13;
        Intrinsics.x("followTv");
        r6 = null;
    L13:
        r6.setText(getContext().getString(R.string.title_followed));
        YYTextView r7 = this.A;
        if (r7 != null) goto L16;
        Intrinsics.x("followTv");
    L17:
        r1.setTextColor(com.yy.base.utils.i.e("#999999"));
        if (((RelativeLayout) findViewById(R.id.rl_follow_and_chat)) == null) goto L39;
        YYLinearLayout r8 = this.Q;
        if (r8 == null) goto L23;
        r8.setVisibility(8);
    L23:
        YYRelativeLayout r9 = this.R;
        if (r9 == null) goto L42;
        r9.setVisibility(0);
        return;
    L42:
        return;
    L39:
        return;
    L16:
        r1 = r7;
        goto L17
    L38:
        return;
    L28:
        if (this.c != ShowStyle.NORMAL) goto L41;
        YYTextView r10 = this.A;
        if (r10 != null) goto L32;
        Intrinsics.x("followTv");
        r10 = null;
    L32:
        r10.setText(getContext().getString(R.string.title_follow));
        YYTextView r11 = this.A;
        if (r11 != null) goto L35;
        Intrinsics.x("followTv");
    L36:
        r1.setTextColor(com.yy.base.utils.i.e("#FFC102"));
        return;
    L35:
        r1 = r11;
        goto L36
    }

    private static final void S0(TopView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.C0();
    }

    public static final /* synthetic */ void T(TopView r0) {
        r0.o0();
    }

    public static final /* synthetic */ boolean U(TopView r0) {
        return r0.l;
    }

    public static final /* synthetic */ boolean V(TopView r0) {
        return r0.w0();
    }

    public static final /* synthetic */ void X(TopView r0) {
        r0.M0();
    }

    public static final /* synthetic */ void Y(TopView r0, com.yy.base.event.kvo.b r1) {
        r0.N0(r1);
    }

    public static final /* synthetic */ void b0(TopView r0, RelationInfo r1) {
        r0.R0(r1);
    }

    private final void c0(long r3) {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.hiyo.relation.base.a r1 = (com.yy.hiyo.relation.base.a) r0.U(com.yy.hiyo.relation.base.a.class);
        if (r1 == null) goto L11;
        final RelationInfo r4 = r1.zE(r3);
        if (r4 == null) goto L12;
        com.yy.base.taskexecutor.u.q(new e0(this, r4));
        return;
    L12:
        return;
    L11:
        return;
    }

    private static final void d0(TopView r1, RelationInfo r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$rela");
        r1.f.d(r2);
    }

    private final boolean e0() {
        BasePostInfo r0 = this.b;
        YYTextView r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getMCertificationIcon();
    L7:
        if (r2 != null) goto L9;
    L12:
        boolean r3 = true;
    L13:
        if (r3 == true) goto L60;
        RecycleImageView r4 = this.y;
        if (r4 != null) goto L17;
        Intrinsics.x("vpt_bbs_logo");
        r4 = null;
    L17:
        r4.setVisibility(0);
        RecycleImageView r5 = this.z;
        if (r5 != null) goto L20;
        Intrinsics.x("vipIv");
        r5 = null;
    L20:
        r5.setVisibility(8);
        RecycleImageView r6 = this.y;
        if (r6 != null) goto L23;
        Intrinsics.x("vpt_bbs_logo");
        r6 = null;
    L23:
        BasePostInfo r7 = this.b;
        if (r7 == null) goto L26;
        String r8 = r7.getMCertificationIcon();
    L27:
        com.yy.base.imageloader.g.R(r6, CommonExtensionsKt.C(r8, 12, 0, false, 6, null), R.drawable.hago_offical);
        if (v0() == true) goto L59;
        BasePostInfo r9 = this.b;
        if (r9 == null) goto L32;
        String r10 = r9.getMCertificationName();
    L33:
        if (r10 != null) goto L35;
    L38:
        boolean r11 = true;
    L39:
        if (r11 == true) goto L59;
        YYTextView r12 = this.L;
        if (r12 != null) goto L43;
        Intrinsics.x("contentTv");
        r12 = null;
    L43:
        BasePostInfo r13 = this.b;
        if (r13 == null) goto L47;
        String r14 = r13.getMCertificationName();
        if (r14 == null) goto L47;
    L48:
        r12.setText(z0(r14));
        YYTextView r15 = this.L;
        if (r15 != null) goto L51;
        Intrinsics.x("contentTv");
        r15 = null;
    L51:
        r15.setOnClickListener(this);
        YYTextView r16 = this.L;
        if (r16 != null) goto L54;
        Intrinsics.x("contentTv");
        r16 = null;
    L54:
        r16.setCompoundDrawables(null, null, null, null);
        YYTextView r17 = this.L;
        if (r17 != null) goto L57;
        Intrinsics.x("contentTv");
    L58:
        r1.setVisibility(0);
        goto L59
    L57:
        r1 = r17;
    L47:
        r14 = "";
        goto L48
    L35:
        if (r10.length() == 0) goto L38;
        r11 = false;
        goto L39
    L32:
        r10 = null;
    L59:
        return true;
    L26:
        r8 = null;
        goto L27
    L60:
        return false;
    L9:
        if (r2.length() == 0) goto L12;
        r3 = false;
        goto L13
    L5:
        r2 = null;
        goto L7
    }

    private final boolean f0() {
        BasePostInfo r0 = this.b;
        if (r0 == null) goto L9;
        BasePostInfo.a r1 = r0.getExtUserData();
        if (r1 == null) goto L9;
        if (r1.b() != true) goto L9;
        return true;
    L9:
        return false;
    }

    private final void g0() {
        BasePostInfo r0 = this.b;
        RecycleImageView r1 = null;
        if (r0 == null) goto L5;
        String r2 = r0.getCreatorVip();
    L7:
        if (Intrinsics.c(r2, "true") == false) goto L13;
        RecycleImageView r3 = this.z;
        if (r3 != null) goto L11;
        Intrinsics.x("vipIv");
    L12:
        int r4 = 0;
    L18:
        r1.setVisibility(r4);
        return;
    L11:
        r1 = r3;
        goto L12
    L13:
        RecycleImageView r5 = this.z;
        if (r5 != null) goto L16;
        Intrinsics.x("vipIv");
    L17:
        r4 = 8;
        goto L18
    L16:
        r1 = r5;
        goto L17
    L5:
        r2 = null;
        goto L7
    }

    private final Drawable getGreenRightArrowDrawable() {
        return (Drawable) this.m0.getValue();
    }

    private final Drawable getYellowRightArrowDrawable() {
        return (Drawable) this.n0.getValue();
    }

    private final void h0() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r0 = getMViewEventListener();
        if (r0 == null) goto L6;
        r0.h8();
    L6:
        if (v0() == false) goto L9;
        b1.a.v1();
        return;
    }

    private final void j0() {
        BasePostInfo r0 = this.b;
        RecycleImageView r1 = null;
        String r2 = null;
        r2 = null;
        if (r0 == null) goto L5;
        String r3 = r0.getMCertificationJump();
    L6:
        boolean r4 = true;
        if (r3 != null) goto L9;
    L12:
        boolean r5 = true;
    L13:
        if (r5 == true) goto L36;
        BasePostInfo r6 = this.b;
        if (r6 == null) goto L22;
        Long r7 = r6.getCreatorUid();
        long r8 = com.yy.appbase.account.b.n();
        if (r7 == null) goto L22;
        if (r7.longValue() != r8) goto L22;
    L23:
        if (r4 == true) goto L42;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r9 = getMViewEventListener();
        if (r9 == null) goto L43;
        BasePostInfo r10 = this.b;
        if (r10 == null) goto L29;
        String r11 = r10.getMCertificationJump();
    L30:
        BasePostInfo r12 = this.b;
        if (r12 == null) goto L35;
        Long r13 = r12.getCreatorUid();
        if (r13 == null) goto L35;
        r2 = r13.toString();
    L35:
        r9.pb(t1.a(r11, "uid", r2));
        return;
    L29:
        r11 = null;
        goto L30
    L43:
        return;
    L42:
        return;
    L22:
        r4 = false;
        goto L23
    L36:
        RecycleImageView r14 = this.y;
        if (r14 != null) goto L39;
        Intrinsics.x("vpt_bbs_logo");
    L40:
        com.yy.appbase.user.d.a(r1);
        return;
    L39:
        r1 = r14;
        goto L40
    L9:
        if (r3.length() == 0) goto L12;
        r5 = false;
        goto L13
    L5:
        r3 = null;
        goto L6
    }

    private final void k0() {
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r0 = getMViewEventListener();
        if (r0 == null) goto L6;
        r0.s9();
        return;
    }

    private final void l0() {
        BasePostInfo r0 = this.b;
        if (r0 == null) goto L18;
        Long r1 = r0.getCreatorUid();
        if (r1 == null) goto L19;
        long r7 = r1.longValue();
        K0();
        ((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).Bd(r7, com.yy.hiyo.relation.base.follow.c.a.b("9"), new TopView$follow$1$1(this), new TopView$follow$1$2(this));
        if (getAttachPage() != 10) goto L15;
        com.yy.hiyo.bbs.base.bean.a0 r2 = ((com.yy.hiyo.bbs.base.service.b) ServiceManagerProxy.getService(com.yy.hiyo.bbs.base.service.b.class)).Z7();
        if (r2 == null) goto L11;
        String r3 = r2.b;
    L12:
        if (r3 == null) goto L15;
        String r9 = r3;
    L16:
        com.yy.hiyo.bbs.base.a.a.n(this.b, r7, "9", getAttachPage(), this.k, r9);
        return;
    L11:
        r3 = null;
    L15:
        r9 = "";
        goto L16
    L19:
        return;
    }

    private final String m0(BasePostInfo r2) {
        BasePostInfo.d r3 = r2.getOptDetail();
        if (r3 == null) goto L5;
        List<String> r4 = r3.d();
    L6:
        String r5 = p1.H(r4, HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        Intrinsics.checkNotNullExpressionValue(r5, "join(data.optDetail?.secondCategory, \"|\")");
        if (TextUtils.isEmpty(r5) == false) goto L10;
        return "【未标注】";
    L10:
        return r5;
    L5:
        r4 = null;
        goto L6
    }

    private final void o0() {
        View r0 = findViewById(R.id.pbLoading);
        if (r0 == null) goto L5;
        com.yy.weight.extensions.k.E(r0);
    L5:
        View r1 = findViewById(R.id.ivFollow);
        if (r1 == null) goto L9;
        com.yy.weight.extensions.k.Y(r1);
        return;
    }

    private final void r0(TextView r3, BasePostInfo r4) {
        if (com.yy.base.g.f == true) goto L7;
        if (com.yy.base.utils.g.e() == true) goto L7;
        return;
    L7:
        if (r4.getOptDetail() == null) goto L17;
        BasePostInfo.d r0 = r4.getOptDetail();
        if (r0 != null) goto L11;
    L13:
        boolean r1 = false;
    L14:
        if (r1 == true) goto L17;
        r3.setText(m0(r4));
        r3.setVisibility(0);
        r3.setOnClickListener(this);
        return;
    L11:
        if (r0.g() == true) goto L13;
        r1 = true;
    L17:
        r3.setVisibility(8);
    }

    public static /* synthetic */ void s(TopView r0) {
        setData$lambda$3(r0);
    }

    private static final void s0(TopView r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (com.yy.hiyo.bbs.bussiness.family.d.c == true) goto L5;
    L7:
        r1.h0();
        return;
    L5:
        if (com.yy.hiyo.bbs.bussiness.family.d.f >= 5) goto L7;
        new com.yy.hiyo.bbs.bussiness.family.c(r1.getContext(), com.yy.hiyo.bbs.bussiness.family.d.d.baseInfo.gid).show();
    }

    private static final void setAvatarAnimation$lambda$27$inLiveStyle(TopView r7) {
        int r0 = com.yy.base.utils.i.e("#FFBC09");
        YYImageView r1 = r7.H;
        if (r1 != null) goto L5;
        Intrinsics.x("viewOnline");
        r1 = null;
    L5:
        r1.setImageResource(R.drawable.bbs_user_avatar_channel_type_vedio);
        YYTextView r2 = r7.B;
        if (r2 != null) goto L9;
    L13:
        YYTextView r3 = r7.B;
        if (r3 == null) goto L17;
        r3.setCompoundDrawables(null, null, r7.getYellowRightArrowDrawable(), null);
        return;
    L17:
        return;
    L9:
        if (r7.v0() == false) goto L11;
        CharSequence r4 = "";
    L12:
        r2.setText(r4);
        goto L13
    L11:
        SpannableString r5 = new SpannableString(x0.k(R.string.tips_in_the_live));
        r5.setSpan(new ForegroundColorSpan(r0), 0, r5.length(), 33);
        r4 = r5;
        goto L12
    }

    private static final void setAvatarAnimation$lambda$27$inPartyStyle(TopView r7) {
        int r0 = com.yy.base.utils.i.e("#38B95F");
        YYImageView r1 = r7.H;
        if (r1 != null) goto L5;
        Intrinsics.x("viewOnline");
        r1 = null;
    L5:
        r1.setImageResource(R.drawable.bbs_user_avatar_channel_type_radio);
        YYTextView r2 = r7.B;
        if (r2 != null) goto L9;
    L13:
        YYTextView r3 = r7.B;
        if (r3 == null) goto L17;
        r3.setCompoundDrawables(null, null, r7.getGreenRightArrowDrawable(), null);
        return;
    L17:
        return;
    L9:
        if (r7.v0() == false) goto L11;
        CharSequence r4 = "";
    L12:
        r2.setText(r4);
        goto L13
    L11:
        SpannableString r5 = new SpannableString(x0.k(R.string.tips_in_the_party));
        r5.setSpan(new ForegroundColorSpan(r0), 0, r5.length(), 33);
        r4 = r5;
        goto L12
    }

    private static final void setData$lambda$3(TopView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f.d(r1.d);
    }

    private final void setupFollowTagStyle(BasePostInfo r15) {
        YYConstraintLayout r0 = this.n;
        YYTextView r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("tagStyleGroup");
        r0 = null;
    L5:
        r0.setOnClickListener(this);
        RoundConerImageView r2 = this.W;
        if (r2 != null) goto L8;
        Intrinsics.x("tagIv");
        r2 = null;
    L8:
        r2.setOnClickListener(this);
        YYTextView r3 = this.t;
        if (r3 != null) goto L11;
        Intrinsics.x("tagTitle");
        r3 = null;
    L11:
        r3.setOnClickListener(this);
        YYTextView r4 = this.u;
        if (r4 != null) goto L14;
        Intrinsics.x("tagPostName");
        r4 = null;
    L14:
        r4.setOnClickListener(this);
        RecycleImageView r5 = this.a0;
        if (r5 != null) goto L17;
        Intrinsics.x("tagMoreIv");
        r5 = null;
    L17:
        r5.setOnClickListener(this);
        String r6 = com.yy.hiyo.bbs.base.f.a.b(r15.getModifyTime());
        YYTextView r7 = this.b0;
        if (r7 != null) goto L20;
        Intrinsics.x("tagTimeTv");
        r7 = null;
    L20:
        r7.setText(r6);
        ArrayList<TagBean> r8 = r15.getMTags();
        Intrinsics.e(r8);
        TagBean r9 = (TagBean) kotlin.collections.r.h0(r8);
        RoundConerImageView r10 = this.W;
        if (r10 != null) goto L23;
        Intrinsics.x("tagIv");
        r10 = null;
    L23:
        com.yy.base.imageloader.g.R(r10, CommonExtensionsKt.C(r9.getMImage(), 34, 0, false, 6, null), R.drawable.bba_tag_cover_default);
        YYTextView r11 = this.t;
        if (r11 != null) goto L26;
        Intrinsics.x("tagTitle");
        r11 = null;
    L26:
        boolean r12 = true;
        int r13 = 0;
        r11.setText(getContext().getString(R.string.title_tag_flag_new, new Object[]{com.yy.appbase.util.x.b(r9.getMText(), 20)}));
        YYTextView r14 = this.u;
        if (r14 != null) goto L29;
        Intrinsics.x("tagPostName");
        r14 = null;
    L29:
        r14.setText(com.yy.appbase.util.x.b(r15.getCreatorNick(), 20));
        YYTextView r16 = this.c0;
        if (r16 != null) goto L32;
        Intrinsics.x("tagSecondCategoryTv");
        r16 = null;
    L32:
        r0(r16, r15);
        Integer r17 = r15.getPublishStatus();
        if (r17 == null) goto L57;
        if (r17.intValue() != 1) goto L57;
        RecycleImageView r18 = this.a0;
        if (r18 != null) goto L40;
        Intrinsics.x("tagMoreIv");
        r18 = null;
    L40:
        r18.setVisibility(8);
        RecycleImageView r19 = this.d0;
        if (r19 != null) goto L43;
        Intrinsics.x("tagCloseIv");
        r19 = null;
    L43:
        r19.setVisibility(8);
        RecycleImageView r110 = this.e0;
        if (r110 != null) goto L46;
        Intrinsics.x("tagReloadIv");
        r110 = null;
    L46:
        r110.setVisibility(8);
        YYTextView r111 = this.b0;
        if (r111 != null) goto L49;
        Intrinsics.x("tagTimeTv");
        r111 = null;
    L49:
        r111.setVisibility(8);
        YYTextView r112 = this.u;
        if (r112 != null) goto L52;
        Intrinsics.x("tagPostName");
        r112 = null;
    L52:
        r112.setText(x0.k(R.string.tips_post_publish_status_sending));
        YYLinearLayout r113 = this.T;
        if (r113 == null) goto L105;
    L55:
        r113.setVisibility(8);
    L105:
        YYTextView r114 = this.p;
        if (r114 != null) goto L108;
        Intrinsics.x("dianTv");
    L109:
        r1.setVisibility(8);
        return;
    L108:
        r1 = r114;
    L57:
        if (r17 != null) goto L60;
    L85:
        RecycleImageView r20 = this.a0;
        if (r20 != null) goto L88;
        Intrinsics.x("tagMoreIv");
        r20 = null;
    L88:
        Long r115 = r15.getCreatorUid();
        long r21 = com.yy.appbase.account.b.n();
        if (r115 != null) goto L92;
    L95:
        if (r12 == true) goto L98;
        r13 = 8;
    L98:
        r20.setVisibility(r13);
        RecycleImageView r116 = this.d0;
        if (r116 != null) goto L101;
        Intrinsics.x("tagCloseIv");
        r116 = null;
    L101:
        r116.setVisibility(8);
        RecycleImageView r117 = this.e0;
        if (r117 != null) goto L104;
        Intrinsics.x("tagReloadIv");
        r117 = null;
    L104:
        r117.setVisibility(8);
        goto L105
    L92:
        if (r115.longValue() != r21) goto L95;
        r12 = false;
        goto L95
    L60:
        if (r17.intValue() != 2) goto L85;
        RecycleImageView r118 = this.a0;
        if (r118 != null) goto L64;
        Intrinsics.x("tagMoreIv");
        r118 = null;
    L64:
        r118.setVisibility(8);
        RecycleImageView r119 = this.d0;
        if (r119 != null) goto L67;
        Intrinsics.x("tagCloseIv");
        r119 = null;
    L67:
        r119.setVisibility(0);
        RecycleImageView r120 = this.d0;
        if (r120 != null) goto L70;
        Intrinsics.x("tagCloseIv");
        r120 = null;
    L70:
        r120.setOnClickListener(this);
        RecycleImageView r121 = this.e0;
        if (r121 != null) goto L73;
        Intrinsics.x("tagReloadIv");
        r121 = null;
    L73:
        r121.setVisibility(0);
        RecycleImageView r122 = this.e0;
        if (r122 != null) goto L76;
        Intrinsics.x("tagReloadIv");
        r122 = null;
    L76:
        r122.setOnClickListener(this);
        YYTextView r123 = this.b0;
        if (r123 != null) goto L79;
        Intrinsics.x("tagTimeTv");
        r123 = null;
    L79:
        r123.setVisibility(8);
        YYTextView r124 = this.u;
        if (r124 != null) goto L82;
        Intrinsics.x("tagPostName");
        r124 = null;
    L82:
        r124.setText(x0.k(R.string.tips_post_publish_status_fail));
        r113 = this.T;
        if (r113 != null) goto L55;
        goto L55
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v143, types: [com.yy.base.memoryrecycle.views.YYTextView] */
    /* JADX WARN: Type inference failed for: r14v144 */
    /* JADX WARN: Type inference failed for: r14v146, types: [com.yy.base.memoryrecycle.views.YYTextView] */
    /* JADX WARN: Type inference failed for: r14v148 */
    /* JADX WARN: Type inference failed for: r14v150, types: [com.yy.base.memoryrecycle.views.YYImageView] */
    /* JADX WARN: Type inference failed for: r14v152, types: [com.yy.base.memoryrecycle.views.YYImageView] */
    /* JADX WARN: Type inference failed for: r14v153 */
    /* JADX WARN: Type inference failed for: r14v154 */
    /* JADX WARN: Type inference failed for: r14v155 */
    /* JADX WARN: Type inference failed for: r14v161 */
    /* JADX WARN: Type inference failed for: r14v162 */
    /* JADX WARN: Type inference failed for: r14v163 */
    /* JADX WARN: Type inference failed for: r14v164 */
    /* JADX WARN: Type inference failed for: r14v165 */
    /* JADX WARN: Type inference failed for: r14v166 */
    /* JADX WARN: Type inference failed for: r14v167 */
    /* JADX WARN: Type inference failed for: r14v168 */
    /* JADX WARN: Type inference failed for: r14v169 */
    /* JADX WARN: Type inference failed for: r14v170 */
    /* JADX WARN: Type inference failed for: r14v171 */
    /* JADX WARN: Type inference failed for: r14v172 */
    /* JADX WARN: Type inference failed for: r14v19, types: [com.yy.base.memoryrecycle.views.YYTextView] */
    /* JADX WARN: Type inference failed for: r14v21, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r14v52, types: [android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r14v75, types: [com.yy.base.memoryrecycle.views.YYTextView] */
    /* JADX WARN: Type inference failed for: r14v77 */
    /* JADX WARN: Type inference failed for: r14v78 */
    /* JADX WARN: Type inference failed for: r14v79, types: [com.yy.base.memoryrecycle.views.YYTextView] */
    /* JADX WARN: Type inference failed for: r14v81 */
    private final void setupNormalStyle(final BasePostInfo r26) {
        RecycleImageView r3 = this.v;
        if (r3 != null) goto L5;
        Intrinsics.x("moreIv");
        r3 = null;
    L5:
        r3.setOnClickListener(this);
        YYTextView r4 = this.o;
        if (r4 != null) goto L8;
        Intrinsics.x("nickTv");
        r4 = null;
    L8:
        r4.setOnClickListener(this);
        HeadFrameImageView r5 = this.w;
        if (r5 != null) goto L11;
        Intrinsics.x("avatarIv");
        r5 = null;
    L11:
        r5.setOnClickListener(this);
        SVGAImageView r6 = this.x;
        if (r6 != null) goto L14;
        Intrinsics.x("avatarSvga");
        r6 = null;
    L14:
        r6.setOnClickListener(this);
        RecycleImageView r7 = this.y;
        if (r7 != null) goto L17;
        Intrinsics.x("vpt_bbs_logo");
        r7 = null;
    L17:
        r7.setOnClickListener(this);
        RecycleImageView r8 = this.z;
        String r9 = "vipIv";
        if (r8 != null) goto L20;
        Intrinsics.x("vipIv");
        r8 = null;
    L20:
        r8.setOnClickListener(this);
        YYTextView r10 = this.A;
        if (r10 != null) goto L23;
        Intrinsics.x("followTv");
        r10 = null;
    L23:
        com.yy.hiyo.bbs.base.z.b(r10, w0.d(20.0f));
        YYTextView r11 = this.A;
        if (r11 != null) goto L26;
        Intrinsics.x("followTv");
        r11 = null;
    L26:
        r11.setOnClickListener(this);
        YYTextView r12 = this.B;
        if (r12 == null) goto L29;
        r12.setOnClickListener(this);
        Unit r13 = Unit.a;
    L29:
        YYConstraintLayout r14 = this.m;
        if (r14 != null) goto L32;
        Intrinsics.x("userStyleGroup");
        r14 = null;
    L32:
        r14.setOnClickListener(this);
        YYRelativeLayout r15 = this.C;
        if (r15 != null) goto L35;
        Intrinsics.x("rl_digest");
        r15 = null;
    L35:
        r15.setVisibility(8);
        RecycleImageView r16 = this.z;
        if (r16 != null) goto L38;
        Intrinsics.x("vipIv");
        r16 = null;
    L38:
        r16.setVisibility(8);
        HeadFrameImageView r17 = this.w;
        if (r17 != null) goto L41;
        Intrinsics.x("avatarIv");
        r17 = null;
    L41:
        r17.getCircleImageView().setVisibility(0);
        com.yy.base.taskexecutor.u.q(new x(this, r26));
        HeadFrameImageView r18 = this.w;
        if (r18 != null) goto L44;
        Intrinsics.x("avatarIv");
        r18 = null;
    L44:
        String r19 = "";
        r18.setHeadFrame("");
        HeadFrameImageView r20 = this.w;
        if (r20 != null) goto L47;
        Intrinsics.x("avatarIv");
        r20 = null;
    L47:
        Long r21 = r26.getCreatorUid();
        if (r21 == null) goto L50;
        long r110 = r21.longValue();
    L51:
        r20.setUid(r110);
        com.yy.appbase.service.t r22 = (com.yy.appbase.service.t) ServiceManagerProxy.getService(com.yy.appbase.service.t.class);
        if (r22 == null) goto L58;
        Long r23 = r26.getCreatorUid();
        if (r23 == null) goto L56;
        long r111 = r23.longValue();
    L57:
        r22.at(r111, new e(this));
        Unit r24 = Unit.a;
        goto L58
    L56:
        r111 = 0;
    L58:
        BasePostInfo.a r25 = r26.getExtUserData();
        if (r25 != null) goto L61;
    L63:
        boolean r27 = false;
    L65:
        if (r27 == false) goto L81;
        if (Intrinsics.c(this.i, "PostDetailV2") == true) goto L72;
        YYTextView r28 = this.o;
        if (r28 != null) goto L71;
        Intrinsics.x("nickTv");
        r28 = null;
    L71:
        String r29 = com.yy.appbase.util.x.b(r26.getCreatorNick(), 15);
    L76:
        r28.setText(r29);
        YYTextView r30 = this.D;
        if (r30 != null) goto L79;
        Intrinsics.x("newProfileMusic");
        r30 = null;
    L79:
        r30.setVisibility(0);
    L94:
        String r31 = r26.getCreatorCountry();
        if (r31 != null) goto L97;
    L100:
        boolean r32 = true;
    L101:
        String r33 = "ivNationFlag";
        if (r32 == false) goto L107;
        RoundImageView r34 = this.E;
        if (r34 != null) goto L106;
    L105:
        Intrinsics.x("ivNationFlag");
        r34 = null;
    L106:
        r34.setVisibility(8);
    L129:
        if (getAttachPage() != 6) goto L131;
    L145:
        RecycleImageView r35 = this.G;
        if (r35 != null) goto L149;
    L160:
        String r36 = r26.getCid();
        if (r36 != null) goto L163;
    L166:
        boolean r37 = true;
    L167:
        if (r37 == false) goto L179;
        BasePostInfo.a r38 = r26.getExtUserData();
        if (r38 != null) goto L171;
    L173:
        boolean r39 = false;
    L174:
        if (r39 == false) goto L179;
        YYImageView r40 = this.H;
        if (r40 != null) goto L178;
        Intrinsics.x("viewOnline");
        r40 = null;
    L178:
        r40.setVisibility(0);
    L183:
        Integer r41 = r26.getPublishStatus();
        if (r41 != null) goto L187;
    L207:
        if (r41 != null) goto L210;
    L235:
        RecycleImageView r42 = this.I;
        if (r42 != null) goto L238;
        Intrinsics.x("closeIv");
        r42 = null;
    L238:
        r42.setVisibility(8);
        RecycleImageView r43 = this.f913J;
        if (r43 != null) goto L241;
        Intrinsics.x("reloadIv");
        r43 = null;
    L241:
        r43.setVisibility(8);
        RecycleImageView r44 = this.v;
        if (r44 != null) goto L244;
        Intrinsics.x("moreIv");
        r44 = null;
    L244:
        Long r112 = r26.getCreatorUid();
        long r210 = com.yy.appbase.account.b.n();
        if (r112 != null) goto L248;
    L249:
        boolean r113 = true;
    L251:
        if (r113 == false) goto L253;
        int r114 = 0;
    L254:
        r44.setVisibility(r114);
        YYTextView r45 = this.L;
        if (r45 != null) goto L257;
        Intrinsics.x("contentTv");
        r45 = null;
    L257:
        r45.setOnClickListener(null);
        Integer r46 = r26.getCreatorTagBoardRank();
        if (r46 == null) goto L292;
        int r47 = r46.intValue();
        if (r47 <= 0) goto L290;
        YYTextView r115 = this.L;
        if (r115 != null) goto L264;
        Intrinsics.x("contentTv");
        r115 = null;
    L264:
        r115.setText(x0.l(R.string.title_top_influence, new Object[]{Integer.valueOf(r47)}));
        YYTextView r48 = this.L;
        if (r48 != null) goto L267;
        Intrinsics.x("contentTv");
        r48 = null;
    L267:
        r48.setTextColor(com.yy.base.utils.i.e("#ffb802"));
        Drawable r49 = x0.e(R.drawable.icon_post_recommend);
        r49.setBounds(0, 0, w0.d(10.0f), w0.d(10.0f));
        YYTextView r50 = this.L;
        if (r50 != null) goto L270;
        Intrinsics.x("contentTv");
        r50 = null;
    L270:
        r50.setCompoundDrawables(r49, null, null, null);
        YYTextView r51 = this.L;
        if (r51 != null) goto L273;
        Intrinsics.x("contentTv");
        r51 = null;
    L273:
        r51.setCompoundDrawablePadding(w0.d(2.0f));
        YYTextView r52 = this.L;
        if (r52 != null) goto L276;
        Intrinsics.x("contentTv");
        r52 = null;
    L276:
        YYTextView r53 = this.L;
        if (r53 != null) goto L279;
        Intrinsics.x("contentTv");
        r53 = null;
    L279:
        CharSequence r54 = r53.getText();
        if (r54 != null) goto L282;
    L285:
        boolean r55 = true;
    L286:
        if (r55 == false) goto L288;
        int r56 = 8;
    L289:
        r52.setVisibility(r56);
        boolean r57 = true;
    L291:
        Unit r58 = Unit.a;
    L293:
        if (r57 == false) goto L295;
    L359:
        r9 = "vipIv";
        boolean r59 = false;
    L360:
        if (r57 == true) goto L418;
        if (r59 == true) goto L418;
        YYTextView r60 = this.L;
        if (r60 != null) goto L365;
        Intrinsics.x("contentTv");
        r60 = null;
    L365:
        r60.setTextColor(com.yy.base.utils.i.e("#999999"));
        if (com.yy.base.utils.r.e(r26.getLocation()) == true) goto L413;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r61 = getMViewEventListener();
        if (r61 != null) goto L370;
    L372:
        boolean r62 = false;
    L373:
        if (r62 == true) goto L413;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_location_enter_show").p("tagId", r26.getListTopicId()).p("post_id", r26.getPostId()).p("token", r26.getToken()).p("location_name", r26.getLocation()));
        Drawable r63 = x0.e(R.drawable.icon_bbs_location_grey);
        Intrinsics.checkNotNullExpressionValue(r63, "getDrawable(R.drawable.icon_bbs_location_grey)");
        r63.setBounds(0, w0.d(0.8f), w0.d(10.0f), w0.d(10.8f));
        if (r26.getCanJumpToLocation() == false) goto L390;
        YYTextView r64 = this.L;
        if (r64 != null) goto L380;
        Intrinsics.x("contentTv");
        r64 = null;
    L380:
        r64.setText(String.valueOf(r26.getLocation()));
        Drawable r65 = x0.e(R.drawable.icon_bbs_jiantou);
        r65.setBounds(0, w0.d(0.8f), w0.d(7.0f), w0.d(7.8f));
        YYTextView r66 = this.L;
        if (r66 != null) goto L383;
        Intrinsics.x("contentTv");
        r66 = null;
    L383:
        r66.setCompoundDrawables(r63, null, r65, null);
        YYTextView r67 = this.L;
        if (r67 != null) goto L386;
        Intrinsics.x("contentTv");
        r67 = null;
    L386:
        r67.setCompoundDrawablePadding(w0.d(1.0f));
        YYTextView r68 = this.L;
        if (r68 != null) goto L389;
        Intrinsics.x("contentTv");
        r68 = null;
    L389:
        r68.setOnClickListener(this);
    L397:
        YYTextView r69 = this.L;
        if (r69 != null) goto L400;
        Intrinsics.x("contentTv");
        r69 = null;
    L400:
        YYTextView r70 = this.L;
        if (r70 != null) goto L403;
        Intrinsics.x("contentTv");
        r70 = null;
    L403:
        CharSequence r71 = r70.getText();
        if (r71 != null) goto L406;
    L409:
        boolean r72 = true;
    L410:
        if (r72 == true) goto L416;
        int r73 = 0;
    L417:
        r69.setVisibility(r73);
    L416:
        r73 = 8;
        goto L417
    L406:
        if (r71.length() == 0) goto L409;
        r72 = false;
        goto L410
    L390:
        YYTextView r74 = this.L;
        if (r74 != null) goto L393;
        Intrinsics.x("contentTv");
        r74 = null;
    L393:
        r74.setText(String.valueOf(r26.getLocation()));
        YYTextView r75 = this.L;
        if (r75 != null) goto L396;
        Intrinsics.x("contentTv");
        r75 = null;
    L396:
        r75.setCompoundDrawables(r63, null, null, null);
        goto L397
    L370:
        if (r61.Md() != 32) goto L372;
        r62 = true;
    L413:
        r69 = this.L;
        if (r69 != null) goto L416;
        Intrinsics.x("contentTv");
        r69 = null;
    L418:
        YYTextView r76 = this.M;
        if (r76 != null) goto L421;
        Intrinsics.x("secondCategoryTv");
        r76 = null;
    L421:
        r0(r76, r26);
        int r77 = r26.getVisibility();
        if (r77 != 1) goto L424;
        Drawable r78 = x0.e(R.drawable.icon_publish_just_me);
        r78.setBounds(0, 0, w0.d(12.0f), w0.d(12.0f));
        r78.setAlpha(153);
        YYTextView r116 = this.K;
        if (r116 != null) goto L447;
        Intrinsics.x("timeTv");
        Drawable r79 = null;
        r116 = null;
    L448:
        r116.setCompoundDrawables(r78, r79, r79, r79);
        Unit r80 = Unit.a;
    L449:
        BasePostInfo.a r81 = r26.getExtUserData();
        YYTextView r117 = this.D;
        Object r118 = r117;
        Object r119 = r117;
        if (r81 != null) goto L455;
        if (r117 != null) goto L453;
        Intrinsics.x("newProfileMusic");
        r118 = r79;
    L453:
        int r82 = 8;
        ?? r120 = r118;
    L454:
        r120.setVisibility(r82);
        YYTextView r121 = this.D;
        ?? r122 = r121;
        if (r121 != null) goto L464;
        Intrinsics.x("newProfileMusic");
        r122 = r79;
    L464:
        if (r122.getVisibility() != 0) goto L472;
        RecycleImageView r123 = this.y;
        ?? r124 = r123;
        if (r123 != null) goto L468;
        Intrinsics.x("vpt_bbs_logo");
        r124 = r79;
    L468:
        int r83 = 8;
        r124.setVisibility(8);
        RecycleImageView r125 = this.z;
        ?? r126 = r125;
        if (r125 != null) goto L471;
        Intrinsics.x(r9);
        r126 = r79;
    L471:
        r126.setVisibility(8);
    L474:
        if (getAttachPage() != r83) goto L484;
        YYTextView r127 = this.A;
        ?? r128 = r127;
        if (r127 != null) goto L478;
        Intrinsics.x("followTv");
        r128 = r79;
    L478:
        r128.setVisibility(r83);
        YYTextView r129 = this.p;
        ?? r130 = r129;
        if (r129 != null) goto L481;
    L480:
        Intrinsics.x("dianTv");
        r130 = r79;
    L481:
        r130.setVisibility(r83);
    L482:
        r33 = "ivNationFlag";
    L594:
        BasePostInfo r84 = this.b;
        if (r84 == null) goto L600;
        Long r85 = r84.getCreatorUid();
        if (r85 == null) goto L600;
        c0(r85.longValue());
    L600:
        if (TextUtils.isEmpty(this.i) == true) goto L721;
        if (v0() == false) goto L721;
        YYTextView r131 = this.A;
        if (r131 != null) goto L606;
        Intrinsics.x("followTv");
        int r86 = 8;
        r131 = null;
    L607:
        r131.setVisibility(r86);
        YYTextView r132 = this.p;
        if (r132 != null) goto L610;
        Intrinsics.x("dianTv");
        r132 = null;
    L610:
        r132.setVisibility(r86);
        YYLinearLayout r87 = this.N;
        if (r87 == null) goto L614;
        r87.setVisibility(0);
    L614:
        YYLinearLayout r133 = this.O;
        if (r133 != null) goto L617;
        Intrinsics.x("llSexAge");
        r133 = null;
    L617:
        r133.setVisibility(0);
        YYTextView r134 = this.p;
        if (r134 != null) goto L620;
        Intrinsics.x("dianTv");
        int r88 = 8;
        r134 = null;
    L621:
        r134.setVisibility(r88);
        YYTextView r135 = this.A;
        if (r135 != null) goto L624;
        Intrinsics.x("followTv");
        r135 = null;
    L624:
        r135.setVisibility(r88);
        RecycleImageView r136 = this.v;
        if (r136 != null) goto L627;
        Intrinsics.x("moreIv");
        r136 = null;
    L627:
        r136.setVisibility(r88);
        RoundImageView r137 = this.E;
        if (r137 != null) goto L630;
        Intrinsics.x(r33);
        r137 = null;
    L630:
        r137.setVisibility(r88);
        YYLinearLayout r138 = this.O;
        if (r138 != null) goto L633;
        Intrinsics.x("llSexAge");
        r138 = null;
    L633:
        r138.setBackgroundResource(0);
        YYTextView r139 = this.q;
        if (r139 != null) goto L636;
        Intrinsics.x("tvAge");
        r139 = null;
    L636:
        r139.setText(String.valueOf(com.yy.base.utils.m.e(r26.getCreatorBirthday())));
        Integer r89 = r26.getCreatorSex();
        int r90 = UserInfoKS.MALE;
        if (r89 != null) goto L640;
    L645:
        RecycleImageView r140 = this.P;
        if (r140 != null) goto L648;
        Intrinsics.x("ivSex");
        r140 = null;
    L648:
        int r91 = R.drawable.women;
    L649:
        r140.setImageDrawable(x0.e(r91));
        YYTextView r92 = this.s;
        if (r92 == null) goto L653;
        r92.setVisibility(0);
    L653:
        YYTextView r141 = this.q;
        if (r141 != null) goto L656;
        Intrinsics.x("tvAge");
        r141 = null;
    L656:
        r141.setVisibility(0);
        YYTextView r93 = this.r;
        if (r93 == null) goto L660;
        r93.setVisibility(0);
    L660:
        YYTextView r142 = this.L;
        if (r142 != null) goto L663;
        Intrinsics.x("contentTv");
        int r94 = 8;
        r142 = null;
    L664:
        r142.setVisibility(r94);
        final Long r95 = r26.getCreatorUid();
        if (r95 == null) goto L696;
        long r96 = r95.longValue();
        com.yy.appbase.service.c0 r97 = ServiceManagerProxy.d();
        if (r97 == null) goto L671;
        com.yy.hiyo.relation.base.a r98 = (com.yy.hiyo.relation.base.a) r97.U(com.yy.hiyo.relation.base.a.class);
        if (r98 == null) goto L671;
        RelationInfo r143 = r98.zE(r96);
    L672:
        if (r143 != null) goto L674;
    L676:
        boolean r99 = false;
    L677:
        YYLinearLayout r100 = this.Q;
        if (r99 == false) goto L686;
        if (r100 == null) goto L682;
        r100.setVisibility(8);
    L682:
        YYRelativeLayout r101 = this.R;
        if (r101 == null) goto L693;
        r101.setVisibility(0);
    L693:
        YYLinearLayout r102 = this.Q;
        if (r102 == null) goto L696;
        r102.setOnClickListener(new y(this, r95));
        goto L696
    L686:
        if (r100 == null) goto L689;
        r100.setVisibility(0);
    L689:
        YYRelativeLayout r103 = this.R;
        if (r103 == null) goto L693;
        r103.setVisibility(8);
        goto L693
    L674:
        if (r143.isFollow() != true) goto L676;
        r99 = true;
    L671:
        r143 = null;
    L696:
        RecycleImageView r144 = this.z;
        if (r144 != null) goto L699;
        Intrinsics.x(r9);
        int r104 = 8;
        r144 = null;
    L700:
        r144.setVisibility(r104);
        YYTextView r145 = this.D;
        if (r145 != null) goto L703;
        Intrinsics.x("newProfileMusic");
        r145 = null;
    L703:
        r145.setVisibility(r104);
        BasePostInfo r105 = this.b;
        if (r105 == null) goto L708;
        Long r106 = r105.getCreatorUid();
        if (r106 == null) goto L708;
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(r106.longValue(), new f(this));
    L708:
        YYRelativeLayout r107 = this.R;
        if (r107 == null) goto L711;
        r107.setOnClickListener(new z(this));
    L711:
        long r108 = com.yy.appbase.account.b.n();
        Long r109 = r26.getCreatorUid();
        if (r109 == null) goto L721;
        if (r108 != r109.longValue()) goto L721;
        YYRelativeLayout r146 = this.S;
        if (r146 == null) goto L721;
        r146.setVisibility(8);
        goto L721
    L699:
        r104 = 8;
        goto L700
    L663:
        r94 = 8;
        goto L664
    L640:
        if (r89.intValue() != r90) goto L645;
        r140 = this.P;
        if (r140 != null) goto L644;
        Intrinsics.x("ivSex");
        r140 = null;
    L644:
        r91 = R.drawable.man;
        goto L649
    L620:
        r88 = 8;
        goto L621
    L606:
        r86 = 8;
    L721:
        if (v0() == true) goto L828;
        YYLinearLayout r147 = this.T;
        if (r147 == null) goto L725;
        r147.setOnClickListener(new a0(this, r26));
    L725:
        YYTextView r148 = this.A;
        if (r148 != null) goto L728;
        Intrinsics.x("followTv");
        int r149 = 8;
        r148 = null;
    L729:
        r148.setVisibility(r149);
        YYTextView r150 = this.p;
        if (r150 != null) goto L732;
        Intrinsics.x("dianTv");
        r150 = null;
    L732:
        r150.setVisibility(r149);
        if (getAttachPage() != r149) goto L735;
    L816:
        boolean r151 = true;
        YYLinearLayout r2 = this.T;
        if (r2 == null) goto L820;
        r2.setVisibility(r149);
    L820:
        YYTextView r152 = this.K;
        if (r152 != null) goto L823;
        Intrinsics.x("timeTv");
        r152 = null;
    L823:
        r152.setVisibility(0);
        YYTextView r153 = this.K;
        if (r153 != null) goto L826;
        Intrinsics.x("timeTv");
        YYTextView r154 = null;
    L827:
        r154.setText(com.yy.hiyo.bbs.base.f.a.b(r26.getModifyTime()));
    L829:
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r155 = getMViewEventListener();
        if (r155 != null) goto L832;
    L834:
        r151 = false;
    L835:
        if (r151 == false) goto L860;
        YYLinearLayout r156 = this.i0;
        if (r156 == null) goto L840;
        r156.setVisibility(0);
    L840:
        YYTextView r157 = this.j0;
        if (r157 == null) goto L844;
        r157.setText(String.valueOf(com.yy.base.utils.m.e(r26.getCreatorBirthday())));
    L844:
        Integer r158 = r26.getCreatorSex();
        int r159 = UserInfoKS.MALE;
        if (r158 != null) goto L848;
    L853:
        RecycleImageView r160 = this.k0;
        if (r160 == null) goto L856;
        int r161 = R.drawable.women;
    L852:
        r160.setImageDrawable(x0.e(r161));
    L856:
        YYTextView r162 = this.l0;
        if (r162 == null) goto L864;
        r162.setText(" | " + i0.a.a(r26.getCreatorBirthday()));
    L864:
        B0();
        return;
    L848:
        if (r158.intValue() != r159) goto L853;
        r160 = this.k0;
        if (r160 == null) goto L856;
        r161 = R.drawable.man;
        goto L852
    L860:
        YYLinearLayout r1 = this.i0;
        if (r1 == null) goto L864;
        r1.setVisibility(8);
        goto L864
    L832:
        if (r155.Md() != 32) goto L834;
    L826:
        r154 = r153;
        goto L827
    L735:
        if (getAttachPage() != 10) goto L737;
    L815:
        r149 = 8;
        goto L816
    L737:
        if (getAttachPage() == 4) goto L815;
        YYTextView r163 = this.K;
        if (r163 != null) goto L742;
        Intrinsics.x("timeTv");
        int r164 = 8;
        r163 = null;
    L743:
        r163.setVisibility(r164);
        if (com.yy.base.utils.r.e(this.i) == false) goto L746;
    L751:
        BasePostInfo r165 = this.b;
        if (r165 == null) goto L759;
        Long r166 = r165.getCreatorUid();
        long r167 = com.yy.appbase.account.b.n();
        if (r166 == null) goto L759;
        if (r166.longValue() != r167) goto L759;
        boolean r168 = true;
    L760:
        if (r168 == true) goto L811;
        BasePostInfo r169 = this.b;
        if (r169 == null) goto L828;
        Long r170 = r169.getCreatorUid();
        if (r170 == null) goto L828;
        long r171 = r170.longValue();
        com.yy.appbase.service.c0 r172 = ServiceManagerProxy.d();
        if (r172 == null) goto L770;
        com.yy.hiyo.relation.base.a r173 = (com.yy.hiyo.relation.base.a) r172.U(com.yy.hiyo.relation.base.a.class);
        if (r173 == null) goto L770;
        RelationInfo r174 = r173.zE(r171);
    L771:
        if (r174 == null) goto L775;
        r151 = true;
        if (r174.isFollow() != true) goto L776;
        boolean r175 = true;
    L777:
        if (r175 == false) goto L793;
        YYLinearLayout r176 = this.T;
        if (r176 == null) goto L781;
        r176.setBackgroundResource(R.drawable.bg_newfollowed);
    L781:
        YYImageView r177 = this.U;
        if (r177 == null) goto L785;
        r177.setVisibility(8);
    L785:
        YYTextView r178 = this.V;
        if (r178 == null) goto L789;
        r178.setText(getContext().getString(R.string.title_followed));
    L789:
        YYTextView r179 = this.V;
        if (r179 == null) goto L807;
        String r180 = "#333333";
    L792:
        r179.setTextColor(com.yy.base.utils.i.e(r180));
    L807:
        YYLinearLayout r181 = this.T;
        if (r181 == null) goto L829;
        r181.setVisibility(0);
        goto L829
    L793:
        YYLinearLayout r182 = this.T;
        if (r182 == null) goto L796;
        r182.setBackgroundResource(R.drawable.bg_newfollow);
    L796:
        YYImageView r183 = this.U;
        if (r183 == null) goto L800;
        r183.setVisibility(0);
    L800:
        YYTextView r184 = this.V;
        if (r184 == null) goto L804;
        r184.setText(getContext().getString(R.string.title_follow));
    L804:
        r179 = this.V;
        if (r179 == null) goto L807;
        r180 = "#FFC102";
    L776:
        r175 = false;
        goto L777
    L775:
        r151 = true;
    L770:
        r174 = null;
        goto L771
    L811:
        r151 = true;
        YYLinearLayout r185 = this.T;
        if (r185 == null) goto L829;
        r185.setVisibility(8);
    L759:
        r168 = false;
        goto L760
    L746:
        if (v0() == false) goto L751;
        YYLinearLayout r186 = this.T;
        if (r186 == null) goto L828;
        r186.setVisibility(r164);
        goto L828
    L742:
        r164 = 8;
        goto L743
    L728:
        r149 = 8;
    L828:
        r151 = true;
        goto L829
    L484:
        if (getAttachPage() != 10) goto L486;
    L542:
        r33 = "ivNationFlag";
        long r187 = com.yy.appbase.account.b.n();
        Long r188 = r26.getCreatorUid();
        if (r188 != null) goto L546;
    L555:
        YYTextView r189 = this.A;
        if (r189 != null) goto L558;
        Intrinsics.x("followTv");
        r189 = null;
    L558:
        r189.setVisibility(0);
        YYTextView r190 = this.p;
        if (r190 != null) goto L561;
        Intrinsics.x("dianTv");
        r190 = null;
    L561:
        r190.setVisibility(0);
        Long r191 = r26.getCreatorUid();
        if (r191 == null) goto L589;
        r191.longValue();
        com.yy.appbase.service.c0 r192 = ServiceManagerProxy.d();
        if (r192 == null) goto L568;
        com.yy.hiyo.relation.base.a r193 = (com.yy.hiyo.relation.base.a) r192.U(com.yy.hiyo.relation.base.a.class);
        if (r193 == null) goto L568;
        RelationInfo r194 = r193.zE(r191.longValue());
    L569:
        if (r194 != null) goto L571;
    L573:
        boolean r195 = false;
    L574:
        YYTextView r196 = this.A;
        if (r195 == false) goto L583;
        if (r196 != null) goto L578;
        Intrinsics.x("followTv");
        int r197 = 8;
        r196 = null;
    L579:
        r196.setVisibility(r197);
        YYTextView r198 = this.p;
        if (r198 != null) goto L582;
        Intrinsics.x("dianTv");
        r198 = null;
    L582:
        r198.setVisibility(r197);
        goto L589
    L578:
        r197 = 8;
        goto L579
    L583:
        if (r196 != null) goto L585;
        Intrinsics.x("followTv");
        r196 = null;
    L585:
        r196.setText(getContext().getString(R.string.title_follow));
        YYTextView r199 = this.A;
        if (r199 != null) goto L588;
        Intrinsics.x("followTv");
        r199 = null;
    L588:
        r199.setTextColor(com.yy.base.utils.i.e("#FFC102"));
        goto L589
    L571:
        if (r194.isFollow() != true) goto L573;
        r195 = true;
    L568:
        r194 = null;
    L589:
        YYTextView r1100 = this.A;
        if (r1100 != null) goto L592;
        Intrinsics.x("followTv");
        int r200 = 1;
        r1100 = null;
    L593:
        r1100.setTypeface(Typeface.defaultFromStyle(r200));
        goto L594
    L592:
        r200 = 1;
        goto L593
    L546:
        if (r187 != r188.longValue()) goto L555;
        YYTextView r1101 = this.A;
        if (r1101 != null) goto L550;
        Intrinsics.x("followTv");
        int r201 = 8;
        r1101 = null;
    L551:
        r1101.setVisibility(r201);
        YYTextView r1102 = this.p;
        if (r1102 != null) goto L554;
        Intrinsics.x("dianTv");
        r1102 = null;
    L554:
        r1102.setVisibility(r201);
        goto L594
    L550:
        r201 = 8;
        goto L551
    L486:
        if (getAttachPage() == 4) goto L542;
        boolean r202 = r();
        YYTextView r1103 = this.A;
        ?? r1104 = r1103;
        ?? r1105 = r1103;
        if (r202 == false) goto L495;
        if (r1103 != null) goto L492;
        Intrinsics.x("followTv");
        r1104 = r79;
    L492:
        r83 = 8;
        r1104.setVisibility(8);
        YYTextView r1106 = this.p;
        r130 = r1106;
        if (r1106 != null) goto L481;
    L495:
        if (r1103 != null) goto L497;
        Intrinsics.x("followTv");
        r1105 = r79;
    L497:
        r1105.setTypeface(Typeface.defaultFromStyle(1));
        long r1107 = com.yy.appbase.account.b.n();
        Long r203 = r26.getCreatorUid();
        if (r203 != null) goto L501;
    L508:
        Long r204 = r26.getCreatorUid();
        if (r204 == null) goto L482;
        r204.longValue();
        com.yy.appbase.service.c0 r205 = ServiceManagerProxy.d();
        if (r205 == null) goto L515;
        com.yy.hiyo.relation.base.a r206 = (com.yy.hiyo.relation.base.a) r205.U(com.yy.hiyo.relation.base.a.class);
        if (r206 == null) goto L515;
        RelationInfo r1108 = r206.zE(r204.longValue());
    L516:
        if (r1108 != null) goto L518;
    L520:
        boolean r207 = false;
    L521:
        YYTextView r1109 = this.A;
        if (r207 == false) goto L529;
        if (r1109 != null) goto L525;
        Intrinsics.x("followTv");
        r1109 = null;
    L525:
        r1109.setText(getContext().getString(R.string.title_followed));
        YYTextView r1110 = this.A;
        if (r1110 != null) goto L528;
        Intrinsics.x("followTv");
        r1110 = null;
    L528:
        String r208 = "#999999";
    L535:
        r1110.setTextColor(com.yy.base.utils.i.e(r208));
        YYTextView r1111 = this.A;
        if (r1111 != null) goto L538;
        Intrinsics.x("followTv");
        r1111 = null;
    L538:
        r1111.setVisibility(0);
        YYTextView r1112 = this.p;
        if (r1112 != null) goto L541;
        Intrinsics.x("dianTv");
        r1112 = null;
    L541:
        r1112.setVisibility(0);
        goto L594
    L529:
        if (r1109 != null) goto L531;
        Intrinsics.x("followTv");
        r1109 = null;
    L531:
        r1109.setText(getContext().getString(R.string.title_follow));
        r1110 = this.A;
        if (r1110 != null) goto L534;
        Intrinsics.x("followTv");
        r1110 = null;
    L534:
        r208 = "#FFC102";
        goto L535
    L518:
        if (r1108.isFollow() != true) goto L520;
        r207 = true;
    L515:
        r1108 = null;
        goto L516
    L501:
        if (r1107 != r203.longValue()) goto L508;
        YYTextView r1113 = this.A;
        ?? r1114 = r1113;
        if (r1113 != null) goto L505;
        Intrinsics.x("followTv");
        r1114 = r79;
    L505:
        r83 = 8;
        r1114.setVisibility(8);
        YYTextView r1115 = this.p;
        r130 = r1115;
        if (r1115 != null) goto L481;
    L472:
        r83 = 8;
        goto L474
    L455:
        if (r117 != null) goto L457;
        Intrinsics.x("newProfileMusic");
        r119 = r79;
    L457:
        BasePostInfo.a r209 = r26.getExtUserData();
        Intrinsics.e(r209);
        r118 = r119;
        if (r209.b() == false) goto L453;
        r82 = 0;
        r120 = r119;
        goto L454
    L447:
        r79 = null;
        goto L448
    L424:
        if (r77 != 2) goto L426;
        Drawable r211 = x0.e(R.drawable.icon_publish_sync_fans);
        r211.setBounds(0, 0, w0.d(12.0f), w0.d(12.0f));
        r211.setAlpha(153);
        YYTextView r212 = this.K;
        if (r212 != null) goto L442;
        Intrinsics.x("timeTv");
        r212 = null;
    L442:
        r212.setCompoundDrawables(r211, null, null, null);
    L443:
        Unit r213 = Unit.a;
        r79 = null;
        goto L449
    L426:
        if (r77 != 3) goto L428;
        r211 = x0.e(R.drawable.icon_publish_sync_friend);
        r211.setBounds(0, 0, w0.d(12.0f), w0.d(12.0f));
        r211.setAlpha(153);
        r212 = this.K;
        if (r212 != null) goto L442;
        Intrinsics.x("timeTv");
        r212 = null;
        goto L442
    L428:
        if (r77 == 4) goto L433;
        YYTextView r214 = this.K;
        if (r214 != null) goto L432;
        Intrinsics.x("timeTv");
        r214 = null;
    L432:
        r214.setCompoundDrawables(null, null, null, null);
        goto L443
    L433:
        r211 = x0.e(R.drawable.icon_publish_sync_group);
        r211.setBounds(0, 0, w0.d(12.0f), w0.d(12.0f));
        r211.setAlpha(153);
        r212 = this.K;
        if (r212 != null) goto L442;
        Intrinsics.x("timeTv");
        r212 = null;
        goto L442
    L295:
        if (getAttachPage() != 2) goto L359;
        Long r215 = r26.getCreatorUid();
        long r216 = com.yy.appbase.account.b.n();
        if (r215 != null) goto L300;
    L301:
        com.yy.appbase.unifyconfig.config.a r217 = UnifyConfig.INSTANCE.getConfigData(BssCode.BBS_POST_CONFIG);
        if ((r217 instanceof o0) == false) goto L359;
        o0 r218 = (o0) r217;
        p0 r1116 = r218.a();
        if (r1116 == null) goto L310;
        String r1117 = r1116.c();
        if (r1117 == null) goto L310;
        r19 = r1117;
    L310:
        if (com.yy.base.utils.r.e(r19) == true) goto L359;
        Long r1118 = r26.getCreatorUid();
        if (r1118 == null) goto L359;
        r1118.longValue();
        com.yy.appbase.service.c0 r1119 = ServiceManagerProxy.d();
        if (r1119 == null) goto L318;
        com.yy.hiyo.relation.base.a r1120 = (com.yy.hiyo.relation.base.a) r1119.U(com.yy.hiyo.relation.base.a.class);
        if (r1120 == null) goto L318;
        RelationInfo r219 = r1120.zE(r1118.longValue());
    L319:
        if (r219 == null) goto L321;
        Relation r220 = r219.getRelation();
    L323:
        if (r220 != Relation.NONE) goto L357;
        YYTextView r221 = this.L;
        if (r221 != null) goto L327;
        Intrinsics.x("contentTv");
        r221 = null;
    L327:
        p0 r222 = r218.a();
        if (r222 == null) goto L330;
        String r223 = r222.c();
    L331:
        r221.setText(r223);
        YYTextView r224 = this.L;
        if (r224 != null) goto L334;
        Intrinsics.x("contentTv");
        r224 = null;
    L334:
        r224.setTextColor(com.yy.base.utils.i.e("#ffb802"));
        Drawable r225 = x0.e(R.drawable.icon_post_recommend);
        r225.setBounds(0, 0, w0.d(10.0f), w0.d(10.0f));
        YYTextView r226 = this.L;
        if (r226 != null) goto L337;
        Intrinsics.x("contentTv");
        r226 = null;
    L337:
        r226.setCompoundDrawables(r225, null, null, null);
        YYTextView r227 = this.L;
        if (r227 != null) goto L340;
        Intrinsics.x("contentTv");
        r227 = null;
    L340:
        r227.setCompoundDrawablePadding(w0.d(2.0f));
        YYTextView r228 = this.L;
        if (r228 != null) goto L343;
        Intrinsics.x("contentTv");
        r228 = null;
    L343:
        YYTextView r229 = this.L;
        if (r229 != null) goto L346;
        Intrinsics.x("contentTv");
        r229 = null;
    L346:
        CharSequence r230 = r229.getText();
        if (r230 != null) goto L349;
    L352:
        boolean r231 = true;
    L353:
        if (r231 == false) goto L355;
        int r232 = 8;
    L356:
        r228.setVisibility(r232);
        r59 = true;
    L358:
        Unit r233 = Unit.a;
        goto L360
    L355:
        r232 = 0;
        goto L356
    L349:
        if (r230.length() == 0) goto L352;
        r231 = false;
        goto L353
    L330:
        r223 = null;
        goto L331
    L357:
        r59 = false;
        goto L358
    L321:
        r220 = null;
    L318:
        r219 = null;
        goto L319
    L300:
        if (r215.longValue() == r216) goto L359;
    L288:
        r56 = 0;
        goto L289
    L282:
        if (r54.length() == 0) goto L285;
        r55 = false;
        goto L286
    L290:
        r57 = false;
        goto L291
    L292:
        r57 = false;
        goto L293
    L253:
        r114 = 8;
        goto L254
    L248:
        if (r112.longValue() != r210) goto L249;
        r113 = false;
        goto L251
    L210:
        if (r41.intValue() != 2) goto L235;
        RecycleImageView r234 = this.I;
        if (r234 != null) goto L214;
        Intrinsics.x("closeIv");
        r234 = null;
    L214:
        r234.setVisibility(0);
        RecycleImageView r235 = this.f913J;
        if (r235 != null) goto L217;
        Intrinsics.x("reloadIv");
        r235 = null;
    L217:
        r235.setVisibility(0);
        YYTextView r236 = this.K;
        if (r236 != null) goto L220;
        Intrinsics.x("timeTv");
        r236 = null;
    L220:
        r236.setVisibility(8);
        RecycleImageView r237 = this.v;
        if (r237 != null) goto L223;
        Intrinsics.x("moreIv");
        r237 = null;
    L223:
        r237.setVisibility(8);
        RecycleImageView r238 = this.I;
        if (r238 != null) goto L226;
        Intrinsics.x("closeIv");
        r238 = null;
    L226:
        r238.setOnClickListener(this);
        RecycleImageView r239 = this.f913J;
        if (r239 != null) goto L229;
        Intrinsics.x("reloadIv");
        r239 = null;
    L229:
        r239.setOnClickListener(this);
        YYTextView r240 = this.L;
        if (r240 != null) goto L232;
        Intrinsics.x("contentTv");
        r240 = null;
    L232:
        r240.setText(x0.k(R.string.tips_post_publish_status_fail));
        YYTextView r241 = this.L;
        if (r241 == null) goto L205;
    L206:
        r241.setVisibility(0);
        r9 = "vipIv";
    L205:
        Intrinsics.x("contentTv");
        r241 = null;
        goto L206
    L187:
        if (r41.intValue() != 1) goto L207;
        RecycleImageView r242 = this.I;
        if (r242 != null) goto L191;
        Intrinsics.x("closeIv");
        r242 = null;
    L191:
        r242.setVisibility(8);
        RecycleImageView r243 = this.f913J;
        if (r243 != null) goto L194;
        Intrinsics.x("reloadIv");
        r243 = null;
    L194:
        r243.setVisibility(8);
        YYTextView r244 = this.K;
        if (r244 != null) goto L197;
        Intrinsics.x("timeTv");
        r244 = null;
    L197:
        r244.setVisibility(8);
        RecycleImageView r245 = this.v;
        if (r245 != null) goto L200;
        Intrinsics.x("moreIv");
        r245 = null;
    L200:
        r245.setVisibility(8);
        YYTextView r246 = this.L;
        if (r246 != null) goto L203;
        Intrinsics.x("contentTv");
        r246 = null;
    L203:
        r246.setText(x0.k(R.string.tips_post_publish_status_sending));
        r241 = this.L;
        if (r241 != null) goto L206;
    L171:
        if (r38.a() != true) goto L173;
        r39 = true;
    L179:
        YYImageView r247 = this.H;
        if (r247 != null) goto L182;
        Intrinsics.x("viewOnline");
        r247 = null;
    L182:
        r247.setVisibility(8);
        goto L183
    L163:
        if (r36.length() == 0) goto L166;
        r37 = false;
        goto L167
    L149:
        if (r() == true) goto L158;
        BasePostInfo.b r248 = r26.getExtData();
        if (r248 != null) goto L153;
    L155:
        boolean r249 = false;
    L156:
        if (r249 == false) goto L158;
    L157:
        int r250 = 0;
    L159:
        r35.setVisibility(r250);
        goto L160
    L153:
        if (r248.d() != true) goto L155;
        r249 = true;
    L158:
        r250 = 8;
        goto L159
    L131:
        if (getAttachPage() == 21) goto L145;
        r35 = this.F;
        if (r35 != null) goto L136;
        Intrinsics.x("ivTop");
        r35 = null;
    L136:
        if (r() == true) goto L158;
        BasePostInfo.b r251 = r26.getExtData();
        if (r251 != null) goto L140;
    L142:
        boolean r252 = false;
    L143:
        if (r252 == false) goto L158;
    L140:
        if (r251.g() != true) goto L142;
        r252 = true;
        goto L143
    L107:
        GlobalNationManager r253 = GlobalNationManager.a;
        String r1121 = r26.getCreatorCountry();
        if (r1121 != null) goto L110;
        r1121 = "";
    L110:
        String r254 = r253.j(r1121);
        if (r254 != null) goto L113;
    L116:
        boolean r1122 = true;
    L117:
        if (r1122 == false) goto L121;
        r34 = this.E;
        if (r34 != null) goto L106;
    L121:
        RoundImageView r1123 = this.E;
        if (r1123 != null) goto L124;
        Intrinsics.x("ivNationFlag");
        r1123 = null;
    L124:
        r1123.setVisibility(0);
        String r255 = r254 + x1.v(w0.d(18.0f), w0.d(12.0f), true);
        RoundImageView r256 = this.E;
        if (r256 != null) goto L127;
        Intrinsics.x("ivNationFlag");
        r256 = null;
    L127:
        com.yy.base.imageloader.g.Q(r256, r255);
        goto L129
    L113:
        if (kotlin.text.h.C(r254) == true) goto L116;
        r1122 = false;
        goto L117
    L97:
        if (kotlin.text.h.C(r31) == true) goto L100;
        r32 = false;
        goto L101
    L72:
        r28 = this.o;
        if (r28 != null) goto L75;
        Intrinsics.x("nickTv");
        r28 = null;
    L75:
        r29 = r26.getCreatorNick();
        goto L76
    L81:
        if (Intrinsics.c(this.i, "PostDetailV2") == true) goto L86;
        YYTextView r257 = this.o;
        if (r257 != null) goto L85;
        Intrinsics.x("nickTv");
        r257 = null;
    L85:
        String r258 = com.yy.appbase.util.x.b(r26.getCreatorNick(), 20);
    L90:
        r257.setText(r258);
        YYTextView r259 = this.D;
        if (r259 != null) goto L93;
        Intrinsics.x("newProfileMusic");
        r259 = null;
    L93:
        r259.setVisibility(8);
        goto L94
    L86:
        r257 = this.o;
        if (r257 != null) goto L89;
        Intrinsics.x("nickTv");
        r257 = null;
    L89:
        r258 = r26.getCreatorNick();
        goto L90
    L61:
        if (r25.b() != true) goto L63;
        r27 = true;
        goto L65
    L50:
        r110 = 0;
        goto L51
    }

    public static /* synthetic */ void u(TopView r0) {
        A0(r0);
    }

    private static final void u0(TopView r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.bbs.bussiness.post.postdetail.j.e0 = r1.getHeight();
    }

    private final boolean v0() {
        if (Intrinsics.c(this.i, "PostDetail") == false) goto L5;
    L8:
        return true;
    L5:
        if (Intrinsics.c(this.i, "PostDetailV2") == true) goto L8;
        return false;
    }

    private final boolean w0() {
        return com.yy.appbase.util.u.j(this);
    }

    private final void y0(Long r5) {
        if (r5 != null) goto L4;
        return;
    L4:
        Bundle r0 = new Bundle();
        Message r1 = Message.obtain();
        r1.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        r0.putLong("target_uid", r5.longValue());
        r0.putSerializable("im_post", this.b);
        r1.setData(r0);
        com.yy.framework.core.v.r().n(r1);
    }

    public static /* synthetic */ void z(TopView r0, View r1) {
        G0(r0, r1);
    }

    private final String z0(String r4) {
        StringBuffer r0 = new StringBuffer(r4);
        if (r4.length() <= 20) goto L5;
        return r4;
    L5:
        int r2 = 20 - r4.length();
        int r5 = 1;
        if (1 > r2) goto L10;
    L7:
        r0.append(" ");
        if (r5 == r2) goto L10;
        r5 = r5 + 1;
    L10:
        String r6 = r0.toString();
        Intrinsics.checkNotNullExpressionValue(r6, "sb.toString()");
        return r6;
    }

    public void Q0() {
        YYRelativeLayout r3 = null;
        YYTextView r4 = null;
        r4 = null;
        YYRelativeLayout r5 = null;
        if (r() == false) goto L5;
    L60:
        YYRelativeLayout r0 = this.C;
        if (r0 != null) goto L63;
        Intrinsics.x("rl_digest");
    L64:
        r3.setVisibility(8);
        return;
    L63:
        r3 = r0;
        goto L64
    L5:
        if (getAttachPage() == 6) goto L60;
        if (getAttachPage() == 21) goto L60;
        if (v0() == true) goto L60;
        BasePostInfo r1 = this.b;
        if (r1 == null) goto L14;
        BasePostInfo.b r2 = r1.getExtData();
    L15:
        boolean r6 = true;
        if (r2 != null) goto L18;
    L20:
        boolean r7 = false;
    L22:
        if (r7 == false) goto L36;
        YYRelativeLayout r8 = this.C;
        if (r8 != null) goto L26;
        Intrinsics.x("rl_digest");
        r8 = null;
    L26:
        r8.setVisibility(0);
        RecycleImageView r9 = this.f0;
        if (r9 != null) goto L29;
        Intrinsics.x("iv_digest");
        r9 = null;
    L29:
        com.yy.base.imageloader.g.Q(r9, r2.a() + x1.s(16));
        YYTextView r10 = this.g0;
        if (r10 != null) goto L32;
        Intrinsics.x("tv_digest");
    L33:
        String r11 = r2.b();
    L34:
        r4.setText(r11);
        return;
    L32:
        r4 = r10;
        goto L33
    L36:
        if (getAttachPage() != 3) goto L54;
        if (r2 != null) goto L39;
    L41:
        r6 = false;
    L42:
        if (r6 == false) goto L54;
        YYRelativeLayout r12 = this.C;
        if (r12 != null) goto L46;
        Intrinsics.x("rl_digest");
        r12 = null;
    L46:
        r12.setVisibility(0);
        RecycleImageView r13 = this.f0;
        if (r13 != null) goto L49;
        Intrinsics.x("iv_digest");
        r13 = null;
    L49:
        com.yy.base.imageloader.g.Q(r13, "https://o-static.ihago.net/ikxd/c4885a24d29f5d2e2508fcd5ca646c4c/i-c-o-n-_-jing-hua-tie.png" + x1.s(16));
        YYTextView r14 = this.g0;
        if (r14 != null) goto L52;
        Intrinsics.x("tv_digest");
    L53:
        r11 = x0.k(R.string.title_post_digest);
        goto L34
    L52:
        r4 = r14;
        goto L53
    L39:
        if (r2.f() != true) goto L41;
    L54:
        YYRelativeLayout r15 = this.C;
        if (r15 != null) goto L57;
        Intrinsics.x("rl_digest");
    L58:
        r5.setVisibility(8);
        return;
    L57:
        r5 = r15;
        goto L58
    L18:
        if (r2.e() != true) goto L20;
        r7 = true;
        goto L22
    L14:
        r2 = null;
        goto L15
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(@Nullable MotionEvent r5) {
        BasePostInfo r0 = this.b;
        boolean r1 = true;
        if (r0 == null) goto L10;
        Integer r2 = r0.getPublishStatus();
        if (r2 == null) goto L10;
        if (r2.intValue() != 2) goto L10;
        boolean r3 = true;
    L11:
        if (r3 == false) goto L33;
        if (r5 != null) goto L14;
    L16:
        boolean r4 = false;
    L17:
        if (r4 == false) goto L19;
        getParent().requestDisallowInterceptTouchEvent(true);
        goto L33
    L19:
        if (r5 != null) goto L21;
    L23:
        boolean r6 = false;
    L24:
        if (r6 == true) goto L31;
        if (r5 != null) goto L27;
    L29:
        r1 = false;
    L30:
        if (r1 == false) goto L33;
    L27:
        if (r5.getAction() != 3) goto L29;
    L31:
        getParent().requestDisallowInterceptTouchEvent(false);
        goto L33
    L21:
        if (r5.getAction() != 1) goto L23;
        r6 = true;
        goto L24
    L14:
        if (r5.getAction() != 0) goto L16;
        r4 = true;
    L33:
        return super.dispatchTouchEvent(r5);
    L10:
        r3 = false;
        goto L11
    }

    public final int getMPostDetailFrom() {
        return this.k;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void initView() {
        TypedArray r0 = getContext().obtainStyledAttributes(this.h, new int[]{R.attr.attacthPage});
        Intrinsics.checkNotNullExpressionValue(r0, "context.obtainStyledAttr…trs, R.styleable.topView)");
        String r1 = r0.getString(0);
        this.i = r1;
        if (TextUtils.isEmpty(r1) == false) goto L5;
        View.inflate(getContext(), R.layout.view_post_top, this);
    L13:
        setOrientation(1);
        setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        r0.recycle();
        View r2 = findViewById(R.id.userStyleGroup);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.userStyleGroup)");
        this.m = (YYConstraintLayout) r2;
        View r3 = findViewById(R.id.tagStyleGroup);
        Intrinsics.checkNotNullExpressionValue(r3, "findViewById(R.id.tagStyleGroup)");
        this.n = (YYConstraintLayout) r3;
        View r4 = findViewById(R.id.nickTv);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.nickTv)");
        this.o = (YYTextView) r4;
        View r5 = findViewById(R.id.dianTv);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.dianTv)");
        this.p = (YYTextView) r5;
        View r6 = findViewById(R.id.tvAge);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.tvAge)");
        this.q = (YYTextView) r6;
        this.r = (YYTextView) findViewById(R.id.tv_dian);
        this.s = (YYTextView) findViewById(R.id.tvStar);
        View r7 = findViewById(R.id.tagTitle);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.tagTitle)");
        this.t = (YYTextView) r7;
        View r8 = findViewById(R.id.tagPostName);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.tagPostName)");
        this.u = (YYTextView) r8;
        View r9 = findViewById(R.id.moreIv);
        Intrinsics.checkNotNullExpressionValue(r9, "findViewById(R.id.moreIv)");
        this.v = (RecycleImageView) r9;
        View r10 = findViewById(R.id.avatarIv);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.avatarIv)");
        this.w = (HeadFrameImageView) r10;
        View r11 = findViewById(R.id.avatarSvga);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.avatarSvga)");
        this.x = (SVGAImageView) r11;
        View r12 = findViewById(R.id.vpt_bbs_logo);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.vpt_bbs_logo)");
        this.y = (RecycleImageView) r12;
        View r13 = findViewById(R.id.vipIv);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.vipIv)");
        this.z = (RecycleImageView) r13;
        View r14 = findViewById(R.id.followTv);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.followTv)");
        this.A = (YYTextView) r14;
        this.B = (YYTextView) findViewById(R.id.roomStateTv);
        View r15 = findViewById(R.id.rl_digest);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.rl_digest)");
        this.C = (YYRelativeLayout) r15;
        View r16 = findViewById(R.id.newProfileMusic);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.newProfileMusic)");
        this.D = (YYTextView) r16;
        View r17 = findViewById(R.id.ivNationFlag);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.ivNationFlag)");
        this.E = (RoundImageView) r17;
        View r18 = findViewById(R.id.ivTop);
        Intrinsics.checkNotNullExpressionValue(r18, "findViewById(R.id.ivTop)");
        this.F = (RecycleImageView) r18;
        this.G = (RecycleImageView) findViewById(R.id.ivChannelPostTop);
        View r19 = findViewById(R.id.viewOnline);
        Intrinsics.checkNotNullExpressionValue(r19, "findViewById(R.id.viewOnline)");
        this.H = (YYImageView) r19;
        View r20 = findViewById(R.id.closeIv);
        Intrinsics.checkNotNullExpressionValue(r20, "findViewById(R.id.closeIv)");
        this.I = (RecycleImageView) r20;
        View r21 = findViewById(R.id.reloadIv);
        Intrinsics.checkNotNullExpressionValue(r21, "findViewById(R.id.reloadIv)");
        this.f913J = (RecycleImageView) r21;
        View r22 = findViewById(R.id.timeTv);
        Intrinsics.checkNotNullExpressionValue(r22, "findViewById(R.id.timeTv)");
        this.K = (YYTextView) r22;
        View r23 = findViewById(R.id.contentTv);
        Intrinsics.checkNotNullExpressionValue(r23, "findViewById(R.id.contentTv)");
        this.L = (YYTextView) r23;
        View r24 = findViewById(R.id.secondCategoryTv);
        Intrinsics.checkNotNullExpressionValue(r24, "findViewById(R.id.secondCategoryTv)");
        this.M = (YYTextView) r24;
        this.N = (YYLinearLayout) findViewById(R.id.ll_star);
        View r25 = findViewById(R.id.llSexAge);
        Intrinsics.checkNotNullExpressionValue(r25, "findViewById(R.id.llSexAge)");
        this.O = (YYLinearLayout) r25;
        View r26 = findViewById(R.id.ivSex);
        Intrinsics.checkNotNullExpressionValue(r26, "findViewById(R.id.ivSex)");
        this.P = (RecycleImageView) r26;
        this.Q = (YYLinearLayout) findViewById(R.id.llFollow);
        this.R = (YYRelativeLayout) findViewById(R.id.llChat);
        this.S = (YYRelativeLayout) findViewById(R.id.rl_follow_and_chat);
        this.T = (YYLinearLayout) findViewById(R.id.viewNewFollow);
        this.U = (YYImageView) findViewById(R.id.newfollow_img);
        this.V = (YYTextView) findViewById(R.id.newfollow_txt);
        View r27 = findViewById(R.id.tagIv);
        Intrinsics.checkNotNullExpressionValue(r27, "findViewById(R.id.tagIv)");
        this.W = (RoundConerImageView) r27;
        View r28 = findViewById(R.id.tagMoreIv);
        Intrinsics.checkNotNullExpressionValue(r28, "findViewById(R.id.tagMoreIv)");
        this.a0 = (RecycleImageView) r28;
        View r29 = findViewById(R.id.tagTimeTv);
        Intrinsics.checkNotNullExpressionValue(r29, "findViewById(R.id.tagTimeTv)");
        this.b0 = (YYTextView) r29;
        View r30 = findViewById(R.id.tagSecondCategoryTv);
        Intrinsics.checkNotNullExpressionValue(r30, "findViewById(R.id.tagSecondCategoryTv)");
        this.c0 = (YYTextView) r30;
        View r31 = findViewById(R.id.tagCloseIv);
        Intrinsics.checkNotNullExpressionValue(r31, "findViewById(R.id.tagCloseIv)");
        this.d0 = (RecycleImageView) r31;
        View r32 = findViewById(R.id.tagReloadIv);
        Intrinsics.checkNotNullExpressionValue(r32, "findViewById(R.id.tagReloadIv)");
        this.e0 = (RecycleImageView) r32;
        View r33 = findViewById(R.id.iv_digest);
        Intrinsics.checkNotNullExpressionValue(r33, "findViewById(R.id.iv_digest)");
        this.f0 = (RecycleImageView) r33;
        View r34 = findViewById(R.id.tv_digest);
        Intrinsics.checkNotNullExpressionValue(r34, "findViewById(R.id.tv_digest)");
        this.g0 = (YYTextView) r34;
        View r35 = findViewById(R.id.hagoOfficialIv);
        Intrinsics.checkNotNullExpressionValue(r35, "findViewById(R.id.hagoOfficialIv)");
        this.h0 = (HagoOfficialLabel) r35;
        this.i0 = (YYLinearLayout) findViewById(R.id.vpt_nearby_sexlayout);
        this.j0 = (YYTextView) findViewById(R.id.vpt_age);
        this.k0 = (RecycleImageView) findViewById(R.id.vpt_sex);
        this.l0 = (YYTextView) findViewById(R.id.vpt_zodiac);
        return;
    L5:
        if (Intrinsics.c(this.i, "PostDetailV2") == false) goto L7;
        Context r36 = getContext();
        int r37 = R.layout.view_post_top_v2;
    L8:
        View.inflate(r36, r37, this);
        setOnClickListener(new b0(this));
        if (this.j == true) goto L11;
        this.j = true;
        post(new c0(this));
    L11:
        b1.a.x1();
        goto L13
    L7:
        r36 = getContext();
        r37 = R.layout.view_post_top_v1;
        goto L8
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        BasePostInfo r0 = this.b;
        if (r0 == null) goto L8;
        Long r1 = r0.getCreatorUid();
        if (r1 == null) goto L8;
        c0(r1.longValue());
    L8:
        if (this.d == null) goto L10;
        com.yy.base.taskexecutor.u.q(new w(this));
    L10:
        com.yy.base.logger.m.l("TopView", "onAttachedToWindow", new Object[0]);
        B0();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r10) {
        if (com.yy.hiyo.bbs.bussiness.family.d.c == true) goto L5;
    L8:
        BasePostInfo r0 = this.b;
        boolean r1 = true;
        if (r0 == null) goto L16;
        Integer r2 = r0.getPublishStatus();
        if (r2 == null) goto L16;
        if (r2.intValue() != 2) goto L16;
        boolean r3 = true;
    L18:
        if (r3 == true) goto L20;
    L49:
        RelationInfo r4 = null;
        String r5 = null;
        r5 = null;
        String r6 = null;
        r4 = null;
        if (r10 == null) goto L52;
        Integer r11 = Integer.valueOf(r10.getId());
    L54:
        if (r11 == null) goto L72;
        if (r11.intValue() != R.id.moreIv) goto L72;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r12 = getMViewEventListener();
        if (r12 == null) goto L62;
        r12.B8();
    L62:
        if (getAttachPage() == 6) goto L64;
        return;
    L64:
        if (getAttachPage() != 21) goto L298;
        com.yy.hiyo.bbs.bussiness.post.channelpost.track.a r13 = com.yy.hiyo.bbs.bussiness.post.channelpost.track.a.a;
        ChannelPostInfo r7 = this.g;
        if (r7 == null) goto L69;
        String r8 = r7.getMyChannelId();
        if (r8 == null) goto L69;
    L70:
        r13.m("1", r8);
        return;
    L69:
        r8 = "";
        goto L70
    L298:
        return;
    L72:
        if (r11 == null) goto L80;
        if (r11.intValue() != R.id.tagMoreIv) goto L80;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r14 = getMViewEventListener();
        if (r14 == null) goto L300;
        r14.J9();
        return;
    L300:
        return;
    L80:
        if (r11 == null) goto L88;
        if (r11.intValue() != R.id.nickTv) goto L88;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r15 = getMViewEventListener();
        if (r15 == null) goto L302;
    L86:
        r15.Ja();
        return;
    L302:
        return;
    L88:
        if (r11 == null) goto L94;
        if (r11.intValue() != R.id.avatarIv) goto L94;
    L92:
        h0();
        return;
    L94:
        if (r11 != null) goto L97;
    L99:
        if (r11 != null) goto L102;
    L104:
        if (r11 != null) goto L107;
    L109:
        boolean r9 = false;
    L110:
        if (r9 == false) goto L114;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r16 = getMViewEventListener();
        if (r16 == null) goto L305;
        r16.ob();
        return;
    L305:
        return;
    L114:
        if (r11 != null) goto L117;
    L119:
        if (r11 != null) goto L122;
    L124:
        boolean r17 = false;
    L125:
        if (r17 == false) goto L130;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r18 = getMViewEventListener();
        if (r18 == null) goto L307;
        r18.Gb();
        return;
    L307:
        return;
    L130:
        if (r11 == null) goto L136;
        if (r11.intValue() != R.id.vpt_bbs_logo) goto L136;
        j0();
        return;
    L136:
        if (r11 == null) goto L144;
        if (r11.intValue() != R.id.tagPostName) goto L144;
        r15 = getMViewEventListener();
        if (r15 != null) goto L86;
        return;
    L144:
        if (r11 == null) goto L152;
        if (r11.intValue() != R.id.tagIv) goto L152;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r19 = getMViewEventListener();
        if (r19 == null) goto L311;
    L150:
        r19.I5();
        return;
    L311:
        return;
    L152:
        if (r11 == null) goto L160;
        if (r11.intValue() != R.id.tagTitle) goto L160;
        r19 = getMViewEventListener();
        if (r19 != null) goto L150;
        return;
    L160:
        if (r11 == null) goto L169;
        if (r11.intValue() != R.id.tagStyleGroup) goto L169;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r110 = getMViewEventListener();
        if (r110 == null) goto L167;
        r110.I5();
    L167:
        com.yy.hiyo.bbs.base.a.a.r(this.b);
        return;
    L169:
        if (r11 == null) goto L177;
        if (r11.intValue() != R.id.vipIv) goto L177;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r111 = getMViewEventListener();
        if (r111 == null) goto L315;
        r111.Kd();
        return;
    L315:
        return;
    L177:
        if (r11 == null) goto L244;
        if (r11.intValue() != R.id.contentTv) goto L244;
        BasePostInfo r112 = this.b;
        if (r112 == null) goto L184;
        String r113 = r112.getMCertificationJump();
    L185:
        if (r113 != null) goto L187;
    L190:
        boolean r114 = true;
    L191:
        if (r114 == true) goto L225;
        BasePostInfo r115 = this.b;
        if (r115 == null) goto L195;
        String r116 = r115.getMCertificationName();
    L196:
        if (r116 != null) goto L198;
    L201:
        boolean r117 = true;
    L202:
        if (r117 == true) goto L225;
        BasePostInfo r118 = this.b;
        if (r118 == null) goto L211;
        Long r119 = r118.getCreatorUid();
        long r20 = com.yy.appbase.account.b.n();
        if (r119 == null) goto L211;
        if (r119.longValue() != r20) goto L211;
    L212:
        if (r1 == true) goto L317;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r120 = getMViewEventListener();
        if (r120 == null) goto L318;
        BasePostInfo r21 = this.b;
        if (r21 == null) goto L218;
        String r22 = r21.getMCertificationJump();
    L219:
        BasePostInfo r23 = this.b;
        if (r23 == null) goto L224;
        Long r24 = r23.getCreatorUid();
        if (r24 == null) goto L224;
        r5 = r24.toString();
    L224:
        r120.pb(t1.a(r22, "uid", r5));
        return;
    L218:
        r22 = null;
        goto L219
    L318:
        return;
    L317:
        return;
    L211:
        r1 = false;
        goto L212
    L198:
        if (r116.length() == 0) goto L201;
        r117 = false;
        goto L202
    L195:
        r116 = null;
    L225:
        com.yy.yylite.commonbase.hiido.a r121 = com.yy.yylite.commonbase.hiido.a.o().d("20036879").p("function_id", "post_location_enter_click");
        BasePostInfo r25 = this.b;
        if (r25 == null) goto L228;
        String r26 = r25.getListTopicId();
    L229:
        com.yy.yylite.commonbase.hiido.a r122 = r121.p("tagId", r26);
        BasePostInfo r27 = this.b;
        if (r27 == null) goto L232;
        String r28 = r27.getPostId();
    L233:
        com.yy.yylite.commonbase.hiido.a r123 = r122.p("post_id", r28);
        BasePostInfo r29 = this.b;
        if (r29 == null) goto L236;
        String r30 = r29.getToken();
    L237:
        com.yy.yylite.commonbase.hiido.a r124 = r123.p("token", r30);
        BasePostInfo r31 = this.b;
        if (r31 == null) goto L240;
        r6 = r31.getLocation();
    L240:
        com.yy.yylite.commonbase.hiido.i.O(r124.p("location_name", r6));
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r125 = getMViewEventListener();
        if (r125 == null) goto L320;
        r125.q9();
        return;
    L320:
        return;
    L236:
        r30 = null;
        goto L237
    L232:
        r28 = null;
        goto L233
    L228:
        r26 = null;
        goto L229
    L187:
        if (r113.length() == 0) goto L190;
        r114 = false;
        goto L191
    L184:
        r113 = null;
    L244:
        if (r11 == null) goto L252;
        if (r11.intValue() != R.id.roomStateTv) goto L252;
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r126 = getMViewEventListener();
        if (r126 == null) goto L322;
        r126.h8();
        return;
    L322:
        return;
    L252:
        if (r11 == null) goto L275;
        if (r11.intValue() != R.id.followTv) goto L275;
        BasePostInfo r127 = this.b;
        if (r127 == null) goto L259;
        Long r128 = r127.getCreatorUid();
    L260:
        if (r128 == null) goto L324;
        long r32 = r128.longValue();
        com.yy.appbase.service.c0 r129 = ServiceManagerProxy.d();
        if (r129 == null) goto L266;
        com.yy.hiyo.relation.base.a r130 = (com.yy.hiyo.relation.base.a) r129.U(com.yy.hiyo.relation.base.a.class);
        if (r130 == null) goto L266;
        r4 = r130.zE(r32);
    L266:
        if (r4 != null) goto L268;
    L270:
        r1 = false;
    L271:
        if (r1 == false) goto L273;
        P0();
        return;
    L273:
        l0();
        b1.a.y1();
        return;
    L268:
        if (r4.isFollow() != true) goto L270;
    L324:
        return;
    L259:
        r128 = null;
    L275:
        if (r11 == null) goto L281;
        if (r11.intValue() != R.id.tagSecondCategoryTv) goto L281;
    L287:
        if (r1 == false) goto L290;
        k0();
        return;
    L290:
        if (r11 != null) goto L293;
        return;
    L293:
        if (r11.intValue() != R.id.userStyleGroup) goto L328;
        com.yy.base.logger.m.l("TopView", "click user style group", new Object[0]);
        com.yy.hiyo.bbs.bussiness.post.postitem.view.a r131 = getMViewEventListener();
        if (r131 == null) goto L167;
        r131.h8();
        goto L167
    L328:
        return;
    L281:
        if (r11 != null) goto L284;
    L286:
        r1 = false;
        goto L287
    L284:
        if (r11.intValue() != R.id.secondCategoryTv) goto L286;
    L122:
        if (r11.intValue() != R.id.tagReloadIv) goto L124;
    L118:
        r17 = true;
        goto L125
    L117:
        if (r11.intValue() != R.id.reloadIv) goto L119;
    L107:
        if (r11.intValue() != R.id.tagCloseIv) goto L109;
    L103:
        r9 = true;
        goto L110
    L102:
        if (r11.intValue() != R.id.closeIv) goto L104;
    L97:
        if (r11.intValue() != R.id.avatarSvga) goto L99;
    L52:
        r11 = null;
        goto L54
    L20:
        if (this.c != ShowStyle.NORMAL) goto L35;
        if (r10 != null) goto L23;
    L25:
        boolean r33 = false;
    L26:
        if (r33 == true) goto L35;
        if (r10 != null) goto L29;
    L31:
        boolean r34 = false;
    L32:
        if (r34 == true) goto L35;
        return;
    L29:
        if (r10.getId() != R.id.reloadIv) goto L31;
        r34 = true;
        goto L32
    L23:
        if (r10.getId() != R.id.closeIv) goto L25;
        r33 = true;
    L35:
        if (this.c != ShowStyle.FOLLOW_TAG) goto L49;
        if (r10 != null) goto L38;
    L40:
        boolean r35 = false;
    L41:
        if (r35 == true) goto L49;
        if (r10 != null) goto L44;
    L46:
        boolean r36 = false;
    L47:
        if (r36 == true) goto L49;
        return;
    L44:
        if (r10.getId() != R.id.tagReloadIv) goto L46;
        r36 = true;
        goto L47
    L38:
        if (r10.getId() != R.id.tagCloseIv) goto L40;
        r35 = true;
    L16:
        r3 = false;
        goto L18
    L5:
        if (com.yy.hiyo.bbs.bussiness.family.d.f >= 5) goto L8;
        new com.yy.hiyo.bbs.bussiness.family.c(getContext(), com.yy.hiyo.bbs.bussiness.family.d.d.baseInfo.gid).show();
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f.a();
        HeadFrameImageView r0 = null;
        this.d = null;
        HeadFrameImageView r1 = this.w;
        if (r1 != null) goto L5;
        Intrinsics.x("avatarIv");
    L6:
        r0.clearAnimation();
        return;
    L5:
        r0 = r1;
        goto L6
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int r2, int r3) {
        super.onMeasure(r2, r3);
        if (C0() == false) goto L6;
        super.onMeasure(r2, r3);
        return;
    }

    @KvoMethodAnnotation(name = "medalInfoList", sourceClass = UserBBSMedalInfo.class, thread = 1)
    public void onUserMedalList(@NotNull com.yy.base.event.kvo.b r5) {
        Intrinsics.checkNotNullParameter(r5, "event");
        if (this.c != ShowStyle.NORMAL) goto L12;
        BasePostInfo r0 = this.b;
        if (r0 == null) goto L7;
        Long r1 = r0.getCreatorUid();
    L8:
        if (r1 == null) goto L10;
        com.yy.appbase.service.g0 r2 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        BasePostInfo r3 = this.b;
        Intrinsics.e(r3);
        Long r4 = r3.getCreatorUid();
        Intrinsics.e(r4);
        r2.Qt(r4.longValue(), new c(this, r5));
        return;
    L10:
        N0(r5);
        return;
    L7:
        r1 = null;
        goto L8
    }

    public final void setChannelPostInfo(@Nullable ChannelPostInfo r1) {
        this.g = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView
    public void setData(@NotNull BasePostInfo r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        if (Intrinsics.c(this.b, r8) == false) goto L5;
        return;
    L5:
        this.b = r8;
        ArrayList<TagBean> r0 = r8.getMTags();
        if (r0 != null) goto L8;
    L10:
        boolean r1 = false;
    L11:
        if (r1 == false) goto L22;
        ArrayList<TagBean> r2 = r8.getMTags();
        if (r2 == null) goto L19;
        TagBean r3 = (TagBean) kotlin.collections.r.h0(r2);
        if (r3 == null) goto L19;
        if (r3.getMIsFollowing() != true) goto L19;
        boolean r4 = true;
    L20:
        if (r4 == false) goto L22;
        ShowStyle r5 = ShowStyle.FOLLOW_TAG;
    L23:
        this.c = r5;
        com.yy.base.logger.m.l("TopView", r8.getCreatorUid() + ", " + r8.getCreatorNick() + ", " + r8.getCreatorAvatar() + ' ' + this.c, new Object[0]);
        int r6 = b.a[this.c.ordinal()];
        UserBBSMedalInfo r7 = null;
        if (r6 != 1) goto L26;
        YYConstraintLayout r9 = this.m;
        if (r9 != null) goto L38;
        Intrinsics.x("userStyleGroup");
        r9 = null;
    L38:
        r9.setVisibility(0);
        YYConstraintLayout r10 = this.n;
        if (r10 != null) goto L41;
        Intrinsics.x("tagStyleGroup");
        r10 = null;
    L41:
        r10.setVisibility(8);
        setupNormalStyle(r8);
    L42:
        Long r11 = r8.getCreatorUid();
        if (r11 == null) goto L45;
        r7 = UserBBSMedalInfo.info(r11.longValue());
    L45:
        this.d = r7;
        com.yy.base.taskexecutor.u.q(new d0(this));
        Long r12 = r8.getCreatorUid();
        if (r12 == null) goto L48;
        c0(r12.longValue());
    L48:
        Q0();
        return;
    L26:
        if (r6 != 2) goto L42;
        YYConstraintLayout r13 = this.m;
        if (r13 != null) goto L31;
        Intrinsics.x("userStyleGroup");
        r13 = null;
    L31:
        r13.setVisibility(8);
        YYConstraintLayout r14 = this.n;
        if (r14 != null) goto L34;
        Intrinsics.x("tagStyleGroup");
        r14 = null;
    L34:
        r14.setVisibility(0);
        setupFollowTagStyle(r8);
    L19:
        r4 = false;
    L22:
        r5 = ShowStyle.NORMAL;
        goto L23
    L8:
        if ((!r0.isEmpty()) != true) goto L10;
        r1 = true;
        goto L11
    }

    public final void setMPostDetailFrom(int r1) {
        this.k = r1;
    }

    public final void setPageShowing(boolean r3) {
        this.l = r3;
        SVGAImageView r1 = null;
        if (r3 == false) goto L17;
        SVGAImageView r4 = this.x;
        if (r4 != null) goto L8;
        Intrinsics.x("avatarSvga");
        r4 = null;
    L8:
        if (r4.getDrawable() == null) goto L34;
        SVGAImageView r5 = this.x;
        if (r5 != null) goto L12;
        Intrinsics.x("avatarSvga");
        r5 = null;
    L12:
        com.yy.weight.extensions.k.Y(r5);
        SVGAImageView r6 = this.x;
        if (r6 != null) goto L15;
        Intrinsics.x("avatarSvga");
    L16:
        r1.A();
        return;
    L15:
        r1 = r6;
        goto L16
    L34:
        return;
    L17:
        SVGAImageView r7 = this.x;
        if (r7 != null) goto L21;
        Intrinsics.x("avatarSvga");
        r7 = null;
    L21:
        if (r7.getDrawable() == null) goto L36;
        SVGAImageView r8 = this.x;
        if (r8 != null) goto L25;
        Intrinsics.x("avatarSvga");
        r8 = null;
    L25:
        com.yy.weight.extensions.k.E(r8);
        HeadFrameImageView r9 = this.w;
        if (r9 != null) goto L28;
        Intrinsics.x("avatarIv");
        r9 = null;
    L28:
        com.yy.weight.extensions.k.Y(r9);
        SVGAImageView r10 = this.x;
        if (r10 != null) goto L31;
        Intrinsics.x("avatarSvga");
    L32:
        r1.I();
        return;
    L31:
        r1 = r10;
        goto L32
    }

    public final void setTopColorStyle(boolean r8) {
        YYTextView r5 = null;
        if (r8 == false) goto L25;
        YYTextView r9 = this.o;
        if (r9 != null) goto L7;
        Intrinsics.x("nickTv");
        r9 = null;
    L7:
        r9.setTextColor(getResources().getColor(R.color.color_0b0505));
        YYTextView r10 = this.p;
        if (r10 != null) goto L10;
        Intrinsics.x("dianTv");
        r10 = null;
    L10:
        r10.setTextColor(getResources().getColor(R.color.color_0b0505));
        YYTextView r11 = this.q;
        if (r11 != null) goto L13;
        Intrinsics.x("tvAge");
        r11 = null;
    L13:
        Resources r2 = getResources();
        int r3 = R.color.color_999999;
        r11.setTextColor(r2.getColor(R.color.color_999999));
        YYTextView r12 = this.r;
        if (r12 == null) goto L16;
        r12.setTextColor(getResources().getColor(R.color.color_999999));
    L16:
        YYTextView r13 = this.s;
        if (r13 == null) goto L19;
        r13.setTextColor(getResources().getColor(R.color.color_999999));
    L19:
        YYTextView r14 = this.t;
        if (r14 != null) goto L22;
        Intrinsics.x("tagTitle");
        r14 = null;
    L22:
        r14.setTextColor(getResources().getColor(R.color.color_0b0505));
        YYTextView r15 = this.u;
        if (r15 == null) goto L45;
    L46:
        r5 = r15;
    L47:
        r5.setTextColor(getResources().getColor(r3));
        return;
    L45:
        Intrinsics.x("tagPostName");
        goto L47
    L25:
        YYTextView r16 = this.o;
        if (r16 != null) goto L28;
        Intrinsics.x("nickTv");
        r16 = null;
    L28:
        r16.setTextColor(getResources().getColor(R.color.white));
        YYTextView r17 = this.p;
        if (r17 != null) goto L31;
        Intrinsics.x("dianTv");
        r17 = null;
    L31:
        r17.setTextColor(getResources().getColor(R.color.white));
        YYTextView r18 = this.r;
        r3 = R.color.color_white_50;
        if (r18 == null) goto L34;
        r18.setTextColor(getResources().getColor(R.color.color_white_50));
    L34:
        YYTextView r19 = this.q;
        if (r19 != null) goto L37;
        Intrinsics.x("tvAge");
        r19 = null;
    L37:
        r19.setTextColor(getResources().getColor(R.color.color_white_50));
        YYTextView r20 = this.s;
        if (r20 == null) goto L40;
        r20.setTextColor(getResources().getColor(R.color.color_white_50));
    L40:
        YYTextView r21 = this.t;
        if (r21 != null) goto L43;
        Intrinsics.x("tagTitle");
        r21 = null;
    L43:
        r21.setTextColor(getResources().getColor(R.color.white));
        r15 = this.u;
        if (r15 != null) goto L46;
        goto L45
    }

    @KvoMethodAnnotation(name = "relation", sourceClass = RelationInfo.class, thread = 1)
    public void updateFollowStatus(@NotNull com.yy.base.event.kvo.b r8) {
        Intrinsics.checkNotNullParameter(r8, "event");
        com.yy.base.event.kvo.e r9 = r8.t();
        Intrinsics.checkNotNullExpressionValue(r9, "event.source<RelationInfo>()");
        boolean r0 = com.yy.base.g.a;
        boolean r1 = true;
        YYTextView r2 = null;
        if (((RelationInfo) r9).isFollow() == false) goto L48;
        if (TextUtils.isEmpty(this.i) == true) goto L17;
        if (v0() == false) goto L17;
        YYLinearLayout r10 = this.Q;
        if (r10 == null) goto L12;
        r10.setVisibility(8);
    L12:
        YYRelativeLayout r11 = this.R;
        if (r11 == null) goto L91;
        r11.setVisibility(0);
    L91:
        post(new v(this));
        return;
    L17:
        if (getAttachPage() == 8) goto L26;
        YYTextView r12 = this.A;
        if (r12 != null) goto L21;
        Intrinsics.x("followTv");
        r12 = null;
    L21:
        r12.setText(getContext().getString(R.string.title_followed));
        YYTextView r13 = this.A;
        if (r13 != null) goto L24;
        Intrinsics.x("followTv");
    L25:
        r2.setTextColor(com.yy.base.utils.i.e("#999999"));
        goto L26
    L24:
        r2 = r13;
    L26:
        YYLinearLayout r14 = this.T;
        if (r14 != null) goto L29;
    L31:
        r1 = false;
    L32:
        if (r1 == false) goto L91;
        YYLinearLayout r15 = this.T;
        if (r15 == null) goto L36;
        r15.setBackgroundResource(R.drawable.bg_newfollowed);
    L36:
        YYImageView r16 = this.U;
        if (r16 == null) goto L40;
        r16.setVisibility(8);
    L40:
        YYTextView r17 = this.V;
        if (r17 == null) goto L44;
        r17.setText(getContext().getString(R.string.title_followed));
    L44:
        YYTextView r18 = this.V;
        if (r18 == null) goto L91;
        int r3 = com.yy.base.utils.i.e("#333333");
    L90:
        r18.setTextColor(r3);
        goto L91
    L29:
        if (r14.getVisibility() != 0) goto L31;
    L48:
        if (TextUtils.isEmpty(this.i) == true) goto L60;
        if (v0() == false) goto L60;
        YYLinearLayout r19 = this.Q;
        if (r19 == null) goto L55;
        r19.setVisibility(0);
    L55:
        YYRelativeLayout r20 = this.R;
        if (r20 == null) goto L91;
        r20.setVisibility(8);
    L60:
        if (getAttachPage() == 8) goto L69;
        YYTextView r21 = this.A;
        if (r21 != null) goto L64;
        Intrinsics.x("followTv");
        r21 = null;
    L64:
        r21.setText(getContext().getString(R.string.title_follow));
        YYTextView r22 = this.A;
        if (r22 != null) goto L67;
        Intrinsics.x("followTv");
    L68:
        r2.setTextColor(com.yy.base.utils.i.e("#FFC102"));
        goto L69
    L67:
        r2 = r22;
    L69:
        YYLinearLayout r23 = this.T;
        if (r23 != null) goto L72;
    L74:
        r1 = false;
    L75:
        if (r1 == false) goto L91;
        YYLinearLayout r24 = this.T;
        if (r24 == null) goto L79;
        r24.setBackgroundResource(R.drawable.bg_newfollow);
    L79:
        YYImageView r25 = this.U;
        if (r25 == null) goto L83;
        r25.setVisibility(0);
    L83:
        YYTextView r26 = this.V;
        if (r26 == null) goto L87;
        r26.setText(getContext().getString(R.string.title_follow));
    L87:
        r18 = this.V;
        if (r18 == null) goto L91;
        r3 = com.yy.base.utils.i.e("#FFC102");
        goto L90
    L72:
        if (r23.getVisibility() != 0) goto L74;
        goto L74
    }
}
