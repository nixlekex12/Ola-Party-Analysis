package com.yy.hiyo.channel.plugins.multivideo.view;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.appbase.extensions.ViewExtensionsKt;
import com.yy.appbase.kvo.UserInfoKS;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class g0 extends com.yy.hiyo.channel.plugins.multivideo.view.a {

    @NotNull
    public static final a h = null;
    public View d;
    private boolean e;
    private int f;
    private boolean g;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.callback.t {
        final /* synthetic */ g0 a;

        b(g0 r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.callback.t
        public void a(@Nullable String r3, long r4) {
            com.yy.base.logger.m.d("RecMicView", "onError " + r3 + ", " + r4, new Object[0]);
        }

        @Override // com.yy.appbase.service.callback.t
        public void b(@NotNull List<? extends UserInfoKS> r6) {
            Intrinsics.checkNotNullParameter(r6, "userInfo");
            com.yy.base.logger.m.l("RecMicView", "onUISuccess", new Object[0]);
            if (g0.j(this.a) == false) goto L5;
            return;
        L5:
            g0 r1 = this.a;
            com.yy.base.logger.m.l("RecMicView", "userInfo nick " + r6.get(0).nick, new Object[0]);
            ((YYTextView) r1.k().findViewById(R.id.tv_name)).setText(r6.get(0).nick);
            com.yy.base.imageloader.g.Q((ImageView) r1.k().findViewById(R.id.ivAvatar), r6.get(0).avatar);
        }
    }

    static {
        h = new a(null);
    }

    public g0() {
        this.f = -1;
    }

    public static /* synthetic */ void i(q r0, long r1, View r3) {
        l(r0, r1, r3);
    }

    public static final /* synthetic */ boolean j(g0 r0) {
        return r0.m();
    }

    private static final void l(q r0, long r1, View r3) {
        if (r0 == null) goto L5;
        r0.a(r1);
        return;
    }

    private final boolean m() {
        return ViewExtensionsKt.g(k());
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.p
    public void a(boolean r2) {
        if (m() == false) goto L6;
        return;
    L6:
        if (r2 == false) goto L8;
        RecycleImageView r3 = (RecycleImageView) k().findViewById(R.id.ivAvatar);
        int r0 = 0;
    L9:
        r3.setVisibility(r0);
        return;
    L8:
        r3 = (RecycleImageView) k().findViewById(R.id.ivAvatar);
        r0 = 8;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.p
    public void b(boolean r3) {
        if (m() == false) goto L6;
        return;
    L6:
        if (this.e == false) goto L9;
        return;
    L9:
        if (r3 == true) goto L11;
        ((RecycleImageView) k().findViewById(R.id.iv_mic)).setVisibility(4);
        return;
    L11:
        if (this.g == true) goto L13;
        ((RecycleImageView) k().findViewById(R.id.iv_mic)).setVisibility(0);
    L13:
        com.yy.base.imageloader.g.P((ImageView) k().findViewById(R.id.iv_mic), R.drawable.icon_speak_mic);
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.a, com.yy.hiyo.channel.plugins.multivideo.view.p
    public void c() {
        if (m() == false) goto L5;
        return;
    L5:
        YYTextView r0 = (YYTextView) k().findViewById(R.id.tv_name);
        int r2 = 8;
        if (this.g == false) goto L8;
        int r1 = 8;
    L9:
        r0.setVisibility(r1);
        RecycleImageView r3 = (RecycleImageView) k().findViewById(R.id.iv_mic);
        if (this.g == true) goto L13;
        r2 = 0;
    L13:
        r3.setVisibility(r2);
        k().setClickable(!this.g);
        d(this.f);
        return;
    L8:
        r1 = 0;
        goto L9
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.p
    public void d(int r6) {
        if (m() == false) goto L6;
        return;
    L6:
        if (r6 != (-1)) goto L8;
        return;
    L8:
        this.f = r6;
        long r0 = r6;
        if (com.yy.hiyo.channel.base.e0.e(r0) == false) goto L16;
        this.e = true;
        if (this.g == true) goto L13;
        ((RecycleImageView) k().findViewById(R.id.iv_mic)).setVisibility(0);
    L13:
        com.yy.base.imageloader.g.P((ImageView) k().findViewById(R.id.iv_mic), R.drawable.icon_mute_mic);
        return;
    L16:
        if (com.yy.hiyo.channel.base.e0.d(r0) == false) goto L22;
        this.e = true;
        if (this.g == true) goto L20;
        ((RecycleImageView) k().findViewById(R.id.iv_mic)).setVisibility(0);
    L20:
        com.yy.base.imageloader.g.P((ImageView) k().findViewById(R.id.iv_mic), R.drawable.icon_close_mic);
        return;
    L22:
        this.e = false;
        ((RecycleImageView) k().findViewById(R.id.iv_mic)).setVisibility(4);
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.a, com.yy.hiyo.channel.plugins.multivideo.view.p
    public void e(boolean r5) {
        this.g = r5;
        k().setClickable(!r5);
        YYTextView r0 = (YYTextView) k().findViewById(R.id.tv_name);
        int r1 = 8;
        if (r5 == false) goto L5;
        int r3 = 8;
    L6:
        r0.setVisibility(r3);
        RecycleImageView r2 = (RecycleImageView) k().findViewById(R.id.iv_mic);
        if (r5 == true) goto L10;
        r1 = 0;
    L10:
        r2.setVisibility(r1);
        return;
    L5:
        r3 = 0;
        goto L6
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.a, com.yy.hiyo.channel.plugins.multivideo.view.p
    public void f() {
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.p
    @NotNull
    public View getView() {
        return k();
    }

    @Override // com.yy.hiyo.channel.plugins.multivideo.view.a
    public void h(final long r3, @NotNull Context r5, @Nullable final q r6) {
        Intrinsics.checkNotNullParameter(r5, "ctx");
        super.h(r3, r5, r6);
        View r7 = View.inflate(g(), R.layout.layout_rec_mic_view, null);
        Intrinsics.checkNotNullExpressionValue(r7, "inflate(context, R.layou…ayout_rec_mic_view, null)");
        n(r7);
        ((com.yy.appbase.service.g0) ServiceManagerProxy.getService(com.yy.appbase.service.g0.class)).EB(r3, new b(this));
        k().setOnClickListener(new f0(r6, r3));
    }

    @NotNull
    public final View k() {
        View r0 = this.d;
        if (r0 == null) goto L5;
        return r0;
    L5:
        Intrinsics.x("mView");
        return null;
    }

    public final void n(@NotNull View r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }
}
