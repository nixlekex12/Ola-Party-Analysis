package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.CommonPostItemInfo;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import com.yy.hiyo.bbs.bussiness.post.postitem.posttype.CommonPostItemView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BottomView;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class h1 extends e<CommonPostItemInfo> implements com.yy.hiyo.bbs.bussiness.post.postitem.d, com.yy.hiyo.bbs.bussiness.post.postitem.c {

    @NotNull
    public static final b j = null;

    @NotNull
    private final CommonPostItemView h;

    @NotNull
    private CommonPostListView i;

    public static final class a implements DoubleClickToLikeRelativeLayout.b {
        final /* synthetic */ h1 a;

        a(h1 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout.b
        public void onDoubleClick() {
            BasePostInfo r0 = h1.z(this.a).getMInfo();
            if (r0 == null) goto L5;
            Boolean r1 = Boolean.valueOf(r0.getLiked());
        L6:
            Intrinsics.e(r1);
            if (r1.booleanValue() == true) goto L13;
            CommonPostItemView r2 = h1.z(this.a);
            if (r2 == null) goto L13;
            BottomView r3 = r2.getBottomView();
            if (r3 == null) goto L13;
            r3.j0();
        L13:
            com.yy.hiyo.bbs.b1.a.o1(1);
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class b {

        public static final class a extends BaseItemBinder<CommonPostItemInfo, h1> {
            final /* synthetic */ CommonPostListView b;
            final /* synthetic */ com.yy.appbase.common.event.c c;

            a(CommonPostListView r1, com.yy.appbase.common.event.c r2) {
                this.b = r1;
                this.c = r2;
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void e(RecyclerView.a0 r1, Object r2, List r3) {
                q((h1) r1, (CommonPostItemInfo) r2, r3);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder, me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ RecyclerView.a0 f(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            @Override // me.drakeet.multitype.d
            public /* bridge */ /* synthetic */ void j(RecyclerView.a0 r1) {
                s((h1) r1);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ void m(BaseItemBinder.ViewHolder r1, CommonPostItemInfo r2, List r3) {
                q((h1) r1, r2, r3);
            }

            @Override // com.yy.appbase.ui.adapter.BaseItemBinder
            public /* bridge */ /* synthetic */ BaseItemBinder.ViewHolder n(LayoutInflater r1, ViewGroup r2) {
                return r(r1, r2);
            }

            protected void q(@NotNull h1 r2, @NotNull CommonPostItemInfo r3, @NotNull List<Object> r4) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                Intrinsics.checkNotNullParameter(r3, "item");
                Intrinsics.checkNotNullParameter(r4, "payloads");
                r2.B(this.b);
                r2.v(this.c);
                super.m(r2, r3, r4);
            }

            @NotNull
            protected h1 r(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                Context r5 = r4.getContext();
                Intrinsics.checkNotNullExpressionValue(r5, "parent.context");
                h1 r6 = new h1(new CommonPostItemView(r5), this.b);
                r6.v(this.c);
                return r6;
            }

            protected void s(@NotNull h1 r2) {
                Intrinsics.checkNotNullParameter(r2, "holder");
                super.j(r2);
                r2.A();
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<CommonPostItemInfo, h1> a(@Nullable com.yy.appbase.common.event.c r2, @NotNull CommonPostListView r3) {
            Intrinsics.checkNotNullParameter(r3, "commonPostListData");
            return new a(r3, r2);
        }
    }

    static {
        j = new b(null);
    }

    public h1(@NotNull CommonPostItemView r2, @NotNull CommonPostListView r3) {
        Intrinsics.checkNotNullParameter(r2, "postView");
        Intrinsics.checkNotNullParameter(r3, "commonPostListData");
        super(r2, r3);
        this.h = r2;
        this.i = r3;
        View r4 = r2.getMRootView();
        if (r4 == null) goto L5;
        r4.setOnClickListener(new g1(this));
    L5:
        DoubleClickToLikeRelativeLayout r5 = r2.getMDoubleClickGiveLikeView();
        if (r5 == null) goto L9;
        r5.setMOnClickBack(new a(this));
    L9:
        r2.setChannelPostInfo(this.i.getChannelPostInfo());
    }

    public static /* synthetic */ void x(h1 r0, View r1) {
        y(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void y(h1 r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.appbase.common.event.b r9 = r7.t();
        if (r9 == null) goto L5;
        T r0 = r7.getData();
        Intrinsics.checkNotNullExpressionValue(r0, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r9, new com.yy.hiyo.bbs.bussiness.tag.event.p((BasePostInfo) r0, false, null, 6, null), null, 2, null);
    L5:
        r7.h.X3();
    }

    public static final /* synthetic */ CommonPostItemView z(h1 r0) {
        return r0.h;
    }

    public final void A() {
        this.h.y3();
    }

    public final void B(@NotNull CommonPostListView r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.i = r2;
    }

    public void C(@NotNull CommonPostItemInfo r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.w(r2);
        r2.setListTopicId(this.i.getCurrentTopicId());
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.d
    public boolean c() {
        return this.h.N3();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.d
    public void d(boolean r2) {
        this.h.u3(r2);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        this.h.v3();
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewDetach() {
        super.onViewDetach();
        this.h.w3();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.c
    public void p0() {
        this.h.onPageHide();
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.c
    public void q0() {
        this.h.onPageShow();
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.vh.e, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        C((CommonPostItemInfo) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.vh.e
    public /* bridge */ /* synthetic */ void w(BasePostInfo r1) {
        C((CommonPostItemInfo) r1);
    }
}
