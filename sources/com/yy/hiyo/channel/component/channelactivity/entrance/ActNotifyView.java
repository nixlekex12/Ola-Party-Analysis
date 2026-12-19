package com.yy.hiyo.channel.component.channelactivity.entrance;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.dialog.o;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.s1;
import com.yy.base.utils.x0;
import com.yy.hiyo.cactivity.base.view.ActStatusView;
import com.yy.hiyo.cactivity.base.view.BookStatusView;
import com.yy.hiyo.channel.databinding.g1;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.image.CircleImageView;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.callact.ActInfo;
import net.ihago.channel.srv.callact.BookRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class ActNotifyView extends BubbleFrameLayout {

    @NotNull
    public static final a c = null;

    @NotNull
    private final g1 b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements t {
        final /* synthetic */ ActNotifyView a;

        b(ActNotifyView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r6) {
            Intrinsics.checkNotNullParameter(r6, "userInfo");
            UserInfoKS r7 = (UserInfoKS) r.j0(r6);
            if (r7 == null) goto L6;
            ActNotifyView r0 = this.a;
            com.yy.base.imageloader.g.D(r0.getBinding().c, r7.avatar, 20, 20, R.drawable.icon_avatar_default_male);
            r0.getBinding().j.setText(x0.l(R.string.tips_room_activity_published, new Object[]{r7.nick}));
            return;
        }
    }

    public static final class c extends com.yy.appbase.callback.a<BookRes> {
        final /* synthetic */ ActNotifyView a;

        c(ActNotifyView r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.callback.a, com.yy.appbase.callback.b
        public /* bridge */ /* synthetic */ void O1(Object r1, Object[] r2) {
            a((BookRes) r1, r2);
        }

        public void a(@NotNull BookRes r7, @NotNull Object... r8) {
            Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
            Intrinsics.checkNotNullParameter(r8, "ext");
            this.a.getBinding().b.r(true);
            this.a.getBinding().b.setEnabled(false);
            long r1 = s1.c.c(com.yy.hiyo.cactivity.base.bean.d.c.a().k());
            if (r1 != 0) goto L5;
            r1 = 5;
        L5:
            com.yy.framework.core.ui.dialog.frame.h r9 = new com.yy.framework.core.ui.dialog.frame.h(this.a.getContext());
            o r3 = new o();
            String r4 = x0.k(R.string.tips_room_activity_success_booked_title);
            Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.tips_…ity_success_booked_title)");
            r3.i(r4);
            String r10 = x0.l(R.string.tips_room_activity_success_booked_desc, new Object[]{String.valueOf(r1)});
            Intrinsics.checkNotNullExpressionValue(r10, "getString(R.string.tips_…, prepareTime.toString())");
            r3.h(r10);
            String r11 = x0.k(R.string.ok);
            Intrinsics.checkNotNullExpressionValue(r11, "getString(R.string.ok)");
            r3.g(r11);
            r9.x(r3);
        }
    }

    static {
        c = new a(null);
    }

    @JvmOverloads
    public ActNotifyView(@NotNull Context r4, @Nullable AttributeSet r5) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4, r5);
        Context r6 = getContext();
        Intrinsics.checkNotNullExpressionValue(r6, "context");
        LayoutInflater r1 = LayoutInflater.from(r6);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r1, "from(context)");     // Catch: Exception -> L5
        g1 r7 = g1.c(r1, this, true);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r7, "bindingInflate(this, Lay…tifyViewBinding::inflate)");
        this.b = r7;
        return;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r6, e);
        LayoutInflater r8 = LayoutInflater.from(r6);
        Intrinsics.checkNotNullExpressionValue(r8, "from(context)");
        r7 = g1.c(r8, this, true);
        goto L7
    }

    public /* synthetic */ ActNotifyView(Context r1, AttributeSet r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 2) == 0) goto L5;
        r2 = null;
    L5:
        this(r1, r2);
    }

    public static /* synthetic */ void jc(ActInfo r0, ActNotifyView r1, View r2) {
        mc(r0, r1, r2);
    }

    private static final void mc(ActInfo r6, ActNotifyView r7, View r8) {
        Intrinsics.checkNotNullParameter(r6, "$actInfo");
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.hiyo.cactivity.base.service.h r0 = ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG();
        String r1 = r6.act_id;
        Intrinsics.checkNotNullExpressionValue(r1, "actInfo.act_id");
        r0.g(r1, new c(r7));
        ((com.yy.hiyo.cactivity.base.service.d) ServiceManagerProxy.getService(com.yy.hiyo.cactivity.base.service.d.class)).VG().j(r6);
        com.yy.hiyo.cactivity.base.report.a.a.h("activity_join_click", r6.cid, r6.act_id, 0, com.yy.hiyo.cactivity.base.bean.b.c(r6));
    }

    @NotNull
    public final g1 getBinding() {
        return this.b;
    }

    @Override // com.yy.weight.bubble.BubbleFrameLayout, com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void lc(int r4, @NotNull final ActInfo r5, boolean r6) {
        Intrinsics.checkNotNullParameter(r5, "actInfo");
        if (r4 != 0) goto L5;
        CircleImageView r7 = this.b.c;
        Intrinsics.checkNotNullExpressionValue(r7, "binding.ivAvatar");
        com.yy.weight.extensions.k.Y(r7);
        g0 r8 = (g0) ServiceManagerProxy.getService(g0.class);
        Long r9 = r5.uid;
        Intrinsics.checkNotNullExpressionValue(r9, "actInfo.uid");
        r8.EB(r9.longValue(), new b(this));
        BookStatusView r10 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r10, "binding.btnBook");
        com.yy.weight.extensions.k.Y(r10);
        this.b.b.r(false);
    L12:
        ActStatusView r11 = this.b.g;
        Integer r12 = r5.status;
        Intrinsics.checkNotNullExpressionValue(r12, "actInfo.status");
        int r13 = r12.intValue();
        Long r0 = r5.start_at;
        Intrinsics.checkNotNullExpressionValue(r0, "actInfo.start_at");
        r11.r3(r13, r0.longValue());
        Drawable r14 = x0.e(R.drawable.discover_activity_time_icon);
        androidx.core.graphics.drawable.a.n(r14, com.yy.base.utils.i.e("#999999"));
        this.b.g.getBinding().f.setImageDrawable(r14);
        this.b.g.getBinding().c.setTextColor(com.yy.base.utils.i.e("#999999"));
        com.yy.base.imageloader.g.D(this.b.d, r5.cover, 60, 60, R.drawable.icon_avatar_default_male);
        this.b.i.setText(r5.name);
        this.b.b.setOnClickListener(new e(r5, this));
        return;
    L5:
        if (r4 != 1) goto L7;
        this.b.j.setText(x0.k(R.string.tips_room_activity_prepare_to_start));
        BookStatusView r15 = this.b.b;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.btnBook");
        com.yy.weight.extensions.k.Y(r15);
        this.b.b.r(r6);
        this.b.b.setEnabled(!r6);
        goto L12
    L7:
        if (r4 == 2) goto L9;
        this.b.j.setText(x0.k(R.string.tips_room_activity_finished));
        ActStatusView r16 = this.b.g;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.statusView");
        com.yy.weight.extensions.k.E(r16);
        YYTextView r17 = this.b.f;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.statusFinished");
        com.yy.weight.extensions.k.Y(r17);
        goto L12
    L9:
        this.b.j.setText(x0.k(R.string.tips_room_activity_processing));
        goto L12
    }
}
