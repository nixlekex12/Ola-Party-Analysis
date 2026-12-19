package com.yy.hiyo.plugintools.budredhead.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.m1;
import com.yy.hiyo.plugintools.base.common.ToolSeatData;
import java.util.Iterator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class SeatItemVH extends BaseItemBinder.ViewHolder<m1> {

    @NotNull
    public static final a h = null;

    @NotNull
    private final View b;

    @NotNull
    private final com.yy.hiyo.plugintools.common.callback.c c;

    @NotNull
    private final kotlin.j d;
    private final YYTextView f;
    private final YYImageView g;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.plugintools.budredhead.ui.SeatItemVH$a$a, reason: collision with other inner class name */
        public static final class C2232a extends BaseItemBinder<m1, SeatItemVH> {
            final /* synthetic */ com.yy.hiyo.plugintools.common.callback.c b;

            C2232a(com.yy.hiyo.plugintools.common.callback.c r1) {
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
            protected SeatItemVH q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                View r5 = r3.inflate(R.layout.layout_seat_item, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new SeatItemVH(r5, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<m1, SeatItemVH> a(@NotNull com.yy.hiyo.plugintools.common.callback.c r2) {
            Intrinsics.checkNotNullParameter(r2, "callback");
            return new C2232a(r2);
        }
    }

    static {
        h = new a(null);
    }

    public SeatItemVH(@NotNull View r2, @NotNull com.yy.hiyo.plugintools.common.callback.c r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.b = r2;
        this.c = r3;
        this.d = kotlin.k.b(new SeatItemVH$binder$2(this));
        YYTextView r4 = (YYTextView) r2.findViewById(R.id.seatIndexTv);
        this.f = r4;
        this.g = (YYImageView) r2.findViewById(R.id.selectStatus);
        r4.setOnClickListener(new t(this));
    }

    public static /* synthetic */ void s(SeatItemVH r0, View r1) {
        t(r0, r1);
    }

    private static final void t(SeatItemVH r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.c.X2(r0.getData().a);
    }

    private final com.yy.base.event.kvo.helper.a u() {
        return (com.yy.base.event.kvo.helper.a) this.d.getValue();
    }

    private final void w(com.yy.base.event.kvo.list.a<Integer> r7) {
        Integer r0 = null;
        boolean r1 = true;
        if (r7 == null) goto L17;
        Iterator<Integer> r8 = r7.iterator();
    L6:
        if (r8.hasNext() == false) goto L16;
        Integer r3 = r8.next();
        Integer r4 = r3;
        int r5 = getData().a;
        if (r4 != null) goto L11;
    L13:
        boolean r6 = false;
    L14:
        if (r6 == false) goto L6;
        r0 = r3;
        goto L16
    L11:
        if (r4.intValue() != r5) goto L13;
        r6 = true;
    L16:
        r0 = r0;
    L17:
        YYTextView r9 = this.f;
        if (r0 == null) goto L20;
        int r10 = R.color.color_ffef16;
    L21:
        r9.setTextColor(x0.b(r10));
        YYTextView r11 = this.f;
        if (r0 == null) goto L24;
        boolean r12 = true;
    L25:
        r11.setSelected(r12);
        YYImageView r13 = this.g;
        if (r0 != null) goto L29;
        r1 = false;
    L29:
        r13.setSelected(r1);
        return;
    L24:
        r12 = false;
        goto L25
    L20:
        r10 = R.color.color_ffffff;
        goto L21
    }

    @KvoMethodAnnotation(name = "key_select_seat_index", sourceClass = ToolSeatData.class)
    public final void onSeatIndexChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, "eventIntent");
        w((com.yy.base.event.kvo.list.a) r2.o());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(m1 r1) {
        v(r1);
    }

    public void v(@NotNull m1 r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.f.setText(x0.l(R.string.tips_seat_index_x, new Object[]{Integer.valueOf(getLayoutPosition() + 1)}));
        u().a();
        u().d(this.c.gd());
    }
}
