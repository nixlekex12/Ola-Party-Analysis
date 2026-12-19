package com.yy.hiyo.channel.creator.page;

import android.app.Activity;
import android.content.Context;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w1;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class CreateChannelPage extends AbsCommonControlPage {

    @NotNull
    public static final a T = null;

    @NotNull
    private final FragmentActivity O;

    @NotNull
    private final com.yy.hiyo.channel.creator.p P;

    @NotNull
    private final com.yy.hiyo.channel.creator.databinding.l Q;

    @NotNull
    private final com.yy.hiyo.channel.creator.bean.g R;

    @Nullable
    private String S;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ CreateChannelPage a;

        b(CreateChannelPage r1) {
            this.a = r1;
        }

        public static /* synthetic */ void e(CreateChannelPage r0) {
            g(r0);
        }

        public static /* synthetic */ void f(CreateChannelPage r0, String r1) {
            h(r0, r1);
        }

        private static final void g(CreateChannelPage r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            if (CreateChannelPage.we(r1) == false) goto L5;
            return;
        L5:
            r1.hideLoading();
            ToastUtils.l(CreateChannelPage.ue(r1), R.string.upload_failed);
        }

        private static final void h(CreateChannelPage r7, String r8) {
            Intrinsics.checkNotNullParameter(r7, "this$0");
            if (CreateChannelPage.we(r7) == false) goto L5;
            return;
        L5:
            r7.hideLoading();
            CreateChannelPage.xe(r7, r8);
            com.yy.base.imageloader.g.Q(CreateChannelPage.se(r7).g, CommonExtensionsKt.C(r8, 92, 92, false, 4, null));
            YYLinearLayout r9 = CreateChannelPage.se(r7).q.b();
            Intrinsics.checkNotNullExpressionValue(r9, "binding.viewUploadAvatarMask.root");
            com.yy.weight.extensions.k.E(r9);
            YYTextView r10 = CreateChannelPage.se(r7).m;
            Intrinsics.checkNotNullExpressionValue(r10, "binding.tvChangeCover");
            com.yy.weight.extensions.k.Y(r10);
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@NotNull UploadObjectRequest r2, int r3, @NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r2, "request");
            Intrinsics.checkNotNullParameter(r4, "exception");
            com.yy.base.logger.m.l("CreateChannelPage", "createChannel failed, code:%s", new Object[]{Integer.valueOf(r3)});
            final CreateChannelPage r5 = this.a;
            com.yy.base.taskexecutor.u.W(new p(r5));
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@NotNull UploadObjectRequest r3) {
            Intrinsics.checkNotNullParameter(r3, "request");
            final String r4 = r3.mUrl;
            final CreateChannelPage r0 = this.a;
            com.yy.base.taskexecutor.u.W(new q(r0, r4));
        }
    }

    public static final class c implements z {
        final /* synthetic */ CreateChannelPage a;

        c(CreateChannelPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.creator.page.z
        public void a(boolean r2) {
            this.a.Oe(r2);
        }
    }

    static {
        T = new a(null);
    }

    public CreateChannelPage(@NotNull FragmentActivity r8, @NotNull com.yy.hiyo.channel.creator.p r9) {
        Intrinsics.checkNotNullParameter(r8, "mContext");
        Intrinsics.checkNotNullParameter(r9, "uiCallback");
        super(r8, r9);
        this.O = r8;
        this.P = r9;
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r1 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.channel.creator.databinding.l r11 = com.yy.hiyo.channel.creator.databinding.l.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(this, Lay…eChannelBinding::inflate)");
        this.Q = r11;
        String r3 = com.yy.base.utils.x0.k(R.string.tab_title_channel);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.tab_title_channel)");
        this.R = new com.yy.hiyo.channel.creator.bean.g("base", 1, r3, 0, 8, null);
        Ae();
        gd();
        ad();
        com.yy.base.logger.m.l("CreateChannelPage", "init", new Object[0]);
        StatusBarManager r12 = StatusBarManager.INSTANCE;
        Context r0 = getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type android.app.Activity");
        r12.offsetView((Activity) r0, r11.d);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r13 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r11 = com.yy.hiyo.channel.creator.databinding.l.c(r13, this, true);
        goto L7
    }

    private final void Ae() {
        this.Q.b.setOnClickListener(new l(this));
        this.Q.d.setOnClickListener(new m(this));
        this.Q.g.setOnClickListener(new n(this));
    }

    private static final void Be(CreateChannelPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Le();
        RoomTrack.INSTANCE.onCreateChannelPageNextClick();
    }

    private static final void De(CreateChannelPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.P.onBack();
    }

    private static final void Ee(CreateChannelPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Je();
    }

    private final boolean Fe() {
        return com.yy.appbase.util.u.j(this);
    }

    private final com.yy.hiyo.channel.base.bean.create.a Ie() {
        com.yy.hiyo.channel.base.bean.create.a r0 = this.P.O2();
        if (r0 != null) goto L5;
        return null;
    L5:
        if (getPublicMode() == false) goto L7;
        int r1 = 1;
    L8:
        r0.a = r1;
        r0.b = getInputContent();
        String r2 = this.S;
        if (r2 == null) goto L11;
        r0.n = r2;
    L11:
        r0.s = 1;
        r0.o = new ChannelPluginData(1, "base");
        return r0;
    L7:
        r1 = 2;
        goto L8
    }

    private final void Je() {
        RoomTrack.INSTANCE.reportNewChannelPicClick();
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).vu("FTChannel", new o(this), 8);
    }

    private static final void Ke(CreateChannelPage r6, String r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (com.yy.base.utils.r.e(r7) == false) goto L6;
        ToastUtils.q(r6.O, com.yy.base.utils.x0.k(R.string.upload_failed), 0);
        com.yy.base.logger.m.l("CreateChannelPage", "upload failed", new Object[0]);
        return;
    L6:
        String r0 = w1.L(r7);
        if (com.yy.base.utils.r.e(r0) == false) goto L9;
        r0 = ".jpg";
    L9:
        r6.showLoading();
        ((com.yy.appbase.service.y) ServiceManagerProxy.getService(com.yy.appbase.service.y.class)).bf("cavatar/" + com.yy.appbase.account.b.n() + '_' + (System.currentTimeMillis() / ((long) 1000)) + r0, r7, new b(r6));
    }

    private final void Le() {
        if (Nc() == true) goto L5;
        return;
    L5:
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.channel.cbase.d.B;
        r0.obj = Ie();
        com.yy.framework.core.v.r().v(r0);
        ze();
    }

    public static /* synthetic */ void ie(CreateChannelPage r0, View r1) {
        Be(r0, r1);
    }

    public static /* synthetic */ void oe(CreateChannelPage r0, String r1) {
        Ke(r0, r1);
    }

    public static /* synthetic */ void pe(CreateChannelPage r0, View r1) {
        De(r0, r1);
    }

    public static /* synthetic */ void re(CreateChannelPage r0, View r1) {
        Ee(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.creator.databinding.l se(CreateChannelPage r0) {
        return r0.Q;
    }

    public static final /* synthetic */ FragmentActivity ue(CreateChannelPage r0) {
        return r0.O;
    }

    public static final /* synthetic */ boolean we(CreateChannelPage r0) {
        return r0.Fe();
    }

    public static final /* synthetic */ void xe(CreateChannelPage r0, String r1) {
        r0.S = r1;
    }

    private final void ze() {
        String r0 = this.S;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L12;
        com.yy.hiyo.channel.creator.channelcover.b.e(new com.yy.hiyo.channel.creator.channelcover.b(), getInputContent(), CreateChannelPage$generateChannelAvatarAsyncIfNeed$1.INSTANCE, null, 4, null);
        return;
    L12:
        return;
    L5:
        if (kotlin.text.h.C(r0) == true) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void Gd() {
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void K4() {
        Kd();
    }

    public final void Oe(boolean r5) {
        int r1 = 0;
        com.yy.base.logger.m.l("CreateChannelPage", "showOrHideKeyBoard:" + r5, new Object[0]);
        YYTextView r0 = this.Q.p;
        if (r5 == false) goto L5;
        int r3 = 4;
    L6:
        r0.setVisibility(r3);
        YYTextView r2 = this.Q.n;
        if (r5 == false) goto L9;
        r1 = 4;
    L9:
        r2.setVisibility(r1);
        return;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void T5() {
        super.T5();
        com.yy.base.logger.m.l("CreateChannelPage", "showPage", new Object[0]);
        if (Vc() == true) goto L6;
        Mc(new c(this));
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void Uc() {
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @NotNull
    public YYTextView getChannelItem() {
        View r0 = findViewById(R.id.channelItem);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.channelItem)");
        return (YYTextView) r0;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @NotNull
    public String getCurrentInput() {
        return getInput();
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @NotNull
    public RecycleImageView getGroupCover() {
        View r0 = findViewById(R.id.ivGroupCover);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.ivGroupCover)");
        return (RecycleImageView) r0;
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
    public com.yy.hiyo.channel.creator.bean.g getRoomType() {
        return this.R;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    @Nullable
    public SharePlatformView getShareView() {
        return null;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public int getType() {
        return 4;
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

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage, com.yy.hiyo.channel.creator.adapter.a
    public void hideLoading() {
        LoadingStatusLayout r0 = this.Q.j;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.E(r0);
        return;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    protected boolean sd() {
        return false;
    }

    @Override // com.yy.hiyo.channel.creator.page.AbsCommonControlPage
    public void showLoading() {
        LoadingStatusLayout r0 = this.Q.j;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.Y(r0);
        return;
    }
}
