package com.yy.im.module.room.refactor.viewmodel;

import android.util.Pair;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.kvo.HeadFrameType;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.m2;
import com.yy.appbase.unifyconfig.config.n2;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.utils.x0;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import com.yy.im.chatim.ui.MsgWindow;
import com.yy.im.module.room.widget.AiFreeView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.money.api.aipack.AIStatus;
import net.ihago.money.api.aipack.GetUserAIDetailRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImUserInfoVM extends IMViewModel {

    @NotNull
    public static final a l = null;

    @Nullable
    private String f;

    @Nullable
    private UserInfoKS g;

    @Nullable
    private UserInfoKS h;

    @NotNull
    private final HeadFrameType i;
    private int j;

    @NotNull
    private final Runnable k;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b extends com.yy.appbase.callback.a<GetUserAIDetailRes> {
        final /* synthetic */ ImUserInfoVM a;

        b(ImUserInfoVM r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((GetUserAIDetailRes) r1, r2);
        }

        public void a(@NotNull GetUserAIDetailRes r2, @NotNull Object... r3) {
            Intrinsics.checkNotNullParameter(r2, "res");
            Intrinsics.checkNotNullParameter(r3, "ext");
            Integer r4 = r2.ai_info.ai_status;
            int r0 = AIStatus.AI_STATUS_EFFECTING.getValue();
            if (r4 != null) goto L6;
        L7:
            ImUserInfoVM.cf(this.a, r2);
            return;
        L6:
            if (r4.intValue() != r0) goto L7;
        }
    }

    public static final class c implements com.yy.appbase.service.j0 {
        final /* synthetic */ ImUserInfoVM a;

        c(ImUserInfoVM r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.j0
        public void n(@NotNull List<Integer> r3) {
            Intrinsics.checkNotNullParameter(r3, "list");
            if ((!r3.isEmpty()) == false) goto L6;
            ImUserInfoVM.ef(this.a).setValue("headFrameType", r3.get(0));
            return;
        }
    }

    public static final class d implements com.yy.appbase.service.callback.t {
        final /* synthetic */ ImUserInfoVM a;

        d(ImUserInfoVM r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(long r0) {
            d(r0);
        }

        private static final void d(long r4) {
            if (r4 != (-1)) goto L5;
            int r5 = R.string.check_network_and_retry;
        L6:
            com.yy.appbase.ui.toast.h.c(x0.k(r5), 0);
            return;
        L5:
            r5 = R.string.data_error;
            goto L6
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, final long r4) {
            ImUserInfoVM r0 = this.a;
            ImUserInfoVM.gf(r0, ImUserInfoVM.df(r0) + 1);
            if (ImUserInfoVM.df(r0) >= 3) goto L5;
            com.yy.base.taskexecutor.u.Z(ImUserInfoVM.ff(this.a));
            com.yy.base.taskexecutor.u.r(ImUserInfoVM.ff(this.a), 3000);
            return;
        L5:
            com.yy.base.taskexecutor.u.W(new q0(r4));
            com.yy.base.logger.m.d("IMViewModel", "initUserInfo onError message:" + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "list");
            ImUserInfoVM.hf(this.a, r2);
        }
    }

    static {
        l = new a(null);
    }

    public ImUserInfoVM() {
        this.i = new HeadFrameType();
        this.k = new p0(this);
    }

    public static /* synthetic */ void bf(ImUserInfoVM r0) {
        vf(r0);
    }

    public static final /* synthetic */ void cf(ImUserInfoVM r0, GetUserAIDetailRes r1) {
        r0.jf(r1);
    }

    public static final /* synthetic */ int df(ImUserInfoVM r0) {
        return r0.j;
    }

    public static final /* synthetic */ HeadFrameType ef(ImUserInfoVM r0) {
        return r0.i;
    }

    public static final /* synthetic */ Runnable ff(ImUserInfoVM r0) {
        return r0.k;
    }

    public static final /* synthetic */ void gf(ImUserInfoVM r0, int r1) {
        r0.j = r1;
    }

    public static final /* synthetic */ void hf(ImUserInfoVM r0, List r1) {
        r0.uf(r1);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m821if() {
        ((com.yy.hiyo.wallet.base.ai.a) ServiceManagerProxy.getService(com.yy.hiyo.wallet.base.ai.a.class)).Kv(new b(this));
    }

    private final void jf(GetUserAIDetailRes r7) {
        Integer r0 = r7.ai_info.ai_status;
        int r1 = AIStatus.AI_STATUS_EFFECTING.getValue();
        if (r0 != null) goto L6;
    L7:
        Long r2 = r7.chat_info.total;
        Intrinsics.checkNotNullExpressionValue(r2, "res.chat_info.total");
        if (r2.longValue() <= 0) goto L12;
        Long r8 = r7.chat_info.total;
        Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r9 = com.yy.hiyo.im.n.a.b(Ye(), String.valueOf(r8), 24, false);
        getMvpContext().A().nf(new com.yy.im.model.a((ImMessageDBBean) r9.second), false);
        return;
    L12:
        return;
    L6:
        if (r0.intValue() != r1) goto L7;
    }

    private final void kf() {
        ((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).at(Ye(), new c(this));
    }

    private final void sf(UserInfoKS r7, UserInfoKS r8) {
        this.g = r7;
        this.h = r8;
        StringBuilder r0 = new StringBuilder();
        r0.append("onUserInfoUpdate uid:");
        Boolean r1 = null;
        if (r8 == null) goto L5;
        Long r2 = Long.valueOf(r8.uid);
    L6:
        r0.append(r2);
        r0.append(" isMt:");
        if (r8 == null) goto L9;
        r1 = Boolean.valueOf(com.yy.appbase.extensions.f.d(r8));
    L9:
        r0.append(r1);
        boolean r3 = false;
        com.yy.base.logger.m.l("IMViewModel", r0.toString(), new Object[0]);
        com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.CIM_AI_SEND_LIMIT);
        if ((r4 instanceof n2) == false) goto L19;
        n2 r5 = (n2) r4;
        m2 r6 = r5.a();
        if (r6 == null) goto L14;
        boolean r9 = r6.a();
    L15:
        m2 r10 = r5.a();
        if (r10 == null) goto L18;
        boolean r11 = r10.b();
    L20:
        ImInputVM r12 = getMvpContext().y();
        if (r9 == false) goto L28;
        if (r8 == null) goto L24;
        boolean r13 = com.yy.appbase.extensions.f.b(r8);
    L25:
        if (r13 == false) goto L28;
        boolean r14 = false;
    L29:
        if (r11 == false) goto L36;
        if (r8 == null) goto L32;
        boolean r15 = com.yy.appbase.extensions.f.b(r8);
    L33:
        if (r15 == false) goto L36;
        boolean r16 = false;
    L37:
        if (r8 == null) goto L39;
        boolean r17 = com.yy.appbase.extensions.f.b(r8);
    L40:
        r12.Mf(r14, r16, r17);
        getMvpContext().G().Rf();
        ImInputVM r18 = getMvpContext().y();
        if (r8 == null) goto L43;
        boolean r19 = com.yy.appbase.extensions.f.b(r8);
    L44:
        r18.Kf(r19);
        ImInputVM r20 = getMvpContext().y();
        if (r8 == null) goto L47;
        boolean r21 = com.yy.appbase.extensions.f.d(r8);
    L48:
        if (r21 == true) goto L57;
        if (r8 == null) goto L51;
        boolean r22 = com.yy.appbase.extensions.f.b(r8);
    L52:
        if (r22 == true) goto L57;
        if (getMvpContext().Q().A() == true) goto L57;
        boolean r23 = false;
    L58:
        r20.Lf(r23);
        getMvpContext().C().uf(r7, r8);
        if (r8 == null) goto L61;
        getMvpContext().G().zf(r8);
    L61:
        if (r8 != null) goto L63;
    L65:
        if (r3 == false) goto L72;
        m821if();
        MsgWindow r24 = getMvpContext().P();
        if (r24 == null) goto L73;
        AiFreeView r25 = (AiFreeView) r24.findViewById(R.id.aiFreeView);
        if (r25 == null) goto L74;
        r25.b(Ye());
        return;
    L74:
        return;
    L73:
        return;
    L72:
        return;
    L63:
        if (com.yy.appbase.extensions.f.b(r8) != true) goto L65;
        r3 = true;
        goto L65
    L51:
        r22 = false;
    L57:
        r23 = true;
        goto L58
    L47:
        r21 = false;
        goto L48
    L43:
        r19 = false;
        goto L44
    L39:
        r17 = false;
        goto L40
    L32:
        r15 = false;
    L36:
        r16 = true;
        goto L37
    L24:
        r13 = false;
    L28:
        r14 = true;
        goto L29
    L18:
        r11 = true;
        goto L20
    L14:
        r9 = true;
        goto L15
    L19:
        r11 = true;
        r9 = true;
        goto L20
    L5:
        r2 = null;
        goto L6
    }

    private final void uf(List<? extends UserInfoKS> r12) {
        if (r12 != null) goto L6;
        com.yy.base.logger.m.d("IMViewModel", "initUserInfo onUISuccess null", new Object[0]);
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.data_error), 0);
        return;
    L6:
        Iterator<? extends UserInfoKS> r13 = r12.iterator();
        UserInfoKS r2 = null;
        UserInfoKS r3 = null;
    L8:
        if (r13.hasNext() == false) goto L15;
        UserInfoKS r4 = r13.next();
        com.yy.base.logger.m.l("NewUserPathController", "setuserinfo uid: %s, shadowUid: %s", new Object[]{Long.valueOf(r4.uid), Long.valueOf(r4.shadowUid)});
        if (r4.uid == com.yy.appbase.account.b.n()) goto L11;
        if (r4.uid != Ye()) goto L8;
        com.yy.base.logger.m.l("IMViewModel", "IM房间获取到对方的信息:" + r4.nick + ", avatar:" + r4.avatar, new Object[0]);
        r3 = r4;
        goto L8
    L11:
        com.yy.base.logger.m.l("IMViewModel", "IM房间获取到自己的信息:" + r4.nick + ", avatar:" + r4.avatar, new Object[0]);
        r2 = r4;
        goto L8
    L15:
        sf(r2, r3);
    }

    private static final void vf(ImUserInfoVM r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.qf();
    }

    @NotNull
    public final HeadFrameType lf() {
        return this.i;
    }

    @Nullable
    public final String mf() {
        return this.f;
    }

    @Nullable
    public final UserInfoKS nf() {
        return this.g;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.base.taskexecutor.u.Z(this.k);
        com.yy.base.event.kvo.a.e(this.i, this);
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        rf((IMContext) r1);
    }

    @KvoMethodAnnotation(name = "headFrameType", sourceClass = HeadFrameType.class)
    public final void onOtherHeadFrameTypeUpdate(@NotNull com.yy.base.event.kvo.b r3) {
        Intrinsics.checkNotNullParameter(r3, "event");
        com.yy.base.event.kvo.e r4 = r3.t();
        Intrinsics.f(r4, "null cannot be cast to non-null type com.yy.appbase.kvo.HeadFrameType");
        int r5 = (int) ((HeadFrameType) r4).headFrameType;
        this.f = ((com.yy.appbase.service.t) getServiceManager().U(com.yy.appbase.service.t.class)).JD(r5);
        getMvpContext().G().yf(this.f);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        kf();
    }

    @Nullable
    public final UserInfoKS pf() {
        return this.h;
    }

    public final void qf() {
        ArrayList r0 = new ArrayList(2);
        r0.add(Long.valueOf(com.yy.appbase.account.b.n()));
        r0.add(Long.valueOf(Ye()));
        tf(r0, new d(this));
    }

    public void rf(@NotNull IMContext r2) {
        Intrinsics.checkNotNullParameter(r2, "mvpContext");
        super.onInit(r2);
        com.yy.base.event.kvo.a.a(this.i, this, "onOtherHeadFrameTypeUpdate");
        qf();
    }

    public final void tf(@Nullable List<Long> r2, @Nullable com.yy.appbase.service.callback.t r3) {
        com.yy.appbase.service.g0 r0 = (com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class);
        if (r2 != null) goto L5;
        r2 = kotlin.collections.r.m();
    L5:
        r0.O6(r2, r3);
    }
}
