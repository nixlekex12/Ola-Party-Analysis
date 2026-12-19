package com.yy.hiyo.channel.creator.page;

import android.content.Context;
import android.graphics.Rect;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowInsets;
import androidx.core.view.z3;
import androidx.fragment.app.FragmentActivity;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.unifyconfig.config.q9;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYEditText;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.p1;
import com.yy.base.utils.w1;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.create.CreatedChannelModuleData;
import com.yy.hiyo.channel.cbase.channelhiido.RoomTrack;
import com.yy.hiyo.channel.creator.bean.ChannelCoverData;
import com.yy.hiyo.channel.creator.widget.JoinChannelDialog;
import com.yy.hiyo.channel.creator.widget.SharePlatformView;
import com.yy.hiyo.channel.v2;
import com.yy.weight.bubble.BubbleLinearLayout;
import com.yy.weight.bubble.BubbleStyle;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.ECode;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public abstract class AbsCommonControlPage extends YYFrameLayout implements com.yy.hiyo.channel.creator.adapter.a, com.yy.framework.core.t {

    @Nullable
    private RecycleImageView A;

    @Nullable
    private YYTextView B;

    @Nullable
    private RecycleImageView C;

    @Nullable
    private SharePlatformView D;
    private int E;
    private int F;

    @NotNull
    private String G;
    private boolean H;

    @NotNull
    private com.yy.appbase.safelivedata.a<Boolean> I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private boolean f944J;

    @Nullable
    private Boolean K;
    private boolean L;
    private boolean M;

    @Nullable
    private com.yy.weight.bubble.g N;

    @NotNull
    private final FragmentActivity a;

    @NotNull
    private final com.yy.hiyo.channel.creator.p b;

    @NotNull
    private InputFilter c;

    @Nullable
    private YYEditText d;
    private final int f;
    private int g;
    private boolean h;

    @Nullable
    private z i;

    @NotNull
    private final kotlin.j j;

    @NotNull
    private final com.yy.hiyo.channel.base.service.x k;

    @NotNull
    private final com.yy.base.event.kvo.helper.a l;

    @NotNull
    private final com.yy.framework.core.ui.dialog.frame.h m;

    @NotNull
    private final com.yy.appbase.ui.dialog.m0 n;

    @NotNull
    private String o;

    @Nullable
    private String p;

    @NotNull
    private final com.yy.appbase.service.callback.m q;
    private boolean r;

    @NotNull
    private String s;
    private boolean t;
    private boolean u;
    private boolean v;
    private boolean w;
    private int x;

    @NotNull
    private b y;

    @Nullable
    private YYTextView z;

    public static final class a implements TextWatcher {
        final /* synthetic */ AbsCommonControlPage a;

        a(AbsCommonControlPage r1) {
            this.a = r1;
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(@Nullable Editable r2) {
            this.a.setMRoomNameIsModify(true);
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(@Nullable CharSequence r1, int r2, int r3, int r4) {
        }
    }

    public static final class b implements ViewTreeObserver.OnGlobalLayoutListener {
        final /* synthetic */ AbsCommonControlPage a;

        b(AbsCommonControlPage r1) {
            this.a = r1;
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            Rect r0 = new Rect();
            View r1 = this.a.getRootView();
            if (r1 == null) goto L5;
            r1.getWindowVisibleDisplayFrame(r0);
        L5:
            int r2 = r0.height();
            if (Build.VERSION.SDK_INT < 30) goto L10;
            WindowInsets r3 = this.a.getRootWindowInsets();
            if (r3 == null) goto L12;
            boolean r4 = k.a(r3, z3.a());
        L23:
            AbsCommonControlPage.Jc(this.a, r2);
            com.yy.base.logger.m.l("AbsCommonControlPage", "isKeyboardShow:" + r4 + " lastVisibleHeight:" + AbsCommonControlPage.Ac(this.a), new Object[0]);
            if (AbsCommonControlPage.Cc(this.a) != r4) goto L26;
            return;
        L26:
            AbsCommonControlPage.Ic(this.a, r4);
            z r5 = AbsCommonControlPage.Bc(this.a);
            if (r5 == null) goto L30;
            r5.a(AbsCommonControlPage.Cc(this.a));
            return;
        L30:
            return;
        L12:
            r4 = false;
            goto L23
        L10:
            int r6 = r2 - AbsCommonControlPage.Ac(this.a);
            if (AbsCommonControlPage.Ac(this.a) == 0) goto L12;
            if (Math.abs(r6) <= 150) goto L22;
            if (r6 >= 0) goto L17;
        L21:
            r4 = true;
            goto L23
        L17:
            if (AbsCommonControlPage.Ac(this.a) == 0) goto L21;
            if (r6 > 0) goto L12;
        L22:
            r4 = AbsCommonControlPage.Cc(this.a);
            goto L23
        }
    }

    public static final class c implements z {
        final /* synthetic */ AbsCommonControlPage a;

        c(AbsCommonControlPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.creator.page.z
        public void a(boolean r3) {
            if (r3 == true) goto L4;
            return;
        L4:
            com.yy.yylite.commonbase.hiido.a r4 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_room_name_click").p("gid", this.a.getMCurrentPid());
            Intrinsics.checkNotNullExpressionValue(r4, "buildHiidoEvent(EVENT_ID… .put(\"gid\", mCurrentPid)");
            com.yy.appbase.extensions.e.b(r4);
        }
    }

    public static final class d implements com.yy.hiyo.channel.creator.widget.e.a {
        final /* synthetic */ AbsCommonControlPage a;

        public static final class a implements com.yy.hiyo.channel.creator.lock.e.d {
            final /* synthetic */ AbsCommonControlPage a;
            final /* synthetic */ int b;

            a(AbsCommonControlPage r1, int r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.hiyo.channel.creator.lock.e.d
            public void a(@NotNull String r2, int r3) {
                Intrinsics.checkNotNullParameter(r2, "password");
                this.a.setMLockEnterMode(r3);
                this.a.setRoomPassword(r2);
                AbsCommonControlPage.Fc(this.a, this.b);
                AbsCommonControlPage.Kc(this.a);
            }

            @Override // com.yy.hiyo.channel.creator.lock.e.d
            public void onClose() {
            }
        }

        d(AbsCommonControlPage r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.creator.widget.e.a
        public void a(int r5) {
            this.a.setMEnterModeIsModify(true);
            if (this.a.getEnterMode() == r5) goto L5;
            boolean r0 = true;
        L6:
            if (r5 != 1) goto L8;
        L15:
            this.a.setRoomPassword("");
            AbsCommonControlPage.Fc(this.a, r5);
            AbsCommonControlPage.Kc(this.a);
        L16:
            AbsCommonControlPage.Ec(this.a, r0);
            return;
        L8:
            if (r5 != 2) goto L10;
            com.yy.hiyo.channel.creator.lock.e r2 = new com.yy.hiyo.channel.creator.lock.e(this.a.getContext());
            r2.C(2);
            r2.show();
            r2.D(new a(this.a, r5));
            goto L16
        L10:
            if (r5 == 3) goto L15;
            if (r5 == 4) goto L15;
        L5:
            r0 = false;
            goto L6
        }
    }

    public static final class e implements com.yy.appbase.service.oos.b {
        final /* synthetic */ AbsCommonControlPage a;

        e(AbsCommonControlPage r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            Context r5 = com.yy.base.g.b;
            if (r4 == null) goto L5;
            String r6 = r4.getLocalizedMessage();
        L6:
            ToastUtils.q(r5, r6, 1);
            AbsCommonControlPage.Tc(this.a, false, null, 2, null);
            return;
        L5:
            r6 = null;
            goto L6
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r3) {
            AbsCommonControlPage r0 = this.a;
            if (r3 == null) goto L5;
            String r4 = r3.mUrl;
        L6:
            r0.Sc(true, r4);
            return;
        L5:
            r4 = null;
            goto L6
        }
    }

    public AbsCommonControlPage(@NotNull FragmentActivity r2, @NotNull com.yy.hiyo.channel.creator.p r3) {
        Intrinsics.checkNotNullParameter(r2, "mContext");
        Intrinsics.checkNotNullParameter(r3, "uiCallback");
        super(r2);
        this.a = r2;
        this.b = r3;
        this.c = new f();
        this.f = 30;
        this.j = kotlin.k.b(AbsCommonControlPage$createService$2.INSTANCE);
        com.hgrouter.service.b r4 = ServiceManagerProxy.getService(com.yy.hiyo.channel.base.service.x.class);
        Intrinsics.checkNotNullExpressionValue(r4, "getService(ICreatedChannelService::class.java)");
        this.k = (com.yy.hiyo.channel.base.service.x) r4;
        this.l = new com.yy.base.event.kvo.helper.a(this);
        this.m = new com.yy.framework.core.ui.dialog.frame.h(r2);
        this.n = new com.yy.appbase.ui.dialog.m0();
        this.o = "";
        this.p = "";
        this.q = new g(this);
        this.s = "";
        this.t = true;
        this.x = 1;
        this.y = new b(this);
        this.F = 2;
        this.G = "";
        this.H = true;
        this.I = com.yy.appbase.safelivedata.a.m.a(true);
        this.M = true;
    }

    public static final /* synthetic */ int Ac(AbsCommonControlPage r0) {
        return r0.g;
    }

    public static final /* synthetic */ z Bc(AbsCommonControlPage r0) {
        return r0.i;
    }

    private static final void Bd(AbsCommonControlPage r2, Boolean r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r3 == null) goto L22;
        r2.L = r3.booleanValue();
        YYImageView r0 = r2.getSecretIv();
        if (r0 == null) goto L7;
        com.yy.weight.extensions.k.Y(r0);
    L7:
        YYImageView r1 = r2.getSecretIv();
        if (r1 == null) goto L15;
        if (r2.L == false) goto L12;
        int r4 = R.drawable.icon_enable_secure_screen;
    L13:
        r1.setImageResource(r4);
        goto L15
    L12:
        r4 = R.drawable.icon_disable_secure_screen;
    L15:
        if (r2.M == false) goto L18;
        r2.K = r3;
        r2.M = false;
        r2.ce();
    L18:
        if (r2.L == false) goto L20;
        String r5 = "0";
    L21:
        r2.ge(r5);
        return;
    L20:
        r5 = "2";
        goto L21
    L22:
        YYImageView r6 = r2.getSecretIv();
        if (r6 == null) goto L27;
        com.yy.weight.extensions.k.E(r6);
        return;
    }

    public static final /* synthetic */ boolean Cc(AbsCommonControlPage r0) {
        return r0.h;
    }

    private static final void Cd(AbsCommonControlPage r3, View r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.L = !r3.L;
        r3.b.bF().q(Boolean.valueOf(r3.L));
        r3.Vd();
        RoomTrack.INSTANCE.reportSecureScreenButton(r3.L);
        if (r3.L == false) goto L5;
        String r5 = "1";
    L6:
        r3.ge(r5);
        d1.u("key_has_secure_screen_clicked" + com.yy.appbase.account.b.n(), true);
        r3.b.Gy().n(Boolean.TRUE);
        return;
    L5:
        r5 = "3";
        goto L6
    }

    public static final /* synthetic */ void Ec(AbsCommonControlPage r0, boolean r1) {
        r0.Qd(r1);
    }

    public static final /* synthetic */ void Fc(AbsCommonControlPage r0, int r1) {
        r0.Xd(r1);
    }

    private static final void Fd(AbsCommonControlPage r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.Od();
    }

    public static final /* synthetic */ void Ic(AbsCommonControlPage r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void Jc(AbsCommonControlPage r0, int r1) {
        r0.g = r1;
    }

    public static final /* synthetic */ void Kc(AbsCommonControlPage r0) {
        r0.fe();
    }

    private final void Oc() {
        if (d1.g("key_has_secure_screen_clicked" + com.yy.appbase.account.b.n(), false) == true) goto L7;
        View r0 = getRedDotSecureView();
        if (r0 == null) goto L11;
        com.yy.weight.extensions.k.Y(r0);
        return;
    L11:
        return;
    L7:
        View r1 = getRedDotSecureView();
        if (r1 == null) goto L13;
        com.yy.weight.extensions.k.E(r1);
        return;
    }

    private final void Qd(boolean r4) {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_password_panel_click").p("password_type", String.valueOf(this.x)).p("gid", this.s);
        if (r4 == false) goto L5;
        String r5 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r6 = r0.p("password_change", r5);
        Intrinsics.checkNotNullExpressionValue(r6, "buildHiidoEvent(EVENT_ID…deIsModify) \"1\" else \"0\")");
        com.yy.appbase.extensions.e.b(r6);
        return;
    L5:
        r5 = "0";
        goto L6
    }

    private final void Sd() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_password_panel_show").p("password_type", String.valueOf(this.x)).p("gid", this.s);
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(EVENT_ID… .put(\"gid\", mCurrentPid)");
        com.yy.appbase.extensions.e.b(r0);
    }

    public static /* synthetic */ void Tc(AbsCommonControlPage r0, boolean r1, String r2, int r3, Object r4) {
        if (r4 != null) goto L9;
        if ((r3 & 2) == 0) goto L6;
        r2 = "";
    L6:
        r0.Sc(r1, r2);
        return;
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: coverUploadResult");
    }

    private final void Vd() {
        if (this.L == false) goto L5;
        Context r0 = getContext();
        int r1 = R.string.tips_disable_screenshot_in_room;
    L6:
        ToastUtils.l(r0, r1);
        return;
    L5:
        r0 = getContext();
        r1 = R.string.tips_enable_screenshot_in_room;
        goto L6
    }

    private final void Xd(int r5) {
        this.E = r5;
        d1.w("key_exit_enter_room_mode", r5);
        int r6 = this.E;
        int r0 = 4;
        if (r6 == 1) goto L10;
        if (r6 == 2) goto L9;
        if (r6 == 3) goto L8;
        if (r6 == 4) goto L11;
        r0 = 0;
    L11:
        this.x = r0;
        return;
    L8:
        r0 = 3;
        goto L11
    L9:
        r0 = 1;
        goto L11
    L10:
        r0 = 2;
        goto L11
    }

    private final void Zd() {
        Context r1 = getContext();
        Intrinsics.checkNotNullExpressionValue(r1, "context");
        com.yy.hiyo.channel.creator.widget.e r0 = new com.yy.hiyo.channel.creator.widget.e(r1, this.E);
        r0.show();
        Sd();
        r0.F(new d(this));
    }

    private final boolean be() {
        if (getCreateService().w8() == true) goto L6;
        return true;
    L6:
        if (this.b.L() < 10) goto L8;
        return true;
    L8:
        return false;
    }

    private static final void cd(Function1 r1, Object r2) {
        Intrinsics.checkNotNullParameter(r1, "$tmp0");
        r1.invoke(r2);
    }

    private final void ce() {
        if (getType() != 1) goto L8;
        if (getCreateService().w8() == false) goto L8;
        return;
    L8:
        if (getType() != 8) goto L11;
        return;
    L11:
        if (this.r == false) goto L23;
        Boolean r0 = this.K;
        Boolean r1 = Boolean.FALSE;
        if (Intrinsics.c(r0, r1) == true) goto L15;
        return;
    L15:
        if (Intrinsics.c(getCreateService().a().getFirstShowBubble(), Boolean.TRUE) == false) goto L25;
        getCreateService().a().setFirstShowBubble(r1);
        if (this.N != null) goto L20;
        View r2 = LayoutInflater.from(getContext()).inflate(R.layout.secure_screen_bubble_view, null);
        Intrinsics.f(r2, "null cannot be cast to non-null type com.yy.weight.bubble.BubbleLinearLayout");
        BubbleLinearLayout r3 = (BubbleLinearLayout) r2;
        r3.setElevation(40.0f);
        r3.setCornerRadius(com.yy.base.utils.w0.d(8.0f));
        r3.setArrowHeight(CommonExtensionsKt.d(Float.valueOf(1.0f)).floatValue());
        r3.setArrowWidth(CommonExtensionsKt.d(Float.valueOf(10.0f)).floatValue());
        this.N = new com.yy.weight.bubble.g(r3, r3);
    L20:
        if (this.N == null) goto L26;
        postDelayed(new com.yy.hiyo.channel.creator.page.e(this), 300);
        return;
    L26:
        return;
    L25:
        return;
    }

    private static final void de(AbsCommonControlPage r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        YYImageView r0 = r4.getSecretIv();
        if (r0 == null) goto L9;
        com.yy.weight.bubble.g r1 = r4.N;
        if (r1 == null) goto L7;
        r1.r(r0, BubbleStyle.ArrowDirection.Up, 0);
    L7:
        r4.setTag(R.id.channel_add_bubble_popup_window, r4.N);
        return;
    }

    private final void fe() {
        boolean r0 = getCreateService().hJ();
        int r1 = R.string.title_channel_room_private;
        int r3 = 2;
        if (r0 == false) goto L25;
        YYTextView r2 = this.B;
        if (r2 != null) goto L8;
    L16:
        boolean r4 = this.H;
        if (r4 == false) goto L19;
        r3 = 1;
    L19:
        this.E = r3;
        RecycleImageView r5 = this.C;
        if (r5 == null) goto L63;
        if (r4 == false) goto L23;
        int r6 = getPublicLockDrawable();
    L24:
        com.yy.base.imageloader.g.P(r5, r6);
        return;
    L23:
        r6 = getPrivateLockDrawable();
        goto L24
    L63:
        return;
    L8:
        if (this.H == false) goto L11;
        String r7 = com.yy.base.utils.x0.k(R.string.title_channel_type_public);
    L15:
        r2.setText(r7);
        goto L16
    L11:
        if (sd() == true) goto L14;
        r1 = R.string.title_channel_type_private;
    L14:
        r7 = com.yy.base.utils.x0.k(r1);
        goto L15
    L25:
        int r8 = this.E;
        if (r8 == 1) goto L54;
        if (r8 != 2) goto L29;
        YYTextView r9 = this.B;
        if (r9 == null) goto L51;
        r9.setText(com.yy.base.utils.x0.k(R.string.title_channel_room_private));
    L51:
        RecycleImageView r10 = this.C;
        if (r10 == null) goto L67;
        int r11 = getPrivateLockDrawable();
    L61:
        com.yy.base.imageloader.g.P(r10, r11);
        return;
    L67:
        return;
    L29:
        if (r8 != 3) goto L31;
        YYTextView r12 = this.B;
        if (r12 == null) goto L44;
        r12.setText(com.yy.base.utils.x0.k(R.string.title_channel_room_only_member));
    L44:
        r10 = this.C;
        if (r10 == null) goto L66;
        r11 = getOnlyMember();
        goto L61
    L66:
        return;
    L31:
        if (r8 != 4) goto L69;
        YYTextView r13 = this.B;
        if (r13 == null) goto L37;
        r13.setText(com.yy.base.utils.x0.k(R.string.title_channel_room_fans_follow));
    L37:
        r10 = this.C;
        if (r10 == null) goto L65;
        r11 = getFansFollowDrawable();
        goto L61
    L65:
        return;
    L69:
        return;
    L54:
        YYTextView r14 = this.B;
        if (r14 == null) goto L58;
        r14.setText(com.yy.base.utils.x0.k(R.string.title_channel_type_public));
    L58:
        r10 = this.C;
        if (r10 == null) goto L68;
        r11 = getPublicLockDrawable();
        goto L61
    }

    public static /* synthetic */ CharSequence gc(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        return wd(r0, r1, r2, r3, r4, r5);
    }

    private final com.yy.hiyo.channel.creator.service.c getCreateService() {
        return (com.yy.hiyo.channel.creator.service.c) this.j.getValue();
    }

    private final int getFansFollowDrawable() {
        return R.drawable.icon_lock_room_private;
    }

    private final int getOnlyMember() {
        return R.drawable.icon_lock_room_only_member;
    }

    private final int getPrivateLockDrawable() {
        return R.drawable.icon_lock_room_private;
    }

    private final int getPublicLockDrawable() {
        return R.drawable.icon_lock_room_public;
    }

    public static /* synthetic */ void hc(Function1 r0, Object r1) {
        cd(r0, r1);
    }

    private static final void id(AbsCommonControlPage r2, View r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.getCreateService().hJ() == false) goto L5;
        boolean r4 = !r2.H;
        r2.H = r4;
        r2.I.q(Boolean.valueOf(r4));
        r2.G = "";
        r2.fe();
        return;
    L5:
        com.yy.yylite.commonbase.hiido.a r5 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_password_click").p("password_type", String.valueOf(r2.x)).p("gid", r2.s);
        Intrinsics.checkNotNullExpressionValue(r5, "buildHiidoEvent(EVENT_ID… .put(\"gid\", mCurrentPid)");
        com.yy.appbase.extensions.e.b(r5);
        r2.Zd();
    }

    public static /* synthetic */ void jc(AbsCommonControlPage r0) {
        de(r0);
    }

    public static /* synthetic */ void lc(AbsCommonControlPage r0, View r1) {
        id(r0, r1);
    }

    public static /* synthetic */ void mc(AbsCommonControlPage r0, Boolean r1) {
        yd(r0, r1);
    }

    private final void od() {
        if (getChannelItem() != null) goto L6;
        return;
    L6:
        if (getCreateService().hC() == true) goto L8;
    L10:
        setSelectChannelVisible(false);
    L11:
        pd();
        return;
    L8:
        if (getCreateService().hJ() == true) goto L10;
        setSelectChannelVisible(true);
        RoomTrack.INSTANCE.channelModelShowReport();
        goto L11
    }

    public static /* synthetic */ void pc(AbsCommonControlPage r0, Boolean r1) {
        Bd(r0, r1);
    }

    private final void pd() {
        YYTextView r0 = this.z;
        if (r0 == null) goto L6;
        r0.setOnClickListener(new com.yy.hiyo.channel.creator.page.c(this));
    L6:
        if (TextUtils.isEmpty(this.k.Qh()) == true) goto L9;
        setChannelInfo(this.k.Qh());
        return;
    }

    public static /* synthetic */ void qc(AbsCommonControlPage r0, View r1) {
        Cd(r0, r1);
    }

    private static final void qd(AbsCommonControlPage r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        new JoinChannelDialog(r0.a).show();
        RoomTrack.INSTANCE.channelModelClickReport();
    }

    private final void setChannelInfo(String r5) {
        Iterator<MyJoinChannelItem> r0 = this.k.a().getCreatedChannels().iterator();
    L4:
        if (r0.hasNext() == false) goto L14;
        MyJoinChannelItem r1 = r0.next();
        if (Intrinsics.c(r1.cid, r5) == false) goto L4;
        YYTextView r2 = this.z;
        if (r2 == null) goto L11;
        r2.setText(r1.name);
    L11:
        RecycleImageView r3 = this.A;
        if (r3 == null) goto L4;
        com.yy.base.imageloader.g.C(r3, r1.channelAvatar, 30, 30);
        goto L4
    }

    private final void setSelectChannelVisible(boolean r1) {
    }

    public static /* synthetic */ void uc(AbsCommonControlPage r0, String r1) {
        vd(r0, r1);
    }

    private static final void vd(AbsCommonControlPage r1, String r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.p = r2;
        r1.Dd(r2);
        r1.u = true;
        r1.t = false;
        r1.Md();
    }

    public static /* synthetic */ void wc(AbsCommonControlPage r0) {
        Fd(r0);
    }

    private static final CharSequence wd(CharSequence r0, int r1, int r2, Spanned r3, int r4, int r5) {
        if (r0.toString().contentEquals("\n") == false) goto L5;
        return "";
    L5:
        return null;
    }

    public static /* synthetic */ void xc(AbsCommonControlPage r0, View r1) {
        qd(r0, r1);
    }

    private final void xd() {
        this.b.Gy().j(com.yy.hiyo.mvp.base.a.b(this), new com.yy.hiyo.channel.creator.page.b(this));
    }

    private static final void yd(AbsCommonControlPage r0, Boolean r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Oc();
    }

    private final void zd() {
        if (q9.b.c() == true) goto L5;
        return;
    L5:
        YYImageView r0 = getSecretIv();
        if (r0 == null) goto L8;
        com.yy.weight.extensions.k.Y(r0);
    L8:
        this.b.bF().j(com.yy.hiyo.mvp.base.a.b(this), new i(this));
        YYImageView r1 = getSecretIv();
        if (r1 == null) goto L12;
        r1.setOnClickListener(new j(this));
        return;
    }

    public void Dd(@Nullable String r1) {
    }

    @Override // com.yy.hiyo.channel.creator.adapter.a
    public void F6() {
        com.yy.hiyo.channel.creator.adapter.a.C1377a.g(this);
    }

    public void Gd() {
        String r0 = this.b.AG();
        Intrinsics.checkNotNullExpressionValue(r0, "uiCallback.lastRoomName");
        ee(r0);
    }

    @Override // com.yy.hiyo.channel.creator.adapter.a
    public void Jb() {
        com.yy.hiyo.channel.creator.adapter.a.C1377a.d(this);
        com.yy.framework.core.z.i().t(v2.i, this);
        Kd();
    }

    @Override // com.yy.hiyo.channel.creator.adapter.a
    public void K4() {
        this.r = false;
        this.l.a();
    }

    public final void Kd() {
        this.i = null;
        ViewTreeObserver r0 = getViewTreeObserver();
        if (r0 == null) goto L5;
        r0.removeOnGlobalLayoutListener(this.y);
    L5:
        com.yy.base.logger.m.l("AbsCommonControlPage", "removeKeyboardListener myViewTreeObserver:" + getViewTreeObserver(), new Object[0]);
    }

    public final void Ld() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_cover_click").p("gid", this.s).p("room_cover_empty", String.valueOf(this.t));
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(EVENT_ID…mCoverIsEmpty.toString())");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void Mc(@NotNull z r3) {
        Intrinsics.checkNotNullParameter(r3, "callback");
        this.i = r3;
        ViewTreeObserver r4 = getViewTreeObserver();
        if (r4 == null) goto L5;
        r4.addOnGlobalLayoutListener(this.y);
    L5:
        com.yy.base.logger.m.l("AbsCommonControlPage", "addKeyboardListener myViewTreeObserver:" + getViewTreeObserver(), new Object[0]);
    }

    public final void Md() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_cover_change").p("gid", this.s);
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(EVENT_ID… .put(\"gid\", mCurrentPid)");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final boolean Nc() {
        if (getInputEt().length() <= 0) goto L6;
        return true;
    L6:
        ToastUtils.q(this.a, com.yy.base.utils.x0.k(R.string.create_room_not_input_tip), 0);
        return false;
    }

    public final void Od() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_cover_show").p("gid", this.s).p("room_cover_empty", String.valueOf(this.t));
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(EVENT_ID…mCoverIsEmpty.toString())");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final void Pd() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_room_start_click").p("gid", this.s).p("room_cover_change", String.valueOf(this.u)).p("password_change", String.valueOf(this.w)).p("password_type", String.valueOf(this.x)).p("room_name_change", String.valueOf(this.v));
        if (c() == false) goto L5;
        String r1 = "1";
    L6:
        com.yy.yylite.commonbase.hiido.a r2 = r0.p("is_paidlive", r1);
        Intrinsics.checkNotNullExpressionValue(r2, "buildHiidoEvent(EVENT_ID…PaidLive()) \"1\" else \"0\")");
        com.yy.appbase.extensions.e.b(r2);
        return;
    L5:
        r1 = "0";
        goto L6
    }

    public void Sc(boolean r1, @Nullable String r2) {
    }

    @Override // com.yy.hiyo.channel.creator.adapter.a
    public void T5() {
        this.r = true;
        if (getCreateService().hC() == true) goto L5;
    L7:
        this.l.d(this.k.a());
        if (this.f944J == false) goto L10;
        return;
    L10:
        this.f944J = true;
        Uc();
        ce();
        return;
    L5:
        if (getCreateService().hJ() == true) goto L7;
        setChannelInfo(this.k.Qh());
        goto L7
    }

    public abstract void Uc();

    public final void Ud() {
        com.yy.yylite.commonbase.hiido.a r0 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_password_show").p("password_type", String.valueOf(this.x)).p("gid", this.s);
        Intrinsics.checkNotNullExpressionValue(r0, "buildHiidoEvent(EVENT_ID… .put(\"gid\", mCurrentPid)");
        com.yy.appbase.extensions.e.b(r0);
    }

    public final boolean Vc() {
        if (this.i == null) goto L5;
        return true;
    L5:
        return false;
    }

    public final void Wd() {
        ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.getService(com.yy.hiyo.camera.base.a.class)).OI("FTAddAvatarProfile", this.q, 2, 1.0f);
        Ld();
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_LIMIT_ROOM_COVER});
    }

    public final void Yc() {
        com.yy.base.utils.a0.b(getContext(), this.d);
    }

    public final void ad() {
        dd();
        hd();
        this.A = getGroupCover();
        this.z = getChannelItem();
        od();
        rd();
    }

    public final void bd() {
        androidx.lifecycle.t<ChannelCoverData> r0 = this.b.h2();
        com.yy.hiyo.mvp.base.x r1 = com.yy.hiyo.mvp.base.x.c.a(this);
        final Function1<ChannelCoverData, Unit> r2 = new AbsCommonControlPage$initCover$1(this);
        r0.j(r1, new com.yy.hiyo.channel.creator.page.a(r2));
    }

    public boolean c() {
        return false;
    }

    @Override // com.yy.hiyo.channel.creator.adapter.a
    public void clear() {
        com.yy.hiyo.channel.creator.adapter.a.C1377a.a(this);
    }

    public final void dd() {
        int r0 = 1;
        this.E = 1;
        if (be() == false) goto L11;
        int r1 = d1.l("key_exit_enter_room_mode", 1);
        if (r1 == 2) goto L8;
        if (r1 == 3) goto L8;
    L9:
        if (r1 != 4) goto L11;
        this.E = 1;
    L8:
        this.E = 3;
    L11:
        int r2 = this.E;
        if (r2 == 1) goto L19;
        if (r2 == 2) goto L20;
        if (r2 == 3) goto L18;
        if (r2 == 4) goto L17;
        r0 = 0;
        goto L20
    L17:
        r0 = 4;
        goto L20
    L18:
        r0 = 3;
    L20:
        this.x = r0;
        return;
    L19:
        r0 = 2;
        goto L20
    }

    public final void ed() {
        YYEditText r0 = getInputEt();
        this.d = r0;
        if (r0 == null) goto L6;
        r0.setFilters(new InputFilter[]{new InputFilter.LengthFilter(this.f), this.c});
    L6:
        YYEditText r1 = this.d;
        if (r1 == null) goto L10;
        r1.setMaxLines(2);
    L10:
        YYEditText r2 = this.d;
        if (r2 == null) goto L13;
        r2.addTextChangedListener(new a(this));
    L13:
        YYEditText r3 = this.d;
        if (r3 == null) goto L16;
        Editable r4 = r3.getText();
    L18:
        if (TextUtils.isEmpty(r4) == false) goto L21;
        Gd();
        return;
    L21:
        return;
    L16:
        r4 = null;
        goto L18
    }

    public final void ee(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.CONTENT);
        YYEditText r0 = this.d;
        if (r0 == null) goto L5;
        r0.setText(r2);
    L5:
        YYEditText r1 = this.d;
        if (r1 == null) goto L9;
        r1.setSelection(r2.length());
        return;
    }

    public final void gd() {
        ed();
    }

    public void ge(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
    }

    protected final int getCHANNEL_NAME_TOTAL_LENGTH() {
        return this.f;
    }

    @Nullable
    public abstract YYTextView getChannelItem();

    @NotNull
    public abstract /* synthetic */ String getCurrentInput();

    public final boolean getEnableSecureScreen() {
        return this.L;
    }

    protected final int getEnterMode() {
        return this.E;
    }

    @NotNull
    public final String getGroupCid() {
        String r0 = this.b.Mq();
        Intrinsics.checkNotNullExpressionValue(r0, "uiCallback.groupCid");
        return r0;
    }

    @Nullable
    public abstract RecycleImageView getGroupCover();

    @NotNull
    protected final String getHintText() {
        YYEditText r0 = this.d;
        if (r0 == null) goto L5;
        CharSequence r1 = r0.getHint();
    L7:
        return String.valueOf(r1);
    L5:
        r1 = null;
        goto L7
    }

    @Nullable
    public final Boolean getInitialEnableSecureScreen() {
        return this.K;
    }

    @NotNull
    public final String getInput() {
        YYEditText r0 = this.d;
        if (r0 == null) goto L5;
        Editable r1 = r0.getText();
    L7:
        return String.valueOf(r1);
    L5:
        r1 = null;
        goto L7
    }

    @NotNull
    protected final String getInputContent() {
        FragmentActivity r0 = this.a;
        YYEditText r1 = this.d;
        if (r1 == null) goto L5;
        Editable r2 = r1.getText();
    L6:
        String r3 = p1.c(r0, String.valueOf(r2));
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.Notification.CONTENT);
        return kotlin.text.h.f1(r3).toString();
    L5:
        r2 = null;
        goto L6
    }

    @NotNull
    public abstract YYEditText getInputEt();

    public final boolean getIsShowIng() {
        return this.r;
    }

    public final boolean getMCoverIsEmpty() {
        return this.t;
    }

    public final boolean getMCoverIsModify() {
        return this.u;
    }

    public final int getMCurrentEnterMode() {
        return this.x;
    }

    @NotNull
    public final String getMCurrentPid() {
        return this.s;
    }

    public final boolean getMEnterModeIsModify() {
        return this.w;
    }

    protected final int getMLockEnterMode() {
        return this.F;
    }

    public final boolean getMRoomNameIsModify() {
        return this.v;
    }

    @Nullable
    public final String getMSelectPicPath() {
        return this.p;
    }

    @NotNull
    public final String getMStaticCover() {
        return this.o;
    }

    @Nullable
    public abstract RecycleImageView getPermissionIv();

    @Nullable
    public abstract YYTextView getPermissionTextView();

    protected final boolean getPublicMode() {
        return this.H;
    }

    @NotNull
    protected final com.yy.appbase.safelivedata.a<Boolean> getPublicModeChange() {
        return this.I;
    }

    @Nullable
    public View getRedDotSecureView() {
        return null;
    }

    @NotNull
    protected final String getRoomPassword() {
        return this.G;
    }

    @Nullable
    public abstract /* synthetic */ com.yy.hiyo.channel.creator.bean.g getRoomType();

    @Nullable
    public YYImageView getSecretIv() {
        return null;
    }

    @Nullable
    public abstract SharePlatformView getShareView();

    @Override // com.yy.hiyo.channel.creator.adapter.a
    public abstract /* synthetic */ int getType();

    @Override // com.yy.hiyo.channel.creator.adapter.a
    @NotNull
    public abstract /* synthetic */ View getView();

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void hd() {
        this.B = getPermissionTextView();
        RecycleImageView r0 = getPermissionIv();
        this.C = r0;
        int r1 = 0;
        if (r0 != null) goto L6;
    L10:
        YYTextView r2 = this.B;
        if (r2 != null) goto L14;
    L18:
        YYTextView r3 = this.B;
        if (r3 == null) goto L22;
        r3.setOnClickListener(new com.yy.hiyo.channel.creator.page.d(this));
    L22:
        if (be() == false) goto L25;
        fe();
        return;
    L25:
        return;
    L14:
        if (be() == true) goto L17;
        r1 = 8;
    L17:
        r2.setVisibility(r1);
        goto L18
    L6:
        if (be() == false) goto L8;
        int r4 = 0;
    L9:
        r0.setVisibility(r4);
        goto L10
    L8:
        r4 = 8;
        goto L9
    }

    public final void he() {
        ((com.yy.appbase.service.y) ServiceManagerProxy.c().U(com.yy.appbase.service.y.class)).bf("channelCreator/" + (System.currentTimeMillis() / ((long) 1000)) + com.yy.appbase.account.b.n() + w1.L(this.p), this.p, new e(this));
    }

    @Override // com.yy.hiyo.channel.creator.adapter.a
    public void hideLoading() {
        com.yy.hiyo.channel.creator.adapter.a.C1377a.b(this);
        this.m.a();
    }

    public final void kd() {
        zd();
        xd();
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        if (r3 == null) goto L16;
        Object r4 = r3.b;
        if ((r4 instanceof Pair) == false) goto L17;
        Object r5 = ((Pair) r4).second;
        if ((r5 instanceof Long) == false) goto L8;
        Long r6 = (Long) r5;
    L9:
        if (r6 == null) goto L11;
        long r0 = r6.longValue();
    L13:
        if (((int) r0) != ECode.OK.getValue()) goto L18;
        com.yy.framework.core.z.i().t(v2.i, this);
        com.yy.yylite.commonbase.hiido.a r7 = com.yy.appbase.extensions.e.a("20028823").p("function_id", "create_room_succ").p("gid", this.s).p("room_cover_change", String.valueOf(this.u)).p("password_change", String.valueOf(this.w)).p("password_type", String.valueOf(this.x)).p("room_name_change", String.valueOf(this.v));
        Intrinsics.checkNotNullExpressionValue(r7, "buildHiidoEvent(EVENT_ID…mNameIsModify.toString())");
        com.yy.appbase.extensions.e.b(r7);
        return;
    L18:
        return;
    L11:
        r0 = 0;
        goto L13
    L8:
        r6 = null;
        goto L9
    L17:
        return;
    }

    @Override // com.yy.hiyo.channel.creator.adapter.a
    public void o5(@NotNull ArrayList<com.yy.hiyo.channel.creator.bean.g> r1) {
        com.yy.hiyo.channel.creator.adapter.a.C1377a.j(this, r1);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.yy.framework.core.z.i().t(v2.i, this);
        Kd();
    }

    @Override // android.view.View
    public boolean onTouchEvent(@Nullable MotionEvent r1) {
        if (r1 == null) goto L4;
        Integer r2 = Integer.valueOf(r1.getAction());
    L5:
        if (r2 != null) goto L8;
        return false;
    L8:
        if (r2.intValue() != 0) goto L12;
        Yc();
        return false;
    L12:
        return false;
    L4:
        r2 = null;
        goto L5
    }

    @Override // com.yy.hiyo.channel.creator.adapter.a
    public void p3(boolean r5) {
        com.yy.hiyo.channel.creator.adapter.a.C1377a.c(this, r5);
        if (r5 == false) goto L5;
        com.yy.yylite.commonbase.hiido.a r6 = com.yy.appbase.extensions.e.a("20028823");
        String r3 = "create_tab_click";
    L6:
        com.yy.yylite.commonbase.hiido.a r7 = r6.p("function_id", r3).p("gid", this.s);
        Intrinsics.checkNotNullExpressionValue(r7, "buildHiidoEvent(EVENT_ID… .put(\"gid\", mCurrentPid)");
        com.yy.appbase.extensions.e.b(r7);
        com.yy.base.taskexecutor.u.X(new h(this), 500);
        com.yy.framework.core.z.i().p(v2.i, this);
        if (Vc() == true) goto L10;
        Mc(new c(this));
        return;
    L10:
        return;
    L5:
        r6 = com.yy.appbase.extensions.e.a("20028823");
        r3 = "create_tab_slide";
        goto L6
    }

    public final void rd() {
        SharePlatformView r0 = getShareView();
        this.D = r0;
        if (r0 == null) goto L6;
        com.yy.weight.extensions.k.E(r0);
        return;
    }

    protected boolean sd() {
        return true;
    }

    public void setCover(@Nullable ChannelCoverData r1) {
    }

    public final void setEnableSecureScreen(boolean r1) {
        this.L = r1;
    }

    protected final void setEnterMode(int r1) {
        this.E = r1;
    }

    @Override // com.yy.hiyo.channel.creator.adapter.a
    public void setHasShowPartyToast(boolean r1) {
        com.yy.hiyo.channel.creator.adapter.a.C1377a.e(this, r1);
    }

    public final void setInitialEnableSecureScreen(@Nullable Boolean r1) {
        this.K = r1;
    }

    public final void setMCoverIsEmpty(boolean r1) {
        this.t = r1;
    }

    public final void setMCoverIsModify(boolean r1) {
        this.u = r1;
    }

    public final void setMCurrentEnterMode(int r1) {
        this.x = r1;
    }

    public final void setMCurrentPid(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.s = r2;
    }

    public final void setMEnterModeIsModify(boolean r1) {
        this.w = r1;
    }

    protected final void setMLockEnterMode(int r1) {
        this.F = r1;
    }

    public final void setMRoomNameIsModify(boolean r1) {
        this.v = r1;
    }

    public final void setMSelectPicPath(@Nullable String r1) {
        this.p = r1;
    }

    public final void setMStaticCover(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.o = r2;
    }

    public void setPluginMode(int r1) {
        com.yy.hiyo.channel.creator.adapter.a.C1377a.f(this, r1);
    }

    protected final void setPublicMode(boolean r1) {
        this.H = r1;
    }

    protected final void setPublicModeChange(@NotNull com.yy.appbase.safelivedata.a<Boolean> r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.I = r2;
    }

    protected final void setRoomPassword(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.G = r2;
    }

    public void showLoading() {
        com.yy.hiyo.channel.creator.adapter.a.C1377a.h(this);
        this.m.x(this.n);
    }

    @KvoMethodAnnotation(name = "kvo_select_channel", sourceClass = CreatedChannelModuleData.class)
    public final void updateSelectChannel(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEventIntent");
        if (r2.i() == false) goto L6;
        return;
    L6:
        if (getCreateService().hC() == true) goto L8;
        return;
    L8:
        if (getCreateService().hJ() == true) goto L12;
        setChannelInfo(this.k.Qh());
        return;
    }

    @Override // com.yy.hiyo.channel.creator.adapter.a
    public void va(@NotNull com.yy.hiyo.channel.creator.bean.f r1) {
        com.yy.hiyo.channel.creator.adapter.a.C1377a.i(this, r1);
    }
}
