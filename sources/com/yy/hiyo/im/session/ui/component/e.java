package com.yy.hiyo.im.session.ui.component;

import android.content.Context;
import android.graphics.Rect;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.location.LocationRequest;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.event.kvo.list.KvoListHelper;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.im.session.viewmodel.ActiveFriendsData;
import com.yy.hiyo.im.session.viewmodel.ActiveFriendsViewModel;
import com.yy.weight.image.CircleImageView;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.EnterExt;
import net.ihago.channel.srv.mgr.EnterExtType;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class e extends YYConstraintLayout implements com.yy.hiyo.im.session.interfaces.c {

    @NotNull
    public static final c i = null;

    @NotNull
    private final ActiveFriendsViewModel d;

    @NotNull
    private final com.yy.hiyo.im.session.databinding.a f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final com.yy.base.event.kvo.helper.a h;

    public static final class a extends BaseItemBinder<com.yy.hiyo.im.session.viewmodel.a, b> {
        final /* synthetic */ e b;

        a(e r1) {
            this.b = r1;
        }

        public static /* synthetic */ void q(e r0, com.yy.hiyo.im.session.viewmodel.a r1, b r2, View r3) {
            s(r0, r1, r2, r3);
        }

        private static final void s(e r0, com.yy.hiyo.im.session.viewmodel.a r1, b r2, View r3) {
            Intrinsics.checkNotNullParameter(r0, "this$0");
            Intrinsics.checkNotNullParameter(r1, "$item");
            Intrinsics.checkNotNullParameter(r2, "$holder");
            e.u3(r0, r1, r2.getAdapterPosition());
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, Object r2) {
            r((b) r1, (com.yy.hiyo.im.session.viewmodel.a) r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
        public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ void l(BaseItemBinder.ViewHolder r1, com.yy.hiyo.im.session.viewmodel.a r2) {
            r((b) r1, r2);
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder
        public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
            return t(r1, r2);
        }

        protected void r(@NotNull final b r5, @NotNull final com.yy.hiyo.im.session.viewmodel.a r6) {
            Intrinsics.checkNotNullParameter(r5, "holder");
            Intrinsics.checkNotNullParameter(r6, "item");
            super.l(r5, r6);
            com.yy.base.imageloader.g.D(r5.s(), r6.a(), 54, 54, R.drawable.icon_avatar_default_female);
            r5.u().setText(r6.d());
            if (CommonExtensionsKt.k(r6.c()) == false) goto L5;
            r5.t().setText(r6.c());
            com.yy.weight.extensions.k.Y(r5.t());
        L6:
            View r0 = r5.itemView;
            final e r1 = this.b;
            r0.setOnClickListener(new com.yy.hiyo.im.session.ui.component.d(r1, r6, r5));
            return;
        L5:
            com.yy.weight.extensions.k.E(r5.t());
            goto L6
        }

        @NotNull
        protected b t(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
            Intrinsics.checkNotNullParameter(r3, "inflater");
            Intrinsics.checkNotNullParameter(r4, "parent");
            View r5 = r3.inflate(R.layout.im_active_friends_item, r4, false);
            Intrinsics.checkNotNullExpressionValue(r5, "view");
            return new b(r5);
        }
    }

    public static final class b extends BaseItemBinder.ViewHolder<com.yy.hiyo.im.session.viewmodel.a> {

        @NotNull
        private final CircleImageView b;

        @NotNull
        private final YYTextView c;

        @NotNull
        private final YYTextView d;

        public b(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "view");
            super(r3);
            View r0 = r3.findViewById(R.id.circleImg);
            Intrinsics.checkNotNullExpressionValue(r0, "view.findViewById(R.id.circleImg)");
            this.b = (CircleImageView) r0;
            View r1 = r3.findViewById(R.id.tvName);
            Intrinsics.checkNotNullExpressionValue(r1, "view.findViewById(R.id.tvName)");
            this.c = (YYTextView) r1;
            View r4 = r3.findViewById(R.id.tvDesc);
            Intrinsics.checkNotNullExpressionValue(r4, "view.findViewById(R.id.tvDesc)");
            this.d = (YYTextView) r4;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public void onViewAttach() {
            super.onViewAttach();
            if (getData().j() != 1) goto L5;
            com.yy.hiyo.im.session.utils.a.a.h(e.i.a(getAdapterPosition()), getAdapterPosition(), getData().i(), getData().b());
            return;
        L5:
            com.yy.hiyo.im.session.utils.a.a.f(getAdapterPosition(), getData().j(), getData().b(), getData().f());
        }

        @NotNull
        public final CircleImageView s() {
            return this.b;
        }

        @NotNull
        public final YYTextView t() {
            return this.d;
        }

        @NotNull
        public final YYTextView u() {
            return this.c;
        }
    }

    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }

        public final boolean a(int r3) {
            if (r3 >= (a1.f().m() / CommonExtensionsKt.d(69).intValue())) goto L5;
            return true;
        L5:
            return false;
        }
    }

    public final class d extends RecyclerView.l {
        private final int a;
        private final int b;
        final /* synthetic */ e c;

        public d(e r3) {
            this.c = r3;
            this.a = CommonExtensionsKt.d(Double.valueOf(2.5d)).intValue();
            this.b = CommonExtensionsKt.d(10).intValue();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            if (r6 != 0) goto L6;
            r2.left = this.b;
            int r7 = this.a;
        L5:
            r2.right = r7;
        L11:
            if (e0.i() == false) goto L14;
            int r8 = r2.left;
            r2.left = r2.right;
            r2.right = r8;
            return;
        L14:
            return;
        L6:
            List<?> r9 = e.v3(this.c).s();
            Intrinsics.checkNotNullExpressionValue(r9, "mAdapter.items");
            if (r6 != kotlin.collections.r.o(r9)) goto L9;
            r2.right = this.b;
            r2.left = this.a;
            goto L11
        L9:
            r7 = this.a;
            r2.left = r7;
            goto L5
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.im.session.ui.component.e$e, reason: collision with other inner class name */
    public /* synthetic */ class C1965e {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[KvoListHelper.KvoListChangeType.values().length];
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Insert.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Replace.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Remove.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Reload.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[KvoListHelper.KvoListChangeType.KvoEventArg_Type_Move.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    static {
        i = new c(null);
    }

    public e(@NotNull Context r6, @NotNull ActiveFriendsViewModel r7) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "viewModel");
        super(r6);
        this.d = r7;
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r1 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.im.session.databinding.a r9 = com.yy.hiyo.im.session.databinding.a.b(r1, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(this, ImA…erLayoutBinding::inflate)");
        this.f = r9;
        me.drakeet.multitype.f r0 = new me.drakeet.multitype.f();
        this.g = r0;
        com.yy.base.event.kvo.helper.a r2 = new com.yy.base.event.kvo.helper.a(this);
        this.h = r2;
        setPaddingRelative(0, 0, 0, CommonExtensionsKt.d(10).intValue());
        r0.w(com.yy.hiyo.im.session.viewmodel.a.class, new a(this));
        r9.c.addItemDecoration(new d(this));
        r9.c.setLayoutManager(new LinearLayoutManager(r6, 0, false));
        r9.c.setAdapter(r0);
        com.yy.weight.extensions.k.E(this);
        r0.y(this.d.m781if().getFriendsList());
        r2.d(this.d.m781if());
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r10 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
        r9 = com.yy.hiyo.im.session.databinding.a.b(r10, this);
        goto L7
    }

    private static final void B3(View r1) {
        com.yy.framework.core.v.r().a(com.yy.hiyo.im.m.q);
        com.yy.hiyo.im.session.utils.a.a.c();
    }

    private static final void C3(View r1) {
        com.yy.framework.core.v.r().a(com.yy.hiyo.im.m.q);
        com.yy.hiyo.im.session.utils.a.a.c();
    }

    private final void D3(boolean r2) {
        if (r2 == false) goto L4;
        ViewGroup.LayoutParams r3 = this.f.c.getLayoutParams();
        int r0 = LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY;
    L5:
        r3.height = CommonExtensionsKt.d(Integer.valueOf(r0)).intValue();
        return;
    L4:
        r3 = this.f.c.getLayoutParams();
        r0 = 79;
        goto L5
    }

    private final void H3(boolean r2) {
        if (r2 == false) goto L4;
        this.f.d.setText(x0.k(R.string.im_session_active_friends_recommend));
        YYImageView r3 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.ivEnter");
        r3.setVisibility(8);
        return;
    L4:
        this.f.d.setText(x0.k(R.string.im_session_active_friends_recently));
    }

    private final void J3(List<Object> r3) {
        boolean r0 = false;
        if (r3 != null) goto L5;
    L7:
        if (r0 == false) goto L9;
        com.yy.hiyo.im.session.utils.a.a.b();
        com.yy.weight.extensions.k.Y(this);
        return;
    L9:
        com.yy.weight.extensions.k.E(this);
        return;
    L5:
        if ((!r3.isEmpty()) != true) goto L7;
        r0 = true;
        goto L7
    }

    public static /* synthetic */ void r3(e r0) {
        y3(r0);
    }

    public static /* synthetic */ void s3(View r0) {
        B3(r0);
    }

    public static /* synthetic */ void t3(View r0) {
        C3(r0);
    }

    public static final /* synthetic */ void u3(e r0, com.yy.hiyo.im.session.viewmodel.a r1, int r2) {
        r0.w3(r1, r2);
    }

    public static final /* synthetic */ me.drakeet.multitype.f v3(e r0) {
        return r0.g;
    }

    private final void w3(com.yy.hiyo.im.session.viewmodel.a r8, int r9) {
        if (r8.b().length() != 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L8;
        return;
    L8:
        EnterParam r1 = EnterParam.of(r8.b()).Z(EnterParam.e.A).a0(new EntryInfo(FirstEntType.IM, "6", String.valueOf(r8.j()))).o0("follow_uid", String.valueOf(r8.k())).V();
        Intrinsics.checkNotNullExpressionValue(r1, "of(channelId)\n          …g())\n            .build()");
        if (r8.l() == false) goto L11;
        ArrayList r2 = new ArrayList();
        JSONObject r3 = new JSONObject();
        r3.put("ruid", r8.k());
        r2.add(new EnterExt(Integer.valueOf(EnterExtType.EET_IM_PAGE_RECOMMEND.getValue()), r3.toString()));
        r1.reqExtra = r2;
    L11:
        Message r4 = Message.obtain();
        r4.what = com.yy.appbase.a.d.f;
        r4.obj = r1;
        com.yy.framework.core.v.r().v(r4);
        com.yy.hiyo.im.session.utils.a r5 = com.yy.hiyo.im.session.utils.a.a;
        r5.a();
        if (r8.j() == 1) goto L14;
        r5.e(r9, r8.j(), r8.b(), r8.f());
        return;
    L14:
        r5.g(i.a(r9), r9, r8.i(), r8.b());
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static final void y3(e r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.z3();
    }

    private final void z3() {
        int r1 = 0;
        boolean r2 = true;
        if (this.f.c.canScrollHorizontally(-1) == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        YYImageView r3 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r3, "binding.ivEnter");
        if (r3.getVisibility() == 8) goto L13;
        r2 = false;
    L13:
        if (r2 == false) goto L16;
        if (r0 == false) goto L16;
        com.yy.hiyo.im.session.utils.a.a.d();
    L16:
        YYImageView r4 = this.f.b;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.ivEnter");
        if (r0 == true) goto L20;
        r1 = 8;
    L20:
        r4.setVisibility(r1);
        if (r0 == false) goto L23;
        this.f.d.setOnClickListener(new com.yy.hiyo.im.session.ui.component.b());
        View r5 = this.f.b;
        View.OnClickListener r6 = new com.yy.hiyo.im.session.ui.component.c();
    L24:
        r5.setOnClickListener(r6);
        return;
    L23:
        r5 = this.f.d;
        r6 = null;
        goto L24
    L5:
        if (this.f.c.canScrollHorizontally(1) == true) goto L8;
        r0 = false;
        goto L9
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    @NotNull
    public View getRoot() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i1() {
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public void i3() {
    }

    @KvoMethodAnnotation(name = "kvo_friends_list", sourceClass = ActiveFriendsData.class)
    public final void onListChange(@NotNull com.yy.base.event.kvo.b r4) {
        Intrinsics.checkNotNullParameter(r4, "kvoEvent");
        com.yy.base.event.kvo.list.a r0 = (com.yy.base.event.kvo.list.a) r4.o();
        if (r0 == null) goto L20;
        KvoListHelper.a r1 = KvoListHelper.a(r4);
        KvoListHelper.KvoListChangeType r5 = KvoListHelper.b(r4);
        int r6 = C1965e.a[r5.ordinal()];
        if (r6 != 1) goto L7;
        this.g.notifyItemRangeInserted(r1.a, r1.b);
        goto L20
    L7:
        if (r6 != 2) goto L9;
        this.g.notifyItemRangeChanged(r1.a, r1.b);
        goto L20
    L9:
        if (r6 != 3) goto L11;
        this.g.notifyItemRangeRemoved(r1.a, r1.b);
        goto L20
    L11:
        if (r6 != 4) goto L13;
        this.g.notifyDataSetChanged();
        goto L20
    L13:
        if (r6 != 5) goto L20;
        me.drakeet.multitype.f r7 = this.g;
        int r2 = r1.a;
        r7.notifyItemMoved(r2, r1.b + r2);
    L20:
        J3(r0);
        post(new com.yy.hiyo.im.session.ui.component.a(this));
    }

    public final void onPageHide() {
        this.d.onPageHide();
    }

    public final void onPageShow() {
        this.d.onPageShow();
    }

    @KvoMethodAnnotation(name = "kvo_strategy_recc", sourceClass = ActiveFriendsData.class)
    public final void onTitleChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "kvoEvent");
        Object r3 = r2.n(Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(r3, "kvoEvent.caseNewValue(false)");
        boolean r4 = ((Boolean) r3).booleanValue();
        H3(r4);
        D3(r4);
    }

    @Override // com.yy.hiyo.im.session.interfaces.c
    public /* bridge */ /* synthetic */ void setPageCallback(LiveData r1) {
        com.yy.hiyo.im.session.interfaces.b.a(this, r1);
    }
}
