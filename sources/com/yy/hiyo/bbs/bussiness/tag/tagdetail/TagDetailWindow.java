package com.yy.hiyo.bbs.bussiness.tag.tagdetail;

import androidx.appcompat.app.AppCompatActivity;
import com.yy.architecture.LifecycleWindow;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class TagDetailWindow extends LifecycleWindow {

    @Nullable
    private final String c;

    @NotNull
    private final kotlin.j d;

    public TagDetailWindow(@NotNull final AppCompatActivity r2, @NotNull final TagDetailController r3, @NotNull com.yy.hiyo.mvp.base.h r4, @Nullable String r5) {
        Intrinsics.checkNotNullParameter(r2, "context");
        Intrinsics.checkNotNullParameter(r3, "controller");
        Intrinsics.checkNotNullParameter(r4, "mvpContext");
        super(r4, r3, "TagDetailWindow");
        this.c = r5;
        this.d = kotlin.k.b(new TagDetailWindow$mPage$2(r2, r3, this));
        getBaseLayer().addView(getMPage());
    }

    private final TagDetailPage getMPage() {
        return (TagDetailPage) this.d.getValue();
    }

    @NotNull
    public final TagDetailPage getPage() {
        return getMPage();
    }

    @Nullable
    public final String getTagId() {
        return this.c;
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onAttach() {
        super.onAttach();
        com.yy.hiyo.bbs.base.a r0 = com.yy.hiyo.bbs.base.a.a;
        String r1 = this.c;
        if (r1 != null) goto L5;
        r1 = "";
    L5:
        r0.w(3, r1);
        getMPage().onAttach();
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onDetached() {
        super.onDetached();
        getMPage().onDetached();
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onHidden() {
        super.onHidden();
        getMPage().onPageHide();
    }

    @Override // com.yy.architecture.LifecycleWindow, com.yy.framework.core.ui.r
    public void onShown() {
        super.onShown();
        getMPage().onPageShow();
    }
}
