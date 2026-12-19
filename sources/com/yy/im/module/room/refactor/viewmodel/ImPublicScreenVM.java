package com.yy.im.module.room.refactor.viewmodel;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.UiThread;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.data.ChatSessionDBBean;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.base.data.ListDataState;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImPublicScreenVM extends IMViewModel implements com.yy.framework.core.t {

    @NotNull
    public static final a n = null;
    private static boolean o;

    @NotNull
    private final List<com.yy.hiyo.im.base.data.c> f;

    @NotNull
    private final me.drakeet.multitype.f g;

    @NotNull
    private final com.yy.im.chatim.ui.b h;

    @Nullable
    private RecyclerView i;

    @Nullable
    private com.yy.im.module.room.refactor.g j;

    @Nullable
    private androidx.lifecycle.t<com.yy.hiyo.im.base.data.e> k;

    @NotNull
    private final androidx.lifecycle.u<com.yy.hiyo.im.base.data.e> l;

    @NotNull
    private final d m;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        public final void a(boolean r1) {
            ImPublicScreenVM.jf(r1);
        }
    }

    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ListDataState.values().length];
            r0[ListDataState.ADD.ordinal()] = 1;     // Catch: NoSuchFieldError -> L10
        L15:
            r0[ListDataState.CLEAR.ordinal()] = 2;     // Catch: NoSuchFieldError -> L11
        L23:
            r0[ListDataState.DEL.ordinal()] = 3;     // Catch: NoSuchFieldError -> L12
        L17:
            r0[ListDataState.UPDATE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L13
        L19:
            r0[ListDataState.INSERT.ordinal()] = 5;     // Catch: NoSuchFieldError -> L14
        L8:
            a = r0;
        }
    }

    public static final class c implements com.yy.im.module.room.refactor.callback.b {
        final /* synthetic */ IMContext a;
        final /* synthetic */ ImPublicScreenVM b;

        c(IMContext r1, ImPublicScreenVM r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.im.module.room.refactor.callback.b
        public void a(boolean r1, int r2) {
            if (this.a.y().tf() == false) goto L5;
            return;
        L5:
            this.b.Cf(false);
        }
    }

    public static final class d extends RecyclerView.q {
        final /* synthetic */ ImPublicScreenVM a;

        d(ImPublicScreenVM r1) {
            this.a = r1;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.q
        public void onScrollStateChanged(@NotNull RecyclerView r3, int r4) {
            Intrinsics.checkNotNullParameter(r3, "recyclerView");
            boolean r1 = false;
            ImPublicScreenVM.n.a(false);
            super.onScrollStateChanged(r3, r4);
            if (r4 != 0) goto L20;
            RecyclerView r5 = ImPublicScreenVM.m817if(this.a);
            Integer r6 = null;
            if (r5 == null) goto L7;
            RecyclerView.m r7 = r5.getLayoutManager();
        L8:
            LinearLayoutManager r8 = (LinearLayoutManager) r7;
            if (r8 == null) goto L11;
            r6 = Integer.valueOf(r8.findLastVisibleItemPosition());
        L11:
            int r9 = ImPublicScreenVM.hf(this.a).getItemCount() - 1;
            if (r6 != null) goto L15;
        L17:
            if (r1 == false) goto L21;
            this.a.getMvpContext().t().Cf();
            return;
        L21:
            return;
        L15:
            if (r6.intValue() != r9) goto L17;
            r1 = true;
            goto L17
        L7:
            r7 = null;
            goto L8
        }
    }

    static {
        n = new a(null);
    }

    public ImPublicScreenVM() {
        ArrayList r0 = new ArrayList();
        this.f = r0;
        this.g = new me.drakeet.multitype.f(r0);
        this.h = new com.yy.im.chatim.ui.b();
        this.l = new i0(this);
        this.m = new d(this);
    }

    private static final void Bf(String r1, com.yy.appbase.data.j r2, String r3, ArrayList r4) {
        if (r4 != null) goto L4;
    L6:
        ChatSessionDBBean r5 = new ChatSessionDBBean();
        r5.r(r1);
        r5.B(r3);
        r2.u(r5);
        return;
    L4:
        if (r4.size() <= 0) goto L6;
        Object r6 = r4.get(0);
        Intrinsics.f(r6, "null cannot be cast to non-null type com.yy.appbase.data.ChatSessionDBBean");
        ChatSessionDBBean r7 = (ChatSessionDBBean) r6;
        r7.r(r1);
        r2.u(r7);
    }

    private static final void Df(boolean r3, ImPublicScreenVM r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.base.logger.m.l("IMViewModel", "scrollChatRecyclerViewToBottom", new Object[0]);
        if (r3 == false) goto L7;
        RecyclerView r5 = r4.i;
        if (r5 == null) goto L10;
        r5.smoothScrollToPosition(r4.g.getItemCount() - 1);
    L10:
        r4.getMvpContext().t().Cf();
        return;
    L7:
        RecyclerView r6 = r4.i;
        if (r6 == null) goto L10;
        r6.scrollToPosition(r4.g.getItemCount() - 1);
        goto L10
    }

    public static /* synthetic */ void bf(boolean r0, ImPublicScreenVM r1) {
        Df(r0, r1);
    }

    public static /* synthetic */ void cf(ImPublicScreenVM r0, com.yy.hiyo.im.base.data.e r1) {
        xf(r0, r1);
    }

    public static /* synthetic */ void df(String r0, com.yy.appbase.data.j r1, String r2, ArrayList r3) {
        Bf(r0, r1, r2, r3);
    }

    public static /* synthetic */ void ef(ImPublicScreenVM r0) {
        tf(r0);
    }

    public static /* synthetic */ void ff(ImPublicScreenVM r0, com.yy.hiyo.im.base.data.e r1) {
        wf(r0, r1);
    }

    public static /* synthetic */ void gf(ImPublicScreenVM r0) {
        sf(r0);
    }

    public static final /* synthetic */ me.drakeet.multitype.f hf(ImPublicScreenVM r0) {
        return r0.g;
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public static final /* synthetic */ RecyclerView m817if(ImPublicScreenVM r0) {
        return r0.i;
    }

    public static final /* synthetic */ void jf(boolean r0) {
        o = r0;
    }

    private final boolean rf(ImMessageDBBean r7, ImMessageDBBean r8) {
        if (r7 == null) goto L23;
        if (r8 == null) goto L23;
        if (r8.getContentType() != 2) goto L14;
        if (TextUtils.isEmpty(r8.getTag()) == true) goto L14;
        if (Intrinsics.c(r7.getTag(), r8.getTag()) == false) goto L23;
        return true;
    L14:
        if (r8.isSendByMe() == false) goto L21;
        if (r7.getClientSendTime() != r8.getClientSendTime()) goto L23;
        if (r7.isSendByMe() == false) goto L23;
        return true;
    L21:
        if (Intrinsics.c(r7.getUuid(), r8.getUuid()) == false) goto L23;
        return true;
    L23:
        return false;
    }

    private static final void sf(final ImPublicScreenVM r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        Runnable r0 = new m0(r4);
        RecyclerView r1 = r4.i;
        boolean r2 = true;
        if (r1 != null) goto L5;
    L7:
        r2 = false;
    L8:
        if (r2 == false) goto L12;
        RecyclerView r5 = r4.i;
        if (r5 == null) goto L14;
        r5.post(r0);
        return;
    L14:
        return;
    L12:
        r0.run();
        return;
    L5:
        if (r1.isComputingLayout() != true) goto L7;
        goto L7
    }

    private static final void tf(ImPublicScreenVM r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.g.notifyDataSetChanged();
    }

    @UiThread
    private final void uf(com.yy.hiyo.im.base.data.e r7) {
        if (r7 != null) goto L4;
        return;
    L4:
        ListDataState r0 = r7.c();
        int r1 = b.a[r0.ordinal()];
        if (r1 != 1) goto L7;
        List<com.yy.hiyo.im.base.data.c> r2 = r7.b();
        if (r2 == null) goto L81;
        ArrayList r3 = new ArrayList();
        Iterator<T> r4 = r2.iterator();
    L76:
        if (r4.hasNext() == false) goto L80;
        Object r5 = r4.next();
        if ((r5 instanceof com.yy.im.model.a) == false) goto L76;
        r3.add(r5);
        goto L76
    L80:
        this.f.addAll(r3);
        this.g.notifyItemRangeInserted(this.f.size() - r3.size(), r3.size());
    L81:
        kf(r7);
        if (r7.d() == false) goto L86;
        com.yy.im.module.room.refactor.g r6 = this.j;
        if (r6 == null) goto L86;
        r6.b();
    L86:
        com.yy.framework.core.y r8 = new com.yy.framework.core.y(com.yy.appbase.notify.a.Q0, new Pair(r7.c(), this.f));
        com.yy.framework.core.z.i().l(r8);
        return;
    L7:
        if (r1 != 2) goto L9;
        this.f.clear();
        List<com.yy.hiyo.im.base.data.c> r9 = r7.b();
        if (r9 == null) goto L71;
        ArrayList r10 = new ArrayList();
        Iterator<T> r11 = r9.iterator();
    L66:
        if (r11.hasNext() == false) goto L70;
        Object r12 = r11.next();
        if ((r12 instanceof com.yy.im.model.a) == false) goto L66;
        r10.add(r12);
        goto L66
    L70:
        this.f.addAll(r10);
    L71:
        this.g.notifyDataSetChanged();
        goto L81
    L9:
        if (r1 == 3) goto L46;
        if (r1 != 4) goto L13;
        ListIterator<com.yy.hiyo.im.base.data.c> r13 = this.f.listIterator();
    L30:
        if (r13.hasNext() == false) goto L81;
        com.yy.hiyo.im.base.data.c r14 = r13.next();
        List<com.yy.hiyo.im.base.data.c> r15 = r7.b();
        if (r15 == null) goto L30;
        ArrayList r16 = new ArrayList();
        Iterator<T> r17 = r15.iterator();
    L35:
        if (r17.hasNext() == false) goto L39;
        Object r18 = r17.next();
        if ((r18 instanceof com.yy.im.model.a) == false) goto L35;
        r16.add(r18);
        goto L35
    L39:
        Iterator r19 = r16.iterator();
    L41:
        if (r19.hasNext() == false) goto L30;
        com.yy.im.model.a r20 = (com.yy.im.model.a) r19.next();
        if (rf(r14.a(), r20.a()) == false) goto L41;
        this.g.notifyItemChanged(this.f.indexOf(r14));
        goto L41
    L13:
        if (r1 != 5) goto L81;
        int r21 = r7.a();
        List<com.yy.hiyo.im.base.data.c> r22 = r7.b();
        if (r22 == null) goto L18;
        Integer r23 = Integer.valueOf(r22.size());
    L19:
        int r24 = r21 + CommonExtensionsKt.o(r23);
        List<com.yy.hiyo.im.base.data.c> r25 = r7.b();
        if (r25 == null) goto L81;
        ArrayList r26 = new ArrayList();
        Iterator<T> r27 = r25.iterator();
    L23:
        if (r27.hasNext() == false) goto L27;
        Object r28 = r27.next();
        if ((r28 instanceof com.yy.im.model.a) == false) goto L23;
        r26.add(r28);
        goto L23
    L27:
        this.f.addAll(r7.a(), r26);
        this.g.notifyItemRangeInserted(r7.a(), r24);
        goto L81
    L18:
        r23 = null;
        goto L19
    L46:
        if (r7.e() == false) goto L48;
        getMvpContext().A().wf(r7.b());
    L48:
        List<com.yy.hiyo.im.base.data.c> r29 = r7.b();
        if (r29 == null) goto L81;
        ArrayList r30 = new ArrayList();
        Iterator<T> r31 = r29.iterator();
    L52:
        if (r31.hasNext() == false) goto L56;
        Object r32 = r31.next();
        if ((r32 instanceof com.yy.im.model.a) == false) goto L52;
        r30.add(r32);
        goto L52
    L56:
        Iterator r33 = r30.iterator();
    L58:
        if (r33.hasNext() == false) goto L81;
        com.yy.im.model.a r34 = (com.yy.im.model.a) r33.next();
        int r35 = this.f.indexOf(r34);
        if (r35 < 0) goto L58;
        this.f.remove(r35);
        this.g.notifyItemRemoved(r35);
        goto L58
    }

    private static final void wf(final ImPublicScreenVM r2, final com.yy.hiyo.im.base.data.e r3) {
        Intrinsics.checkNotNullParameter(r2, "this$0");
        RecyclerView r0 = r2.i;
        if (r0 == null) goto L6;
        r0.post(new k0(r2, r3));
        return;
    }

    private static final void xf(ImPublicScreenVM r3, com.yy.hiyo.im.base.data.e r4) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.uf(r4);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.d("IMViewModel", "initObserveMsgScreenData " + e, new Object[0]);
        if (com.yy.base.g.f == true) goto L10;
        return;
    L10:
        throw new RuntimeException("initObserveMsgScreenData " + e);
    }

    public final void Af(@Nullable final String r3, @Nullable final String r4) {
        final com.yy.appbase.data.j r0 = ((com.yy.appbase.service.o) getServiceManager().U(com.yy.appbase.service.o.class)).uc(ChatSessionDBBean.class);
        if (r0 == null) goto L6;
        r0.H(r3, new j0(r4, r0, r3));
        return;
    }

    public final void Cf(final boolean r5) {
        if (this.g.getItemCount() <= 0) goto L10;
        RecyclerView r0 = this.i;
        if (r0 == null) goto L12;
        if (r0 == null) goto L11;
        r0.postOnAnimationDelayed(new h0(r5, this), 0);
        return;
    L11:
        return;
    L12:
        return;
    }

    public final void Ef(@Nullable String r5) {
        if (TextUtils.isEmpty(r5) == false) goto L5;
        return;
    L5:
        com.yy.im.model.a r6 = com.yy.im.module.room.utils.b.k(r5, Ye());
        getMvpContext().A().Df(new com.yy.hiyo.im.base.data.e(kotlin.collections.r.r(new com.yy.im.model.a[]{r6}), ListDataState.ADD));
    }

    public final void Ff(float r3) {
        RecyclerView r0 = this.i;
        if (r0 == null) goto L5;
        ViewGroup.LayoutParams r1 = r0.getLayoutParams();
    L6:
        Intrinsics.f(r1, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams r2 = (FrameLayout.LayoutParams) r1;
        r2.topMargin = w0.d(r3);
        RecyclerView r4 = this.i;
        if (r4 == null) goto L11;
        r4.setLayoutParams(r2);
        return;
    L11:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public final void Za(@Nullable GameInfo r6, @Nullable String r7) {
        if (this.f.size() > 0) goto L5;
        return;
    L5:
        ArrayList r8 = new ArrayList();
        Iterator<T> r0 = this.f.iterator();
    L7:
        if (r0.hasNext() == false) goto L17;
        com.yy.hiyo.im.base.data.c r1 = (com.yy.hiyo.im.base.data.c) r0.next();
        ImMessageDBBean r2 = r1.a();
        boolean r3 = false;
        if (r2 != null) goto L11;
    L13:
        if (r3 == false) goto L7;
        Intrinsics.f(r1, "null cannot be cast to non-null type com.yy.im.model.ChatMessageData");
        if (TextUtils.equals(com.yy.base.utils.json.a.f(((com.yy.im.model.a) r1).a.getExtra()).optString("mPkId", ""), r7) == false) goto L7;
        r8.add(r1);
        goto L7
    L11:
        if (r2.getMsgType() != 55) goto L13;
        r3 = true;
        goto L13
    L17:
        getMvpContext().A().wf(r8);
        getMvpContext().A().Df(new com.yy.hiyo.im.base.data.e(r8, ListDataState.DEL));
    }

    public final void kf(@NotNull com.yy.hiyo.im.base.data.e r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        if (r4.d() == false) goto L5;
        Cf(false);
        getMvpContext().T().sf(r4.b());
        return;
    L5:
        RecyclerView r0 = this.i;
        if (r0 == null) goto L8;
        RecyclerView.m r1 = r0.getLayoutManager();
    L9:
        LinearLayoutManager r2 = (LinearLayoutManager) r1;
        if (r2 == null) goto L12;
        int r3 = r2.findLastVisibleItemPosition();
    L14:
        if (r3 < (this.f.size() - 2)) goto L16;
        boolean r5 = true;
    L17:
        if (r5 == false) goto L20;
        Cf(false);
        return;
    L20:
        if (r4.c() != ListDataState.ADD) goto L25;
        getMvpContext().t().Lf();
        return;
    L25:
        return;
    L16:
        r5 = false;
        goto L17
    L12:
        r3 = -1;
        goto L14
    L8:
        r1 = null;
        goto L9
    }

    @NotNull
    public final List<com.yy.hiyo.im.base.data.c> lf() {
        return this.f;
    }

    public final void mf(@NotNull androidx.lifecycle.t<com.yy.hiyo.im.base.data.e> r2) {
        Intrinsics.checkNotNullParameter(r2, "imMsgScreenData");
        this.k = r2;
        r2.k(this.l);
    }

    public final void nf(@Nullable RecyclerView r5) {
        this.i = r5;
        if (r5 != null) goto L5;
        return;
    L5:
        r5.setPadding(0, w0.d(10.0f), 0, 0);
        r5.addItemDecoration(new com.yy.im.ui.widget.d(w0.d(5.0f)));
        r5.setItemAnimator(null);
        r5.setLayoutManager(new LinearLayoutManager(getMvpContext().getContext(), 1, false));
        this.h.b(getMvpContext(), this.g);
        r5.setAdapter(this.g);
        RecyclerView r0 = this.i;
        if (r0 == null) goto L8;
        r0.addOnScrollListener(this.m);
    L8:
        this.j = new com.yy.im.module.room.refactor.g(r5);
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.a != com.yy.hiyo.im.q.s) goto L8;
        com.yy.base.taskexecutor.u.X(new l0(this), 500);
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        androidx.lifecycle.t<com.yy.hiyo.im.base.data.e> r0 = this.k;
        if (r0 == null) goto L5;
        r0.o(this.l);
    L5:
        com.yy.im.module.room.refactor.g r1 = this.j;
        if (r1 == null) goto L8;
        r1.c();
    L8:
        this.j = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onHide() {
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        yf((IMContext) r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        RecyclerView r0 = this.i;
        if (r0 == null) goto L6;
        r0.removeOnScrollListener(this.m);
        return;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public final void onStart() {
    }

    public final boolean pf(long r7) {
        Iterator<T> r0 = this.f.iterator();
    L3:
        boolean r2 = false;
        if (r0.hasNext() == false) goto L12;
        ImMessageDBBean r1 = ((com.yy.hiyo.im.base.data.c) r0.next()).a();
        if (r1 == null) goto L10;
        if (r1.getClientSendTime() != r7) goto L10;
        r2 = true;
    L10:
        if (r2 == false) goto L3;
        return true;
    L12:
        return false;
    }

    public final void qf(int r6) {
        if (this.f.size() > 0) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = this.f.iterator();
    L7:
        if (r1.hasNext() == false) goto L15;
        com.yy.hiyo.im.base.data.c r2 = (com.yy.hiyo.im.base.data.c) r1.next();
        ImMessageDBBean r3 = r2.a();
        boolean r4 = false;
        if (r3 != null) goto L11;
    L13:
        if (r4 == false) goto L7;
        r0.add(r2);
        goto L7
    L11:
        if (r3.getMsgType() != r6) goto L13;
        r4 = true;
        goto L13
    L15:
        getMvpContext().A().Df(new com.yy.hiyo.im.base.data.e(r0, ListDataState.DEL));
    }

    public final void vf(@NotNull ImMessageDBBean r14) {
        Intrinsics.checkNotNullParameter(r14, "bean");
        ArrayList r0 = new ArrayList();
        long r1 = p1.P(r14.getReserve1());
        Iterator<T> r3 = this.f.iterator();
        int r4 = -1;
    L3:
        boolean r6 = true;
        if (r3.hasNext() == false) goto L49;
        com.yy.hiyo.im.base.data.c r5 = (com.yy.hiyo.im.base.data.c) r3.next();
        ImMessageDBBean r8 = r5.a();
        if (r8 != null) goto L8;
    L10:
        boolean r9 = false;
    L11:
        if (r9 == false) goto L3;
        int r7 = this.f.indexOf(r5);
        int r10 = r7 + 1;
        com.yy.hiyo.im.base.data.c r11 = null;
        if (r10 >= this.f.size()) goto L15;
        com.yy.hiyo.im.base.data.c r12 = this.f.get(r10);
    L17:
        if (r12 == null) goto L25;
        ImMessageDBBean r13 = r12.a();
        if (r13 != null) goto L21;
    L23:
        boolean r15 = false;
    L24:
        if (r15 == false) goto L25;
    L26:
        int r16 = r7 + 2;
        if (r16 >= this.f.size()) goto L29;
        r11 = this.f.get(r16);
    L29:
        if (r12 == null) goto L3;
        ImMessageDBBean r17 = r12.a();
        if (r17 != null) goto L33;
    L35:
        boolean r18 = false;
    L36:
        if (r18 == false) goto L3;
        if (r14.getMsgType() != 17) goto L3;
        if (r11 == null) goto L45;
        ImMessageDBBean r19 = r11.a();
        if (r19 == null) goto L45;
        if (r19.getMsgType() != 17) goto L45;
    L46:
        if (r6 == true) goto L3;
        r4 = r10;
    L45:
        r6 = false;
        goto L46
    L33:
        if (r17.getMsgType() != 18) goto L35;
        r18 = true;
        goto L36
    L21:
        if (r13.getMsgType() != 18) goto L23;
        r15 = true;
    L25:
        r4 = r7;
        goto L26
    L15:
        r12 = null;
        goto L17
    L8:
        if (r1 != r8.getMsgId()) goto L10;
        r9 = true;
        goto L11
    L49:
        if (r4 < 0) goto L67;
        int r20 = r4 + 1;
        r0.add(new com.yy.im.model.a(r14));
        getMvpContext().A().Df(new com.yy.hiyo.im.base.data.e(r0, ListDataState.INSERT));
        if (r20 != this.f.size()) goto L68;
        Cf(false);
        return;
    L68:
        return;
    }

    public void yf(@NotNull IMContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.s, this);
        r3.g(new c(r3, this));
    }

    public final void zf(@NotNull ImMessageDBBean r4) {
        Intrinsics.checkNotNullParameter(r4, "imMessage");
        ArrayList r0 = new ArrayList();
        r0.add(new com.yy.im.model.a(r4));
        if (pf(r4.getClientSendTime()) == false) goto L5;
        ImMsgVM r5 = getMvpContext().A();
        com.yy.hiyo.im.base.data.e r1 = new com.yy.hiyo.im.base.data.e(r0, ListDataState.UPDATE);
    L6:
        r5.Df(r1);
        return;
    L5:
        r5 = getMvpContext().A();
        r1 = new com.yy.hiyo.im.base.data.e(r0, ListDataState.ADD);
        goto L6
    }
}
