package com.yy.hiyo.share.ui;

import android.util.Pair;
import androidx.lifecycle.LiveData;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.base.taskexecutor.u;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import com.yy.hiyo.im.base.m;
import com.yy.hiyo.im.l;
import com.yy.hiyo.im.n;
import com.yy.hiyo.share.hagoshare.data.CardData;
import com.yy.hiyo.share.hagoshare.selectpage.main.domain.GetRecentSessionUseCase;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
final class h {

    @SourceDebugExtension
    public static final class a implements Runnable {
        final /* synthetic */ Function0 a;

        public a(Function0 r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.invoke();
        }
    }

    @SourceDebugExtension
    public static final class b implements Runnable {
        final /* synthetic */ ShareData a;
        final /* synthetic */ long b;

        public b(ShareData r1, long r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            HagoShareData r0 = this.a.getHagoShareData();
            Intrinsics.e(r0);
            CardData r1 = com.yy.hiyo.share.hagoshare.utils.a.a(r0);
            r1.setToUid(this.b);
            com.yy.hiyo.share.hagoshare.core.c.a.d(r1);
        }
    }

    public h() {
    }

    public static /* synthetic */ void a(ShareData r0, long r1) {
        h(r0, r1);
    }

    public static /* synthetic */ void b(com.yy.appbase.safelivedata.a r0, List r1) {
        e(r0, r1);
    }

    public static /* synthetic */ void c(long r0, ShareData r2) {
        g(r0, r2);
    }

