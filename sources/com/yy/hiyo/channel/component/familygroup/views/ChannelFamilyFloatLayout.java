package com.yy.hiyo.channel.component.familygroup.views;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.inmobi.commons.core.configs.CrashConfig;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.t1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.a1;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.f0;
import com.yy.hiyo.channel.base.service.g0;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.familygroup.FamilyFloatingButtonState;
import com.yy.hiyo.channel.component.familygroup.FamilyNoticeType;
import com.yy.hiyo.channel.component.familyluckybag.widget.FamilyLuckyBagCountdownLayout;
import com.yy.hiyo.channel.component.familyluckybag.widget.FamilyLuckyBagFloatLayout;
import com.yy.hiyo.channel.databinding.x2;
import com.yy.hiyo.channel.publicscreen.BaseImMsg;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundConerImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.MemberWithStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ChannelFamilyFloatLayout extends YYRelativeLayout {

    @NotNull
    private static final a z = null;

    @NotNull
    private final x2 a;
    private final float b;

    @Nullable
    private com.yy.hiyo.channel.component.familygroup.b c;

    @Nullable
    private MyJoinChannelItem d;
    private long f;
    private int g;
    private int h;
    private int i;
    private boolean j;

    @Nullable
    private String k;

    @Nullable
    private String l;
    private s m;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.component.invite.base.b> n;

    @NotNull
    private FamilyFloatingButtonState o;

    @NotNull
    private FamilyNoticeType p;

    @Nullable
    private com.yy.hiyo.channel.base.service.j q;

    @Nullable
    private IPublicScreenModulePresenter<?, ?> r;

    @Nullable
    private View s;

    @NotNull
    private final Runnable t;

    @NotNull
    private final Runnable u;

    @NotNull
    private final List<BaseImMsg> v;

    @NotNull
    private final Runnable w;
    private long x;
    private boolean y;

    private static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[FamilyFloatingButtonState.values().length];
            r0[FamilyFloatingButtonState.None.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[FamilyFloatingButtonState.Normal.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[FamilyFloatingButtonState.AnnouncingKeyNotice.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[FamilyFloatingButtonState.GainingLuckyBag.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[FamilyFloatingButtonState.LuckyBagCountdown.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    @SourceDebugExtension
    public static final class c extends com.yy.appbase.callback.f {
        final /* synthetic */ ChannelFamilyFloatLayout a;
        final /* synthetic */ BaseImMsg b;

        c(ChannelFamilyFloatLayout r1, BaseImMsg r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r6) {
            Intrinsics.checkNotNullParameter(r6, "animation");
            com.yy.base.ani.g.b(ChannelFamilyFloatLayout.j0(this.a).k, View.TRANSLATION_X.getName(), new float[]{ChannelFamilyFloatLayout.r0(this.a), 0.0f}).start();
            IPublicScreenModulePresenter r7 = ChannelFamilyFloatLayout.q0(this.a);
            if (r7 == null) goto L8;
            Context r0 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r0, "context");
            View r8 = r7.mf(r0, ChannelFamilyFloatLayout.j0(this.a).n, this.b);
            if (r8 == null) goto L8;
            ChannelFamilyFloatLayout.j0(this.a).n.Bc(r8, true);
        L8:
            if ((!ChannelFamilyFloatLayout.m0(this.a).isEmpty()) == false) goto L16;
            List r9 = kotlin.collections.r.U0(ChannelFamilyFloatLayout.m0(this.a));
            ChannelFamilyFloatLayout r1 = this.a;
            Iterator r10 = r9.iterator();
        L11:
            if (r10.hasNext() == false) goto L13;
            ChannelFamilyFloatLayout.u0(r1, (BaseImMsg) r10.next(), false);
            goto L11
        L13:
            ChannelFamilyFloatLayout.m0(this.a).clear();
            return;
        }
    }

    public static final class d implements com.yy.appbase.callback.b<z> {
        final /* synthetic */ ChannelFamilyFloatLayout a;

        public static final class a implements d1.e {
            final /* synthetic */ ChannelFamilyFloatLayout a;

            a(ChannelFamilyFloatLayout r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.e
            public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
                ChannelFamilyFloatLayout.i0(this.a);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.e
            public void b(@Nullable String r1, @Nullable com.yy.hiyo.proto.r.d r2, @Nullable a1 r3) {
                if (r3 != null) goto L4;
            L9:
                ChannelFamilyFloatLayout.i0(this.a);
                return;
            L4:
                if (r3.b() == null) goto L9;
                if (r3.b().size() == 0) goto L9;
                this.a.Z1(r3);
            }
        }

        d(ChannelFamilyFloatLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(z r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            ChannelFamilyFloatLayout.i0(this.a);
        }

        public void a(@Nullable z r6, @NotNull Object... r7) {
            Intrinsics.checkNotNullParameter(r7, "ext");
            com.yy.hiyo.proto.r.d r8 = new com.yy.hiyo.proto.r.d();
            r8.a = 0;
            r8.b = 0;
            r8.c = 10;
            String r1 = null;
            if (r6 == null) goto L13;
            String r2 = r6.d();
            if (r2 == null) goto L13;
            com.yy.hiyo.channel.base.l r3 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r3 == null) goto L13;
            com.yy.hiyo.channel.base.service.j r4 = r3.tm(r6.d());
            if (r4 == null) goto L13;
            g0 r5 = r4.E3();
            if (r5 == null) goto L13;
            r5.gd(r2, null);
        L13:
            com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
            if (r0 == null) goto L23;
            if (r6 == null) goto L17;
            r1 = r6.d();
        L17:
            com.yy.hiyo.channel.base.service.j r9 = r0.tm(r1);
            if (r9 == null) goto L24;
            d1 r10 = r9.t3();
            if (r10 == null) goto L25;
            r10.l7(r8, new a(this.a));
            return;
        L25:
            return;
        L24:
            return;
        }
    }

    public static final class e extends RecyclerView.l {
        e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            if (r4.getChildAdapterPosition(r3) != 0) goto L5;
            return;
        L5:
            if (e0.i() == false) goto L7;
            r2.right = w0.d(-10.0f);
            return;
        L7:
            r2.left = w0.d(-10.0f);
        }
    }

    public static final class f implements x {
        final /* synthetic */ ChannelFamilyFloatLayout a;

        f(ChannelFamilyFloatLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.component.familygroup.views.x
        public void a(@Nullable View r3) {
            if (r3 == null) goto L4;
            Object r4 = r3.getTag();
        L6:
            if ((r4 instanceof com.yy.hiyo.channel.component.familygroup.views.a) == true) goto L9;
            com.yy.base.taskexecutor.u.Y(ChannelFamilyFloatLayout.p0(this.a));
            com.yy.base.taskexecutor.u.X(ChannelFamilyFloatLayout.p0(this.a), 2000);
            return;
        L9:
            return;
        L4:
            r4 = null;
            goto L6
        }
    }

    public static final class g implements Function0<Unit> {
        final /* synthetic */ ChannelFamilyFloatLayout a;

        g(ChannelFamilyFloatLayout r1) {
            this.a = r1;
        }

        public void a() {
            FamilyLuckyBagCountdownLayout r0 = ChannelFamilyFloatLayout.j0(this.a).q;
            Intrinsics.checkNotNullExpressionValue(r0, "binding.mLuckyBagCountdownLayoutHalf");
            com.yy.weight.extensions.k.E(r0);
            if (ChannelFamilyFloatLayout.k0(this.a) != FamilyFloatingButtonState.LuckyBagCountdown) goto L10;
            ChannelFamilyFloatLayout.t0(this.a, FamilyFloatingButtonState.None);
            YYRelativeLayout r1 = ChannelFamilyFloatLayout.j0(this.a).g;
            Intrinsics.checkNotNullExpressionValue(r1, "binding.mEntryView");
            com.yy.weight.extensions.k.Y(r1);
            c0 r2 = ServiceManagerProxy.d();
            if (r2 == null) goto L11;
            f0 r3 = (f0) r2.U(f0.class);
            if (r3 == null) goto L12;
            r3.ou();
            return;
        L12:
            return;
        L11:
            return;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            a();
            return Unit.a;
        }
    }

    public static final class h extends com.yy.appbase.callback.f {
        final /* synthetic */ ChannelFamilyFloatLayout a;

        h(ChannelFamilyFloatLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.f, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(@NotNull Animator r6) {
            Intrinsics.checkNotNullParameter(r6, "animation");
            Context r0 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(r0, "context");
            com.yy.hiyo.channel.component.familygroup.views.a r7 = new com.yy.hiyo.channel.component.familygroup.views.a(r0, ChannelFamilyFloatLayout.j0(this.a).n, ChannelFamilyFloatLayout.n0(this.a));
            MyFlipperView r1 = ChannelFamilyFloatLayout.j0(this.a).n;
            if (r1 == null) goto L5;
            r1.Bc(r7.b(), true);
        L5:
            int r4 = 0;
            com.yy.base.ani.g.b(ChannelFamilyFloatLayout.j0(this.a).k, View.TRANSLATION_X.getName(), new float[]{ChannelFamilyFloatLayout.r0(this.a), 0.0f}).start();
            RoundConerImageView r8 = ChannelFamilyFloatLayout.j0(this.a).t;
            if (r8 != null) goto L9;
            return;
        L9:
            if (ChannelFamilyFloatLayout.o0(this.a) == true) goto L12;
            r4 = 8;
        L12:
            r8.setVisibility(r4);
        }
    }

    @SourceDebugExtension
    public static final class i implements com.yy.appbase.service.callback.t {
        final /* synthetic */ ChannelFamilyFloatLayout a;
        final /* synthetic */ a1 b;

        i(ChannelFamilyFloatLayout r1, a1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            ChannelFamilyFloatLayout.i0(this.a);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r4) {
            Intrinsics.checkNotNullParameter(r4, "userInfo");
            ArrayList r0 = new ArrayList();
            Iterator<T> r5 = r4.iterator();
        L4:
            if (r5.hasNext() == false) goto L6;
            UserInfoKS r1 = (UserInfoKS) r5.next();
            com.yy.hiyo.channel.component.invite.base.b r2 = new com.yy.hiyo.channel.component.invite.base.b();
            r2.c = r1;
            r0.add(r2);
            goto L4
        L6:
            ChannelFamilyFloatLayout r6 = this.a;
            a1 r3 = this.b;
            if (r3 == null) goto L9;
            long r7 = r3.c();
        L10:
            r6.d2(r7, r0);
            return;
        L9:
            r7 = 0;
            goto L10
        }
    }

    public static final class j implements View.OnTouchListener {
        private float a;
        private float b;
        final /* synthetic */ ChannelFamilyFloatLayout c;

        j(ChannelFamilyFloatLayout r1) {
            this.c = r1;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(@NotNull View r4, @NotNull MotionEvent r5) {
            Intrinsics.checkNotNullParameter(r4, "v");
            Intrinsics.checkNotNullParameter(r5, "event");
            int r6 = this.c.getHeight();
            int r0 = r5.getAction();
            if (r0 != 0) goto L5;
            this.a = r5.getRawY();
        L21:
            return true;
        L5:
            if (r0 != 1) goto L7;
            float r7 = r5.getRawY() - this.a;
            this.b = r7;
            if (Math.abs(r7) >= 10.0f) goto L16;
            ChannelFamilyFloatLayout.j0(this.c).s.performClick();
            goto L21
        L16:
            if (this.b < (r6 / 3)) goto L19;
            ChannelFamilyFloatLayout.j0(this.c).s.performClick();
        L19:
            this.c.setTranslationY(0.0f);
            goto L21
        L7:
            if (r0 != 2) goto L21;
            float r8 = r5.getRawY() - this.a;
            this.b = r8;
            if (r8 <= 10.0f) goto L21;
            this.c.setTranslationY(r8);
            goto L21
        }
    }

    static {
        z = new a(null);
    }

    public ChannelFamilyFloatLayout(@Nullable Context r2) {
        this(r2, null);
    }

    public ChannelFamilyFloatLayout(@Nullable Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public ChannelFamilyFloatLayout(@Nullable Context r2, @Nullable AttributeSet r3, int r4) {
        super(r2, r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        x2 r7 = x2.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ilyEntryBinding::inflate)");
        this.a = r7;
        if (e0.f() == false) goto L10;
        float r8 = w0.d(150.0f);
    L11:
        this.b = r8;
        this.i = 1;
        this.n = new ArrayList();
        this.o = FamilyFloatingButtonState.None;
        this.p = FamilyNoticeType.None;
        this.t = new com.yy.hiyo.channel.component.familygroup.views.b(this);
        this.u = new com.yy.hiyo.channel.component.familygroup.views.g(this);
        this.v = new ArrayList();
        this.w = new com.yy.hiyo.channel.component.familygroup.views.h(this);
        return;
    L10:
        r8 = -w0.d(150.0f);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r9 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r7 = x2.b(r9, this);
        goto L7
    }

    private final void A0() {
        com.yy.base.ani.g.a(this.a.k, View.TRANSLATION_X, new float[]{this.b, 0.0f}).start();
    }

    private final void B0(BaseImMsg r6) {
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.a.k, View.TRANSLATION_X.getName(), new float[]{0.0f, this.b});
        r0.addListener(new c(this, r6));
        r0.start();
    }

    private static final void C1(ChannelFamilyFloatLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.familygroup.b r2 = r0.c;
        if (r2 == null) goto L6;
        r2.h0();
        return;
    }

    private final void F0(boolean r4, FamilyNoticeType r5) {
        this.i = 2;
        this.j = false;
        YYRelativeLayout r1 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mEntryView");
        com.yy.weight.extensions.k.E(r1);
        FamilyNoticeMsgView r2 = this.a.v;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.noticeMsgView");
        com.yy.weight.extensions.k.E(r2);
        FamilyLuckyBagFloatLayout r3 = this.a.r;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.mLuckyBagLayoutHalf");
        com.yy.weight.extensions.k.E(r3);
        FamilyLuckyBagCountdownLayout r6 = this.a.q;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mLuckyBagCountdownLayoutHalf");
        com.yy.weight.extensions.k.E(r6);
        this.a.q.v3();
        RoundConerImageView r7 = this.a.t;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mRedPoint");
        com.yy.weight.extensions.k.E(r7);
        YYConstraintLayout r8 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.mChatContainer");
        com.yy.weight.extensions.k.Y(r8);
        YYRelativeLayout r9 = this.a.s;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.mMiniLayout");
        com.yy.weight.extensions.k.Y(r9);
        this.v.clear();
        this.f = System.currentTimeMillis();
        H0();
        com.yy.base.taskexecutor.u.Y(this.w);
        w0();
        com.yy.hiyo.channel.component.familygroup.b r10 = this.c;
        if (r10 == null) goto L5;
        r10.g0(true, r5);
    L5:
        FamilyFloatingButtonState r11 = this.o;
        int r12 = b.a[r11.ordinal()];
        if (r12 == 1) goto L16;
        if (r12 == 2) goto L16;
        if (r12 == 3) goto L16;
        if (r12 != 5) goto L17;
        com.yy.hiyo.channel.component.familygroup.b r13 = this.c;
        if (r13 == null) goto L17;
        r13.X();
    L17:
        com.yy.hiyo.channel.component.familygroup.b r14 = this.c;
        if (r14 == null) goto L20;
        r14.b0("channl_my_family_entry_click");
    L20:
        com.yy.hiyo.channel.component.familygroup.b r15 = this.c;
        if (r15 == null) goto L23;
        r15.b0("channl_family_common_show");
    L23:
        com.yy.base.logger.m.l("ChannelFamilyFloatLayout", "click expend", new Object[0]);
        this.a.f.setOnClickListener(new com.yy.hiyo.channel.component.familygroup.views.f());
        I0();
        View r16 = this.s;
        if (r16 == null) goto L27;
        com.yy.weight.extensions.k.Y(r16);
        return;
    L27:
        return;
    L16:
        this.o = FamilyFloatingButtonState.None;
        goto L17
    }

    private static final void G0(View r0) {
    }

    private final void H0() {
        com.yy.hiyo.channel.component.familygroup.b r0 = this.c;
        if (r0 == null) goto L5;
        boolean r1 = r0.W();
    L6:
        ViewGroup.LayoutParams r2 = getLayoutParams();
        if ((r2 instanceof ConstraintLayout.LayoutParams) == false) goto L9;
        ConstraintLayout.LayoutParams r3 = (ConstraintLayout.LayoutParams) r2;
    L10:
        if (r3 != null) goto L12;
        return;
    L12:
        if (this.g == 0) goto L14;
        if (r1 == true) goto L14;
    L15:
        int r4 = getMeasuredHeight();
        if (this.h != 0) goto L19;
        if (r1 == true) goto L19;
        this.h = r4;
    L19:
        com.yy.hiyo.channel.component.familygroup.b r5 = this.c;
        boolean r6 = true;
        if (r5 != null) goto L22;
    L24:
        r6 = false;
    L25:
        if (r6 == false) goto L27;
        float r7 = 200.0f;
    L28:
        int r8 = w0.d(r7);
        if (r4 >= r8) goto L31;
        r3.k = 0;
        ((ViewGroup.MarginLayoutParams) r3).height = r8;
        r3.h = -1;
    L31:
        setLayoutParams(r3);
        return;
    L27:
        r7 = 335.0f;
        goto L28
    L22:
        if (r5.W() != true) goto L24;
    L14:
        this.g = r3.h;
        goto L15
    L9:
        r3 = null;
        goto L10
    L5:
        r1 = false;
        goto L6
    }

    private static final void H1(ChannelFamilyFloatLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.familygroup.b r2 = r0.c;
        if (r2 == null) goto L5;
        r2.d0();
    L5:
        r0.E0(false);
        com.yy.hiyo.channel.component.familyluckybag.a.a.e("1");
    }

    private final void J0() {
        ArrayList r0 = new ArrayList();
        com.yy.hiyo.channel.component.invite.base.b r1 = new com.yy.hiyo.channel.component.invite.base.b();
        com.yy.appbase.service.g0 r2 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r2 == null) goto L5;
        UserInfoKS r3 = r2.u3(com.yy.appbase.account.b.n());
    L6:
        r1.c = r3;
        r0.add(r1);
        d2(1, r0);
        return;
    L5:
        r3 = null;
        goto L6
    }

    private static final void K0(ChannelFamilyFloatLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        r2.o = FamilyFloatingButtonState.Normal;
        FamilyNoticeMsgView r0 = r2.a.v;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.noticeMsgView");
        com.yy.weight.extensions.k.E(r0);
        YYRelativeLayout r3 = r2.a.g;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.mEntryView");
        com.yy.weight.extensions.k.Y(r3);
    }

    private static final void M0(ChannelFamilyFloatLayout r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (TextUtils.isEmpty(r1.k) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(r1.l) == true) goto L9;
        String r3 = r1.k;
        Intrinsics.e(r3);
        String r0 = r1.l;
        Intrinsics.e(r0);
        r1.x0(r3, r0);
        return;
    }

    private final void O0(final String r3, final String r4, final String r5) {
        MyFlipperView r0 = this.a.n;
        if (r0 == null) goto L5;
        r0.setAOnAnimListener(new f(this));
    L5:
        View.OnClickListener r1 = new com.yy.hiyo.channel.component.familygroup.views.j(r4);
        this.a.o.setOnClickListener(r1);
        this.a.p.setOnClickListener(r1);
        this.a.l.setOnClickListener(r1);
        this.a.g.setOnClickListener(new k(this));
        this.a.s.setOnClickListener(new l(this, r3, r5));
        this.a.h.setOnClickListener(new m(this));
        this.a.i.setOnClickListener(new n(this));
        this.a.u.setOnClickListener(new o(this));
        this.a.r.setOnClickListener(new com.yy.hiyo.channel.component.familygroup.views.c(this));
        this.a.q.setOnClickListener(new com.yy.hiyo.channel.component.familygroup.views.d(this));
        this.a.q.setMCountdownCompleteCallback(new g(this));
        this.a.v.setOnClickListener(new com.yy.hiyo.channel.component.familygroup.views.e(this));
    }

    private static final void O1(ChannelFamilyFloatLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.E0(false);
        com.yy.hiyo.channel.component.familyluckybag.a.a.a("1");
    }

    private static final void P0(ChannelFamilyFloatLayout r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.F0(false, r1.p);
        com.yy.hiyo.channel.component.familygroup.b r3 = r1.c;
        if (r3 == null) goto L6;
        r3.Z(r1.p);
        return;
    }

    private static final void Q0(String r2, View r3) {
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "half_chat_personal_center_family_click"));
        String r4 = t1.a(UriProvider.O(), "familyId", r2);
        c0 r5 = ServiceManagerProxy.d();
        if (r5 == null) goto L8;
        i0 r6 = (i0) r5.U(i0.class);
        if (r6 == null) goto L9;
        r6.nO(r4);
        return;
    L9:
        return;
    }

    private static final void Q1(ChannelFamilyFloatLayout r2) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        if (r2.v.isEmpty() == false) goto L5;
    L9:
        r2.v.clear();
        return;
    L5:
        if (r2.i == 2) goto L9;
        r2.a.n.removeAllViews();
        r2.f2(r2.v.remove(0), false);
    }

    public static /* synthetic */ void S(ChannelFamilyFloatLayout r0, View r1) {
        O1(r0, r1);
    }

    private static final void S1(ChannelFamilyFloatLayout r6) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        if (r6.o.compareTo(FamilyFloatingButtonState.AnnouncingKeyNotice) < 0) goto L5;
        return;
    L5:
        FamilyLuckyBagCountdownLayout r0 = r6.a.q;
        if (r0 != null) goto L8;
    L13:
        boolean r1 = false;
    L14:
        if (r1 == false) goto L16;
        return;
    L16:
        r6.y = false;
        ObjectAnimator r2 = com.yy.base.ani.g.b(r6.a.k, View.TRANSLATION_X.getName(), new float[]{0.0f, r6.b});
        r2.addListener(new h(r6));
        r2.start();
        return;
    L8:
        if (r0.getVisibility() != 0) goto L10;
        boolean r3 = true;
    L11:
        if (r3 != true) goto L13;
        r1 = true;
        goto L14
    L10:
        r3 = false;
        goto L11
    }

    public static /* synthetic */ void T(ChannelFamilyFloatLayout r0, View r1) {
        P0(r0, r1);
    }

    public static /* synthetic */ void U(ChannelFamilyFloatLayout r0) {
        S1(r0);
    }

    private static final void U0(ChannelFamilyFloatLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.E0(true);
        com.yy.hiyo.channel.component.familygroup.b r2 = r0.c;
        if (r2 == null) goto L6;
        r2.e0();
        return;
    }

    public static /* synthetic */ void V(String r0, View r1) {
        Q0(r0, r1);
    }

    private static final void V0(ChannelFamilyFloatLayout r0, String r1, String r2, View r3) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$mSmallPluginSessionId");
        Intrinsics.checkNotNullParameter(r2, "$pluginId");
        r0.x0(r1, r2);
    }

    public static /* synthetic */ void W(ChannelFamilyFloatLayout r0, View r1) {
        t1(r0, r1);
    }

    public static /* synthetic */ void X(ChannelFamilyFloatLayout r0, View r1) {
        C1(r0, r1);
    }

    public static /* synthetic */ void Y(ChannelFamilyFloatLayout r0) {
        Q1(r0);
    }

    public static /* synthetic */ void Z(ChannelFamilyFloatLayout r0, View r1) {
        n1(r0, r1);
    }

    private final void a2() {
        ViewGroup.LayoutParams r0 = getLayoutParams();
        if ((r0 instanceof ConstraintLayout.LayoutParams) == false) goto L5;
        ConstraintLayout.LayoutParams r1 = (ConstraintLayout.LayoutParams) r0;
    L6:
        if (r1 == null) goto L18;
        r1.h = this.g;
        boolean r2 = false;
        r1.k = 0;
        if (this.h == 0) goto L16;
        com.yy.hiyo.channel.component.familygroup.b r3 = this.c;
        if (r3 != null) goto L12;
    L14:
        if (r2 == true) goto L16;
        ((ViewGroup.MarginLayoutParams) r1).height = this.h;
        goto L16
    L12:
        if (r3.W() != true) goto L14;
        r2 = true;
    L16:
        setLayoutParams(r1);
        return;
    L18:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void b0(ChannelFamilyFloatLayout r0, View r1) {
        H1(r0, r1);
    }

    public static /* synthetic */ void c0(View r0) {
        G0(r0);
    }

    private final void c2() {
        this.a.s.setOnTouchListener(new j(this));
    }

    public static /* synthetic */ void d0(ChannelFamilyFloatLayout r0, String r1, String r2, View r3) {
        V0(r0, r1, r2, r3);
    }

    private final void e2(long r8) {
        this.o = FamilyFloatingButtonState.Normal;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        View r9 = new p(r2, this.a.n, this.d, r8).b();
        if (r9 == null) goto L5;
        this.a.n.Bc(r9, true);
    L5:
        A0();
        com.yy.base.taskexecutor.u.Y(this.t);
        com.yy.base.taskexecutor.u.X(this.t, 2000);
    }

    public static /* synthetic */ void f0(ChannelFamilyFloatLayout r0, View r1) {
        U0(r0, r1);
    }

    private final void f2(BaseImMsg r11, boolean r12) {
        if (this.o.compareTo(FamilyFloatingButtonState.AnnouncingKeyNotice) < 0) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.component.familygroup.b r0 = this.c;
        if (r0 == null) goto L8;
        Boolean r1 = r0.Y();
    L9:
        com.yy.base.logger.m.l("ChannelFamilyFloatLayout", "updateMsgEntry openDoNotDisturb:" + r1, new Object[0]);
        if (Intrinsics.c(r1, Boolean.TRUE) == false) goto L13;
        RoundConerImageView r13 = this.a.t;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.mRedPoint");
        com.yy.weight.extensions.k.Y(r13);
        this.j = true;
        return;
    L13:
        long r3 = System.currentTimeMillis();
        if (this.y == false) goto L24;
        this.i = 3;
        RoundConerImageView r14 = this.a.t;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.mRedPoint");
        com.yy.weight.extensions.k.E(r14);
        IPublicScreenModulePresenter<?, ?> r15 = this.r;
        if (r15 == null) goto L18;
        Context r2 = getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "context");
        r15.mf(r2, this.a.n, r11);
    L18:
        IPublicScreenModulePresenter<?, ?> r16 = this.r;
        if (r16 == null) goto L30;
        Context r4 = getContext();
        Intrinsics.checkNotNullExpressionValue(r4, "context");
        View r17 = r16.mf(r4, this.a.n, r11);
        if (r17 == null) goto L31;
        this.a.n.Bc(r17, true);
        return;
    L31:
        return;
    L30:
        return;
    L24:
        if ((r3 - this.x) < CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL) goto L26;
        this.i = 3;
        RoundConerImageView r18 = this.a.t;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.mRedPoint");
        com.yy.weight.extensions.k.E(r18);
        this.x = r3;
        this.y = true;
        B0(r11);
        com.yy.base.taskexecutor.u.Y(this.t);
        return;
    L26:
        if (r12 == true) goto L28;
        return;
    L28:
        RoundConerImageView r19 = this.a.t;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.mRedPoint");
        com.yy.weight.extensions.k.Y(r19);
        this.v.add(r11);
        com.yy.base.taskexecutor.u.Y(this.w);
        com.yy.base.taskexecutor.u.X(this.w, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL - (r3 - this.x));
        return;
    L8:
        r1 = null;
        goto L9
    }

    public static /* synthetic */ void g0(ChannelFamilyFloatLayout r0) {
        K0(r0);
    }

    public static /* synthetic */ void h0(ChannelFamilyFloatLayout r0, View r1) {
        M0(r0, r1);
    }

    public static final /* synthetic */ void i0(ChannelFamilyFloatLayout r0) {
        r0.J0();
    }

    public static final /* synthetic */ x2 j0(ChannelFamilyFloatLayout r0) {
        return r0.a;
    }

    public static final /* synthetic */ FamilyFloatingButtonState k0(ChannelFamilyFloatLayout r0) {
        return r0.o;
    }

    public static final /* synthetic */ List m0(ChannelFamilyFloatLayout r0) {
        return r0.v;
    }

    public static final /* synthetic */ MyJoinChannelItem n0(ChannelFamilyFloatLayout r0) {
        return r0.d;
    }

    private static final void n1(ChannelFamilyFloatLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.familygroup.b r2 = r0.c;
        if (r2 == null) goto L6;
        r2.c0(false);
        return;
    }

    public static final /* synthetic */ boolean o0(ChannelFamilyFloatLayout r0) {
        return r0.j;
    }

    public static final /* synthetic */ Runnable p0(ChannelFamilyFloatLayout r0) {
        return r0.t;
    }

    public static final /* synthetic */ IPublicScreenModulePresenter q0(ChannelFamilyFloatLayout r0) {
        return r0.r;
    }

    public static final /* synthetic */ float r0(ChannelFamilyFloatLayout r0) {
        return r0.b;
    }

    public static final /* synthetic */ void t0(ChannelFamilyFloatLayout r0, FamilyFloatingButtonState r1) {
        r0.o = r1;
    }

    private static final void t1(ChannelFamilyFloatLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.familygroup.b r2 = r0.c;
        if (r2 == null) goto L6;
        r2.c0(true);
        return;
    }

    public static final /* synthetic */ void u0(ChannelFamilyFloatLayout r0, BaseImMsg r1, boolean r2) {
        r0.f2(r1, r2);
    }

    private final void v0() {
        if (this.i != 2) goto L5;
        this.o = FamilyFloatingButtonState.None;
    L9:
        FamilyLuckyBagFloatLayout r0 = this.a.r;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.mLuckyBagLayoutHalf");
        com.yy.weight.extensions.k.E(r0);
        FamilyLuckyBagCountdownLayout r1 = this.a.q;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mLuckyBagCountdownLayoutHalf");
        com.yy.weight.extensions.k.E(r1);
        return;
    L5:
        if (this.o != FamilyFloatingButtonState.AnnouncingKeyNotice) goto L7;
        YYRelativeLayout r2 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mEntryView");
        com.yy.weight.extensions.k.E(r2);
        FamilyNoticeMsgView r3 = this.a.v;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.noticeMsgView");
        com.yy.weight.extensions.k.Y(r3);
        goto L9
    L7:
        this.o = FamilyFloatingButtonState.Normal;
        YYRelativeLayout r4 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.mEntryView");
        com.yy.weight.extensions.k.Y(r4);
        FamilyNoticeMsgView r5 = this.a.v;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.noticeMsgView");
        com.yy.weight.extensions.k.E(r5);
        goto L9
    }

    private final void w0() {
        MyFlipperView r0 = this.a.n;
        if (r0 == null) goto L6;
        r0.removeAllViews();
        return;
    }

    private final void x0(String r10, String r11) {
        com.yy.base.logger.m.l("ChannelFamilyFloatLayout", "click mini", new Object[0]);
        if (this.i != 1) goto L5;
        return;
    L5:
        this.i = 1;
        this.j = false;
        int r1 = b.a[this.o.ordinal()];
        if (r1 == 1) goto L18;
        if (r1 == 2) goto L18;
        if (r1 != 3) goto L11;
        View r2 = this.a.v;
        String r4 = "binding.noticeMsgView";
    L19:
        Intrinsics.checkNotNullExpressionValue(r2, r4);
        com.yy.weight.extensions.k.Y(r2);
    L20:
        RoundConerImageView r3 = this.a.t;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.mRedPoint");
        com.yy.weight.extensions.k.E(r3);
        YYConstraintLayout r5 = this.a.f;
        Intrinsics.checkNotNullExpressionValue(r5, "binding.mChatContainer");
        com.yy.weight.extensions.k.E(r5);
        YYRelativeLayout r6 = this.a.s;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mMiniLayout");
        com.yy.weight.extensions.k.E(r6);
        com.yy.hiyo.channel.component.familygroup.b r7 = this.c;
        if (r7 == null) goto L23;
        com.yy.hiyo.channel.component.familygroup.b.a.a(r7, false, null, 2, null);
    L23:
        com.yy.hiyo.channel.component.familygroup.b r0 = this.c;
        if (r0 == null) goto L28;
        Map<String, String> r8 = r0.a0();
        if (r8 == null) goto L28;
        r8.put("small_room_time", String.valueOf(System.currentTimeMillis() - this.f));
        r8.put("session_id", r10);
        r8.put("channel_room_gameid", r11);
    L29:
        com.yy.hiyo.channel.component.familygroup.b r12 = this.c;
        if (r12 == null) goto L32;
        r12.f0("channl_family_common_retract_click", r8);
    L32:
        MyFlipperView r13 = this.a.n;
        Context r9 = getContext();
        Intrinsics.checkNotNullExpressionValue(r9, "context");
        r13.Bc(new com.yy.hiyo.channel.component.familygroup.views.a(r9, this.a.n, this.d).b(), true);
        A0();
        a2();
        this.a.f.setOnClickListener(null);
        View r14 = this.s;
        if (r14 == null) goto L36;
        com.yy.weight.extensions.k.E(r14);
        return;
    L36:
        return;
    L28:
        r8 = null;
        goto L29
    L11:
        if (r1 != 4) goto L13;
        r2 = this.a.r;
        r4 = "binding.mLuckyBagLayoutHalf";
        goto L19
    L13:
        if (r1 != 5) goto L20;
        FamilyLuckyBagCountdownLayout r15 = this.a.q;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.mLuckyBagCountdownLayoutHalf");
        com.yy.weight.extensions.k.Y(r15);
        this.a.q.y3();
        com.yy.hiyo.channel.component.familyluckybag.a.a.b("1");
    L18:
        r2 = this.a.g;
        r4 = "binding.mEntryView";
        goto L19
    }

    public final void E0(boolean r2) {
        F0(r2, FamilyNoticeType.None);
    }

    public final void I0() {
        if (this.q != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L13;
        com.yy.hiyo.channel.base.service.j r1 = this.q;
        Intrinsics.e(r1);
        com.yy.hiyo.channel.base.service.j r2 = r0.tm(r1.e());
        if (r2 == null) goto L14;
        g0 r3 = r2.E3();
        if (r3 == null) goto L15;
        r3.t6(com.yy.appbase.account.b.n(), new d(this));
        return;
    L15:
        return;
    L14:
        return;
    }

    public final void L0(@NotNull YYPlaceHolderView r3) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        View r0 = new View(getContext());
        this.s = r0;
        Intrinsics.e(r0);
        r3.c(r0);
        View r4 = this.s;
        Intrinsics.e(r4);
        r4.setOnClickListener(new com.yy.hiyo.channel.component.familygroup.views.i(this));
        View r5 = this.s;
        if (r5 == null) goto L6;
        com.yy.weight.extensions.k.E(r5);
        return;
    }

    public final void N0(@NotNull com.yy.hiyo.channel.base.service.j r3, @Nullable EnterParam r4, @Nullable MyJoinChannelItem r5, @NotNull String r6, long r7, @NotNull IPublicScreenModulePresenter<?, ?> r9) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r6, "pluginId");
        Intrinsics.checkNotNullParameter(r9, "presenter");
        this.q = r3;
        this.r = r9;
        this.a.m.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.a.m.addItemDecoration(new e());
        this.a.m.setItemAnimator(new com.yy.appbase.ui.animator.c());
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        s r10 = new s(r8, this.n);
        this.m = r10;
        this.a.m.setAdapter(r10);
        this.d = r5;
        if (r7 <= 0) goto L6;
        this.j = true;
    L6:
        if (this.i != 1) goto L9;
        if (r7 <= 0) goto L9;
        RoundConerImageView r11 = this.a.t;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.mRedPoint");
        com.yy.weight.extensions.k.Y(r11);
    L9:
        MyFlipperView r12 = this.a.n;
        r12.hc(r12.getContext(), R.anim.loop_view_flip_in);
        r12.getInAnimation().setDuration(300);
        r12.jc(r12.getContext(), R.anim.loop_view_flip_out);
        r12.getOutAnimation().setDuration(300);
        r12.setFlipInterval(1000);
        RoundConerImageView r13 = this.a.o;
        String r14 = null;
        if (r5 == null) goto L12;
        String r15 = r5.channelAvatar;
    L13:
        com.yy.base.imageloader.g.R(r13, r15, R.drawable.channel_create_header);
        YYTextView r16 = this.a.p;
        if (r5 == null) goto L16;
        String r17 = r5.name;
    L17:
        r16.setText(r17);
        String r18 = EnterParam.createJoinSession();
        this.k = r18;
        this.l = r6;
        Intrinsics.e(r18);
        if (r5 == null) goto L20;
        r14 = r5.cid;
    L20:
        O0(r18, r14, r6);
        e2(r7);
        c2();
        return;
    L16:
        r17 = null;
        goto L17
    L12:
        r15 = null;
        goto L13
    }

    public final boolean P1() {
        if (this.i != 2) goto L5;
        return true;
    L5:
        return false;
    }

    public final void U1() {
        this.o = FamilyFloatingButtonState.None;
        com.yy.base.taskexecutor.u.Y(this.w);
        com.yy.base.taskexecutor.u.Y(this.t);
        this.a.n.removeAllViews();
        this.a.n.Cc();
        this.v.clear();
        this.r = null;
        this.c = null;
    }

    public final void Z1(@Nullable a1 r5) {
        ArrayList r0 = new ArrayList();
        if (r5 == null) goto L5;
        List<MemberWithStatus> r1 = r5.b();
    L6:
        if (r1 == null) goto L11;
        List<MemberWithStatus> r2 = r5.b();
        Intrinsics.checkNotNullExpressionValue(r2, "data.online");
        Iterator<T> r3 = r2.iterator();
    L9:
        if (r3.hasNext() == false) goto L11;
        Long r4 = ((MemberWithStatus) r3.next()).member.uid;
        Intrinsics.checkNotNullExpressionValue(r4, "it.member.uid");
        r0.add(r4);
    L11:
        com.yy.appbase.service.g0 r6 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r6 == null) goto L16;
        r6.O6(r0, new i(this, r5));
        return;
    L16:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void d2(long r10, @NotNull List<? extends com.yy.hiyo.channel.component.invite.base.b> r12) {
        Intrinsics.checkNotNullParameter(r12, "onlineList");
        if (ViewExtensionsKt.g(this) == false) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "half_screen_member_show"));
        s r0 = this.m;
        s r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("mAdapter");
        r0 = null;
    L8:
        r0.t(r10);
        if (com.yy.base.utils.g.e() == false) goto L12;
        com.yy.base.logger.m.l("zwb", "setOnline:%s, list:%s", new Object[]{r12, this.n});
    L12:
        if (r12.size() > 3) goto L47;
        if (this.n.size() != 0) goto L18;
        this.n.addAll(r12);
        s r11 = this.m;
        if (r11 == null) goto L50;
    L51:
        r1 = r11;
    L52:
        r1.notifyItemRangeInserted(0, this.n.size());
    L78:
        YYTextView r13 = this.a.j;
        if (r13 == null) goto L95;
        r13.setText(String.valueOf(this.n.size()));
        return;
    L95:
        return;
    L50:
        Intrinsics.x("mAdapter");
        goto L52
    L18:
        ArrayList r14 = com.yy.hiyo.channel.utils.c.a(this.n, r12);
        if (com.yy.base.utils.g.e() == false) goto L21;
        com.yy.base.logger.m.l("zwb", "collectionList:%s", new Object[]{r14});
    L21:
        Iterator r15 = r14.iterator();
    L23:
        if (r15.hasNext() == false) goto L78;
        Object r16 = r15.next();
        int r7 = kotlin.collections.r.m0(this.n, r16);
        if (r7 != (-1)) goto L26;
        if (this.n.size() != 3) goto L42;
        ArrayList<com.yy.hiyo.channel.component.invite.base.b> r8 = this.n;
        r8.remove(r8.size() - 1);
        s r9 = this.m;
        if (r9 != null) goto L38;
        Intrinsics.x("mAdapter");
        r9 = null;
    L38:
        r9.notifyItemRemoved(this.n.size() - 1);
        s r17 = this.m;
        if (r17 != null) goto L41;
        Intrinsics.x("mAdapter");
        r17 = null;
    L41:
        r17.notifyItemRangeChanged(this.n.size() - 1, 1);
        com.yy.base.logger.m.l("zwb", "mList remove:%s", new Object[]{this.n});
    L42:
        ArrayList<com.yy.hiyo.channel.component.invite.base.b> r18 = this.n;
        Intrinsics.f(r16, "null cannot be cast to non-null type com.yy.hiyo.channel.component.invite.base.OnlineBean");
        r18.add(0, (com.yy.hiyo.channel.component.invite.base.b) r16);
        com.yy.base.logger.m.l("zwb", "mList add:%s", new Object[]{this.n});
        s r19 = this.m;
        if (r19 != null) goto L45;
        Intrinsics.x("mAdapter");
        r19 = null;
    L45:
        r19.notifyItemInserted(0);
        goto L23
    L26:
        this.n.remove(r7);
        s r110 = this.m;
        if (r110 != null) goto L29;
        Intrinsics.x("mAdapter");
        r110 = null;
    L29:
        r110.notifyItemRemoved(r7);
        s r111 = this.m;
        if (r111 != null) goto L32;
        Intrinsics.x("mAdapter");
        r111 = null;
    L32:
        r111.notifyItemRangeChanged(r7, this.n.size() - r7);
        com.yy.base.logger.m.l("zwb", "mList real remove:%s", new Object[]{this.n});
        goto L23
    L47:
        if (this.n.size() != 0) goto L53;
        this.n.addAll(r12.subList(0, 3));
        r11 = this.m;
        if (r11 != null) goto L51;
    L53:
        Iterator r112 = com.yy.hiyo.channel.utils.c.a(this.n, r12).iterator();
    L55:
        if (r112.hasNext() == false) goto L78;
        Object r113 = r112.next();
        int r114 = kotlin.collections.r.m0(this.n, r113);
        if (r114 != (-1)) goto L58;
        if (this.n.size() != 3) goto L74;
        ArrayList<com.yy.hiyo.channel.component.invite.base.b> r115 = this.n;
        r115.remove(r115.size() - 1);
        s r116 = this.m;
        if (r116 != null) goto L70;
        Intrinsics.x("mAdapter");
        r116 = null;
    L70:
        r116.notifyItemRemoved(this.n.size() - 1);
        s r117 = this.m;
        if (r117 != null) goto L73;
        Intrinsics.x("mAdapter");
        r117 = null;
    L73:
        r117.notifyItemRangeChanged(this.n.size() - 1, 1);
    L74:
        ArrayList<com.yy.hiyo.channel.component.invite.base.b> r118 = this.n;
        Intrinsics.f(r113, "null cannot be cast to non-null type com.yy.hiyo.channel.component.invite.base.OnlineBean");
        r118.add(0, (com.yy.hiyo.channel.component.invite.base.b) r113);
        s r119 = this.m;
        if (r119 != null) goto L77;
        Intrinsics.x("mAdapter");
        r119 = null;
    L77:
        r119.notifyItemInserted(0);
        goto L55
    L58:
        this.n.remove(r114);
        s r120 = this.m;
        if (r120 != null) goto L61;
        Intrinsics.x("mAdapter");
        r120 = null;
    L61:
        r120.notifyItemRemoved(r114);
        s r121 = this.m;
        if (r121 != null) goto L64;
        Intrinsics.x("mAdapter");
        r121 = null;
    L64:
        r121.notifyItemRangeChanged(r114, this.n.size() - r114);
        goto L55
    }

    public final void g2(@NotNull BaseImMsg r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        com.yy.base.logger.m.l("ChannelFamilyFloatLayout", "state:" + this.i, new Object[0]);
        int r0 = this.i;
        if (r0 != 2) goto L7;
        this.j = false;
        return;
    L7:
        if (r0 != 1) goto L9;
    L10:
        this.j = true;
        f2(r5, true);
        return;
    L9:
        if (r0 == 3) goto L10;
    }

    @Nullable
    public final com.yy.hiyo.channel.component.familygroup.b getMFamilyGroupCallback() {
        return this.c;
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setCurrentLuckyBagActivity(@Nullable com.yy.hiyo.channel.base.bean.family.b r5) {
        if (r5 != null) goto L4;
    L17:
        v0();
        return;
    L4:
        if (r5.e() == true) goto L17;
        int r0 = r5.c();
        if (r0 <= 0) goto L12;
        FamilyLuckyBagFloatLayout r6 = this.a.r;
        Intrinsics.checkNotNullExpressionValue(r6, "binding.mLuckyBagLayoutHalf");
        com.yy.weight.extensions.k.E(r6);
        this.o = FamilyFloatingButtonState.LuckyBagCountdown;
        if (this.i == 2) goto L11;
        FamilyLuckyBagCountdownLayout r7 = this.a.q;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.mLuckyBagCountdownLayoutHalf");
        com.yy.weight.extensions.k.Y(r7);
        com.yy.hiyo.channel.component.familyluckybag.a.a.b("1");
    L11:
        this.a.q.z3(r0);
    L16:
        YYRelativeLayout r8 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r8, "binding.mEntryView");
        com.yy.weight.extensions.k.E(r8);
        FamilyNoticeMsgView r9 = this.a.v;
        Intrinsics.checkNotNullExpressionValue(r9, "binding.noticeMsgView");
        com.yy.weight.extensions.k.E(r9);
        com.yy.base.taskexecutor.u.Y(this.t);
        com.yy.base.taskexecutor.u.Y(this.u);
        return;
    L12:
        FamilyLuckyBagCountdownLayout r1 = this.a.q;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.mLuckyBagCountdownLayoutHalf");
        com.yy.weight.extensions.k.E(r1);
        this.a.q.B3();
        this.o = FamilyFloatingButtonState.GainingLuckyBag;
        if (this.i == 2) goto L15;
        FamilyLuckyBagFloatLayout r2 = this.a.r;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mLuckyBagLayoutHalf");
        com.yy.weight.extensions.k.Y(r2);
    L15:
        FamilyLuckyBagFloatLayout r3 = this.a.r;
        StringBuilder r4 = new StringBuilder();
        r4.append(r5.f());
        r4.append('/');
        r4.append(r5.a());
        r3.setCurrentLuckyBagNum(r4.toString());
        goto L16
    }

    public final void setMFamilyGroupCallback(@Nullable com.yy.hiyo.channel.component.familygroup.b r1) {
        this.c = r1;
    }

    public final void setNoticeMsg(@NotNull FamilyNoticeType r4) {
        Intrinsics.checkNotNullParameter(r4, "noticeType");
        this.p = r4;
        if (this.i == 2) goto L11;
        FamilyFloatingButtonState r0 = this.o;
        FamilyFloatingButtonState r1 = FamilyFloatingButtonState.AnnouncingKeyNotice;
        if (r0.compareTo(r1) >= 0) goto L8;
        this.o = r1;
        YYRelativeLayout r2 = this.a.g;
        Intrinsics.checkNotNullExpressionValue(r2, "binding.mEntryView");
        com.yy.weight.extensions.k.E(r2);
        FamilyNoticeMsgView r3 = this.a.v;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.noticeMsgView");
        com.yy.weight.extensions.k.Y(r3);
        com.yy.base.taskexecutor.u.Y(this.t);
        com.yy.base.taskexecutor.u.X(this.u, 60000);
    L8:
        if (r4 != FamilyNoticeType.FamilyParty) goto L10;
        this.a.v.s3();
        return;
    L10:
        this.a.v.r3();
        return;
    L11:
        this.o = FamilyFloatingButtonState.None;
    }

    public final void z0(boolean r2) {
        if (TextUtils.isEmpty(this.k) == false) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.l) == true) goto L9;
        String r3 = this.k;
        Intrinsics.e(r3);
        String r0 = this.l;
        Intrinsics.e(r0);
        x0(r3, r0);
        return;
    }
}
