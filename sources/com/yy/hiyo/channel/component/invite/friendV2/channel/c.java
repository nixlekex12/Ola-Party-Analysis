package com.yy.hiyo.channel.component.invite.friendV2.channel;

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

/* JADX INFO: loaded from: classes6.dex */
public final class c extends BaseItemBinder.ViewHolder<e> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final RecycleImageView b;

    @NotNull
    private final YYTextView c;

    @NotNull
    private final YYButton d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.friendV2.channel.c$a$a, reason: collision with other inner class name */
        public static final class C1306a extends BaseItemBinder<e, c> {
            final /* synthetic */ Function1<e, Unit> b;

            /* JADX WARN: Multi-variable type inference failed */
            C1306a(Function1<? super e, Unit> r1) {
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
            protected c q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_share_to_channel, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…o_channel, parent, false)");
                return new c(r6, this.b, null);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<e, c> a(@NotNull Function1<? super e, Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "onNotifyClickListener");
            return new C1306a(r2);
        }
    }

    static {
        f = new a(null);
    }

    private c(View r3, final Function1<? super e, Unit> r4) {
        super(r3);
        View r0 = r3.findViewById(R.id.share_to_channel_cover);
        Intrinsics.checkNotNullExpressionValue(r0, "findViewById(R.id.share_to_channel_cover)");
        this.b = (RecycleImageView) r0;
        View r1 = r3.findViewById(R.id.share_to_channel_title);
        Intrinsics.checkNotNullExpressionValue(r1, "findViewById(R.id.share_to_channel_title)");
        this.c = (YYTextView) r1;
        View r5 = r3.findViewById(R.id.share_to_channel_btn);
        Intrinsics.checkNotNullExpressionValue(r5, "findViewById(R.id.share_to_channel_btn)");
        YYButton r6 = (YYButton) r5;
        this.d = r6;
        r6.setOnClickListener(new b(this, r4));
    }

    public /* synthetic */ c(View r1, Function1 r2, DefaultConstructorMarker r3) {
        this(r1, r2);
    }

    public static /* synthetic */ void s(c r0, Function1 r1, View r2) {
        t(r0, r1, r2);
    }

    private static final void t(c r1, Function1 r2, View r3) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        Intrinsics.checkNotNullParameter(r2, "$onNotifyClickListener");
        if (r1.getAdapterPosition() != (-1)) goto L5;
        return;
    L5:
        if (r1.getData() == null) goto L9;
        e r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r2.invoke(r4);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(e r1) {
        u(r1);
    }

    public void u(@NotNull e r8) {
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        super.setData(r8);
        g.R(this.b, CommonExtensionsKt.C(r8.b(), 48, 0, false, 6, null), R.drawable.icon_avatar_default_female);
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
