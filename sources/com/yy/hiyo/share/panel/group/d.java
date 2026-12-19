package com.yy.hiyo.share.panel.group;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class d extends BaseItemBinder.ViewHolder<com.yy.hiyo.share.panel.group.a> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final RecycleImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYButton d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.share.panel.group.d$a$a, reason: collision with other inner class name */
        public static final class C2341a extends BaseItemBinder<com.yy.hiyo.share.panel.group.a, d> {
            final /* synthetic */ Function1<com.yy.hiyo.share.panel.group.a, Unit> b;
            final /* synthetic */ Function1<com.yy.hiyo.share.panel.group.a, Unit> c;

            /* JADX WARN: Multi-variable type inference failed */
            C2341a(Function1<? super com.yy.hiyo.share.panel.group.a, Unit> r1, Function1<? super com.yy.hiyo.share.panel.group.a, Unit> r2) {
                this.b = r1;
                this.c = r2;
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
            protected d q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_share_panel_group, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…nel_group, parent, false)");
                return new d(r6, this.b, this.c, null);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.share.panel.group.a, d> a(@NotNull Function1<? super com.yy.hiyo.share.panel.group.a, Unit> r2, @Nullable Function1<? super com.yy.hiyo.share.panel.group.a, Unit> r3) {
            Intrinsics.checkNotNullParameter(r2, "onNotifyClickListener");
            return new C2341a(r2, r3);
        }
    }

    static {
        f = new a(null);
    }

    private d(View r3, final Function1<? super com.yy.hiyo.share.panel.group.a, Unit> r4, final Function1<? super com.yy.hiyo.share.panel.group.a, Unit> r5) {
        super(r3);
        View r0 = r3.findViewById(R.id.share_panel_group_cover);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.share_panel_group_cover)");
        this.b = (RecycleImageView) r0;
        View r1 = r3.findViewById(R.id.share_panel_group_title);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.share_panel_group_title)");
        this.c = (YYTextView) r1;
        View r2 = r3.findViewById(R.id.share_panel_group_btn);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.share_panel_group_btn)");
        YYButton r6 = (YYButton) r2;
        this.d = r6;
        r6.setOnClickListener(new b(this, r4));
        if (r5 == null) goto L6;
        r3.setOnClickListener(new c(this, r5));
        return;
    }

    public /* synthetic */ d(View r1, Function1 r2, Function1 r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    public static /* synthetic */ void s(d r0, Function1 r1, View r2) {
        v(r0, r1, r2);
    }

    public static /* synthetic */ void t(d r0, Function1 r1, View r2) {
        u(r0, r1, r2);
    }

    private static final void u(d r1, Function1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$onNotifyClickListener");
        if (r1.getAdapterPosition() != (-1)) goto L5;
        return;
    L5:
        if (r1.getData() == null) goto L9;
        com.yy.hiyo.share.panel.group.a r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r2.invoke(r4);
        return;
    }

    private static final void v(d r1, Function1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getAdapterPosition() != (-1)) goto L5;
        return;
    L5:
        if (r1.getData() == null) goto L9;
        com.yy.hiyo.share.panel.group.a r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r2.invoke(r4);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.share.panel.group.a r1) {
        w(r1);
    }

    public void w(@NotNull com.yy.hiyo.share.panel.group.a r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        g.R(this.b, CommonExtensionsKt.C(r8.a(), 48, 0, false, 6, null), R.drawable.icon_avatar_default_female);
        this.c.setText(r8.c());
        YYButton r0 = this.d;
        r0.setEnabled(!r8.d());
        if (r8.d() == false) goto L5;
        r0.setText(x0.k(R.string.btn_invite_friend_invited_capitalize));
        r0.setTextColor(-1);
        int r9 = R.drawable.shape_invite_friend_status_disable;
    L6:
        r0.setBackgroundResource(r9);
        return;
    L5:
        r0.setText(x0.k(R.string.btn_invite_friend_invitable_capitalize));
        r0.setTextColor(-1);
        r9 = R.drawable.shape_invite_friend_status_invitable;
        goto L6
    }
}
