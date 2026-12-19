package com.yy.hiyo.channel.plugins.general.online;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.callback.t;
import com.yy.appbase.service.g0;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.dyres.api.DyResLoader;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.MemberWithStatus;
import net.ihago.online.srv.online.OnlineStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class l extends BaseVH<MemberWithStatus> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.general.databinding.e d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.general.online.l$a$a, reason: collision with other inner class name */
        public static final class C1581a extends BaseItemBinder<MemberWithStatus, l> {
            final /* synthetic */ Function1<MemberWithStatus, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1581a(Function1<? super MemberWithStatus, Unit> r1) {
                this.b = r1;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return q(r1, r2);
            }

            @NotNull
            protected l q(@NotNull LayoutInflater r2, @NotNull ViewGroup r3) {
                Intrinsics.checkNotNullParameter(r2, "inflater");
                Intrinsics.checkNotNullParameter(r3, "parent");
                com.yy.hiyo.channel.plugins.general.databinding.e r4 = com.yy.hiyo.channel.plugins.general.databinding.e.c(r2, r3, false);
                Intrinsics.checkNotNullExpressionValue(r4, "inflate(inflater, parent, false)");
                return new l(r4, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<MemberWithStatus, l> a(@Nullable Function1<? super MemberWithStatus, Unit> r2) {
            return new C1581a(r2);
        }
    }

    public static final class b implements t {
        final /* synthetic */ l a;

        b(l r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r1, long r2) {
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<UserInfoKS> r3) {
            Intrinsics.checkNotNullParameter(r3, "userInfos");
            UserInfoKS r4 = (UserInfoKS) r.j0(r3);
            if (r4 == null) goto L6;
            com.yy.base.imageloader.g.C(this.a.y().b, r4.avatar, 50, 50);
            return;
        }
    }

    static {
        f = new a(null);
    }

    public l(@NotNull com.yy.hiyo.channel.plugins.general.databinding.e r4, @Nullable final Function1<? super MemberWithStatus, Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "binding");
        YYConstraintLayout r0 = r4.b();
        Intrinsics.checkNotNullExpressionValue(r0, "binding.root");
        super(r0, null, 2, null);
        this.d = r4;
        r4.b().setOnClickListener(new k(r5, this));
    }

    private final void A(MemberWithStatus r7) {
        OnlineStatus r8 = r7.party_status;
        Boolean r0 = r8.inroom;
        Boolean r1 = r8.ingame;
        Boolean r9 = r8.online;
        Intrinsics.checkNotNullExpressionValue(r0, "inRoom");
        if (r0.booleanValue() == false) goto L7;
        DyResLoader r10 = DyResLoader.a;
        YYSvgaImageView r2 = this.d.f;
        com.yy.hiyo.dyres.inner.d r3 = com.yy.appbase.c.i;
        Intrinsics.checkNotNullExpressionValue(r3, "svga_common_in_room");
        r10.m(r2, r3, true);
        YYSvgaImageView r11 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r11, "binding.onlineSvga");
        com.yy.weight.extensions.k.Y(r11);
    L5:
        YYImageView r12 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r12, "binding.ivInGame");
        com.yy.weight.extensions.k.E(r12);
    L6:
        YYImageView r13 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r13, "binding.ivOnline");
        com.yy.weight.extensions.k.E(r13);
        return;
    L7:
        Intrinsics.checkNotNullExpressionValue(r1, "inGame");
        if (r1.booleanValue() == false) goto L10;
        YYSvgaImageView r14 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r14, "binding.onlineSvga");
        com.yy.weight.extensions.k.E(r14);
        YYImageView r15 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r15, "binding.ivInGame");
        com.yy.weight.extensions.k.Y(r15);
        goto L6
    L10:
        Intrinsics.checkNotNullExpressionValue(r9, "isOnline");
        if (r9.booleanValue() == false) goto L13;
        YYSvgaImageView r16 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r16, "binding.onlineSvga");
        com.yy.weight.extensions.k.E(r16);
        YYImageView r17 = this.d.c;
        Intrinsics.checkNotNullExpressionValue(r17, "binding.ivInGame");
        com.yy.weight.extensions.k.E(r17);
        YYImageView r18 = this.d.d;
        Intrinsics.checkNotNullExpressionValue(r18, "binding.ivOnline");
        com.yy.weight.extensions.k.Y(r18);
        return;
    L13:
        YYSvgaImageView r19 = this.d.f;
        Intrinsics.checkNotNullExpressionValue(r19, "binding.onlineSvga");
        com.yy.weight.extensions.k.E(r19);
        goto L5
    }

    public static /* synthetic */ void w(Function1 r0, l r1, View r2) {
        x(r0, r1, r2);
    }

    private static final void x(Function1 r0, l r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r0 == null) goto L6;
        MemberWithStatus r3 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r3, RemoteMessageConst.DATA);
        r0.invoke(r3);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        z((MemberWithStatus) r1);
    }

    @NotNull
    public final com.yy.hiyo.channel.plugins.general.databinding.e y() {
        return this.d;
    }

    public void z(@NotNull MemberWithStatus r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        g0 r0 = (g0) ServiceManagerProxy.getService(g0.class);
        Long r1 = r5.member.uid;
        Intrinsics.checkNotNullExpressionValue(r1, "data.member.uid");
        r0.EB(r1.longValue(), new b(this));
        A(r5);
    }
}
