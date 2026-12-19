package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.relation.findfriend.v2.data.o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends com.yy.hiyo.relation.findfriend.v2.ui.viewholder.a<o> {

    @NotNull
    public static final a c = null;
    private final YYTextView b;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.f$a$a, reason: collision with other inner class name */
        public static final class C2303a extends BaseItemBinder<o, f> {
            C2303a() {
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
            protected f q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_find_friend_title, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…end_title, parent, false)");
                return new f(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<o, f> a() {
            return new C2303a();
        }
    }

    static {
        c = new a(null);
    }

    public f(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        super(r2);
        this.b = (YYTextView) r2.findViewById(R.id.tv_title);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        u((o) r1);
    }

    public void u(@NotNull o r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        YYTextView r0 = this.b;
        String r3 = r2.a();
        if (r3 != null) goto L5;
        r3 = "";
    L5:
        r0.setText(r3);
    }
}
