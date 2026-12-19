package com.yy.hiyo.channel.module.recommend.v2.specialtab.event;

import android.content.Context;
import android.view.View;
import com.yy.appbase.common.c;
import com.yy.appbase.recommend.bean.p;
import com.yy.hiyo.channel.module.recommend.v2.base.a;
import com.yy.hiyo.mvp.base.h;
import com.yy.hiyo.newchannellist.ListTab;
import com.yy.hiyo.newchannellist.v5.listui.o;
import kotlin.Unit;
import kotlin.j;
import kotlin.jvm.functions.n;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.k;
import net.ihago.room.api.rrec.ECategory;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class EventTabPage implements a {
    private final int a;

    @Nullable
    private p b;

    @NotNull
    private final j c;

    @NotNull
    private final j d;

    public EventTabPage(@NotNull final Context r2) {
        Intrinsics.checkNotNullParameter(r2, "context");
        this.a = ECategory.EV5Event.getValue();
        this.c = k.b(new EventTabPage$tabView$2(r2, this));
        this.d = k.b(new EventTabPage$contentView$2(this));
    }

    public static final /* synthetic */ int a(EventTabPage r0) {
        return r0.a;
    }

    public static final /* synthetic */ o b(EventTabPage r0) {
        return r0.d();
    }

    private final View c() {
        return (View) this.d.getValue();
    }

    private final o d() {
        return (o) this.c.getValue();
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void Ba(@NotNull p r11, @NotNull h r12) {
        Intrinsics.checkNotNullParameter(r11, "tab");
        Intrinsics.checkNotNullParameter(r12, "mvpContext");
        if (Intrinsics.c(this.b, r11) == true) goto L6;
        o r13 = d();
        ListTab r9 = new ListTab(r11.k(), r11.l(), r11.d(), false, false, 24, null);
        r9.setPullToRefreshEnable(false);
        r13.setData(r9);
        o.a.a(d(), false, null, 3, null);
        this.b = r11;
        return;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void a9(boolean r4, @Nullable final c r5) {
        o.a.a(d(), false, new EventTabPage$refresh$1(r5), 1, null);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void clear() {
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void destroy() {
        a.C1447a.a(this);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    @Nullable
    public com.yy.appbase.recommend.bean.c getFirstChannel() {
        return null;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    @Nullable
    public p getTab() {
        return this.b;
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    @NotNull
    public View getView() {
        return c();
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void hide() {
        d().x3();
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void loadMore() {
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void s0(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "countryCode");
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void scrollTopRefresh(@Nullable final n<? super Boolean, ? super Boolean, ? super Boolean, Unit> r4, boolean r5) {
        o.a.a(d(), false, new AnonymousClass1(r4), 1, null);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void show() {
        d().V7();
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void shown() {
        a.C1447a.c(this);
    }

    @Override // com.yy.hiyo.channel.module.recommend.v2.base.a
    public void wa(boolean r1) {
    }
}
