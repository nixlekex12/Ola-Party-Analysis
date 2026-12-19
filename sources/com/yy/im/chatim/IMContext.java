package com.yy.im.chatim;

import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.yy.hiyo.mvp.base.PageMvpContext;
import com.yy.im.chatim.ui.MsgWindow;
import com.yy.im.module.room.refactor.ImClickEventHandler;
import com.yy.im.module.room.refactor.game.IMGameVM;
import com.yy.im.module.room.refactor.viewmodel.CanGoOtherPageVM;
import com.yy.im.module.room.refactor.viewmodel.EmptyViewVM;
import com.yy.im.module.room.refactor.viewmodel.FriendShipVM;
import com.yy.im.module.room.refactor.viewmodel.HiidoReportVM;
import com.yy.im.module.room.refactor.viewmodel.IMPostVM;
import com.yy.im.module.room.refactor.viewmodel.ImBottomVM;
import com.yy.im.module.room.refactor.viewmodel.ImGiftVM;
import com.yy.im.module.room.refactor.viewmodel.ImGuideVM;
import com.yy.im.module.room.refactor.viewmodel.ImInputVM;
import com.yy.im.module.room.refactor.viewmodel.ImMatchVM;
import com.yy.im.module.room.refactor.viewmodel.ImMsgVM;
import com.yy.im.module.room.refactor.viewmodel.ImOfficialVM;
import com.yy.im.module.room.refactor.viewmodel.ImOutOfLineVM;
import com.yy.im.module.room.refactor.viewmodel.ImPublicScreenVM;
import com.yy.im.module.room.refactor.viewmodel.ImPushVM;
import com.yy.im.module.room.refactor.viewmodel.ImSoloShowVM;
import com.yy.im.module.room.refactor.viewmodel.ImSubscribeVM;
import com.yy.im.module.room.refactor.viewmodel.ImTeamUpVM;
import com.yy.im.module.room.refactor.viewmodel.ImUserInfoVM;
import com.yy.im.module.room.refactor.viewmodel.InChatRoomVM;
import com.yy.im.module.room.refactor.viewmodel.RecordVM;
import com.yy.im.module.room.refactor.viewmodel.UserProfileUpdateVM;
import com.yy.im.module.room.refactor.viewmodel.UserProfileVM;
import com.yy.im.module.room.refactor.viewmodel.WemeetVM;
import com.yy.im.module.room.refactor.viewmodel.top.ImTopBarVM;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class IMContext extends PageMvpContext {

    @NotNull
    private final kotlin.j A;

    @NotNull
    private final kotlin.j B;

    @NotNull
    private final kotlin.j C;

    @NotNull
    private final kotlin.j D;

    @NotNull
    private final kotlin.j E;

    @NotNull
    private final kotlin.j F;

    @NotNull
    private final kotlin.j G;

    @NotNull
    private final kotlin.j H;

    @NotNull
    private final kotlin.j I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private final kotlin.j f1009J;

    @NotNull
    private final kotlin.j K;

    @NotNull
    private final kotlin.j L;

    @NotNull
    private final kotlin.j M;

    @NotNull
    private final kotlin.j N;

    @NotNull
    private final kotlin.j O;

    @NotNull
    private final kotlin.j P;

    @NotNull
    private final kotlin.j Q;

    @NotNull
    private final kotlin.j R;

    @NotNull
    private final kotlin.j S;

    @NotNull
    private final kotlin.j T;

    @NotNull
    private final com.yy.framework.core.k l;

    @NotNull
    private final com.yy.im.chatim.ui.c m;

    @NotNull
    private final com.yy.im.module.room.lifecycle.a n;

    @Nullable
    private com.yy.framework.core.ui.dialog.frame.h o;

    @Nullable
    private MsgWindow p;
    public com.yy.im.chatim.data.a q;

    @NotNull
    private final List<com.yy.im.module.room.refactor.callback.b> r;

    @Nullable
    private a s;

    @NotNull
    private final kotlin.j t;

    @NotNull
    private final kotlin.j u;

    @NotNull
    private final kotlin.j v;

    @NotNull
    private final kotlin.j w;

    @NotNull
    private final kotlin.j x;

    @NotNull
    private final kotlin.j y;

    @NotNull
    private final kotlin.j z;

    @SourceDebugExtension
    public static final class a extends com.yy.appbase.util.n.a {

        @Nullable
        private WeakReference<IMContext> k;

        public a(@Nullable IMContext r1) {
            if (r1 == null) goto L4;
            MsgWindow r2 = r1.P();
        L5:
            super(r2);
            return;
        L4:
            r2 = null;
            goto L5
        }

        @Override // com.yy.appbase.util.n.a
        public void d(boolean r3, int r4) {
            WeakReference<IMContext> r0 = this.k;
            if (r0 != null) goto L5;
            return;
        L5:
            Intrinsics.e(r0);
            IMContext r1 = r0.get();
            if (r1 == null) goto L13;
            List<com.yy.im.module.room.refactor.callback.b> r2 = r1.K();
            if (r2 == null) goto L15;
            Iterator<T> r5 = r2.iterator();
        L11:
            if (r5.hasNext() == false) goto L16;
            ((com.yy.im.module.room.refactor.callback.b) r5.next()).a(r3, r4);
            goto L11
        L16:
            return;
        L15:
            return;
        }

        public final void g(@Nullable IMContext r2) {
            if (r2 != null) goto L4;
            this.k = null;
            return;
        L4:
            this.k = new WeakReference(r2);
        }
    }

    public IMContext(@NotNull com.yy.framework.core.k r3, @NotNull com.yy.im.chatim.ui.c r4, @NotNull com.yy.im.module.room.lifecycle.a r5, @Nullable com.yy.framework.core.ui.dialog.frame.h r6) {
        Intrinsics.checkNotNullParameter(r3, "controller");
        Intrinsics.checkNotNullParameter(r4, "callback");
        Intrinsics.checkNotNullParameter(r5, "mImLifeEventDispatcher");
        FragmentActivity r0 = r3.getActivity();
        Intrinsics.checkNotNullExpressionValue(r0, "controller.activity");
        super(r0, "IM");
        this.l = r3;
        this.m = r4;
        this.n = r5;
        this.o = r6;
        this.r = new ArrayList();
        this.t = kotlin.k.b(new IMContext$imClickEventVM$2(this));
        this.u = kotlin.k.b(new IMContext$friendShipVM$2(this));
        this.v = kotlin.k.b(new IMContext$gameVM$2(this));
        this.w = kotlin.k.b(new IMContext$canGoOtherPageVM$2(this));
        this.x = kotlin.k.b(new IMContext$imGuideVM$2(this));
        this.y = kotlin.k.b(new IMContext$imOutOfLineVM$2(this));
        this.z = kotlin.k.b(new IMContext$hiidoReportVM$2(this));
        this.A = kotlin.k.b(new IMContext$imTopBarVM$2(this));
        this.B = kotlin.k.b(new IMContext$postVM$2(this));
        this.C = kotlin.k.b(new IMContext$imBottomVM$2(this));
        this.D = kotlin.k.b(new IMContext$imInputVm$2(this));
        this.E = kotlin.k.b(new IMContext$imPublicScreenVM$2(this));
        this.F = kotlin.k.b(new IMContext$imGiftVM$2(this));
        this.G = kotlin.k.b(new IMContext$inChatRoomVM$2(this));
        this.H = kotlin.k.b(new IMContext$imUserInfoVM$2(this));
        this.I = kotlin.k.b(new IMContext$imSubscribeVM$2(this));
        this.f1009J = kotlin.k.b(new IMContext$emptyViewVM$2(this));
        this.K = kotlin.k.b(new IMContext$recordVM$2(this));
        this.L = kotlin.k.b(new IMContext$imMsgVm$2(this));
        this.M = kotlin.k.b(new IMContext$pushVM$2(this));
        this.N = kotlin.k.b(new IMContext$wemeetVM$2(this));
        this.O = kotlin.k.b(new IMContext$userProfileVM$2(this));
        this.P = kotlin.k.b(new IMContext$userProfileUpdateVM$2(this));
        this.Q = kotlin.k.b(new IMContext$teamUpVM$2(this));
        this.R = kotlin.k.b(new IMContext$officialVM$2(this));
        this.S = kotlin.k.b(new IMContext$soloShowVM$2(this));
        this.T = kotlin.k.b(new IMContext$imMatchVM$2(this));
    }

    @NotNull
    public final ImMsgVM A() {
        return (ImMsgVM) this.L.getValue();
    }

    @NotNull
    public final ImOutOfLineVM C() {
        return (ImOutOfLineVM) this.y.getValue();
    }

    @NotNull
    public final ImPublicScreenVM D() {
        return (ImPublicScreenVM) this.E.getValue();
    }

    @NotNull
    public final ImSubscribeVM E() {
        return (ImSubscribeVM) this.I.getValue();
    }

    @NotNull
    public final ImTopBarVM G() {
        return (ImTopBarVM) this.A.getValue();
    }

    @NotNull
    public final ImUserInfoVM I() {
        return (ImUserInfoVM) this.H.getValue();
    }

    @NotNull
    public final InChatRoomVM J() {
        return (InChatRoomVM) this.G.getValue();
    }

    @NotNull
    public final List<com.yy.im.module.room.refactor.callback.b> K() {
        return this.r;
    }

    @Nullable
    public final com.yy.framework.core.ui.dialog.frame.h M() {
        return this.o;
    }

    @NotNull
    public final com.yy.im.module.room.lifecycle.a N() {
        return this.n;
    }

    @Nullable
    public final MsgWindow P() {
        return this.p;
    }

    @NotNull
    public final com.yy.im.chatim.data.a Q() {
        com.yy.im.chatim.data.a r0 = this.q;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mMsgBundle");
        return null;
    }

    @NotNull
    public final ImOfficialVM R() {
        return (ImOfficialVM) this.R.getValue();
    }

    @NotNull
    public final IMPostVM T() {
        return (IMPostVM) this.B.getValue();
    }

    @NotNull
    public final ImPushVM U() {
        return (ImPushVM) this.M.getValue();
    }

    @NotNull
    public final RecordVM X() {
        return (RecordVM) this.K.getValue();
    }

    @NotNull
    public final ImSoloShowVM Y() {
        return (ImSoloShowVM) this.S.getValue();
    }

    @NotNull
    public final ImTeamUpVM Z() {
        return (ImTeamUpVM) this.Q.getValue();
    }

    @Nullable
    public final MotionEvent a0() {
        MsgWindow r0 = this.p;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getTouchEvent();
    }

    @NotNull
    public final UserProfileUpdateVM c0() {
        return (UserProfileUpdateVM) this.P.getValue();
    }

    public final void g(@NotNull com.yy.im.module.room.refactor.callback.b r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        this.r.add(r2);
    }

    @NotNull
    public final UserProfileVM g0() {
        return (UserProfileVM) this.O.getValue();
    }

    @Nullable
    public final com.yy.framework.core.m getEnv() {
        return this.l.getEnvironment();
    }

    @Nullable
    public final ViewGroup h() {
        MsgWindow r0 = this.p;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getBaseLayer();
    }

    @NotNull
    public final WemeetVM h0() {
        return (WemeetVM) this.N.getValue();
    }

    @NotNull
    public final com.yy.im.chatim.ui.c i() {
        return this.m;
    }

    @Nullable
    public final Integer j0() {
        MsgWindow r0 = this.p;
        if (r0 != null) goto L7;
        return null;
    L7:
        return Integer.valueOf(r0.getWindowType());
    }

    @NotNull
    public final CanGoOtherPageVM k() {
        return (CanGoOtherPageVM) this.w.getValue();
    }

    @NotNull
    public final com.yy.framework.core.k l() {
        return this.l;
    }

    public final void l0(@NotNull MsgWindow r2) {
        Intrinsics.checkNotNullParameter(r2, "window");
        this.p = r2;
        a r3 = new a(this);
        this.s = r3;
        r3.g(this);
        com.yy.appbase.util.n.d(this.p, this.s);
    }

    @Nullable
    public final MsgWindow m() {
        return this.p;
    }

    public final void m0() {
        com.yy.appbase.util.n.c(this.p, this.s);
    }

    @NotNull
    public final EmptyViewVM n() {
        return (EmptyViewVM) this.f1009J.getValue();
    }

    @NotNull
    public final FriendShipVM o() {
        return (FriendShipVM) this.u.getValue();
    }

    public final void o0(@NotNull com.yy.im.chatim.data.a r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.q = r2;
    }

    @Override // com.yy.hiyo.mvp.base.PageMvpContext, com.yy.hiyo.mvp.base.h
    public void onDestroy() {
        com.yy.appbase.util.n.c(this.p, this.s);
        this.r.clear();
        this.p = null;
        a r1 = this.s;
        if (r1 == null) goto L5;
        r1.g(null);
    L5:
        this.s = null;
        super.onDestroy();
        this.o = null;
    }

    public final void onResume() {
        com.yy.appbase.util.n.d(this.p, this.s);
    }

    @NotNull
    public final IMGameVM p() {
        return (IMGameVM) this.v.getValue();
    }

    @NotNull
    public final HiidoReportVM r() {
        return (HiidoReportVM) this.z.getValue();
    }

    @NotNull
    public final ImBottomVM t() {
        return (ImBottomVM) this.C.getValue();
    }

    @NotNull
    public final ImClickEventHandler u() {
        return (ImClickEventHandler) this.t.getValue();
    }

    @NotNull
    public final ImGiftVM v() {
        return (ImGiftVM) this.F.getValue();
    }

    @NotNull
    public final ImGuideVM w() {
        return (ImGuideVM) this.x.getValue();
    }

    @NotNull
    public final ImInputVM y() {
        return (ImInputVM) this.D.getValue();
    }

    @NotNull
    public final ImMatchVM z() {
        return (ImMatchVM) this.T.getValue();
    }
}
