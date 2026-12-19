package com.yy.hiyo.bbs.bussiness.post.postitem.view.basic;

import android.content.Context;
import android.util.AttributeSet;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseBasicView extends BaseView implements com.yy.hiyo.bbs.base.view.b {
    public BaseBasicView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    public BaseBasicView(@NotNull Context r2, @NotNull AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3);
    }

    public BaseBasicView(@NotNull Context r2, @NotNull AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "attrs");
        super(r2, r3, r4);
    }

    @Override // com.yy.hiyo.bbs.bussiness.post.postitem.view.BaseView, com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public abstract void setData(@NotNull BasePostInfo r1);

    @Override // com.yy.hiyo.bbs.base.view.b
    public void setData(@NotNull com.yy.hiyo.bbs.base.bean.sectioninfo.b r2) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        if ((r2 instanceof com.yy.hiyo.bbs.base.bean.sectioninfo.n) == true) goto L5;
        return;
    L5:
        setData(((com.yy.hiyo.bbs.base.bean.sectioninfo.n) r2).a());
    }
}
