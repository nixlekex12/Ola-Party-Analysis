package com.yy.im.module.room;

import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Pair;
import android.webkit.URLUtil;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.data.ImMessageDBBean;
import com.yy.appbase.data.relation.BlacklistInfo;
import com.yy.appbase.thirdreport.ThirdTrackEvent;
import com.yy.base.utils.j1;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.base.utils.x1;
import com.yy.framework.core.ui.AbstractWindow;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public abstract class e extends com.yy.framework.core.l {

    @NotNull
    private final String a;
    private long b;

    @Nullable
    private com.yy.hiyo.im.h c;

    @NotNull
    private final com.yy.appbase.service.callback.m d;

    public static final class a implements com.yy.appbase.service.callback.m {
        final /* synthetic */ e a;

        /* JADX INFO: renamed from: com.yy.im.module.room.e$a$a, reason: collision with other inner class name */
        public static final class C2566a implements com.yy.hiyo.im.base.k.c {
            final /* synthetic */ e a;
            final /* synthetic */ String b;
            final /* synthetic */ long c;
            final /* synthetic */ int d;
            final /* synthetic */ int e;
            final /* synthetic */ com.yy.im.model.a f;

            C2566a(e r1, String r2, long r3, int r5, int r6, com.yy.im.model.a r7) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r5;
                this.e = r6;
                this.f = r7;
            }

            public static /* synthetic */ void d(com.yy.im.model.a r0, long r1, e r3) {
                e(r0, r1, r3);
            }

            private static final void e(com.yy.im.model.a r2, long r3, e r5) {
                Intrinsics.checkNotNullParameter(r5, "this$0");
                r2.a.setStatus(1);
                r2.a.setToUserId(r3);
                ImMessageDBBean r4 = r2.a;
                Intrinsics.checkNotNullExpressionValue(r4, "data.message");
                r5.AO(r4);
            }

            @Override // com.yy.hiyo.im.base.k.c
            public void a(@NotNull String r3, int r4, @Nullable Exception r5) {
                Intrinsics.checkNotNullParameter(r3, "path");
                final com.yy.im.model.a r6 = this.f;
                final long r7 = this.c;
                final e r0 = this.a;
                com.yy.base.taskexecutor.u.W(new d(r6, r7, r0));
            }

            @Override // com.yy.hiyo.im.base.k.c
            public void b(@NotNull String r16, @Nullable String r17) {
                Intrinsics.checkNotNullParameter(r16, "path");
                this.a.FO(r16, r17, this.b, this.c, null, "", this.d, this.e, 0, null, 0);
                this.a.yO();
            }

            @Override // com.yy.hiyo.im.base.k.c
            public void c(@NotNull String r1, int r2, int r3) {
                Intrinsics.checkNotNullParameter(r1, "path");
            }
        }

        a(e r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(@Nullable String r13) {
            if (com.yy.base.utils.r.e(r13) == true) goto L6;
            BitmapFactory.Options r0 = new BitmapFactory.Options();
            r0.inJustDecodeBounds = true;
            x1.e(r13, r0);
            int r1 = r0.outWidth;
            int r2 = r0.outHeight;
            String r4 = r13 + System.currentTimeMillis();
            com.yy.im.model.a r9 = com.yy.im.module.room.utils.b.r(r13, r4, r1, r2);
            e r3 = this.a;
            Intrinsics.checkNotNullExpressionValue(r9, RemoteMessageConst.DATA);
            r3.zO(r9);
            new com.yy.hiyo.im.base.k().b(r13, new C2566a(this.a, r4, this.a.wO(), r1, r2, r9), r1, r2);
            return;
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void j8() {
            com.yy.appbase.service.callback.l.b(this);
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void onBackPress() {
            com.yy.appbase.service.callback.l.a(this);
        }
    }

    public e(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.a = "BaseMessageController";
        this.d = new a(this);
    }

    private final void BO() {
        ((com.yy.hiyo.camera.base.a) getServiceManager().U(com.yy.hiyo.camera.base.a.class)).xx("FTImSelectImage", this.d, 5);
    }

    private final void CO(final String r17, final String r18, final String r19, final long r20, final String r22, final String r23, final int r24, final int r25, final int r26, final String r27, final int r28) {
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L6;
        com.yy.base.taskexecutor.u.W(new b());
        return;
    L6:
        com.yy.base.taskexecutor.u.q(new c(r17, r18, r19, r20, r22, r23, r24, r25, r26, r27, r28, this));
        com.yy.appbase.thirdreport.h.a.f(new ThirdTrackEvent().a("send_message"));
    }

    private static final void DO() {
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
    }

    private static final void EO(String r19, String r20, String r21, long r22, String r24, String r25, int r26, int r27, int r28, String r29, int r30, e r31) {
        Intrinsics.checkNotNullParameter(r31, "this$0");
        Pair r0 = com.yy.hiyo.im.n.w(com.yy.hiyo.im.n.a, r19, r20, true, r21, r22, r24, r25, r26, r27, r28, r29, r30, false, null, false, 16384, null);
        ((com.yy.hiyo.im.r) r31.getServiceManager().U(com.yy.hiyo.im.r.class)).wx().c((com.yy.hiyo.im.base.m) r0.first, (ImMessageDBBean) r0.second, null);
    }

    private final void GO(final String r19, final long r20, final String r22, final String r23) {
        if (com.yy.base.utils.network.g.N(this.mContext) == true) goto L5;
        com.yy.appbase.ui.toast.h.c(x0.k(R.string.network_error), 0);
    L5:
        if (r19 != null) goto L7;
    L27:
        com.yy.base.taskexecutor.u.q(new com.yy.im.module.room.a(r19, r20, r22, r23, this));
        com.yy.appbase.thirdreport.h r0 = com.yy.appbase.thirdreport.h.a;
        r0.f(new ThirdTrackEvent().a("send_message"));
        r0.f(new ThirdTrackEvent().a("IM_Send_Message"));
        return;
    L7:
        if (r19.length() <= 15) goto L27;
        if (kotlin.text.h.P(r19, "[image]", false, 2, null) == false) goto L27;
        if (kotlin.text.h.y(r19, "[/image]", false, 2, null) == false) goto L27;
        String r13 = r19.substring(7, r19.length() - 8);
        Intrinsics.checkNotNullExpressionValue(r13, "this as java.lang.String…ing(startIndex, endIndex)");
        if (URLUtil.isHttpUrl(r13) == false) goto L15;
    L16:
        String r16 = r13 + System.currentTimeMillis();
        Uri r1 = Uri.parse(r13);     // Catch: Exception -> L23
        FO(null, r13, r16, r20, r22, r23, p1.N(r1.getQueryParameter("width")), p1.N(r1.getQueryParameter("height")), 0, null, 0);     // Catch: Exception -> L21
        return;
    L21:
        e = e;
    L25:
        e.printStackTrace();
        com.yy.base.logger.m.l(this.a, "发送图片失败:" + e, new Object[0]);
        FO(null, r13, r16, r20, r22, r23, 0, 0, 0, null, 0);
        return;
    L23:
        e = e;
        goto L25
    L15:
        if (URLUtil.isHttpsUrl(r13) == false) goto L27;
        goto L16
    }

    private static final void HO(String r12, long r13, String r15, String r16, e r17) {
        Intrinsics.checkNotNullParameter(r17, "this$0");
        Pair r0 = com.yy.hiyo.im.n.K(com.yy.hiyo.im.n.a, r12, r13, r15, r16, null, false, 32, null);
        ((com.yy.hiyo.im.r) r17.getServiceManager().U(com.yy.hiyo.im.r.class)).wx().c((com.yy.hiyo.im.base.m) r0.first, (ImMessageDBBean) r0.second, null);
    }

    public static /* synthetic */ void tO(String r0, long r1, String r3, String r4, e r5) {
        HO(r0, r1, r3, r4, r5);
    }

    public static /* synthetic */ void uO(String r0, String r1, String r2, long r3, String r5, String r6, int r7, int r8, int r9, String r10, int r11, e r12) {
        EO(r0, r1, r2, r3, r5, r6, r7, r8, r9, r10, r11, r12);
    }

    public static /* synthetic */ void vO() {
        DO();
    }

    private final boolean xO(long r8) {
        Iterator<BlacklistInfo> r0 = ((com.yy.hiyo.relation.base.a) getServiceManager().U(com.yy.hiyo.relation.base.a.class)).M().getBlacklist().iterator();
    L4:
        if (r0.hasNext() == false) goto L11;
        BlacklistInfo r1 = r0.next();
        if (r1.getUid() != r8) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == false) goto L4;
    L12:
        if (r1 != null) goto L21;
        return false;
    L21:
        return true;
    L8:
        r4 = false;
        goto L9
    L11:
        r1 = null;
        goto L12
    }

    public abstract void AO(@NotNull ImMessageDBBean r1);

    public void FO(@Nullable String r3, @Nullable String r4, @Nullable String r5, long r6, @Nullable String r8, @Nullable String r9, int r10, int r11, int r12, @Nullable String r13, int r14) {
        if (xO(this.b) == false) goto L5;
        j1.e(this.mContext, x0.k(R.string.im_add_black_tips));
        return;
    L5:
        CO(r3, r4, r5, r6, r8, r9, r10, r11, r12, r13, r14);
    }

    public void IF(@Nullable String r3, long r4, @Nullable String r6, @Nullable String r7) {
        if (xO(this.b) == false) goto L5;
        j1.e(this.mContext, x0.k(R.string.im_add_black_tips));
        return;
    L5:
        GO(r3, r4, r6, r7);
    }

    protected final void IO(long r1) {
        this.b = r1;
    }

    public void Vu() {
        if (xO(this.b) == false) goto L5;
        j1.e(this.mContext, x0.k(R.string.im_add_black_tips));
        return;
    L5:
        BO();
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        this.c = null;
    }

    protected final long wO() {
        return this.b;
    }

    protected void yO() {
    }

    public abstract void zO(@NotNull com.yy.im.model.a r1);
}
