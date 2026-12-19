package com.yy.hiyo.channel.plugins.party3d.threedguide;

import android.content.Context;
import android.view.LayoutInflater;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.c3;
import com.yy.appbase.unifyconfig.config.d3;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.d1;
import com.yy.base.utils.e0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.plugins.party3d.databinding.u;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.weight.extensions.k;
import kotlin.collections.r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DressMallGuideView extends YYRelativeLayout {

    @NotNull
    public static final a f = null;

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final b c;

    @NotNull
    private final u d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public DressMallGuideView(@NotNull String r7, @NotNull String r8, @NotNull Context r9, @NotNull b r10) {
        Intrinsics.checkNotNullParameter(r7, "mCid");
        Intrinsics.checkNotNullParameter(r8, "mPluginId");
        Intrinsics.checkNotNullParameter(r9, "context");
        Intrinsics.checkNotNullParameter(r10, "mListener");
        super(r9);
        this.a = r7;
        this.b = r8;
        this.c = r10;
        Context r11 = getContext();
        Intrinsics.checkNotNullExpressionValue(r11, "context");
        LayoutInflater r12 = LayoutInflater.from(r11);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");     // Catch: Exception -> L5
        u r13 = u.c(r12, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r13, "bindingInflate(this, Vie…allGuideBinding::inflate)");
        this.d = r13;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "cloth_expose").p("room_id", this.a).p("game_id", this.b));
        d1.u("has_3d_dress_mall_guide_show_" + com.yy.appbase.account.b.n(), true);
        k.k(r13.c, 0, new AnonymousClass1(this), 1, null);
        DyResLoader r14 = DyResLoader.a;
        YYSvgaImageView r15 = r13.d;
        if (e0.i() == false) goto L10;
        com.yy.hiyo.dyres.inner.d r16 = com.duowan.hiyo.dress.base.a.e;
    L11:
        Intrinsics.checkNotNullExpressionValue(r16, "if (LanguageUtils.isRtl(…inger_right\n            }");
        r14.m(r15, r16, true);
        W();
        return;
    L10:
        r16 = com.duowan.hiyo.dress.base.a.f;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r11, e);
        LayoutInflater r17 = LayoutInflater.from(r11);
        Intrinsics.checkNotNullExpressionValue(r17, "from(context)");
        r13 = u.c(r17, this, true);
        goto L7
    }

    public static final /* synthetic */ u S(DressMallGuideView r0) {
        return r0.d;
    }

    public static final /* synthetic */ String T(DressMallGuideView r0) {
        return r0.a;
    }

    public static final /* synthetic */ b U(DressMallGuideView r0) {
        return r0.c;
    }

    public static final /* synthetic */ String V(DressMallGuideView r0) {
        return r0.b;
    }

    private final void W() {
        UserInfoKS r0 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(com.yy.appbase.account.b.n());
        Intrinsics.checkNotNullExpressionValue(r0, "getService(IUserInfoServ…nfo(AccountUtil.getUid())");
        String r1 = r0.avatar3d;
        if (r1 != null) goto L5;
    L8:
        boolean r2 = true;
    L10:
        if (r2 == true) goto L12;
        com.yy.base.imageloader.g.D(this.d.c, r0.avatar3d, 35, 35, R.drawable.bottom_party_3d_virtual_btn);
        return;
    L12:
        m.l("DressMallGuideView", "showLogo avatar 3d is null", new Object[0]);
        com.yy.appbase.unifyconfig.config.a r3 = UnifyConfig.INSTANCE.getConfigData(BssCode.DEFAULT_GENDER_DRESS);
        final d3 r7 = null;
        if ((r3 instanceof c3) == false) goto L15;
        c3 r4 = (c3) r3;
    L16:
        if (r4 == null) goto L18;
        r7 = r4.a();
    L18:
        if (r7 == null) goto L20;
        com.hgrouter.service.b r5 = ServiceManagerProxy.getService(com.duowan.hiyo.dress.base.b.class);
        Intrinsics.checkNotNullExpressionValue(r5, "getService(IDressApiService::class.java)");
        com.duowan.hiyo.dress.base.b.a.a((com.duowan.hiyo.dress.base.b) r5, "", r.r(new Long[]{Long.valueOf(r0.uid)}), false, new DressMallGuideView$showLogo$1(this, r7), 4, null);
        return;
    L20:
        m.d("DressMallGuideView", "showLogo config is null", new Object[0]);
        com.yy.base.imageloader.g.Z(R.drawable.bottom_party_3d_virtual_btn, this.d.c, com.yy.base.imageloader.d.a());
        return;
    L15:
        r4 = null;
        goto L16
    L5:
        if (kotlin.text.h.C(r1) == true) goto L8;
        r2 = false;
        goto L10
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
