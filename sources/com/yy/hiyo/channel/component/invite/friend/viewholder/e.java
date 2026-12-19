package com.yy.hiyo.channel.component.invite.friend.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.component.invite.friend.data.k> {

    @NotNull
    public static final a b = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.invite.friend.viewholder.e$a$a, reason: collision with other inner class name */
        @SourceDebugExtension
        public static final class C1305a extends BaseItemBinder<com.yy.hiyo.channel.component.invite.friend.data.k, e> {
            final /* synthetic */ Function0<Unit> b;

            C1305a(Function0<Unit> r1) {
                this.b = r1;
            }

            public static /* synthetic */ void q(Function0 r0, View r1) {
                s(r0, r1);
            }

            private static final void s(Function0 r0, View r1) {
                Intrinsics.checkNotNullParameter(r0, "$clickListener");
                r0.invoke();
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            @NotNull
            protected e r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                e r5 = new e(r3.inflate(R.layout.item_share_friend_panel_more_friend, r4, false));
                final Function0<Unit> r6 = this.b;
                r5.itemView.setOnClickListener(new d(r6));
                return r5;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.component.invite.friend.data.k, e> a(@NotNull Function0<Unit> r2) {
            Intrinsics.checkNotNullParameter(r2, "clickListener");
            return new C1305a(r2);
        }
    }

    static {
        b = new a(null);
    }

    public e(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }

    @JvmStatic
    @NotNull
    public static final BaseItemBinder<com.yy.hiyo.channel.component.invite.friend.data.k, e> s(@NotNull Function0<Unit> r1) {
        return b.a(r1);
    }
}
