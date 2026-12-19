package com.yy.hiyo.share.hagoshare.selectpage;

import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.p1;
import com.yy.framework.core.l;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.v;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.im.r;
import com.yy.hiyo.share.base.g;
import com.yy.hiyo.share.hagoshare.data.CardData;
import com.yy.hiyo.share.hagoshare.selectpage.main.ui.ShareSelectorWindow;
import com.yy.hiyo.share.hagoshare.selectpage.main.ui.h;
import com.yy.hiyo.share.t;
import com.yy.socialplatformbase.callback.m;
import com.yy.socialplatformbase.data.HagoShareData;
import com.yy.socialplatformbase.data.ShareData;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.j0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class ShareSelectorController extends l implements h {

    @Nullable
    private ShareSelectorWindow a;

    @Nullable
    private g b;
    private boolean c;

    @Nullable
    private m d;

    public static final class a implements com.yy.socialplatformbase.callback.h {
        final /* synthetic */ ShareSelectorController a;
        final /* synthetic */ CardData b;
        final /* synthetic */ com.yy.hiyo.share.hagoshare.selectpage.main.data.a c;

        a(ShareSelectorController r1, CardData r2, com.yy.hiyo.share.hagoshare.selectpage.main.data.a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // com.yy.socialplatformbase.callback.h
        public void a(boolean r3) {
            if (r3 == false) goto L5;
            ShareSelectorController.vO(this.a, this.b, this.c);
            return;
        }
    }

    public ShareSelectorController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "environment");
        super(r2);
    }

    private static final void AO(long r2, ShareSelectorController r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.appbase.im.b r0 = new com.yy.appbase.im.b(r2, 0);
        ((r) r4.getServiceManager().U(r.class)).cJ(r0);
    }

    private final void BO(CardData r5, com.yy.hiyo.share.hagoshare.selectpage.main.data.a r6) {
        m r0 = this.d;
        if (r0 == null) goto L6;
        if (r0 == null) goto L7;
        r0.a(r6.f(), new a(this, r5, r6));
    L7:
        b.a.g(r5.getSource());
        return;
    L6:
        CO(r5, r6);
        goto L7
    }

    private final void CO(CardData r8, com.yy.hiyo.share.hagoshare.selectpage.main.data.a r9) {
        int r0 = r9.e();
        if (r0 != 0) goto L5;
        String r1 = r9.a();
    L9:
        int r2 = r9.e();
        String r4 = r9.d();
        Context r6 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r6, "mContext");
        com.yy.hiyo.share.hagoshare.dialog.c r3 = new com.yy.hiyo.share.hagoshare.dialog.c(r2, r1, r4, r8, r6);
        r3.H(new ShareSelectorController$realHandleRecentSessionClick$1$1(r9, r8, this));
        r3.F(new ShareSelectorController$realHandleRecentSessionClick$1$2(this));
        r3.show();
        return;
    L5:
        if (r0 == 1) goto L7;
        r1 = "";
        goto L9
    L7:
        r1 = r9.b();
        goto L9
    }

    public static /* synthetic */ void tO(long r0, ShareSelectorController r2) {
        AO(r0, r2);
    }

    public static final /* synthetic */ g uO(ShareSelectorController r0) {
        return r0.b;
    }

    public static final /* synthetic */ void vO(ShareSelectorController r0, CardData r1, com.yy.hiyo.share.hagoshare.selectpage.main.data.a r2) {
        r0.CO(r1, r2);
    }

    private final void wO(boolean r3) {
        if (this.c == false) goto L5;
        getActivity().moveTaskToBack(true);
    L5:
        xO(r3);
    }

    private final void xO(boolean r4) {
        if (this.mWindowMgr.j(this.a) == false) goto L8;
        ShareSelectorWindow r0 = this.a;
        if (r0 == null) goto L9;
        this.mWindowMgr.n(r0, false);
        this.mWindowMgr.p(r4, this.a);
        return;
    L9:
        return;
    }

    private final void yO() {
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        ShareSelectorWindow r0 = new ShareSelectorWindow(r1, this);
        r0.setUiCallback(this);
        this.a = r0;
    }

    private final void zO(final long r4) {
        if (r4 <= 0) goto L6;
        u.X(new c(r4, this), 300);
        return;
    }

    @Override // com.yy.hiyo.share.hagoshare.selectpage.main.ui.h
    public void GC(@NotNull CardData r7, @NotNull com.yy.hiyo.share.hagoshare.selectpage.main.data.a r8) {
        Intrinsics.checkNotNullParameter(r7, "cardData");
        Intrinsics.checkNotNullParameter(r8, "item");
        BO(r7, r8);
        g r0 = this.b;
        if (r0 == null) goto L6;
        g.a r2 = new g.a(4, "click");
        r2.f(r8.f());
        r2.e(r8.c());
        r0.a(r2);
    L6:
        if (4 == r7.getSource()) goto L10;
        if (3 == r7.getSource()) goto L10;
    L12:
        b.a.j(r7.getSource());
        y r9 = y.a(com.yy.appbase.notify.a.E0);
        Boolean r4 = Boolean.TRUE;
        r9.b = j0.k(new Pair[]{o.a("channel_id", 13), o.a("target_type", "im"), o.a("recent_chat", r4), o.a("second_page", r4), o.a("hago_channel_id", r8.c()), o.a("target_uid", Long.valueOf(r8.f()))});
        z.i().l(r9);
        return;
    L10:
        if (r8.e() != 0) goto L12;
        b.a.n();
        goto L12
    }

    @Override // com.yy.hiyo.share.hagoshare.selectpage.main.ui.h
    public void M4() {
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.G;
        com.yy.hiyo.channel.base.bean.create.a r1 = com.yy.hiyo.channel.base.bean.create.a.b("", com.yy.hiyo.channel.base.bean.create.a.b.i);
        r1.t = 8;
        r0.obj = r1;
        v.r().v(r0);
    }

    @Override // com.yy.hiyo.share.hagoshare.selectpage.main.ui.h
    public void R3(@NotNull CardData r5) {
        Intrinsics.checkNotNullParameter(r5, "cardData");
        Message r0 = Message.obtain();
        r0.what = t.b;
        r0.obj = new com.yy.hiyo.share.hagoshare.data.a(r5, j0.h(), this.b);
        sendMessage(r0);
        b.a.l(r5.getSource());
    }

    @Override // com.yy.hiyo.share.hagoshare.selectpage.main.ui.h
    public void d() {
        wO(true);
        g r0 = this.b;
        if (r0 == null) goto L6;
        r0.a(new g.a(2, "click back"));
        return;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r10) {
        super.handleMessage(r10);
        ShareData r0 = null;
        g r1 = null;
        g r2 = null;
        CardData r3 = null;
        if (r10 == null) goto L5;
        Integer r4 = Integer.valueOf(r10.what);
    L6:
        int r5 = com.yy.framework.core.d.MSG_SHARE_SELECT_PAGE;
        boolean r6 = true;
        boolean r7 = false;
        if (r4 != null) goto L10;
    L38:
        int r8 = com.yy.framework.core.d.MSG_SHARE_FRIEND_PAGE;
        if (r4 != null) goto L42;
    L66:
        int r9 = t.c;
        if (r4 != null) goto L70;
    L83:
        int r11 = com.yy.framework.core.d.MSG_SHARE_NATIVE_DIRECTLY;
        if (r4 != null) goto L87;
        return;
    L87:
        if (r4.intValue() != r11) goto L116;
        Object r12 = r10.getData().get("share_data");
        if ((r12 instanceof ShareData) == false) goto L91;
        r0 = (ShareData) r12;
    L91:
        if (r0 == null) goto L117;
        HagoShareData r13 = r0.getHagoShareData();
        if (r13 == null) goto L120;
        String r14 = r13.getToId();
        if (r14 != null) goto L98;
    L99:
        r7 = true;
    L100:
        if (r7 == false) goto L102;
        return;
    L102:
        CardData r15 = com.yy.hiyo.share.hagoshare.utils.a.a(r13);
        int r16 = r13.getSharePlatform();
        if (r16 != 1) goto L105;
        r15.setToUid(p1.X(r13.getToId()));
        com.yy.hiyo.share.hagoshare.core.c.a.d(r15);
        return;
    L105:
        if (r16 != 2) goto L121;
        String r17 = r13.getToId();
        Intrinsics.e(r17);
        r15.setToChannelId(r17);
        com.yy.hiyo.share.hagoshare.core.c.a.c(r15);
        return;
    L121:
        return;
    L98:
        if (kotlin.text.h.C(r14) == false) goto L100;
    L120:
        return;
    L117:
        return;
    L116:
        return;
    L70:
        if (r4.intValue() != r9) goto L83;
        Object r18 = r10.obj;
        if ((r18 instanceof CardData) == false) goto L74;
        r3 = (CardData) r18;
    L74:
        if (r3 != null) goto L76;
        return;
    L76:
        this.c = false;
        int r19 = r10.arg1;
        wO(false);
        if (r19 == 0) goto L79;
        return;
    L79:
        if (4 != r3.getSource()) goto L81;
    L82:
        zO(r3.getToUid());
        return;
    L81:
        if (3 == r3.getSource()) goto L82;
        return;
    L42:
        if (r4.intValue() != r8) goto L66;
        Object r20 = r10.getData().get("share_data");
        if ((r20 instanceof ShareData) == false) goto L46;
        ShareData r21 = (ShareData) r20;
    L47:
        if (r21 != null) goto L49;
        return;
    L49:
        HagoShareData r22 = r21.getHagoShareData();
        if (r22 != null) goto L52;
        return;
    L52:
        int r23 = r22.getSource();
        if (r23 == 3) goto L57;
        if (r23 == 4) goto L57;
    L55:
        r6 = false;
    L58:
        this.c = r6;
        Object r110 = r10.obj;
        if ((r110 instanceof g) == false) goto L61;
        r2 = (g) r110;
    L61:
        this.b = r2;
        Message r111 = Message.obtain();
        r111.what = t.b;
        CardData r24 = com.yy.hiyo.share.hagoshare.utils.a.a(r22);
        Map<String, Object> r25 = r21.getExtMap();
        if (r25 != null) goto L64;
        r25 = j0.h();
    L65:
        r111.obj = new com.yy.hiyo.share.hagoshare.data.a(r24, r25, this.b);
        sendMessage(r111);
        return;
    L64:
        Intrinsics.checkNotNullExpressionValue(r25, "shareData.extMap ?: emptyMap()");
    L57:
        if (r22.getShowingDialog() == true) goto L55;
    L46:
        r21 = null;
        goto L47
    L10:
        if (r4.intValue() != r5) goto L38;
        Object r26 = r10.getData().get("share_data");
        if ((r26 instanceof ShareData) == false) goto L14;
        ShareData r27 = (ShareData) r26;
    L15:
        if (r27 == null) goto L37;
        HagoShareData r28 = r27.getHagoShareData();
        if (r28 == null) goto L110;
        int r29 = r28.getSource();
        if (r29 == 3) goto L24;
        if (r29 == 4) goto L24;
    L26:
        this.c = r7;
        com.yy.hiyo.share.hagoshare.selectpage.a.a.c(r28);
        this.d = r28.getSelectInterceptor();
        Object r112 = r10.obj;
        if ((r112 instanceof g) == false) goto L29;
        r1 = (g) r112;
    L29:
        this.b = r1;
        if (this.a != null) goto L32;
        yO();
    L32:
        ShareSelectorWindow r113 = this.a;
        if (r113 == null) goto L36;
        r113.setCardData(com.yy.hiyo.share.hagoshare.utils.a.a(r28));
    L36:
        this.mWindowMgr.r(this.a, true);
        b.a.f(r28.getSource());
        return;
    L24:
        if (r28.getShowingDialog() == true) goto L26;
        r7 = true;
        goto L26
    L110:
        return;
    L37:
        return;
    L14:
        r27 = null;
        goto L15
    L5:
        r4 = null;
        goto L6
    }

    @Override // com.yy.hiyo.share.hagoshare.selectpage.main.ui.h
    public void lB(@NotNull CardData r4) {
        Intrinsics.checkNotNullParameter(r4, "cardData");
        Message r0 = Message.obtain();
        r0.what = t.a;
        r0.obj = this.b;
        Bundle r1 = new Bundle();
        r1.putParcelable("card_data", r4);
        r0.setData(r1);
        sendMessage(r0);
        b.a.k(r4.getSource());
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowAttach(@Nullable AbstractWindow r4) {
        super.onWindowAttach(r4);
        ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).dg().l(4, 5000);
    }

    @Override // com.yy.framework.core.b
    protected boolean onWindowBackKeyEvent() {
        g r0 = this.b;
        if (r0 == null) goto L5;
        r0.a(new g.a(2, "back key world"));
    L5:
        wO(true);
        return true;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r4) {
        super.onWindowDetach(r4);
        ((com.yy.hiyo.channel.base.l) getServiceManager().U(com.yy.hiyo.channel.base.l.class)).dg().a(4);
        this.a = null;
        g r5 = this.b;
        if (r5 == null) goto L6;
        r5.a(new g.a(5, "close"));
        return;
    }
}
