package com.yy.hiyo.im.session.ui.window.chattab.channeltemplate;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class e extends BaseItemBinder.ViewHolder<d> {

    @NotNull
    public static final a c = null;

    @NotNull
    private final YYTextView b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.ui.window.chattab.channeltemplate.e$a$a, reason: collision with other inner class name */
        public static final class C1968a extends BaseItemBinder<d, e> {
            C1968a() {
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
            protected e q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_pure_text_holder, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…xt_holder, parent, false)");
                return new e(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<d, e> a() {
            return new C1968a();
        }
    }

    static {
        c = new a(null);
    }

    public e(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        View r3 = r2.findViewById(R.id.tv_text);
        Intrinsics.checkNotNullExpressionValue(r3, "itemView.findViewById(R.id.tv_text)");
        this.b = (YYTextView) r3;
    }

    public void s(@NotNull d r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.b.setText(r2.a());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(d r1) {
        s(r1);
    }
}
