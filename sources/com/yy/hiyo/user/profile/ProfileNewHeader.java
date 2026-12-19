package com.yy.hiyo.user.profile;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.ClipData;
import android.content.Context;
import android.os.Message;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import biz.ESexType;
import biz.UserInfo;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.squareup.wire.AndroidMessage;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.widget.headframe.HeadFrameImageView;
import com.yy.appbase.user.official.HagoOfficialLabel;
import com.yy.appbase.widget.MultiAvatarView;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.span.ChainSpan;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.base.srv.iplocation.GetClientIPRes;
import net.ihago.base.srv.iplocation.IPInfo;
import net.ihago.room.srv.follow.GetCommonFollowListRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ProfileNewHeader extends YYConstraintLayout {

    @NotNull
    public static final a o = null;

    @Nullable
    private String d;

    @Nullable
    private AnimatorSet f;

    @NotNull
    private final com.yy.base.event.kvo.helper.a g;

    @Nullable
    private HeadFrameType h;

    @Nullable
    private RecycleImageView i;

    @Nullable
    private CircleImageView j;

    @Nullable
    private Long k;

    @NotNull
    private final com.yy.hiyo.user.databinding.g l;

    @NotNull
    private final HeadFrameImageView m;

    @Nullable
    private String n;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.permission.helper.a {
        final /* synthetic */ ProfileNewHeader a;

        b(ProfileNewHeader r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.permission.helper.a
        public void a(@NotNull String[] r3) {
            Intrinsics.checkNotNullParameter(r3, "permission");
            this.a.e4(false, null);
        }

        @Override // com.yy.appbase.permission.helper.a
        public void b(@NotNull String[] r2) {
            Intrinsics.checkNotNullParameter(r2, "permission");
            ProfileNewHeader.H3(this.a);
        }
    }

    public static final class c extends com.yy.hiyo.proto.callback.k<GetClientIPRes> {
        final /* synthetic */ ProfileNewHeader g;

        c(ProfileNewHeader r1) {
            this.g = r1;
        }

        public static /* synthetic */ void x(GetClientIPRes r0, ProfileNewHeader r1) {
            z(r0, r1);
        }

        private static final void z(GetClientIPRes r1, ProfileNewHeader r2) {
            Intrinsics.checkNotNullParameter(r1, "$res");
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (TextUtils.isEmpty(r1.info.city) == true) goto L6;
            r2.e4(true, r1.info.city);
            return;
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            y((GetClientIPRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            y((GetClientIPRes) r1, r2, r4);
        }

        public void y(@NotNull final GetClientIPRes r2, long r3, @NotNull String r5) {
            Intrinsics.checkNotNullParameter(r2, "res");
            Intrinsics.checkNotNullParameter(r5, "msgTip");
            super.w(r2, r3, r5);
            if (com.yy.hiyo.proto.r.u(r3) == false) goto L6;
            final ProfileNewHeader r4 = this.g;
            com.yy.base.taskexecutor.u.W(new h2(r2, r4));
            return;
        }
    }

    public static final class d implements com.yy.appbase.service.j0 {
        final /* synthetic */ ProfileNewHeader a;

        d(ProfileNewHeader r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@Nullable List<Integer> r3) {
            if (r3 == null) goto L6;
            Integer r4 = (Integer) kotlin.collections.r.j0(r3);
            if (r4 == null) goto L6;
            ProfileNewHeader.K3(this.a, r4.intValue());
            r4.intValue();
            return;
        L6:
            com.yy.base.logger.m.l("ProfileNewHeader", "The head frame is null", new Object[0]);
        }
    }

    @SourceDebugExtension
    public static final class e implements com.yy.appbase.service.callback.t {
        final /* synthetic */ ProfileNewHeader a;
        final /* synthetic */ long b;

        e(ProfileNewHeader r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void c(ProfileNewHeader r0) {
            f(r0);
        }

        public static /* synthetic */ void d(List r0, ProfileNewHeader r1, long r2) {
            e(r0, r1, r2);
        }

        private static final void e(List r2, final ProfileNewHeader r3, long r4) {
            Intrinsics.checkNotNullParameter(r2, "$userInfo");
            Intrinsics.checkNotNullParameter(r3, "this$0");
            List r5 = com.yy.base.utils.json.a.i(((UserInfoKS) r2.get(0)).certification, String.class);
            if (r5 != null) goto L5;
        L8:
            boolean r1 = true;
        L9:
            if (r1 == true) goto L12;
            JSONObject r6 = com.yy.base.utils.json.a.f((String) r5.get(0));
            r6.optString("title");
            r6.optString(RemoteMessageConst.Notification.ICON);
            ProfileNewHeader.J3(r3, com.yy.base.utils.t1.a(r6.optString("jump_url"), "uid", String.valueOf(r4)));
            com.yy.base.taskexecutor.u.W(new j2(r3));
            return;
        L12:
            return;
        L5:
            if (r5.isEmpty() == true) goto L8;
            r1 = false;
            goto L9
        }

        private static final void f(ProfileNewHeader r2) {
            Intrinsics.checkNotNullParameter(r2, "this$0");
            if (r2.T3() == false) goto L5;
            return;
        L5:
            HagoOfficialLabel r0 = r2.getBinding().j;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.hagoOfficialIv");
            if (r0.getVisibility() != 8) goto L8;
            boolean r1 = true;
        L9:
            if (r1 == false) goto L12;
            YYImageView r3 = r2.getBinding().b;
            Intrinsics.checkNotNullExpressionValue(r3, "binding.certiIv");
            com.yy.weight.extensions.k.Y(r3);
            return;
        L12:
            return;
        L8:
            r1 = false;
            goto L9
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull final List<? extends UserInfoKS> r5) {
            Intrinsics.checkNotNullParameter(r5, "userInfo");
            if (r5.isEmpty() == false) goto L5;
            return;
        L5:
            if (CommonExtensionsKt.k(r5.get(0).certification) == false) goto L9;
            final ProfileNewHeader r0 = this.a;
            final long r1 = this.b;
            com.yy.base.taskexecutor.u.q(new i2(r5, r0, r1));
            return;
        }
    }

    public static final class f implements com.yy.appbase.service.callback.d {
        final /* synthetic */ ProfileNewHeader a;

        f(ProfileNewHeader r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.d
        public void a(boolean r3) {
            if (this.a.T3() == false) goto L5;
            return;
        L5:
            HagoOfficialLabel r0 = this.a.getBinding().j;
            if (r0 == null) goto L12;
            if (r3 == false) goto L10;
            int r1 = 0;
        L11:
            r0.setVisibility(r1);
            goto L12
        L10:
            r1 = 8;
        L12:
            if (r3 == false) goto L15;
            YYImageView r4 = this.a.getBinding().b;
            Intrinsics.checkNotNullExpressionValue(r4, "binding.certiIv");
            com.yy.weight.extensions.k.E(r4);
            return;
        }

        @Override // com.yy.appbase.service.callback.d
        public void onFailed() {
            if (this.a.T3() == false) goto L5;
            return;
        L5:
            HagoOfficialLabel r0 = this.a.getBinding().j;
            if (r0 == null) goto L10;
            r0.setVisibility(8);
            return;
        }
    }

    static {
        o = new a(null);
    }

    @JvmOverloads
    public ProfileNewHeader(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public ProfileNewHeader(@NotNull Context r3, @Nullable AttributeSet r4, int r5) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4, r5);
        this.g = new com.yy.base.event.kvo.helper.a(this);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r7 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r7, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.user.databinding.g r8 = com.yy.hiyo.user.databinding.g.b(r7, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(this, Lay…rsonalV2Binding::inflate)");
        this.l = r8;
        HeadFrameImageView r9 = r8.v;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.profileAvatar");
        this.m = r9;
        k2.b("profile_head_show");
        YYTextView r10 = r8.A;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.tvLocation");
        FontUtils.FontType r11 = FontUtils.FontType.HagoNumber;
        com.yy.weight.extensions.k.D(r10, r11);
        YYTextView r12 = r8.y;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvAge");
        com.yy.weight.extensions.k.D(r12, r11);
        r8.b.setOnClickListener(new a2(this));
        r8.o.setOnClickListener(new b2(this));
        this.i = (RecycleImageView) findViewById(R.id.default_head_icon);
        this.j = (CircleImageView) findViewById(R.id.defaultAvatarShade);
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r13 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r13, "from(context)");
        r8 = com.yy.hiyo.user.databinding.g.b(r13, this);
        goto L7
    }

    public /* synthetic */ ProfileNewHeader(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static /* synthetic */ void B3(ProfileNewHeader r0, View r1) {
        D3(r0, r1);
    }

    private static final void C3(ProfileNewHeader r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        ((com.yy.appbase.service.h0) ServiceManagerProxy.c().U(com.yy.appbase.service.h0.class)).sw(r1.d, "");
        k2.b("per_center_certify_click");
    }

    private static final void D3(ProfileNewHeader r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.N3();
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "location_unauthorized_tab_click"));
    }

    public static final /* synthetic */ void H3(ProfileNewHeader r0) {
        r0.getLocation();
    }

    public static final /* synthetic */ void J3(ProfileNewHeader r0, String r1) {
        r0.d = r1;
    }

    public static final /* synthetic */ void K3(ProfileNewHeader r0, int r1) {
        r0.d4(r1);
    }

    private final SpannableStringBuilder L3(CharSequence r4) {
        return ChainSpan.b.c(ChainSpan.h, null, 1, null).append(r4).q(R.drawable.icon_common_follow_more, com.yy.weight.span.d.a(CommonExtensionsKt.d(10).intValue(), CommonExtensionsKt.d(10).intValue()), com.yy.weight.span.c.f().d(CommonExtensionsKt.d(5).intValue())).l();
    }

    private final void M3() {
        if (this.h != null) goto L6;
        HeadFrameType r0 = ((com.yy.appbase.kvomodule.module.c) com.yy.appbase.kvomodule.e.i(com.yy.appbase.kvomodule.module.c.class)).p0();
        this.h = r0;
        this.g.d(r0);
        return;
    }

    private final void N3() {
        Context r0 = getContext();
        Intrinsics.f(r0, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (com.yy.appbase.permission.helper.e.v((FragmentActivity) r0) == false) goto L5;
        getLocation();
        return;
    L5:
        Context r1 = getContext();
        Intrinsics.f(r1, "null cannot be cast to non-null type android.app.Activity");
        com.yy.appbase.permission.helper.e.H((Activity) r1, new b(this), true);
    }

    private final CharSequence O3(String[] r11, String r12) {
        SpannableString r0 = new SpannableString(r12);
        int r1 = r11.length;
        int r2 = 0;
    L3:
        if (r2 >= r1) goto L8;
        String r9 = r11[r2];
        int r3 = kotlin.text.h.h0(r12, r9, 0, false, 6, null);
        if (r3 == (-1)) goto L7;
        r0.setSpan(new ForegroundColorSpan(com.yy.base.utils.x0.b(R.color.color_333333)), r3, r9.length() + r3, 18);
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        return r0;
    }

    private static final void P3(ProfileNewHeader r1, com.yy.location.e r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.e4(true, r2.a());
    }

    private static final void Q3(final ProfileNewHeader r3, final String r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        com.yy.base.logger.m.l("ProfileNewHeader", "getLocationStrFromLatAndLon: " + r4, new Object[0]);
        if (TextUtils.isEmpty(r4) == true) goto L6;
        com.yy.base.taskexecutor.u.W(new g2(r3, r4));
        return;
    }

    private static final void R3(ProfileNewHeader r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.e4(true, r2);
    }

    private static final void S3(IPInfo r1, ProfileNewHeader r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (TextUtils.isEmpty(r1.city) == true) goto L6;
        r2.e4(true, r1.city);
        return;
    }

    private final String V3(String r4, int r5) {
        if (r4.length() > r5) goto L5;
        return r4;
    L5:
        if (com.yy.base.utils.p1.F(r4, r5 - 1) == false) goto L7;
        r5 = r5 + 1;
    L7:
        String r6 = r4.substring(0, r5);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String…ing(startIndex, endIndex)");
        return r6;
    }

    private static final void a4(GetCommonFollowListRes r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "$res");
        com.yy.framework.core.v r4 = com.yy.framework.core.v.r();
        Message r0 = Message.obtain();
        r0.what = com.yy.hiyo.im.m.i;
        r0.obj = r2.users;
        r4.v(r0);
        k2.f("commen_friends_click");
    }

    private final void d4(int r6) {
        if (T3() == false) goto L5;
        return;
    L5:
        com.yy.base.logger.m.l("ProfileNewHeader", "updateHeadFrame with headFrameType : " + r6, new Object[0]);
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L10;
        com.yy.appbase.service.t r1 = (com.yy.appbase.service.t) r0.U(com.yy.appbase.service.t.class);
        if (r1 == null) goto L10;
        String r7 = r1.JD(r6);
    L11:
        if (r7 != null) goto L13;
    L16:
        boolean r2 = true;
    L17:
        if (r2 == false) goto L21;
        com.yy.base.logger.m.l("ProfileNewHeader", "updateHeadFrame: headFrameUrl = " + r7, new Object[0]);
        return;
    L21:
        if (kotlin.text.h.y(r7, ".svga", false, 2, null) == true) goto L23;
        com.yy.base.utils.x1.s(75);
    L23:
        HeadFrameImageView r3 = this.l.v;
        if (r3 == null) goto L27;
        r3.setHeadFrame(r7);
        return;
    L27:
        return;
    L13:
        if (r7.length() == 0) goto L16;
        r2 = false;
    L10:
        r7 = null;
        goto L11
    }

    private final void getLocation() {
        boolean r0 = false;
        final com.yy.location.e r1 = com.yy.location.d.f(false);
        if (r1 == null) goto L17;
        com.yy.base.logger.m.l("ProfileNewHeader", "getLocation: " + r1.f() + ' ' + r1.e() + ' ' + r1.a(), new Object[0]);
        if (TextUtils.isEmpty(r1.a()) == true) goto L7;
        com.yy.base.taskexecutor.u.W(new c2(this, r1));
        return;
    L7:
        getLocationFromIp();
        if (r1.e() != 0.0d) goto L10;
        boolean r2 = true;
    L11:
        if (r2 == false) goto L13;
        return;
    L13:
        if (r1.f() != 0.0d) goto L15;
        r0 = true;
    L15:
        if (r0 == true) goto L21;
        long r3 = com.yy.appbase.account.b.n();
        StringBuilder r4 = new StringBuilder();
        r4.append(r1.f());
        r4.append('_');
        r4.append(r1.e());
        com.yy.location.f.c(r3, r4.toString(), new d2(this));
        return;
    L21:
        return;
    L10:
        r2 = false;
        goto L11
    L17:
        getLocationFromIp();
        com.yy.base.logger.m.d("ProfileNewHeader", "getLocation locationInfo is null", new Object[0]);
    }

    private final void getLocationFromIp() {
        final IPInfo r1 = ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).m9();
        if (r1 == null) goto L5;
        com.yy.base.logger.m.l("ProfileNewHeader", "getLocationFromIp: " + r1.latwgs + ' ' + r1.lngwgs + ' ' + r1.city, new Object[0]);
        com.yy.base.taskexecutor.u.W(new e2(r1, this));
        return;
    L5:
        com.yy.base.logger.m.l("ProfileNewHeader", "getLocationFromIp: cache ipinfo is null", new Object[0]);
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).Lk(new c(this));
    }

    private static final void o4(ProfileNewHeader r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        com.yy.hiyo.user.base.service.a r4 = (com.yy.hiyo.user.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.user.base.service.a.class);
        if (r4 == null) goto L5;
        com.yy.framework.core.ui.dialog.frame.h r0 = new com.yy.framework.core.ui.dialog.frame.h(r2.getContext());
        r0.x(r4.rM(new com.yy.hiyo.user.base.basic.c(), r0, 2));
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_add_tab_click").p("profile_type", "1"));
    }

    public static /* synthetic */ void r3(ProfileNewHeader r0, String r1) {
        Q3(r0, r1);
    }

    public static /* synthetic */ void s3(ProfileNewHeader r0, long r1, View r3) {
        t4(r0, r1, r3);
    }

    private final void setHeadFrame(long r4) {
        com.yy.base.logger.m.l("ProfileNewHeader", "setHeadFrame for uid:" + r4, new Object[0]);
        com.yy.appbase.service.c0 r0 = ServiceManagerProxy.d();
        if (r0 == null) goto L8;
        com.yy.appbase.service.t r1 = (com.yy.appbase.service.t) r0.U(com.yy.appbase.service.t.class);
        if (r1 == null) goto L9;
        r1.at(r4, new d(this));
        return;
    L9:
        return;
    }

    public static /* synthetic */ void t3(ProfileNewHeader r0, com.yy.location.e r1) {
        P3(r0, r1);
    }

    private static final void t4(ProfileNewHeader r0, long r1, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.base.utils.q1.g(r0.getContext()).setPrimaryClip(ClipData.newPlainText("", String.valueOf(r1)));
        ToastUtils.l(r0.getContext(), R.string.channel_setting_copy_id);
    }

    public static /* synthetic */ void u3(GetCommonFollowListRes r0, View r1) {
        a4(r0, r1);
    }

    public static /* synthetic */ void v3(ProfileNewHeader r0, String r1) {
        R3(r0, r1);
    }

    public static /* synthetic */ void w3(ProfileNewHeader r0, View r1) {
        C3(r0, r1);
    }

    public static /* synthetic */ void y3(ProfileNewHeader r0, View r1) {
        o4(r0, r1);
    }

    public static /* synthetic */ void z3(IPInfo r0, ProfileNewHeader r1) {
        S3(r0, r1);
    }

    public final boolean T3() {
        return com.yy.appbase.util.u.j(this);
    }

    public final void W3(@NotNull UserInfoKS r9) {
        Intrinsics.checkNotNullParameter(r9, "userInfoKS");
        if (T3() == false) goto L5;
        return;
    L5:
        long r0 = r9.flatBit;
        if (r0 <= 0) goto L15;
        if ((r0 & 2) != 2) goto L15;
        if (com.yy.appbase.account.b.n() != r9.uid) goto L12;
        YYConstraintLayout r10 = this.l.m;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.layoutAge");
        com.yy.weight.extensions.k.Y(r10);
        return;
    L12:
        YYConstraintLayout r11 = this.l.m;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.layoutAge");
        com.yy.weight.extensions.k.E(r11);
        return;
    L15:
        if (com.yy.appbase.account.b.n() != r9.uid) goto L20;
        if ((r9.flatBit & 3) == 0) goto L20;
        this.l.m.setVisibility(8);
        return;
    L20:
        if (com.yy.appbase.extensions.f.l(r9, false, 1, null) == true) goto L22;
        YYConstraintLayout r1 = this.l.m;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.layoutAge");
        com.yy.weight.extensions.k.Y(r1);
        YYTextView r2 = this.l.y;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.tvAge");
        com.yy.weight.extensions.k.Y(r2);
        this.l.y.setText(String.valueOf(com.yy.base.utils.m.e(r9.birthday)));
        return;
    L22:
        if (com.yy.appbase.extensions.f.n(r9, false, 1, null) == false) goto L24;
        View r12 = this.l.m;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.layoutAge");
    L25:
        com.yy.weight.extensions.k.E(r12);
        return;
    L24:
        YYConstraintLayout r13 = this.l.m;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.layoutAge");
        com.yy.weight.extensions.k.Y(r13);
        r12 = this.l.y;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.tvAge");
        goto L25
    }

    public final void X3(long r8) {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.c().U(com.yy.appbase.service.g0.class)).TM(r8, 0, new e(this, r8));
    }

    public final void Y3(@NotNull final GetCommonFollowListRes r13) {
        Intrinsics.checkNotNullParameter(r13, "res");
        int r0 = r13.users.size();
        boolean r2 = false;
        if (r0 != 0) goto L5;
        YYLinearLayout r1 = this.l.d;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.commonFollowLayout");
        com.yy.weight.extensions.k.E(r1);
    L25:
        MultiAvatarView r3 = this.l.i;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.followAvatars");
        com.yy.weight.extensions.k.Y(r3);
        this.l.d.setOnClickListener(new f2(r13));
        YYLinearLayout r14 = this.l.d;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.commonFollowLayout");
        if (r14.getVisibility() != 0) goto L28;
        r2 = true;
    L28:
        if (r2 == false) goto L34;
        k2.f("commen_friends_show");
        return;
    L34:
        return;
    L5:
        if (r0 != 1) goto L7;
        YYLinearLayout r4 = this.l.d;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.commonFollowLayout");
        com.yy.weight.extensions.k.Y(r4);
        MultiAvatarView r5 = this.l.i;
        List<UserInfo> r8 = r13.users;
        Intrinsics.checkNotNullExpressionValue(r8, "res.users");
        List r9 = kotlin.collections.r.N0(r8, 1);
        ArrayList r10 = new ArrayList(kotlin.collections.r.w(r9, 10));
        Iterator r6 = r9.iterator();
    L21:
        if (r6.hasNext() == false) goto L23;
        r10.add(((UserInfo) r6.next()).avatar);
        goto L21
    L23:
        r5.setUrls(r10);
        List<UserInfo> r7 = r13.users;
        Intrinsics.checkNotNullExpressionValue(r7, "res.users");
        String r11 = ((UserInfo) kotlin.collections.r.h0(r7)).nick;
        Intrinsics.checkNotNullExpressionValue(r11, "res.users.first().nick");
        String r12 = V3(r11, 12);
        YYTextView r15 = this.l.z;
        String[] r16 = {r12};
        String r17 = com.yy.base.utils.x0.l(R.string.profile_follow_has_followed_1, new Object[]{r12});
        Intrinsics.checkNotNullExpressionValue(r17, "getString(R.string.profi…low_has_followed_1, nick)");
        r15.setText(L3(O3(r16, r17)));
        goto L25
    L7:
        if (r0 == 2) goto L13;
        YYLinearLayout r18 = this.l.d;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.commonFollowLayout");
        com.yy.weight.extensions.k.Y(r18);
        MultiAvatarView r19 = this.l.i;
        List<UserInfo> r110 = r13.users;
        Intrinsics.checkNotNullExpressionValue(r110, "res.users");
        List r111 = kotlin.collections.r.N0(r110, 2);
        ArrayList r112 = new ArrayList(kotlin.collections.r.w(r111, 10));
        Iterator r20 = r111.iterator();
    L10:
        if (r20.hasNext() == false) goto L12;
        r112.add(((UserInfo) r20.next()).avatar);
        goto L10
    L12:
        r19.setUrls(r112);
        List<UserInfo> r21 = r13.users;
        Intrinsics.checkNotNullExpressionValue(r21, "res.users");
        String r22 = ((UserInfo) kotlin.collections.r.h0(r21)).nick;
        Intrinsics.checkNotNullExpressionValue(r22, "res.users.first().nick");
        String r23 = V3(r22, 12);
        String r24 = r13.users.get(1).nick;
        Intrinsics.checkNotNullExpressionValue(r24, "res.users[1].nick");
        String r25 = V3(r24, 12);
        String r26 = com.yy.base.utils.x0.l(R.string.profile_follow_has_followed_3, new Object[]{r23, r25, String.valueOf(r13.users.size() - 2)});
        YYTextView r27 = this.l.z;
        Intrinsics.checkNotNullExpressionValue(r26, "origin");
        CharSequence r28 = O3(new String[]{r23, r25}, r26);
    L18:
        r27.setText(L3(r28));
        goto L25
    L13:
        YYLinearLayout r29 = this.l.d;
        Intrinsics.checkNotNullExpressionValue(r29, "binding.commonFollowLayout");
        com.yy.weight.extensions.k.Y(r29);
        MultiAvatarView r30 = this.l.i;
        List<UserInfo> r113 = r13.users;
        Intrinsics.checkNotNullExpressionValue(r113, "res.users");
        List r114 = kotlin.collections.r.N0(r113, 2);
        ArrayList r115 = new ArrayList(kotlin.collections.r.w(r114, 10));
        Iterator r31 = r114.iterator();
    L15:
        if (r31.hasNext() == false) goto L17;
        r115.add(((UserInfo) r31.next()).avatar);
        goto L15
    L17:
        r30.setUrls(r115);
        List<UserInfo> r32 = r13.users;
        Intrinsics.checkNotNullExpressionValue(r32, "res.users");
        String r33 = ((UserInfo) kotlin.collections.r.h0(r32)).nick;
        Intrinsics.checkNotNullExpressionValue(r33, "res.users.first().nick");
        String r34 = V3(r33, 12);
        List<UserInfo> r35 = r13.users;
        Intrinsics.checkNotNullExpressionValue(r35, "res.users");
        String r36 = ((UserInfo) kotlin.collections.r.t0(r35)).nick;
        Intrinsics.checkNotNullExpressionValue(r36, "res.users.last().nick");
        String r37 = V3(r36, 12);
        String r38 = com.yy.base.utils.x0.l(R.string.profile_follow_has_followed_2, new Object[]{r34, r37});
        r27 = this.l.z;
        Intrinsics.checkNotNullExpressionValue(r38, "origin");
        r28 = O3(new String[]{r34, r37}, r38);
        goto L18
    }

    public final void c4(long r3) {
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).Qt(r3, new f(this));
    }

    public final void e4(boolean r5, @Nullable String r6) {
        if (com.yy.appbase.util.u.j(this) == false) goto L19;
        return;
    L19:
        if (r5 == false) goto L14;
        this.l.o.setVisibility(8);     // Catch: Exception -> L16
        this.l.n.setVisibility(0);     // Catch: Exception -> L16
        if (TextUtils.isEmpty(this.n) == true) goto L10;
    L13:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "location_authorized_show").p("subject_object_status", "1"));     // Catch: Exception -> L16
        return;
    L10:
        if (TextUtils.isEmpty(r6) == false) goto L12;
        this.l.A.setText(com.yy.base.utils.x0.k(R.string.profile_no_location));     // Catch: Exception -> L16
        goto L13
    L12:
        this.l.A.setText(r6);     // Catch: Exception -> L16
        this.n = r6;     // Catch: Exception -> L16
        goto L13
    L14:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "location_unauthorized_tab_show"));     // Catch: Exception -> L16
        this.l.o.setVisibility(0);     // Catch: Exception -> L16
        this.l.n.setVisibility(8);     // Catch: Exception -> L16
        return;
    L16:
        e = move-exception;
        com.yy.base.logger.m.d("ProfileNewHeader", "updateMyLocation " + e, new Object[0]);
    }

    public final void f4(boolean r2) {
        YYLinearLayout r0 = this.l.p;
        if (r0 == null) goto L9;
        if (r2 == false) goto L6;
        int r3 = 0;
    L7:
        r0.setVisibility(r3);
        return;
    L6:
        r3 = 8;
        goto L7
    }

    @NotNull
    public final com.yy.hiyo.user.databinding.g getBinding() {
        return this.l;
    }

    @NotNull
    public final HeadFrameImageView getProfileAvatar() {
        return this.m;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void i4(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "name");
        this.l.B.setText(r2);
    }

    public final void j4(boolean r4, @Nullable String r5) {
        if (com.yy.appbase.util.u.j(this) == false) goto L19;
        return;
    L19:
        this.l.p.setVisibility(0);     // Catch: Exception -> L16
        int r2 = 8;
        this.l.o.setVisibility(8);     // Catch: Exception -> L16
        YYLinearLayout r1 = this.l.n;     // Catch: Exception -> L16
        if (r4 == false) goto L9;
        r2 = 0;
    L9:
        r1.setVisibility(r2);     // Catch: Exception -> L16
        if (TextUtils.isEmpty(r5) == true) goto L12;
        this.l.A.setText(r5);     // Catch: Exception -> L16
    L13:
        if (r4 == false) goto L21;
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "location_authorized_show").p("subject_object_status", "2"));     // Catch: Exception -> L16
        return;
    L21:
        return;
    L12:
        this.l.A.setText(com.yy.base.utils.x0.k(R.string.profile_no_location));     // Catch: Exception -> L16
    L16:
        e = move-exception;
        com.yy.base.logger.m.d("ProfileNewHeader", "updateOtherLocation " + e, new Object[0]);
    }

    public final void l4(@NotNull UserInfoKS r9, @NotNull View.OnClickListener r10) {
        Intrinsics.checkNotNullParameter(r9, "userInfoKS");
        Intrinsics.checkNotNullParameter(r10, "listener");
        this.k = Long.valueOf(r9.uid);
        this.l.B.setText(r9.nick);
        String r0 = r9.avatar;
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L30;
        com.yy.base.imageloader.g.R(this.l.v.getCircleImageView(), CommonExtensionsKt.C(r9.avatar, com.yy.base.utils.w0.d(90), 0, false, 6, null), R.drawable.icon_avatar_default_male);
        String r2 = r9.avatar;
        Intrinsics.checkNotNullExpressionValue(r2, "userInfoKS.avatar");
        if (kotlin.text.h.U(r2, "guest", false, 2, null) == true) goto L13;
    L22:
        RecycleImageView r11 = this.i;
        if (r11 == null) goto L26;
        r11.setVisibility(8);
    L26:
        CircleImageView r12 = this.j;
        if (r12 == null) goto L30;
        r12.setVisibility(8);
        goto L30
    L13:
        if (r9.uid != com.yy.appbase.account.b.n()) goto L22;
        RecycleImageView r13 = this.i;
        if (r13 == null) goto L18;
        r13.setVisibility(0);
    L18:
        CircleImageView r14 = this.j;
        if (r14 == null) goto L30;
        r14.setVisibility(0);
    L30:
        this.l.v.setOnClickListener(r10);
        Long r15 = this.k;
        if (r15 == null) goto L33;
        setHeadFrame(r15.longValue());
    L33:
        M3();
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    public final void n4(@NotNull UserInfoKS r9) {
        Intrinsics.checkNotNullParameter(r9, "userInfoKS");
        if (com.yy.appbase.util.u.j(this) == false) goto L5;
        return;
    L5:
        long r0 = r9.flatBit;
        if (r0 <= 0) goto L15;
        if ((r0 & 2) != 2) goto L15;
        if (com.yy.appbase.account.b.n() != r9.uid) goto L12;
        YYConstraintLayout r10 = this.l.m;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.layoutAge");
        com.yy.weight.extensions.k.Y(r10);
        this.l.m.setBackground(com.yy.base.utils.x0.e(R.drawable.profile_gender_undefined));
        this.l.l.setImageResource(R.drawable.icon_gender_undefined);
        this.l.y.setText(com.yy.base.utils.x0.k(R.string.text_gender_undefined));
        this.l.y.setTextColor(com.yy.base.utils.x0.b(R.color.color_999999));
        this.l.m.setOnClickListener(new z1(this));
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20042169").p("function_id", "profile_add_tab_show").p("profile_type", "1"));
        return;
    L12:
        YYConstraintLayout r11 = this.l.m;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.layoutAge");
        com.yy.weight.extensions.k.E(r11);
        return;
    L15:
        if (com.yy.appbase.account.b.n() != r9.uid) goto L20;
        if ((r9.flatBit & 3) == 0) goto L20;
        this.l.m.setVisibility(8);
        return;
    L20:
        if (com.yy.appbase.extensions.f.n(r9, false, 1, null) == true) goto L22;
        YYConstraintLayout r1 = this.l.m;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.layoutAge");
        com.yy.weight.extensions.k.Y(r1);
        YYImageView r2 = this.l.l;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.ivSex");
        com.yy.weight.extensions.k.Y(r2);
        if (r9.sex != ESexType.ESTFemale.getValue()) goto L29;
        this.l.m.setBackgroundResource(R.drawable.profile_personal_age_female);
        this.l.l.setImageResource(R.drawable.profile_personal_female);
        YYTextView r12 = this.l.y;
        String r3 = "#FF6892";
    L30:
        r12.setTextColor(com.yy.base.utils.i.e(r3));
        return;
    L29:
        this.l.m.setBackgroundResource(R.drawable.profile_personal_age_male);
        this.l.l.setImageResource(R.drawable.profile_personal_male);
        r12 = this.l.y;
        r3 = "#09A6FF";
        goto L30
    L22:
        if (com.yy.appbase.extensions.f.l(r9, false, 1, null) == false) goto L24;
        View r13 = this.l.m;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.layoutAge");
    L25:
        com.yy.weight.extensions.k.E(r13);
        return;
    L24:
        YYConstraintLayout r14 = this.l.m;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.layoutAge");
        com.yy.weight.extensions.k.Y(r14);
        r13 = this.l.l;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.ivSex");
        goto L25
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        AnimatorSet r0 = this.f;
        if (r0 == null) goto L5;
        r0.cancel();
    L5:
        this.n = null;
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public final void onHeadFrameTypeUpdate(@NotNull com.yy.base.event.kvo.b r6) {
        Intrinsics.checkNotNullParameter(r6, "event");
        long r0 = com.yy.appbase.account.b.n();
        Long r2 = this.k;
        if (r2 != null) goto L6;
        return;
    L6:
        if (r0 == r2.longValue()) goto L9;
        return;
    L9:
        if (this.l.v != null) goto L11;
        return;
    L11:
        com.yy.base.event.kvo.e r7 = r6.t();
        Intrinsics.f(r7, "null cannot be cast to non-null type com.yy.appbase.kvo.HeadFrameType");
        d4((int) ((HeadFrameType) r7).headFrameType);
    }

    public final void p4(final long r4) {
        YYTextView r0 = this.l.C;
        if (r0 == null) goto L6;
        r0.setText("ID:" + r4);
    L6:
        YYTextView r1 = this.l.C;
        if (r1 == null) goto L10;
        r1.setOnClickListener(new y1(this, r4));
        return;
    }
}
