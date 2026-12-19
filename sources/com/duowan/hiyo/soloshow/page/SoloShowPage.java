package com.duowan.hiyo.soloshow.page;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.duowan.hiyo.soloshow.base.SoloPageData;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.duowan.hiyo.soloshow.page.button.SoloSwitchBt;
import com.duowan.hiyo.soloshow.page.button.SoloSwitchBtnType;
import com.duowan.hiyo.soloshow.report.SoloShowReport;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.c0;
import com.yy.appbase.service.callback.v;
import com.yy.appbase.service.g0;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.x0;
import com.yy.framework.core.a0;
import com.yy.framework.core.ui.StatusBarManager;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.o;
import net.ihago.uinfo.api.uinfo.ERet;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class SoloShowPage extends YYConstraintLayout {

    @NotNull
    public static final c m = null;

    @NotNull
    private final com.duowan.hiyo.soloshow.base.g d;

    @NotNull
    private final String f;

    @Nullable
    private com.duowan.hiyo.soloshow.page.a g;

    @NotNull
    private final com.duowan.hiyo.soloshow.databinding.c h;

    @NotNull
    private final kotlin.j i;

    @Nullable
    private com.duowan.hiyo.virtualscene.c j;

    @NotNull
    private final kotlin.j k;

    @NotNull
    private final com.yy.base.event.kvo.helper.a l;

    public static final class a implements com.duowan.hiyo.soloshow.page.button.c {
        final /* synthetic */ SoloShowPage a;

        a(SoloShowPage r1) {
            this.a = r1;
        }

        @Override // com.duowan.hiyo.soloshow.page.button.c
        public void a(@NotNull SoloSwitchBtnType r4) {
            Intrinsics.checkNotNullParameter(r4, "type");
            if (r4 != SoloSwitchBtnType.SOLO_SHOW_FASHION_TYPE) goto L5;
            SoloShowPage r5 = this.a;
            SoloShowType r0 = SoloShowType.OpenFashionShow;
        L6:
            SoloShowPage.n4(r5, r0, null, 2, null);
            return;
        L5:
            r5 = this.a;
            r0 = SoloShowType.OpenAssetsShow;
            goto L6
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.appbase.callback.b<com.duowan.hiyo.virtualmall.resource.a> {
        final /* synthetic */ SoloShowPage a;

        b(SoloShowPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(com.duowan.hiyo.virtualmall.resource.a r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
        }

        public void a(@Nullable com.duowan.hiyo.virtualmall.resource.a r3, @NotNull Object... r4) {
            Intrinsics.checkNotNullParameter(r4, "ext");
            if (r3 == null) goto L6;
            SoloShowPage r5 = this.a;
            ((com.duowan.hiyo.dress.base.diy.b) ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.diy.b.class)).VJ(r3);
            SoloShowPage.n4(r5, SoloShowType.OpenDiyPage, null, 2, null);
            return;
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[SoloShowType.values().length];
            r0[SoloShowType.OpenFashionShow.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L13:
            r0[SoloShowType.OpenAssetsShow.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L19:
            r0[SoloShowType.OpenDiyPage.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L15:
            r0[SoloShowType.OpenDressUp.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L7:
            a = r0;
        }
    }

    public static final class e implements c0 {
        final /* synthetic */ String a;
        final /* synthetic */ SoloShowPage b;

        e(String r1, SoloShowPage r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.c0
        public void c(@Nullable String r4, int r5) {
            com.yy.base.featurelog.c.l("onChangeAvatarClick upload onUISuccess path = " + this.a + " imageUr = " + r4);
            m.l("SoloShowPage", "onChangeAvatarClick upload onUISuccess path: " + this.a + " , imageUrl: " + r4, new Object[0]);
            SoloShowPage r6 = this.b;
            if (r4 != null) goto L5;
            r4 = "";
        L5:
            SoloShowPage.T3(r6, r4);
            z.i().l(y.b(a0.A, Long.valueOf(com.yy.appbase.account.b.n())));
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.upload_success), 0);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20027251").p("event", "click").p("element_id", "10015"));
        }

        @Override // com.yy.appbase.service.callback.b0
        public void k(int r3, @Nullable String r4, @Nullable String r5) {
            com.yy.base.featurelog.c.l("onChangeAvatarClick upload onResponseError response = " + r5);
            m.l("SoloShowPage", "onChangeAvatarClick upload onResponseError response = " + r5, new Object[0]);
            if (r3 == ERet.KRetUinfoAvatarLimit.getValue()) goto L6;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.upload_failed), 0);
            return;
        }

        @Override // com.yy.appbase.service.callback.b0
        public void onError(@Nullable com.hiyo.grace.g<?> r2, @Nullable Exception r3, int r4) {
            com.yy.base.featurelog.c.l("onChangeAvatarClick upload onError = " + r3);
            m.l("SoloShowPage", "onChangeAvatarClick upload onError = " + r3, new Object[0]);
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.upload_failed), 0);
        }
    }

    public static final class f implements v {
        final /* synthetic */ boolean a;
        final /* synthetic */ SoloShowPage b;

        f(boolean r1, SoloShowPage r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.v
        public void a(@Nullable String r1, long r2) {
            if (this.a == false) goto L6;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.check_network_and_retry), 0);
            return;
        }

        @Override // com.yy.appbase.service.callback.v
        public void b(@NotNull UserInfoKS r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            if (this.a == false) goto L5;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.tips_restore_avatar_success), 0);
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("reuse_previous_avatar_click"));
        L5:
            com.duowan.hiyo.soloshow.page.a r5 = SoloShowPage.P3(this.b);
            if (r5 == null) goto L8;
            r5.d();
        L8:
            com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("cancel_avatar_synchro").p("cancel_type", "2"));
        }
    }

    public static final class g implements com.yy.appbase.service.callback.m {
        final /* synthetic */ SoloShowPage a;

        g(SoloShowPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(@Nullable String r3) {
            if (r3 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            ToastUtils.q(com.yy.base.g.b, x0.k(R.string.upload_failed), 0);
            com.yy.base.featurelog.c.l("onChangeAvatarClick avatar path is null");
            m.l("SoloShowPage", "onChangeAvatarClick avatar path is null", new Object[0]);
            return;
        L12:
            SoloShowPage.Q3(this.a, r3);
            return;
        L5:
            if (kotlin.text.h.C(r3) == true) goto L8;
            r1 = false;
            goto L9
        }

        @Override // com.yy.appbase.service.callback.m
        public void j8() {
            SoloShowPage.R3(this.a, true);
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void onBackPress() {
            com.yy.appbase.service.callback.l.a(this);
        }
    }

    static {
        m = new c(null);
    }

    public SoloShowPage(@NotNull Context r7, @NotNull com.duowan.hiyo.soloshow.base.g r8, @NotNull String r9, @Nullable com.duowan.hiyo.soloshow.page.a r10) {
        Intrinsics.checkNotNullParameter(r7, "mContext");
        Intrinsics.checkNotNullParameter(r8, "soloParam");
        Intrinsics.checkNotNullParameter(r9, "sessionId");
        super(r7);
        this.d = r8;
        this.f = r9;
        this.g = r10;
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r12 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        com.duowan.hiyo.soloshow.databinding.c r13 = com.duowan.hiyo.soloshow.databinding.c.b(r12, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(this, Lay…ShowPageBinding::inflate)");
        this.h = r13;
        this.i = kotlin.k.b(new SoloShowPage$pageData$2(this));
        this.k = kotlin.k.b(SoloShowPage$dressService$2.INSTANCE);
        com.yy.base.event.kvo.helper.a r14 = new com.yy.base.event.kvo.helper.a(this);
        this.l = r14;
        int r15 = 0;
        setClipChildren(false);
        final com.yy.hiyo.channel.creator.bean.d r16 = (com.yy.hiyo.channel.creator.bean.d) com.yy.base.utils.json.a.j(d1.o("key_last_create_3d_fill_in_info"), com.yy.hiyo.channel.creator.bean.d.class);
        d4();
        r14.d(getPageData());
        r13.b.setOnClickListener(new com.duowan.hiyo.soloshow.page.e(this));
        r13.q.setOnClickCallback(new a(this));
        if (com.yy.base.g.f == false) goto L10;
        r13.k.setVisibility(0);
    L11:
        r13.k.setOnClickListener(new com.duowan.hiyo.soloshow.page.f(this));
        r13.d.setOnClickListener(new com.duowan.hiyo.soloshow.page.g(this));
        r13.f.setOnClickListener(new h(this));
        if (getPageData().getUid() != com.yy.appbase.account.b.n()) goto L14;
        YYTextView r17 = r13.d;
        int r1 = R.string.my_solo_show_go_to_dressup;
    L15:
        r17.setText(x0.k(r1));
        r13.o.setOnClickListener(new i(this));
        r13.n.setOnClickListener(new j(this));
        r13.i.setOnClickListener(new k(r16));
        YYTextView r18 = r13.g;
        FontUtils.FontType r2 = FontUtils.FontType.ROBOTO_BOLD;
        FontUtils.d(r18, FontUtils.b(r2));
        FontUtils.d(r13.j, FontUtils.b(r2));
        if (this.d.b() == SoloShowEntrance.MeProfilePage) goto L18;
    L23:
        r13.i.setVisibility(8);
        r13.f.setVisibility(8);
        r13.o.setVisibility(8);
        if (this.d.k() == false) goto L26;
        r13.n.setVisibility(0);
        r13.d.setVisibility(8);
    L27:
        SoloShowReport r19 = SoloShowReport.a;
        if (r16 == null) goto L31;
        String r110 = r16.b();
        if (r110 == null) goto L31;
    L32:
        r19.m(r110);
    L34:
        if (this.d.m() == SoloShowType.EnterShowAndFashionShowProfile) goto L38;
        if (this.d.m() == SoloShowType.OpenMeTabShow) goto L38;
    L44:
        if (getPageData().getNeedTrain() == false) goto L47;
        r13.p.setBackground(new ColorDrawable(0));
    L47:
        if (this.d.j() == true) goto L49;
    L51:
        boolean r20 = false;
    L52:
        YYTextView r111 = r13.c;
        if (r20 == true) goto L56;
        r15 = 8;
    L56:
        r111.setVisibility(r15);
        if (getPageData().getUid() != com.yy.appbase.account.b.n()) goto L59;
    L63:
        YYTextView r21 = r13.d;
        int r22 = R.drawable.bg_solo_go_to_dressup_bt;
    L64:
        r21.setBackground(x0.e(r22));
        com.yy.weight.extensions.k.k(r13.c, 0, new AnonymousClass10(this), 1, null);
        e4();
        return;
    L59:
        if (this.d.b() != SoloShowEntrance.GameResult) goto L61;
    L62:
        YYTextView r23 = r13.h;
        Intrinsics.checkNotNullExpressionValue(r23, "binding.btToPlay");
        com.yy.weight.extensions.k.Y(r23);
        r13.h.setOnClickListener(new l(this));
        r21 = r13.d;
        r22 = R.drawable.bg_solo_show_white_bt2;
        goto L64
    L61:
        if (this.d.b() != SoloShowEntrance.GameTab) goto L63;
    L49:
        if (getPageData().getUid() != com.yy.appbase.account.b.n()) goto L51;
        UserInfoKS r24 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r24, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        r20 = com.yy.appbase.extensions.f.f(r24);
    L38:
        if (this.d.n() != com.yy.appbase.account.b.n()) goto L44;
        if (this.d.m() != SoloShowType.OpenMeTabShow) goto L42;
        r13.n.setVisibility(8);
        r13.o.setVisibility(8);
    L42:
        r13.d.setVisibility(8);
        r13.i.setVisibility(8);
        r13.f.setVisibility(8);
    L31:
        r110 = "";
        goto L32
    L26:
        r13.n.setVisibility(8);
        r13.d.setVisibility(0);
        goto L27
    L18:
        if (this.d.n() != com.yy.appbase.account.b.n()) goto L23;
        r13.d.setVisibility(8);
        r13.n.setVisibility(8);
        r13.i.setVisibility(0);
        r13.f.setVisibility(0);
        if (this.d.k() == false) goto L22;
        r13.o.setVisibility(0);
        goto L34
    L22:
        r13.o.setVisibility(8);
        goto L34
    L14:
        r17 = r13.d;
        r1 = R.string.solo_show_go_to_dressup;
        goto L15
    L10:
        r13.k.setVisibility(8);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r25 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r25, "from(context)");
        r13 = com.duowan.hiyo.soloshow.databinding.c.b(r25, this);
        goto L7
    }

    public static /* synthetic */ void B3(SoloShowPage r0, View r1) {
        C3(r0, r1);
    }

    private static final void C3(SoloShowPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.duowan.hiyo.soloshow.page.a r2 = r0.g;
        if (r2 == null) goto L6;
        r2.d();
        return;
    }

    private static final void D3(SoloShowPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.framework.core.v.r().e(com.yy.appbase.a.X, new b(r2));
    }

    private static final void H3(SoloShowPage r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        n4(r3, SoloShowType.OpenDressUp, null, 2, null);
        SoloShowReport.a.i(r3.getPageData().getUid(), r3.d, "2");
    }

    private static final void J3(SoloShowPage r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        n4(r3, SoloShowType.OpenDressUp, null, 2, null);
        SoloShowReport.a.i(r3.getPageData().getUid(), r3.d, "2");
    }

    private static final void K3(SoloShowPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f4();
    }

    private static final void L3(SoloShowPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.f4();
    }

    private static final void M3(com.yy.hiyo.channel.creator.bean.d r2, View r3) {
        SoloShowReport r4 = SoloShowReport.a;
        if (r2 == null) goto L6;
        String r5 = r2.b();
        if (r5 == null) goto L6;
    L7:
        r4.l(r5);
        com.yy.hiyo.channel.creator.service.c.a.a((com.yy.hiyo.channel.creator.service.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.creator.service.c.class), "11", null, 2, null);
        return;
    L6:
        r5 = "";
        goto L7
    }

    private static final void N3(SoloShowPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.a4();
    }

    public static final /* synthetic */ com.duowan.hiyo.virtualscene.c O3(SoloShowPage r0) {
        return r0.j;
    }

    public static final /* synthetic */ com.duowan.hiyo.soloshow.page.a P3(SoloShowPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ void Q3(SoloShowPage r0, String r1) {
        r0.c4(r1);
    }

    public static final /* synthetic */ void R3(SoloShowPage r0, boolean r1) {
        r0.i4(r1);
    }

    public static final /* synthetic */ void S3(SoloShowPage r0) {
        r0.o4();
    }

    public static final /* synthetic */ void T3(SoloShowPage r0, String r1) {
        r0.p4(r1);
    }

    private final void V3() {
        if (getPageData().getPageType() == SoloShowType.OpenFashionShow) goto L9;
        if (getPageData().getPageType() == SoloShowType.OpenAssetsShow) goto L9;
        if (getPageData().getPageType() == SoloShowType.OpenDressUp) goto L9;
        return;
    L9:
        if (this.j == null) goto L27;
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        String r1 = r0.avatar3d;
        boolean r2 = false;
        if (r1 != null) goto L13;
    L16:
        boolean r3 = true;
    L17:
        if (r3 == true) goto L24;
        String r4 = r0.shot3d;
        if (r4 != null) goto L21;
    L22:
        r2 = true;
    L23:
        if (r2 == true) goto L24;
        return;
    L21:
        if (kotlin.text.h.C(r4) == false) goto L23;
    L24:
        com.duowan.hiyo.dress.base.b.a.a(getDressService(), "", r.e(Long.valueOf(com.yy.appbase.account.b.n())), false, new SoloShowPage$checkGen3dAvatar$1$1(this), 4, null);
        return;
    L13:
        if (kotlin.text.h.C(r1) == true) goto L16;
        r3 = false;
        goto L17
    }

    private final void W3() {
        getDressService().Fx(getPageData().getUid(), new com.duowan.hiyo.soloshow.page.d(this));
    }

    private static final void X3(SoloShowPage r6, Long r7) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        boolean r1 = false;
        m.l("SoloShowPage", "initSwitchStatus hasMount:" + r7, new Object[0]);
        SoloPageData r8 = r6.getPageData();
        if (r7 != null) goto L6;
    L7:
        r1 = true;
    L8:
        r8.setHasMount(r1);
        return;
    L6:
        if (r7.longValue() == 0) goto L8;
        goto L7
    }

    private final void a4() {
        Message r0 = Message.obtain();
        r0.what = com.yy.framework.core.d.IM_ROOM_SHOW;
        Bundle r1 = new Bundle();
        UserInfoKS r2 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(getPageData().getUid());
        Intrinsics.checkNotNullExpressionValue(r2, "serviceOf<IUserInfoServi…getUserInfo(pageData.uid)");
        r1.putLong("target_uid", r2.uid);
        r1.putBoolean("from_pk_game_result_page", true);
        r1.putInt("bundle_im_from", 4);
        r1.putInt("im_page_source", 7);
        r1.putInt("im_page_scene", 1);
        r1.putInt("im_panel_type", 1);
        r0.setData(r1);
        com.yy.framework.core.v.r().n(r0);
    }

    private final void c4(String r5) {
        com.yy.base.featurelog.c.l("onChangeAvatarClick path = " + r5);
        m.l("SoloShowPage", "onChangeAvatarClick path = " + r5, new Object[0]);
        com.yy.base.featurelog.c.l("onChangeAvatarClick start upload image");
        m.l("SoloShowPage", "onChangeAvatarClick start upload image", new Object[0]);
        ((g0) ServiceManagerProxy.getService(g0.class)).updateAvatar(r5, new e(r5, this));
    }

    private final void d4() {
        if (this.d.l() == true) goto L5;
    L13:
        com.duowan.hiyo.soloshow.page.a r0 = this.g;
        if (r0 == null) goto L19;
        r0.a();
        return;
    L19:
        return;
    L5:
        if (this.d.f() == true) goto L13;
        if (getPageData().getPageType() == SoloShowType.EnterShowAndFashionShowProfile) goto L13;
        if (getPageData().getPageType() == SoloShowType.OpenMeTabShow) goto L13;
        com.duowan.hiyo.soloshow.page.a r1 = this.g;
        if (r1 == null) goto L17;
        r1.showLoading();
        return;
    }

    private final void e4() {
        if (getPageData().getPageType() != SoloShowType.OpenFashionShow) goto L6;
        getPageData().setHasMount(false);
        W3();
        return;
    }

    private final void f4() {
        n4(this, SoloShowType.OpenDressUp, null, 2, null);
        Map<String, Object> r0 = this.d.g();
        if (r0 == null) goto L6;
        Object r1 = r0.get("nearbyExpire");
        if (r1 == null) goto L6;
    L7:
        boolean r2 = ((Boolean) r1).booleanValue();
        com.yy.yylite.commonbase.hiido.a r3 = com.yy.yylite.commonbase.hiido.a.o().d("60131183").p("function_id", "profile_bg_2degree_pg_due_reminder_button_click");
        if (r2 == false) goto L10;
        String r4 = "1";
    L11:
        com.yy.yylite.commonbase.hiido.i.O(r3.p("period_status", r4));
        SoloShowReport.a.i(getPageData().getUid(), this.d, "1");
        return;
    L10:
        r4 = "2";
    L6:
        r1 = Boolean.FALSE;
        goto L7
    }

    private final SoloPageData getPageData() {
        return (SoloPageData) this.i.getValue();
    }

    private final void i4(boolean r11) {
        UserInfoKS r5 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r5, "serviceOf<IUserInfoServi…nfo(AccountUtil.getUid())");
        Map<String, String> r8 = j0.e(o.a("cancel_type", "2"));
        ((g0) ServiceManagerProxy.getService(g0.class)).sz(r5, false, -1, r8, new f(r11, this));
    }

    public static /* synthetic */ void n4(SoloShowPage r0, SoloShowType r1, String r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        r0.l4(r1, r2);
    }

    private final void o4() {
        com.yy.hiyo.camera.base.d r0 = new com.yy.hiyo.camera.base.d(1, 1.0f);
        r0.j(true);
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).zt("FTEditAvatarProfile", new g(this), r0);
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").e("customize_avatar_click"));
    }

    private final void p4(String r7) {
        String r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n()).nick;
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoServi…ccountUtil.getUid()).nick");
        Message r1 = Message.obtain();
        Bundle r2 = new Bundle();
        r2.putLong("uid", com.yy.appbase.account.b.n());
        r2.putInt("index", 0);
        ArrayList<String> r3 = new ArrayList();
        r3.add(r7);
        r2.putStringArrayList("photo_list", r3);
        r2.putBoolean("add_water_mark", true);
        r2.putInt("from_entrance", 5);
        r2.putString("watermark_nick", r0);
        r2.putBoolean("use_3d_avatar", true);
        r1.what = com.yy.framework.core.d.OPEN_WINDOW_PHOTO;
        r1.setData(r2);
        com.yy.framework.core.v.r().v(r1);
        i4(false);
    }

    public static /* synthetic */ void r3(SoloShowPage r0, View r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void s3(SoloShowPage r0, View r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void t3(SoloShowPage r0, View r1) {
        D3(r0, r1);
    }

    private final void t4() {
        com.duowan.hiyo.soloshow.page.a r0 = this.g;
        if (r0 == null) goto L6;
        r0.a();
        return;
    }

    public static /* synthetic */ void u3(SoloShowPage r0, View r1) {
        N3(r0, r1);
    }

    public static /* synthetic */ void v3(SoloShowPage r0, View r1) {
        H3(r0, r1);
    }

    private final void v4() {
        m.l("SoloShowPage", "updatePageType loadCompleted:" + getPageData().getLoadGameCompleted() + " last:" + getPageData().getLastPageType() + " cur:" + getPageData().getPageType(), new Object[0]);
        if (getPageData().getLoadGameCompleted() == true) goto L5;
        return;
    L5:
        ViewGroup.LayoutParams r0 = this.h.m.getLayoutParams();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) r0)).topMargin = StatusBarManager.INSTANCE.getStatusBarHeightWithDefault(getContext());
        SoloShowType r1 = getPageData().getPageType();
        SoloShowType r2 = SoloShowType.OpenFashionShow;
        if (r1 != r2) goto L8;
    L11:
        this.h.m.setVisibility(0);
        if (getPageData().getPageType() != r2) goto L14;
        SoloSwitchBt r3 = this.h.q;
        SoloSwitchBtnType r4 = SoloSwitchBtnType.SOLO_SHOW_FASHION_TYPE;
    L15:
        r3.setBtnType(r4);
        return;
    L14:
        r3 = this.h.q;
        r4 = SoloSwitchBtnType.SOLO_SHOW_ASSETS_TYPE;
        goto L15
    L8:
        if (getPageData().getPageType() == SoloShowType.OpenAssetsShow) goto L11;
        this.h.m.setVisibility(8);
    }

    public static /* synthetic */ void w3(SoloShowPage r0, Long r1) {
        X3(r0, r1);
    }

    public static /* synthetic */ void y3(SoloShowPage r0, View r1) {
        J3(r0, r1);
    }

    public static /* synthetic */ void z3(com.yy.hiyo.channel.creator.bean.d r0, View r1) {
        M3(r0, r1);
    }

    public final void Y3() {
        m.l("SoloShowPage", "closeDressUp:" + getPageData().getLastPageType(), new Object[0]);
        if (getPageData().getPageType() == SoloShowType.OpenDressUp) goto L7;
        if (getPageData().getPageType() == SoloShowType.OpenDiyPage) goto L7;
        return;
    L7:
        if (getPageData().getLastPageType() != null) goto L11;
        com.duowan.hiyo.soloshow.page.a r0 = this.g;
        if (r0 == null) goto L16;
        r0.d();
        return;
    L16:
        return;
    L11:
        SoloShowType r1 = getPageData().getLastPageType();
        Intrinsics.e(r1);
        n4(this, r1, null, 2, null);
        if (getPageData().getPageType() != SoloShowType.OpenFashionShow) goto L18;
        W3();
        return;
    }

    @KvoMethodAnnotation(name = "kvo_solo_has_mount", sourceClass = SoloPageData.class)
    public final void checkHasMount(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        SoloSwitchBt r3 = this.h.q;
        if (getPageData().getHasMount() == false) goto L5;
        int r0 = 0;
    L6:
        r3.setVisibility(r0);
        return;
    L5:
        r0 = 8;
        goto L6
    }

    @NotNull
    public final com.duowan.hiyo.dress.base.b getDressService() {
        return (com.duowan.hiyo.dress.base.b) this.k.getValue();
    }

    @NotNull
    public final ViewGroup getGameContainer() {
        YYFrameLayout r0 = this.h.p;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.gameContainer");
        return r0;
    }

    @NotNull
    public final String getSessionId() {
        return this.f;
    }

    @NotNull
    public final com.duowan.hiyo.soloshow.base.g getSoloParam() {
        return this.d;
    }

    public final long getUid() {
        return getPageData().getUid();
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void j4(int r2, int r3) {
        if (getLayoutParams() != null) goto L6;
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(r2, r3);
    L5:
        setLayoutParams(r0);
        return;
    L6:
        r0 = getLayoutParams();
        if (r0 == null) goto L11;
        r0.width = r2;
        r0.height = r3;
        goto L5
    L11:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void l4(@NotNull SoloShowType r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r4, "type");
        getPageData().setLastPageType(getPageData().getPageType());
        getPageData().setPageType(r4);
        int r6 = d.a[r4.ordinal()];
        if (r6 != 1) goto L5;
        com.duowan.hiyo.virtualscene.c r7 = this.j;
        if (r7 == null) goto L36;
        r7.a(getPageData().getUid());
    L36:
        SoloShowReport.a.s(getPageData().getUid(), this.d, "1");
        com.duowan.hiyo.soloshow.page.a r8 = this.g;
        if (r8 == null) goto L45;
        r8.b(false);
        return;
    L45:
        return;
    L5:
        if (r6 != 2) goto L7;
        com.duowan.hiyo.virtualscene.c r9 = this.j;
        if (r9 == null) goto L32;
        r9.e(getPageData().getUid());
    L32:
        SoloShowReport.a.s(getPageData().getUid(), this.d, "2");
        return;
    L7:
        if (r6 != 3) goto L9;
        com.duowan.hiyo.virtualscene.c r10 = this.j;
        if (r10 == null) goto L42;
        r10.b();
        return;
    L42:
        return;
    L9:
        if (r6 == 4) goto L12;
        return;
    L12:
        if (this.d.g() != null) goto L15;
        if (r5 == null) goto L15;
        this.d.w(new LinkedHashMap());
    L15:
        Map<String, Object> r11 = this.d.g();
        if (r11 == null) goto L20;
        if (r5 != null) goto L19;
        r5 = "";
    L19:
        r11.put("suitList", r5);
    L20:
        com.duowan.hiyo.virtualscene.c r12 = this.j;
        if (r12 == null) goto L23;
        r12.c();
    L23:
        SoloShowReport.a.p(getPageData().getUid(), this.d);
        com.duowan.hiyo.soloshow.page.a r13 = this.g;
        if (r13 == null) goto L40;
        r13.b(true);
        return;
    }

    @KvoMethodAnnotation(name = "kvo_solo_page_load_game_completed", sourceClass = SoloPageData.class)
    public final void loadGameCompleted(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "eventIntent");
        m.l("SoloShowPage", "loadGameCompleted " + getPageData().getLoadGameCompleted(), new Object[0]);
        v4();
        if (getPageData().getLoadGameCompleted() == false) goto L6;
        t4();
        V3();
        return;
    }

    public final void onDestroy() {
        m.l("SoloShowPage", "onDestroy", new Object[0]);
        t4();
        if (getParent() != null) goto L5;
    L13:
        this.l.a();
        this.g = null;
        this.j = null;
        return;
    L5:
        if ((getParent() instanceof ViewGroup) == false) goto L13;
        ViewParent r0 = getParent();     // Catch: Exception -> L8
        Intrinsics.f(r0, "null cannot be cast to non-null type android.view.ViewGroup");     // Catch: Exception -> L8
        ((ViewGroup) r0).removeView(this);     // Catch: Exception -> L8
    L8:
        e = move-exception;
        m.e("removeSelfFromParent", e);
        if (com.yy.base.g.f == false) goto L13;
        throw e;
    }

    @KvoMethodAnnotation(name = "kvo_solo_page_type", sourceClass = SoloPageData.class)
    public final void pageTypeChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        v4();
    }

    public final void setBehavior(@Nullable com.duowan.hiyo.virtualscene.c r1) {
        this.j = r1;
    }

    public final void u4(int r3, int r4, int r5) {
        if (getLayoutParams() != null) goto L6;
        YYFrameLayout r0 = this.h.p;
        ViewGroup.LayoutParams r1 = new ConstraintLayout.LayoutParams(r4, r5);
    L5:
        r0.setLayoutParams(r1);
        j4(r4, r3);
        return;
    L6:
        r0 = this.h.p;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.gameContainer");
        r1 = r0.getLayoutParams();
        if (r1 == null) goto L12;
        r1.width = r4;
        r1.height = r5;
        goto L5
    L12:
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
