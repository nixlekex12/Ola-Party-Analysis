package com.yy.hiyo.user.profile.channel;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.user.profile.q0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends RecyclerView.a0 {

    @NotNull
    public static final a f = null;

    @NotNull
    private final q0 b;

    @NotNull
    private final com.yy.hiyo.user.databinding.b c;

    @Nullable
    private com.yy.hiyo.user.profile.bean.b d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.user.profile.channel.d$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C2400a extends me.drakeet.multitype.d<com.yy.hiyo.user.profile.bean.b, d> {
            final /* synthetic */ q0 b;

            C2400a(q0 r1) {
                this.b = r1;
            }

            @Override // me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void d(RecyclerView.a0 r1, com.yy.hiyo.user.profile.bean.b r2) {
                k((d) r1, r2);
            }

            @Override // me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return l(r1, r2);
            }

            protected void k(@NotNull d r2, @NotNull com.yy.hiyo.user.profile.bean.b r3) {
                Intrinsics.checkNotNullParameter(r2, "p0");
                Intrinsics.checkNotNullParameter(r3, "p1");
                r2.u(r3);
            }

            @NotNull
            protected d l(@NotNull LayoutInflater r6, @NotNull ViewGroup r7) {
                Intrinsics.checkNotNullParameter(r6, "inflater");
                Intrinsics.checkNotNullParameter(r7, "parent");
                q0 r8 = this.b;
                Context r1 = r7.getContext();
                Intrinsics.checkNotNullExpressionValue(r1, "parent.context");
                LayoutInflater r3 = LayoutInflater.from(r1);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L5
                com.yy.hiyo.user.databinding.b r9 = com.yy.hiyo.user.databinding.b.c(r3, r7, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r9, "bindingInflate(parent.co…elGridVhBinding::inflate)");
                return new d(r8, r9);
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r1, e);
                LayoutInflater r2 = LayoutInflater.from(r1);
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");
                r9 = com.yy.hiyo.user.databinding.b.c(r2, r7, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final me.drakeet.multitype.d<com.yy.hiyo.user.profile.bean.b, d> a(@NotNull q0 r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2400a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public d(@NotNull q0 r2, @NotNull com.yy.hiyo.user.databinding.b r3) {
        Intrinsics.checkNotNullParameter(r2, "callback");
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b());
        this.b = r2;
        this.c = r3;
        View.OnClickListener r4 = new c(this);
        r3.b().setOnClickListener(r4);
    }

    public static /* synthetic */ void s(d r0, View r1) {
        t(r0, r1);
    }

    private static final void t(d r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        com.yy.hiyo.user.profile.bean.b r2 = r0.d;
        if (r2 == null) goto L6;
        q0 r3 = r0.b;
        Intrinsics.e(r2);
        r3.a(r2);
        return;
    }

    public final void u(@NotNull com.yy.hiyo.user.profile.bean.b r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        com.yy.hiyo.user.profile.bean.b r0 = this.d;
        if (r0 != null) goto L5;
    L7:
        this.d = r5;
        g.R(this.c.b, r5.c().channelAvatar, R.drawable.ico_default_channel_cover);
        YYTextView r1 = this.c.f;
        if (r1 == null) goto L11;
        r1.setText(r5.c().name);
    L11:
        RecycleImageView r2 = this.c.c;
        if (r2 != null) goto L15;
    L19:
        YYTextView r3 = this.c.d;
        StringBuilder r4 = new StringBuilder();
        r4.append(r5.c().roleCount);
        r4.append('/');
        r4.append(r5.c().roleLimit);
        r3.setText(r4.toString());
        com.yy.hiyo.user.profile.bean.b r6 = this.d;
        Intrinsics.e(r6);
        com.yy.base.event.kvo.a.c(r6.b(), this);
        return;
    L15:
        if (Intrinsics.c(r5.c().source, "hago.family") == false) goto L17;
        int r7 = 0;
    L18:
        r2.setVisibility(r7);
        goto L19
    L17:
        r7 = 8;
        goto L18
    L5:
        if (Intrinsics.c(r5, r0) == true) goto L7;
        com.yy.hiyo.user.profile.bean.b r8 = this.d;
        Intrinsics.e(r8);
        com.yy.base.event.kvo.a.e(r8.b(), this);
        goto L7
    }
}
