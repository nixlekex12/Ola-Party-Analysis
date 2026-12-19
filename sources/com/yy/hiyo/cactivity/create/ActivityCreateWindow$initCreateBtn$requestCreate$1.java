package com.yy.hiyo.cactivity.create;

import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import common.Detail;
import common.DetailTypeURI;
import common.Result;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.AwardConfig;
import net.ihago.channel.srv.callact.CreateRes;
import net.ihago.channel.srv.callact.ECode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActivityCreateWindow$initCreateBtn$requestCreate$1 implements com.yy.appbase.callback.b<CreateRes> {
    final /* synthetic */ ActivityCreateWindow a;
    final /* synthetic */ List<AwardConfig> b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ECode.values().length];
            r0[ECode.ALREADY_HAVE_ACT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L9:
            r0[ECode.BALANCE_EXHAUSTED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L5:
            a = r0;
        }
    }

    ActivityCreateWindow$initCreateBtn$requestCreate$1(ActivityCreateWindow r1, List<AwardConfig> r2) {
        this.a = r1;
        this.b = r2;
    }

    public static /* synthetic */ void a(ActivityCreateWindow r0) {
        d(r0);
    }

    public static final /* synthetic */ void b(ActivityCreateWindow$initCreateBtn$requestCreate$1 r0) {
        r0.c();
    }

    private final void c() {
        if (this.a.getCreateParam().b() == false) goto L5;
        ActivityCreateWindow.Oc(this.a).VG().h(this.a.getCreateParam().a());
    L6:
        final ActivityCreateWindow r0 = this.a;
        Runnable r1 = new k(r0);
        if (this.a.getCreateParam().b() == false) goto L9;
        long r2 = 2000;
    L10:
        com.yy.base.taskexecutor.u.X(r1, r2);
        return;
    L9:
        r2 = 300;
        goto L10
    L5:
        ActivityCreateWindow.Oc(this.a).F3().c(new com.yy.hiyo.cactivity.base.param.d(this.a.getCreateParam().a()));
        goto L6
    }

    private static final void d(ActivityCreateWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        com.yy.framework.core.ui.dialog.frame.h r0 = r4.getDialogManager();
        com.yy.appbase.ui.dialog.e0 r1 = new com.yy.appbase.ui.dialog.e0();
        r1.f();
        String r2 = x0.k(R.string.ca_activity_need_review_tip);
        Intrinsics.checkNotNullExpressionValue(r2, "getString(R.string.ca_activity_need_review_tip)");
        r1.q(r2);
        r0.x(r1);
        r4.getCallBacks().Uf();
    }

    @Override // com.yy.appbase.callback.b
    public /* bridge */ /* synthetic */ void O1(CreateRes r1, Object[] r2) {
        e(r1, r2);
    }

    @Override // com.yy.appbase.callback.b
    public void W8(int r5, @Nullable String r6, @NotNull Object... r7) {
        Intrinsics.checkNotNullParameter(r7, "ext");
        boolean r0 = false;
        com.yy.base.logger.m.d("ActivityCreateWindow", "onFail: " + r5 + ", " + ECode.fromValue(r5) + ", " + r6, new Object[0]);
        this.a.id();
        ECode r8 = ECode.fromValue(r5);
        if (r8 != null) goto L5;
        int r9 = -1;
    L7:
        if (r9 != 1) goto L9;
        com.yy.framework.core.ui.dialog.frame.h r10 = this.a.getDialogManager();
        com.yy.appbase.ui.dialog.e0 r11 = new com.yy.appbase.ui.dialog.e0();
        r11.f();
        String r12 = x0.k(R.string.ca_activity_alreay_have_in_same_time);
        Intrinsics.checkNotNullExpressionValue(r12, "getString(R.string.ca_ac…alreay_have_in_same_time)");
        r11.q(r12);
        r10.x(r11);
        return;
    L9:
        if (r9 == 2) goto L47;
        Object r13 = kotlin.collections.j.H(r7);
        Object r1 = null;
        if ((r13 instanceof CreateRes) == false) goto L13;
        CreateRes r14 = (CreateRes) r13;
    L14:
        if (r14 == null) goto L16;
        String r15 = r14.award_error_reason;
    L17:
        if (r15 != null) goto L20;
        r15 = "";
    L20:
        if (r15.length() <= 0) goto L22;
        boolean r16 = true;
    L23:
        if (r16 == false) goto L25;
        com.yy.framework.core.ui.dialog.frame.h r17 = this.a.getDialogManager();
        com.yy.appbase.ui.dialog.e0 r2 = new com.yy.appbase.ui.dialog.e0();
        r2.f();
        r2.p(true);
        Intrinsics.e(r14);
        String r18 = r14.award_error_reason;
        Intrinsics.checkNotNullExpressionValue(r18, "res!!.award_error_reason");
        r2.q(r18);
        r17.x(r2);
        return;
    L25:
        if (r14 == null) goto L43;
        Result r19 = r14.result;
        if (r19 == null) goto L43;
        List<Detail> r20 = r19.details;
        if (r20 == null) goto L43;
        Iterator<T> r21 = r20.iterator();
    L32:
        if (r21.hasNext() == false) goto L42;
        Object r22 = r21.next();
        int r3 = DetailTypeURI.DETAIL_TYPE_URI_LOCALIZE_MESSAGE.getValue();
        Integer r4 = ((Detail) r22).type_uri;
        if (r4 != null) goto L37;
    L39:
        boolean r23 = false;
    L40:
        if (r23 == false) goto L32;
        r1 = r22;
        goto L42
    L37:
        if (r3 != r4.intValue()) goto L39;
        r23 = true;
    L42:
        r1 = (Detail) r1;
    L43:
        if (r1 != null) goto L45;
        r0 = true;
    L45:
        if (r0 == false) goto L56;
        ToastUtils.l(com.yy.base.g.b, R.string.c_a_create_fail);
        return;
    L56:
        return;
    L22:
        r16 = false;
        goto L23
    L16:
        r15 = null;
        goto L17
    L13:
        r14 = null;
        goto L14
    L47:
        ActivityCreateWindow_AwardKt.L(this.a);
        return;
    L5:
        r9 = a.a[r8.ordinal()];
        goto L7
    }

    public void e(@Nullable CreateRes r1, @NotNull Object... r2) {
        Intrinsics.checkNotNullParameter(r2, "ext");
        this.a.id();
        if ((!this.b.isEmpty()) == false) goto L5;
        ActivityCreateWindow_AwardKt.J(this.a, new ActivityCreateWindow$initCreateBtn$requestCreate$1$onSuccess$1(this));
        return;
    L5:
        c();
    }
}
