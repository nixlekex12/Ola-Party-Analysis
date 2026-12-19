package com.yy.hiyo.channel.module.recommend.v2.widget;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.util.AttributeSet;
import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.module.recommend.v2.main.ChannelListPresenter;
import com.yy.hiyo.match_game.base.bean.MatchGameItemBean;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.r;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class PartyMatchView extends YYImageView implements b {
    public PartyMatchView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, null);
    }

    public PartyMatchView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this(r2, r3, 0);
    }

    public PartyMatchView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        setImageResource(R.drawable.icon_party_match);
        setOnClickListener(new g(this));
    }

    public static /* synthetic */ void h(PartyMatchView r0, View r1) {
        i(r0, r1);
    }

    private static final void i(PartyMatchView r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.k();
    }

    public static final /* synthetic */ void j(PartyMatchView r0) {
        r0.k();
    }

    private final void k() {
        List<MatchGameItemBean> r0 = ((com.yy.hiyo.match_game.base.service.a) ServiceManagerProxy.getService(com.yy.hiyo.match_game.base.service.a.class)).V();
        if (r0 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return;
    L11:
        Iterator<T> r3 = r0.iterator();
    L13:
        if (r3.hasNext() == false) goto L15;
        ((MatchGameItemBean) r3.next()).setSelected(false);
        goto L13
    L15:
        Message r1 = Message.obtain();
        r1.what = com.yy.appbase.a.n.a;
        Bundle r4 = new Bundle();
        r4.putParcelableArrayList("match_game_ids", new ArrayList(r0));
        r4.putInt(RemoteMessageConst.FROM, 3);
        r1.setData(r4);
        v.r().v(r1);
        return;
    L5:
        if (r0.isEmpty() == true) goto L8;
        r2 = false;
        goto L9
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.widget.b
    public void a(int r1) {
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.widget.b
    public void c(int r1, int r2) {
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.widget.b
    public void d(@NotNull Context r13) {
        Intrinsics.checkNotNullParameter(r13, "context");
        com.yy.hiyo.highlight.a r14 = com.yy.hiyo.highlight.a.b.a((Activity) r13, true);
        ArrayList r0 = new ArrayList();
        float r7 = CommonExtensionsKt.d(40).floatValue();
        r0.add(new com.yy.hiyo.highlight.parameter.b.a().e(this).i(R.layout.layout_secret_call_move_guide).c(new com.yy.hiyo.highlight.shape.d(r7, 0.0f, 0.0f, r7, 0.0f, 16, null)).b(r.B0(com.yy.hiyo.highlight.parameter.a.h.a.a(com.yy.hiyo.highlight.parameter.a.C1942a.a), com.yy.hiyo.highlight.parameter.a.d.a)).g(new PartyMatchView$showGuide$1(this)).a());
        r14.e(r0).b(true).f(PartyMatchView$showGuide$2.INSTANCE).g(PartyMatchView$showGuide$3.INSTANCE).h();
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.widget.b
    public void e(int r1) {
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.widget.b
    public void setPresenter(@Nullable ChannelListPresenter r1) {
    }
}
