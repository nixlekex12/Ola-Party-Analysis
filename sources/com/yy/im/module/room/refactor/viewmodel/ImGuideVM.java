package com.yy.im.module.room.refactor.viewmodel;

import android.os.Bundle;
import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.utils.x0;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.im.base.ImRecommendGameInfoManager;
import com.yy.hiyo.im.base.data.ListDataState;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import com.yy.im.module.room.WhoHasSeenMeGuideStep;
import com.yy.im.module.room.ai.AiPresenter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImGuideVM extends IMViewModel implements com.yy.framework.core.t {

    @NotNull
    public static final a q = null;

    @NotNull
    private final kotlin.j f;

    @NotNull
    private final Runnable g;
    private boolean h;

    @NotNull
    private final kotlin.j i;
    private boolean j;
    private boolean k;
    private boolean l;

    @NotNull
    private final kotlin.j m;

    @NotNull
    private final kotlin.j n;

    @NotNull
    private final kotlin.j o;

    @Nullable
    private com.yy.hiyo.im.base.data.c p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements com.yy.im.chatim.d {
        final /* synthetic */ ImGuideVM a;

        b(ImGuideVM r1) {
            this.a = r1;
        }

        @Override // com.yy.im.chatim.d
        public void a(@NotNull List<com.yy.hiyo.im.base.data.c> r1, @NotNull com.yy.hiyo.im.base.data.c r2) {
            com.yy.im.chatim.d.a.a(this, r1, r2);
        }

        @Override // com.yy.im.chatim.d
        public void b(@NotNull List<com.yy.hiyo.im.base.data.c> r7, boolean r8) {
            Intrinsics.checkNotNullParameter(r7, "imList");
            ImGuideVM r0 = this.a;
            Iterator<T> r1 = r7.iterator();
        L3:
            boolean r3 = true;
            if (r1.hasNext() == false) goto L25;
            com.yy.hiyo.im.base.data.c r2 = (com.yy.hiyo.im.base.data.c) r1.next();
            ImMessageDBBean r5 = r2.a();
            if (r5 != null) goto L8;
        L10:
            boolean r6 = false;
        L11:
            if (r6 == false) goto L3;
            ImMessageDBBean r9 = r2.a();
            if (r9 != null) goto L15;
        L17:
            r3 = false;
        L18:
            if (r3 == false) goto L3;
            ImMessageDBBean r4 = r2.a();
            if (r4 == null) goto L22;
            int r10 = r4.getBindType();
        L23:
            if (r10 <= 0) goto L3;
            r0.Df();
            ImGuideVM.jf(r0, r2);
            goto L3
        L22:
            r10 = -1;
            goto L23
        L15:
            if (r9.isSendByMe() == true) goto L17;
        L8:
            if (r5.getMsgType() != 0) goto L10;
            r6 = true;
            goto L11
        L25:
            ImGuideVM.ef(this.a, r7);
            Object r11 = null;
            if (r8 == false) goto L41;
            ImGuideVM.ff(this.a, r7);
            if (this.a.vf() == true) goto L41;
            ImGuideVM r12 = this.a;
            Iterator<T> r13 = r7.iterator();
        L31:
            if (r13.hasNext() == false) goto L35;
            Object r14 = r13.next();
            if (ImGuideVM.hf(r12, ((com.yy.hiyo.im.base.data.c) r14).a()) == false) goto L31;
        L36:
            if (r14 == null) goto L38;
            boolean r15 = true;
        L39:
            r12.Jf(r15);
            goto L41
        L38:
            r15 = false;
            goto L39
        L35:
            r14 = null;
        L41:
            if (this.a.wf() == true) goto L52;
            ImGuideVM r16 = this.a;
            Iterator<T> r17 = r7.iterator();
        L44:
            if (r17.hasNext() == false) goto L48;
            Object r18 = r17.next();
            if (ImGuideVM.m813if(r16, ((com.yy.hiyo.im.base.data.c) r18).a()) == false) goto L44;
            r11 = r18;
        L48:
            if (r11 != null) goto L51;
            r3 = false;
        L51:
            r16.Kf(r3);
        L52:
            ImGuideVM.mf(this.a);
            ImGuideVM.lf(this.a);
        }
    }

    @SourceDebugExtension
    public static final class c implements Runnable {
        final /* synthetic */ ImGuideVM a;

        public c(ImGuideVM r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.getMvpContext().Q().o() != 21) goto L5;
            ImGuideVM.gf(this.a);
            ImGuideVM.kf(this.a, true);
            return;
        L5:
            this.a.getMvpContext().y().Ff(this.a.getMvpContext().Q().u());
        }
    }

    static {
        q = new a(null);
    }

    public ImGuideVM() {
        this.f = kotlin.k.b(ImGuideVM$mAiPresenter$2.INSTANCE);
        this.g = new q(this);
        this.i = kotlin.k.b(ImGuideVM$mCacheChatMessageDataList$2.INSTANCE);
        this.l = true;
        this.m = kotlin.k.b(ImGuideVM$mCacheReceiveMessageHideList$2.INSTANCE);
        this.n = kotlin.k.b(ImGuideVM$mCacheReceiveProfileHideList$2.INSTANCE);
        this.o = kotlin.k.b(ImGuideVM$mCacheSendMessageHideList$2.INSTANCE);
    }

    private final List<com.yy.hiyo.im.base.data.c> Af() {
        return (List) this.n.getValue();
    }

    private final List<com.yy.hiyo.im.base.data.c> Bf() {
        return (List) this.o.getValue();
    }

    private final void Cf() {
        if (this.h == false) goto L5;
        return;
    L5:
        String r0 = getMvpContext().Q().g();
        int r1 = uf(r0);
        if (r1 < 0) goto L8;
        getMvpContext().Q().h0(r1);
        com.yy.im.module.room.game.c r2 = ((com.yy.im.module.room.game.b) getServiceManager().U(com.yy.im.module.room.game.b.class)).M().getEnterParams();
        r2.c(r0);
        r2.d(true);
        getMvpContext().y().Ff(getMvpContext().Q().u());
        return;
    L8:
        UserInfoKS r3 = ((com.yy.appbase.service.g0) getServiceManager().U(com.yy.appbase.service.g0.class)).u3(Ye());
        Intrinsics.checkNotNullExpressionValue(r3, "getServiceManager().getS…).getUserInfo(mTargetUid)");
        getMvpContext().A().Tf(x0.l(R.string.text_im_play_game_together, new Object[]{getMvpContext().Q().i()}), Ye(), r3.avatar, r3.nick);
        getMvpContext().r().Qf(2);
    }

    private final boolean Ef(ImMessageDBBean r7) {
        if (r7 != null) goto L6;
        return false;
    L6:
        if (Ff(r7) == true) goto L8;
    L13:
        return false;
    L8:
        if (r7.getToUserId() != Ye()) goto L10;
        return true;
    L10:
        if (r7.isSendByMe() == false) goto L13;
        return true;
    }

    private final boolean Ff(ImMessageDBBean r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5.getMsgType() != 0) goto L10;
        if (r5.getContentType() != 1) goto L10;
    L17:
        return true;
    L10:
        if (r5.getContentType() == 2) goto L17;
        if (r5.getMsgType() == 14) goto L17;
        if (r5.getMsgType() == 41) goto L17;
        if (r5.getMsgType() == 23) goto L17;
        return false;
    }

    private final boolean Gf(ImMessageDBBean r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (Ff(r6) == true) goto L8;
    L11:
        return false;
    L8:
        if (r6.getUid() != Ye()) goto L11;
        return true;
    }

    private static final void If(ImGuideVM r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.pf();
    }

    private final void Lf() {
        if (this.k == true) goto L6;
        return;
    L6:
        if ((!Af().isEmpty()) == false) goto L9;
        Of(Af());
    L9:
        if (Bf().isEmpty() == false) goto L11;
        return;
    L11:
        Iterator<T> r0 = Bf().iterator();
    L13:
        if (r0.hasNext() == false) goto L18;
        ImMessageDBBean r1 = ((com.yy.hiyo.im.base.data.c) r0.next()).a();
        if (r1 == null) goto L13;
        r1.setSameCity(false);
        goto L13
    L18:
        getMvpContext().A().Df(new com.yy.hiyo.im.base.data.e(new CopyOnWriteArrayList(Bf()), ListDataState.UPDATE));
        Bf().clear();
    }

    private final void Nf() {
        if (this.j == true) goto L6;
        return;
    L6:
        if (zf().isEmpty() == false) goto L8;
        return;
    L8:
        Of(zf());
    }

    private final void Of(List<com.yy.hiyo.im.base.data.c> r5) {
        Iterator<T> r0 = r5.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        ImMessageDBBean r1 = ((com.yy.hiyo.im.base.data.c) r0.next()).a();
        if (r1 == null) goto L4;
        r1.setPostLiked(false);
        goto L4
    L9:
        CopyOnWriteArrayList r2 = new CopyOnWriteArrayList(r5);
        getMvpContext().A().Df(new com.yy.hiyo.im.base.data.e(r2, ListDataState.UPDATE));
        r5.clear();
    }

    public static /* synthetic */ void bf(ImGuideVM r0) {
        rf(r0);
    }

    public static /* synthetic */ void cf(ImGuideVM r0) {
        If(r0);
    }

    public static /* synthetic */ void df(ImGuideVM r0, List r1) {
        qf(r0, r1);
    }

    public static final /* synthetic */ void ef(ImGuideVM r0, List r1) {
        r0.sf(r1);
    }

    public static final /* synthetic */ void ff(ImGuideVM r0, List r1) {
        r0.tf(r1);
    }

    public static final /* synthetic */ void gf(ImGuideVM r0) {
        r0.Cf();
    }

    public static final /* synthetic */ boolean hf(ImGuideVM r0, ImMessageDBBean r1) {
        return r0.Ef(r1);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public static final /* synthetic */ boolean m813if(ImGuideVM r0, ImMessageDBBean r1) {
        return r0.Gf(r1);
    }

    public static final /* synthetic */ void jf(ImGuideVM r0, com.yy.hiyo.im.base.data.c r1) {
        r0.p = r1;
    }

    public static final /* synthetic */ void kf(ImGuideVM r0, boolean r1) {
        r0.h = r1;
    }

    public static final /* synthetic */ void lf(ImGuideVM r0) {
        r0.Lf();
    }

    public static final /* synthetic */ void mf(ImGuideVM r0) {
        r0.Nf();
    }

    private final void nf(long r3) {
        if (((com.yy.appbase.service.s) getServiceManager().U(com.yy.appbase.service.s.class)).cc() == true) goto L5;
        return;
    L5:
        if (((com.yy.hiyo.relation.base.a) ServiceManagerProxy.getService(com.yy.hiyo.relation.base.a.class)).zE(r3).isFriend() == true) goto L9;
        ((com.yy.appbase.service.f0) getServiceManager().U(com.yy.appbase.service.f0.class)).aC(r3);
        return;
    }

    private static final void qf(final ImGuideVM r11, List r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        Intrinsics.checkNotNullParameter(r12, "$historyMsgs");
        if (com.yy.im.module.room.z.a.a(r11.Ye()) < WhoHasSeenMeGuideStep.THIRD_FOLLOW_GUIDE.getValue()) goto L5;
        return;
    L5:
        ArrayList r0 = new ArrayList(2);
        ArrayList r2 = new ArrayList(2);
        Iterator r13 = r12.iterator();
    L7:
        if (r13.hasNext() == false) goto L43;
        com.yy.hiyo.im.base.data.c r3 = (com.yy.hiyo.im.base.data.c) r13.next();
        ImMessageDBBean r4 = r3.a();
        boolean r5 = true;
        if (r4 != null) goto L11;
    L13:
        boolean r6 = false;
    L14:
        if (r6 == true) goto L39;
        ImMessageDBBean r7 = r3.a();
        if (r7 != null) goto L18;
    L20:
        boolean r8 = false;
    L21:
        if (r8 == true) goto L39;
        ImMessageDBBean r9 = r3.a();
        if (r9 != null) goto L25;
    L27:
        boolean r10 = false;
    L28:
        if (r10 == false) goto L30;
        r0.add(r3);
        goto L39
    L30:
        ImMessageDBBean r14 = r3.a();
        if (r14 != null) goto L33;
    L35:
        r5 = false;
    L36:
        if (r5 == false) goto L39;
        r2.add(r3);
        goto L39
    L33:
        if (r14.getUid() != r11.Ye()) goto L35;
    L25:
        if (r9.getUid() != com.yy.appbase.account.b.n()) goto L27;
        r10 = true;
        goto L28
    L18:
        if (r7.getMsgType() != 57) goto L20;
        r8 = true;
    L39:
        if (r0.size() < 2) goto L7;
        if (r2.size() < 2) goto L7;
    L11:
        if (r4.getMsgType() != 61) goto L13;
        r6 = true;
    L43:
        if (r0.size() >= 2) goto L45;
        return;
    L45:
        if (r2.size() < 2) goto L55;
        com.yy.base.taskexecutor.u.W(new r(r11));
        return;
    }

    private static final void rf(ImGuideVM r3) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        r3.getMvpContext().E().ef(x0.k(R.string.tips_who_has_seen_follow_guide));
        com.yy.im.module.room.z.a.b(r3.Ye(), WhoHasSeenMeGuideStep.THIRD_FOLLOW_GUIDE);
    }

    private final void sf(List<com.yy.hiyo.im.base.data.c> r9) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r1 = r9.iterator();
    L3:
        boolean r3 = true;
        if (r1.hasNext() == false) goto L23;
        Object r2 = r1.next();
        com.yy.hiyo.im.base.data.c r5 = (com.yy.hiyo.im.base.data.c) r2;
        ImMessageDBBean r6 = r5.a();
        if (r6 != null) goto L8;
    L10:
        boolean r7 = false;
    L11:
        if (r7 == false) goto L20;
        ImMessageDBBean r8 = r5.a();
        if (r8 != null) goto L15;
    L17:
        boolean r10 = false;
    L18:
        if (r10 == false) goto L20;
    L21:
        if (r3 == false) goto L3;
        r0.add(r2);
        goto L3
    L15:
        if (r8.isPostLiked() != true) goto L17;
        r10 = true;
    L20:
        r3 = false;
        goto L21
    L8:
        if (r6.getMsgType() != 95) goto L10;
        r7 = true;
        goto L11
    L23:
        zf().addAll(r0);
        ArrayList r4 = new ArrayList();
        Iterator<T> r11 = r9.iterator();
    L25:
        if (r11.hasNext() == false) goto L51;
        Object r12 = r11.next();
        com.yy.hiyo.im.base.data.c r13 = (com.yy.hiyo.im.base.data.c) r12;
        ImMessageDBBean r14 = r13.a();
        if (r14 != null) goto L29;
    L31:
        boolean r15 = false;
    L32:
        if (r15 == true) goto L48;
        ImMessageDBBean r16 = r13.a();
        if (r16 != null) goto L36;
    L38:
        boolean r17 = false;
    L39:
        if (r17 == false) goto L48;
        ImMessageDBBean r18 = r13.a();
        if (r18 != null) goto L43;
    L45:
        boolean r19 = false;
    L46:
        if (r19 == false) goto L48;
        boolean r20 = true;
    L49:
        if (r20 == false) goto L25;
        r4.add(r12);
        goto L25
    L43:
        if (r18.isPostLiked() != true) goto L45;
        r19 = true;
        goto L46
    L36:
        if (r16.getMsgType() != 93) goto L38;
        r17 = true;
    L48:
        r20 = false;
        goto L49
    L29:
        if (r14.isSendByMe() != true) goto L31;
        r15 = true;
        goto L32
    L51:
        Af().addAll(r4);
    }

    private final void tf(List<com.yy.hiyo.im.base.data.c> r8) {
        ArrayList r0 = new ArrayList();
        Iterator<T> r9 = r8.iterator();
    L4:
        if (r9.hasNext() == false) goto L44;
        Object r1 = r9.next();
        com.yy.hiyo.im.base.data.c r2 = (com.yy.hiyo.im.base.data.c) r1;
        ImMessageDBBean r3 = r2.a();
        boolean r4 = true;
        if (r3 != null) goto L8;
    L10:
        boolean r5 = false;
    L11:
        if (r5 == false) goto L41;
        ImMessageDBBean r6 = r2.a();
        if (r6 != null) goto L15;
    L17:
        boolean r7 = false;
    L18:
        if (r7 == false) goto L26;
        ImMessageDBBean r10 = r2.a();
        if (r10 != null) goto L22;
    L24:
        boolean r11 = false;
    L25:
        if (r11 == false) goto L26;
    L42:
        if (r4 == false) goto L4;
        r0.add(r1);
        goto L4
    L22:
        if (r10.isSameCity() != true) goto L24;
        r11 = true;
    L26:
        ImMessageDBBean r12 = r2.a();
        if (r12 != null) goto L29;
    L31:
        boolean r13 = false;
    L32:
        if (r13 == false) goto L41;
        ImMessageDBBean r14 = r2.a();
        if (r14 != null) goto L36;
    L38:
        boolean r15 = false;
    L39:
        if (r15 == false) goto L41;
    L36:
        if (r14.isSameCity() != true) goto L38;
        r15 = true;
        goto L39
    L29:
        if (r12.getMsgType() != 94) goto L31;
        r13 = true;
        goto L32
    L15:
        if (r6.getMsgType() != 93) goto L17;
        r7 = true;
    L41:
        r4 = false;
        goto L42
    L8:
        if (r3.isSendByMe() != true) goto L10;
        r5 = true;
        goto L11
    L44:
        Bf().addAll(r0);
    }

    private final int uf(String r6) {
        List<GameInfo> r0 = ImRecommendGameInfoManager.INSTANCE.getImRecommendGameInfoList(Ye());
        com.yy.im.module.room.game.partygame.a r1 = null;
        if (r0 == null) goto L12;
        Iterator<T> r2 = r0.iterator();
    L6:
        if (r2.hasNext() == false) goto L10;
        Object r3 = r2.next();
        if (Intrinsics.c(((GameInfo) r3).gid, r6) == false) goto L6;
    L11:
        GameInfo r4 = (GameInfo) r3;
    L14:
        if (r4 == null) goto L16;
        return 0;
    L16:
        List<GameInfo> r5 = ((com.yy.hiyo.game.service.i) getServiceManager().U(com.yy.hiyo.game.service.i.class)).getIMGameInfoList();
        if (r5 == null) goto L26;
        Iterator<T> r7 = r5.iterator();
    L20:
        if (r7.hasNext() == false) goto L24;
        Object r8 = r7.next();
        if (Intrinsics.c(((GameInfo) r8).gid, r6) == false) goto L20;
    L25:
        GameInfo r9 = (GameInfo) r8;
    L27:
        if (r9 == null) goto L29;
        return 0;
    L29:
        com.yy.im.module.room.game.b r10 = (com.yy.im.module.room.game.b) getServiceManager().U(com.yy.im.module.room.game.b.class);
        if (r10.vs() == false) goto L41;
        Iterator<com.yy.im.module.room.game.partygame.a> r11 = r10.M().getPartyGameList().iterator();
    L33:
        if (r11.hasNext() == false) goto L38;
        com.yy.im.module.room.game.partygame.a r12 = r11.next();
        if (Intrinsics.c(r12.b(), r6) == false) goto L33;
        r1 = r12;
    L38:
        if (r1 == null) goto L52;
        return 1;
    L52:
        return -1;
    L41:
        return -1;
    L24:
        r8 = null;
        goto L25
    L26:
        r9 = null;
        goto L27
    L10:
        r3 = null;
        goto L11
    L12:
        r4 = null;
        goto L14
    }

    private final AiPresenter xf() {
        return (AiPresenter) this.f.getValue();
    }

    private final List<com.yy.im.model.a> yf() {
        return (List) this.i.getValue();
    }

    private final List<com.yy.hiyo.im.base.data.c> zf() {
        return (List) this.m.getValue();
    }

    public final void Df() {
        com.yy.hiyo.im.base.data.c r0 = this.p;
        if (r0 == null) goto L5;
        ImMessageDBBean r1 = r0.a();
    L6:
        if (r1 == null) goto L10;
        r1.setBindType(-1);
    L10:
        if (this.p == null) goto L13;
        ImMsgVM r2 = getMvpContext().A();
        com.yy.hiyo.im.base.data.c r4 = this.p;
        Intrinsics.e(r4);
        r2.Df(new com.yy.hiyo.im.base.data.e(kotlin.collections.r.r(new com.yy.hiyo.im.base.data.c[]{r4}), ListDataState.UPDATE));
        return;
    L13:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public void Hf(@NotNull IMContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        com.yy.framework.core.z.i().p(com.yy.hiyo.im.q.f, this);
        r3.A().sf(new b(this));
    }

    public final void Jf(boolean r1) {
        this.j = r1;
    }

    public final void Kf(boolean r1) {
        this.k = r1;
    }

    public final void Mf(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, "gid");
        int r0 = uf(r3);
        if (r0 < 0) goto L6;
        getMvpContext().Q().h0(r0);
        com.yy.im.module.room.game.c r1 = ((com.yy.im.module.room.game.b) getServiceManager().U(com.yy.im.module.room.game.b.class)).M().getEnterParams();
        r1.c(r3);
        r1.d(true);
        getMvpContext().y().Ff(2);
        return;
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable com.yy.framework.core.y r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.a != com.yy.hiyo.im.q.f) goto L12;
        Object r4 = r3.b;
        if ((r4 instanceof ImMessageDBBean) == false) goto L13;
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.data.ImMessageDBBean");
        if (Ef((ImMessageDBBean) r4) == false) goto L14;
        this.j = true;
        Nf();
        return;
    L14:
        return;
    L13:
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        yf().clear();
        com.yy.base.taskexecutor.u.Z(this.g);
        super.onDestroy();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        Hf((IMContext) r1);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        com.yy.base.taskexecutor.u.X(this.g, 3000);
        nf(Ye());
        if (getMvpContext().Q().z() == false) goto L5;
        xf().q(Ye(), getMvpContext().N());
    L5:
        Message r0 = new Message();
        r0.what = com.yy.appbase.growth.l.c0;
        Bundle r1 = new Bundle();
        r1.putLong("target_uid", Ye());
        r0.setData(r1);
        r0.obj = getMvpContext().N();
        com.yy.framework.core.v.r().v(r0);
        com.yy.im.module.room.ai.c.c(getMvpContext().Q(), getMvpContext().getEnv());
        com.yy.base.taskexecutor.u.X(new c(this), 300);
        if (this.l == false) goto L9;
        this.l = false;
        return;
    }

    public final void pf() {
        if (getMvpContext().Q().o() == 12) goto L6;
        return;
    L6:
        if (com.yy.im.module.room.z.a.a(Ye()) < WhoHasSeenMeGuideStep.THIRD_FOLLOW_GUIDE.getValue()) goto L8;
        return;
    L8:
        final List<com.yy.hiyo.im.base.data.c> r0 = getMvpContext().D().lf();
        com.yy.base.taskexecutor.u.q(new p(this, r0));
    }

    public final boolean vf() {
        return this.j;
    }

    public final boolean wf() {
        return this.k;
    }
}
