package com.yy.hiyo.channel.creator.page;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.p1;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.w1;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.anchorfansclub.FansClubServiceData;
import com.yy.hiyo.channel.base.bean.b1;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.creator.bean.ChannelCoverData;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;
import com.yy.hiyo.channel.paidlive.PaidLiveConfigType;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ShowPageTab;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PaidLiveCreatePage extends AbsCommonControlPage implements View.OnClickListener {

    @NotNull
    public static final b A0 = null;

    @NotNull
    private final FragmentActivity O;

    @NotNull
    private final com.yy.hiyo.channel.creator.p P;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.o Q;

    @NotNull
    private final View R;

    @NotNull
    private final YYImageView S;

    @NotNull
    private final YYTextView T;

    @NotNull
    private final RecycleImageView U;

    @NotNull
    private final YYImageView V;

    @NotNull
    private final YYImageView W;

    @Nullable
    private com.yy.hiyo.channel.creator.bean.g a0;

    @NotNull
    private View b0;

    @NotNull
    private View c0;

    @NotNull
    private View d0;

    @Nullable
    private YYFrameLayout e0;

    @Nullable
    private Integer f0;
    private boolean g0;

    @NotNull
    private String h0;

    @NotNull
    private String i0;
    private boolean j0;
    private boolean k0;

    @Nullable
    private RecycleImageView l0;

    @NotNull
    private final kotlin.j m0;

    @NotNull
    private final com.yy.base.event.kvo.helper.a n0;
    private boolean o0;

    @Nullable
    private com.yy.framework.core.ui.l p0;

    @NotNull
    private final kotlin.j q0;

    @NotNull
    private final kotlin.j r0;

    @Nullable
    private b1 s0;
    private int t0;
    private int u0;
    private boolean v0;

    @NotNull
    private final kotlin.j w0;

    @NotNull
    private final kotlin.j x0;

    @NotNull
    private final c y0;

    @NotNull
    private final f z0;

    public static final class a implements com.yy.appbase.callback.b<b1> {
        final /* synthetic */ PaidLiveCreatePage a;

        a(PaidLiveCreatePage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(b1 r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@NotNull b1 r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r3, "ext");
            PaidLiveCreatePage.Ze(this.a, r2);
            PaidLiveCreatePage.Pe(this.a);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements com.yy.mediaservice.e0 {
        final /* synthetic */ PaidLiveCreatePage a;

        c(PaidLiveCreatePage r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.e0
        public void onSuccess() {
            com.yy.base.logger.m.l("PaidLiveCreatePage", "startPreview", new Object[0]);
            PaidLiveCreatePage.Oe(this.a).CH();
        }
    }

    public static final class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ PaidLiveCreatePage a;
        final /* synthetic */ boolean b;

        d(PaidLiveCreatePage r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            YYFrameLayout r3 = PaidLiveCreatePage.Je(this.a);
            if (r3 == null) goto L6;
            r3.setVisibility(8);
        L6:
            this.a.jf(this.b);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            this.a.Cf();
            if (this.b == true) goto L5;
        L7:
            this.a.jf(this.b);
            return;
        L5:
            if (com.yy.appbase.permission.helper.e.z(PaidLiveCreatePage.Ie(this.a)) == false) goto L7;
            this.a.Df();
            goto L7
        }
    }

    public static final class e implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ boolean a;
        final /* synthetic */ PaidLiveCreatePage b;

        e(boolean r1, PaidLiveCreatePage r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            if (this.a == true) goto L5;
            return;
        L5:
            if (com.yy.appbase.permission.helper.e.q(PaidLiveCreatePage.Ie(this.b)) == false) goto L9;
            this.b.Df();
            return;
        }
    }

    public static final class f implements com.yy.appbase.service.callback.m {
        final /* synthetic */ PaidLiveCreatePage a;

        public static final class a implements com.yy.appbase.service.oos.b {
            final /* synthetic */ PaidLiveCreatePage a;
            final /* synthetic */ String b;

            a(PaidLiveCreatePage r1, String r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.appbase.service.oos.b
            public void b(@Nullable UploadObjectRequest r1, int r2, @Nullable Exception r3) {
                ToastUtils.m(this.a.getContext(), R.string.upload_failed, 0);
                this.a.hideLoading();
            }

            @Override // com.yy.appbase.service.oos.b
            public /* synthetic */ boolean c() {
                return com.yy.appbase.service.oos.a.a(this);
            }

            @Override // com.yy.appbase.service.oos.b
            public void d(@Nullable UploadObjectRequest r5) {
                String r1 = "";
                String r2 = null;
                if (PaidLiveCreatePage.Se(this.a, this.b) == true) goto L11;
                this.a.hideLoading();
                PaidLiveCreatePage r0 = this.a;
                if (r5 == null) goto L7;
                r2 = r5.mUrl;
            L7:
                if (r2 == null) goto L10;
                r1 = r2;
            L10:
                r0.setMStaticCover(r1);
                PaidLiveCreatePage r6 = this.a;
                PaidLiveCreatePage.af(r6, r6.getMStaticCover());
                return;
            L11:
                PaidLiveCreatePage.bf(this.a, true);
                PaidLiveCreatePage r3 = this.a;
                if (r5 == null) goto L14;
                r2 = r5.mUrl;
            L14:
                if (r2 == null) goto L17;
                r1 = r2;
            L17:
                PaidLiveCreatePage.Ye(r3, r1);
                PaidLiveCreatePage.Ae(this.a);
            }
        }

        f(PaidLiveCreatePage r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(PaidLiveCreatePage r0) {
            c(r0);
        }

        public static /* synthetic */ void b(PaidLiveCreatePage r0, String r1) {
            d(r0, r1);
        }

        private static final void c(PaidLiveCreatePage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r1.showLoading();
        }

        private static final void d(PaidLiveCreatePage r1, String r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            PaidLiveCreatePage.cf(r1, r2);
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(@Nullable final String r5) {
            if (r5 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            com.yy.base.logger.m.l("PaidLiveCreatePage", "select cover is null", new Object[0]);
            return;
        L12:
            this.a.Md();
            final PaidLiveCreatePage r0 = this.a;
            com.yy.base.taskexecutor.u.W(new n0(r0));
            String r2 = w1.L(r5);
            if (TextUtils.isEmpty(r2) == false) goto L15;
            r2 = ".jpg";
        L15:
            String r3 = "album/" + com.yy.appbase.account.b.n() + '_' + System.currentTimeMillis() + r2;
            com.yy.appbase.service.c0 r4 = ServiceManagerProxy.d();
            if (r4 == null) goto L21;
            com.yy.appbase.service.y r6 = (com.yy.appbase.service.y) r4.U(com.yy.appbase.service.y.class);
            if (r6 == null) goto L21;
            r6.bf(r3, r5, new a(this.a, r5));
        L21:
            if (PaidLiveCreatePage.Se(this.a, r5) == false) goto L23;
            final PaidLiveCreatePage r7 = this.a;
            com.yy.base.taskexecutor.u.q(new o0(r7, r5));
        L23:
            PaidLiveCreatePage.Te(this.a);
            return;
        L5:
            if (r5.length() == 0) goto L8;
            r1 = false;
            goto L9
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void j8() {
            com.yy.appbase.service.callback.l.b(this);
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void onBackPress() {
            com.yy.appbase.service.callback.l.a(this);
        }
    }

    static {
        A0 = new b(null);
    }

    public PaidLiveCreatePage(@NotNull FragmentActivity r6, @NotNull com.yy.hiyo.channel.creator.p r7) {
        Intrinsics.checkNotNullParameter(r6, "mContext");
        Intrinsics.checkNotNullParameter(r7, "uiCallback");
        super(r6, r7);
        this.O = r6;
        this.P = r7;
        this.h0 = "";
        this.i0 = "";
        this.m0 = kotlin.k.a(LazyThreadSafetyMode.NONE, PaidLiveCreatePage$radioSP$2.INSTANCE);
        this.n0 = new com.yy.base.event.kvo.helper.a(this);
        this.q0 = kotlin.k.b(new PaidLiveCreatePage$configPanelView$2(this));
        this.r0 = kotlin.k.b(PaidLiveCreatePage$createService$2.INSTANCE);
        this.t0 = getRadioSP().getInt("last_paid_live_price", -1);
        this.u0 = getRadioSP().getInt("last_paid_live_audience_num", -1);
        this.v0 = getRadioSP().getBoolean("is_last_paid_live_price_custom", false);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r2 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.o r9 = com.yy.hiyo.channel.creator.databinding.o.c(r2, this, true);     // Catch: Exception -> L5
    L7:
        this.Q = r9;
        YYConstraintLayout r0 = r9.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.R = r0;
        View r1 = findViewById(R.id.icon_back_iv_room_create);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.icon_back_iv_room_create)");
        YYImageView r3 = (YYImageView) r1;
        this.S = r3;
        View r4 = findViewById(R.id.create_btn_room_create);
        Intrinsics.checkNotNullExpressionValue(r4, "findViewById(R.id.create_btn_room_create)");
        this.T = (YYTextView) r4;
        View r5 = findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.iv_avatar)");
        RecycleImageView r10 = (RecycleImageView) r5;
        this.U = r10;
        View r11 = findViewById(R.id.ivThinFace);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.ivThinFace)");
        this.V = (YYImageView) r11;
        View r12 = findViewById(R.id.ivMask);
        Intrinsics.checkNotNullExpressionValue(r12, "findViewById(R.id.ivMask)");
        this.W = (YYImageView) r12;
        View r13 = findViewById(R.id.vTopShade);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.vTopShade)");
        this.c0 = r13;
        View r14 = findViewById(R.id.vBottomShade);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.vBottomShade)");
        this.d0 = r14;
        this.l0 = (RecycleImageView) findViewById(R.id.mShowSnapshot);
        r9.q.setVisibility(8);
        View r15 = findViewById(R.id.vPreviewBg);
        Intrinsics.checkNotNullExpressionValue(r15, "findViewById(R.id.vPreviewBg)");
        this.b0 = r15;
        YYFrameLayout r16 = (YYFrameLayout) findViewById(R.id.mVideoPreviewView);
        this.e0 = r16;
        if (r16 == null) goto L11;
        r16.removeAllViews();
    L11:
        if (this.P.XN() == true) goto L13;
    L18:
        r10.setOnClickListener(this);
        setMCurrentPid("radio");
        initView();
        bd();
        wf();
        lf();
        ed();
        ad();
        uf();
        StatusBarManager r17 = StatusBarManager.INSTANCE;
        Context r18 = getContext();
        Intrinsics.f(r18, "null cannot be cast to non-null type android.app.Activity");
        r17.offsetView((Activity) r18, r3);
        Context r19 = getContext();
        Intrinsics.f(r19, "null cannot be cast to non-null type android.app.Activity");
        r17.offsetView((Activity) r19, getSecretIv());
        b1 r20 = getCreateService().a().getPaidLiveConfig();
        this.s0 = r20;
        if (r20 != null) goto L21;
        ((com.yy.hiyo.channel.base.service.a1) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.a1.class)).c7("", new a(this));
    L22:
        this.w0 = kotlin.k.b(new PaidLiveCreatePage$priceSelectCallback$2(this));
        this.x0 = kotlin.k.b(new PaidLiveCreatePage$audienceNumSelectCallback$2(this));
        this.y0 = new c(this);
        this.z0 = new f(this);
        return;
    L21:
        tf();
        goto L22
    L13:
        if (this.P.SF().getRadioVideoPermission() == false) goto L18;
        com.yy.hiyo.channel.creator.bean.g r21 = this.a0;
        if (r21 == null) goto L18;
        r21.l(true);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r22 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r22, "from(context)");
        r9 = com.yy.hiyo.channel.creator.databinding.o.c(r22, this, true);
        goto L7
    }

    public static final /* synthetic */ void Ae(PaidLiveCreatePage r0) {
        r0.df();
    }

    private final void Af() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.camera.base.a r1 = (com.yy.hiyo.camera.base.a) r0.U(com.yy.hiyo.camera.base.a.class);
        if (r1 == null) goto L9;
        r1.Zq();
        return;
    L9:
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.channel.creator.databinding.o Be(PaidLiveCreatePage r0) {
        return r0.Q;
    }

    private static final void Bf(PaidLiveCreatePage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.isAttachToWindow() == true) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_room_page_show").p("gid", "radio").p("is_paidlive", "1");
        Intrinsics.checkNotNullExpressionValue(r3, "buildHiidoEvent(EVENT_ID… .put(\"is_paidlive\", \"1\")");
        com.yy.appbase.extensions.e.b(r3);
    }

    public static final /* synthetic */ com.yy.framework.core.ui.l De(PaidLiveCreatePage r0) {
        return r0.p0;
    }

    public static final /* synthetic */ int Ee(PaidLiveCreatePage r0) {
        return r0.u0;
    }

    public static final /* synthetic */ int Fe(PaidLiveCreatePage r0) {
        return r0.t0;
    }

    private final void Ff(String r1) {
    }

    private final void Hf(boolean r5) {
        int r1 = 0;
        this.b0.setVisibility(0);
        YYFrameLayout r0 = this.e0;
        if (r0 != null) goto L6;
    L9:
        View r2 = this.c0;
        YYFrameLayout r3 = this.e0;
        if (r3 == null) goto L12;
        int r4 = r3.getVisibility();
    L13:
        r2.setVisibility(r4);
        View r6 = this.d0;
        YYFrameLayout r7 = this.e0;
        if (r7 == null) goto L16;
        int r8 = r7.getVisibility();
    L17:
        r6.setVisibility(r8);
        this.Q.m.setVisibility(8);
        this.Q.k.setVisibility(8);
        gf();
        if (r5 == true) goto L20;
        Cf();
    L20:
        this.R.setBackground(null);
        return;
    L16:
        r8 = 8;
        goto L17
    L12:
        r4 = 8;
        goto L13
    L6:
        if (com.yy.appbase.permission.helper.e.q(this.O) == true) goto L8;
        r1 = 8;
    L8:
        r0.setVisibility(r1);
        goto L9
    }

    public static final /* synthetic */ FragmentActivity Ie(PaidLiveCreatePage r0) {
        return r0.O;
    }

    public static final /* synthetic */ YYFrameLayout Je(PaidLiveCreatePage r0) {
        return r0.e0;
    }

    public static final /* synthetic */ b1 Ke(PaidLiveCreatePage r0) {
        return r0.s0;
    }

    public static final /* synthetic */ SharedPreferences Le(PaidLiveCreatePage r0) {
        return r0.getRadioSP();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.creator.p Oe(PaidLiveCreatePage r0) {
        return r0.P;
    }

    public static final /* synthetic */ void Pe(PaidLiveCreatePage r0) {
        r0.tf();
    }

    public static final /* synthetic */ boolean Re(PaidLiveCreatePage r0) {
        return r0.v0;
    }

    public static final /* synthetic */ boolean Se(PaidLiveCreatePage r0, String r1) {
        return r0.yf(r1);
    }

    public static final /* synthetic */ void Te(PaidLiveCreatePage r0) {
        r0.Af();
    }

    public static final /* synthetic */ void Ue(PaidLiveCreatePage r0, int r1) {
        r0.u0 = r1;
    }

    public static final /* synthetic */ void Ve(PaidLiveCreatePage r0, int r1) {
        r0.t0 = r1;
    }

    public static final /* synthetic */ void Xe(PaidLiveCreatePage r0, boolean r1) {
        r0.v0 = r1;
    }

    public static final /* synthetic */ void Ye(PaidLiveCreatePage r0, String r1) {
        r0.h0 = r1;
    }

    public static final /* synthetic */ void Ze(PaidLiveCreatePage r0, b1 r1) {
        r0.s0 = r1;
    }

    public static final /* synthetic */ void af(PaidLiveCreatePage r0, String r1) {
        r0.setShowAvatar(r1);
    }

    public static final /* synthetic */ void bf(PaidLiveCreatePage r0, boolean r1) {
        r0.j0 = r1;
    }

    public static final /* synthetic */ void cf(PaidLiveCreatePage r0, String r1) {
        r0.Ff(r1);
    }

    private final void df() {
        if (this.k0 == true) goto L5;
        return;
    L5:
        if (this.j0 == false) goto L9;
        hideLoading();
        com.yy.appbase.ui.dialog.i0 r0 = new com.yy.appbase.ui.dialog.i0.d().c(true).g(" ").f(com.yy.base.utils.x0.k(R.string.dialog_ok)).e(com.yy.base.utils.x0.k(R.string.show_create_dialog_video_auditing)).j(com.yy.base.utils.x0.k(R.string.show_create_cover_is_auditing)).a();
        this.P.showDialog(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60088685").p("function_id", "page_upload_video_success_click"));
        return;
    }

    private final void ef() {
        kf();
        FansClubServiceData r0 = ((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.c().U(com.yy.hiyo.channel.anchorfansclub.b.class)).a();
        this.n0.d(r0);
        this.o0 = true;
    }

    private final void ff() {
        com.yy.base.logger.m.l("PaidLiveCreatePage", "captureLiveSnapshot", new Object[0]);
        ((com.yy.mediaservice.d0) ServiceManagerProxy.getService(com.yy.mediaservice.d0.class)).O5(null);
    }

    private final PaidLiveCreatePage$audienceNumSelectCallback$2.a getAudienceNumSelectCallback() {
        return (PaidLiveCreatePage$audienceNumSelectCallback$2.a) this.x0.getValue();
    }

    private final com.yy.hiyo.channel.paidlive.e getConfigPanelView() {
        return (com.yy.hiyo.channel.paidlive.e) this.q0.getValue();
    }

    private final com.yy.hiyo.channel.creator.service.c getCreateService() {
        return (com.yy.hiyo.channel.creator.service.c) this.r0.getValue();
    }

    private final PaidLiveCreatePage$priceSelectCallback$2.a getPriceSelectCallback() {
        return (PaidLiveCreatePage$priceSelectCallback$2.a) this.w0.getValue();
    }

    private final SharedPreferences getRadioSP() {
        return (SharedPreferences) this.m0.getValue();
    }

    private final SharedPreferences getRadioVideoSp() {
        return com.yy.hiyo.voice.base.channelvoice.c.a.b();
    }

    private final String getVideoSnapshotFilePath() {
        StringBuilder r1 = new StringBuilder();
        r1.append(w1.d0());
        String r2 = File.separator;
        r1.append(r2);
        r1.append("video_cover");
        r1.append(r2);
        r1.append(System.currentTimeMillis());
        r1.append(".jpg");
        File r0 = new File(r1.toString());
        File r3 = r0.getParentFile();
        if (r3.exists() == true) goto L5;
        w1.b(r3.getAbsolutePath(), true);
    L5:
        String r4 = r0.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r4, "file.absolutePath");
        return r4;
    }

    private final void gf() {
        if (p1.b.a() == false) goto L5;
        return;
    L5:
        Integer r0 = this.f0;
        if (r0 == null) goto L11;
        if (r0 != null) goto L9;
        return;
    L9:
        if (r0.intValue() >= 2) goto L14;
        this.Q.m.setVisibility(0);
        this.Q.k.setVisibility(0);
        return;
    L14:
        return;
    L11:
        new com.yy.hiyo.channel.cbase.module.radio.config.c().af(new m0(this));
    }

    private static final void hf(PaidLiveCreatePage r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.f0 = r2;
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
        if (r2.intValue() >= 2) goto L6;
        r1.Q.m.setVisibility(0);
        r1.Q.k.setVisibility(0);
        return;
    }

    public static /* synthetic */ void ie(PaidLiveCreatePage r0, Integer r1) {
        hf(r0, r1);
    }

    private final void initView() {
        Hf(true);
        int r0 = this.t0;
        if (r0 <= 0) goto L5;
        this.Q.w.setText(String.valueOf(r0));
    L5:
        int r1 = this.u0;
        if (r1 <= 0) goto L9;
        this.Q.u.setText(String.valueOf(r1));
        return;
    }

    private final void kf() {
        if (this.o0 == true) goto L5;
        return;
    L5:
        this.n0.a();
        this.o0 = false;
    }

    private final void lf() {
        this.T.setOnClickListener(new g0(this));
        this.S.setOnClickListener(new h0(this));
        this.Q.m.setOnClickListener(new i0(this));
        this.Q.k.setOnClickListener(new j0(this));
        this.Q.p.setOnClickListener(new k0(this));
        this.Q.o.setOnClickListener(new l0(this));
    }

    private static final void mf(PaidLiveCreatePage r9, View r10) {
        Intrinsics.checkNotNullParameter(r9, "this$0");
        b1 r11 = r9.s0;
        if (r11 == null) goto L19;
        List<Long> r12 = r11.g();
        if (r12 == null) goto L20;
        r9.getConfigPanelView().setCallback(r9.getAudienceNumSelectCallback());
        com.yy.hiyo.channel.paidlive.e r0 = r9.getConfigPanelView();
        String r1 = com.yy.base.utils.x0.k(R.string.title_paid_live_audience);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.title_paid_live_audience)");
        String r2 = com.yy.base.utils.x0.k(R.string.tips_paid_live_audience_setting);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.tips_…id_live_audience_setting)");
        ArrayList r3 = new ArrayList(kotlin.collections.r.w(r12, 10));
        Iterator<T> r13 = r12.iterator();
    L8:
        if (r13.hasNext() == false) goto L14;
        long r4 = ((Number) r13.next()).longValue();
        String r7 = String.valueOf(r4);
        int r5 = (int) r4;
        PaidLiveConfigType r6 = PaidLiveConfigType.Number;
        if (r9.u0 != r5) goto L12;
        boolean r8 = true;
    L13:
        r3.add(new com.yy.hiyo.channel.paidlive.a(r7, r5, r6, r8));
        goto L8
    L12:
        r8 = false;
        goto L13
    L14:
        com.yy.framework.core.ui.l r14 = r0.D(r1, r2, r3);
        r9.p0 = r14;
        r9.P.fb(r14);
        com.yy.hiyo.channel.cbase.channelhiido.d.a.j();
        return;
    L20:
        return;
    }

    private static final void nf(PaidLiveCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Pd();
        if (r0.Nc() == true) goto L5;
        return;
    L5:
        r0.m763if(true);
    }

    public static /* synthetic */ void oe(PaidLiveCreatePage r0, View r1) {
        pf(r0, r1);
    }

    public static /* synthetic */ void pe(PaidLiveCreatePage r0, View r1) {
        nf(r0, r1);
    }

    private static final void pf(PaidLiveCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Ef();
        r0.P.onBack();
    }

    private static final void qf(PaidLiveCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P.w6();
    }

    public static /* synthetic */ void re(PaidLiveCreatePage r0, View r1) {
        qf(r0, r1);
    }

    private static final void rf(PaidLiveCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P.Nq();
    }

    public static /* synthetic */ void se(PaidLiveCreatePage r0) {
        Bf(r0);
    }

    private final void setShowAvatar(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        com.yy.base.imageloader.g.Q(this.U, r3 + x1.s(75));
        return;
    }

    private static final void sf(PaidLiveCreatePage r8, View r9) {
        Intrinsics.checkNotNullParameter(r8, "this$0");
        b1 r10 = r8.s0;
        if (r10 == null) goto L43;
        List<Long> r11 = r10.f();
        if (r11 == null) goto L44;
        r8.getConfigPanelView().setCallback(r8.getPriceSelectCallback());
        ArrayList r0 = new ArrayList(kotlin.collections.r.w(r11, 10));
        Iterator<T> r12 = r11.iterator();
    L7:
        boolean r2 = false;
        if (r12.hasNext() == false) goto L23;
        long r4 = ((Number) r12.next()).longValue();
        if (r4 < 0) goto L17;
        String r6 = String.valueOf(r4);
        int r5 = (int) r4;
        PaidLiveConfigType r7 = PaidLiveConfigType.Price;
        if (r8.v0 == false) goto L14;
    L16:
        com.yy.hiyo.channel.paidlive.a r1 = new com.yy.hiyo.channel.paidlive.a(r6, r5, r7, r2);
    L22:
        r0.add(r1);
        goto L7
    L14:
        if (r8.t0 != r5) goto L16;
        r2 = true;
        goto L16
    L17:
        boolean r3 = r8.v0;
        if (r3 == false) goto L20;
        int r13 = r8.t0;
    L21:
        r1 = new com.yy.hiyo.channel.paidlive.a("custom", r13, PaidLiveConfigType.Price, r3);
        goto L22
    L20:
        r13 = (int) r4;
        goto L21
    L23:
        Iterator r14 = r0.iterator();
    L25:
        if (r14.hasNext() == false) goto L29;
        Object r15 = r14.next();
        if (((com.yy.hiyo.channel.paidlive.a) r15).c() == false) goto L25;
    L30:
        if (r15 != null) goto L35;
        com.yy.hiyo.channel.paidlive.a r16 = (com.yy.hiyo.channel.paidlive.a) kotlin.collections.r.j0(r0);
        if (r16 == null) goto L35;
        r16.e(true);
    L35:
        com.yy.hiyo.channel.paidlive.e r17 = r8.getConfigPanelView();
        String r18 = com.yy.base.utils.x0.k(R.string.title_paid_live_price);
        Intrinsics.checkNotNullExpressionValue(r18, "getString(R.string.title_paid_live_price)");
        b1 r19 = r8.s0;
        Intrinsics.e(r19);
        String r20 = com.yy.base.utils.x0.l(R.string.tips_paid_live_price_setting, new Object[]{com.yy.base.utils.p1.z((int) r19.e(), R.plurals.x_second_unit_plus)});
        Intrinsics.checkNotNullExpressionValue(r20, "getString(\n             …  )\n                    )");
        com.yy.framework.core.ui.l r21 = r17.D(r18, r20, r0);
        r8.p0 = r21;
        r8.P.fb(r21);
        com.yy.hiyo.channel.cbase.channelhiido.d.a.k();
        return;
    L29:
        r15 = null;
        goto L30
    L44:
        return;
    }

    private final void tf() {
        com.yy.weight.extensions.k.w(this, new PaidLiveCreatePage$initPaidLiveConfig$1(this));
    }

    public static /* synthetic */ void ue(PaidLiveCreatePage r0, View r1) {
        rf(r0, r1);
    }

    private final void uf() {
        YYImageView r0 = getSecretIv();
        if (r0 == null) goto L6;
        r0.setVisibility(0);
    L6:
        YYImageView r1 = getSecretIv();
        if (r1 == null) goto L9;
        r1.setImageResource(R.drawable.icon_enable_secure_screen);
    L9:
        YYImageView r2 = getSecretIv();
        if (r2 == null) goto L13;
        r2.setOnClickListener(new e0(this));
        return;
    }

    private static final void vf(PaidLiveCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        ToastUtils.l(r0.getContext(), R.string.tips_paied_live_room_enable_screenshot);
    }

    public static /* synthetic */ void we(PaidLiveCreatePage r0, View r1) {
        mf(r0, r1);
    }

    private final void wf() {
        String r1 = com.yy.base.utils.x0.k(R.string.room_type_chat);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.room_type_chat)");
        com.yy.hiyo.channel.creator.bean.g r0 = new com.yy.hiyo.channel.creator.bean.g("radio", 14, r1, ShowPageTab.SPT_PAID_SHOW.getValue());
        r0.l(true);
        this.a0 = r0;
    }

    public static /* synthetic */ void xe(PaidLiveCreatePage r0, View r1) {
        sf(r0, r1);
    }

    private final boolean xf() {
        boolean r0 = d1.g("key_video_cover_support_black_device", false);
        if (com.yy.base.g.a() != 1) goto L5;
        boolean r2 = true;
    L6:
        com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r4 instanceof q2) == false) goto L9;
        boolean r5 = ((q2) r4).a().b0;
    L10:
        if (r0 == true) goto L13;
        if (r2 == true) goto L13;
        if (r5 == false) goto L13;
        return false;
    L13:
        return true;
    L9:
        r5 = true;
        goto L10
    L5:
        r2 = false;
        goto L6
    }

    private final boolean yf(String r2) {
        return Intrinsics.c(".mp4", w1.L(r2));
    }

    public static /* synthetic */ void ze(PaidLiveCreatePage r0, View r1) {
        vf(r0, r1);
    }

    public final void Cf() {
        YYFrameLayout r0 = this.e0;
        if (r0 == null) goto L7;
        r0.setVisibility(0);
    L7:
        if (this.g0 == false) goto L9;
        return;
    L9:
        this.g0 = true;
        boolean r5 = getRadioVideoSp().getBoolean("CAMERA_TYPE", true);
        YYFrameLayout r4 = this.e0;
        if (r4 == null) goto L17;
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L18;
        com.yy.mediaservice.d0 r3 = (com.yy.mediaservice.d0) r1.U(com.yy.mediaservice.d0.class);
        if (r3 == null) goto L19;
        com.yy.mediaservice.d0.a.a(r3, r4, r5, false, false, 12, null);
        return;
    L19:
        return;
    L18:
        return;
    }

    public final void Df() {
        d1.x("key_party_start_day", System.currentTimeMillis());
        com.yy.base.logger.m.l("PaidLiveCreatePage", "startRoom enterChannel", new Object[0]);
        if (this.t0 > 0) goto L5;
        return;
    L5:
        if (this.u0 <= 0) goto L10;
        SharedPreferences.Editor r0 = getRadioSP().edit();
        Intrinsics.checkNotNullExpressionValue(r0, "editor");
        r0.putInt("last_paid_live_price", this.t0);
        r0.putInt("last_paid_live_audience_num", this.u0);
        r0.apply();
        ff();
        com.yy.hiyo.channel.creator.bean.i r1 = new com.yy.hiyo.channel.creator.bean.i(getInputContent(), getRoomType(), getEnterMode(), getMLockEnterMode(), getRoomPassword());
        r1.n(getMStaticCover());
        r1.p(this.i0);
        r1.q(this.h0);
        r1.m(this.t0);
        r1.l(this.u0);
        this.P.c4(r1);
        RoomTrack.INSTANCE.reportRadioVideo();
        return;
    }

    public final void Ef() {
        if (this.g0 == true) goto L5;
        return;
    L5:
        this.g0 = false;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.mediaservice.d0 r1 = (com.yy.mediaservice.d0) r0.U(com.yy.mediaservice.d0.class);
        if (r1 == null) goto L12;
        r1.stopPreview();
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void F6() {
        Bitmap r0 = ((com.yy.mediaservice.d0) ServiceManagerProxy.getService(com.yy.mediaservice.d0.class)).Fp();
        if (r0 == null) goto L6;
        com.yy.base.logger.m.l("PaidLiveCreatePage", "setSnapShot", new Object[0]);
        this.Q.q.setImageBitmap(r0);
        this.Q.q.setVisibility(0);
        return;
    }

    public final void Gf() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.mediaservice.d0 r1 = (com.yy.mediaservice.d0) r0.U(com.yy.mediaservice.d0.class);
        if (r1 == null) goto L9;
        r1.jy(this.y0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void K4() {
        Gf();
        Ef();
        com.yy.framework.core.ui.l r0 = this.p0;
        if (r0 == null) goto L6;
        this.P.sC(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void T5() {
        super.T5();
        if (com.yy.appbase.permission.helper.e.q(this.O) == false) goto L5;
        zf();
        Cf();
    L5:
        com.yy.base.taskexecutor.u.X(new f0(this), 700);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void Uc() {
        m763if(false);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public boolean c() {
        return true;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void ge(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
        com.yy.hiyo.channel.creator.bean.g r0 = this.a0;
        if (r0 == null) goto L7;
        r0.i(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public YYTextView getChannelItem() {
        return null;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @NotNull
    public String getCurrentInput() {
        return getInput();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public RecycleImageView getGroupCover() {
        return null;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @NotNull
    public YYEditText getInputEt() {
        View r0 = findViewById(R.id.input_et_room_create);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.input_et_room_create)");
        return (YYEditText) r0;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public RecycleImageView getPermissionIv() {
        return null;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public YYTextView getPermissionTextView() {
        return null;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public View getRedDotSecureView() {
        return findViewById(R.id.red_dot_secure_screen);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public com.yy.hiyo.channel.creator.bean.g getRoomType() {
        com.yy.hiyo.channel.creator.bean.g r0 = this.a0;
        if (r0 == null) goto L6;
        r0.k(14);
    L6:
        com.yy.hiyo.channel.creator.bean.g r1 = this.a0;
        if (r1 == null) goto L11;
        r1.l(true);
    L11:
        return this.a0;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public YYImageView getSecretIv() {
        return (YYImageView) findViewById(R.id.icon_set_secure_screen);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public SharePlatformView getShareView() {
        return null;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public int getType() {
        return 8;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public final void m763if(boolean r4) {
        if (com.yy.appbase.permission.helper.e.q(this.O) == false) goto L11;
        if (com.yy.appbase.permission.helper.e.z(this.O) == false) goto L11;
        if (r4 == false) goto L8;
        Df();
        return;
    L8:
        Cf();
        return;
    L11:
        if (com.yy.appbase.permission.helper.e.q(this.O) == true) goto L13;
        com.yy.appbase.permission.i r0 = new com.yy.appbase.permission.i(6);
        com.yy.appbase.permission.helper.e.C(this.O, r0, new d(this, r4));
        return;
    L13:
        Cf();
        jf(r4);
    }

    public final void jf(boolean r3) {
        if (com.yy.appbase.permission.helper.e.z(this.O) == true) goto L6;
        com.yy.appbase.permission.helper.e.J(this.O, new e(r3, this));
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ef();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r6) {
        if (r6 != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        if (r7 == false) goto L20;
        com.yy.base.utils.a0.b(getContext(), this.Q.h);
        this.j0 = false;
        this.k0 = false;
        if (xf() == false) goto L12;
        int r8 = 2;
    L13:
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L18;
        com.yy.hiyo.camera.base.a r3 = (com.yy.hiyo.camera.base.a) r2.U(com.yy.hiyo.camera.base.a.class);
        if (r3 == null) goto L18;
        r3.xx("showCreateAvatarEdit", this.z0, r8);
    L18:
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_ROOM_COVER});
        Ld();
        return;
    L12:
        r8 = 12;
        goto L13
    L20:
        return;
    L5:
        if (r6.getId() != R.id.iv_avatar) goto L7;
        r7 = true;
        goto L8
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        kf();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void setCover(@Nullable ChannelCoverData r2) {
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        if (r2 != null) goto L7;
        return;
    L7:
        if (CommonExtensionsKt.k(r2.getUrl()) == false) goto L10;
        setMStaticCover(r2.getUrl());
        setShowAvatar(r2.getUrl());
        setMCoverIsEmpty(false);
    L10:
        if (r2.isAuditing() == false) goto L12;
        this.Q.v.setTextColor(com.yy.base.utils.x0.b(R.color.color_ffc102));
        YYTextView r3 = this.Q.v;
        int r0 = R.string.show_create_cover_is_auditing;
    L13:
        r3.setText(com.yy.base.utils.x0.k(r0));
        return;
    L12:
        this.Q.v.setTextColor(-1);
        r3 = this.Q.v;
        r0 = R.string.channel_create_cover_change;
        goto L13
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void setPluginMode(int r1) {
        Hf(true);
    }

    public final void zf() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.mediaservice.d0 r1 = (com.yy.mediaservice.d0) r0.U(com.yy.mediaservice.d0.class);
        if (r1 == null) goto L9;
        r1.eE(this.y0);
        return;
    L9:
        return;
    }
}