    private static final void e(com.yy.appbase.safelivedata.a r9, List r10) {
        Intrinsics.checkNotNullParameter(r9, "$result");
        Intrinsics.checkNotNullExpressionValue(r10, "chats");
        ArrayList r0 = new ArrayList();
        Iterator r11 = r10.iterator();
    L4:
        if (r11.hasNext() == false) goto L11;
        Object r1 = r11.next();
        if (((com.yy.hiyo.share.hagoshare.selectpage.main.data.a) r1).e() != 0) goto L8;
        boolean r2 = true;
    L9:
        if (r2 == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        r2 = false;
        goto L9
    L11:
        ArrayList r12 = new ArrayList(r.w(r0, 10));
        Iterator r3 = r0.iterator();
    L13:
        if (r3.hasNext() == false) goto L15;
        com.yy.hiyo.share.hagoshare.selectpage.main.data.a r4 = (com.yy.hiyo.share.hagoshare.selectpage.main.data.a) r3.next();
        r12.add(new com.yy.hiyo.share.ui.b(r4.f(), r4.a(), r4.d(), false));
        goto L13
    L15:
        r9.n(r12);
    }

    private static final void g(long r20, ShareData r22) {
        Intrinsics.checkNotNullParameter(r22, "$shareData");
        n r0 = n.a;
        String r4 = r22.getImgPath();
        HagoShareData r2 = r22.getHagoShareData();
        if (r2 == null) goto L5;
        String r3 = r2.getId();
    L6:
        String r5 = "";
        if (r3 != null) goto L9;
        String r6 = "";
    L10:
        String r7 = r22.getGotoUrl();
        String r8 = r22.getTitle();
        String r9 = r22.getText();
        HagoShareData r10 = r22.getHagoShareData();
        if (r10 == null) goto L13;
        String r11 = r10.getSubTitle();
    L14:
        if (r11 != null) goto L16;
        String r12 = "";
    L17:
        HagoShareData r13 = r22.getHagoShareData();
        if (r13 == null) goto L20;
        String r14 = r13.getType();
    L21:
        if (r14 != null) goto L23;
        String r15 = "";
    L24:
        HagoShareData r16 = r22.getHagoShareData();
        if (r16 == null) goto L27;
        Integer r17 = Integer.valueOf(r16.getSource());
    L28:
        int r18 = CommonExtensionsKt.o(r17);
        HagoShareData r19 = r22.getHagoShareData();
        if (r19 == null) goto L31;
        Boolean r21 = Boolean.valueOf(r19.isCircleIcon());
    L32:
        boolean r110 = com.yy.appbase.extension.a.a(r21);
        HagoShareData r23 = r22.getHagoShareData();
        if (r23 == null) goto L35;
        String r24 = r23.getPluginId();
    L36:
        if (r24 != null) goto L38;
        String r111 = "";
    L39:
        HagoShareData r25 = r22.getHagoShareData();
        if (r25 == null) goto L42;
        String r26 = r25.getSmallUrl();
    L43:
        if (r26 != null) goto L45;
        String r112 = "";
    L46:
        HagoShareData r27 = r22.getHagoShareData();
        if (r27 == null) goto L49;
        String r28 = r27.getExtra();
    L50:
        if (r28 != null) goto L52;
        String r113 = "";
    L53:
        HagoShareData r29 = r22.getHagoShareData();
        if (r29 == null) goto L56;
        String r30 = r29.getReverse();
    L57:
        if (r30 != null) goto L59;
        String r114 = "";
    L60:
        com.yy.hiyo.share.base.utils.a.C2314a r31 = com.yy.hiyo.share.base.utils.a.a;
        HagoShareData r1 = r22.getHagoShareData();
        if (r1 == null) goto L63;
        String r32 = r1.getType();
    L64:
        if (r32 == null) goto L67;
        r5 = r32;
    L67:
        Pair<m, ImMessageDBBean> r33 = r0.p(r20, r4, r6, r7, r8, r9, r12, r15, r18, r110, r111, r112, r113, r114, false, r31.a(r5));
        c0 r34 = ServiceManagerProxy.d();
        if (r34 == null) goto L75;
        com.yy.hiyo.im.r r35 = (com.yy.hiyo.im.r) r34.U(com.yy.hiyo.im.r.class);
        if (r35 == null) goto L76;
        l r36 = r35.wx();
        if (r36 == null) goto L77;
        r36.c((m) r33.first, (ImMessageDBBean) r33.second, null);
        return;
    L77:
        return;
    L76:
        return;
    L75:
        return;
    L63:
        r32 = null;
        goto L64
    L59:
        r114 = r30;
        goto L60
    L56:
        r30 = null;
        goto L57
    L52:
        r113 = r28;
        goto L53
    L49:
        r28 = null;
        goto L50
    L45:
        r112 = r26;
        goto L46
    L42:
        r26 = null;
        goto L43
    L38:
        r111 = r24;
        goto L39
    L35:
        r24 = null;
        goto L36
    L31:
        r21 = null;
        goto L32
    L27:
        r17 = null;
        goto L28
    L23:
        r15 = r14;
        goto L24
    L20:
        r14 = null;
        goto L21
    L16:
        r12 = r11;
        goto L17
    L13:
        r11 = null;
        goto L14
    L9:
        r6 = r3;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    private static final void h(ShareData r28, long r29) {
        Intrinsics.checkNotNullParameter(r28, "$shareData");
        HagoShareData r0 = r28.getHagoShareData();
        if (r0 == null) goto L5;
        String r1 = r0.getId();
    L6:
        String r3 = "";
        if (r1 != null) goto L10;
        r1 = "";
    L10:
        if (EnterParam.isValidCid(r1) == false) goto L33;
        c0 r2 = ServiceManagerProxy.d();
        if (r2 == null) goto L30;
        com.yy.hiyo.channel.base.l r4 = (com.yy.hiyo.channel.base.l) r2.U(com.yy.hiyo.channel.base.l.class);
        if (r4 == null) goto L30;
        HagoShareData r6 = r28.getHagoShareData();
        if (r6 == null) goto L18;
        String r7 = r6.getId();
    L19:
        if (r7 != null) goto L21;
        r7 = "";
    L21:
        com.yy.hiyo.channel.base.service.j r5 = r4.tm(r7);
        if (r5 == null) goto L30;
        com.yy.hiyo.channel.base.service.plugin.a r8 = r5.R2();
        if (r8 == null) goto L30;
        ChannelPluginData r9 = r8.yf();
        if (r9 == null) goto L30;
        if (r9.mode != 15) goto L30;
        boolean r10 = true;
    L31:
        if (r10 == false) goto L33;
        boolean r21 = true;
    L34:
        n r11 = n.a;
        String r12 = r28.getImgPath();
        HagoShareData r13 = r28.getHagoShareData();
        if (r13 == null) goto L37;
        String r14 = r13.getId();
    L38:
        if (r14 != null) goto L40;
        String r15 = "";
    L41:
        String r16 = r28.getGotoUrl();
        String r17 = r28.getTitle();
        String r18 = r28.getText();
        HagoShareData r19 = r28.getHagoShareData();
        if (r19 == null) goto L44;
        String r20 = r19.getSubTitle();
    L45:
        if (r20 != null) goto L47;
        String r110 = "";
    L48:
        HagoShareData r22 = r28.getHagoShareData();
        if (r22 == null) goto L51;
        String r23 = r22.getType();
    L52:
        if (r23 != null) goto L54;
        String r111 = "";
    L55:
        HagoShareData r24 = r28.getHagoShareData();
        if (r24 == null) goto L58;
        Integer r25 = Integer.valueOf(r24.getSource());
    L59:
        int r112 = CommonExtensionsKt.o(r25);
        HagoShareData r26 = r28.getHagoShareData();
        if (r26 == null) goto L62;
        Boolean r27 = Boolean.valueOf(r26.isCircleIcon());
    L63:
        boolean r113 = com.yy.appbase.extension.a.a(r27);
        HagoShareData r30 = r28.getHagoShareData();
        if (r30 == null) goto L66;
        String r31 = r30.getPluginId();
    L67:
        if (r31 != null) goto L69;
        String r114 = "";
    L70:
        HagoShareData r32 = r28.getHagoShareData();
        if (r32 == null) goto L73;
        String r33 = r32.getSmallUrl();
    L74:
        if (r33 != null) goto L76;
        String r210 = "";
    L77:
        com.yy.hiyo.share.base.utils.a.C2314a r34 = com.yy.hiyo.share.base.utils.a.a;
        HagoShareData r35 = r28.getHagoShareData();
        if (r35 == null) goto L80;
        String r36 = r35.getType();
    L81:
        if (r36 == null) goto L84;
        r3 = r36;
    L84:
        Pair r37 = n.H(r11, r29, r12, r15, r16, r17, r18, r110, r111, r112, r113, r114, -1, r210, r21, r34.a(r3), null, null, null, 229376, null);
        c0 r38 = ServiceManagerProxy.d();
        if (r38 == null) goto L92;
        com.yy.hiyo.im.r r39 = (com.yy.hiyo.im.r) r38.U(com.yy.hiyo.im.r.class);
        if (r39 == null) goto L93;
        l r40 = r39.wx();
        if (r40 == null) goto L94;
        r40.c((m) r37.first, (ImMessageDBBean) r37.second, null);
        return;
    L94:
        return;
    L93:
        return;
    L92:
        return;
    L80:
        r36 = null;
        goto L81
    L76:
        r210 = r33;
        goto L77
    L73:
        r33 = null;
        goto L74
    L69:
        r114 = r31;
        goto L70
    L66:
        r31 = null;
        goto L67
    L62:
        r27 = null;
        goto L63
    L58:
        r25 = null;
        goto L59
    L54:
        r111 = r23;
        goto L55
    L51:
        r23 = null;
        goto L52
    L47:
        r110 = r20;
        goto L48
    L44:
        r20 = null;
        goto L45
    L40:
        r15 = r14;
        goto L41
    L37:
        r14 = null;
        goto L38
    L18:
        r7 = null;
    L30:
        r10 = false;
    L33:
        r21 = false;
        goto L34
    L5:
        r1 = null;
        goto L6
    }

    @NotNull
    public final LiveData<List<com.yy.hiyo.share.ui.b>> d() {
        final com.yy.appbase.safelivedata.a r0 = new com.yy.appbase.safelivedata.a();
        new GetRecentSessionUseCase().b(new g(r0));
        return r0;
    }

    public final void f(@NotNull com.yy.hiyo.share.base.c r5, final long r6, @NotNull final ShareData r8, @NotNull Function0<Unit> r9) {
        Intrinsics.checkNotNullParameter(r5, "shareService");
        Intrinsics.checkNotNullParameter(r8, "shareData");
        Intrinsics.checkNotNullParameter(r9, "next");
        boolean r0 = false;
        com.yy.base.logger.m.l("RecentChatShare", "shareTo " + r6, new Object[0]);
        HagoShareData r7 = r8.getHagoShareData();
        if (r7 != null) goto L5;
    L7:
        boolean r10 = false;
    L9:
        if (r10 == false) goto L12;
        Runnable r11 = new e(r6, r8);
    L11:
        u.q(r11);
    L22:
        u.X(new a(r9), 0);
        return;
    L12:
        HagoShareData r12 = r8.getHagoShareData();
        if (r12 != null) goto L15;
    L17:
        if (r0 == true) goto L19;
    L21:
        r11 = new f(r8, r6);
        goto L11
    L19:
        if (r8.getHagoShareData() == null) goto L21;
        u.T(new b(r8, r6), 0, com.yy.weight.extensions.a.C2724a.b.a());
        goto L22
    L15:
        if (r12.getCardType() != 1) goto L17;
        r0 = true;
        goto L17
    L5:
        if (r7.getCardType() != 4) goto L7;
        r10 = true;
        goto L9
    }
}
