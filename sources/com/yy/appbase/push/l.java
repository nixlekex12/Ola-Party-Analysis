package com.yy.appbase.push;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.squareup.wire.AndroidMessage;
import com.yy.base.utils.r0;
import ikxd.msg.PushSourceType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.msg.api.msg.BatchSetDisturbSwitchReq;
import net.ihago.msg.api.msg.BatchSetDisturbSwitchRsp;
import net.ihago.msg.api.msg.SetDisturbSwitchReq;
import net.ihago.msg.api.msg.SetDisturbSwitchRes;
import net.ihago.msg.api.msg.SwitchStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class l {

    @NotNull
    public static final l a = null;

    @NotNull
    private static final String b = null;

    @NotNull
    private static final String c = null;

    @NotNull
    private static final String d = null;

    @NotNull
    private static final String e = null;

    @NotNull
    private static final String f = null;

    @NotNull
    private static final String g = null;

    @NotNull
    private static final List<PushSourceType> h = null;

    @NotNull
    private static final List<PushSourceType> i = null;

    @NotNull
    private static final List<PushSourceType> j = null;

    @NotNull
    private static final a k = null;

    public static final class a extends com.yy.hiyo.proto.callback.k<SetDisturbSwitchRes> {
        a() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((SetDisturbSwitchRes) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((SetDisturbSwitchRes) r1, r2, r4);
        }

        public void x(@NotNull SetDisturbSwitchRes r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, CrashHianalyticsData.MESSAGE);
            com.yy.hiyo.proto.r.u(r2);
        }
    }

    public static final class b extends com.yy.hiyo.proto.callback.k<BatchSetDisturbSwitchRsp> {
        b() {
        }

        @Override // com.yy.hiyo.proto.callback.k, com.yy.hiyo.proto.callback.d
        public /* bridge */ /* synthetic */ void l(Object r1, long r2, String r4) {
            x((BatchSetDisturbSwitchRsp) r1, r2, r4);
        }

        @Override // com.yy.hiyo.proto.callback.k
        public void u(@Nullable String r1, int r2) {
        }

        @Override // com.yy.hiyo.proto.callback.k
        public /* bridge */ /* synthetic */ void w(AndroidMessage r1, long r2, String r4) {
            x((BatchSetDisturbSwitchRsp) r1, r2, r4);
        }

        public void x(@NotNull BatchSetDisturbSwitchRsp r1, long r2, @Nullable String r4) {
            Intrinsics.checkNotNullParameter(r1, CrashHianalyticsData.MESSAGE);
            com.yy.hiyo.proto.r.u(r2);
        }
    }

    static {
        a = new l();
        b = com.yy.appbase.account.b.n() + "_mute_meg_switch";
        c = com.yy.appbase.account.b.n() + "_mute_meg_switch_on_time";
        d = com.yy.appbase.account.b.n() + "_friend_msg_switch";
        e = com.yy.appbase.account.b.n() + "_invite_msg_switch";
        f = com.yy.appbase.account.b.n() + "_chat_room_msg_switch";
        g = com.yy.appbase.account.b.n() + "_chat_room_im_msg_switch";
        h = kotlin.collections.r.e(PushSourceType.kPushSourceUserChat);
        i = kotlin.collections.r.p(new PushSourceType[]{PushSourceType.kPushSourceFriend, PushSourceType.kPushSourceGameInvite, PushSourceType.kPushSourceChannelInvite});
        j = kotlin.collections.r.e(PushSourceType.kPushSourceChannel);
        k = new a();
    }

    private l() {
    }

    @JvmStatic
    public static final boolean h() {
        return e.c.a();
    }

    @JvmStatic
    @NotNull
    public static final Map<Integer, Boolean> i() {
        List<PushSourceType> r0 = h;
        ArrayList r1 = new ArrayList(kotlin.collections.r.w(r0, 10));
        Iterator<T> r2 = r0.iterator();
    L4:
        if (r2.hasNext() == false) goto L6;
        r1.add(kotlin.o.a(Integer.valueOf(((PushSourceType) r2.next()).getValue()), Boolean.valueOf(c.c.a())));
        goto L4
    L6:
        Map r3 = j0.t(r1);
        List<PushSourceType> r4 = i;
        ArrayList r5 = new ArrayList(kotlin.collections.r.w(r4, 10));
        Iterator<T> r6 = r4.iterator();
    L8:
        if (r6.hasNext() == false) goto L10;
        r5.add(kotlin.o.a(Integer.valueOf(((PushSourceType) r6.next()).getValue()), Boolean.valueOf(d.c.a())));
        goto L8
    L10:
        Map r7 = j0.t(r5);
        List<PushSourceType> r8 = j;
        ArrayList r9 = new ArrayList(kotlin.collections.r.w(r8, 10));
        Iterator<T> r10 = r8.iterator();
    L12:
        if (r10.hasNext() == false) goto L14;
        r9.add(kotlin.o.a(Integer.valueOf(((PushSourceType) r10.next()).getValue()), Boolean.valueOf(com.yy.appbase.push.b.c.a())));
        goto L12
    L14:
        Map r11 = j0.t(r9);
        return j0.o(j0.o(r3, r7), r11);
    }

    @JvmStatic
    @NotNull
    public static final String j() {
        StringBuilder r0 = new StringBuilder();
        r0.append("1-");
        l r1 = a;
        r0.append(r1.s(c.c.a()));
        r0.append("_2-");
        r0.append(r1.s(com.yy.appbase.push.b.c.a()));
        r0.append("_3-");
        r0.append(r1.s(d.c.a()));
        r0.append("_4-");
        r0.append(r1.s(e.c.a()));
        return r0.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final int k(SwitchType r3, boolean r4) {
        boolean r5 = r4;
        if (r3 != SwitchType.NO_DISTURB) goto L8;
        if (r4 == true) goto L6;
        r5 = 1;
        goto L8
    L6:
        r5 = 0;
    L8:
        return !r5;
    }

    @JvmStatic
    public static final boolean l() {
        if (r0.a(com.yy.base.g.b) == true) goto L5;
    L7:
        return false;
    L5:
        if (e.c.a() == true) goto L7;
        return true;
    }

    @JvmStatic
    public static final boolean m(@NotNull PushSourceType r2) {
        Intrinsics.checkNotNullParameter(r2, "pushSource");
        Map<Integer, Boolean> r0 = i();
        if (r0.containsKey(Integer.valueOf(r2.getValue())) == true) goto L7;
        return true;
    L7:
        return ((Boolean) j0.i(r0, Integer.valueOf(r2.getValue()))).booleanValue();
    }

    @JvmStatic
    public static final void o() {
        HashMap<Integer, SwitchStatus> r0 = new HashMap();
        SwitchType r1 = SwitchType.CHAT;
        Integer r2 = Integer.valueOf(r1.getType());
        l r4 = a;
        r0.put(r2, new SwitchStatus(Integer.valueOf(r4.k(r1, c.c.a())), 0L, 0L));
        SwitchType r3 = SwitchType.INVITE;
        r0.put(Integer.valueOf(r3.getType()), new SwitchStatus(Integer.valueOf(r4.k(r3, d.c.a())), 0L, 0L));
        SwitchType r5 = SwitchType.CHANNEL;
        r0.put(Integer.valueOf(r5.getType()), new SwitchStatus(Integer.valueOf(r4.k(r5, com.yy.appbase.push.b.c.a())), 0L, 0L));
        if (r4.n() == true) goto L5;
        SwitchType r6 = SwitchType.NO_DISTURB;
        r0.put(Integer.valueOf(r6.getType()), new SwitchStatus(Integer.valueOf(r4.k(r6, e.c.a())), 0L, 0L));
    L5:
        r4.r(r0);
    }

    public static /* synthetic */ void q(l r0, SwitchType r1, boolean r2, long r3, int r5, Object r6) {
        if ((r5 & 4) == 0) goto L5;
        r3 = 0;
    L5:
        r0.p(r1, r2, r3);
    }

    private final void r(HashMap<Integer, SwitchStatus> r3) {
        BatchSetDisturbSwitchReq r4 = new BatchSetDisturbSwitchReq.Builder().status(r3).build();
        com.yy.hiyo.proto.r.o().H(r4, new b());
    }

    private final int s(boolean r1) {
        if (r1 == false) goto L4;
        return 1;
    L4:
        return 2;
    }

    @NotNull
    public final String a() {
        return g;
    }

    @NotNull
    public final String b() {
        return f;
    }

    @NotNull
    public final String c() {
        return d;
    }

    @NotNull
    public final String d() {
        return e;
    }

    @NotNull
    public final String e() {
        return c;
    }

    @NotNull
    public final String f() {
        return b;
    }

    public final int g() {
        return 86400;
    }

    public final boolean n() {
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void p(@NotNull SwitchType r3, boolean r4, long r5) {
        Intrinsics.checkNotNullParameter(r3, "switchType");
        boolean r6 = r4;
        if (r3 != SwitchType.NO_DISTURB) goto L7;
        if (r4 == true) goto L6;
        r6 = 1;
        goto L7
    L6:
        r6 = 0;
    L7:
        com.yy.hiyo.proto.r.o().M(new SetDisturbSwitchReq.Builder().switch_(Integer.valueOf(r3.getType())).status(Integer.valueOf(!r6)).valid_ts(Long.valueOf(r5)).build(), k);
    }
}
