package com.yy.im.module.room;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.data.relation.RelationInfo;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.g0;
import com.yy.appbase.service.h0;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.p0;
import com.yy.base.utils.t1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.cp.base.bean.CpModuleData;
import com.yy.hiyo.relation.base.potential.UserLabel;
import com.yy.hiyo.relation.base.symbol.FriendSymbolView;
import com.yy.hiyo.wallet.base.ai.data.AiDetail;
import com.yy.im.chatim.IMContext;
import com.yy.im.module.room.widget.BuyAiButton;
import com.yy.webservice.WebEnvSettings;
import com.yy.weight.WaveView;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.strategy.GetUserStatusRes;
import net.ihago.base.srv.strategy.UserStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class SingleUserIMTitleLayout extends YYConstraintLayout {

    @Nullable
    private HeadFrameImageView d;

    @Nullable
    private YYImageView f;

    @Nullable
    private YYImageView g;
    private boolean h;
    private boolean i;

    @Nullable
    private WaveView j;

    @Nullable
    private a k;

    @Nullable
    private YYImageView l;

    @Nullable
    private YYImageView m;
    private long n;

    @Nullable
    private YYTextView o;

    @Nullable
    private YYTextView p;

    @Nullable
    private YYTextView q;

    @Nullable
    private TextView r;

    @Nullable
    private TextView s;

    @Nullable
    private HagoOfficialLabel t;

    @Nullable
    private BuyAiButton u;
    private FriendSymbolView v;

    @NotNull
    private final com.yy.base.event.kvo.helper.a w;

    @NotNull
    private final kotlin.j x;

    @Nullable
    private Function0<Unit> y;

    @Nullable
    private IMContext z;

    public interface a {
        void a(@NotNull View r1, boolean r2);
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<GetUserStatusRes> {
        final /* synthetic */ SingleUserIMTitleLayout g;

        b(SingleUserIMTitleLayout r1) {
            this.g = r1;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((GetUserStatusRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((GetUserStatusRes) r1, r2, r4);
        }

        public void x(@NotNull GetUserStatusRes r5, long r6, @NotNull String r8) {
            Intrinsics.checkNotNullParameter(r5, "res");
            Intrinsics.checkNotNullParameter(r8, "msgTip");
            super.w(r5, r6, r8);
            com.yy.base.logger.m.l("SingleUserIMTitleLayout", "getNewOnlineInfo : " + r5, new Object[0]);
            if (r5.users.size() > 0) goto L5;
            return;
        L5:
            UserStatus r7 = r5.users.get(0);
            Boolean r9 = r7.online;
            Intrinsics.checkNotNullExpressionValue(r9, "status.online");
            if (r9.booleanValue() == false) goto L16;
            TextView r10 = SingleUserIMTitleLayout.z3(this.g);
            if (r10 == null) goto L11;
            r10.setVisibility(0);
        L11:
            TextView r11 = SingleUserIMTitleLayout.z3(this.g);
            if (r11 == null) goto L36;
            String r12 = this.g.getContext().getString(R.string.im_new_distance_online);
        L15:
            r11.setText(r12);
            return;
        L36:
            return;
        L16:
            Long r13 = r7.offline_at;
            Intrinsics.checkNotNullExpressionValue(r13, "status.offline_at");
            if (r13.longValue() <= 0) goto L26;
            TextView r14 = SingleUserIMTitleLayout.z3(this.g);
            if (r14 == null) goto L22;
            r14.setVisibility(0);
        L22:
            TextView r15 = SingleUserIMTitleLayout.z3(this.g);
            if (r15 == null) goto L37;
            r15.setText(com.yy.hiyo.bbs.base.f.a.d(r7.offline_at));
            return;
        L37:
            return;
        L26:
            TextView r16 = SingleUserIMTitleLayout.z3(this.g);
            if (r16 == null) goto L30;
            r16.setVisibility(8);
        L30:
            r11 = SingleUserIMTitleLayout.z3(this.g);
            if (r11 == null) goto L38;
            r12 = "";
            goto L15
        }
    }

    public static final class c implements com.yy.hiyo.relation.base.follow.view.c {
        final /* synthetic */ SingleUserIMTitleLayout a;

        c(SingleUserIMTitleLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.c
        public void a(@NotNull RelationInfo r5, @Nullable Relation r6) {
            Intrinsics.checkNotNullParameter(r5, "followStatus");
            if (r5.getUid() == SingleUserIMTitleLayout.B3(this.a)) goto L6;
            return;
        L6:
            if (r5.isFollow() == false) goto L8;
            SimpleMessageFollowView r7 = SingleUserIMTitleLayout.w3(this.a);
            Intrinsics.checkNotNullExpressionValue(r7, "followView");
            com.yy.weight.extensions.k.E(r7);
            return;
        L8:
            SimpleMessageFollowView r8 = SingleUserIMTitleLayout.w3(this.a);
            Intrinsics.checkNotNullExpressionValue(r8, "followView");
            com.yy.weight.extensions.k.Y(r8);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "follow_btn_show").p("act_uid", String.valueOf(r5.getUid())));
        }
    }

    public static final class d implements com.yy.hiyo.relation.base.follow.view.a {
        final /* synthetic */ SingleUserIMTitleLayout a;

        d(SingleUserIMTitleLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.relation.base.follow.view.a
        public boolean a(@NotNull RelationInfo r2) {
            Intrinsics.checkNotNullParameter(r2, "followStatus");
            Function0<Unit> r3 = this.a.getOnFollowClick();
            if (r3 == null) goto L7;
            r3.invoke();
            return false;
        L7:
            return false;
        }
    }

    public static final class e implements com.yy.appbase.service.callback.d {
        final /* synthetic */ SingleUserIMTitleLayout a;

        e(SingleUserIMTitleLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r2) {
            HagoOfficialLabel r0 = SingleUserIMTitleLayout.y3(this.a);
            if (r0 == null) goto L10;
            if (r2 == false) goto L7;
            int r3 = 0;
        L8:
            r0.setVisibility(r3);
            return;
        L7:
            r3 = 8;
            goto L8
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            HagoOfficialLabel r0 = SingleUserIMTitleLayout.y3(this.a);
            if (r0 == null) goto L7;
            r0.setVisibility(8);
            return;
        }
    }

    public SingleUserIMTitleLayout(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.w = new com.yy.base.event.kvo.helper.a(this);
        this.x = kotlin.k.a(LazyThreadSafetyMode.NONE, new SingleUserIMTitleLayout$followView$2(this));
        H3();
    }

    public SingleUserIMTitleLayout(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.w = new com.yy.base.event.kvo.helper.a(this);
        this.x = kotlin.k.a(LazyThreadSafetyMode.NONE, new SingleUserIMTitleLayout$followView$2(this));
        H3();
    }

    public static final /* synthetic */ long B3(SingleUserIMTitleLayout r2) {
        return r2.n;
    }

    private final String C3(String r4) {
        HashMap r0 = new HashMap(3);
        r0.put("uid1", String.valueOf(com.yy.appbase.account.b.n()));
        r0.put("uid2", String.valueOf(this.n));
        return t1.b(r4, r0);
    }

    private final void D3(UserInfoKS r4) {
        ((g0) ServiceManagerProxy.getService(g0.class)).RE(this.n, new b(this));
    }

    private final void H3() {
        LayoutInflater.from(getContext()).inflate(R.layout.layout_im_title_single_user_layout, this, true);
        View r0 = findViewById(R.id.iv_back);
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYImageView");
        this.f = (YYImageView) r0;
        View r1 = findViewById(R.id.iv_right_header);
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.appbase.ui.widget.headframe.HeadFrameImageView");
        this.d = (HeadFrameImageView) r1;
        View r2 = findViewById(R.id.iv_right_voice);
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYImageView");
        this.g = (YYImageView) r2;
        View r3 = findViewById(R.id.wv_right_header);
        Intrinsics.f(r3, "null cannot be cast to non-null type com.yy.weight.WaveView");
        this.j = (WaveView) r3;
        View r4 = findViewById(R.id.iv_voice);
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYImageView");
        this.l = (YYImageView) r4;
        View r5 = findViewById(R.id.iv_setting);
        Intrinsics.f(r5, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYImageView");
        this.m = (YYImageView) r5;
        View r6 = findViewById(R.id.tv_right_name);
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.base.memoryrecycle.views.YYTextView");
        this.o = (YYTextView) r6;
        this.u = (BuyAiButton) findViewById(R.id.buyAiButton);
        this.p = (YYTextView) findViewById(R.id.emojiIv);
        this.q = (YYTextView) findViewById(R.id.acListView);
        this.s = (TextView) findViewById(R.id.tvCp);
        this.r = (TextView) findViewById(R.id.tv_im_new_time);
        this.t = (HagoOfficialLabel) findViewById(R.id.hagoOfficialIv);
        View r7 = findViewById(R.id.symbolImg);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.symbolImg)");
        this.v = (FriendSymbolView) r7;
        TextView r8 = this.s;
        if (r8 == null) goto L5;
        r8.setOnClickListener(new t(this));
    L5:
        Q3();
        L3();
        O3();
        setBackgroundColor(x0.b(R.color.c_fdfdfd));
    }

    private static final void J3(SingleUserIMTitleLayout r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        String r4 = r2.C3(((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq().getMainPageUrl());
        if (r4 == null) goto L8;
        WebEnvSettings r5 = new WebEnvSettings();
        r5.isShowBackBtn = false;
        r5.isFullScreen = true;
        r5.disablePullRefresh = true;
        r5.usePageTitle = false;
        r5.hideLastWindow = false;
        r5.hideTitleBar = true;
        r5.webWindowAnimator = false;
        r5.url = r4;
        r5.webViewBackgroundColor = x0.b(R.color.transparent);
        c0 r6 = ServiceManagerProxy.d();
        Intrinsics.e(r6);
        h0 r7 = (h0) r6.U(h0.class);
        if (r7 == null) goto L9;
        r7.loadUrl(r5);
        return;
    L9:
        return;
    }

    private final void K3() {
        this.w.d(((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).Iq());
    }

    private final void L3() {
        getFollowView().setFollowStatusListener(new c(this));
        getFollowView().setClickInterceptor(new d(this));
    }

    private final void M3() {
        if (com.yy.base.env.a.e() == true) goto L12;
        IMContext r0 = this.z;
        if (r0 == null) goto L9;
        com.yy.im.chatim.data.a r1 = r0.Q();
        if (r1 == null) goto L9;
        Boolean r2 = Boolean.valueOf(r1.A());
    L11:
        if (com.yy.appbase.extension.a.a(r2) == true) goto L12;
        return;
    L9:
        r2 = null;
    L12:
        YYImageView r3 = this.m;
        if (r3 == null) goto L16;
        r3.setVisibility(8);
    L16:
        setBackgroundResource(R.drawable.bg_ffffff_top_10dp);
        YYImageView r4 = this.f;
        if (r4 == null) goto L21;
        r4.setImageResource(R.drawable.ico_arrow_back);
        return;
    }

    private final void N3() {
        FriendSymbolView r0 = this.v;
        if (r0 != null) goto L5;
        Intrinsics.x("symbolView");
        r0 = null;
    L5:
        r0.i(this.n);
    }

    private final void O3() {
        YYImageView r0 = this.l;
        if (r0 == null) goto L6;
        r0.setOnClickListener(new v(this));
        return;
    }

    private static final void P3(SingleUserIMTitleLayout r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (p0.a() == false) goto L6;
        return;
    L6:
        if (r3.i == false) goto L8;
        boolean r0 = false;
    L9:
        r3.i = r0;
        a r1 = r3.k;
        if (r1 == null) goto L13;
        Intrinsics.checkNotNullExpressionValue(r4, "v");
        r1.a(r4, r3.i);
        return;
    L13:
        return;
    L8:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20023799").p("function_id", "open_voice").p("act_uid", String.valueOf(r3.n)));
        r0 = true;
        goto L9
    }

    private final void Q3() {
        int r0 = x0.d(R.dimen.im_root_avatar_size) / 2;
        WaveView r1 = this.j;
        if (r1 == null) goto L6;
        r1.setDuration(5000);
        r1.setStyle(Paint.Style.FILL);
        r1.setColor(x0.b(R.color.wave_color));
        r1.setInterpolator(new androidx.interpolator.view.animation.c());
        r1.setInitialRadius(r0);
        return;
    }

    private final void S3() {
        WaveView r0 = this.j;
        if (r0 == null) goto L6;
        r0.o();
        return;
    }

    private final void T3() {
        WaveView r0 = this.j;
        if (r0 == null) goto L6;
        r0.p();
        return;
    }

    private final void V3(final long r3) {
        final com.yy.hiyo.relation.base.potential.a r0 = (com.yy.hiyo.relation.base.potential.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.potential.a.class);
        r0.Qj(new u(r0, r3, this));
    }

    private static final void W3(final com.yy.hiyo.relation.base.potential.a r3, long r4, final SingleUserIMTitleLayout r6, final Integer r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullExpressionValue(r7, "dataType");
        if (r3.fL(r7.intValue()) == false) goto L5;
        new ArrayList().add(Long.valueOf(r4));
        r3.Xw(r4, new w(r6, r3, r7));
    L10:
        if (r3.UH(r7.intValue()) == false) goto L12;
        r3.Xw(r4, new x(r6));
        return;
    L12:
        YYTextView r5 = r6.q;
        if (r5 == null) goto L18;
        r5.setVisibility(8);
        return;
    L18:
        return;
    L5:
        YYTextView r0 = r6.p;
        if (r0 == null) goto L10;
        r0.setVisibility(8);
        goto L10
    }

    private static final void X3(SingleUserIMTitleLayout r2, com.yy.hiyo.relation.base.potential.a r3, Integer r4, UserLabel r5) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r5.getHighDevice() == false) goto L14;
        YYTextView r6 = r2.p;
        if (r6 == null) goto L8;
        r6.setVisibility(0);
    L8:
        YYTextView r7 = r2.p;
        if (r7 == null) goto L31;
        String r8 = "📱";
    L12:
        r7.setText(r8);
        return;
    L31:
        return;
    L14:
        if (r5.getCafe() == false) goto L25;
        Intrinsics.checkNotNullExpressionValue(r4, "dataType");
        if (r3.z3(r4.intValue()) == false) goto L25;
        YYTextView r9 = r2.p;
        if (r9 == null) goto L21;
        r9.setVisibility(0);
    L21:
        r7 = r2.p;
        if (r7 == null) goto L32;
        r8 = "☕️";
        goto L12
    L32:
        return;
    L25:
        YYTextView r10 = r2.p;
        if (r10 == null) goto L33;
        r10.setVisibility(8);
        return;
    }

    private static final void Y3(SingleUserIMTitleLayout r4, UserLabel r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5.getAcList().isEmpty() == false) goto L9;
        YYTextView r6 = r4.q;
        if (r6 == null) goto L27;
        r6.setVisibility(8);
        return;
    L27:
        return;
    L9:
        YYTextView r0 = r4.q;
        if (r0 == null) goto L13;
        r0.setVisibility(0);
    L13:
        Iterator<String> r7 = r5.getAcList().iterator();
        String r1 = "";
    L15:
        if (r7.hasNext() == false) goto L17;
        r1 = r1 + r7.next();
        goto L15
    L17:
        boolean r8 = TextUtils.isEmpty(r1);
        YYTextView r9 = r4.q;
        if (r8 == true) goto L22;
        if (r9 == null) goto L29;
        r9.setText(r1);
        return;
    L29:
        return;
    L22:
        if (r9 == null) goto L30;
        r9.setVisibility(8);
        return;
    }

    private final void a4(UserInfoKS r4) {
        ((g0) ServiceManagerProxy.getService(g0.class)).Qt(r4.uid, new e(this));
    }

    private final void c4(YYTextView r1, UserInfoKS r2) {
        if (r2 == null) goto L7;
        if (r1 == null) goto L8;
        r1.setText(r2.nick);
        return;
    L8:
        return;
    }

    private final void d4(YYImageView r3, int r4) {
        if (r4 != 0) goto L5;
        r3.setBackgroundResource(R.drawable.im_title_mic_portrait_close);
        int r5 = 0;
    L9:
        r3.setTag(R.id.voice_status, r5);
        return;
    L5:
        if (r4 != 1) goto L11;
        r3.setBackgroundResource(R.drawable.im_title_portrati_mic_open);
        r5 = 1;
        goto L9
    }

    private final SimpleMessageFollowView getFollowView() {
        return (SimpleMessageFollowView) this.x.getValue();
    }

    public static /* synthetic */ void r3(SingleUserIMTitleLayout r0, View r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void s3(SingleUserIMTitleLayout r0, com.yy.hiyo.relation.base.potential.a r1, Integer r2, UserLabel r3) {
        X3(r0, r1, r2, r3);
    }

    public static /* synthetic */ void t3(SingleUserIMTitleLayout r0, UserLabel r1) {
        Y3(r0, r1);
    }

    public static /* synthetic */ void u3(com.yy.hiyo.relation.base.potential.a r0, long r1, SingleUserIMTitleLayout r3, Integer r4) {
        W3(r0, r1, r3, r4);
    }

    public static /* synthetic */ void v3(SingleUserIMTitleLayout r0, View r1) {
        P3(r0, r1);
    }

    public static final /* synthetic */ SimpleMessageFollowView w3(SingleUserIMTitleLayout r0) {
        return r0.getFollowView();
    }

    public static final /* synthetic */ HagoOfficialLabel y3(SingleUserIMTitleLayout r0) {
        return r0.t;
    }

    public static final /* synthetic */ TextView z3(SingleUserIMTitleLayout r0) {
        return r0.r;
    }

    public final void R3(@Nullable RecycleImageView r4, @Nullable UserInfoKS r5) {
        int r0 = R.drawable.icon_avatar_default_female;
        if (r5 != null) goto L7;
        if (r4 == null) goto L11;
        r4.setImageResource(R.drawable.icon_avatar_default_female);
        return;
    L11:
        return;
    L7:
        if (r5.sex != UserInfoKS.MALE) goto L9;
        r0 = R.drawable.icon_avatar_default_male;
    L9:
        float r1 = 70;
        com.yy.base.imageloader.g.D(r4, r5.avatar, w0.d(r1), w0.d(r1), r0);
    }

    public final void e4(int r5) {
        if (com.yy.base.g.f == false) goto L5;
        com.yy.base.featurelog.d.b("FTVoice", "updateMyVoiceStatus status = " + r5, new Object[0]);
    L5:
        if (r5 != 0) goto L7;
        this.i = false;
        YYImageView r6 = this.l;
        if (r6 == null) goto L25;
        int r0 = R.drawable.im_title_my_voice_off;
    L20:
        r6.setImageResource(r0);
        return;
    L25:
        return;
    L7:
        if (r5 != 1) goto L9;
        this.i = true;
        r6 = this.l;
        if (r6 == null) goto L24;
        r0 = R.drawable.im_title_my_voice_on;
        goto L20
    L24:
        return;
    L9:
        if (r5 == 2) goto L12;
        return;
    L12:
        if (com.yy.base.g.f == false) goto L22;
        com.yy.base.featurelog.d.b("FTVoice", "updateMyVoiceStatus mIsVoiceOpen = " + this.i, new Object[0]);
        return;
    }

    public final void f4(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "headFrameUrl");
        if (r2.length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L11;
        HeadFrameImageView r1 = this.d;
        if (r1 == null) goto L12;
        r1.setHeadFrame(r2);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r0 = false;
        goto L6
    }

    @NotNull
    public final Point getAvatarPoint() {
        HeadFrameImageView r0 = this.d;
        float r1 = 0.0f;
        if (r0 == null) goto L5;
        float r2 = r0.getX();
    L6:
        HeadFrameImageView r3 = this.d;
        if (r3 == null) goto L10;
        r1 = r3.getY();
    L10:
        return new Point((int) r2, (int) r1);
    L5:
        r2 = 0.0f;
        goto L6
    }

    @Nullable
    public final IMContext getImContext() {
        return this.z;
    }

    @Nullable
    public final Function0<Unit> getOnFollowClick() {
        return this.y;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void i4(int r2) {
        YYImageView r0 = this.g;
        Intrinsics.e(r0);
        d4(r0, r2);
        if (r2 != 0) goto L7;
        this.h = false;
    L5:
        T3();
        return;
    L7:
        if (r2 == 3) goto L5;
        if (r2 != 1) goto L13;
        this.h = true;
        return;
    L13:
        if (r2 == 2) goto L15;
        return;
    L15:
        if (this.i == true) goto L17;
        return;
    L17:
        if (this.h == false) goto L24;
        S3();
        return;
    }

    public final void j4(@Nullable UserInfoKS r7) {
        if (r7 == null) goto L65;
        int r1 = 0;
        Boolean r3 = null;
        if (com.yy.appbase.extensions.f.d(r7) == false) goto L6;
    L23:
        YYImageView r0 = this.l;
        if (r0 == null) goto L26;
        com.yy.weight.extensions.k.E(r0);
    L26:
        YYImageView r2 = this.g;
        if (r2 == null) goto L30;
        r2.setVisibility(8);
    L30:
        this.n = r7.uid;
        YYTextView r4 = this.o;
        if (r4 == null) goto L34;
        r4.setText(r7.nick);
    L34:
        c4(this.o, r7);
        HeadFrameImageView r5 = this.d;
        if (r5 == null) goto L37;
        CircleImageView r6 = r5.getCircleImageView();
    L38:
        R3(r6, r7);
        if (com.yy.appbase.extensions.f.b(r7) == false) goto L50;
        YYImageView r8 = this.m;
        if (r8 == null) goto L44;
        r8.setVisibility(8);
    L44:
        AiDetail r9 = ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).getData().getAiDetail();
        BuyAiButton r10 = this.u;
        if (r10 == null) goto L47;
        com.yy.weight.extensions.k.Y(r10);
    L47:
        BuyAiButton r11 = this.u;
        if (r11 == null) goto L64;
        r11.t3(r9, this.n);
    L64:
        D3(r7);
        a4(r7);
        V3(r7.uid);
        N3();
        K3();
        return;
    L50:
        YYImageView r12 = this.m;
        if (r12 == null) goto L63;
        IMContext r13 = this.z;
        if (r13 == null) goto L59;
        com.yy.im.chatim.data.a r14 = r13.Q();
        if (r14 == null) goto L59;
        r3 = Boolean.valueOf(r14.A());
    L59:
        if ((!com.yy.appbase.extension.a.a(r3)) == true) goto L62;
        r1 = 8;
    L62:
        r12.setVisibility(r1);
    L63:
        getFollowView().lc(this.n, com.yy.hiyo.relation.base.follow.c.a.b("15"));
        goto L64
    L37:
        r6 = null;
        goto L38
    L6:
        if (com.yy.appbase.extensions.f.b(r7) == true) goto L23;
        IMContext r15 = this.z;
        if (r15 == null) goto L12;
        com.yy.im.chatim.data.a r16 = r15.Q();
        if (r16 == null) goto L12;
        Boolean r17 = Boolean.valueOf(r16.A());
    L14:
        if (com.yy.appbase.extension.a.a(r17) == true) goto L23;
        YYImageView r18 = this.l;
        if (r18 == null) goto L19;
        com.yy.weight.extensions.k.Y(r18);
    L19:
        YYImageView r19 = this.g;
        if (r19 == null) goto L30;
        r19.setVisibility(0);
    L12:
        r17 = null;
        goto L14
    L65:
        YYTextView r20 = this.o;
        if (r20 == null) goto L71;
        r20.setText("");
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getFollowView().uc();
    }

    public final void setImContext(@Nullable IMContext r1) {
        this.z = r1;
        M3();
    }

    public final void setMicButtonClickListener(@Nullable a r1) {
        this.k = r1;
    }

    public final void setOnBackButtonClickListener(@Nullable View.OnClickListener r2) {
        YYImageView r0 = this.f;
        if (r0 == null) goto L6;
        r0.setOnClickListener(r2);
        return;
    }

    public final void setOnFollowClick(@Nullable Function0<Unit> r1) {
        this.y = r1;
    }

    public final void setOnTargetUserAvatarClickListener(@Nullable View.OnClickListener r2) {
        HeadFrameImageView r0 = this.d;
        if (r0 == null) goto L6;
        r0.setOnClickListener(r2);
        return;
    }

    public final void setOnTargetUserNameClickListener(@Nullable View.OnClickListener r2) {
        YYTextView r0 = this.o;
        if (r0 == null) goto L6;
        r0.setOnClickListener(r2);
        return;
    }

    public final void setSettingClickListener(@Nullable View.OnClickListener r2) {
        YYImageView r0 = this.m;
        if (r0 == null) goto L6;
        r0.setOnClickListener(r2);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_cp_map", sourceClass = CpModuleData.class)
    public final void updateMap(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if (((com.yy.hiyo.cp.base.a) ServiceManagerProxy.getService(com.yy.hiyo.cp.base.a.class)).gg(this.n) == false) goto L7;
        TextView r4 = this.s;
        if (r4 == null) goto L11;
        com.yy.weight.extensions.k.Y(r4);
        return;
    L11:
        return;
    L7:
        TextView r5 = this.s;
        if (r5 == null) goto L13;
        com.yy.weight.extensions.k.E(r5);
        return;
    }
}
