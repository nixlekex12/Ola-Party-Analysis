package com.yy.hiyo.wallet.ai.ui.vh;

import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.wallet.base.ai.data.AiCimPackItemInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class a extends c {

    @NotNull
    public static final C2451a j = null;

    /* JADX INFO: renamed from: com.yy.hiyo.wallet.ai.ui.vh.a$a, reason: collision with other inner class name */
    public static final class C2451a {

        /* JADX INFO: renamed from: com.yy.hiyo.wallet.ai.ui.vh.a$a$a, reason: collision with other inner class name */
        public static final class C2452a extends BaseItemBinder<AiCimPackItemInfo, a> {
            final /* synthetic */ com.yy.hiyo.wallet.ai.c b;

            C2452a(com.yy.hiyo.wallet.ai.c r1) {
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
            protected a q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_ai_pack_new_user_vh_item, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new a(r5, this.b);
            }
        }

        private C2451a() {
        }

        public /* synthetic */ C2451a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<AiCimPackItemInfo, a> a(@NotNull com.yy.hiyo.wallet.ai.c r2) {
            Intrinsics.checkNotNullParameter(r2, "clickListener");
            return new C2452a(r2);
        }
    }

    static {
        j = new C2451a(null);
    }

    public a(@NotNull View r2, @NotNull com.yy.hiyo.wallet.ai.c r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2, r3);
    }

    @Override // com.yy.hiyo.wallet.ai.ui.vh.c
    public void w(@NotNull SpannableStringBuilder r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "spannableString");
        Intrinsics.checkNotNullParameter(r3, "price");
    }
}
