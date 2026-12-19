package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.framework.core.v;
import com.yy.hiyo.relation.databinding.h;
import com.yy.hiyo.relation.findfriend.v2.data.i;
import com.yy.hiyo.relation.findfriend.v2.ui.widget.LeftIconAuthButton;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class NoHagoFriendViewHolder extends com.yy.hiyo.relation.findfriend.v2.ui.viewholder.a<i> implements com.yy.hiyo.share.base.f {

    @NotNull
    public static final a g = null;

    @NotNull
    private final h b;
    private final LeftIconAuthButton c;
    private final LeftIconAuthButton d;
    private final LeftIconAuthButton f;

    /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.NoHagoFriendViewHolder$4, reason: invalid class name */
    @SourceDebugExtension
    static final class AnonymousClass4 extends Lambda implements Function1<YYLinearLayout, Unit> {
        final /* synthetic */ NoHagoFriendViewHolder this$0;

        AnonymousClass4(NoHagoFriendViewHolder r1) {
            this.this$0 = r1;
            super(1);
        }

        public static /* synthetic */ void a(int r0) {
            invoke$lambda$0(r0);
        }

        private static final void invoke$lambda$0(int r4) {
            v.r().d(com.yy.framework.core.d.MSG_SHARE_FIND_FRIEND, r4, 7, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(YYLinearLayout r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull YYLinearLayout r3) {
            Intrinsics.checkNotNullParameter(r3, "it");
            com.yy.hiyo.share.base.c r4 = (com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class);
            if (r4 == null) goto L5;
            r4.t3(this.this$0, new d());
        L5:
            com.yy.hiyo.relation.findfriend.v2.a.a.l();
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.NoHagoFriendViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2293a extends BaseItemBinder<i, NoHagoFriendViewHolder> {
            final /* synthetic */ Activity b;

            C2293a(Activity r1) {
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
            protected NoHagoFriendViewHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                Activity r1 = this.b;
                h r6 = h.c(r4, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflate(inflater, parent, false)");
                return new NoHagoFriendViewHolder(r1, r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<i, NoHagoFriendViewHolder> a(@NotNull Activity r2) {
            Intrinsics.checkNotNullParameter(r2, "activity");
            return new C2293a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public NoHagoFriendViewHolder(@NotNull final Activity r19, @NotNull h r20) {
        Intrinsics.checkNotNullParameter(r19, "activity");
        Intrinsics.checkNotNullParameter(r20, "binding");
        YYLinearLayout r3 = r20.b();
        Intrinsics.checkNotNullExpressionValue(r3, "binding.root");
        super(r3);
        this.b = r20;
        LeftIconAuthButton r4 = (LeftIconAuthButton) this.itemView.findViewById(R.id.btn_contact);
        this.c = r4;
        LeftIconAuthButton r5 = (LeftIconAuthButton) this.itemView.findViewById(R.id.btn_facebook);
        this.d = r5;
        LeftIconAuthButton r11 = (LeftIconAuthButton) this.itemView.findViewById(R.id.btn_zalo);
        this.f = r11;
        k.k(r4, 0, new AnonymousClass1(r19, this), 1, null);
        k.k(r5, 0, new AnonymousClass2(r19, this), 1, null);
        k.k(r11, 0, new AnonymousClass3(this), 1, null);
        k.k(r20.d, 0, new AnonymousClass4(this), 1, null);
    }

    @Override // com.yy.hiyo.share.base.f
    @NotNull
    public String cE() {
        return "new_play_with_friends";
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        u((i) r1);
    }

    public void u(@NotNull i r7) {
        Intrinsics.checkNotNullParameter(r7, RemoteMessageConst.DATA);
        super.setData(r7);
        LeftIconAuthButton r0 = this.c;
        boolean r2 = true;
        int r3 = 8;
        if (r7.a() == false) goto L12;
        com.yy.hiyo.relation.findfriend.v2.a r1 = com.yy.hiyo.relation.findfriend.v2.a.a;
        if (r7.b() == true) goto L7;
    L10:
        boolean r5 = true;
    L11:
        r1.b(r5);
        int r4 = 0;
    L13:
        r0.setVisibility(r4);
        LeftIconAuthButton r6 = this.d;
        if (r7.b() == false) goto L23;
        com.yy.hiyo.relation.findfriend.v2.a r8 = com.yy.hiyo.relation.findfriend.v2.a.a;
        if (r7.a() == true) goto L18;
    L21:
        boolean r9 = true;
    L22:
        r8.d(r9);
        int r10 = 0;
    L24:
        r6.setVisibility(r10);
        LeftIconAuthButton r11 = this.f;
        if (r7.c() == false) goto L33;
        com.yy.hiyo.relation.findfriend.v2.a r12 = com.yy.hiyo.relation.findfriend.v2.a.a;
        if (r7.a() == true) goto L29;
    L32:
        r12.p(r2);
        r3 = 0;
        goto L33
    L29:
        if (r7.b() == false) goto L32;
        r2 = false;
    L33:
        r11.setVisibility(r3);
        return;
    L18:
        if (r7.c() == false) goto L21;
        r9 = false;
        goto L22
    L23:
        r10 = 8;
        goto L24
    L7:
        if (r7.c() == false) goto L10;
        r5 = false;
        goto L11
    L12:
        r4 = 8;
        goto L13
    }
}
