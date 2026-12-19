package com.yy.hiyo.tools.revenue.roomfloatmsg.ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.utils.ToastUtils;
import com.yy.hiyo.channel.widget.RoomFollowView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class t extends d {

    @NotNull
    public static final b z = null;

    @NotNull
    private final com.yy.hiyo.tools.revenue.databinding.f y;

    public static final class a implements RoomFollowView.b {
        final /* synthetic */ Context a;
        final /* synthetic */ t b;

        a(Context r1, t r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void b(t r0) {
            c(r0);
        }

        private static final void c(t r1) {
            Intrinsics.checkNotNullParameter(r1, "this$0");
            r1.exit();
        }

        @Override // com.yy.hiyo.channel.widget.RoomFollowView.b
        public void a(int r4) {
            ToastUtils.l(this.a, R.string.tips_subscr_success);
            final t r5 = this.b;
            com.yy.base.taskexecutor.u.X(new s(r5), 1000);
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        z = new b(null);
    }

    public t(@NotNull Context r4, @NotNull com.yy.hiyo.tools.revenue.roomfloatmsg.a r5, @NotNull com.yy.appbase.roomfloat.c r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "callback");
        Intrinsics.checkNotNullParameter(r6, "msgInfo");
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.Notification.CHANNEL_ID);
        super(r4, r5, r6, r7);
        Context r8 = getContext();
        Intrinsics.checkNotNullExpressionValue(r8, "context");
        LayoutInflater r9 = LayoutInflater.from(r8);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.tools.revenue.databinding.f r10 = com.yy.hiyo.tools.revenue.databinding.f.b(r9, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r10, "bindingInflate(this, Flo…RoomViewBinding::inflate)");
        this.y = r10;
        setLlContainer(r10.b);
        r10.c.t3(r6.c0(), true, new a(r4, this));
        S3();
        ViewGroup r11 = getLlContainer();
        if (r11 == null) goto L10;
        r11.setOnClickListener(new q());
    L10:
        r10.d.setOnClickListener(new r(this));
        K3();
        L3();
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r8, e);
        LayoutInflater r12 = LayoutInflater.from(r8);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        r10 = com.yy.hiyo.tools.revenue.databinding.f.b(r12, this);
        goto L7
    }

    public static /* synthetic */ void O3(View r0) {
        Q3(r0);
    }

    public static /* synthetic */ void P3(t r0, View r1) {
        R3(r0, r1);
    }

    private static final void Q3(View r0) {
    }

    private static final void R3(t r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.exit();
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d
    public void J3() {
    }

    public final void S3() {
        com.yy.appbase.roomfloat.a r0 = getFloatMsgInfo();
        com.yy.base.imageloader.g.R(this.y.f, r0.r(), R.drawable.ico_hago);
        if (TextUtils.isEmpty(getFloatMsgInfo().d()) == true) goto L6;
        this.y.g.setText(getFloatMsgInfo().d());
        this.y.g.setVisibility(0);
        return;
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d
    public void show() {
    }

    @Override // com.yy.hiyo.tools.revenue.roomfloatmsg.ui.d
    public void u3() {
    }
}
