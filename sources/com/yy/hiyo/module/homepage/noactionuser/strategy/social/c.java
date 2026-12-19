package com.yy.hiyo.module.homepage.noactionuser.strategy.social;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import com.bumptech.glide.load.DataSource;
import com.live.party.R;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.c0;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.w0;
import com.yy.base.utils.x0;
import com.yy.hiyo.module.homepage.noactionuser.h;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class c extends YYConstraintLayout implements com.yy.hiyo.module.homepage.noactionuser.d {

    @NotNull
    private final com.yy.hiyo.module.homepage.noactionuser.c d;

    @NotNull
    private final com.yy.hiyo.home.databinding.d f;

    public static final class a implements t {
        final /* synthetic */ c a;

        a(c r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r2) {
            Intrinsics.checkNotNullParameter(r2, "userInfos");
            if (r2.isEmpty() == false) goto L6;
            return;
        L6:
            if (r2.get(0).sex != UserInfoKS.MALE) goto L8;
            YYTextView r3 = c.v3(this.a).p;
            int r0 = R.string.tips_no_action_user_active_social_near_for_man;
        L9:
            r3.setText(x0.k(r0));
            return;
        L8:
            r3 = c.v3(this.a).p;
            r0 = R.string.tips_no_action_user_active_social_near_for_woman;
            goto L9
        }
    }

    @SourceDebugExtension
    public static final class b implements g.d {
        final /* synthetic */ c a;
        final /* synthetic */ h b;

        @SourceDebugExtension
        public static final class a implements Runnable {
            final /* synthetic */ c a;
            final /* synthetic */ Bitmap b;

            public a(c r1, Bitmap r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                c.v3(this.a).j.setImageBitmap(this.b);
            }
        }

        /* JADX INFO: renamed from: com.yy.hiyo.module.homepage.noactionuser.strategy.social.c$b$b, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class RunnableC2117b implements Runnable {
            final /* synthetic */ c a;
            final /* synthetic */ h b;

            public RunnableC2117b(c r1, h r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                g.Q(c.v3(this.a).j, this.b.a());
            }
        }

        b(c r1, h r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(Bitmap r0, c r1, h r2) {
            b(r0, r1, r2);
        }

        private static final void b(Bitmap r3, c r4, h r5) {
            Intrinsics.checkNotNullParameter(r4, "this$0");
            Intrinsics.checkNotNullParameter(r5, "$info");
            Bitmap r6 = com.yy.base.utils.blur.a.a(r3, 40, false);
            m.l("SocialStrategyActiveView", "requestAvatar,[BlurProcess ", new Object[0]);
            if (r6 == null) goto L5;
            u.X(new a(r4, r6), 0);
            return;
        L5:
            u.X(new RunnableC2117b(r4, r5), 0);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
            g.Q(c.v3(this.a).j, this.b.a());
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable final Bitmap r4) {
            if (r4 == null) goto L4;
            m.l("SocialStrategyActiveView", "blurImage,[onResourceReady ", new Object[0]);
            final c r0 = this.a;
            final h r1 = this.b;
            u.q(new d(r4, r0, r1));
            return;
        L4:
            g.Q(c.v3(this.a).j, this.b.a());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    @JvmOverloads
    public c(@NotNull h r5, @NotNull com.yy.hiyo.module.homepage.noactionuser.c r6, @NotNull Context r7, @Nullable AttributeSet r8, int r9) {
        Intrinsics.checkNotNullParameter(r5, "info");
        Intrinsics.checkNotNullParameter(r6, "callback");
        Intrinsics.checkNotNullParameter(r7, "context");
        super(r7, r8, r9);
        this.d = r6;
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        LayoutInflater r11 = LayoutInflater.from(r10);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r11, "from(context)");     // Catch: Exception -> L5
        com.yy.hiyo.home.databinding.d r12 = com.yy.hiyo.home.databinding.d.b(r11, this);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r12, "bindingInflate(this, Lay…veSocialBinding::inflate)");
        this.f = r12;
        c0 r13 = ServiceManagerProxy.d();
        if (r13 == null) goto L12;
        g0 r14 = (g0) r13.U(g0.class);
        if (r14 == null) goto L12;
        r14.EB(r5.c(), new a(this));
    L12:
        c0 r15 = ServiceManagerProxy.d();
        if (r15 == null) goto L17;
        g0 r16 = (g0) r15.U(g0.class);
        if (r16 == null) goto L17;
        UserInfoKS r17 = r16.u3(com.yy.appbase.account.b.n());
    L18:
        if (r17 != null) goto L20;
    L22:
        YYTextView r18 = r12.n;
        StringBuffer r19 = new StringBuffer("< ");
        r19.append(r5.b());
        r18.setText(r19.toString());
        String r20 = "ICON " + x0.k(R.string.btn_no_action_user_active_social);
        Drawable r21 = x0.e(R.drawable.icon_no_action_user_active_social_chat);
        r21.setBounds(0, 0, w0.d(22.0f), w0.d(22.0f));
        com.yy.weight.d r0 = new com.yy.weight.d(r21);
        SpannableString r22 = new SpannableString(r20);
        r22.setSpan(r0, 0, 4, 17);
        r12.b.setText(r22);
        g.H(r7, r5.a(), new b(this, r5));
        r12.b.setOnClickListener(new com.yy.hiyo.module.homepage.noactionuser.strategy.social.a(this));
        r12.g.setOnClickListener(new com.yy.hiyo.module.homepage.noactionuser.strategy.social.b(this));
        return;
    L20:
        if (r17.ver <= 0) goto L22;
        g.Q(r12.i, r17.avatar);
    L17:
        r17 = null;
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r23 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r23, "from(context)");
        r12 = com.yy.hiyo.home.databinding.d.b(r23, this);
        goto L7
    }

    public /* synthetic */ c(h r7, com.yy.hiyo.module.homepage.noactionuser.c r8, Context r9, AttributeSet r10, int r11, int r12, DefaultConstructorMarker r13) {
        if ((r12 & 8) == 0) goto L5;
        r10 = null;
    L5:
        AttributeSet r4 = r10;
        if ((r12 & 16) == 0) goto L8;
        int r5 = 0;
    L9:
        this(r7, r8, r9, r4, r5);
        return;
    L8:
        r5 = r11;
        goto L9
    }

    public static /* synthetic */ void r3(c r0, View r1) {
        u3(r0, r1);
    }

    public static /* synthetic */ void s3(c r0, View r1) {
        t3(r0, r1);
    }

    private static final void t3(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.b();
    }

    private static final void u3(c r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.d.u1();
    }

    public static final /* synthetic */ com.yy.hiyo.home.databinding.d v3(c r0) {
        return r0.f;
    }

    @Override // com.yy.hiyo.module.homepage.noactionuser.d
    public void M0() {
        this.d.a();
    }

    @NotNull
    public final com.yy.hiyo.module.homepage.noactionuser.c getCallback() {
        return this.d;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }
}
