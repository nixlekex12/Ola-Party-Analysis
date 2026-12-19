package com.yy.hiyo.channel.component.bottombar.toolsItem;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.base.bean.f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends BaseItemBinder.ViewHolder<f> {

    @NotNull
    public static final a f = null;
    private final int b;
    private final boolean c;

    @NotNull
    private YYTextView d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.bottombar.toolsItem.d$a$a, reason: collision with other inner class name */
        public static final class C1269a extends BaseItemBinder<f, d> {
            final /* synthetic */ int b;
            final /* synthetic */ boolean c;

            C1269a(int r1, boolean r2) {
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
            protected d q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_item_title, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new d(r5, this.b, this.c);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<f, d> a(int r2, boolean r3) {
            return new C1269a(r2, r3);
        }
    }

    static {
        f = new a(null);
    }

    public d(@NotNull View r2, int r3, boolean r4) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = r3;
        this.c = r4;
        View r5 = r2.findViewById(R.id.tittle);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.tittle)");
        this.d = (YYTextView) r5;
    }

    public void s(@NotNull f r2) {
        Intrinsics.checkNotNullParameter(r2, "bottomItemBean");
        super.setData(getData());
        this.d.setText(r2.a());
        if (this.c == false) goto L5;
        this.d.setTextSize(12.0f);
        YYTextView r3 = this.d;
        int r0 = 0;
    L6:
        r3.setTypeface(Typeface.defaultFromStyle(r0));
        return;
    L5:
        this.d.setTextSize(15.0f);
        r3 = this.d;
        r0 = 1;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(f r1) {
        s(r1);
    }
}
