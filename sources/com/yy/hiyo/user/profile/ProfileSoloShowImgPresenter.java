package com.yy.hiyo.user.profile;

import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bumptech.glide.load.DataSource;
import com.duowan.hiyo.soloshow.base.SoloShowEntrance;
import com.duowan.hiyo.soloshow.base.SoloShowType;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.user.profile.soloshow.SoloShowContainer;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ProfileSoloShowImgPresenter {

    @NotNull
    public static final a g = null;

    @NotNull
    private final kotlin.j a;
    private long b;

    @Nullable
    private YYFrameLayout c;

    @Nullable
    private YYConstraintLayout d;

    @Nullable
    private DefaultWindow e;
    private boolean f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ YYImageView a;

        public static final class a implements com.yy.base.imageloader.g.d {
            final /* synthetic */ YYImageView a;

            a(YYImageView r1) {
                this.a = r1;
            }

            public static /* synthetic */ void a(Bitmap r0, YYImageView r1) {
                c(r0, r1);
            }

            public static /* synthetic */ void b(YYImageView r0, Bitmap r1) {
                d(r0, r1);
            }

            private static final void c(Bitmap r1, final YYImageView r2) {
                Intrinsics.checkNotNullParameter(r1, "$it");
                Intrinsics.checkNotNullParameter(r2, "$imageView");
                final Bitmap r3 = com.yy.base.utils.e.e(r1);
                if (r3 == null) goto L6;
                com.yy.base.taskexecutor.u.W(new p2(r2, r3));
                return;
            }

            private static final void d(YYImageView r1, Bitmap r2) {
                Intrinsics.checkNotNullParameter(r1, "$imageView");
                Intrinsics.checkNotNullParameter(r2, "$result");
                r1.setImageBitmap(r2);
            }

            @Override // com.hiyo.hgimage.api.g
            public void onLoadFailed(@NotNull Exception r2) {
                Intrinsics.checkNotNullParameter(r2, "e");
            }

            @Override // com.yy.base.imageloader.g.d
            public void onResourceReady(@Nullable final Bitmap r3) {
                if (r3 == null) goto L5;
                final YYImageView r0 = this.a;
                com.yy.base.taskexecutor.u.q(new o2(r3, r0));
                return;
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

        b(YYImageView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            UserInfoKS r6 = (UserInfoKS) kotlin.collections.r.j0(r5);
            if (r6 == null) goto L8;
            String r7 = r6.shot3d;
            if (r7 == null) goto L9;
            YYImageView r0 = this.a;
            com.yy.base.imageloader.g.I(com.yy.base.g.b, r7, new a(r0), com.yy.base.utils.a1.f().m(), com.yy.base.utils.a1.f().e());
            return;
        L9:
            return;
        }
    }

    static {
        g = new a(null);
    }

    public ProfileSoloShowImgPresenter() {
        this.a = kotlin.k.b(ProfileSoloShowImgPresenter$soloShowService$2.INSTANCE);
    }

    public static /* synthetic */ void a(ProfileSoloShowImgPresenter r0, Boolean r1) {
        g(r0, r1);
    }

    public static /* synthetic */ void b(ProfileSoloShowImgPresenter r0, View r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void c(String r0, long r1) {
        k(r0, r1);
    }

    private final com.duowan.hiyo.soloshow.base.e e() {
        return (com.duowan.hiyo.soloshow.base.e) this.a.getValue();
    }

    private static final void g(ProfileSoloShowImgPresenter r3, Boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        UserInfoKS r0 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).u3(r3.b);
        Intrinsics.checkNotNullExpressionValue(r0, "serviceOf<IUserInfoService>().getUserInfo(uid)");
        boolean r1 = com.yy.appbase.extensions.f.g(r0);
        Intrinsics.checkNotNullExpressionValue(r4, "it");
        if (r4.booleanValue() == false) goto L7;
        if (r1 == false) goto L8;
        r3.l();
        return;
    L8:
        return;
    }

    private final void j() {
        com.yy.base.logger.m.l("ProfileSoloShowImgPresenter", "openSoloShow", new Object[0]);
        com.duowan.hiyo.soloshow.base.g r1 = new com.duowan.hiyo.soloshow.base.g(SoloShowType.OpenFashionShow, this.b, "ProfileSoloShowImgPresenter_FashionShow");
        r1.w(new LinkedHashMap());
        r1.y(false);
        r1.s(SoloShowEntrance.ProfilePage);
        e().Rm(r1);
        final String r4 = "2";
        ((com.duowan.hiyo.soloshow.base.e) ServiceManagerProxy.getService(com.duowan.hiyo.soloshow.base.e.class)).UN(com.yy.appbase.account.b.n(), new n2(r4));
    }

    private static final void k(String r5, long r6) {
        Intrinsics.checkNotNullParameter(r5, "$abType");
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "space_ride_click");
        if (r6 != 0) goto L5;
        String r2 = "0";
    L6:
        com.yy.yylite.commonbase.hiido.i.O(r0.p("if_soloshow", r2).p("soloshow_page_source", "1").p("other_uid", com.yy.appbase.account.b.n() + "").p("subject_object", "1").p("soloshow_id", String.valueOf(r6)).p("group_type", r5));
        return;
    L5:
        r2 = "1";
        goto L6
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private final void l() {
        com.yy.base.logger.m.l("ProfileSoloShowImgPresenter", "startGameView", new Object[0]);
        YYConstraintLayout r1 = this.d;
        if (r1 == null) goto L6;
        r1.setVisibility(0);
    L6:
        YYFrameLayout r2 = this.c;
        if (r2 == null) goto L10;
        r2.setVisibility(0);
    L10:
        YYConstraintLayout r3 = this.d;
        ViewGroup.LayoutParams r4 = null;
        if (r3 == null) goto L13;
        ViewGroup.LayoutParams r5 = r3.getLayoutParams();
    L14:
        if (r5 == null) goto L17;
        r5.height = (com.yy.base.utils.a1.f().m() * 250) / 360;
    L17:
        YYConstraintLayout r6 = this.d;
        if (r6 == null) goto L21;
        r6.setLayoutParams(r5);
    L21:
        YYConstraintLayout r7 = this.d;
        if (r7 == null) goto L24;
        r7.setOnClickListener(new m2(this));
    L24:
        YYFrameLayout r8 = this.c;
        if (r8 == null) goto L27;
        r4 = r8.getLayoutParams();
    L27:
        if (r4 == null) goto L30;
        r4.height = (com.yy.base.utils.a1.f().m() * 250) / 360;
    L30:
        YYFrameLayout r9 = this.c;
        if (r9 == null) goto L34;
        r9.setLayoutParams(r4);
    L34:
        YYFrameLayout r10 = new YYFrameLayout(com.yy.base.g.b);
        YYFrameLayout r11 = new YYFrameLayout(com.yy.base.g.b);
        r10.setBackgroundResource(R.drawable.bg_me_tab);
        r10.addView(r11, new FrameLayout.LayoutParams(-1, (int) (((double) com.yy.base.utils.a1.f().i()) * 0.4889d)));
        r11.setPadding(0, CommonExtensionsKt.d(50).intValue(), 0, CommonExtensionsKt.d(50).intValue());
        YYImageView r0 = new YYImageView(com.yy.base.g.b);
        r0.setAdjustViewBounds(true);
        r11.addView(r0, new FrameLayout.LayoutParams(-2, -1, 1));
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(this.b, new b(r0));
        YYFrameLayout r12 = this.c;
        if (r12 == null) goto L38;
        r12.addView(r10, new ViewGroup.LayoutParams(-1, -2));
        return;
    L38:
        return;
    L13:
        r5 = null;
        goto L14
    }

    private static final void m(ProfileSoloShowImgPresenter r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.base.logger.m.l("ProfileSoloShowImgPresenter", "gameTouchView onClick", new Object[0]);
        r2.j();
    }

    public final void d(@Nullable com.yy.base.callback.a<Boolean> r2) {
        if (r2 == null) goto L5;
        r2.onResponse(Boolean.TRUE);
        return;
    }

    public final void f() {
        com.yy.base.logger.m.l("ProfileSoloShowImgPresenter", "initProfileSetData", new Object[0]);
        e().Rf(this.b, new l2(this));
    }

    public final void h(@NotNull DefaultWindow r2, long r3, @NotNull SoloShowContainer r5) {
        Intrinsics.checkNotNullParameter(r2, "window");
        Intrinsics.checkNotNullParameter(r5, "mSoloShowContanier");
        this.e = r2;
        this.b = r3;
        if (com.yy.appbase.util.u.j(r5) == true) goto L5;
        this.c = r5.getGameContainer();
        this.d = r5.getGameTouchView();
    L5:
        f();
    }

    public final void i() {
        this.f = true;
        this.e = null;
        this.c = null;
        this.d = null;
    }
}
