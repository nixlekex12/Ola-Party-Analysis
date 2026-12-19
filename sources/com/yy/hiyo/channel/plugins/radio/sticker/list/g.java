package com.yy.hiyo.channel.plugins.radio.sticker.list;

import android.content.Context;
import android.text.TextUtils;
import com.yy.base.utils.r;
import com.yy.framework.core.k;
import com.yy.framework.core.m;
import com.yy.hiyo.channel.cbase.AbsChannelWindow;
import com.yy.hiyo.mvp.base.PageMvpContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.omega.api.stickies.ErrCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g extends k implements com.yy.hiyo.channel.plugins.radio.sticker.list.a {

    @NotNull
    public static final a d = null;

    @NotNull
    private final com.yy.hiyo.channel.plugins.radio.sticker.b a;

    @Nullable
    private com.yy.hiyo.channel.plugins.radio.sticker.list.b b;

    @NotNull
    private PageMvpContext c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.hiyo.channel.plugins.radio.sticker.callback.a {
        final /* synthetic */ g a;

        b(g r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.a
        public void a(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r2) {
            Intrinsics.checkNotNullParameter(r2, "sticker");
            com.yy.hiyo.channel.cbase.channelhiido.f.a.J0(String.valueOf(r2.c()));
        }

        @Override // com.yy.hiyo.channel.plugins.radio.sticker.callback.a
        public void onError(int r2) {
            if (r2 != ErrCode.MAX_STICKY_NUM.getValue()) goto L8;
            com.yy.hiyo.channel.plugins.radio.sticker.list.b r3 = g.uO(this.a);
            if (r3 == null) goto L9;
            r3.g0();
            return;
        L9:
            return;
        }
    }

    static {
        d = new a(null);
    }

    public g(@NotNull m r3, @NotNull com.yy.hiyo.channel.plugins.radio.sticker.b r4) {
        Intrinsics.checkNotNullParameter(r3, "environment");
        Intrinsics.checkNotNullParameter(r4, "model");
        super(r3);
        this.a = r4;
        PageMvpContext.b r5 = PageMvpContext.k;
        Context r6 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r6, "mContext");
        this.c = PageMvpContext.b.d(r5, r6, null, 2, null);
    }

    public static /* synthetic */ void tO(g r0, List r1) {
        vO(r0, r1);
    }

    public static final /* synthetic */ com.yy.hiyo.channel.plugins.radio.sticker.list.b uO(g r0) {
        return r0.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void vO(g r1, List r2) {
        Intrinsics.checkNotNullParameter(r1, "this$0");
        com.yy.hiyo.channel.plugins.radio.sticker.list.b r3 = r1.b;
        if (r3 == 0) goto L8;
        if (r2 != null) goto L6;
        r2 = new ArrayList();
    L6:
        r3.V2(r2);
        return;
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.list.a
    public void MG(@NotNull com.yy.hiyo.channel.plugins.radio.sticker.base.a r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        com.yy.base.logger.m.l("Sticker_StickerListPresenter", "onStickerClick, current sticker count = " + r.u(this.a.h().f()) + ", info=" + r4, new Object[0]);
        if (r.u(this.a.h().f()) < 3) goto L8;
        com.yy.hiyo.channel.plugins.radio.sticker.list.b r0 = this.b;
        if (r0 == null) goto L11;
        r0.g0();
    L11:
        com.yy.hiyo.channel.cbase.channelhiido.f.a.G0(r4.c());
        return;
    L8:
        if (TextUtils.isEmpty(r4.d()) == false) goto L10;
        r4.h("25_150");
    L10:
        this.a.d(r4, new b(this));
        goto L11
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.list.a
    public void onPanelHidden() {
        this.c.onDestroy();
    }

    @Override // com.yy.hiyo.channel.plugins.radio.sticker.list.a
    public void po() {
        PageMvpContext.b r0 = PageMvpContext.k;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.c = PageMvpContext.b.d(r0, r1, null, 2, null);
        this.a.i().j(this.c, new f(this));
    }

    public final void wO(@NotNull AbsChannelWindow r4) {
        Intrinsics.checkNotNullParameter(r4, "window");
        if (this.b != null) goto L5;
        Context r1 = this.mContext;
        Intrinsics.checkNotNullExpressionValue(r1, "mContext");
        this.b = new d(r1, this);
    L5:
        com.yy.hiyo.channel.plugins.radio.sticker.list.b r0 = this.b;
        Intrinsics.e(r0);
        r0.a0(r4);
        this.a.g();
    }
}
