package com.yy.hiyo.bbs.bussiness.publishbubble;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Message;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.utils.i;
import com.yy.base.utils.p1;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.framework.core.ui.AbstractWindow;
import com.yy.framework.core.y;
import com.yy.framework.core.z;
import com.yy.hiyo.bbs.base.e;
import com.yy.weight.bubble.BubbleStyle;
import com.yy.weight.bubble.BubbleTextView;
import com.yy.weight.bubble.g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SuppressLint({"ClassComment"})
@SourceDebugExtension
public final class c extends k {

    @Nullable
    private g a;

    @Nullable
    private View b;
    private boolean c;
    private boolean d;
    private boolean f;

    public static final class a implements com.hiyo.hgimage.api.g {
        final /* synthetic */ View a;

        a(View r1) {
            this.a = r1;
        }

        public void a(@Nullable Drawable r1, boolean r2, @Nullable DataSource r3) {
            if (r1 == null) goto L5;
            ((RecycleImageView) this.a).setImageDrawable(r1);
            return;
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Object r1, boolean r2, DataSource r3) {
            a((Drawable) r1, r2, r3);
        }
    }

    public static final class b implements com.hiyo.hgimage.api.g {
        final /* synthetic */ BubbleTextView a;

        b(BubbleTextView r1) {
            this.a = r1;
        }

        public static /* synthetic */ void a(BubbleTextView r0, Drawable r1) {
            c(r0, r1);
        }

        private static final void c(BubbleTextView r1, Drawable r2) {
            r1.setInterceptDrawable(true);
            r1.setBackground(r2);
        }

        public void b(@Nullable final Drawable r1, boolean r2, @Nullable DataSource r3) {
            this.a.setFillColor(0);
            this.a.requestLayout();
            final BubbleTextView r4 = this.a;
            r4.post(new d(r4, r1));
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Object r1, boolean r2, DataSource r3) {
            b((Drawable) r1, r2, r3);
        }
    }

    public c(@Nullable m r2) {
        super(r2);
        this.d = true;
        z.i().p(com.yy.appbase.notify.a.o0, this);
        z.i().p(com.yy.appbase.notify.a.p0, this);
    }

