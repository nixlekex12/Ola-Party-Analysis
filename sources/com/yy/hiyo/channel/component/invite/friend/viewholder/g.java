package com.yy.hiyo.channel.component.invite.friend.viewholder;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.databinding.c1;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class g extends BaseItemBinder<com.yy.hiyo.channel.component.invite.friend.data.l, b> {

    @Nullable
    private a b;

    public interface a {
        void fa(@NotNull com.yy.hiyo.channel.component.invite.friend.data.l r1);
    }

    public final class b extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.component.invite.friend.data.l> {

        @NotNull
        private final c1 b;
        final /* synthetic */ g c;

        public b(@NotNull g r2, c1 r3) {
            Intrinsics.checkNotNullParameter(r3, "binding");
            this.c = r2;
            super(r3.b());
            this.b = r3;
        }

        @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
        public /* bridge */ /* synthetic */ void onPartialUpdate(com.yy.hiyo.channel.component.invite.friend.data.l r1, List r2) {
            t(r1, r2);
        }

        @NotNull
        public final c1 s() {
            return this.b;
        }

        public void t(@Nullable com.yy.hiyo.channel.component.invite.friend.data.l r3, @Nullable List<Object> r4) {
            super.onPartialUpdate(r3, r4);
            if (r4 == null) goto L5;
            Object r0 = r4.get(0);
        L7:
            if ((r0 instanceof Integer) == false) goto L10;
            g r1 = this.c;
            Object r5 = r4.get(0);
            Intrinsics.f(r5, "null cannot be cast to non-null type kotlin.Int");
            int r6 = ((Integer) r5).intValue();
            YYTextView r7 = this.b.c;
            Intrinsics.checkNotNullExpressionValue(r7, "binding.tvBtnNotify");
            g.r(r1, r6, r7);
            return;
        L10:
            return;
        L5:
            r0 = null;
            goto L7
        }
    }

    public g(@Nullable a r1) {
        this.b = r1;
    }

    public static /* synthetic */ void q(g r0, com.yy.hiyo.channel.component.invite.friend.data.l r1, View r2) {
        t(r0, r1, r2);
    }

    public static final /* synthetic */ void r(g r0, int r1, YYTextView r2) {
        r0.v(r1, r2);
    }

    private static final void t(g r0, com.yy.hiyo.channel.component.invite.friend.data.l r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$item");
        a r3 = r0.b;
        if (r3 == null) goto L6;
        r3.fa(r1);
        return;
    }

    private final void v(int r2, YYTextView r3) {
        if (r2 != 3) goto L5;
        r3.setEnabled(true);
        int r4 = R.string.btn_invite_friend_notifyable;
    L9:
        r3.setText(r4);
        return;
    L5:
        if (r2 != 4) goto L11;
        r3.setEnabled(false);
        r4 = R.string.btn_invite_friend_notified;
        goto L9
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ void e(RecyclerView.a0 r1, Object r2, List r3) {
        s((b) r1, (com.yy.hiyo.channel.component.invite.friend.data.l) r2, r3);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
    public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
        return u(r1, r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder
    public /* bridge */ /* synthetic */ void m(BaseItemBinder.ViewHolder r1, com.yy.hiyo.channel.component.invite.friend.data.l r2, List r3) {
        s((b) r1, r2, r3);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder
    public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
        return u(r1, r2);
    }

    protected void s(@NotNull b r3, @NotNull final com.yy.hiyo.channel.component.invite.friend.data.l r4, @NotNull List<Object> r5) {
        Intrinsics.checkNotNullParameter(r3, "holder");
        Intrinsics.checkNotNullParameter(r4, "item");
        Intrinsics.checkNotNullParameter(r5, "payloads");
        super.m(r3, r4, r5);
        int r6 = r4.a();
        YYTextView r0 = r3.s().c;
        Intrinsics.checkNotNullExpressionValue(r0, "holder.binding.tvBtnNotify");
        v(r6, r0);
        r3.s().c.setOnClickListener(new f(this, r4));
    }

    @NotNull
    protected b u(@NotNull LayoutInflater r5, @NotNull ViewGroup r6) {
        Intrinsics.checkNotNullParameter(r5, "inflater");
        Intrinsics.checkNotNullParameter(r6, "parent");
        Context r7 = r6.getContext();
        Intrinsics.checkNotNullExpressionValue(r7, "parent.context");
        LayoutInflater r2 = LayoutInflater.from(r7);     // Catch: Exception -> L5
        Intrinsics.checkNotNullExpressionValue(r2, "from(context)");     // Catch: Exception -> L5
        c1 r8 = c1.c(r2, r6, false);     // Catch: Exception -> L5
    L7:
        Intrinsics.checkNotNullExpressionValue(r8, "bindingInflate(parent.co…tifyFansBinding::inflate)");
        return new b(this, r8);
    L5:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r7, e);
        LayoutInflater r9 = LayoutInflater.from(r7);
        Intrinsics.checkNotNullExpressionValue(r9, "from(context)");
        r8 = c1.c(r9, r6, false);
        goto L7
    }
}
