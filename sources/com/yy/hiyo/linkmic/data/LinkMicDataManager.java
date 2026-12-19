package com.yy.hiyo.linkmic.data;

import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.g0;
import com.yy.base.g;
import com.yy.base.logger.m;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.base.l;
import com.yy.hiyo.channel.base.service.d1;
import com.yy.hiyo.linkmic.data.entity.c;
import com.yy.hiyo.linkmic.data.entity.d;
import com.yy.hiyo.linkmic.data.entity.e;
import com.yy.hiyo.linkmic.data.entity.h;
import com.yy.hiyo.linkmic.data.model.LinkMicModelImpl;
import com.yy.hiyo.linkmic.data.model.b;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.channel.srv.mgr.JoinMicType;
import net.ihago.channel.srv.mgr.Notify;
import net.ihago.channel.srv.mgr.NotifyChangeJoinMicType;
import net.ihago.channel.srv.mgr.NotifyCloseJoinMic;
import net.ihago.channel.srv.mgr.NotifyInviteJoinMic;
import net.ihago.channel.srv.mgr.NotifyJoinMicBalanceBelow;
import net.ihago.channel.srv.mgr.NotifyJoinMicPriceChange;
import net.ihago.channel.srv.mgr.NotifyJoinMicQueue;
import net.ihago.channel.srv.mgr.NotifyStartJoinMic;
import net.ihago.channel.srv.mgr.Uri;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class LinkMicDataManager {

    @NotNull
    public static final a b = null;

    @NotNull
    private final j a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public LinkMicDataManager() {
        this.a = k.b(LinkMicDataManager$mLinkMicDataRepository$2.INSTANCE);
    }

    private final LinkedHashMap<String, b> c() {
        return (LinkedHashMap) this.a.getValue();
    }

    public final void a() {
        Iterator<Map.Entry<String, b>> r0 = c().entrySet().iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        r0.next().getValue().a();
        goto L4
    }

    @NotNull
    public final synchronized b b(@NotNull String r5) {
        monitor-enter(this);
        Intrinsics.checkNotNullParameter(r5, "cid");     // Catch: Throwable -> L15
        if (c().containsKey(r5) == false) goto L6;
        b r6 = c().get(r5);     // Catch: Throwable -> L15
        Intrinsics.e(r6);     // Catch: Throwable -> L15
        b r7 = r6;     // Catch: Throwable -> L15
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "if (mLinkMicDataReposito… dataRepository\n        }");     // Catch: Throwable -> L15
        if (c().size() <= 3) goto L13;
        String r0 = c().keySet().iterator().next();     // Catch: Throwable -> L15
        Intrinsics.checkNotNullExpressionValue(r0, "mLinkMicDataRepository.keys.iterator().next()");     // Catch: Throwable -> L15
        String r1 = r0;     // Catch: Throwable -> L15
        b r2 = c().remove(r1);     // Catch: Throwable -> L15
        if (r2 == null) goto L12;
        r2.a();     // Catch: Throwable -> L15
    L12:
        m.l("FTLinkMic_Data", "LinkMicDataRepository is Full，remove cid id = " + r1, new Object[0]);     // Catch: Throwable -> L15
    L13:
        monitor-exit(this);
        return r7;
    L6:
        LinkMicModelImpl r3 = new LinkMicModelImpl();     // Catch: Throwable -> L15
        c().put(r5, r3);     // Catch: Throwable -> L15
        r7 = r3;
    L15:
        th = move-exception;
        throw th;
    }

    public final void d(@NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, "cid");
        com.yy.hiyo.channel.base.service.j r0 = ((l) ServiceManagerProxy.getService(l.class)).tm(r4);
        if (r0 == null) goto L13;
        d1 r1 = r0.t3();
        if (r1 == null) goto L7;
        Boolean r2 = Boolean.valueOf(r1.O(com.yy.appbase.account.b.n()));
    L9:
        if (com.yy.appbase.extension.a.a(r2) == false) goto L14;
        b r6 = b(r4);
        UserInfoKS r7 = ((g0) ServiceManagerProxy.getService(g0.class)).u3(r5);
        Intrinsics.checkNotNullExpressionValue(r7, "getService(IUserInfoServ…ss.java).getUserInfo(uid)");
        r6.m(r7);
        return;
    L14:
        return;
    L7:
        r2 = null;
        goto L9
    }

    public final void e(@NotNull String r23, int r24, @NotNull Notify r25) {
        Intrinsics.checkNotNullParameter(r23, "cid");
        Intrinsics.checkNotNullParameter(r25, "notify");
        m.l("FTLinkMic_Data", "uri=" + r24 + ", cid=" + r23, new Object[0]);
        b r4 = b(r23);
        if (r24 != Uri.UriJoinMicQueue.getValue()) goto L8;
        NotifyJoinMicQueue r0 = r25.join_mic_queue;
        if (r0 == null) goto L69;
        Long r2 = r0.join_uid;
        Intrinsics.checkNotNullExpressionValue(r2, "it.join_uid");
        long r12 = r2.longValue();
        Long r3 = r0.anchor_uid;
        Intrinsics.checkNotNullExpressionValue(r3, "it.anchor_uid");
        long r14 = r3.longValue();
        Integer r5 = r0.join_mic_type;
        Intrinsics.checkNotNullExpressionValue(r5, "it.join_mic_type");
        int r16 = r5.intValue();
        Boolean r1 = r0.delete;
        Intrinsics.checkNotNullExpressionValue(r1, "it.delete");
        r4.n(new d(r12, r14, r16, r1.booleanValue(), null, null, 48, null));
        return;
    L69:
        return;
    L8:
        if (r24 != Uri.UriStartJoinMic.getValue()) goto L19;
        NotifyStartJoinMic r6 = r25.start_join_mic;
        if (r6 == null) goto L71;
        Long r7 = r6.anchor_uid;
        Intrinsics.checkNotNullExpressionValue(r7, "it.anchor_uid");
        long r13 = r7.longValue();
        Long r8 = r6.join_uid;
        Intrinsics.checkNotNullExpressionValue(r8, "it.join_uid");
        long r15 = r8.longValue();
        Integer r9 = r6.join_mic_type;
        Intrinsics.checkNotNullExpressionValue(r9, "it.join_mic_type");
        int r17 = r9.intValue();
        Long r10 = r6.mic_seqid;
        Intrinsics.checkNotNullExpressionValue(r10, "it.mic_seqid");
        h r11 = new h(r13, r15, r17, r10.longValue());
        m.l("FTLinkMic_Data", "uri=UriStartJoinMic, cid=" + r23 + ", " + r11, new Object[0]);
        Integer r18 = r6.join_mic_type;
        int r19 = JoinMicType.JOIN_MIC_TYPE_NONE.getValue();
        if (r18 != null) goto L15;
    L16:
        r4.p(r11);
        return;
    L15:
        if (r18.intValue() != r19) goto L16;
        m.d("FTLinkMic_Data", "join_mic_type is 0, error!!", new Object[0]);
        return;
    L71:
        return;
    L19:
        if (r24 != Uri.UriChangeJoinMicType.getValue()) goto L26;
        NotifyChangeJoinMicType r20 = r25.change_join_mic_type;
        if (r20 == null) goto L74;
        m.l("FTLinkMic_Data", "uri=UriChangeJoinMicType, cid=" + r23 + ", " + r20.uid + ", " + r20.join_mic_type, new Object[0]);
        e r21 = r4.c().f();
        if (r21 == null) goto L75;
        Long r22 = r20.uid;
        Intrinsics.checkNotNullExpressionValue(r22, "it.uid");
        long r26 = r22.longValue();
        Integer r27 = r20.join_mic_type;
        Intrinsics.checkNotNullExpressionValue(r27, "it.join_mic_type");
        com.yy.hiyo.linkmic.data.entity.b r28 = new com.yy.hiyo.linkmic.data.entity.b(r26, r27.intValue(), r21.f());
        m.l("FTLinkMic_Data", "uri=UriChangeJoinMicType, cid=" + r23 + ", " + r28, new Object[0]);
        r4.i(r28);
        return;
    L75:
        return;
    L74:
        return;
    L26:
        if (r24 != Uri.UriCloseJoinMic.getValue()) goto L31;
        NotifyCloseJoinMic r29 = r25.close_join_mic;
        if (r29 == null) goto L77;
        Long r30 = r29.uid;
        Intrinsics.checkNotNullExpressionValue(r30, "it.uid");
        c r31 = new c(r30.longValue());
        m.l("FTLinkMic_Data", "uri=UriCloseJoinMic, cid=" + r23 + ", " + r31, new Object[0]);
        r4.q(r31);
        return;
    L77:
        return;
    L31:
        if (r24 != Uri.UriInviteJoinMic.getValue()) goto L41;
        NotifyInviteJoinMic r32 = r25.invite_join_mic;
        if (r32 == null) goto L79;
        Long r33 = r32.join_uid;
        long r34 = com.yy.appbase.account.b.n();
        if (r33 != null) goto L38;
        return;
    L38:
        if (r33.longValue() != r34) goto L80;
        Long r35 = r32.anchor_uid;
        Intrinsics.checkNotNullExpressionValue(r35, "it.anchor_uid");
        long r110 = r35.longValue();
        Long r36 = r32.join_uid;
        Intrinsics.checkNotNullExpressionValue(r36, "it.join_uid");
        long r111 = r36.longValue();
        String r37 = r32.invite_id;
        Intrinsics.checkNotNullExpressionValue(r37, "it.invite_id");
        Long r38 = r32.price;
        Intrinsics.checkNotNullExpressionValue(r38, "it.price");
        r4.C(new com.yy.hiyo.linkmic.data.entity.a(r110, r111, r37, r38.longValue()));
        return;
    L80:
        return;
    L79:
        return;
    L41:
        if (r24 != Uri.UriAcceptJoinMic.getValue()) goto L43;
        return;
    L43:
        if (r24 != Uri.UriRejectJoinMic.getValue()) goto L48;
        if (r25.reject_join_mic == null) goto L83;
        ToastUtils.l(g.b, R.string.tips_link_mic_reject_toast);
        return;
    L83:
        return;
    L48:
        if (r24 != Uri.UriJoinMicBalanceBelow.getValue()) goto L64;
        NotifyJoinMicBalanceBelow r39 = r25.join_mic_balance_below;
        if (r39 == null) goto L85;
        Long r40 = r39.uid;
        long r41 = com.yy.appbase.account.b.n();
        if (r40 != null) goto L55;
    L57:
        Long r42 = r39.anchor;
        long r43 = com.yy.appbase.account.b.n();
        if (r42 != null) goto L61;
        return;
    L61:
        if (r42.longValue() != r43) goto L87;
        ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class)).showPayErrorToast(true, r23);
        return;
    L87:
        return;
    L55:
        if (r40.longValue() != r41) goto L57;
        ((com.yy.hiyo.linkmic.base.d) ServiceManagerProxy.getService(com.yy.hiyo.linkmic.base.d.class)).showPayErrorToast(false, r23);
        return;
    L85:
        return;
    L64:
        if (r24 != Uri.UriJoinMicPriceChange.getValue()) goto L89;
        NotifyJoinMicPriceChange r44 = r25.join_mic_price_change;
        if (r44 == null) goto L90;
        Long r45 = r44.price;
        Intrinsics.checkNotNullExpressionValue(r45, "it.price");
        r4.x(r45.longValue());
        return;
    L90:
        return;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        if (c().containsKey(r2) == false) goto L6;
        c().remove(r2);
        return;
    }
}
