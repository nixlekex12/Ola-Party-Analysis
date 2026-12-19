package com.yy.hiyo.channel.creator.page;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.d1;
import com.yy.base.utils.g1;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ShowPageTab;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d0 extends AbsCommonControlPage {

    @NotNull
    private static final a a0 = null;

    @NotNull
    private final FragmentActivity O;

    @NotNull
    private final com.yy.hiyo.channel.creator.p P;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.n Q;

    @NotNull
    private final YYImageView R;

    @NotNull
    private final YYTextView S;

    @Nullable
    private com.yy.hiyo.channel.creator.bean.g T;

    @Nullable
    private YYFrameLayout U;
    private boolean V;

    @NotNull
    private final b W;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.mediaservice.e0 {
        b() {
        }

        @Override // com.yy.mediaservice.e0
        public void onSuccess() {
            com.yy.base.logger.m.l("MultiVideoCreatePage", "startPreview", new Object[0]);
        }
    }

    public static final class c implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ d0 a;
        final /* synthetic */ boolean b;

        c(d0 r1, boolean r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            YYFrameLayout r3 = d0.se(this.a);
            if (r3 == null) goto L6;
            r3.setVisibility(8);
        L6:
            this.a.we(this.b);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            YYFrameLayout r3 = d0.se(this.a);
            if (r3 == null) goto L6;
            r3.setVisibility(0);
        L6:
            this.a.Ee();
            if (this.b == true) goto L9;
        L11:
            this.a.we(this.b);
            return;
        L9:
            if (com.yy.appbase.permission.helper.e.z(d0.re(this.a)) == false) goto L11;
            this.a.Fe();
            goto L11
        }
    }

    public static final class d implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ boolean a;
        final /* synthetic */ d0 b;

        d(boolean r1, d0 r2) {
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
            if (com.yy.appbase.permission.helper.e.q(d0.re(this.b)) == false) goto L9;
            this.b.Fe();
            return;
        }
    }

    static {
        a0 = new a(null);
    }

    public d0(@NotNull FragmentActivity r4, @NotNull com.yy.hiyo.channel.creator.p r5) {
        Intrinsics.checkNotNullParameter(r4, "mContext");
        Intrinsics.checkNotNullParameter(r5, "uiCallback");
        super(r4, r5);
        this.O = r4;
        this.P = r5;
        this.W = new b();
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.n r7 = com.yy.hiyo.channel.creator.databinding.n.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        this.Q = r7;
        View r8 = findViewById(R.id.icon_back_iv_room_create);
        Intrinsics.checkNotNullExpressionValue(r8, "findViewById(R.id.icon_back_iv_room_create)");
        YYImageView r9 = (YYImageView) r8;
        this.R = r9;
        View r10 = findViewById(R.id.create_btn_room_create);
        Intrinsics.checkNotNullExpressionValue(r10, "findViewById(R.id.create_btn_room_create)");
        this.S = (YYTextView) r10;
        setMCurrentPid("multivideo");
        ed();
        Be();
        xe();
        gd();
        ad();
        YYFrameLayout r11 = (YYFrameLayout) findViewById(R.id.mVideoPreviewView);
        this.U = r11;
        if (r11 == null) goto L10;
        r11.removeAllViews();
    L10:
        com.yy.base.logger.m.l("MultiVideoCreatePage", "init", new Object[0]);
        StatusBarManager r12 = StatusBarManager.INSTANCE;
        Context r0 = getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        r12.offsetView((Activity) r0, r9);
        Context r13 = getContext();
        Intrinsics.f(r13, "null cannot be cast to non-null type android.app.Activity");
        r12.offsetView((Activity) r13, getSecretIv());
        kd();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r14 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r14, "from(context)");
        r7 = com.yy.hiyo.channel.creator.databinding.n.c(r14, this, true);
        goto L7
    }

    private static final void Ae(d0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Ie();
        r0.P.onBack();
    }

    private final void Be() {
        String r1 = com.yy.base.utils.x0.k(R.string.room_type_chat);
        Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.room_type_chat)");
        this.T = new com.yy.hiyo.channel.creator.bean.g("multivideo", 15, r1, ShowPageTab.SPT_MULTI_VIDEO.getValue());
    }

    private static final void De(d0 r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.isAttachToWindow() == true) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_room_page_show").p("gid", "multivideo");
        Intrinsics.checkNotNullExpressionValue(r3, "buildHiidoEvent(EVENT_ID…GameInfo.MULTI_VIDEO_GID)");
        com.yy.appbase.extensions.e.b(r3);
    }

    public static /* synthetic */ void ie(d0 r0, View r1) {
        ze(r0, r1);
    }

    public static /* synthetic */ void oe(d0 r0) {
        De(r0);
    }

    public static /* synthetic */ void pe(d0 r0, View r1) {
        Ae(r0, r1);
    }

    public static final /* synthetic */ FragmentActivity re(d0 r0) {
        return r0.O;
    }

    public static final /* synthetic */ YYFrameLayout se(d0 r0) {
        return r0.U;
    }

    private final void xe() {
        this.S.setOnClickListener(new b0(this));
        this.R.setOnClickListener(new c0(this));
    }

    private static final void ze(d0 r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Pd();
        if (r0.Nc() == true) goto L5;
        return;
    L5:
        r0.ue(true);
    }

    public final void Ee() {
        if (this.V == false) goto L6;
        return;
    L6:
        if (getIsShowIng() == true) goto L8;
        return;
    L8:
        this.V = true;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L17;
        com.yy.mediaservice.d0 r1 = (com.yy.mediaservice.d0) r0.U(com.yy.mediaservice.d0.class);
        if (r1 == null) goto L18;
        YYFrameLayout r2 = this.U;
        if (r2 == null) goto L15;
        com.yy.mediaservice.d0.a.a(r1, r2, true, false, false, 12, null);
    L15:
        r1.eE(this.W);
        return;
    L18:
        return;
    }

    public final void Fe() {
        d1.x("key_party_start_day", System.currentTimeMillis());
        com.yy.base.logger.m.l("MultiVideoCreatePage", "startRoom enterChannel", new Object[0]);
        g1 r3 = g1.a;
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        g1.g(r3, r4, "CREATE_MULTI_VIDEO_ROOM", 0, 4, null).edit().putBoolean("GUIDE_CREATE_MULTI_VIDEO_ROOM" + com.yy.appbase.account.b.n(), true).apply();
        this.P.c4(new com.yy.hiyo.channel.creator.bean.i(getInputContent(), getRoomType(), getEnterMode(), getMLockEnterMode(), getRoomPassword()));
        if (Intrinsics.c(Boolean.valueOf(getEnableSecureScreen()), getInitialEnableSecureScreen()) == true) goto L6;
        ((com.yy.hiyo.channel.base.u) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.u.class)).Z8(getEnableSecureScreen());
        return;
    }

    public final void Ie() {
        if (this.V == true) goto L5;
        return;
    L5:
        this.V = false;
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L11;
        com.yy.mediaservice.d0 r1 = (com.yy.mediaservice.d0) r0.U(com.yy.mediaservice.d0.class);
        if (r1 == null) goto L12;
        r1.jy(this.W);
        r1.stopPreview();
        return;
    L12:
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void K4() {
        Ie();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void T5() {
        super.T5();
        com.yy.base.logger.m.l("MultiVideoCreatePage", "showPage", new Object[0]);
        if (com.yy.appbase.permission.helper.e.q(this.O) == false) goto L9;
        YYFrameLayout r1 = this.U;
        if (r1 == null) goto L8;
        r1.setVisibility(0);
    L8:
        Ee();
    L9:
        com.yy.base.taskexecutor.u.X(new a0(this), 700);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void Uc() {
        ue(false);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void ge(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
        com.yy.hiyo.channel.creator.bean.g r0 = this.T;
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
        return this.T;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public YYImageView getSecretIv() {
        return (YYImageView) findViewById(R.id.icon_set_secure_screen);
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public SharePlatformView getShareView() {
        return this.Q.n;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public int getType() {
        return 2;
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

    public final void ue(boolean r4) {
        if (com.yy.appbase.permission.helper.e.q(this.O) == false) goto L15;
        if (com.yy.appbase.permission.helper.e.z(this.O) == false) goto L15;
        YYFrameLayout r0 = this.U;
        if (r0 == null) goto L10;
        r0.setVisibility(0);
    L10:
        if (r4 == false) goto L12;
        Fe();
        return;
    L12:
        Ee();
        return;
    L15:
        if (com.yy.appbase.permission.helper.e.q(this.O) == true) goto L21;
        YYFrameLayout r1 = this.U;
        if (r1 == null) goto L20;
        r1.setVisibility(8);
    L20:
        com.yy.appbase.permission.i r2 = new com.yy.appbase.permission.i(7);
        com.yy.appbase.permission.helper.e.C(this.O, r2, new c(this, r4));
        return;
    L21:
        YYFrameLayout r3 = this.U;
        if (r3 == null) goto L25;
        r3.setVisibility(0);
    L25:
        Ee();
        we(r4);
    }

    public final void we(boolean r3) {
        if (com.yy.appbase.permission.helper.e.z(this.O) == true) goto L6;
        com.yy.appbase.permission.helper.e.J(this.O, new d(r3, this));
        return;
    }
}
