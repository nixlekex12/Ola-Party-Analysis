package com.yy.hiyo.user.profile;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.live.party.R;
import com.yy.base.event.kvo.KvoMethodAnnotation;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.hiyo.user.profile.bean.ModelData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class MyJoinChannelsContainer extends YYConstraintLayout {

    @Nullable
    private RecyclerView d;

    @Nullable
    private RecycleImageView f;

    @Nullable
    private a g;

    @Nullable
    private me.drakeet.multitype.f h;

    @NotNull
    private final List<Object> i;
    private final int j;
    private boolean k;

    @Nullable
    private ModelData l;

    public interface a {
        void a();

        void d2(@NotNull com.yy.hiyo.user.profile.bean.b r1);

        long getUid();
    }

    public MyJoinChannelsContainer(@NotNull Context r5, @NotNull AttributeSet r6) {
        Intrinsics.checkNotNullParameter(r5, "context");
        Intrinsics.checkNotNullParameter(r6, "attributeSet");
        super(r5, r6);
        ArrayList r7 = new ArrayList();
        this.i = r7;
        this.j = 4;
        View.inflate(getContext(), R.layout.layout_my_join_channels_container, this);
        setBackgroundColor(com.yy.base.utils.x0.b(R.color.white));
        this.d = (RecyclerView) findViewById(R.id.rv_channels);
        RecycleImageView r8 = (RecycleImageView) findViewById(R.id.iv_enter);
        this.f = r8;
        if (r8 == null) goto L5;
        com.yy.weight.extensions.k.W(r8, com.yy.base.utils.w0.d(20.0f));
    L5:
        RecycleImageView r9 = this.f;
        if (r9 == null) goto L8;
        r9.setOnClickListener(new g(this));
    L8:
        me.drakeet.multitype.f r10 = new me.drakeet.multitype.f(r7);
        this.h = r10;
        Intrinsics.e(r10);
        r10.w(com.yy.hiyo.user.profile.bean.b.class, com.yy.hiyo.user.profile.channel.d.f.a(new h(this)));
        RecyclerView r11 = this.d;
        if (r11 == null) goto L12;
        r11.setLayoutManager(new GridLayoutManager(getContext(), 2, 1, false));
    L12:
        RecyclerView r12 = this.d;
        if (r12 == null) goto L15;
        r12.addItemDecoration(new i());
    L15:
        RecyclerView r13 = this.d;
        if (r13 == null) goto L20;
        r13.setAdapter(this.h);
        return;
    }

    public MyJoinChannelsContainer(@NotNull Context r4, @NotNull AttributeSet r5, int r6) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "attributeSet");
        super(r4, r5, r6);
        ArrayList r7 = new ArrayList();
        this.i = r7;
        this.j = 4;
        View.inflate(getContext(), R.layout.layout_my_join_channels_container, this);
        setBackgroundColor(com.yy.base.utils.x0.b(R.color.white));
        this.d = (RecyclerView) findViewById(R.id.rv_channels);
        RecycleImageView r8 = (RecycleImageView) findViewById(R.id.iv_enter);
        this.f = r8;
        if (r8 == null) goto L5;
        com.yy.weight.extensions.k.W(r8, com.yy.base.utils.w0.d(20.0f));
    L5:
        RecycleImageView r9 = this.f;
        if (r9 == null) goto L8;
        r9.setOnClickListener(new g(this));
    L8:
        me.drakeet.multitype.f r10 = new me.drakeet.multitype.f(r7);
        this.h = r10;
        Intrinsics.e(r10);
        r10.w(com.yy.hiyo.user.profile.bean.b.class, com.yy.hiyo.user.profile.channel.d.f.a(new h(this)));
        RecyclerView r11 = this.d;
        if (r11 == null) goto L12;
        r11.setLayoutManager(new GridLayoutManager(getContext(), 2, 1, false));
    L12:
        RecyclerView r12 = this.d;
        if (r12 == null) goto L15;
        r12.addItemDecoration(new i());
    L15:
        RecyclerView r13 = this.d;
        if (r13 == null) goto L20;
        r13.setAdapter(this.h);
        return;
    }

    public static /* synthetic */ void r3(MyJoinChannelsContainer r0, View r1) {
        s3(r0, r1);
    }

    private static final void s3(MyJoinChannelsContainer r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        a r2 = r0.g;
        if (r2 == null) goto L6;
        r2.a();
        return;
    }

    public static final /* synthetic */ a t3(MyJoinChannelsContainer r0) {
        return r0.g;
    }

    private final void v3(List<com.yy.hiyo.user.profile.bean.b> r8) {
        this.i.clear();
        if (com.yy.base.utils.r.f(r8) == false) goto L5;
        com.yy.weight.extensions.k.F(this);
    L20:
        me.drakeet.multitype.f r9 = this.h;
        if (r9 == null) goto L24;
        r9.notifyDataSetChanged();
        return;
    L24:
        return;
    L5:
        int r0 = r8.size();
        int r1 = this.j;
        boolean r2 = false;
        if (r0 <= r1) goto L8;
        List<Object> r3 = this.i;
        r8 = r8.subList(0, r1);
    L9:
        r3.addAll(r8);
        com.yy.weight.extensions.k.Z(this);
        if (this.k == true) goto L20;
        a r10 = this.g;
        if (r10 != null) goto L14;
    L16:
        if (r2 == false) goto L18;
        int r11 = 1;
    L19:
        k2.t("profile_channel_show", r11);
        this.k = true;
        goto L20
    L18:
        r11 = 2;
        goto L19
    L14:
        if (r10.getUid() != com.yy.appbase.account.b.n()) goto L16;
        r2 = true;
        goto L16
    L8:
        r3 = this.i;
        goto L9
    }

    public final void destroy() {
        com.yy.base.logger.m.l("", "destroy", new Object[0]);
        ModelData r0 = this.l;
        if (r0 == null) goto L6;
        Intrinsics.e(r0);
        com.yy.base.event.kvo.a.h(r0, this, "onListChange");
        return;
    }

    @Override // com.yy.base.memoryrecycle.views.YYConstraintLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @KvoMethodAnnotation(name = "rawChannels", sourceClass = ModelData.class)
    public final void onListChange(@NotNull com.yy.base.event.kvo.b r2) {
        Intrinsics.checkNotNullParameter(r2, CommonCode.Resolution.HAS_RESOLUTION_FROM_APK);
        Object r3 = r2.n(new ArrayList());
        Intrinsics.checkNotNullExpressionValue(r3, "intent.caseNewValue(muta…istOf<ChannelItemWrap>())");
        v3((List) r3);
    }

    public final void setChannelViewContainerCallback(@Nullable a r1) {
        this.g = r1;
    }

    public final void u3(@NotNull ModelData r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        ModelData r0 = this.l;
        boolean r1 = true;
        if (r0 == null) goto L8;
        if (Intrinsics.c(r3, r0) == true) goto L8;
        ModelData r2 = this.l;
        Intrinsics.e(r2);
        com.yy.base.event.kvo.a.e(r2, this);
    L11:
        this.l = r3;
        if (r1 == false) goto L16;
        if (r3 == null) goto L17;
        Intrinsics.e(r3);
        com.yy.base.event.kvo.a.a(r3, this, "onListChange");
        return;
    L17:
        return;
    L16:
        return;
    L8:
        if (this.l == null) goto L11;
        r1 = false;
        goto L11
    }
}
