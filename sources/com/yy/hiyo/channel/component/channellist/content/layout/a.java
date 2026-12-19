package com.yy.hiyo.channel.component.channellist.content.layout;

import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;
import com.yy.framework.core.v;
import com.yy.hiyo.channel.base.EnterParam;
import com.yy.hiyo.channel.base.EntryInfo;
import com.yy.hiyo.channel.base.FirstEntType;
import com.yy.hiyo.channel.base.bean.AcrossRecommendInfo;
import com.yy.hiyo.channel.component.channellist.ChannelDrawerContext;
import com.yy.hiyo.channel.component.topact.ChannelTLCornerActPresenter;
import com.yy.weight.bubble.BubbleFrameLayout;
import com.yy.weight.bubble.g;
import java.util.List;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.drakeet.multitype.f;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class a extends b {

    @NotNull
    private final j A;

    @NotNull
    private final ChannelDrawerContext t;

    @Nullable
    private com.yy.hiyo.channel.base.service.j u;

    @Nullable
    private g v;

    @NotNull
    private final List<?> w;

    @NotNull
    private final j x;

    @Nullable
    private Function1<? super AcrossRecommendInfo, Unit> y;

    @NotNull
    private final j z;

    private final f getMAcrossRecommendAdapter() {
        return (f) this.x.getValue();
    }

    private final AcrossRecommendContentLayout$mRecommendItemClickListener$2.a getMRecommendItemClickListener() {
        return (AcrossRecommendContentLayout$mRecommendItemClickListener$2.a) this.A.getValue();
    }

    private final com.yy.appbase.animation.c getMScaleRecommendAdapter() {
        return (com.yy.appbase.animation.c) this.z.getValue();
    }

    private static final void setData$lambda$3(a r1) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        r1.z3();
    }

    public static final /* synthetic */ void u3(a r0, String r1) {
        r0.y3(r1);
    }

    public static final /* synthetic */ f v3(a r0) {
        return r0.getMAcrossRecommendAdapter();
    }

    public static final /* synthetic */ List w3(a r0) {
        return r0.w;
    }

    private final void y3(String r8) {
        EnterParam.b r9 = EnterParam.of(r8).Z(61).a0(new EntryInfo(FirstEntType.INSIDE_CHANNEL, "2", null, 4, null));
        Message r0 = Message.obtain();
        r0.what = com.yy.appbase.a.d.f;
        r0.obj = r9.V();
        v.r().v(r0);
    }

    private final void z3() {
        if (this.t.k().isDestroy() == false) goto L5;
        return;
    L5:
        boolean r3 = false;
        boolean r1 = com.yy.appbase.account.a.a().getBoolean("key_slide_channel_list_guide_has_show", false);
        boolean r2 = !TextUtils.isEmpty(((ChannelTLCornerActPresenter) this.t.k().getPresenter(ChannelTLCornerActPresenter.class)).uf());
        m.l("CommonContentLayout", "showBubbleGuide, hasShow=" + r1 + ", fromGuide=" + r2, new Object[0]);
        ((ChannelTLCornerActPresenter) this.t.k().getPresenter(ChannelTLCornerActPresenter.class)).zf(false);
        if (r1 == true) goto L9;
        if (r2 == false) goto L9;
        r3 = true;
    L9:
        if (r3 == true) goto L11;
        return;
    L11:
        if (this.v != null) goto L15;
        View r0 = LayoutInflater.from(this.t.getContext()).inflate(R.layout.layout_slide_channel_list_first_guide, null);
        BubbleFrameLayout r4 = (BubbleFrameLayout) r0.findViewById(R.id.bfl_root);
        r4.setFillColor(-1);
        r4.setCornerRadius(w0.d(6.0f));
        g r5 = new g(r0, r4);
        this.v = r5;
        r5.p(com.scwang.smartrefresh.layout.util.b.b(9.0f));
        throw null;
    L15:
        throw null;
    }

    @Nullable
    public final com.yy.hiyo.channel.base.service.j getChannel() {
        return this.u;
    }

    @Nullable
    public final Function1<AcrossRecommendInfo, Unit> getOnAcrossRecommendItemClick() {
        return this.y;
    }

    @Override // com.yy.hiyo.channel.component.channellist.content.layout.b, com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public final void setChannel(@Nullable com.yy.hiyo.channel.base.service.j r1) {
        this.u = r1;
    }

    public final void setData(@Nullable List<?> r2) {
        this.w.clear();
        if (r2 == null) goto L9;
        if (r2.isEmpty() == true) goto L9;
    L9:
        getCommonContentBinding();
        throw null;
    }

    public final void setOnAcrossRecommendItemClick(@Nullable Function1<? super AcrossRecommendInfo, Unit> r1) {
        this.y = r1;
    }
}
