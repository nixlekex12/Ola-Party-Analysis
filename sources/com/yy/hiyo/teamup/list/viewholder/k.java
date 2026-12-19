package com.yy.hiyo.teamup.list.viewholder;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.common.vh.BaseVH;
import com.yy.appbase.service.ServiceManagerProxy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@SourceDebugExtension
public final class k extends BaseVH<com.yy.hiyo.channel.module.recommend.base.bean.l> {

    @NotNull
    public static final a d = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        d = new a(null);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.common.b w(k r0) {
        return r0.x();
    }

    private final com.yy.hiyo.channel.common.b x() {
        return (com.yy.hiyo.channel.common.b) ServiceManagerProxy.getService(com.yy.hiyo.channel.common.b.class);
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(Object r1) {
        y((com.yy.hiyo.channel.module.recommend.base.bean.l) r1);
    }

    public void y(@NotNull com.yy.hiyo.channel.module.recommend.base.bean.l r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        throw null;
    }
}
