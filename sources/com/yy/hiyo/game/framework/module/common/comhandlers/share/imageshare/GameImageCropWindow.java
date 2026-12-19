package com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.ui.dialog.e0;
import com.yy.appbase.ui.dialog.x;
import com.yy.appbase.ui.widget.status.LoadingStatusLayout;
import com.yy.base.image.compress.Luban;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.x0;
import com.yy.framework.core.ui.DefaultWindow;
import com.yy.hiyo.camera.camera.t;
import com.yy.hiyo.channel.base.bean.plugins.ChannelPluginData;
import java.io.File;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class GameImageCropWindow extends DefaultWindow implements com.yy.appbase.room.b {

    @NotNull
    public static final b d = null;

    @NotNull
    private final Bitmap a;

    @NotNull
    private final j b;

    @NotNull
    private final com.yy.hiyo.game.framework.databinding.i c;

    public static final class a implements t {
        final /* synthetic */ Context a;
        final /* synthetic */ GameImageCropWindow b;

        /* JADX INFO: renamed from: com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.GameImageCropWindow$a$a, reason: collision with other inner class name */
        public static final class C1841a implements com.yy.base.image.compress.h {
            final /* synthetic */ GameImageCropWindow a;
            final /* synthetic */ File b;

            C1841a(GameImageCropWindow r1, File r2) {
                this.a = r1;
                this.b = r2;
            }

            @Override // com.yy.base.image.compress.h
            public void a(@Nullable File r2) {
                GameImageCropWindow.Ec(this.a).ja(r2);
            }

            @Override // com.yy.base.image.compress.h
            public void b(@Nullable CopyOnWriteArrayList<com.yy.base.image.compress.a> r1) {
            }

            @Override // com.yy.base.image.compress.h
            public void onError(@Nullable Throwable r3) {
                com.yy.base.logger.m.l("GameImageCropWindow", "onCompressError, file=" + this.b, new Object[0]);
                this.a.Jc();
            }

            @Override // com.yy.base.image.compress.h
            public void onStart() {
            }
        }

        a(Context r1, GameImageCropWindow r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.camera.camera.t
        public void a(@Nullable File r3) {
            com.yy.base.logger.m.l("GameImageCropWindow", "onMediaSaveError, file=" + r3, new Object[0]);
            this.b.Jc();
        }

        @Override // com.yy.hiyo.camera.camera.t
        public void b(@Nullable File r4) {
            com.yy.base.logger.m.l("GameImageCropWindow", "onMediaSaveSuccess, file=" + r4, new Object[0]);
            if (r4 == null) goto L5;
            Luban.q(this.a).o(r4).r(new C1841a(this.b, r4)).m();
            return;
        L5:
            this.b.Jc();
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class c implements x {
        final /* synthetic */ GameImageCropWindow a;
        final /* synthetic */ Ref$ObjectRef<String> b;

        c(GameImageCropWindow r1, Ref$ObjectRef<String> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void a() {
            GameImageCropWindow.Cc(this.a);
            this.b.element = "1";
        }

        @Override // com.yy.appbase.ui.dialog.x
        public void cancel() {
            this.b.element = "2";
        }
    }

    static {
        d = new b(null);
    }

    public GameImageCropWindow(@NotNull Context r6, @NotNull Bitmap r7, @NotNull j r8) {
        Intrinsics.checkNotNullParameter(r6, "context");
        Intrinsics.checkNotNullParameter(r7, "bitmap");
        Intrinsics.checkNotNullParameter(r8, "callback");
        super(r6, r8, "GameImageCropWindow");
        this.a = r7;
        this.b = r8;
        ViewGroup r9 = getBaseLayer();
        Context r10 = getContext();
        Intrinsics.checkNotNullExpressionValue(r10, "context");
        boolean r1 = true;
        LayoutInflater r3 = LayoutInflater.from(r10);     // Catch: Exception -> L9
        Intrinsics.checkNotNullExpressionValue(r3, "from(context)");     // Catch: Exception -> L9
        if (r9 == null) goto L6;
        boolean r4 = true;
    L7:
        com.yy.hiyo.game.framework.databinding.i r11 = com.yy.hiyo.game.framework.databinding.i.c(r3, r9, r4);     // Catch: Exception -> L9
    L15:
        Intrinsics.checkNotNullExpressionValue(r11, "bindingInflate(baseLayer…mageCropBinding::inflate)");
        this.c = r11;
        r11.c.setImageBitmap(this.a);
        r11.c.setCropRatio(1.0f);
        r11.c.setOnBitmapSaveCompleteListener(new a(r6, this));
        r11.f.setOnClickListener(new com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.a(this));
        r11.d.setOnClickListener(new com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.b(this));
        return;
    L6:
        r4 = false;
    L9:
        e = move-exception;
        com.yy.framework.extension.c.b.a(r10, e);
        LayoutInflater r12 = LayoutInflater.from(r10);
        Intrinsics.checkNotNullExpressionValue(r12, "from(context)");
        if (r9 != null) goto L14;
        r1 = false;
    L14:
        r11 = com.yy.hiyo.game.framework.databinding.i.c(r12, r9, r1);
        goto L15
    }

    private static final void Ac(GameImageCropWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.Mc();
    }

    private static final void Bc(GameImageCropWindow r0, View r1) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        r0.b.onCancel();
    }

    public static final /* synthetic */ void Cc(GameImageCropWindow r0) {
        r0.Ic();
    }

    public static final /* synthetic */ j Ec(GameImageCropWindow r0) {
        return r0.b;
    }

    private final void Fc(String r6) {
        com.yy.hiyo.channel.base.service.j r1 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        String r2 = null;
        if (r1 == null) goto L9;
        com.yy.hiyo.channel.base.service.plugin.a r3 = r1.R2();
        if (r3 == null) goto L9;
        ChannelPluginData r4 = r3.yf();
        if (r4 == null) goto L9;
        String r5 = r4.getPluginId();
    L10:
        if (r5 != null) goto L12;
        r5 = "";
    L12:
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 == null) goto L15;
        r2 = r0.e();
    L15:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "photo_cover_popup_click").p("game_id", r5).p("room_id", r2).p("click_result", r6));
        return;
    L9:
        r5 = null;
        goto L10
    }

    private final void Ic() {
        int r0 = getContext().getResources().getDisplayMetrics().widthPixels;
        this.c.c.x(r0, (int) (r0 / 1.0f));
        LoadingStatusLayout r1 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r1, "binding.lvLoading");
        com.yy.weight.extensions.k.Y(r1);
    }

    private final void Mc() {
        if (this.b.Sj() == false) goto L18;
        final Ref$ObjectRef r1 = new Ref$ObjectRef();
        r1.element = "3";
        e0 r2 = new e0();
        String r3 = x0.k(R.string.content_dialog_upload_game_image_confirm);
        Intrinsics.checkNotNullExpressionValue(r3, "getString(R.string.conte…pload_game_image_confirm)");
        r2.q(r3);
        String r4 = x0.k(R.string.dialog_ok);
        Intrinsics.checkNotNullExpressionValue(r4, "getString(R.string.dialog_ok)");
        r2.s(r4);
        String r5 = x0.k(R.string.btn_cancel);
        Intrinsics.checkNotNullExpressionValue(r5, "getString(R.string.btn_cancel)");
        r2.o(r5);
        r2.n(new c(this, r1));
        this.b.getDialogLinkManager().x(r2);
        r2.t(new com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.c(this, r1));
        com.yy.hiyo.channel.base.service.j r6 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        String r7 = null;
        if (r6 == null) goto L11;
        com.yy.hiyo.channel.base.service.plugin.a r8 = r6.R2();
        if (r8 == null) goto L11;
        ChannelPluginData r9 = r8.yf();
        if (r9 == null) goto L11;
        String r10 = r9.getPluginId();
    L12:
        if (r10 != null) goto L14;
        r10 = "";
    L14:
        com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
        if (r0 == null) goto L17;
        r7 = r0.e();
    L17:
        com.yy.yylite.commonbase.hiido.i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", "photo_cover_popup_expose").p("game_id", r10).p("room_id", r7));
        return;
    L11:
        r10 = null;
        goto L12
    L18:
        Ic();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final void Nc(GameImageCropWindow r0, Ref$ObjectRef r1, DialogInterface r2) {
        Intrinsics.checkNotNullParameter(r0, "this$0");
        Intrinsics.checkNotNullParameter(r1, "$closeSource");
        r0.Fc((String) r1.element);
    }

    public static /* synthetic */ void uc(GameImageCropWindow r0, View r1) {
        Ac(r0, r1);
    }

    public static /* synthetic */ void wc(GameImageCropWindow r0, View r1) {
        Bc(r0, r1);
    }

    public static /* synthetic */ void xc(GameImageCropWindow r0, Ref$ObjectRef r1, DialogInterface r2) {
        Nc(r0, r1, r2);
    }

    public final void Jc() {
        LoadingStatusLayout r0 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.lvLoading");
        com.yy.weight.extensions.k.E(r0);
        ToastUtils.l(getContext(), R.string.upload_failed);
    }

    public final void Kc() {
        LoadingStatusLayout r0 = this.c.b;
        Intrinsics.checkNotNullExpressionValue(r0, "binding.lvLoading");
        com.yy.weight.extensions.k.E(r0);
    }

    @NotNull
    public final Bitmap getBitmap() {
        return this.a;
    }

    @Override // com.yy.framework.core.ui.r, com.yy.framework.core.ui.AbstractWindow
    public boolean isTranslucentBar() {
        return true;
    }

    @Override // com.yy.appbase.room.b
    public /* synthetic */ boolean s7() {
        return com.yy.appbase.room.a.a(this);
    }
}
