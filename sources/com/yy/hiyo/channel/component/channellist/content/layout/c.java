package com.yy.hiyo.channel.component.channellist.content.layout;

import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.channel.base.bean.f1;
import java.util.List;
import kotlin.j;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class c extends b {

    @NotNull
    private final List<Object> t;

    @NotNull
    private final j u;

    @NotNull
    private final j v;

    @NotNull
    private final j w;

    @NotNull
    private final j x;

    private final f getMAcrossRecommendAdapter() {
        return (f) this.u.getValue();
    }

    private final RecommendRoomContentLayout$mPartyRoomItemClickListener$2.a getMPartyRoomItemClickListener() {
        return (RecommendRoomContentLayout$mPartyRoomItemClickListener$2.a) this.x.getValue();
    }

    private final RecommendRoomContentLayout$onRecommendScrollListener$2.a getOnRecommendScrollListener() {
        return (RecommendRoomContentLayout$onRecommendScrollListener$2.a) this.w.getValue();
    }

    private final com.yy.appbase.animation.c getScaleRecommendAdapter() {
        return (com.yy.appbase.animation.c) this.v.getValue();
    }

    public static final /* synthetic */ List u3(c r0) {
        return r0.t;
    }

    public static final /* synthetic */ com.yy.appbase.animation.c v3(c r0) {
        return r0.getScaleRecommendAdapter();
    }

    @Override // com.yy.hiyo.channel.component.channellist.content.layout.b, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setData(@Nullable List<f1> r1) {
        getDataList().clear();
        getCommonContentBinding();
        throw null;
    }
}
