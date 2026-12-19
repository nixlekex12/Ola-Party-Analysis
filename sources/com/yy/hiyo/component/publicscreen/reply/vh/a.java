package com.yy.hiyo.component.publicscreen.reply.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.utils.x0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends BaseVH<com.yy.hiyo.component.publicscreen.reply.bean.a> {

    @NotNull
    public static final C1793a f = null;

    @NotNull
    private final YYTextView d;

    /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.reply.vh.a$a, reason: collision with other inner class name */
    public static final class C1793a {

        /* JADX INFO: renamed from: com.yy.hiyo.component.publicscreen.reply.vh.a$a$a, reason: collision with other inner class name */
        public static final class C1794a extends BaseItemBinder<com.yy.hiyo.component.publicscreen.reply.bean.a, a> {
            final /* synthetic */ com.yy.appbase.common.event.c b;

            C1794a(com.yy.appbase.common.event.c r1) {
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
                View r5 = r3.inflate(R.layout.layout_reply_detail_comment_vh, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                a r6 = new a(r5);
                r6.v(this.b);
                return r6;
            }
        }

        private C1793a() {
        }

        public /* synthetic */ C1793a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.component.publicscreen.reply.bean.a, a> a(@Nullable com.yy.appbase.common.event.c r2) {
            return new C1794a(r2);
        }
    }

    static {
        f = new C1793a(null);
    }

    public a(@NotNull View r3) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        View r4 = r3.findViewById(R.id.tv_text);
        Intrinsics.checkNotNullExpressionValue(r4, "itemView.findViewById(R.id.tv_text)");
        this.d = (YYTextView) r4;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        w((com.yy.hiyo.component.publicscreen.reply.bean.a) r1);
    }

    public void w(@NotNull com.yy.hiyo.component.publicscreen.reply.bean.a r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        super.setData(r4);
        this.d.setText(x0.l(R.string.tip_reply_detail_comment_count, new Object[]{Integer.valueOf(r4.a())}));
    }
}
