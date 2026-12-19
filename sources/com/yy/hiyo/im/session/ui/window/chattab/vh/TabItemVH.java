package com.yy.hiyo.im.session.ui.window.chattab.vh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.event.b;
import com.yy.appbase.common.event.c;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.im.session.base.data.BaseTab;
import com.yy.hiyo.im.session.ui.window.chattab.view.ChannelTabView;
import com.yy.hiyo.im.session.ui.window.chattab.view.TabView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class TabItemVH extends BaseVH<BaseTab> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final TabView d;

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.im.session.ui.window.chattab.vh.TabItemVH$a$a, reason: collision with other inner class name */
        public static final class C1971a extends BaseItemBinder<BaseTab, TabItemVH> {
            final /* synthetic */ c b;

            C1971a(c r1) {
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
            protected TabItemVH q(@NotNull LayoutInflater r7, @NotNull ViewGroup r8) {
                Intrinsics.checkNotNullParameter(r7, "inflater");
                Intrinsics.checkNotNullParameter(r8, "parent");
                Context r1 = r8.getContext();
                Intrinsics.checkNotNullExpressionValue(r1, "parent.context");
                ChannelTabView r9 = new ChannelTabView(r1, null, 0, 6, null);
                r9.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                TabItemVH r10 = new TabItemVH(r9);
                r10.v(this.b);
                return r10;
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<BaseTab, TabItemVH> a(@NotNull c r2) {
            Intrinsics.checkNotNullParameter(r2, "eventHandlerProvider");
            return new C1971a(r2);
        }
    }

    static {
        f = new a(null);
    }

    public TabItemVH(@NotNull TabView r3) {
        Intrinsics.checkNotNullParameter(r3, "tabView");
        super(r3, null, 2, null);
        this.d = r3;
        r3.setOnSelectListener(new AnonymousClass1(this));
        r3.setOnDoubleClickListener(new AnonymousClass2(this));
    }

    public static final /* synthetic */ b w(TabItemVH r0) {
        return r0.t();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((BaseTab) r1);
    }

    public void x(@NotNull BaseTab r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.d.setData(r2);
    }
}
