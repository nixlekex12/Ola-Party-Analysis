package com.duowan.hiyo.dress.innner.business.diy;

import android.content.Context;
import android.widget.RelativeLayout;
import com.duowan.hiyo.dress.base.diy.bean.DiyModuleData;
import com.duowan.hiyo.dress.innner.business.diy.color.DiyColorPanel;
import com.duowan.hiyo.dress.innner.business.diy.material.DiyMaterialPanel;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.f0;
import com.yy.appbase.ui.dialog.g0;
import com.yy.appbase.ui.dialog.h0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.ui.e0;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.camera.base.ablum_select.AlbumConfig;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class DiyPagePresenter implements com.duowan.hiyo.dress.base.diy.c, com.duowan.hiyo.dress.innner.business.diy.callback.c {

    @NotNull
    public static final a o = null;

    @NotNull
    private final com.duowan.hiyo.dress.base.dresspage.a a;

    @NotNull
    private final com.duowan.hiyo.dress.base.diy.a b;

    @NotNull
    private final Function1<DiyPagePresenter, Unit> c;

    @Nullable
    private e0 d;

    @Nullable
    private com.yy.framework.core.ui.l e;

    @Nullable
    private com.duowan.hiyo.dress.innner.business.diy.ui.g f;

    @Nullable
    private com.duowan.hiyo.dress.innner.business.diy.material.e g;

    @Nullable
    private DiyColorPanel h;

    @Nullable
    private DiyMaterialPanel i;

    @NotNull
    private String j;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h k;
    private int l;
    private boolean m;

    @NotNull
    private final kotlin.j n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ DiyPagePresenter a;

        public b(DiyPagePresenter r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            DiyPagePresenter.s(this.a);
        }
    }

    public static final class c implements h0 {
        final /* synthetic */ DiyPagePresenter a;

        c(DiyPagePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onCancel() {
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onClose() {
            g0.a(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public /* synthetic */ void onDismiss() {
            g0.b(this);
        }

        @Override // com.yy.appbase.ui.dialog.h0
        public void onOk() {
            DiyPagePresenter.s(this.a);
        }
    }

    public static final class d implements kotlin.jvm.functions.n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.a, Unit> {
        final /* synthetic */ DiyPagePresenter a;

        d(DiyPagePresenter r1) {
            this.a = r1;
        }

        public void a(int r2, @NotNull String r3, @Nullable com.duowan.hiyo.dress.base.diy.bean.a r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("DiyPagePresenter", "onColorClick code " + r2 + " msg " + r3, new Object[0]);
            if (r2 != 0) goto L6;
            DiyPagePresenter.w(this.a, true);
            return;
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2, com.duowan.hiyo.dress.base.diy.bean.a r3) {
            a(r1.intValue(), r2, r3);
            return Unit.a;
        }
    }

    public static final class e implements kotlin.jvm.functions.n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.a, Unit> {
        final /* synthetic */ DiyPagePresenter a;

        e(DiyPagePresenter r1) {
            this.a = r1;
        }

        public void a(int r2, @NotNull String r3, @Nullable com.duowan.hiyo.dress.base.diy.bean.a r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("DiyPagePresenter", "notifyToGamePicPaths code " + r2 + " msg " + r3, new Object[0]);
            if (r2 != 0) goto L9;
            DiyPagePresenter.w(this.a, true);
            DiyPagePresenter r5 = this.a;
            DiyPagePresenter.v(r5, DiyPagePresenter.q(r5) + 1);
            DiyMaterialPanel r6 = DiyPagePresenter.o(this.a);
            if (r6 == null) goto L7;
            r6.K3(true);
        L7:
            this.a.I();
            return;
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2, com.duowan.hiyo.dress.base.diy.bean.a r3) {
            a(r1.intValue(), r2, r3);
            return Unit.a;
        }
    }

    public static final class f implements kotlin.jvm.functions.n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.h, Unit> {
        final /* synthetic */ DiyPagePresenter a;

        f(DiyPagePresenter r1) {
            this.a = r1;
        }

        public void a(int r3, @NotNull String r4, @Nullable com.duowan.hiyo.dress.base.diy.bean.h r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("DiyPagePresenter", "onDiyRecoverClick code " + r3 + " msg " + r4, new Object[0]);
            if (r3 != 0) goto L6;
            DiyPagePresenter.r(this.a).getData().setDiyRollback(r5);
            return;
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2, com.duowan.hiyo.dress.base.diy.bean.h r3) {
            a(r1.intValue(), r2, r3);
            return Unit.a;
        }
    }

    public static final class g implements kotlin.jvm.functions.n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.h, Unit> {
        final /* synthetic */ DiyPagePresenter a;

        g(DiyPagePresenter r1) {
            this.a = r1;
        }

        public void a(int r3, @NotNull String r4, @Nullable com.duowan.hiyo.dress.base.diy.bean.h r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("DiyPagePresenter", "onBackClick code " + r3 + " msg " + r4, new Object[0]);
            if (r3 != 0) goto L6;
            DiyPagePresenter.r(this.a).getData().setDiyRollback(r5);
            return;
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2, com.duowan.hiyo.dress.base.diy.bean.h r3) {
            a(r1.intValue(), r2, r3);
            return Unit.a;
        }
    }

    public static final class h implements kotlin.jvm.functions.n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.a, Unit> {
        final /* synthetic */ DiyPagePresenter a;

        h(DiyPagePresenter r1) {
            this.a = r1;
        }

        public void a(int r2, @NotNull String r3, @Nullable com.duowan.hiyo.dress.base.diy.bean.a r4) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("DiyPagePresenter", "onMaterialBackClick code " + r2 + " msg " + r3, new Object[0]);
            if (r2 != 0) goto L6;
            this.a.c();
            return;
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2, com.duowan.hiyo.dress.base.diy.bean.a r3) {
            a(r1.intValue(), r2, r3);
            return Unit.a;
        }
    }

    @SourceDebugExtension
    public static final class i implements com.yy.appbase.callback.b<String> {
        final /* synthetic */ DiyPagePresenter a;

        i(DiyPagePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(String r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            if (r2 == null) goto L6;
            DiyPagePresenter.t(this.a, r2);
            return;
        }
    }

    public static final class j implements kotlin.jvm.functions.n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.h, Unit> {
        final /* synthetic */ DiyPagePresenter a;

        j(DiyPagePresenter r1) {
            this.a = r1;
        }

        public void a(int r3, @NotNull String r4, @Nullable com.duowan.hiyo.dress.base.diy.bean.h r5) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("DiyPagePresenter", "onSaveClick code " + r3 + " msg " + r4, new Object[0]);
            if (r3 != 0) goto L6;
            DiyPagePresenter.r(this.a).getData().setDiyRollback(r5);
            this.a.c();
            return;
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2, com.duowan.hiyo.dress.base.diy.bean.h r3) {
            a(r1.intValue(), r2, r3);
            return Unit.a;
        }
    }

    @SourceDebugExtension
    public static final class k implements com.yy.appbase.callback.b<com.duowan.hiyo.virtualmall.resource.a> {
        final /* synthetic */ DiyPagePresenter a;

        k(DiyPagePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.duowan.hiyo.virtualmall.resource.a r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            com.yy.framework.core.ui.dialog.frame.h r4 = this.a.B();
            if (r4 == null) goto L6;
            r4.a();
            return;
        }

        public void a(@Nullable com.duowan.hiyo.virtualmall.resource.a r1, @NotNull Object... r2) {
            Intrinsics.checkNotNullParameter(r2, "ext");
            com.yy.framework.core.ui.dialog.frame.h r3 = this.a.B();
            if (r3 == null) goto L5;
            r3.a();
        L5:
            DiyPagePresenter.r(this.a).getData().reset();
            DiyPagePresenter.r(this.a).Ly(true);
            ((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().forceReq();
            DiyPagePresenter.w(this.a, false);
            DiyPagePresenter.s(this.a);
        }
    }

    public static final class l extends com.yy.hiyo.camera.base.ablum_select.listener.b {
        final /* synthetic */ com.yy.hiyo.camera.base.a a;
        final /* synthetic */ Function1<String, Unit> b;

        /* JADX WARN: Multi-variable type inference failed */
        l(com.yy.hiyo.camera.base.a r1, Function1<? super String, Unit> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.appbase.service.callback.m
        public void L5(@Nullable String r3) {
            super.L5(r3);
            if (r.e(r3) == false) goto L7;
            com.yy.base.logger.m.d("DiyPagePresenter", "chooseFromGallery onFinish path null", new Object[0]);
            return;
        L7:
            if (x1.A(r3) == false) goto L10;
            Function1<String, Unit> r0 = this.b;
            Intrinsics.e(r3);
            r0.invoke(r3);
            return;
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.hiyo.camera.base.ablum_select.listener.a
        public void V5() {
            super.V5();
            this.a.Zq();
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.hiyo.camera.base.ablum_select.listener.a
        public void W9(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r3) {
            Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.d("DiyPagePresenter", "onAlbumSelectVideo can not select video", new Object[0]);
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.b, com.yy.appbase.service.callback.m
        public void onBackPress() {
            super.onBackPress();
            this.a.Zq();
        }
    }

    public static final class m implements com.duowan.hiyo.dress.innner.business.diy.upload.f.b {
        final /* synthetic */ DiyPagePresenter a;
        final /* synthetic */ com.duowan.hiyo.dress.base.diy.bean.c b;

        m(DiyPagePresenter r1, com.duowan.hiyo.dress.base.diy.bean.c r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.duowan.hiyo.dress.innner.business.diy.upload.f.b
        public void a() {
            DiyPagePresenter.y(this.a, this.b, true);
        }

        @Override // com.duowan.hiyo.dress.innner.business.diy.upload.f.b
        public void b() {
            DiyPagePresenter.y(this.a, this.b, false);
        }
    }

    @SourceDebugExtension
    public static final class n extends com.yy.framework.core.ui.l.f {
        final /* synthetic */ DiyPagePresenter a;

        n(DiyPagePresenter r1) {
            this.a = r1;
        }

        @Override // com.yy.framework.core.ui.l.f, com.yy.framework.core.ui.l.e
        public void o9(@Nullable com.yy.framework.core.ui.l r3) {
            com.yy.base.logger.m.l("DiyPagePresenter", "onPanelHidden", new Object[0]);
            DiyPagePresenter.p(this.a).invoke(this.a);
            this.a.A().b();
            ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).ZH(this.a.C());
            this.a.onDestroy();
            z.i().l(y.a(a0.A0));
        }
    }

    public static final class o implements kotlin.jvm.functions.n<Integer, String, com.duowan.hiyo.dress.base.diy.bean.c, Unit> {
        final /* synthetic */ DiyPagePresenter a;

        o(DiyPagePresenter r1) {
            this.a = r1;
        }

        public void a(int r4, @NotNull String r5, @Nullable com.duowan.hiyo.dress.base.diy.bean.c r6) {
            Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
            com.yy.base.logger.m.l("DiyPagePresenter", "uploadDiy code " + r4 + " msg " + r5, new Object[0]);
            if (com.yy.base.g.f == false) goto L6;
            if (r4 != 0) goto L6;
            ToastUtils.n(com.yy.base.g.b, "debug获取游戏资源成功");
        L6:
            if (r6 != null) goto L9;
            com.yy.base.logger.m.l("DiyPagePresenter", "uploadDiy return", new Object[0]);
            return;
        L9:
            DiyPagePresenter.x(this.a, r6);
        }

        @Override // kotlin.jvm.functions.n
        public /* bridge */ /* synthetic */ Unit invoke(Integer r1, String r2, com.duowan.hiyo.dress.base.diy.bean.c r3) {
            a(r1.intValue(), r2, r3);
            return Unit.a;
        }
    }

    @SourceDebugExtension
    public static final class p implements com.yy.appbase.callback.b<com.duowan.hiyo.dress.base.diy.bean.i> {
        final /* synthetic */ boolean a;
        final /* synthetic */ DiyPagePresenter b;

        p(boolean r1, DiyPagePresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.duowan.hiyo.dress.base.diy.bean.i r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r2, @Nullable String r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (com.yy.base.g.f == false) goto L6;
            ToastUtils.n(com.yy.base.g.b, "debug上传失败");
        L6:
            if (this.a == false) goto L8;
            com.duowan.hiyo.dress.innner.business.hiido.a.a.j(false);
        L9:
            com.yy.base.logger.m.l("DiyPagePresenter", "uploadPicAndGameToService onFail errCode " + r2, new Object[0]);
            return;
        L8:
            com.duowan.hiyo.dress.innner.business.hiido.a.a.i(false);
            goto L9
        }

        public void a(@Nullable com.duowan.hiyo.dress.base.diy.bean.i r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            StringBuilder r5 = new StringBuilder();
            r5.append("uploadPicAndGameToService onSuccess picUrl : ");
            String r0 = null;
            if (r3 == null) goto L5;
            String r1 = r3.b();
        L6:
            r5.append(r1);
            r5.append(" gameUrl: ");
            if (r3 == null) goto L9;
            r0 = r3.a();
        L9:
            r5.append(r0);
            com.yy.base.logger.m.l("DiyPagePresenter", r5.toString(), new Object[0]);
            if (r3 == null) goto L13;
            DiyPagePresenter.u(this.b, this.a, r3);
        L13:
            if (this.a == false) goto L15;
            com.duowan.hiyo.dress.innner.business.hiido.a.a.j(true);
            return;
        L15:
            com.duowan.hiyo.dress.innner.business.hiido.a.a.i(true);
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    static {
        o = new a(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DiyPagePresenter(@NotNull com.duowan.hiyo.dress.base.dresspage.a r2, @NotNull com.duowan.hiyo.dress.base.diy.a r3, @NotNull Function1<? super DiyPagePresenter, Unit> r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.PARAM);
        Intrinsics.checkNotNullParameter(r3, "appHandle");
        Intrinsics.checkNotNullParameter(r4, "finishCallback");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.j = "";
        this.n = kotlin.k.b(DiyPagePresenter$service$2.INSTANCE);
    }

    private final com.duowan.hiyo.dress.base.diy.b D() {
        return (com.duowan.hiyo.dress.base.diy.b) this.n.getValue();
    }

    private final void E() {
        com.yy.framework.core.ui.l r0 = this.e;
        if (r0 == null) goto L8;
        e0 r1 = this.d;
        if (r1 == null) goto L7;
        r1.jc(r0, false);
    L7:
        this.d = null;
    L8:
        ((com.duowan.hiyo.dress.innner.business.page.moremenu.d) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.moremenu.d.class)).Fv();
    }

    private final void F(String r3) {
        this.b.e(r3, new d(this));
        D().getData().setSelectColor(r3);
    }

    private final void G(String r5) {
        if (this.l < D().getData().getStickerLimit()) goto L6;
        ToastUtils.n(com.yy.base.g.b, x0.k(R.string.short_tips_diy_material_limit));
        com.yy.base.logger.m.d("DiyPagePresenter", "notifyToGamePicPaths return imgNum " + this.l + " path " + r5, new Object[0]);
        return;
    L6:
        this.j = r5;
        com.yy.base.logger.m.l("DiyPagePresenter", "notifyToGamePicPaths path " + r5, new Object[0]);
        com.duowan.hiyo.dress.base.diy.bean.d r0 = new com.duowan.hiyo.dress.base.diy.bean.d();
        r0.a(kotlin.collections.r.r(new String[]{r5}));
        this.b.f(r0, new e(this));
    }

    private final void H() {
        RelativeLayout.LayoutParams r0 = new RelativeLayout.LayoutParams(-1, -1);
        StatusBarManager r1 = StatusBarManager.INSTANCE;
        e0 r2 = this.d;
        if (r2 == null) goto L5;
        Context r3 = r2.getContext();
    L6:
        r0.topMargin = r1.getStatusBarHeightWithDefault(r3);
        com.yy.framework.core.ui.l r4 = this.e;
        if (r4 == null) goto L9;
        r4.setContent(this.f, r0);
    L9:
        e0 r5 = this.d;
        if (r5 == null) goto L12;
        r5.Ac(this.e, true);
    L12:
        com.duowan.hiyo.dress.innner.business.hiido.a.a.e();
        com.duowan.hiyo.dress.innner.business.diy.material.e r6 = this.g;
        if (r6 == null) goto L16;
        com.yy.weight.extensions.k.J(r6);
        return;
    L16:
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void J(boolean r4, com.duowan.hiyo.dress.base.diy.bean.i r5) {
        D().ZE(r4, r5.b(), r5.a(), new k(this));
    }

    private final void K(Function1<? super String, Unit> r7) {
        AlbumConfig r0 = AlbumConfig.getDefault();
        r0.type = 7;
        r0.mMediaMode = 4;
        r0.styleType = 6;
        r0.singleSelectMode = true;
        Map<String, Object> r3 = r0.toolMap;
        Intrinsics.checkNotNullExpressionValue(r3, "toolMap");
        r3.put("PAGESOURCE", "13");
        r0.videoDisable = true;
        com.yy.appbase.permission.i r2 = new com.yy.appbase.permission.i(11);
        com.yy.hiyo.camera.base.d r4 = new com.yy.hiyo.camera.base.d(6, 1.0f);
        r4.h(r2);
        com.yy.hiyo.camera.base.a r1 = (com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class);
        if (r1 == null) goto L6;
        r1.Ep("DIY", r4, r0, new l(r1, r7));
        return;
    }

    private final void L(com.duowan.hiyo.dress.base.diy.bean.c r4) {
        e0 r0 = this.d;
        if (r0 == null) goto L11;
        Context r1 = r0.getContext();
        if (r1 == null) goto L12;
        com.duowan.hiyo.dress.innner.business.diy.upload.f r5 = new com.duowan.hiyo.dress.innner.business.diy.upload.f.a(r1, r4, new m(this, r4)).o();
        com.yy.framework.core.ui.dialog.frame.h r2 = B();
        if (r2 == null) goto L9;
        r2.x(r5);
    L9:
        com.duowan.hiyo.dress.innner.business.hiido.a.a.r();
        return;
    L12:
        return;
    }

    private static final boolean M(e0 r2, DiyPagePresenter r3) {
        Intrinsics.checkNotNullParameter(r2, "$panelLayer");
        Intrinsics.checkNotNullParameter(r3, "this$0");
        if (r2.getChildCount() > 1) goto L12;
        com.duowan.hiyo.dress.innner.business.diy.material.e r4 = r3.g;
        boolean r1 = false;
        if (r4 != null) goto L7;
    L9:
        if (r1 == false) goto L11;
        r3.m();
        goto L12
    L11:
        r3.z();
        goto L12
    L7:
        if (r4.isShown() != true) goto L9;
        r1 = true;
    L12:
        return true;
    }

    private final void N(com.duowan.hiyo.dress.base.diy.bean.c r4, boolean r5) {
        com.yy.base.logger.m.l("DiyPagePresenter", "uploadPicAndGameToService  public " + r5 + "  gamePath " + r4.a() + " picPath " + r4.b(), new Object[0]);
        com.duowan.hiyo.dress.base.diy.b r0 = D();
        com.duowan.hiyo.dress.base.diy.bean.c r1 = new com.duowan.hiyo.dress.base.diy.bean.c();
        r1.c(r4.a());
        r1.d(r4.b());
        r0.fM(r1, new p(r5, this));
    }

    public static /* synthetic */ boolean n(e0 r0, DiyPagePresenter r1) {
        return M(r0, r1);
    }

    public static final /* synthetic */ DiyMaterialPanel o(DiyPagePresenter r0) {
        return r0.i;
    }

    public static final /* synthetic */ Function1 p(DiyPagePresenter r0) {
        return r0.c;
    }

    public static final /* synthetic */ int q(DiyPagePresenter r0) {
        return r0.l;
    }

    public static final /* synthetic */ com.duowan.hiyo.dress.base.diy.b r(DiyPagePresenter r0) {
        return r0.D();
    }

    public static final /* synthetic */ void s(DiyPagePresenter r0) {
        r0.E();
    }

    public static final /* synthetic */ void t(DiyPagePresenter r0, String r1) {
        r0.G(r1);
    }

    public static final /* synthetic */ void u(DiyPagePresenter r0, boolean r1, com.duowan.hiyo.dress.base.diy.bean.i r2) {
        r0.J(r1, r2);
    }

    public static final /* synthetic */ void v(DiyPagePresenter r0, int r1) {
        r0.l = r1;
    }

    public static final /* synthetic */ void w(DiyPagePresenter r0, boolean r1) {
        r0.m = r1;
    }

    public static final /* synthetic */ void x(DiyPagePresenter r0, com.duowan.hiyo.dress.base.diy.bean.c r1) {
        r0.L(r1);
    }

    public static final /* synthetic */ void y(DiyPagePresenter r0, com.duowan.hiyo.dress.base.diy.bean.c r1, boolean r2) {
        r0.N(r1, r2);
    }

    private final void z() {
        if (this.m == true) goto L6;
        u.X(new b(this), 200);
        return;
    L6:
        f0 r0 = new f0.e().e(x0.k(R.string.short_tips_diy_exit_dialog_title)).c(true).g(true).h(x0.k(R.string.dialog_btn_no)).f(x0.k(R.string.dialog_btn_yes)).d(new c(this)).a();
        com.yy.framework.core.ui.dialog.frame.h r1 = B();
        if (r1 == null) goto L10;
        r1.x(r0);
        return;
    }

    @NotNull
    public final com.duowan.hiyo.dress.base.diy.a A() {
        return this.b;
    }

    @Nullable
    public final com.yy.framework.core.ui.dialog.frame.h B() {
        if (this.k != null) goto L10;
        e0 r0 = this.d;
        if (r0 == null) goto L10;
        Context r1 = r0.getContext();
        if (r1 == null) goto L10;
        this.k = new com.yy.framework.core.ui.dialog.frame.h(r1);
    L10:
        return this.k;
    }

    @NotNull
    public final com.duowan.hiyo.dress.base.dresspage.a C() {
        return this.a;
    }

    public final void I() {
        com.duowan.hiyo.dress.innner.business.diy.material.e r0 = this.g;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.Y(r0);
    L6:
        if (this.g != null) goto L8;
        e0 r1 = this.d;
        Intrinsics.e(r1);
        Context r2 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "panelLayer!!.context");
        this.g = new com.duowan.hiyo.dress.innner.business.diy.material.e(r2, this);
    L8:
        RelativeLayout.LayoutParams r3 = new RelativeLayout.LayoutParams(-1, -1);
        StatusBarManager r4 = StatusBarManager.INSTANCE;
        e0 r5 = this.d;
        if (r5 == null) goto L11;
        Context r6 = r5.getContext();
    L12:
        r3.topMargin = r4.getStatusBarHeightWithDefault(r6);
        com.yy.framework.core.ui.l r7 = this.e;
        if (r7 == null) goto L15;
        r7.setContent(this.g, r3);
    L15:
        e0 r8 = this.d;
        if (r8 == null) goto L19;
        r8.Ac(this.e, true);
        return;
    L19:
        return;
    L11:
        r6 = null;
        goto L12
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.b
    public void a(@NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
        com.yy.base.logger.m.l("DiyPagePresenter", "onPictureClick url " + r4, new Object[0]);
        com.duowan.hiyo.dress.innner.business.hiido.a.a.g(r4);
        com.duowan.hiyo.dress.innner.business.diy.b.a.b(r4, new i(this));
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.b
    public void b() {
        com.duowan.hiyo.dress.innner.business.hiido.a.a.d();
        this.b.a(new j(this));
    }

    @Override // com.duowan.hiyo.dress.base.diy.c
    public void c() {
        com.yy.base.logger.m.l("DiyPagePresenter", "onExitDiyEditPageNotify", new Object[0]);
        H();
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.c
    public void d() {
        z();
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.c
    public void e() {
        com.duowan.hiyo.dress.innner.business.hiido.a.a.k();
        this.b.g(new g(this));
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.c
    public void f() {
        com.duowan.hiyo.dress.innner.business.hiido.a.a.l();
        this.b.c(new f(this));
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.c
    public void g() {
        if (this.h != null) goto L5;
        e0 r1 = this.d;
        Intrinsics.e(r1);
        Context r2 = r1.getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "panelLayer!!.context");
        this.h = new DiyColorPanel(r2, this);
    L5:
        DiyColorPanel r0 = this.h;
        if (r0 == null) goto L9;
        r0.z3(this.d);
    L9:
        if (D().getData().getSelectColor().length() != 0) goto L11;
        boolean r3 = true;
    L12:
        if (r3 == false) goto L17;
        DiyModuleData r4 = D().getData();
        String r5 = (String) kotlin.collections.r.h0(D().getData().getColorList());
        if (r5 != null) goto L16;
        r5 = "";
    L16:
        r4.setSelectColor(r5);
    L17:
        F(((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).getData().getSelectColor());
        com.duowan.hiyo.dress.innner.business.hiido.a.a.c();
        return;
    L11:
        r3 = false;
        goto L12
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.c
    public void h() {
        if (this.m == true) goto L7;
        ToastUtils.n(com.yy.base.g.b, x0.k(R.string.short_tips_diy_no_operate));
        x0.k(R.string.short_tips_diy_no_operate);
        com.duowan.hiyo.dress.innner.business.hiido.a.a.p(false);
        return;
    L7:
        if (((com.yy.hiyo.wallet.base.m) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.m.class)).Sf().getCrystalAmount() >= D().getData().getUpLoadCrystal()) goto L10;
        ((com.duowan.hiyo.dress.innner.business.page.service.c) ServiceManagerProxy.getService(com.duowan.hiyo.dress.innner.business.page.service.c.class)).S4(false);
        com.duowan.hiyo.dress.innner.business.hiido.a.a.p(false);
        return;
    L10:
        com.duowan.hiyo.dress.innner.business.hiido.a.a.p(true);
        this.b.d(new o(this));
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.c
    public void i() {
        com.duowan.hiyo.dress.innner.business.hiido.a r0 = com.duowan.hiyo.dress.innner.business.hiido.a.a;
        r0.f();
        if (this.i != null) goto L5;
        e0 r2 = this.d;
        Intrinsics.e(r2);
        Context r3 = r2.getContext();
        Intrinsics.checkNotNullExpressionValue(r3, "panelLayer!!.context");
        this.i = new DiyMaterialPanel(r3, this);
    L5:
        DiyMaterialPanel r1 = this.i;
        if (r1 == null) goto L8;
        r1.P3(this.d);
    L8:
        r0.h();
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.a
    public void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.COLOR);
        F(r2);
        com.duowan.hiyo.dress.innner.business.hiido.a.a.b();
    }

    @Override // com.duowan.hiyo.dress.base.diy.c
    public void k(@NotNull final e0 r3, @NotNull com.yy.framework.core.m r4, @NotNull com.duowan.hiyo.dress.base.diy.bean.e r5) {
        Intrinsics.checkNotNullParameter(r3, "panelLayer");
        Intrinsics.checkNotNullParameter(r4, "env");
        Intrinsics.checkNotNullParameter(r5, "pageOpenParam");
        D().Ly(false);
        this.d = r3;
        this.e = new com.yy.framework.core.ui.l(r3.getContext());
        this.f = new com.duowan.hiyo.dress.innner.business.diy.ui.g(r3, r5, this);
        com.yy.framework.core.ui.l r6 = this.e;
        if (r6 == null) goto L6;
        r6.setCanKeyback(false);
        r6.setCanHideOutside(false);
        r6.setEnableTouchThrough(true);
        r6.setListener(new n(this));
        r6.setInterceptorBackKeyEventCallback(new com.duowan.hiyo.dress.innner.business.diy.a(r3, this));
        H();
        z.i().l(y.a(a0.z0));
        return;
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.b
    public void l() {
        com.duowan.hiyo.dress.innner.business.hiido.a.a.q();
        K(new DiyPagePresenter$onSelectAlbum$1(this));
    }

    @Override // com.duowan.hiyo.dress.innner.business.diy.callback.b
    public void m() {
        this.b.h(new h(this));
    }

    @Override // com.duowan.hiyo.dress.base.diy.c
    public void onDestroy() {
        com.yy.base.logger.m.l("DiyPagePresenter", "onDestroy", new Object[0]);
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).Zq();
        D().getData().reset();
    }
}
