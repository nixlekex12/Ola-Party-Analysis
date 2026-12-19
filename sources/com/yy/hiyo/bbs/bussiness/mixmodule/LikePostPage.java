package com.yy.hiyo.bbs.bussiness.mixmodule;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.bbs.base.j;
import com.yy.hiyo.bbs.base.k;
import com.yy.hiyo.bbs.bussiness.common.CommonPostListView;
import com.yy.hiyo.mvp.base.a;
import com.yy.hiyo.mvp.base.f;
import com.yy.hiyo.mvp.base.x;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@SourceDebugExtension
public final class LikePostPage extends YYFrameLayout implements k {

    @NotNull
    private final CommonPostListView a;

    @JvmOverloads
    public LikePostPage(@NotNull Context r8, @Nullable AttributeSet r9) {
        Intrinsics.checkNotNullParameter(r8, "context");
        this(r8, r9, 0, 4, null);
    }

    @JvmOverloads
    public LikePostPage(@NotNull Context r2, @Nullable AttributeSet r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2, r3, r4);
        CommonPostListView r5 = new CommonPostListView(r2);
        this.a = r5;
        addView(r5);
        r5.setPostAttachType(9);
        r5.setAutoActivityPause(true);
        r5.setEnterPostDetailParam(12);
    }

    public /* synthetic */ LikePostPage(Context r1, AttributeSet r2, int r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 2) == 0) goto L6;
        r2 = null;
    L6:
        if ((r4 & 4) == 0) goto L8;
        r3 = 0;
    L8:
        this(r1, r2, r3);
    }

    public static final /* synthetic */ CommonPostListView gc(LikePostPage r0) {
        return r0.a;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.bbs.base.k
    public void onPageHide() {
        this.a.hide();
    }

    @Override // com.yy.hiyo.bbs.base.k
    public void onPageShow() {
        this.a.show();
    }

    public void setPresenter(@NotNull j r5) {
        Intrinsics.checkNotNullParameter(r5, "presenter");
        ((LikePostPresenter) r5).Ye().j(x.c.a(this), new a.C2178a(new LikePostPage$setPresenter$$inlined$observe$1(this)));
        this.a.setCallback(r5);
        this.a.showLoading();
        r5.i();
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setPresenter(com.yy.hiyo.mvp.base.e r1) {
        setPresenter((j) r1);
    }

    @Override // com.yy.hiyo.mvp.base.g
    public /* bridge */ /* synthetic */ void setViewModel(@NonNull com.yy.hiyo.mvp.base.e r1) {
        f.b(this, r1);
    }
}
