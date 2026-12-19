package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.util.AttributeSet;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYRecyclerView;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class TagViewPostDetail extends TagViewNewStyle {

    @NotNull
    public static final a q = null;

    @Nullable
    private b n;
    private boolean o;

    @Nullable
    private YYRecyclerView p;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public interface b {
    }

    static {
        q = new a(null);
    }

    public TagViewPostDetail(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
        this.o = true;
    }

    public TagViewPostDetail(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
        this.o = true;
    }

    @Nullable
    public final b getCallBack() {
        return this.n;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewNewStyle
    public int getLayoutId() {
        return R.layout.view_post_detail_tag_style;
    }

    public final boolean getShowTagRecommendSwitch() {
        return this.o;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewNewStyle, com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView, com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewNewStyle
    public void initView() {
        super.initView();
        this.p = (YYRecyclerView) findViewById(R.id.tagsRV);
    }

    public final void setCallBack(@Nullable b r1) {
        this.n = r1;
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.TagViewNewStyle, com.yy.hiyo.bbs.bussiness.post.postitem.view.basic.BaseBasicView
    public void setData(@NotNull BasePostInfo r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        super.setData(r2);
    }

    public final void setShowTagRecommendSwitch(boolean r1) {
        this.o = r1;
    }
}
