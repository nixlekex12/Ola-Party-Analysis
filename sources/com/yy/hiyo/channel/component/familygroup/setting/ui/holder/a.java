package com.yy.hiyo.channel.component.familygroup.setting.ui.holder;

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

/* JADX INFO: loaded from: classes6.dex */
public final class a extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.family.c> {

    @NotNull
    public static final C1286a f = null;

    @NotNull
    private final View b;

    @NotNull
    private final com.yy.hiyo.channel.component.familygroup.setting.callback.a c;
    private final YYTextView d;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.component.familygroup.setting.ui.holder.a$a, reason: collision with other inner class name */
    public static final class C1286a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.component.familygroup.setting.ui.holder.a$a$a, reason: collision with other inner class name */
        public static final class C1287a extends BaseItemBinder<com.yy.hiyo.channel.family.c, a> {
            final /* synthetic */ com.yy.hiyo.channel.component.familygroup.setting.callback.a b;

            C1287a(com.yy.hiyo.channel.component.familygroup.setting.callback.a r1) {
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
                View r5 = r3.inflate(R.layout.layout_inact_divide_vh, r4, false);
                Intrinsics.checkNotNullExpressionValue(r5, "itemView");
                return new a(r5, this.b);
            }
        }

        private C1286a() {
        }

        public /* synthetic */ C1286a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<com.yy.hiyo.channel.family.c, a> a(@NotNull com.yy.hiyo.channel.component.familygroup.setting.callback.a r2) {
            Intrinsics.checkNotNullParameter(r2, "statusClickListener");
            return new C1287a(r2);
        }
    }

    static {
        f = new C1286a(null);
    }

    public a(@NotNull View r2, @NotNull com.yy.hiyo.channel.component.familygroup.setting.callback.a r3) {
        Intrinsics.checkNotNullParameter(r2, "itemView");
        Intrinsics.checkNotNullParameter(r3, "callback");
        super(r2);
        this.b = r2;
        this.c = r3;
        this.d = (YYTextView) r2.findViewById(R.id.contentTv);
    }

    public void s(@NotNull com.yy.hiyo.channel.family.c r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.d.setText(r2.a());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.family.c r1) {
        s(r1);
    }
}
