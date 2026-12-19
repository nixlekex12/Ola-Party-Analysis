package com.yy.hiyo.channel.plugins.audiopk.invite.ui.item;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.plugins.audiopk.invite.data.b> {

    @NotNull
    public static final C1542a b = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.invite.ui.item.a$a, reason: collision with other inner class name */
    public static final class C1542a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.plugins.audiopk.invite.ui.item.a$a$a, reason: collision with other inner class name */
        public static final class C1543a extends BaseItemBinder<com.yy.hiyo.channel.plugins.audiopk.invite.data.b, a> {
            C1543a() {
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
            protected a q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_audio_pk_invite_empty, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new a(r5);
            }
        }

        private C1542a() {
        }

        public /* synthetic */ C1542a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.plugins.audiopk.invite.data.b, a> a() {
            return new C1543a();
        }
    }

    static {
        b = new C1542a(null);
    }

    public a(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
    }
}
