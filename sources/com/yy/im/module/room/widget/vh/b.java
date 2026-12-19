package com.yy.im.module.room.widget.vh;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.memoryrecycle.views.YYTextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends BaseVH<String> {

    @NotNull
    public static final a g = null;

    @Nullable
    private final com.yy.im.module.room.widget.callback.a d;

    @NotNull
    private final YYTextView f;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.im.module.room.widget.vh.b$a$a, reason: collision with other inner class name */
        public static final class C2623a extends BaseItemBinder<String, b> {
            final /* synthetic */ com.yy.im.module.room.widget.callback.a b;

            C2623a(com.yy.im.module.room.widget.callback.a r1) {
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
            protected b q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_mask_match_input_item, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…nput_item, parent, false)");
                return new b(r6, this.b);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<String, b> a(@NotNull com.yy.im.module.room.widget.callback.a r2) {
            Intrinsics.checkNotNullParameter(r2, "listener");
            return new C2623a(r2);
        }
    }

    static {
        g = new a(null);
    }

    public b(@NotNull View r3, @Nullable com.yy.im.module.room.widget.callback.a r4) {
        Intrinsics.checkNotNullParameter(r3, "itemView");
        super(r3, null, 2, null);
        this.d = r4;
        View r5 = r3.findViewById(R.id.inputItem);
        Intrinsics.checkNotNullExpressionValue(r5, "itemView.findViewById(R.id.inputItem)");
        this.f = (YYTextView) r5;
        r3.setOnClickListener(new com.yy.im.module.room.widget.vh.a(this));
    }

    public static /* synthetic */ void w(b r0, View r1) {
        x(r0, r1);
    }

    private static final void x(b r1, View r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.im.module.room.widget.callback.a r3 = r1.d;
        if (r3 == null) goto L6;
        String r4 = r1.getData();
        Intrinsics.checkNotNullExpressionValue(r4, RemoteMessageConst.DATA);
        r3.a(r4);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((String) r1);
    }

    public void y(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.f.setText(r2);
        com.yy.im.module.room.widget.callback.a r0 = this.d;
        if (r0 == null) goto L6;
        r0.b(r2);
        return;
    }
}
