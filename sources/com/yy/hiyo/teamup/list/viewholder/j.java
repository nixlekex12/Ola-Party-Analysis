package com.yy.hiyo.teamup.list.viewholder;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class j extends BaseVH<com.yy.hiyo.teamup.list.bean.b> {

    @NotNull
    public static final a f = null;

    @NotNull
    private final me.drakeet.multitype.f d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        f = new a(null);
    }

    public static final /* synthetic */ me.drakeet.multitype.f w(j r0) {
        return r0.d;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewAttach() {
        super.onViewAttach();
        com.yy.hiyo.teamup.list.o.a.g(getData().a().size());
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        x((com.yy.hiyo.teamup.list.bean.b) r1);
    }

    public void x(@NotNull com.yy.hiyo.teamup.list.bean.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        this.d.y(r2.a());
        this.d.notifyDataSetChanged();
    }
}
