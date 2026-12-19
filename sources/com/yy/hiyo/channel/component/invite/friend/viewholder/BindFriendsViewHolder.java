package com.yy.hiyo.channel.component.invite.friend.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.databinding.m0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class BindFriendsViewHolder extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.component.invite.friend.data.a> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final m0 b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.friend.viewholder.BindFriendsViewHolder$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1300a extends BaseItemBinder<com.yy.hiyo.channel.component.invite.friend.data.a, BindFriendsViewHolder> {
            final /* synthetic */ View.OnClickListener b;

            C1300a(View.OnClickListener r1) {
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
            protected BindFriendsViewHolder q(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
                Intrinsics.checkNotNullParameter(r5, "inflater");
                Intrinsics.checkNotNullParameter(r6, "parent");
                Context r7 = r6.getContext();
                Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
                LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
                Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
                m0 r8 = m0.c(r2, r6, false);     // Catch: Exception -> L5
            L7:
                Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(\n        …ate\n                    )");
                BindFriendsViewHolder r9 = new BindFriendsViewHolder(r8);
                r9.t(this.b);
                return r9;
            L5:
                e = move-exception;
                com.yy.framework.extension.c.b.a(r7, e);
                LayoutInflater r10 = LayoutInflater.from(r7);
                Intrinsics.checkNotNullExpressionValue(r10, "from(context)");
                r8 = m0.c(r10, r6, false);
                goto L7
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @Nullable
        public final BaseItemBinder<com.yy.hiyo.channel.component.invite.friend.data.a, BindFriendsViewHolder> a(@NotNull View.OnClickListener r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C1300a(r2);
        }
    }

    static {
        c = new a(null);
    }

    public BindFriendsViewHolder(@NotNull m0 r3) {
        Intrinsics.checkNotNullParameter(r3, "binding");
        super(r3.b());
        this.b = r3;
        YYTextView r0 = r3.d;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.tvBind");
        com.yy.weight.extensions.k.Q(r0);
        YYTextView r4 = r3.g;
        Intrinsics.checkNotNullExpressionValue(r4, "binding.tvTitle");
        com.yy.weight.extensions.k.Q(r4);
    }

    private final void u(com.yy.hiyo.channel.component.invite.friend.data.a r3) {
        if (r3 != null) goto L5;
    L7:
        boolean r4 = false;
    L9:
        if (r4 == false) goto L11;
        this.b.b.setVisibility(0);
        this.b.c.setVisibility(8);
        return;
    L11:
        this.b.b.setVisibility(8);
        this.b.c.setVisibility(0);
        return;
    L5:
        if (r3.a() != 0) goto L7;
        r4 = true;
        goto L9
    }

    public void s(@NotNull com.yy.hiyo.channel.component.invite.friend.data.a r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        u(r3);
        this.b.d.setTag(r3.b());
        String r4 = r3.b();
        if (Intrinsics.c(r4, "fb") == false) goto L7;
        this.b.f.setImageResource(R.drawable.icon_bind_fb);
        YYTextView r5 = this.b.g;
        int r0 = R.string.chat_fb_btn;
    L5:
        r5.setText(x0.k(r0));
        return;
    L7:
        if (Intrinsics.c(r4, "phone") == false) goto L10;
        this.b.f.setImageResource(R.drawable.icon_bind_phone);
        r5 = this.b.g;
        r0 = R.string.bind_phone_contact_btn;
        goto L5
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.component.invite.friend.data.a r1) {
        s(r1);
    }

    public final void t(@NotNull final View.OnClickListener r8) {
        Intrinsics.checkNotNullParameter(r8, "listener");
        com.yy.weight.extensions.k.k(this.b.d, 0, new BindFriendsViewHolder$setOnClickListener$1(r8), 1, null);
    }
}
