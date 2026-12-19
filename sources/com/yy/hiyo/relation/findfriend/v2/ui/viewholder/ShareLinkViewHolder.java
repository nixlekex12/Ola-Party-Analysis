package com.yy.hiyo.relation.findfriend.v2.ui.viewholder;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.framework.core.v;
import com.yy.hiyo.relation.findfriend.v2.data.m;
import com.yy.weight.extensions.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class ShareLinkViewHolder extends com.yy.hiyo.relation.findfriend.v2.ui.viewholder.a<m> implements com.yy.hiyo.share.base.f {

    @NotNull
    public static final a b = null;

    /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.ShareLinkViewHolder$1, reason: invalid class name */
    @SourceDebugExtension
    static final class AnonymousClass1 extends Lambda implements Function1<View, Unit> {
        final /* synthetic */ ShareLinkViewHolder this$0;

        AnonymousClass1(ShareLinkViewHolder r1) {
            this.this$0 = r1;
            super(1);
        }

        public static /* synthetic */ void a(int r0) {
            invoke$lambda$0(r0);
        }

        private static final void invoke$lambda$0(int r4) {
            v.r().d(com.yy.framework.core.d.MSG_SHARE_FIND_FRIEND, r4, 7, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View r1) {
            invoke2(r1);
            return Unit.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull View r3) {
            Intrinsics.checkNotNullParameter(r3, "it");
            com.yy.hiyo.share.base.c r4 = (com.yy.hiyo.share.base.c) ServiceManagerProxy.getService(com.yy.hiyo.share.base.c.class);
            if (r4 == null) goto L5;
            r4.t3(this.this$0, new e());
        L5:
            com.yy.hiyo.relation.findfriend.v2.a.a.l();
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: com.yy.hiyo.relation.findfriend.v2.ui.viewholder.ShareLinkViewHolder$a$a, reason: collision with other inner class name */
        public static final class C2296a extends BaseItemBinder<m, ShareLinkViewHolder> {
            C2296a() {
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
            protected ShareLinkViewHolder q(@NotNull LayoutInflater r4, @NotNull ViewGroup r5) {
                Intrinsics.checkNotNullParameter(r4, "inflater");
                Intrinsics.checkNotNullParameter(r5, "parent");
                View r6 = r4.inflate(R.layout.item_find_friend_share_link, r5, false);
                Intrinsics.checkNotNullExpressionValue(r6, "inflater.inflate(R.layou…hare_link, parent, false)");
                return new ShareLinkViewHolder(r6);
            }
        }

        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @NotNull
        public final BaseItemBinder<m, ShareLinkViewHolder> a() {
            return new C2296a();
        }
    }

    static {
        b = new a(null);
    }

    public ShareLinkViewHolder(@NotNull View r8) {
        Intrinsics.checkNotNullParameter(r8, "itemView");
        super(r8);
        k.k(r8, 0, new AnonymousClass1(this), 1, null);
    }

    @Override // com.yy.hiyo.share.base.f
    @NotNull
    public String cE() {
        return "new_play_with_friends";
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        u((m) r1);
    }

    public void u(@NotNull m r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        com.yy.hiyo.relation.findfriend.v2.a.a.m();
    }
}
