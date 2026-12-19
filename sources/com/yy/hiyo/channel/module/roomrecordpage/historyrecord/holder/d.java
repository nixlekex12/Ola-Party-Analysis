package com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder;

import android.view.View;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.opensource.svgaplayer.z;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.adapter.BaseItemBinder;
import com.yy.base.imageloader.g;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.svga.YYSvgaImageView;
import com.yy.hiyo.channel.databinding.a1;
import com.yy.hiyo.channel.x2;
import com.yy.hiyo.dyres.api.DyResLoader;
import com.yy.hiyo.game.base.bean.GameInfo;
import com.yy.hiyo.game.service.i;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import net.ihago.channel.srv.mgr.HistoryChannel;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class d extends BaseItemBinder.ViewHolder<HistoryChannel> {

    @NotNull
    private final a1 b;

    @NotNull
    private final Function1<HistoryChannel, Unit> c;

    public static final class a implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ Long a;
        final /* synthetic */ d b;

        a(Long r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r5) {
            Long r6 = this.a;
            Intrinsics.checkNotNullExpressionValue(r6, "online");
            if (r6.longValue() <= 0) goto L5;
            d.u(this.b).f.A();
            return;
        L5:
            d.u(this.b).f.H(0.4d, false);
        }
    }

    public static final class b implements com.yy.framework.core.ui.svga.a {
        final /* synthetic */ Long a;
        final /* synthetic */ d b;

        b(Long r1, d r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFailed(@Nullable Exception r1) {
        }

        @Override // com.yy.framework.core.ui.svga.a
        public void onFinished(@Nullable z r5) {
            Long r6 = this.a;
            Intrinsics.checkNotNullExpressionValue(r6, "online");
            if (r6.longValue() <= 0) goto L5;
            d.u(this.b).f.A();
            return;
        L5:
            d.u(this.b).f.H(0.4d, false);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(@NotNull a1 r2, @NotNull Function1<? super HistoryChannel, Unit> r3) {
        Intrinsics.checkNotNullParameter(r2, "binding");
        Intrinsics.checkNotNullParameter(r3, "onItemClick");
        super(r2.b());
        this.b = r2;
        this.c = r3;
    }

    public static /* synthetic */ int s(e r0, e r1) {
        return y(r0, r1);
    }

    public static /* synthetic */ void t(d r0, HistoryChannel r1, View r2) {
        w(r0, r1, r2);
    }

    public static final /* synthetic */ a1 u(d r0) {
        return r0.b;
    }

    private static final void w(d r0, HistoryChannel r1, View r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$bean");
        r0.c.invoke(r1);
    }

    private final void x(int r8, String r9) {
        r.z(RoomRecordHolderDrawableHelperKt.u(), new c());
        Iterator<T> r0 = RoomRecordHolderDrawableHelperKt.u().iterator();
    L3:
        String r2 = null;
        if (r0.hasNext() == false) goto L20;
        Object r1 = r0.next();
        e r3 = (e) r1;
        boolean r5 = true;
        if (r3.a().length() <= 0) goto L8;
        boolean r4 = true;
    L9:
        if (r4 == false) goto L13;
        if (Intrinsics.c(r3.a(), r9) == false) goto L13;
    L18:
        if (r5 == false) goto L3;
    L21:
        e r6 = (e) r1;
        if (r6 != null) goto L34;
        r6 = RoomRecordHolderDrawableHelperKt.j();
        if (r8 != 19) goto L26;
    L28:
        GameInfo r10 = ((i) ServiceManagerProxy.getService(i.class)).getGameInfoByGid(r9);
        if (r10 == null) goto L31;
        r2 = r10.getGname();
    L31:
        if (r2 == null) goto L34;
        String r11 = r2;
    L35:
        this.b.j.setText(r11);
        this.b.j.setTextColor(com.yy.base.utils.i.e(r6.e()));
        DyResLoader.a.f(this.b.d, r6.b());
        return;
    L26:
        if (r8 == 400) goto L28;
    L34:
        r11 = p1.b(x0.k(r6.d()));
        Intrinsics.checkNotNullExpressionValue(r11, "capitalize(ResourceUtils…g(pluginStyleRes.testId))");
    L13:
        if (r3.c() > 0) goto L15;
    L17:
        r5 = false;
        goto L18
    L15:
        if (r3.c() != r8) goto L17;
    L8:
        r4 = false;
        goto L9
    L20:
        r1 = null;
        goto L21
    }

    private static final int y(e r3, e r4) {
        boolean r2 = false;
        if (r3.a().length() <= 0) goto L5;
        boolean r0 = true;
    L6:
        if (r0 == false) goto L13;
        if (r4.a().length() <= 0) goto L10;
        boolean r1 = true;
    L11:
        if (r1 == false) goto L13;
    L22:
        return 0;
    L10:
        r1 = false;
    L13:
        if (r3.a().length() != 0) goto L15;
        boolean r5 = true;
    L16:
        if (r5 == false) goto L24;
        if (r4.a().length() != 0) goto L20;
        boolean r6 = true;
    L21:
        if (r6 == false) goto L24;
    L20:
        r6 = false;
    L24:
        if (r3.a().length() <= 0) goto L26;
        r2 = true;
    L26:
        if (r2 == false) goto L29;
        return -1;
    L29:
        return 1;
    L15:
        r5 = false;
        goto L16
    L5:
        r0 = false;
        goto L6
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public void onViewShow() {
        super.onViewShow();
        if (getData().plugin_info.__isDefaultInstance() == true) goto L7;
        Integer r0 = getData().plugin_info.type;
        Intrinsics.checkNotNullExpressionValue(r0, "data.plugin_info.type");
        if (r0.intValue() <= 1) goto L7;
        Long r1 = getData().onlines;
    L8:
        DyResLoader r2 = DyResLoader.a;
        YYSvgaImageView r3 = this.b.f;
        com.yy.hiyo.dyres.inner.d r4 = x2.I;
        Intrinsics.checkNotNullExpressionValue(r4, "music_gray");
        r2.k(r3, r4, new a(r1, this));
        return;
    L7:
        r1 = Long.valueOf(getData().top_onlines.intValue());
        goto L8
    }

    @Override // com.yy.appbase.ui.adapter.BaseItemBinder.ViewHolder
    public /* bridge */ /* synthetic */ void setData(HistoryChannel r1) {
        v(r1);
    }

    public void v(@NotNull final HistoryChannel r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.DATA);
        super.setData(r5);
        g.D(this.b.b, r5.url, 50, 50, R.drawable.icon_default_photo);
        this.b.h.setText(r5.name);
        this.b.g.setText(r5.nick);
        if (r5.plugin_info.__isDefaultInstance() == true) goto L7;
        Integer r0 = r5.plugin_info.type;
        Intrinsics.checkNotNullExpressionValue(r0, "bean.plugin_info.type");
        if (r0.intValue() <= 1) goto L7;
        Long r1 = r5.onlines;
    L8:
        this.b.i.setText(String.valueOf(r1));
        Integer r2 = r5.plugin_info.type;
        Intrinsics.checkNotNullExpressionValue(r2, "bean.plugin_info.type");
        int r3 = r2.intValue();
        String r4 = r5.plugin_info.pid;
        Intrinsics.checkNotNullExpressionValue(r4, "bean.plugin_info.pid");
        x(r3, r4);
        this.b.b().setOnClickListener(new com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder.b(this, r5));
        DyResLoader r6 = DyResLoader.a;
        YYSvgaImageView r7 = this.b.f;
        com.yy.hiyo.dyres.inner.d r8 = x2.I;
        Intrinsics.checkNotNullExpressionValue(r8, "music_gray");
        r6.k(r7, r8, new b(r1, this));
        return;
    L7:
        r1 = Long.valueOf(r5.top_onlines.intValue());
        goto L8
    }
}
