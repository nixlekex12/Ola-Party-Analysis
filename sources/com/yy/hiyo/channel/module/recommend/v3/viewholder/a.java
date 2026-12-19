package com.yy.hiyo.channel.module.recommend.v3.viewholder;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.hiyo.channel.module.recommend.databinding.l0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class a extends BaseItemBinder.ViewHolder<com.yy.hiyo.channel.module.recommend.v3.bean.a> {

    @NotNull
    public static final C1493a b = null;

    /* JADX INFO: renamed from: com.yy.hiyo.channel.module.recommend.v3.viewholder.a$a, reason: collision with other inner class name */
    public static final class C1493a {
        private C1493a() {
        }

        public /* synthetic */ C1493a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new C1493a(null);
    }

    @NotNull
    public final l0 s() {
        return null;
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(com.yy.hiyo.channel.module.recommend.v3.bean.a r1) {
        t(r1);
    }

    public void t(@NotNull com.yy.hiyo.channel.module.recommend.v3.bean.a r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
        throw null;
    }
}
