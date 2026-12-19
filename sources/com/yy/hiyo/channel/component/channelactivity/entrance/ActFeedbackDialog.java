package com.yy.hiyo.channel.component.channelactivity.entrance;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.utils.e0;
import com.yy.hiyo.channel.databinding.e1;
import com.yy.hiyo.proto.p0;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.FeedbackInfo;
import net.ihago.channel.srv.callact.FeedbackReq;
import net.ihago.channel.srv.callact.FeedbackSource;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActFeedbackDialog implements com.yy.framework.core.ui.dialog.frame.f {
    private Dialog a;
    private e1 b;

    @NotNull
    private final me.drakeet.multitype.f c;

    @Nullable
    private Function0<Unit> d;

    @NotNull
    private String f;

    @NotNull
    private String g;

    public static final class a extends RecyclerView.l {
        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(@NotNull Rect r2, @NotNull View r3, @NotNull RecyclerView r4, @NotNull RecyclerView.x r5) {
            Intrinsics.checkNotNullParameter(r2, "outRect");
            Intrinsics.checkNotNullParameter(r3, "view");
            Intrinsics.checkNotNullParameter(r4, "parent");
            Intrinsics.checkNotNullParameter(r5, "state");
            super.getItemOffsets(r2, r3, r4, r5);
            int r6 = r4.getChildAdapterPosition(r3);
            if (e0.i() == true) goto L6;
            if (r6 == 0) goto L9;
            r2.left = CommonExtensionsKt.d(5).intValue();
            return;
        L9:
            return;
        L6:
            if (r6 == 0) goto L11;
            r2.right = CommonExtensionsKt.d(5).intValue();
            return;
        }
    }

    public ActFeedbackDialog() {
        this.c = new me.drakeet.multitype.f();
        this.f = "";
        this.g = "";
    }

    public static /* synthetic */ void a(ActFeedbackDialog r0, View r1) {
        f(r0, r1);
    }

    public static final /* synthetic */ Dialog b(ActFeedbackDialog r0) {
        return r0.a;
    }

    public static final /* synthetic */ void c(ActFeedbackDialog r0, com.yy.hiyo.channel.component.channelactivity.entrance.a r1) {
        r0.h(r1);
    }

    private final void e() {
        e1 r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        r0.b.setOnClickListener(new d(this));
    }

    private static final void f(ActFeedbackDialog r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Dialog r2 = r0.a;
        if (r2 != null) goto L5;
        Intrinsics.x("mDialog");
        r2 = null;
    L5:
        r2.dismiss();
    }

    private final void g(Context r6) {
        e1 r0 = this.b;
        e1 r1 = null;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        r0.d.setLayoutManager(new LinearLayoutManager(r6, 0, false));
        e1 r7 = this.b;
        if (r7 != null) goto L8;
        Intrinsics.x("binding");
        r7 = null;
    L8:
        r7.d.setAdapter(this.c);
        this.c.w(com.yy.hiyo.channel.component.channelactivity.entrance.a.class, c.f.b(new ActFeedbackDialog$initRecyclerView$1(this)));
        e1 r8 = this.b;
        if (r8 != null) goto L11;
        Intrinsics.x("binding");
    L12:
        r1.d.addItemDecoration(new a());
        return;
    L11:
        r1 = r8;
        goto L12
    }

    private final void h(com.yy.hiyo.channel.component.channelactivity.entrance.a r10) {
        FeedbackReq r11 = new FeedbackReq.Builder().act_id(this.f).info(new FeedbackInfo.Builder().source(Integer.valueOf(FeedbackSource.FS_ROOM.getValue())).appraise_id(r10.a()).build()).build();
        p0.a r0 = p0.a;
        Object r1 = net.ihago.channel.srv.callact.a.class.newInstance();
        Intrinsics.checkNotNullExpressionValue(r1, "T::class.java.newInstance()");
        Intrinsics.checkNotNullExpressionValue(r11, HiAnalyticsConstant.Direction.REQUEST);
        ((net.ihago.channel.srv.callact.a) ((com.yy.hiyo.proto.l) r1)).g(r11).a().a(ActFeedbackDialog$reportResult$1.INSTANCE).a(ActFeedbackDialog$reportResult$2.INSTANCE);
        com.yy.hiyo.cactivity.base.report.a.l(com.yy.hiyo.cactivity.base.report.a.a, "room_activity_feedback_click", this.g, this.f, 0, null, 24, null);
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ void beforeShow(Dialog r1) {
        com.yy.framework.core.ui.dialog.frame.e.a(this, r1);
    }

    @NotNull
    public final String d() {
        return this.g;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public /* synthetic */ int getId() {
        return com.yy.framework.core.ui.dialog.frame.e.b(this);
    }

    public final void i(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.f = r2;
    }

    @Override // com.yy.framework.core.ui.dialog.frame.f
    public void init(@NotNull Dialog r5) {
        Intrinsics.checkNotNullParameter(r5, "dialog");
        Window r0 = r5.getWindow();
        e1 r1 = null;
        if (r0 == null) goto L5;
        WindowManager.LayoutParams r2 = r0.getAttributes();
    L6:
        if (r2 == null) goto L8;
        r2.gravity = 80;
        r2.width = -1;
        Window r3 = r5.getWindow();
        Intrinsics.e(r3);
        r3.setAttributes(r2);
    L8:
        this.a = r5;
        LayoutInflater r4 = LayoutInflater.from(r5.getContext());
        Window r6 = r5.getWindow();
        if (r6 == null) goto L11;
        View r7 = r6.getDecorView();
    L13:
        if ((r7 instanceof ViewGroup) == false) goto L15;
        ViewGroup r8 = (ViewGroup) r7;
    L16:
        e1 r9 = e1.c(r4, r8, false);
        Intrinsics.checkNotNullExpressionValue(r9, "inflate(\n            Lay…iewGroup, false\n        )");
        this.b = r9;
        if (r9 != null) goto L19;
        Intrinsics.x("binding");
    L20:
        r5.setContentView(r1.b());
        r5.setCancelable(true);
        e();
        Context r10 = r5.getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "dialog.context");
        g(r10);
        Function0<Unit> r11 = this.d;
        if (r11 == null) goto L24;
        r11.invoke();
        return;
    L24:
        return;
    L19:
        r1 = r9;
        goto L20
    L15:
        r8 = null;
        goto L16
    L11:
        r7 = null;
        goto L13
    L5:
        r2 = null;
        goto L6
    }

    public final void j(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.g = r2;
    }

    public final void k(@NotNull String r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.URL);
        e1 r0 = this.b;
        if (r0 != null) goto L5;
        Intrinsics.x("binding");
        r0 = null;
    L5:
        com.yy.base.imageloader.g.C(r0.c, r3, 20, 20);
    }

    public final void l(@NotNull List<com.yy.hiyo.channel.component.channelactivity.entrance.a> r2) {
        Intrinsics.checkNotNullParameter(r2, "dataList");
        this.c.y(r2);
    }

    public final void m(@Nullable Function0<Unit> r1) {
        this.d = r1;
    }
}
