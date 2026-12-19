package com.yy.hiyo.gamelist.home.topchart.page.latestpage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.FontUtils;
import com.yy.weight.extensions.k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class g extends BaseVH<com.yy.hiyo.gamelist.home.adapter.item.topchart.c> {

    @NotNull
    public static final a g = null;

    @NotNull
    private final YYTextView d;

    @NotNull
    private final YYTextView f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.gamelist.home.topchart.page.latestpage.g$a$a, reason: collision with other inner class name */
        public static final class C1928a extends BaseItemBinder<com.yy.hiyo.gamelist.home.adapter.item.topchart.c, g> {
            C1928a() {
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
            protected g q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.layout_home_top_chart_latesd_title_tiem, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…itle_tiem, parent, false)");
                return new g(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.gamelist.home.adapter.item.topchart.c, g> a() {
            return new C1928a();
        }
    }

    static {
        g = new a(null);
    }

    public g(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r0 = r3.findViewById(R.id.tvDateMonth);
        Intrinsics.checkNotNullExpressionValue(r0, "itemView.findViewById(R.id.tvDateMonth)");
        this.d = (YYTextView) r0;
        View r4 = r3.findViewById(R.id.tvDateDay);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tvDateDay)");
        this.f = (YYTextView) r4;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.gamelist.home.adapter.item.topchart.c) r1);
    }

    public void w(@NotNull com.yy.hiyo.gamelist.home.adapter.item.topchart.c r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        if (r5.a().length() < 8) goto L5;
        YYTextView r0 = this.d;
        String r1 = r5.a().substring(4, 6);
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String…ing(startIndex, endIndex)");
        r0.setText(r1);
        YYTextView r2 = this.f;
        StringBuilder r3 = new StringBuilder();
        r3.append('.');
        String r6 = r5.a().substring(6);
        Intrinsics.checkNotNullExpressionValue(r6, "this as java.lang.String).substring(startIndex)");
        r3.append(r6);
        r2.setText(r3.toString());
    L6:
        YYTextView r7 = this.d;
        FontUtils.FontType r4 = FontUtils.FontType.HagoTitle;
        k.D(r7, r4);
        k.D(this.f, r4);
        return;
    L5:
        this.d.setText("");
        this.f.setText("");
        goto L6
    }
}
