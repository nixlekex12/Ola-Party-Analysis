package com.yy.im.module.room.refactor.viewmodel;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.q2;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.hiyo.im.base.data.ListDataState;
import com.yy.im.chatim.IMContext;
import com.yy.im.chatim.IMViewModel;
import ikxd.msg.MsgTag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.inform.srv.mgr.PunishType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class ImMsgVM extends IMViewModel implements com.yy.framework.core.t {

    @NotNull
    public static final a p = null;

    @NotNull
    private final List<String> f;
    private boolean g;

    @NotNull
    private final kotlin.j h;

    @NotNull
    private final androidx.lifecycle.t<com.yy.hiyo.im.base.data.e> i;

    @NotNull
    private final List<Pair<com.yy.hiyo.im.base.data.c, Boolean>> j;

    @NotNull
    private final List<com.yy.im.chatim.d> k;

    @NotNull
    private final List<Integer> l;

    @NotNull
    private final kotlin.j m;
    private boolean n;

    @NotNull
    private final kotlin.j o;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ImMsgVM a;
        final /* synthetic */ List b;

        public b(ImMsgVM r1, List r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            ImMsgVM.kf(this.a).q(new com.yy.hiyo.im.base.data.e(this.b, ListDataState.ADD));
        }
    }

    static {
        p = new a(null);
    }

    public ImMsgVM() {
        this.f = new ArrayList();
        this.g = true;
        this.h = kotlin.k.b(ImMsgVM$messageMyBox$2.INSTANCE);
        this.i = new androidx.lifecycle.t();
        this.j = new ArrayList();
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.m = kotlin.k.b(new ImMsgVM$imMsgParseDispatch$2(this));
        this.o = kotlin.k.b(ImMsgVM$recyAiMsgLoadingList$2.INSTANCE);
    }

    private final int Af(int r3) {
        if (r3 != 0) goto L5;
        return 3;
    L5:
        if (r3 != 1) goto L7;
        return 7;
    L7:
        if (r3 == 2) goto L11;
        if (r3 == 3) goto L10;
        return 0;
    L10:
        return 9;
    L11:
        return 8;
    }

    private final com.yy.appbase.data.j<ImMessageDBBean> Bf() {
        return (com.yy.appbase.data.j) this.h.getValue();
    }

    private final List<com.yy.im.model.a> Cf() {
        return (List) this.o.getValue();
    }

    private final void Ff(List<Integer> r2) {
        getMvpContext().z().bf(r2);
    }

    private final void Gf(final String r3, final boolean r4) {
        com.yy.appbase.data.j<ImMessageDBBean> r0 = Bf();
        if (r0 == null) goto L6;
        r0.F(new x(this, r3, r4));
    L6:
        if (Bf() != null) goto L9;
        com.yy.base.logger.m.d("ChatModel", "queryMsgDB error !! messageMyBox is null init " + r4 + " sessionId " + r3, new Object[0]);
        return;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.ArrayList, java.util.Collection] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    private static final void Hf(final ImMsgVM r6, final String r7, final boolean r8, final ArrayList r9) {
        Intrinsics.checkNotNullParameter(r6, "this$0");
        Intrinsics.checkNotNullParameter(r7, "$sessionId");
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.u, r9));
        if (r9 != 0) goto L5;
        return;
    L5:
        if (r9.size() >= 0) goto L8;
        return;
    L8:
        if (r6.getMvpContext().g0().cf() == false) goto L23;
        r9 = kotlin.collections.r.X0(r9);
        Iterator r0 = r9.iterator();
        int r2 = 0;
    L11:
        if (r0.hasNext() == false) goto L19;
        if (((ImMessageDBBean) r0.next()).getMsgType() != 70) goto L15;
        boolean r3 = true;
    L16:
        if (r3 == true) goto L20;
        r2 = r2 + 1;
    L20:
        if (r2 == (-1)) goto L23;
        if (r2 == 0) goto L23;
        r9.add(0, r9.remove(r2));
        goto L23
    L15:
        r3 = false;
        goto L16
    L19:
        r2 = -1;
    L23:
        com.yy.base.taskexecutor.u.W(new c0(r6, r9, r7, r8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void If(ImMsgVM r3, List r4, String r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r3, "this$0");
        Intrinsics.checkNotNullParameter(r4, "$msgHistories");
        Intrinsics.checkNotNullParameter(r5, "$sessionId");
        List<com.yy.hiyo.im.base.data.c> r7 = r3.Jf(r4, r5, r6);
        if ((!r3.j.isEmpty()) == false) goto L13;
        Iterator<T> r8 = r3.j.iterator();
    L6:
        if (r8.hasNext() == false) goto L12;
        Pair r1 = (Pair) r8.next();
        r7.add(r1.getFirst());
        if (((Boolean) r1.getSecond()).booleanValue() == false) goto L6;
        ImMessageDBBean r2 = ((com.yy.hiyo.im.base.data.c) r1.getFirst()).a();
        if (r2 == null) goto L6;
        r3.qf(r2);
        goto L6
    L12:
        r3.j.clear();
    L13:
        androidx.lifecycle.t<com.yy.hiyo.im.base.data.e> r9 = r3.i;
        com.yy.hiyo.im.base.data.e r10 = new com.yy.hiyo.im.base.data.e(r7, ListDataState.CLEAR);
        r10.f(r6);
        r9.q(r10);
        r3.n = true;
    }

    private final List<com.yy.hiyo.im.base.data.c> Jf(List<?> r19, String r20, boolean r21) {
        ArrayList r1 = new ArrayList();
        if (r19.size() <= 1000) goto L5;
        List<?> r2 = r19.subList(r19.size() - 1000, r19.size());
    L6:
        int r4 = r2.size();
        Iterator<T> r3 = r2.iterator();
        int r6 = 0;
    L8:
        if (r3.hasNext() == false) goto L54;
        Object r7 = r3.next();
        int r9 = r6 + 1;
        if (r6 >= 0) goto L13;
        kotlin.collections.r.v();
    L13:
        if ((r7 instanceof ImMessageDBBean) == false) goto L52;
        if (TextUtils.isEmpty(r20) == true) goto L52;
        ImMessageDBBean r8 = (ImMessageDBBean) r7;
        if (Intrinsics.c(r8.getSessionId(), r20) == false) goto L52;
        if (r1.size() >= 1000) goto L52;
        Ff(r8.getTags());
        com.yy.hiyo.im.base.data.c r10 = zf().g(r8);
        ImMessageDBBean r11 = r10.a();
        if (r11 != null) goto L23;
    L25:
        boolean r13 = false;
    L26:
        if (r13 == true) goto L28;
    L30:
        Iterator<T> r12 = this.k.iterator();
    L32:
        if (r12.hasNext() == false) goto L34;
        com.yy.im.chatim.d r14 = (com.yy.im.chatim.d) r12.next();
        Intrinsics.checkNotNullExpressionValue(r10, RemoteMessageConst.MessageBody.MSG);
        r14.a(r1, r10);
        goto L32
    L34:
        List<Integer> r15 = this.l;
        String r16 = null;
        if (r11 == null) goto L37;
        Integer r17 = Integer.valueOf(r11.getMsgType());
    L39:
        if (kotlin.collections.r.Y(r15, r17) == true) goto L43;
        Intrinsics.checkNotNullExpressionValue(r10, RemoteMessageConst.MessageBody.MSG);
        if (yf(r4, r6, r10) == true) goto L43;
        r1.add(r10);
    L43:
        StringBuilder r18 = new StringBuilder();
        r18.append("ignore this msg msgType ");
        if (r11 == null) goto L46;
        Integer r22 = Integer.valueOf(r11.getMsgType());
    L47:
        r18.append(r22);
        r18.append(" content ");
        if (r11 == null) goto L50;
        r16 = r11.getContent();
    L50:
        r18.append(r16);
        com.yy.base.logger.m.l("ChatModel", r18.toString(), new Object[0]);
        goto L52
    L46:
        r22 = null;
        goto L47
    L37:
        r17 = null;
        goto L39
    L28:
        if ((System.currentTimeMillis() - r11.getClientSendTime()) <= 1000) goto L30;
        r11.setStatus(1);
        goto L30
    L23:
        if (r11.getStatus() != 2) goto L25;
        r13 = true;
    L52:
        r6 = r9;
        goto L8
    L54:
        if (getMvpContext().isDestroy() == false) goto L56;
        com.yy.base.logger.m.d("ChatModel", "receiveNewMsg", new Object[0]);
    L56:
        Iterator<T> r5 = this.k.iterator();
    L58:
        if (r5.hasNext() == false) goto L60;
        ((com.yy.im.chatim.d) r5.next()).b(r1, r21);
        goto L58
    L60:
        return r1;
    L5:
        r2 = r19;
        goto L6
    }

    private final ImMessageDBBean Kf(ImMessageDBBean r5) {
        ArrayList r0 = new ArrayList();
        if (getMvpContext().Q().m() != 1) goto L7;
        MsgTag r1 = MsgTag.kMsgTagTodayMatch;
    L5:
        r0.add(Integer.valueOf(r1.getValue()));
    L19:
        if ((!r0.isEmpty()) == false) goto L21;
        r5.setTags(r0);
    L21:
        return r5;
    L7:
        if (getMvpContext().Q().m() != 2) goto L10;
        r1 = MsgTag.kMsgTagNearbyMatch;
        goto L5
    L10:
        if (getMvpContext().Q().m() != 3) goto L13;
        r1 = MsgTag.kMsgTagSoulMatch;
        goto L5
    L13:
        if (getMvpContext().Q().m() != 4) goto L16;
        r1 = MsgTag.kMsgTagMessageBottle;
        goto L5
    L16:
        if (getMvpContext().Q().m() != 5) goto L19;
        r1 = MsgTag.kMsgTagMaskMatch;
        goto L5
    }

    private final void Lf(final String r16, final String r17, final String r18, final long r19, final String r21, final String r22, final int r23, final int r24, final int r25, final String r26, final int r27) {
        if (com.yy.base.utils.network.g.N(Xe()) == true) goto L6;
        com.yy.base.taskexecutor.u.W(new a0());
        return;
    L6:
        com.yy.base.taskexecutor.u.q(new b0(r16, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, this));
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("send_message"));
    }

    private static final void Mf() {
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
    }

    private static final void Nf(String r18, String r19, String r20, long r21, String r23, String r24, int r25, int r26, int r27, String r28, int r29, ImMsgVM r30) {
        Intrinsics.checkNotNullParameter(r30, "this$0");
        android.util.Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r1 = com.yy.hiyo.im.n.a.v(r18, r19, true, r20, r21, r23, r24, r25, r26, r27, r28, r29, false, r30.getMvpContext().Q().r(), r30.getMvpContext().Q().w());
        com.yy.hiyo.im.l r2 = ((com.yy.hiyo.im.r) r30.getServiceManager().U(com.yy.hiyo.im.r.class)).wx();
        Object r3 = r1.first;
        Intrinsics.checkNotNullExpressionValue(r3, "pair.first");
        com.yy.hiyo.im.base.m r4 = r30.Wf((com.yy.hiyo.im.base.m) r3);
        Object r5 = r1.second;
        Intrinsics.checkNotNullExpressionValue(r5, "pair.second");
        r2.c(r4, r30.Kf((ImMessageDBBean) r5), null);
        r30.getMvpContext().T().lf();
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_SEND_IM, PunishType.PT_DEV_SEND_IM});
    }

    public static /* synthetic */ void Pf(ImMsgVM r15, String r16, String r17, String r18, long r19, String r21, String r22, int r23, int r24, int r25, String r26, int r27, int r28, int r29, Object r30) {
        if ((r29 & 2048) == 0) goto L5;
        int r14 = 999999;
    L6:
        r15.Of(r16, r17, r18, r19, r21, r22, r23, r24, r25, r26, r27, r14);
        return;
    L5:
        r14 = r28;
        goto L6
    }

    private final void Rf(final int r10, final String r11, final long r12, final String r14, final String r15) {
        com.yy.base.taskexecutor.u.q(new d0(r10, r11, r12, r14, r15, this));
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("IM_Send_Message"));
    }

    private static final void Sf(int r9, String r10, long r11, String r13, String r14, ImMsgVM r15) {
        Intrinsics.checkNotNullParameter(r15, "this$0");
        com.yy.hiyo.im.n r1 = com.yy.hiyo.im.n.a;
        if (r10 != null) goto L5;
        r10 = "";
    L5:
        android.util.Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r12 = r1.x(r9, r10, r11, r13, r14, r15.getMvpContext().Q().w());
        com.yy.hiyo.im.l r16 = ((com.yy.hiyo.im.r) r15.getServiceManager().U(com.yy.hiyo.im.r.class)).wx();
        Object r17 = r12.first;
        Intrinsics.checkNotNullExpressionValue(r17, "pair.first");
        com.yy.hiyo.im.base.m r18 = r15.Wf((com.yy.hiyo.im.base.m) r17);
        Object r19 = r12.second;
        Intrinsics.checkNotNullExpressionValue(r19, "pair.second");
        r16.c(r18, r15.Kf((ImMessageDBBean) r19), null);
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_SEND_IM, PunishType.PT_DEV_SEND_IM});
    }

    private final void Uf(final String r22, final long r23, final String r25, final String r26) {
        if (com.yy.base.utils.network.g.N(Xe()) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
        return;
    L6:
        if (r22 != null) goto L8;
    L31:
        com.yy.base.taskexecutor.u.q(new v(r22, r23, r25, r26, this));
        getMvpContext().r().xf();
        return;
    L8:
        if (r22.length() <= 15) goto L31;
        if (kotlin.text.h.P(r22, "[image]", false, 2, null) == false) goto L31;
        if (kotlin.text.h.y(r22, "[/image]", false, 2, null) == false) goto L31;
        String r2 = r22.substring(7, r22.length() - 8);
        Intrinsics.checkNotNullExpressionValue(r2, "this as java.lang.String…ing(startIndex, endIndex)");
        if (URLUtil.isHttpUrl(r2) == false) goto L16;
    L17:
        String r4 = r2 + System.currentTimeMillis();
        Uri r0 = Uri.parse(r2);     // Catch: Exception -> L24
        int r13 = p1.N(r0.getQueryParameter("width"));     // Catch: Exception -> L24
        int r14 = p1.N(r0.getQueryParameter("height"));     // Catch: Exception -> L24
        if (r26 != null) goto L21;
        String r12 = "";
    L22:
        Pf(this, null, r2, r4, r23, r25, r12, r13, r14, 0, null, 0, 0, 2048, null);     // Catch: Exception -> L24
        return;
    L21:
        r12 = r26;
    L24:
        e = move-exception;
        e.printStackTrace();
        com.yy.base.logger.m.l("ChatModel", "发送图片失败:" + e, new Object[0]);
        if (r26 != null) goto L28;
        String r15 = "";
    L29:
        Pf(this, null, r2, r4, r23, r25, r15, 0, 0, 0, null, 0, 0, 2048, null);
        return;
    L28:
        r15 = r26;
        goto L29
    L16:
        if (URLUtil.isHttpsUrl(r2) == false) goto L31;
        goto L17
    }

    private static final void Vf(String r9, final long r10, final String r12, final String r13, final ImMsgVM r14) {
        Intrinsics.checkNotNullParameter(r14, "this$0");
        android.util.Pair<com.yy.hiyo.im.base.m, ImMessageDBBean> r11 = com.yy.hiyo.im.n.a.J(r9, r10, r12, r13, r14.getMvpContext().Q().r(), r14.getMvpContext().Q().w());
        com.yy.hiyo.im.l r0 = ((com.yy.hiyo.im.r) r14.getServiceManager().U(com.yy.hiyo.im.r.class)).wx();
        Object r1 = r11.first;
        Intrinsics.checkNotNullExpressionValue(r1, "pair.first");
        com.yy.hiyo.im.base.m r2 = r14.Wf((com.yy.hiyo.im.base.m) r1);
        Object r15 = r11.second;
        Intrinsics.checkNotNullExpressionValue(r15, "pair.second");
        r0.c(r2, r14.Kf((ImMessageDBBean) r15), new ImMsgVM$sendTxtMsg$1$1(r14, r10, r12, r13));
        r14.getMvpContext().T().lf();
        ((com.yy.hiyo.report.base.a) ServiceManagerProxy.getService(com.yy.hiyo.report.base.a.class)).om(new PunishType[]{PunishType.PT_SEND_IM, PunishType.PT_DEV_SEND_IM});
    }

    private final com.yy.hiyo.im.base.m Wf(com.yy.hiyo.im.base.m r5) {
        ArrayList r0 = new ArrayList();
        if (getMvpContext().Q().m() != 1) goto L7;
        MsgTag r1 = MsgTag.kMsgTagTodayMatch;
    L5:
        r0.add(Integer.valueOf(r1.getValue()));
    L19:
        if ((!r0.isEmpty()) == false) goto L21;
        r5.p(r0);
    L21:
        return r5;
    L7:
        if (getMvpContext().Q().m() != 2) goto L10;
        r1 = MsgTag.kMsgTagNearbyMatch;
        goto L5
    L10:
        if (getMvpContext().Q().m() != 3) goto L13;
        r1 = MsgTag.kMsgTagSoulMatch;
        goto L5
    L13:
        if (getMvpContext().Q().m() != 4) goto L16;
        r1 = MsgTag.kMsgTagMessageBottle;
        goto L5
    L16:
        if (getMvpContext().Q().m() != 5) goto L19;
        r1 = MsgTag.kMsgTagMaskMatch;
        goto L5
    }

    public static /* synthetic */ void bf(int r0, String r1, long r2, String r4, String r5, ImMsgVM r6) {
        Sf(r0, r1, r2, r4, r5, r6);
    }

    public static /* synthetic */ void cf() {
        Mf();
    }

    public static /* synthetic */ void df(String r0, ImMsgVM r1, ArrayList r2) {
        uf(r0, r1, r2);
    }

    public static /* synthetic */ void ef(String r0, long r1, String r3, String r4, ImMsgVM r5) {
        Vf(r0, r1, r3, r4, r5);
    }

    public static /* synthetic */ void ff(ImMsgVM r0, List r1, String r2, boolean r3) {
        If(r0, r1, r2, r3);
    }

    public static /* synthetic */ void gf(ImMessageDBBean r0) {
        rf(r0);
    }

    public static /* synthetic */ void hf(String r0, String r1, String r2, long r3, String r5, String r6, int r7, int r8, int r9, String r10, int r11, ImMsgVM r12) {
        Nf(r0, r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public static /* synthetic */ void m815if(ImMessageDBBean r0, ImMsgVM r1, ArrayList r2) {
        xf(r0, r1, r2);
    }

    public static /* synthetic */ void jf(ImMsgVM r0, String r1, boolean r2, ArrayList r3) {
        Hf(r0, r1, r2, r3);
    }

    public static final /* synthetic */ androidx.lifecycle.t kf(ImMsgVM r0) {
        return r0.i;
    }

    public static final /* synthetic */ List lf(ImMsgVM r0) {
        return r0.Cf();
    }

    public static final /* synthetic */ List mf(ImMsgVM r0, List r1, String r2, boolean r3) {
        return r0.Jf(r1, r2, r3);
    }

    public static /* synthetic */ void pf(ImMsgVM r0, com.yy.im.model.a r1, boolean r2, int r3, Object r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = true;
    L5:
        r0.nf(r1, r2);
    }

    private static final void rf(ImMessageDBBean r2) {
        Intrinsics.checkNotNullParameter(r2, "$msg");
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.a, r2));
    }

    private final void tf() {
        final String r0 = com.yy.hiyo.im.v.e(com.yy.appbase.account.b.n(), Ye());
        com.yy.appbase.data.j<ImMessageDBBean> r1 = Bf();
        if (r1 == null) goto L6;
        r1.F(new w(r0, this));
        return;
    }

    private static final void uf(String r3, ImMsgVM r4, ArrayList r5) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        if (r5 != null) goto L5;
        return;
    L5:
        if (r5.size() <= 0) goto L30;
        Iterator r6 = r5.iterator();
    L8:
        if (r6.hasNext() == false) goto L31;
        ImMessageDBBean r0 = (ImMessageDBBean) r6.next();
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.appbase.data.ImMessageDBBean");
        if (r0.getSessionId() == null) goto L8;
        if (r0.getStatus() != 2) goto L8;
        if (Intrinsics.c(r0.getSessionId(), r3) == false) goto L8;
        r0.setStatus(1);
        com.yy.appbase.data.j<ImMessageDBBean> r1 = r4.Bf();
        if (r1 == null) goto L8;
        r1.U(r0, false);
        goto L8
    L31:
        return;
    }

    private static final void xf(ImMessageDBBean r10, ImMsgVM r11, ArrayList r12) {
        Intrinsics.checkNotNullParameter(r11, "this$0");
        if (r12 != null) goto L5;
        return;
    L5:
        if (r12.size() <= 0) goto L28;
        int r0 = r12.size();
        int r1 = 0;
        int r2 = r0 - 1;
        int r3 = r2;
    L8:
        if ((-1) >= r3) goto L19;
        ImMessageDBBean r4 = (ImMessageDBBean) r12.get(r3);
        if (r4 == null) goto L17;
        if (r4.getSendTime() != r10.getSendTime()) goto L17;
        com.yy.appbase.data.j<ImMessageDBBean> r13 = r11.Bf();
        if (r13 == null) goto L16;
        r13.z(r4);
    L16:
        r1 = r3;
    L17:
        r3 = r3 - 1;
    L19:
        if (r0 == 1) goto L29;
        if (r1 != r2) goto L30;
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.hiyo.im.q.a, (ImMessageDBBean) r12.get(r1 - 1)));
        return;
    L30:
        return;
    L29:
        return;
    }

    private final boolean yf(int r4, int r5, com.yy.hiyo.im.base.data.c r6) {
        if (this.g == false) goto L31;
        ImMessageDBBean r7 = r6.a();
        String r0 = null;
        if (r7 == null) goto L7;
        String r8 = r7.getUuid();
    L9:
        if (r8 != null) goto L11;
    L14:
        boolean r9 = true;
    L15:
        if (r9 == true) goto L33;
        List<String> r10 = this.f;
        ImMessageDBBean r2 = r6.a();
        if (r2 == null) goto L20;
        String r3 = r2.getUuid();
    L22:
        if (kotlin.collections.r.Y(r10, r3) == false) goto L24;
        com.yy.base.logger.m.l("ChatModel", "filterDuplicate msg " + r6.a(), new Object[0]);
        return true;
    L24:
        List<String> r11 = this.f;
        ImMessageDBBean r12 = r6.a();
        if (r12 == null) goto L27;
        r0 = r12.getUuid();
    L27:
        if (r0 != null) goto L29;
        r0 = "";
    L29:
        r11.add(r0);
        return false;
    L20:
        r3 = null;
        goto L22
    L33:
        return false;
    L11:
        if (r8.length() == 0) goto L14;
        r9 = false;
        goto L15
    L7:
        r8 = null;
        goto L9
    L31:
        return false;
    }

    private final com.yy.im.parse.d zf() {
        return (com.yy.im.parse.d) this.m.getValue();
    }

    public final void Df(@NotNull com.yy.hiyo.im.base.data.e r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        this.i.q(r2);
    }

    public void Ef(@NotNull IMContext r3) {
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        super.onInit(r3);
        com.yy.framework.core.z r0 = com.yy.framework.core.z.i();
        r0.p(com.yy.framework.core.e.e, this);
        r0.p(com.yy.framework.core.e.r, this);
        r0.p(com.yy.im.msg.b.F, this);
        r0.p(com.yy.hiyo.im.q.f, this);
        r0.p(com.yy.hiyo.im.q.r, this);
        r0.p(com.yy.im.msg.b.K, this);
        this.l.add(40);
        this.l.add(6);
        this.l.add(16);
        this.l.add(27);
        this.l.add(3);
        r3.D().mf(this.i);
        Gf(Ze(), true);
        com.yy.appbase.unifyconfig.config.a r4 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r4 instanceof q2) == false) goto L6;
        this.g = ((q2) r4).a().c2;
        return;
    }

    public final void Of(@Nullable String r3, @Nullable String r4, @Nullable String r5, long r6, @Nullable String r8, @Nullable String r9, int r10, int r11, int r12, @Nullable String r13, int r14, int r15) {
        if (af(Ye()) == false) goto L5;
        j1.e(Xe(), x0.k(R.string.im_add_black_tips));
    L7:
        if (r15 == 999999) goto L13;
        int r7 = Af(r15);
        HiidoReportVM r16 = getMvpContext().r();
        if (getMvpContext().Q().w() == false) goto L11;
        String r17 = "discoverpeople";
    L12:
        r16.jg(r7, r17);
        goto L13
    L11:
        r17 = null;
    L13:
        com.yy.im.module.room.lifecycle.a r18 = getMvpContext().N();
        if (r4 != null) goto L16;
        r4 = "";
    L16:
        r18.c(r6, r4);
        return;
    L5:
        Lf(r3, r4, r5, r6, r8, r9, r10, r11, r12, r13, r14);
        goto L7
    }

    public final void Qf(int r3, @Nullable String r4, long r5, @Nullable String r7, @Nullable String r8) {
        if (com.yy.base.utils.network.g.N(Xe()) == true) goto L6;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
    L6:
        if (af(Ye()) == false) goto L8;
        j1.e(Xe(), x0.k(R.string.im_add_black_tips));
        return;
    L8:
        Rf(r3, r4, r5, r7, r8);
    }

    public final void Tf(@Nullable String r3, long r4, @Nullable String r6, @Nullable String r7) {
        if (af(Ye()) == false) goto L5;
        j1.e(Xe(), x0.k(R.string.im_add_black_tips));
    L6:
        HiidoReportVM r8 = getMvpContext().r();
        if (getMvpContext().Q().w() == false) goto L9;
        String r9 = "discoverpeople";
    L10:
        r8.Xf(r3, r9);
        com.yy.im.module.room.lifecycle.a r10 = getMvpContext().N();
        if (r3 != null) goto L13;
        r3 = "";
    L13:
        r10.c(r4, r3);
        return;
    L9:
        r9 = null;
        goto L10
    L5:
        Uf(r3, r4, r6, r7);
        goto L6
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void Xf(@NotNull List<? extends ImMessageDBBean> r3) {
        Intrinsics.checkNotNullParameter(r3, "tasks");
        com.yy.appbase.data.j<ImMessageDBBean> r0 = Bf();
        if (r0 == null) goto L6;
        r0.V(r3, true);
        return;
    }

    public final void nf(@NotNull com.yy.im.model.a r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r3, "chatMessageData");
        if (this.n == false) goto L7;
        if (r4 == false) goto L6;
        ImMessageDBBean r5 = r3.a;
        Intrinsics.checkNotNullExpressionValue(r5, "chatMessageData.message");
        qf(r5);
    L6:
        ArrayList r6 = new ArrayList();
        r6.add(r3);
        com.yy.base.taskexecutor.u.X(new b(this, r6), 0);
        return;
    L7:
        this.j.add(new Pair(r3, Boolean.valueOf(r4)));
    }

    @Override // com.yy.framework.core.t
    public void notify(@Nullable final com.yy.framework.core.y r10) {
        if (r10 != null) goto L6;
        com.yy.base.logger.m.d("ChatModel", "notify is null!!", new Object[0]);
        return;
    L6:
        int r1 = r10.a;
        if (r1 == com.yy.im.msg.b.F) goto L31;
        if (r1 == com.yy.im.msg.b.K) goto L31;
        if (r1 != com.yy.hiyo.im.q.f) goto L22;
        Object r11 = r10.b;
        if ((r11 instanceof ImMessageDBBean) == false) goto L34;
        Intrinsics.f(r11, "null cannot be cast to non-null type com.yy.appbase.data.ImMessageDBBean");
        ImMessageDBBean r12 = (ImMessageDBBean) r11;
        long r2 = CommonExtensionsKt.p(Long.valueOf(r12.getUid()));
        if (CommonExtensionsKt.p(Long.valueOf(r12.getToUserId())) != Ye()) goto L18;
    L19:
        androidx.lifecycle.t<com.yy.hiyo.im.base.data.e> r3 = this.i;
        com.yy.hiyo.im.base.data.e r4 = new com.yy.hiyo.im.base.data.e(kotlin.collections.r.r(new com.yy.im.model.a[]{new com.yy.im.model.a(r12)}), ListDataState.ADD);
    L20:
        r3.q(r4);
        return;
    L18:
        if (r2 == Ye()) goto L19;
        return;
    L34:
        return;
    L22:
        if (r1 != com.yy.hiyo.im.q.r) goto L37;
        Object r13 = r10.b;
        if ((r13 instanceof ImMessageDBBean) == false) goto L38;
        Intrinsics.f(r13, "null cannot be cast to non-null type com.yy.appbase.data.ImMessageDBBean");
        ImMessageDBBean r14 = (ImMessageDBBean) r13;
        long r5 = CommonExtensionsKt.p(Long.valueOf(r14.getUid()));
        if (CommonExtensionsKt.p(Long.valueOf(r14.getToUserId())) != Ye()) goto L28;
    L29:
        r3 = this.i;
        r4 = new com.yy.hiyo.im.base.data.e(kotlin.collections.r.r(new com.yy.im.model.a[]{new com.yy.im.model.a(r14)}), ListDataState.UPDATE);
        goto L20
    L28:
        if (r5 == Ye()) goto L29;
        return;
    L38:
        return;
    L37:
        return;
    L31:
        if (kotlin.jvm.internal.e0.n(r10.b) == false) goto L40;
        com.yy.weight.extensions.k.w(this, new AnonymousClass1(this, r10));
        return;
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public void onDestroy() {
        super.onDestroy();
        com.yy.framework.core.z r0 = com.yy.framework.core.z.i();
        r0.t(com.yy.framework.core.e.e, this);
        r0.t(com.yy.framework.core.e.r, this);
        r0.t(com.yy.im.msg.b.F, this);
        r0.t(com.yy.hiyo.im.q.f, this);
        r0.t(com.yy.hiyo.im.q.r, this);
        r0.t(com.yy.im.msg.b.K, this);
        this.k.clear();
        this.l.clear();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onHide() {
        tf();
    }

    @Override // com.yy.hiyo.mvp.base.BasePresenter
    public /* bridge */ /* synthetic */ void onInit(com.yy.hiyo.mvp.base.h r1) {
        Ef((IMContext) r1);
    }

    public final void qf(@NotNull final ImMessageDBBean r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.MessageBody.MSG);
        com.yy.appbase.data.j<ImMessageDBBean> r0 = Bf();
        if (r0 == null) goto L5;
        r0.u(r2);
    L5:
        com.yy.base.taskexecutor.u.W(new z(r2));
    }

    public void sf(@NotNull com.yy.im.chatim.d r2) {
        Intrinsics.checkNotNullParameter(r2, "listener");
        if (this.k.contains(r2) == false) goto L5;
        return;
    L5:
        this.k.add(r2);
    }

    public final void vf(@Nullable final ImMessageDBBean r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.yy.appbase.data.j<ImMessageDBBean> r0 = Bf();
        if (r0 == null) goto L8;
        r0.F(new y(r3, this));
        return;
    }

    public final void wf(@Nullable List<? extends com.yy.hiyo.im.base.data.c> r2) {
        if (r2 == null) goto L7;
        Iterator<T> r3 = r2.iterator();
    L5:
        if (r3.hasNext() == false) goto L9;
        vf(((com.yy.hiyo.im.base.data.c) r3.next()).a());
        goto L5
    L9:
        return;
    }
}
