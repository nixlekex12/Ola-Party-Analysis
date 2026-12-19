package com.yy.hiyo.channel.component.familygroup.panel;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.envsetting.uriprovider.UriProvider;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.i0;
import com.yy.appbase.ui.panel.IPanelView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.e0;
import com.yy.base.utils.t1;
import com.yy.base.utils.w0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.MyJoinChannelItem;
import com.yy.hiyo.channel.base.bean.a1;
import com.yy.hiyo.channel.base.bean.z;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.channel.base.service.g0;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.component.familygroup.FamilyFloatingButtonState;
import com.yy.hiyo.channel.component.familygroup.FamilyNoticeType;
import com.yy.hiyo.channel.databinding.p3;
import com.yy.weight.image.RoundConerImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.MemberWithStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class FamilyPanelLayout extends YYConstraintLayout implements IPanelView {

    @NotNull
    private static final a s = null;

    @NotNull
    private final p3 d;

    @Nullable
    private com.yy.hiyo.channel.component.familygroup.b f;

    @Nullable
    private MyJoinChannelItem g;

    @Nullable
    private String h;

    @Nullable
    private String i;
    private com.yy.hiyo.channel.component.familygroup.views.s j;

    @NotNull
    private final ArrayList<com.yy.hiyo.channel.component.invite.base.b> k;

    @NotNull
    private FamilyFloatingButtonState l;

    @Nullable
    private com.yy.hiyo.channel.base.service.j m;

    @Nullable
    private IPublicScreenModulePresenter<?, ?> n;

    @Nullable
    private Function0<Unit> o;
    private boolean p;

    @Nullable
    private final com.yy.appbase.ui.panel.b q;

    @NotNull
    private final IPanelView.Type r;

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
            r0[FamilyFloatingButtonState.LuckyBagCountdown.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L4:
            a = r0;
        }
    }

    public static final class c implements com.yy.appbase.callback.b<z> {
        final /* synthetic */ FamilyPanelLayout a;

        public static final class a implements d1.e {
            final /* synthetic */ FamilyPanelLayout a;

            a(FamilyPanelLayout r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.d1.e
            public void a(@Nullable String r1, int r2, @Nullable String r3, @Nullable Exception r4) {
                FamilyPanelLayout.y3(this.a);
            }

            @Override // com.yy.hiyo.channel.base.service.d1.e
            public void b(@Nullable String r1, @Nullable com.yy.hiyo.proto.r.d r2, @Nullable a1 r3) {
                if (r3 != null) goto L4;
            L9:
                FamilyPanelLayout.y3(this.a);
                return;
            L4:
                if (r3.b() == null) goto L9;
                if (r3.b().size() == 0) goto L9;
                FamilyPanelLayout.z3(this.a, r3);
            }
        }

        c(FamilyPanelLayout r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(z r1, Object[] r2) {
            a(r1, r2);
        }

        @Override // com.yy.appbase.callback.b
        public void W8(int r1, @Nullable String r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r3, "ext");
            FamilyPanelLayout.y3(this.a);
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

    public static final class d extends RecyclerView.l {
        d() {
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

    @SourceDebugExtension
    public static final class e implements com.yy.appbase.service.callback.t {
        final /* synthetic */ FamilyPanelLayout a;
        final /* synthetic */ a1 b;

        e(FamilyPanelLayout r1, a1 r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
            FamilyPanelLayout.y3(this.a);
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
            FamilyPanelLayout r6 = this.a;
            a1 r3 = this.b;
            if (r3 == null) goto L9;
            long r7 = r3.c();
        L10:
            r6.R3(r7, r0);
            return;
        L9:
            r7 = 0;
            goto L10
        }
    }

    static {
        s = new a(null);
    }

    @JvmOverloads
    public FamilyPanelLayout(@NotNull Context r3, @Nullable AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        super(r3, r4);
        Context r5 = getContext();
        Intrinsics.checkNotNullExpressionValue(r5, "context");
        LayoutInflater r6 = LayoutInflater.from(r5);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r6, "from(context)");     // Catch: Exception -> L5
        p3 r7 = p3.b(r6, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…ilyPanelBinding::inflate)");
        this.d = r7;
        this.k = new ArrayList();
        this.l = FamilyFloatingButtonState.None;
        this.r = IPanelView.Type.FAMILY;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r5, e);
        LayoutInflater r8 = LayoutInflater.from(r5);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = p3.b(r8, this);
        goto L7
    }

    public /* synthetic */ FamilyPanelLayout(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    private final void B3(FamilyNoticeType r3) {
        com.yy.hiyo.channel.component.familygroup.b r0 = this.f;
        if (r0 == null) goto L5;
        r0.g0(true, r3);
    L5:
        FamilyFloatingButtonState r4 = this.l;
        if (b.a[r4.ordinal()] != 1) goto L10;
        com.yy.hiyo.channel.component.familygroup.b r5 = this.f;
        if (r5 == null) goto L10;
        r5.X();
    L10:
        com.yy.hiyo.channel.component.familygroup.b r6 = this.f;
        if (r6 == null) goto L13;
        r6.b0("channl_my_family_entry_click");
    L13:
        com.yy.hiyo.channel.component.familygroup.b r7 = this.f;
        if (r7 == null) goto L16;
        r7.b0("channl_family_common_show");
    L16:
        com.yy.base.logger.m.l("FamilyPanelLayout", "click expend", new Object[0]);
        C3();
    }

    private final void C3() {
        if (this.m != null) goto L5;
        return;
    L5:
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L13;
        com.yy.hiyo.channel.base.service.j r1 = this.m;
        Intrinsics.e(r1);
        com.yy.hiyo.channel.base.service.j r2 = r0.tm(r1.e());
        if (r2 == null) goto L14;
        g0 r3 = r2.E3();
        if (r3 == null) goto L15;
        r3.t6(com.yy.appbase.account.b.n(), new c(this));
        return;
    L15:
        return;
    L14:
        return;
    }

    private final void D3() {
        ArrayList r0 = new ArrayList();
        com.yy.hiyo.channel.component.invite.base.b r1 = new com.yy.hiyo.channel.component.invite.base.b();
        com.yy.appbase.service.g0 r2 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r2 == null) goto L5;
        UserInfoKS r3 = r2.u3(com.yy.appbase.account.b.n());
    L6:
        r1.c = r3;
        r0.add(r1);
        R3(1, r0);
        return;
    L5:
        r3 = null;
        goto L6
    }

    private final void J3(final String r2) {
        View.OnClickListener r0 = new k(r2);
        this.d.m.setOnClickListener(r0);
        this.d.n.setOnClickListener(r0);
        this.d.k.setOnClickListener(r0);
        this.d.h.setOnClickListener(new l(this));
        this.d.i.setOnClickListener(new m(this));
        this.d.o.setOnClickListener(new n(this));
        this.d.getRoot().setOnClickListener(new o());
        this.d.g.setOnClickListener(new p(this));
    }

    private static final void K3(String r2, View r3) {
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

    private static final void L3(FamilyPanelLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.familygroup.b r2 = r0.f;
        if (r2 == null) goto L6;
        r2.c0(false);
        return;
    }

    private static final void M3(FamilyPanelLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.familygroup.b r2 = r0.f;
        if (r2 == null) goto L6;
        r2.c0(true);
        return;
    }

    private static final void N3(FamilyPanelLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.channel.component.familygroup.b r2 = r0.f;
        if (r2 == null) goto L6;
        r2.h0();
        return;
    }

    private static final void O3(View r0) {
    }

    private static final void P3(FamilyPanelLayout r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Function0<Unit> r2 = r0.o;
        if (r2 == null) goto L6;
        r2.invoke();
        return;
    }

    private final void Q3(a1 r5) {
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
        r6.O6(r0, new e(this, r5));
        return;
    L16:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public static /* synthetic */ void r3(String r0, View r1) {
        K3(r0, r1);
    }

    public static /* synthetic */ void s3(FamilyPanelLayout r0, View r1) {
        P3(r0, r1);
    }

    public static /* synthetic */ void t3(FamilyPanelLayout r0, View r1) {
        M3(r0, r1);
    }

    public static /* synthetic */ void u3(FamilyPanelLayout r0, View r1) {
        N3(r0, r1);
    }

    public static /* synthetic */ void v3(FamilyPanelLayout r0, View r1) {
        L3(r0, r1);
    }

    public static /* synthetic */ void w3(View r0) {
        O3(r0);
    }

    public static final /* synthetic */ void y3(FamilyPanelLayout r0) {
        r0.D3();
    }

    public static final /* synthetic */ void z3(FamilyPanelLayout r0, a1 r1) {
        r0.Q3(r1);
    }

    public final void H3(@NotNull com.yy.hiyo.channel.base.service.j r3, @Nullable MyJoinChannelItem r4, @NotNull String r5, @NotNull IPublicScreenModulePresenter<?, ?> r6) {
        Intrinsics.checkNotNullParameter(r3, "channel");
        Intrinsics.checkNotNullParameter(r5, "pluginId");
        Intrinsics.checkNotNullParameter(r6, "presenter");
        this.m = r3;
        this.n = r6;
        this.d.l.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        this.d.l.addItemDecoration(new d());
        this.d.l.setItemAnimator(new com.yy.appbase.ui.animator.c());
        Context r7 = getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "context");
        com.yy.hiyo.channel.component.familygroup.views.s r8 = new com.yy.hiyo.channel.component.familygroup.views.s(r7, this.k);
        this.j = r8;
        this.d.l.setAdapter(r8);
        this.g = r4;
        RoundConerImageView r9 = this.d.m;
        String r10 = null;
        if (r4 == null) goto L5;
        String r0 = r4.channelAvatar;
    L6:
        com.yy.base.imageloader.g.R(r9, r0, R.drawable.channel_create_header);
        YYTextView r11 = this.d.n;
        if (r4 == null) goto L9;
        String r1 = r4.name;
    L10:
        r11.setText(r1);
        this.h = EnterParam.createJoinSession();
        this.i = r5;
        if (r4 == null) goto L13;
        r10 = r4.cid;
    L13:
        J3(r10);
        return;
    L9:
        r1 = null;
        goto L10
    L5:
        r0 = null;
        goto L6
    }

    public final void R3(long r10, @NotNull List<? extends com.yy.hiyo.channel.component.invite.base.b> r12) {
        Intrinsics.checkNotNullParameter(r12, "onlineList");
        if (ViewExtensionsKt.g(this) == false) goto L5;
        return;
    L5:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("60080002").p("function_id", "half_screen_member_show"));
        com.yy.hiyo.channel.component.familygroup.views.s r0 = this.j;
        com.yy.hiyo.channel.component.familygroup.views.s r1 = null;
        if (r0 != null) goto L8;
        Intrinsics.x("mAdapter");
        r0 = null;
    L8:
        r0.t(r10);
        if (com.yy.base.utils.g.e() == false) goto L12;
        com.yy.base.logger.m.l("zwb", "setOnline:%s, list:%s", new Object[]{r12, this.k});
    L12:
        if (r12.size() > 3) goto L47;
        if (this.k.size() != 0) goto L18;
        this.k.addAll(r12);
        com.yy.hiyo.channel.component.familygroup.views.s r11 = this.j;
        if (r11 == null) goto L50;
    L51:
        r1 = r11;
    L52:
        r1.notifyItemRangeInserted(0, this.k.size());
    L78:
        YYTextView r13 = this.d.j;
        if (r13 == null) goto L95;
        r13.setText(String.valueOf(this.k.size()));
        return;
    L95:
        return;
    L50:
        Intrinsics.x("mAdapter");
        goto L52
    L18:
        ArrayList r14 = com.yy.hiyo.channel.utils.c.a(this.k, r12);
        if (com.yy.base.utils.g.e() == false) goto L21;
        com.yy.base.logger.m.l("zwb", "collectionList:%s", new Object[]{r14});
    L21:
        Iterator r15 = r14.iterator();
    L23:
        if (r15.hasNext() == false) goto L78;
        Object r16 = r15.next();
        int r7 = kotlin.collections.r.m0(this.k, r16);
        if (r7 != (-1)) goto L26;
        if (this.k.size() != 3) goto L42;
        ArrayList<com.yy.hiyo.channel.component.invite.base.b> r8 = this.k;
        r8.remove(r8.size() - 1);
        com.yy.hiyo.channel.component.familygroup.views.s r9 = this.j;
        if (r9 != null) goto L38;
        Intrinsics.x("mAdapter");
        r9 = null;
    L38:
        r9.notifyItemRemoved(this.k.size() - 1);
        com.yy.hiyo.channel.component.familygroup.views.s r17 = this.j;
        if (r17 != null) goto L41;
        Intrinsics.x("mAdapter");
        r17 = null;
    L41:
        r17.notifyItemRangeChanged(this.k.size() - 1, 1);
        com.yy.base.logger.m.l("zwb", "mList remove:%s", new Object[]{this.k});
    L42:
        ArrayList<com.yy.hiyo.channel.component.invite.base.b> r18 = this.k;
        Intrinsics.f(r16, "null cannot be cast to non-null type com.yy.hiyo.channel.component.invite.base.OnlineBean");
        r18.add(0, (com.yy.hiyo.channel.component.invite.base.b) r16);
        com.yy.base.logger.m.l("zwb", "mList add:%s", new Object[]{this.k});
        com.yy.hiyo.channel.component.familygroup.views.s r19 = this.j;
        if (r19 != null) goto L45;
        Intrinsics.x("mAdapter");
        r19 = null;
    L45:
        r19.notifyItemInserted(0);
        goto L23
    L26:
        this.k.remove(r7);
        com.yy.hiyo.channel.component.familygroup.views.s r110 = this.j;
        if (r110 != null) goto L29;
        Intrinsics.x("mAdapter");
        r110 = null;
    L29:
        r110.notifyItemRemoved(r7);
        com.yy.hiyo.channel.component.familygroup.views.s r111 = this.j;
        if (r111 != null) goto L32;
        Intrinsics.x("mAdapter");
        r111 = null;
    L32:
        r111.notifyItemRangeChanged(r7, this.k.size() - r7);
        com.yy.base.logger.m.l("zwb", "mList real remove:%s", new Object[]{this.k});
        goto L23
    L47:
        if (this.k.size() != 0) goto L53;
        this.k.addAll(r12.subList(0, 3));
        r11 = this.j;
        if (r11 != null) goto L51;
    L53:
        Iterator r112 = com.yy.hiyo.channel.utils.c.a(this.k, r12).iterator();
    L55:
        if (r112.hasNext() == false) goto L78;
        Object r113 = r112.next();
        int r114 = kotlin.collections.r.m0(this.k, r113);
        if (r114 != (-1)) goto L58;
        if (this.k.size() != 3) goto L74;
        ArrayList<com.yy.hiyo.channel.component.invite.base.b> r115 = this.k;
        r115.remove(r115.size() - 1);
        com.yy.hiyo.channel.component.familygroup.views.s r116 = this.j;
        if (r116 != null) goto L70;
        Intrinsics.x("mAdapter");
        r116 = null;
    L70:
        r116.notifyItemRemoved(this.k.size() - 1);
        com.yy.hiyo.channel.component.familygroup.views.s r117 = this.j;
        if (r117 != null) goto L73;
        Intrinsics.x("mAdapter");
        r117 = null;
    L73:
        r117.notifyItemRangeChanged(this.k.size() - 1, 1);
    L74:
        ArrayList<com.yy.hiyo.channel.component.invite.base.b> r118 = this.k;
        Intrinsics.f(r113, "null cannot be cast to non-null type com.yy.hiyo.channel.component.invite.base.OnlineBean");
        r118.add(0, (com.yy.hiyo.channel.component.invite.base.b) r113);
        com.yy.hiyo.channel.component.familygroup.views.s r119 = this.j;
        if (r119 != null) goto L77;
        Intrinsics.x("mAdapter");
        r119 = null;
    L77:
        r119.notifyItemInserted(0);
        goto L55
    L58:
        this.k.remove(r114);
        com.yy.hiyo.channel.component.familygroup.views.s r120 = this.j;
        if (r120 != null) goto L61;
        Intrinsics.x("mAdapter");
        r120 = null;
    L61:
        r120.notifyItemRemoved(r114);
        com.yy.hiyo.channel.component.familygroup.views.s r121 = this.j;
        if (r121 != null) goto L64;
        Intrinsics.x("mAdapter");
        r121 = null;
    L64:
        r121.notifyItemRangeChanged(r114, this.k.size() - r114);
        goto L55
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    public boolean Y6() {
        return IPanelView.a.a(this);
    }

    @Nullable
    public com.yy.appbase.ui.panel.b getController() {
        return this.q;
    }

    @Nullable
    public final com.yy.hiyo.channel.component.familygroup.b getMFamilyGroupCallback() {
        return this.f;
    }

    @Nullable
    public final Function0<Unit> getOnClickBack() {
        return this.o;
    }

    public final boolean getShowing() {
        return this.p;
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    @NotNull
    public IPanelView.Type getType() {
        return this.r;
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void onDestroy() {
        this.l = FamilyFloatingButtonState.None;
        this.n = null;
        this.f = null;
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    public void onDetach() {
        this.p = false;
        com.yy.hiyo.channel.component.familygroup.b r0 = this.f;
        if (r0 == null) goto L6;
        r0.g();
        return;
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    public void onHide() {
    }

    @Override // com.yy.appbase.ui.panel.IPanelView
    public void onShow() {
        B3(FamilyNoticeType.None);
        this.p = true;
    }

    public final void setMFamilyGroupCallback(@Nullable com.yy.hiyo.channel.component.familygroup.b r1) {
        this.f = r1;
    }

    public final void setOnClickBack(@Nullable Function0<Unit> r1) {
        this.o = r1;
    }
}
