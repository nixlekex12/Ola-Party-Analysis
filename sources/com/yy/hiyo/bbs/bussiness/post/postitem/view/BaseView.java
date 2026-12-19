package com.yy.hiyo.bbs.bussiness.post.postitem.view;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.e;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseView extends YYLinearLayout {

    @Nullable
    private a a;

    public BaseView(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
    }

    public BaseView(@NotNull Context r2, @Nullable AttributeSet r3) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3);
    }

    public BaseView(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
    }

    public final int getAttachPage() {
        a r0 = this.a;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.Md();
    }

    @Nullable
    protected final a getMViewEventListener() {
        return this.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYLinearLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public boolean r() {
        if (getAttachPage() == 1) goto L7;
        return false;
    L7:
        return true;
    }

    protected final void setMViewEventListener(@Nullable a r1) {
        this.a = r1;
    }

    public final void setViewEventListener(@Nullable a r1) {
        this.a = r1;
    }
}
