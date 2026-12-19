package com.yy.hiyo.proto;

import androidx.annotation.Nullable;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.p1;
import common.Detail;
import common.DetailTypeURI;
import common.Result;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import net.ihago.inform.srv.mgr.BanInfo;
import net.ihago.inform.srv.mgr.FastUnseal;
import net.ihago.inform.srv.mgr.GetBanInfoReq;
import net.ihago.inform.srv.mgr.GetBanInfoRes;

/* JADX INFO: loaded from: classes9.dex */
public final class GlobalBanInterface implements k, com.yy.framework.core.t {
    private static boolean a;
    private static boolean b;
    private static boolean c;

    @Nullable
    private static j d;
    public static final GlobalBanInterface f = null;
    public static final List<String> g = null;
    public static final List<String> h = null;
    public static final HashMap<String, Long> i = null;

    public static final class a {
        public final String a;
        public final String b;
        public final String c;
        public final long d;
        public final long e;
        public final boolean f;
        public final boolean g;
        public final String h;
        public b i;

        public a(String r1, String r2, String r3, long r4, long r6, boolean r8, boolean r9, String r10, b r11) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r6;
            this.f = r8;
            this.g = r9;
            this.h = r10;
            this.i = r11;
        }
    }

    public static class b {
        public boolean a;
        public long b;
        public long c;
        public String d;
        public long e;

        public b(boolean r1, long r2, long r4) {
            this.c = r4;
            this.a = r1;
            this.b = r2;
        }
    }

    static {
        g = Arrays.asList(new String[]{"SitdownReq", "SendMsgReq", "AcceptSitdownReq", "PostReq", "LikeReq", "UploadTokenReq", "AcceptJoinMicReq", "AddJoinMicQueueReq", ""});
        h = Arrays.asList(new String[]{"/uinfo/update_uinfo"});
        i = new AnonymousClass1();
        f = new GlobalBanInterface();
    }

    private GlobalBanInterface() {
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.s, this);
        com.yy.framework.core.z.i().p(com.yy.framework.core.e.i, this);
    }

    public static /* synthetic */ Unit c(GlobalBanInterface r0, GetBanInfoRes r1) {
        return r0.m(r1);
    }

    public static /* synthetic */ Unit d(GetBanInfoRes r0, Long r1, String r2) {
        return n(r0, r1, r2);
    }

    private void e() {
        j r0 = d;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.c() > 0) goto L7;
        return;
    L7:
        if (com.yy.base.g.p == false) goto L12;
        f();
        return;
    }

    private void f() {
        p();
    }

    private boolean g(String r3) {
        Iterator<String> r0 = h.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        if (r3.contains(r0.next()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    private String h(@Nullable Result r5) {
        if (r5 != null) goto L5;
        return "";
    L5:
        Iterator<Detail> r0 = r5.details.iterator();
    L7:
        if (r0.hasNext() == false) goto L13;
        Detail r1 = r0.next();
        if (DetailTypeURI.DETAIL_TYPE_URI_LOCALIZE_MESSAGE.getValue() != r1.type_uri.intValue()) goto L7;
        return r1.localize_message.message;
    L13:
        return r5.errmsg;
    }

    private void i(int r8, String r9) {
        j r0 = d;
        if (r0 != null) goto L5;
    L8:
        j r1 = d;
        if (r1 != null) goto L11;
        return;
    L11:
        if (r1.c() > 0) goto L14;
        return;
    L14:
        if (c == true) goto L17;
        c = true;
        o();
        return;
    L17:
        if (r8 == 0) goto L19;
    L21:
        if (r8 == 1) goto L23;
        return;
    L23:
        if (g(r9) == false) goto L28;
    L20:
        o();
        return;
    L28:
        return;
    L19:
        if (g.contains(r9) == false) goto L21;
    L5:
        if (r0.c() < 0) goto L7;
        b = true;
    L7:
        r0.b();
        goto L8
    }

    private boolean j(int r9, Object r10, Result r11) {
        if (r9 != 9401) goto L9;
        String r12 = "被禁Token失效：" + r10.getClass().getSimpleName();
        com.yy.base.logger.m.l("GlobalBanInterface", r12, new Object[0]);
        k();
        if (com.yy.base.utils.g.e() == false) goto L7;
        ToastUtils.q(com.yy.base.g.b, r12, 0);
    L7:
        return true;
    L9:
        if (r9 == 9403) goto L11;
        String r13 = r10.getClass().getName();
        Long r3 = i.get(r13);
        if (r3 != null) goto L21;
    L26:
        return false;
    L21:
        if (r3.longValue() != r9) goto L26;
        String r14 = h(r11);
        if (p1.E(r14) == true) goto L26;
        com.yy.base.logger.m.l("GlobalBanInterface", "banned req: %s, code: %d", new Object[]{r13, Integer.valueOf(r9)});
        com.yy.framework.core.v.r().e(com.yy.framework.core.d0.f, r14);
        return true;
    L11:
        if ((r10 instanceof String) == false) goto L13;
        String r15 = (String) r10;
        int r16 = 1;
    L14:
        String r17 = "被禁行为：" + r15;
        com.yy.base.logger.m.l("GlobalBanInterface", r17, new Object[0]);
        i(r16, r15);
        if (com.yy.base.utils.g.e() == false) goto L17;
        ToastUtils.q(com.yy.base.g.b, r17, 0);
    L17:
        return true;
    L13:
        r15 = r10.getClass().getSimpleName();
        r16 = 0;
        goto L14
    }

    private void k() {
        if (a == true) goto L10;
        j r0 = d;
        if (r0 == null) goto L11;
        a = true;
        if (r0 == null) goto L12;
        r0.a();
        return;
    L12:
        return;
    L11:
        return;
    }

    private /* synthetic */ Unit m(GetBanInfoRes r22) {
        BanInfo r1 = r22.uid_ban_info;
        if (r1 != null) goto L5;
    L14:
        return null;
    L5:
        if (r1.__isDefaultInstance() == true) goto L14;
        if (r22.uid_ban_info.banned.booleanValue() == false) goto L13;
        BanInfo r2 = r22.uid_ban_info;
        String r6 = r2.msg;
        String r7 = r2.reason_msg;
        String r8 = r2.against_desc;
        long r9 = r2.days.intValue();
        long r11 = r22.uid_ban_info.remain_second.longValue();
        boolean r13 = r22.uid_ban_info.vip.booleanValue();
        BanInfo r0 = r22.uid_ban_info;
        String r14 = r0.detail_url;
        FastUnseal r3 = r0.fast_unseal;
        b = true;
        com.yy.base.logger.m.l("GlobalBanInterface", "banded bannedTittle:%s, bannedContent:%s, bannedReason:%s, day:%s, rm:%s", new Object[]{r6, r7, r8, Long.valueOf(r9), Long.valueOf(r11)});
        if (r3 == null) goto L11;
        b r15 = new b(r3.open.booleanValue(), r3.cur_score.longValue(), r3.unseal_score.longValue());
    L12:
        r(r6, r7, r8, r9, r11, r13, r14, r15);
        goto L14
    L11:
        r15 = null;
        goto L12
    L13:
        com.yy.base.logger.m.l("GlobalBanInterface", "not ban", new Object[0]);
        b = false;
        goto L14
    }

    private static /* synthetic */ Unit n(GetBanInfoRes r1, Long r2, String r3) {
        com.yy.base.logger.m.d("GlobalBanInterface", "fail, msg:%s, code:%s", new Object[]{r3, r2});
        return null;
    }

    private void p() {
        GetBanInfoReq r0 = new GetBanInfoReq.Builder().uid(Long.valueOf(d.c())).build();
        ((net.ihago.inform.srv.mgr.a) p0.a(net.ihago.inform.srv.mgr.a.class)).a(r0).a().a(new h(this)).a(new i());
    }

    private void r(String r16, String r17, String r18, long r19, long r21, boolean r23, String r24, b r25) {
        com.yy.framework.core.z.i().l(com.yy.framework.core.y.b(com.yy.framework.core.a0.i0, new a(r16, r17, r18, r19, r21, true, r23, r24, r25)));
    }

    @Override // com.yy.hiyo.proto.k
    public boolean a(Object r3, Map<String, List<String>> r4, @Nullable Result r5) {
        if (r4 != null) goto L5;
        return false;
    L5:
        List<String> r6 = r4.get("x-common-errcode");
        if (r6 != null) goto L8;
    L11:
        return false;
    L8:
        if (r6.isEmpty() == true) goto L11;
        return j(p1.V(r6.get(0)), r3, r5);
    }

    @Override // com.yy.hiyo.proto.k
    public boolean b(Object r1, long r2, @Nullable Result r4) {
        return j((int) r2, r1, r4);
    }

    public boolean l() {
        return b;
    }

    @Override // com.yy.framework.core.t
    public void notify(com.yy.framework.core.y r5) {
        int r6 = r5.a;
        if (r6 != com.yy.framework.core.e.s) goto L10;
        j r7 = d;
        if (r7 != null) goto L7;
        return;
    L7:
        if (r7.c() > 0) goto L11;
        a = false;
        b = false;
        return;
    L11:
        e();
        return;
    L10:
        if (r6 == com.yy.framework.core.e.i) goto L11;
    }

    public void o() {
        e();
    }

    public final void q(j r1) {
        d = r1;
    }
}
