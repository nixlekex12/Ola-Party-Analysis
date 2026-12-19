package com.yy.hiyo.bbs.bussiness.tag.vh;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.postinfo.UnknowPostInfo;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BottomView;
import com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class z3 extends e<UnknowPostInfo> {

    @NotNull
    public static final b j = null;

    @NotNull
    private final com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost.c h;

    @NotNull
    private final CommonPostListView i;

    public static final class a implements DoubleClickToLikeRelativeLayout.b {
        final /* synthetic */ z3 a;

        a(z3 r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.bbs.widget.DoubleClickToLikeRelativeLayout.b
        public void onDoubleClick() {
            BasePostInfo r0 = z3.z(this.a).getMInfo();
            if (r0 == null) goto L5;
            Boolean r1 = Boolean.valueOf(r0.getLiked());
        L6:
            Intrinsics.e(r1);
            if (r1.booleanValue() == true) goto L13;
            com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost.c r2 = z3.z(this.a);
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

        public static final class a extends BaseItemBinder<UnknowPostInfo, z3> {
            final /* synthetic */ CommonPostListView b;
            final /* synthetic */ com.yy.appbase.common.event.c c;

            a(CommonPostListView r1, com.yy.appbase.common.event.c r2) {
                this.b = r1;
                this.c = r2;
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
            protected z3 q(@NotNull LayoutInflater r3, @NotNull ViewGroup r4) {
                Intrinsics.checkNotNullParameter(r3, "inflater");
                Intrinsics.checkNotNullParameter(r4, "parent");
                Context r5 = r4.getContext();
                Intrinsics.checkNotNullExpressionValue(r5, "parent.context");
                z3 r6 = new z3(new com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost.c(r5), this.b);
                r6.v(this.c);
                return r6;
            }
        }

        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<UnknowPostInfo, z3> a(@Nullable com.yy.appbase.common.event.c r2, @NotNull CommonPostListView r3) {
            Intrinsics.checkNotNullParameter(r3, "commonPostListData");
            return new a(r3, r2);
        }
    }

    static {
        j = new b(null);
    }

    public z3(@NotNull com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost.c r3, @NotNull CommonPostListView r4) {
        Intrinsics.checkNotNullParameter(r3, "postView");
        Intrinsics.checkNotNullParameter(r4, "commonPostListData");
        super(r3, r4);
        this.h = r3;
        this.i = r4;
        View r0 = r3.getMRootView();
        if (r0 == null) goto L5;
        r0.setOnClickListener(new y3(this));
    L5:
        DoubleClickToLikeRelativeLayout r1 = r3.getMDoubleClickGiveLikeView();
        if (r1 == null) goto L9;
        r1.setMOnClickBack(new a(this));
    L9:
        r3.setChannelPostInfo(r4.getChannelPostInfo());
    }

    public static /* synthetic */ void x(z3 r0, View r1) {
        y(r0, r1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void y(z3 r7, View r8) {
        Intrinsics.checkNotNullParameter(r7, "this$0");
        com.yy.appbase.common.event.b r9 = r7.t();
        if (r9 == null) goto L6;
        T r10 = r7.getData();
        Intrinsics.checkNotNullExpressionValue(r10, RemoteMessageConst.DATA);
        com.yy.appbase.common.event.b.a.a(r9, new com.yy.hiyo.bbs.bussiness.tag.event.p((BasePostInfo) r10, false, null, 6, null), null, 2, null);
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.bussiness.post.postitem.posttype.unknownpost.c z(z3 r0) {
        return r0.h;
    }

    public void A(@NotNull UnknowPostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.w(r2);
        r2.setListTopicId(this.i.getCurrentTopicId());
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.vh.e, com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        A((UnknowPostInfo) r1);
    }

    @Override // com.yy.hiyo.bbs.bussiness.tag.vh.e
    public /* bridge */ /* synthetic */ void w(BasePostInfo r1) {
        A((UnknowPostInfo) r1);
    }
}