    private static final void AO(c r5, com.yy.hiyo.bbs.base.bean.b r6) {
        Intrinsics.checkNotNullParameter(r5, "this$0");
        boolean r1 = false;
        if (com.yy.base.utils.g.e() == false) goto L5;
        com.yy.base.logger.m.l("PublishBubbleController", "requestBBSBubbleConfig：" + r6, new Object[0]);
    L5:
        View r0 = r5.b;
        if (p1.G(r6.i()) == false) goto L11;
        if ((r0 instanceof RecycleImageView) == false) goto L11;
        com.yy.base.imageloader.g.a0(((RecycleImageView) r0).getContext(), r6.i(), new a(r0));
    L11:
        if (r6.q() == false) goto L22;
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        if (r5.vO(r6) == false) goto L22;
        if (r6.r().length() <= 0) goto L17;
        r1 = true;
    L17:
        if (r1 == false) goto L30;
        View r2 = r5.b;
        if (r2 == null) goto L32;
        Intrinsics.e(r2);
        r5.BO(r2, r6);
        return;
    L32:
        return;
    L30:
        r5.xO();
        return;
    L22:
        if (r5.c == false) goto L30;
        Intrinsics.checkNotNullExpressionValue(r6, "it");
        if (r5.vO(r6) == false) goto L30;
        if (r5.wO() == false) goto L30;
        View r7 = r5.b;
        if (r7 == null) goto L34;
        Intrinsics.e(r7);
        String r3 = x0.k(R.string.publish_pubble_tip);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.publish_pubble_tip)");
        r5.CO(r7, r3);
        SharedPreferences.Editor r8 = e.a().edit();
        Intrinsics.checkNotNullExpressionValue(r8, "editor");
        r8.putBoolean("PUBLISH_BUBBLE_LOCAL_TIP", false);
        r8.apply();
        return;
    }

    private final void BO(View r6, com.yy.hiyo.bbs.base.bean.b r7) {
        if (r6.getVisibility() == 0) goto L5;
    L24:
        com.yy.base.logger.m.l("PublishBubbleController", "showPublishBubble return", new Object[0]);
        return;
    L5:
        if ((r6.getParent() instanceof View) == false) goto L17;
        Object r0 = r6.getParent();
        if ((r0 instanceof View) == false) goto L9;
        View r1 = (View) r0;
    L10:
        if (r1 != null) goto L12;
    L14:
        boolean r2 = false;
    L15:
        if (r2 == true) goto L17;
    L12:
        if (r1.getVisibility() != 0) goto L14;
        r2 = true;
        goto L15
    L9:
        r1 = null;
    L17:
        com.yy.hiyo.bbs.base.a.a.z(true);
        View r3 = View.inflate(this.mContext, R.layout.layout_publish_bubble_tv, null);
        BubbleTextView r4 = (BubbleTextView) r3.findViewById(R.id.mPublishBubbleTv);
        r4.setText(r7.r());
        r4.setFillColor(i.e("#0091FF"));
        r4.setCornerRadius(w0.d(3.0f));
        g r5 = new g(r3, r4);
        this.a = r5;
        r5.q(r6, BubbleStyle.ArrowDirection.Right);
        g r8 = this.a;
        if (r8 == null) goto L20;
        r8.setOnDismissListener(new com.yy.hiyo.bbs.bussiness.publishbubble.b(this));
    L20:
        EO();
        if (p1.G(r7.j()) == false) goto L26;
        com.yy.base.imageloader.g.a0(r6.getContext(), r7.j(), new b(r4));
        return;
    }

    private final void CO(View r4, String r5) {
        com.yy.hiyo.bbs.base.a.a.z(true);
        View r0 = View.inflate(this.mContext, R.layout.layout_publish_bubble_tv, null);
        BubbleTextView r1 = (BubbleTextView) r0.findViewById(R.id.mPublishBubbleTv);
        r1.setText(r5);
        r1.setFillColor(i.e("#0091FF"));
        r1.setCornerRadius(w0.d(3.0f));
        g r6 = new g(r0, r1);
        this.a = r6;
        r6.q(r4, BubbleStyle.ArrowDirection.Right);
    }

    private static final void DO(c r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.xO();
    }

    private final void EO() {
        int r0 = e.a().getInt("PUBLISH_BUBBLE_SHOW_TIME", 0);
        SharedPreferences.Editor r2 = e.a().edit();
        Intrinsics.checkNotNullExpressionValue(r2, "editor");
        r2.putInt("PUBLISH_BUBBLE_SHOW_TIME", r0 + 1);
        r2.apply();
    }

    public static /* synthetic */ void tO(c r0, com.yy.hiyo.bbs.base.bean.b r1) {
        AO(r0, r1);
    }

    public static /* synthetic */ void uO(c r0) {
        DO(r0);
    }

    private final boolean vO(com.yy.hiyo.bbs.base.bean.b r10) {
        if (this.f == true) goto L5;
        return false;
    L5:
        int r0 = r10.s();
        String r11 = r10.r();
        SharedPreferences r2 = e.a();
        String r4 = r2.getString("PUBLISH_BUBBLE_SHOW_CONTENT", "");
        int r6 = r2.getInt("PUBLISH_BUBBLE_SHOW_TIME", 0);
        boolean r8 = true;
        if (Intrinsics.c(r4, r11) == true) goto L8;
        SharedPreferences.Editor r3 = r2.edit();
        Intrinsics.checkNotNullExpressionValue(r3, "editor");
        r3.putInt("PUBLISH_BUBBLE_SHOW_TIME", 0);
        r3.putString("PUBLISH_BUBBLE_SHOW_CONTENT", r11);
        r3.apply();
    L11:
        com.yy.base.logger.m.l("PublishBubbleController", "canBubbleShow cur:" + r11 + ", cache:" + r4 + ", curTime:" + r0 + ", alreadyShowTimes:" + r6, new Object[0]);
        return r8;
    L8:
        if (r0 > r6) goto L11;
        r8 = false;
        goto L11
    }

    private final boolean wO() {
        return e.a().getBoolean("PUBLISH_BUBBLE_LOCAL_TIP", true);
    }

    private final void xO() {
        this.a = null;
        this.b = null;
    }

    private final void yO() {
        g r0 = this.a;
        if (r0 == null) goto L5;
        r0.dismiss();
    L5:
        this.a = null;
        this.b = null;
    }

    private final void zO() {
        if (com.yy.hiyo.bbs.base.g.a.a() == false) goto L6;
        xO();
        return;
    L6:
        com.yy.hiyo.bbs.base.service.g r0 = (com.yy.hiyo.bbs.base.service.g) getServiceManager().U(com.yy.hiyo.bbs.base.service.g.class);
        if (r0.aA() != 1) goto L11;
        com.yy.hiyo.bbs.base.a.a.z(false);
        r0.mc(new com.yy.hiyo.bbs.bussiness.publishbubble.a(this), this.d);
        if (this.d == false) goto L13;
        this.d = false;
        return;
    L13:
        return;
    L11:
        xO();
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r5) {
        Boolean r0 = null;
        if (r5 == null) goto L5;
        Integer r1 = Integer.valueOf(r5.what);
    L6:
        int r2 = com.yy.appbase.a.C0726a.f;
        if (r1 != null) goto L10;
    L12:
        int r3 = com.yy.appbase.a.C0726a.p;
        if (r1 != null) goto L16;
    L24:
        super.handleMessage(r5);
        return;
    L16:
        if (r1.intValue() != r3) goto L24;
        Object r6 = r5.obj;
        if ((r6 instanceof Boolean) == false) goto L20;
        r0 = (Boolean) r6;
    L20:
        if (r0 == null) goto L22;
        boolean r7 = r0.booleanValue();
    L23:
        this.f = r7;
        return;
    L22:
        r7 = false;
        goto L23
    L10:
        if (r1.intValue() != r2) goto L12;
        yO();
        return;
    L5:
        r1 = null;
        goto L6
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.t
    public void notify(@NotNull y r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.NOTIFICATION);
        super.notify(r4);
        int r0 = r4.a;
        if (r0 != com.yy.appbase.notify.a.o0) goto L8;
        Object r5 = r4.b;
        if ((r5 instanceof View) == false) goto L17;
        Intrinsics.f(r5, "null cannot be cast to non-null type android.view.View");
        this.b = (View) r5;
        zO();
        return;
    L17:
        return;
    L8:
        if (r0 != com.yy.appbase.notify.a.p0) goto L14;
        Object r6 = r4.b;
        if ((r6 instanceof View) == false) goto L12;
        Intrinsics.f(r6, "null cannot be cast to non-null type android.view.View");
        this.b = (View) r6;
    L12:
        this.c = true;
        return;
    L14:
        if (r0 != com.yy.appbase.notify.a.q0) goto L20;
        this.b = null;
        return;
    }

    @Override // com.yy.framework.core.b, com.yy.framework.core.ui.g0
    public void onWindowDetach(@Nullable AbstractWindow r1) {
        super.onWindowDetach(r1);
        xO();
    }
}
