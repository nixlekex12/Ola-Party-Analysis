package com.yy.hiyo.bbs.bussiness.post.postitem.view.section;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.i0;
import com.yy.hiyo.channel.widget.ChannelPartyActivityLayout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.mgr.ChannelAct;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class ChannelPartySectionView extends BaseSectionView {

    @NotNull
    public static final a g = null;

    @Nullable
    private ChannelPartyActivityLayout b;

    @NotNull
    private final ViewGroup.LayoutParams c;

    @Nullable
    private com.yy.hiyo.bbs.base.bean.sectioninfo.c d;

    @Nullable
    private ChannelAct f;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements ChannelPartyActivityLayout.a {
        final /* synthetic */ ChannelPartySectionView a;

        b(ChannelPartySectionView r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.widget.ChannelPartyActivityLayout.a
        public void a() {
            i0 r0 = (i0) ServiceManagerProxy.getService(i0.class);
            com.yy.hiyo.bbs.base.bean.sectioninfo.c r1 = ChannelPartySectionView.s(this.a);
            if (r1 == null) goto L5;
            String r2 = r1.d();
        L6:
            r0.nO(r2);
            return;
        L5:
            r2 = null;
            goto L6
        }
    }

    static {
        g = new a(null);
    }

    public ChannelPartySectionView(@NotNull Context r4) {
        Intrinsics.checkNotNullParameter(r4, "context");
        super(r4);
        ViewGroup.LayoutParams r0 = new ViewGroup.LayoutParams(-1, -2);
        this.c = r0;
        ChannelPartyActivityLayout r1 = new ChannelPartyActivityLayout(r4);
        this.b = r1;
        addView(r1, r0);
        initView();
    }

    public ChannelPartySectionView(@NotNull Context r3, @NotNull AttributeSet r4) {
        Intrinsics.checkNotNullParameter(r3, "context");
        Intrinsics.checkNotNullParameter(r4, "attrs");
        super(r3, r4);
        ViewGroup.LayoutParams r5 = new ViewGroup.LayoutParams(-1, -2);
        this.c = r5;
        ChannelPartyActivityLayout r0 = new ChannelPartyActivityLayout(r3);
        this.b = r0;
        addView(r0, r5);
        initView();
    }

    public ChannelPartySectionView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        ViewGroup.LayoutParams r5 = new ViewGroup.LayoutParams(-1, -2);
        this.c = r5;
        ChannelPartyActivityLayout r6 = new ChannelPartyActivityLayout(r2);
        this.b = r6;
        addView(r6, r5);
        initView();
    }

    private final void initView() {
        setLayoutParams(this.c);
        ChannelPartyActivityLayout r0 = this.b;
        if (r0 == null) goto L7;
        r0.setMListener(new b(this));
        return;
    }

    public static final /* synthetic */ com.yy.hiyo.bbs.base.bean.sectioninfo.c s(ChannelPartySectionView r0) {
        return r0.d;
    }

    @Nullable
    public final ChannelAct getMChannelAct() {
        return this.f;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public final void setChannelActivityInfo(@Nullable ChannelAct r1) {
        this.f = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.section.BaseSectionView, com.yy.hiyo.bbs.base.view.b
    public void setData(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.b r3) {
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        if ((r3 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.c) == false) goto L8;
        com.yy.hiyo.bbs.base.bean.sectioninfo.c r4 = (com.yy.hiyo.bbs.base.bean.sectioninfo.c) r3;
        this.d = r4;
        ChannelPartyActivityLayout r0 = this.b;
        if (r0 == null) goto L9;
        r0.y3(r4, this.f);
        return;
    L9:
        return;
    }

    public final void setMChannelAct(@Nullable ChannelAct r1) {
        this.f = r1;
    }
}
