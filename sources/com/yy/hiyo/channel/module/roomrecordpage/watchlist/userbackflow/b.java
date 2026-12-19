package com.yy.hiyo.channel.module.roomrecordpage.watchlist.userbackflow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.user.api.recall.GetRedPointDataRes;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class b extends BaseItemBinder.ViewHolder<GetRedPointDataRes> {

    @NotNull
    public static final a b = null;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.channel.module.roomrecordpage.watchlist.userbackflow.b$a$a, reason: collision with other inner class name */
        public static final class C1532a extends BaseItemBinder<GetRedPointDataRes, b> {
            C1532a() {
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
            protected b q(@NotNull LayoutInflater r8, @NotNull ViewGroup r9) {
                Intrinsics.checkNotNullParameter(r8, "inflater");
                Intrinsics.checkNotNullParameter(r9, "parent");
                Context r1 = r9.getContext();
                Intrinsics.checkNotNullExpressionValue(r1, "parent.context");
                return new b(new BackflowEntranceView(r1, null, 0, 6, null));
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<GetRedPointDataRes, b> a() {
            return new C1532a();
        }
    }

    static {
        b = new a(null);
    }

    public b(@NotNull View r4) {
        Intrinsics.checkNotNullParameter(r4, "itemView");
        super(r4);
        r4.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
    }

    public void s(@NotNull GetRedPointDataRes r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        super.setData(r3);
        View r0 = this.itemView;
        if ((r0 instanceof BackflowEntranceView) == false) goto L6;
        Intrinsics.f(r0, "null cannot be cast to non-null type com.yy.hiyo.channel.module.roomrecordpage.watchlist.userbackflow.BackflowEntranceView");
        ((BackflowEntranceView) r0).lc(r3);
        return;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(GetRedPointDataRes r1) {
        s(r1);
    }
}
