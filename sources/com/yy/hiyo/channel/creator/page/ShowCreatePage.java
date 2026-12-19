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
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.p1;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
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
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.anchorfansclub.FansClubServiceData;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.creator.bean.ChannelCoverData;
import com.yy.hiyo.channel.creator.widget.FansClubGuideView;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.webservice.WebEnvSettings;
import java.io.File;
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
public final class ShowCreatePage extends AbsCommonControlPage implements View.OnClickListener {

    @NotNull
    private static final a x0 = null;

    @NotNull
    private final FragmentActivity O;

    @NotNull
    private final com.yy.hiyo.channel.creator.p P;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.s Q;

    @NotNull
    private final View R;

    @NotNull
    private final YYImageView S;

    @NotNull
    private final YYTextView T;

    @NotNull
    private final RecycleImageView U;

    @NotNull
    private final YYTextView V;

    @NotNull
    private final YYImageView W;

    @NotNull
    private final YYImageView a0;

    @Nullable
    private com.yy.hiyo.channel.creator.bean.g b0;
    private boolean c0;

    @NotNull
    private View d0;

    @NotNull
    private View e0;

    @NotNull
    private View f0;

    @Nullable
    private YYFrameLayout g0;

    @Nullable
    private Integer h0;
    private boolean i0;

    @NotNull
    private String j0;

    @NotNull
    private String k0;
    private boolean l0;
    private boolean m0;

    @Nullable
    private RecycleImageView n0;

    @NotNull
    private final YYTextView o0;

    @NotNull
    private final YYImageView p0;

    @Nullable
    private com.yy.hiyo.highlight.a q0;

    @NotNull
    private final kotlin.j r0;

    @NotNull
    private final com.yy.base.event.kvo.helper.a s0;
    private boolean t0;
    private boolean u0;

    @NotNull
    private final b v0;

    @NotNull
    private final e w0;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.mediaservice.e0 {
        final /* synthetic */ ShowCreatePage a;

        b(ShowCreatePage r1) {
            this.a = r1;
        }

        @Override // com.yy.mediaservice.e0
        public void onSuccess() {
            com.yy.base.logger.m.l("ShowCreatePage", "startPreview", new Object[0]);
            ShowCreatePage.Ie(this.a).CH();
        }
    }

    public static final class c implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ ShowCreatePage a;
        final /* synthetic */ boolean b;

