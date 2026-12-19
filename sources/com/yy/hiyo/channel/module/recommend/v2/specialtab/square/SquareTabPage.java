package com.yy.hiyo.channel.module.recommend.v2.specialtab.square;

import android.content.Context;
import android.view.View;
import com.yy.appbase.common.c;
import com.yy.appbase.recommend.bean.p;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;
import com.yy.hiyo.bbs.base.bean.a1;
import com.yy.hiyo.bbs.base.m;
import com.yy.hiyo.channel.module.recommend.v2.base.a;
import com.yy.hiyo.mvp.base.h;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class SquareTabPage extends YYFrameLayout implements a {

    @Nullable
    private p a;

    @NotNull
    private final j b;

    public SquareTabPage(@NotNull Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        super(r2);
        this.b = k.a(LazyThreadSafetyMode.NONE, new SquareTabPage$contentPage$2(this));
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void Ba(@NotNull p r2, @NotNull h r3) {
        Intrinsics.checkNotNullParameter(r2, "tab");
        Intrinsics.checkNotNullParameter(r3, "mvpContext");
        this.a = r2;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void a9(boolean r1, @Nullable c r2) {
        a.C1447a.b(this, r1, r2);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void clear() {
        this.a = null;
        m r0 = getContentPage();
        if (r0 == null) goto L6;
        r0.hide();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void destroy() {
        a.C1447a.a(this);
    }

    @Nullable
    public final m getContentPage() {
        return (m) this.b.getValue();
    }

    @Nullable
    public final p getCurrTab() {
        return this.a;
    }

    @Nullable
    public final a1 getCurrTopic() {
        m r0 = getContentPage();
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.getCurrTopic();
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    @Nullable
    public com.yy.appbase.recommend.bean.c getFirstChannel() {
        return null;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    @Nullable
    public p getTab() {
        return this.a;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    @NotNull
    public View getView() {
        return this;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void hide() {
        m r0 = getContentPage();
        if (r0 == null) goto L6;
        r0.hide();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void loadMore() {
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void s0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "countryCode");
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void scrollTopRefresh(@Nullable n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r4, boolean r5) {
        m r6 = getContentPage();
        if (r6 == null) goto L6;
        m.a.c(r6, r4, false, 2, null);
        return;
    }

    public final void setCurrTab(@Nullable p r1) {
        this.a = r1;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void show() {
        m r0 = getContentPage();
        if (r0 == null) goto L6;
        r0.show();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void shown() {
        m r0 = getContentPage();
        if (r0 == null) goto L6;
        r0.shown();
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void wa(boolean r1) {
    }
}
