package com.yy.hiyo.share.panel.recent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.memoryrecycle.views.YYButton;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.i;
import com.yy.base.utils.x0;
import com.yy.weight.image.CircleImageView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class d extends BaseItemBinder.ViewHolder<com.yy.hiyo.share.panel.recent.a> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final CircleImageView b;

    @NotNull
    private final View c;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    @NotNull
    private final YYButton g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.share.panel.recent.d$a$a, reason: collision with other inner class name */
        public static final class C2342a extends BaseItemBinder<com.yy.hiyo.share.panel.recent.a, d> {
            final /* synthetic */ Function2<Integer, com.yy.hiyo.share.panel.recent.a, Unit> b;
            final /* synthetic */ Function2<Integer, com.yy.hiyo.share.panel.recent.a, Unit> c;

            /* JADX WARN: Multi-variable type inference failed */
            C2342a(Function2<? super Integer, ? super com.yy.hiyo.share.panel.recent.a, Unit> r1, Function2<? super Integer, ? super com.yy.hiyo.share.panel.recent.a, Unit> r2) {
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
                View r6 = r4.inflate(R.layout.item_share_panel_recent, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(\n      …, false\n                )");
                return new d(r6, this.b, this.c, null);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.share.panel.recent.a, d> a(@NotNull Function2<? super Integer, ? super com.yy.hiyo.share.panel.recent.a, Unit> r2, @Nullable Function2<? super Integer, ? super com.yy.hiyo.share.panel.recent.a, Unit> r3) {
            Intrinsics.checkNotNullParameter(r2, "onNotifyClickListener");
            return new C2342a(r2, r3);
        }
    }

    static {
        h = new a(null);
    }

    private d(View r3, final Function2<? super Integer, ? super com.yy.hiyo.share.panel.recent.a, Unit> r4, final Function2<? super Integer, ? super com.yy.hiyo.share.panel.recent.a, Unit> r5) {
        super(r3);
        View r0 = r3.findViewById(R.id.share_panel_recent_avatar);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.share_panel_recent_avatar)");
        this.b = (CircleImageView) r0;
        View r1 = r3.findViewById(R.id.share_panel_recent_online);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.share_panel_recent_online)");
        this.c = r1;
        View r2 = r3.findViewById(R.id.share_panel_recent_title);
        Intrinsics.checkNotNullExpressionValue(r2, "findViewById(R.id.share_panel_recent_title)");
        this.d = (YYTextView) r2;
        View r6 = r3.findViewById(R.id.share_panel_recent_subtitle);
        Intrinsics.checkNotNullExpressionValue(r6, "findViewById(R.id.share_panel_recent_subtitle)");
        this.f = (YYTextView) r6;
        View r7 = r3.findViewById(R.id.share_panel_recent_btn);
        Intrinsics.checkNotNullExpressionValue(r7, "findViewById(R.id.share_panel_recent_btn)");
        YYButton r8 = (YYButton) r7;
        this.g = r8;
        if (r5 == null) goto L5;
        r3.setOnClickListener(new b(this, r5));
    L5:
        r8.setOnClickListener(new c(this, r4));
    }

    public /* synthetic */ d(View r1, Function2 r2, Function2 r3, DefaultConstructorMarker r4) {
        this(r1, r2, r3);
    }

    public static /* synthetic */ void s(d r0, Function2 r1, View r2) {
        u(r0, r1, r2);
    }

    public static /* synthetic */ void t(d r0, Function2 r1, View r2) {
        v(r0, r1, r2);
    }

    private static final void u(d r1, Function2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$onNotifyClickListener");
        if (r1.getAdapterPosition() != (-1)) goto L5;
        return;
    L5:
        if (r1.getData() == null) goto L9;
        Integer r4 = Integer.valueOf(r1.getAdapterPosition());
        com.yy.hiyo.share.panel.recent.a r5 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        r2.invoke(r4, r5);
        return;
    }

    private static final void v(d r1, Function2 r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        if (r1.getAdapterPosition() != (-1)) goto L5;
        return;
    L5:
        if (r1.getData() == null) goto L9;
        Integer r4 = Integer.valueOf(r1.getAdapterPosition());
        com.yy.hiyo.share.panel.recent.a r5 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r5, RemoteMessageConst.DATA);
        r2.invoke(r4, r5);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.share.panel.recent.a r1) {
        w(r1);
    }

    public void w(@NotNull com.yy.hiyo.share.panel.recent.a r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        g.R(this.b, CommonExtensionsKt.C(r8.a(), 48, 0, false, 6, null), R.drawable.icon_avatar_default_female);
        View r0 = this.c;
        if (r8.f() == false) goto L5;
        int r1 = 0;
    L6:
        r0.setVisibility(r1);
        this.d.setText(r8.c());
        this.f.setText(r8.b());
        YYButton r2 = this.g;
        r2.setEnabled(!r8.e());
        boolean r3 = r8.e();
        boolean r9 = r8.f();
        if (r3 == true) goto L9;
        if (r9 == false) goto L15;
        r2.setText(x0.k(R.string.btn_invite_friend_invitable_capitalize));
        r2.setTextColor(-1);
        int r10 = R.drawable.shape_invite_friend_status_invitable;
    L16:
        r2.setBackgroundResource(r10);
        return;
    L15:
        r2.setText(x0.k(R.string.btn_invite_friend_notifyable_capitalize));
        r2.setTextColor(i.e("#FFC102"));
        r10 = R.drawable.shape_fff9e5_24dp_round;
        goto L16
    L9:
        if (r9 == false) goto L11;
        int r11 = R.string.btn_invite_friend_invited_capitalize;
    L12:
        r2.setText(x0.k(r11));
        r2.setTextColor(-1);
        r2.setBackgroundResource(R.drawable.shape_invite_friend_status_disable);
        return;
    L11:
        r11 = R.string.btn_invite_friend_notified_capitalize;
        goto L12
    L5:
        r1 = 8;
        goto L6
    }
}