        c(ShowCreatePage r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            YYFrameLayout r3 = ShowCreatePage.Ee(this.a);
            if (r3 == null) goto L6;
            r3.setVisibility(8);
        L6:
            this.a.df(this.b);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            this.a.wf();
            if (this.b == true) goto L5;
        L7:
            this.a.df(this.b);
            return;
        L5:
            if (com.yy.appbase.permission.helper.e.z(ShowCreatePage.Ae(this.a)) == false) goto L7;
            this.a.xf();
            goto L7
        }
    }

    public static final class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ boolean a;
        final /* synthetic */ ShowCreatePage b;

        d(boolean r1, ShowCreatePage r2) {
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
            if (com.yy.appbase.permission.helper.e.q(ShowCreatePage.Ae(this.b)) == false) goto L9;
            this.b.xf();
            return;
        }
    }

    public static final class e implements com.yy.appbase.service.callback.m {
        final /* synthetic */ ShowCreatePage a;

        public static final class a implements com.yy.appbase.service.oos.b {
            final /* synthetic */ ShowCreatePage a;
            final /* synthetic */ String b;

            a(ShowCreatePage r1, String r2) {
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
                if (ShowCreatePage.Je(this.a, this.b) == true) goto L11;
                this.a.hideLoading();
                ShowCreatePage r0 = this.a;
                if (r5 == null) goto L7;
                r2 = r5.mUrl;
            L7:
                if (r2 == null) goto L10;
                r1 = r2;
            L10:
                r0.setMStaticCover(r1);
                ShowCreatePage r6 = this.a;
                ShowCreatePage.Re(r6, r6.getMStaticCover());
                return;
            L11:
                ShowCreatePage.Se(this.a, true);
                ShowCreatePage r3 = this.a;
                if (r5 == null) goto L14;
                r2 = r5.mUrl;
            L14:
                if (r2 == null) goto L17;
                r1 = r2;
            L17:
                ShowCreatePage.Pe(r3, r1);
                ShowCreatePage.ze(this.a);
            }
        }

        e(ShowCreatePage r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(ShowCreatePage r0) {
            c(r0);
        }

        public static /* synthetic */ void b(ShowCreatePage r0, String r1) {
            d(r0, r1);
        }

        private static final void c(ShowCreatePage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r1.showLoading();
        }

        private static final void d(ShowCreatePage r1, String r2) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            ShowCreatePage.Ue(r1, r2);
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(@Nullable final String r5) {
            if (r5 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            com.yy.base.logger.m.l("ShowCreatePage", "select cover is null", new Object[0]);
            return;
        L12:
            this.a.Md();
            final ShowCreatePage r0 = this.a;
            com.yy.base.taskexecutor.u.W(new z0(r0));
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
            if (ShowCreatePage.Je(this.a, r5) == false) goto L23;
            final ShowCreatePage r7 = this.a;
            com.yy.base.taskexecutor.u.q(new a1(r7, r5));
        L23:
            ShowCreatePage.Le(this.a);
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
        x0 = new a(null);
    }

    public ShowCreatePage(@NotNull FragmentActivity r6, @NotNull com.yy.hiyo.channel.creator.p r7) {
        Intrinsics.checkNotNullParameter(r6, "mContext");
        Intrinsics.checkNotNullParameter(r7, "uiCallback");
        super(r6, r7);
        this.O = r6;
        this.P = r7;
        this.j0 = "";
        this.k0 = "";
        this.r0 = kotlin.k.a(LazyThreadSafetyMode.NONE, ShowCreatePage$radioSP$2.INSTANCE);
        this.s0 = new com.yy.base.event.kvo.helper.a(this);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.s r9 = com.yy.hiyo.channel.creator.databinding.s.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        this.Q = r9;
        YYConstraintLayout r0 = r9.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        this.R = r0;
        DyResLoader r2 = DyResLoader.a;
        YYSvgaImageView r3 = r9.u;
        com.yy.hiyo.dyres.inner.d r4 = com.yy.hiyo.channel.creator.n.g;
        Intrinsics.checkNotNullExpressionValue(r4, "bg_channel_radio_top");
        r2.m(r3, r4, false);
        YYSvgaImageView r5 = r9.t;
        com.yy.hiyo.dyres.inner.d r10 = com.yy.hiyo.channel.creator.n.f;
        Intrinsics.checkNotNullExpressionValue(r10, "bg_channel_radio_bottom");
        r2.m(r5, r10, false);
        View r11 = findViewById(R.id.icon_back_iv_room_create);
        Intrinsics.checkNotNullExpressionValue(r11, "findViewById(R.id.icon_back_iv_room_create)");
        YYImageView r12 = (YYImageView) r11;
        this.S = r12;
        View r13 = findViewById(R.id.create_btn_room_create);
        Intrinsics.checkNotNullExpressionValue(r13, "findViewById(R.id.create_btn_room_create)");
        this.T = (YYTextView) r13;
        View r14 = findViewById(R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(r14, "findViewById(R.id.iv_avatar)");
        RecycleImageView r15 = (RecycleImageView) r14;
        this.U = r15;
        View r16 = findViewById(R.id.tvRadioChange);
        Intrinsics.checkNotNullExpressionValue(r16, "findViewById(R.id.tvRadioChange)");
        this.V = (YYTextView) r16;
        View r17 = findViewById(R.id.ivThinFace);
        Intrinsics.checkNotNullExpressionValue(r17, "findViewById(R.id.ivThinFace)");
        this.W = (YYImageView) r17;
        View r18 = findViewById(R.id.ivMask);
        Intrinsics.checkNotNullExpressionValue(r18, "findViewById(R.id.ivMask)");
        this.a0 = (YYImageView) r18;
        View r19 = findViewById(R.id.vTopShade);
        Intrinsics.checkNotNullExpressionValue(r19, "findViewById(R.id.vTopShade)");
        this.e0 = r19;
        View r20 = findViewById(R.id.vBottomShade);
        Intrinsics.checkNotNullExpressionValue(r20, "findViewById(R.id.vBottomShade)");
        this.f0 = r20;
        this.n0 = (RecycleImageView) findViewById(R.id.mShowSnapshot);
        RecycleImageView r21 = r9.o;
        if (r21 == null) goto L11;
        r21.setVisibility(8);
    L11:
        View r22 = findViewById(R.id.vPreviewBg);
        Intrinsics.checkNotNullExpressionValue(r22, "findViewById(R.id.vPreviewBg)");
        this.d0 = r22;
        this.g0 = (YYFrameLayout) findViewById(R.id.mVideoPreviewView);
        View r23 = findViewById(R.id.tvFansClubCreate);
        Intrinsics.checkNotNullExpressionValue(r23, "findViewById(R.id.tvFansClubCreate)");
        this.o0 = (YYTextView) r23;
        View r24 = findViewById(R.id.ivFansClubCreateMore);
        Intrinsics.checkNotNullExpressionValue(r24, "findViewById(R.id.ivFansClubCreateMore)");
        this.p0 = (YYImageView) r24;
        YYFrameLayout r25 = this.g0;
        if (r25 == null) goto L15;
        r25.removeAllViews();
    L15:
        if (this.P.XN() == true) goto L17;
    L22:
        r15.setOnClickListener(this);
        setMCurrentPid("radio");
        initView();
        bd();
        lf();
        gf();
        ed();
        ad();
        kd();
        StatusBarManager r26 = StatusBarManager.INSTANCE;
        Context r27 = getContext();
        Intrinsics.f(r27, "null cannot be cast to non-null type android.app.Activity");
        r26.offsetView((Activity) r27, r12);
        Context r28 = getContext();
        Intrinsics.f(r28, "null cannot be cast to non-null type android.app.Activity");
        r26.offsetView((Activity) r28, getSecretIv());
        this.v0 = new b(this);
        this.w0 = new e(this);
        return;
    L17:
        if (this.P.SF().getRadioVideoPermission() == false) goto L22;
        this.c0 = false;
        com.yy.hiyo.channel.creator.bean.g r29 = this.b0;
        if (r29 == null) goto L22;
        r29.l(true);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r30 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r30, "from(context)");
        r9 = com.yy.hiyo.channel.creator.databinding.s.c(r30, this, true);
        goto L7
    }

    public static final /* synthetic */ FragmentActivity Ae(ShowCreatePage r0) {
        return r0.O;
    }

    public static final /* synthetic */ YYImageView Be(ShowCreatePage r0) {
        return r0.p0;
    }

    private final void Bf(boolean r5) {
        if (cf() == true) goto L5;
        return;
    L5:
        View r0 = this.d0;
        int r2 = 0;
        if (this.c0 == false) goto L8;
        int r1 = 8;
    L9:
        r0.setVisibility(r1);
        YYFrameLayout r3 = this.g0;
        if (r3 != null) goto L13;
    L18:
        View r4 = this.e0;
        YYFrameLayout r6 = this.g0;
        if (r6 == null) goto L21;
        int r7 = r6.getVisibility();
    L22:
        r4.setVisibility(r7);
        View r8 = this.f0;
        YYFrameLayout r9 = this.g0;
        if (r9 == null) goto L25;
        int r10 = r9.getVisibility();
    L26:
        r8.setVisibility(r10);
        this.Q.m.setVisibility(8);
        this.Q.l.setVisibility(8);
        Ze();
        if (this.c0 == false) goto L29;
        this.Q.u.A();
        this.Q.t.A();
        yf();
        this.Q.y.setText(com.yy.base.utils.x0.k(R.string.create_show_page_change_video_btn));
        this.R.setBackground(com.yy.base.utils.x0.e(R.drawable.bg_bb57ff_56c9ff));
        return;
    L29:
        this.Q.u.I();
        this.Q.t.I();
        if (r5 == true) goto L32;
        wf();
    L32:
        this.R.setBackground(null);
        this.Q.y.setText(com.yy.base.utils.x0.k(R.string.create_show_page_change_audio_btn));
        return;
    L25:
        r10 = 8;
        goto L26
    L21:
        r7 = 8;
        goto L22
    L13:
        if (this.c0 == false) goto L15;
    L16:
        r2 = 8;
    L17:
        r3.setVisibility(r2);
        goto L18
    L15:
        if (com.yy.appbase.permission.helper.e.q(this.O) == true) goto L17;
    L8:
        r1 = 0;
        goto L9
    }

    public static final /* synthetic */ YYTextView De(ShowCreatePage r0) {
        return r0.o0;
    }

    public static final /* synthetic */ YYFrameLayout Ee(ShowCreatePage r0) {
        return r0.g0;
    }

    public static final /* synthetic */ SharedPreferences Fe(ShowCreatePage r0) {
        return r0.getRadioSP();
    }

    public static final /* synthetic */ com.yy.hiyo.channel.creator.p Ie(ShowCreatePage r0) {
        return r0.P;
    }

    public static final /* synthetic */ boolean Je(ShowCreatePage r0, String r1) {
        return r0.pf(r1);
    }

    public static final /* synthetic */ void Ke(ShowCreatePage r0) {
        r0.qf();
    }

    public static final /* synthetic */ void Le(ShowCreatePage r0) {
        r0.sf();
    }

    public static final /* synthetic */ void Oe(ShowCreatePage r0, com.yy.hiyo.highlight.a r1) {
        r0.q0 = r1;
    }

    public static final /* synthetic */ void Pe(ShowCreatePage r0, String r1) {
        r0.j0 = r1;
    }

    public static final /* synthetic */ void Re(ShowCreatePage r0, String r1) {
        r0.setShowAvatar(r1);
    }

    public static final /* synthetic */ void Se(ShowCreatePage r0, boolean r1) {
        r0.l0 = r1;
    }

    public static final /* synthetic */ void Te(ShowCreatePage r0, YYTextView r1) {
        r0.tf(r1);
    }

    public static final /* synthetic */ void Ue(ShowCreatePage r0, String r1) {
        r0.zf(r1);
    }

    private final void Ve() {
        if (this.m0 == true) goto L5;
        return;
    L5:
        if (this.l0 == false) goto L9;
        hideLoading();
        com.yy.appbase.ui.dialog.i0 r0 = new com.yy.appbase.ui.dialog.i0.d().c(true).g(" ").f(com.yy.base.utils.x0.k(R.string.dialog_ok)).e(com.yy.base.utils.x0.k(R.string.show_create_dialog_video_auditing)).j(com.yy.base.utils.x0.k(R.string.show_create_cover_is_auditing)).a();
        this.P.showDialog(r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60088685").p("function_id", "page_upload_video_success_click"));
        return;
    }

    private final void Xe() {
        ff();
        FansClubServiceData r0 = ((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.c().U(com.yy.hiyo.channel.anchorfansclub.b.class)).a();
        this.s0.d(r0);
        this.t0 = true;
    }

    private final void Ye() {
        com.yy.base.logger.m.l("ShowCreatePage", "captureLiveSnapshot", new Object[0]);
        ((com.yy.mediaservice.d0) ServiceManagerProxy.getService(com.yy.mediaservice.d0.class)).O5(null);
    }

    private final void Ze() {
        if (this.c0 == false) goto L5;
        return;
    L5:
        if (p1.b.a() == true) goto L19;
        Integer r0 = this.h0;
        if (r0 == null) goto L13;
        if (r0 != null) goto L11;
        return;
    L11:
        if (r0.intValue() >= 2) goto L17;
        this.Q.m.setVisibility(0);
        this.Q.l.setVisibility(0);
        return;
    L17:
        return;
    L13:
        new com.yy.hiyo.channel.cbase.module.radio.config.c().af(new u0(this));
        return;
    }

    private static final void af(ShowCreatePage r1, Integer r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.h0 = r2;
        Intrinsics.checkNotNullExpressionValue(r2, RemoteMessageConst.DATA);
        if (r2.intValue() >= 2) goto L6;
        r1.Q.m.setVisibility(0);
        r1.Q.l.setVisibility(0);
        return;
    }

    private final boolean cf() {
        if (this.P.SF().getRadioAudioPermission() == true) goto L6;
        this.c0 = false;
        this.Q.y.setVisibility(8);
    L6:
        if (this.P.SF().getRadioVideoPermission() == true) goto L8;
        this.c0 = true;
        this.Q.y.setVisibility(8);
    L8:
        com.yy.hiyo.channel.creator.bean.g r0 = this.b0;
        if (r0 == null) goto L13;
        r0.l(!this.c0);
    L13:
        if (this.P.SF().getRadioVideoPermission() == false) goto L15;
    L18:
        return true;
    L15:
        if (this.P.SF().getRadioAudioPermission() == true) goto L18;
        this.Q.y.setVisibility(8);
        return false;
    }

    private final void ef() {
        if (this.u0 == false) goto L5;
        return;
    L5:
        this.u0 = true;
        ((com.yy.hiyo.channel.anchorfansclub.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.anchorfansclub.b.class)).is(new ShowCreatePage$checkShowFansClubView$1(this));
    }

    private final void ff() {
        if (this.t0 == true) goto L5;
        return;
    L5:
        this.s0.a();
        this.t0 = false;
    }

    private final SharedPreferences getRadioSP() {
        return (SharedPreferences) this.r0.getValue();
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
        this.T.setOnClickListener(new q0(this));
        this.S.setOnClickListener(new r0(this));
        this.Q.m.setOnClickListener(new s0(this));
        this.Q.l.setOnClickListener(new t0(this));
    }

    private static final void hf(ShowCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Pd();
        if (r0.Nc() == true) goto L5;
        return;
    L5:
        r0.bf(true);
    }

    public static /* synthetic */ void ie(ShowCreatePage r0, View r1) {
        hf(r0, r1);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private static final void m764if(ShowCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.yf();
        r0.P.onBack();
    }

    private final void initView() {
        this.Q.y.setOnClickListener(new v0(this));
        Bf(true);
    }

    private static final void jf(ShowCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P.w6();
    }

    private static final void kf(ShowCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P.Nq();
    }

    private final void lf() {
        String r1 = com.yy.base.utils.x0.k(R.string.room_type_chat);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.room_type_chat)");
        com.yy.hiyo.channel.creator.bean.g r0 = new com.yy.hiyo.channel.creator.bean.g("radio", 14, r1, ShowPageTab.SPT_LIVE.getValue());
        r0.l(!this.c0);
        this.b0 = r0;
    }

    private static final void mf(ShowCreatePage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c0 = !r0.c0;
        r0.Bf(false);
    }

    private final boolean nf() {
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

    public static /* synthetic */ void oe(ShowCreatePage r0, View r1) {
        jf(r0, r1);
    }

    public static /* synthetic */ void pe(ShowCreatePage r0, View r1) {
        mf(r0, r1);
    }

    private final boolean pf(String r2) {
        return Intrinsics.c(".mp4", w1.L(r2));
    }

    private final void qf() {
        WebEnvSettings r0 = new WebEnvSettings();
        r0.url = UriProvider.G();
        r0.isShowBackBtn = false;
        r0.isFullScreen = true;
        r0.disablePullRefresh = true;
        r0.usePageTitle = false;
        r0.webViewBackgroundColor = 0;
        r0.webWindowAnimator = false;
        r0.hideLastWindow = false;
        ((com.yy.appbase.service.h0) ServiceManagerProxy.c().U(com.yy.appbase.service.h0.class)).loadUrl(r0);
    }

    public static /* synthetic */ void re(ShowCreatePage r0, View r1) {
        kf(r0, r1);
    }

    public static /* synthetic */ void se(ShowCreatePage r0, Integer r1) {
        af(r0, r1);
    }

    private final void setShowAvatar(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        com.yy.base.imageloader.g.Q(this.U, r3 + x1.s(75));
        return;
    }

    private final void sf() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.hiyo.camera.base.a r1 = (com.yy.hiyo.camera.base.a) r0.U(com.yy.hiyo.camera.base.a.class);
        if (r1 == null) goto L9;
        r1.Zq();
        return;
    L9:
        return;
    }

    private final void tf(final YYTextView r10) {
        if (this.q0 == null) goto L5;
        return;
    L5:
        com.yy.hiyo.highlight.a.C1941a r0 = com.yy.hiyo.highlight.a.b;
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        this.q0 = r0.a((Activity) r1, true);
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        final FansClubGuideView r2 = new FansClubGuideView(r4, null, 0, 6, null);
        final float r3 = com.yy.base.utils.w0.d(8.0f);
        com.yy.hiyo.highlight.a r5 = this.q0;
        Intrinsics.e(r5);
        r5.d(new ShowCreatePage$showCreateFansClubGuide$1(r10, r2, r3, this));
        com.yy.hiyo.highlight.a r11 = this.q0;
        Intrinsics.e(r11);
        r11.b(true).f(new ShowCreatePage$showCreateFansClubGuide$2(this)).g(new ShowCreatePage$showCreateFansClubGuide$3(this)).h();
        com.yy.base.taskexecutor.u.X(new p0(this), 4000);
        com.yy.hiyo.channel.anchorfansclub.a.a.j();
    }

    public static /* synthetic */ void ue(ShowCreatePage r0) {
        vf(r0);
    }

    private static final void uf(ShowCreatePage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.highlight.a r0 = r1.q0;
        if (r0 == null) goto L6;
        r0.a();
        r1.q0 = null;
        return;
    }

    private static final void vf(ShowCreatePage r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.isAttachToWindow() == true) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_room_page_show").p("gid", "radio");
        Intrinsics.checkNotNullExpressionValue(r3, "buildHiidoEvent(EVENT_ID…gid\", GameInfo.RADIO_GID)");
        com.yy.appbase.extensions.e.b(r3);
    }

    public static /* synthetic */ void we(ShowCreatePage r0, View r1) {
        m764if(r0, r1);
    }

    public static /* synthetic */ void xe(ShowCreatePage r0) {
        uf(r0);
    }

    public static final /* synthetic */ void ze(ShowCreatePage r0) {
        r0.Ve();
    }

    private final void zf(String r1) {
    }

    public final void Af() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.mediaservice.d0 r1 = (com.yy.mediaservice.d0) r0.U(com.yy.mediaservice.d0.class);
        if (r1 == null) goto L9;
        r1.jy(this.v0);
        return;
    L9:
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void F6() {
        Bitmap r0 = ((com.yy.mediaservice.d0) ServiceManagerProxy.getService(com.yy.mediaservice.d0.class)).Fp();
        if (r0 == null) goto L12;
        com.yy.base.logger.m.l("ShowCreatePage", "setSnapShot", new Object[0]);
        RecycleImageView r2 = this.Q.o;
        if (r2 == null) goto L7;
        r2.setImageBitmap(r0);
    L7:
        RecycleImageView r1 = this.Q.o;
        if (r1 == null) goto L13;
        r1.setVisibility(0);
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void K4() {
        Af();
        yf();
        this.Q.u.I();
        this.Q.t.I();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void T5() {
        super.T5();
        if (com.yy.appbase.permission.helper.e.q(this.O) == false) goto L6;
        rf();
        wf();
    L6:
        if (this.c0 == false) goto L8;
        this.Q.u.A();
        this.Q.t.A();
    L9:
        com.yy.base.taskexecutor.u.X(new w0(this), 700);
        ef();
        return;
    L8:
        this.Q.u.I();
        this.Q.t.I();
        goto L9
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void Uc() {
        bf(false);
    }

    public final void bf(boolean r4) {
        if (com.yy.appbase.permission.helper.e.q(this.O) == false) goto L11;
        if (com.yy.appbase.permission.helper.e.z(this.O) == false) goto L11;
        if (r4 == false) goto L8;
        xf();
        return;
    L8:
        wf();
        return;
    L11:
        if (com.yy.appbase.permission.helper.e.q(this.O) == true) goto L13;
        com.yy.appbase.permission.i r0 = new com.yy.appbase.permission.i(6);
        com.yy.appbase.permission.helper.e.C(this.O, r0, new c(this, r4));
        return;
    L13:
        wf();
        df(r4);
    }

    public final void df(boolean r3) {
        if (com.yy.appbase.permission.helper.e.z(this.O) == true) goto L6;
        com.yy.appbase.permission.helper.e.J(this.O, new d(r3, this));
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void ge(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
        com.yy.hiyo.channel.creator.bean.g r0 = this.b0;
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
        return (RecycleImageView) findViewById(R.id.ivLockRoom);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public YYTextView getPermissionTextView() {
        return (YYTextView) findViewById(R.id.tvPermission);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public View getRedDotSecureView() {
        return findViewById(R.id.red_dot_secure_screen);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public com.yy.hiyo.channel.creator.bean.g getRoomType() {
        com.yy.hiyo.channel.creator.bean.g r0 = this.b0;
        if (r0 == null) goto L6;
        r0.k(14);
    L6:
        com.yy.hiyo.channel.creator.bean.g r1 = this.b0;
        if (r1 == null) goto L11;
        r1.l(!this.c0);
    L11:
        return this.b0;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public YYImageView getSecretIv() {
        return (YYImageView) findViewById(R.id.icon_set_secure_screen);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public SharePlatformView getShareView() {
        return this.Q.s;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public int getType() {
        return 3;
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

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Xe();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View r6) {
        if (r6 != null) goto L5;
    L7:
        boolean r7 = false;
    L8:
        if (r7 == false) goto L20;
        com.yy.base.utils.a0.b(getContext(), this.Q.h);
        this.l0 = false;
        this.m0 = false;
        if (nf() == false) goto L12;
        int r8 = 2;
    L13:
        com.yy.appbase.service.c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L18;
        com.yy.hiyo.camera.base.a r3 = (com.yy.hiyo.camera.base.a) r2.U(com.yy.hiyo.camera.base.a.class);
        if (r3 == null) goto L18;
        r3.xx("showCreateAvatarEdit", this.w0, r8);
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
        com.yy.hiyo.highlight.a r0 = this.q0;
        if (r0 == null) goto L5;
        r0.a();
        this.q0 = null;
    L5:
        ff();
    }

    public final void rf() {
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.mediaservice.d0 r1 = (com.yy.mediaservice.d0) r0.U(com.yy.mediaservice.d0.class);
        if (r1 == null) goto L9;
        r1.eE(this.v0);
        return;
    L9:
        return;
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
        Bf(true);
    }

    @KvoMethodAnnotation(name = "disable_create_fans_club", sourceClass = FansClubServiceData.class)
    public final void updateContribution(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        if (Intrinsics.c((Boolean) r2.o(), Boolean.TRUE) == true) goto L5;
        return;
    L5:
        if (this.o0.getVisibility() != 0) goto L7;
        boolean r3 = true;
    L8:
        if (r3 == false) goto L12;
        com.yy.weight.extensions.k.E(this.o0);
        com.yy.weight.extensions.k.E(this.p0);
        return;
    L12:
        return;
    L7:
        r3 = false;
        goto L8
    }

    public final void wf() {
        if (this.c0 == false) goto L5;
        return;
    L5:
        YYFrameLayout r0 = this.g0;
        if (r0 == null) goto L10;
        r0.setVisibility(0);
    L10:
        if (this.i0 == false) goto L12;
        return;
    L12:
        this.i0 = true;
        boolean r5 = getRadioVideoSp().getBoolean("CAMERA_TYPE", true);
        YYFrameLayout r4 = this.g0;
        if (r4 == null) goto L20;
        com.yy.appbase.service.c0 r1 = ServiceManagerProxy.d();
        if (r1 == null) goto L21;
        com.yy.mediaservice.d0 r3 = (com.yy.mediaservice.d0) r1.U(com.yy.mediaservice.d0.class);
        if (r3 == null) goto L22;
        com.yy.mediaservice.d0.a.a(r3, r4, r5, false, false, 12, null);
        return;
    L22:
        return;
    L21:
        return;
    }

    public final void xf() {
        d1.x("key_party_start_day", System.currentTimeMillis());
        com.yy.base.logger.m.l("ShowCreatePage", "startRoom enterChannel", new Object[0]);
        if (this.c0 == true) goto L5;
        Ye();
    L5:
        com.yy.hiyo.channel.creator.bean.i r0 = new com.yy.hiyo.channel.creator.bean.i(getInputContent(), getRoomType(), getEnterMode(), getMLockEnterMode(), getRoomPassword());
        r0.n(getMStaticCover());
        r0.p(this.k0);
        r0.q(this.j0);
        this.P.c4(r0);
        if (this.c0 == false) goto L8;
        RoomTrack.INSTANCE.reportRadioAudio();
    L10:
        if (Intrinsics.c(Boolean.valueOf(getEnableSecureScreen()), getInitialEnableSecureScreen()) == true) goto L13;
        ((com.yy.hiyo.channel.base.u) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.u.class)).Z8(getEnableSecureScreen());
        return;
    L13:
        return;
    L8:
        RoomTrack.INSTANCE.reportRadioVideo();
        goto L10
    }

    public final void yf() {
        if (this.i0 == true) goto L5;
        return;
    L5:
        this.i0 = false;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.mediaservice.d0 r1 = (com.yy.mediaservice.d0) r0.U(com.yy.mediaservice.d0.class);
        if (r1 == null) goto L12;
        r1.stopPreview();
        return;
    L12:
        return;
    }
}
