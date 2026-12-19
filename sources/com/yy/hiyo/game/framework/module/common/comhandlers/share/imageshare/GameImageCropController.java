package com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.channel.base.bean.ChannelDetailInfo;
import com.yy.hiyo.channel.base.bean.ChannelInfo;
import com.yy.hiyo.channel.base.service.y;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class GameImageCropController extends com.yy.framework.core.k implements j {

    @NotNull
    public static final a c = null;

    @Nullable
    private GameImageCropWindow a;

    @NotNull
    private final kotlin.j b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements com.yy.appbase.service.oos.b {
        final /* synthetic */ GameImageCropController a;

        public static final class a implements y.h {
            final /* synthetic */ GameImageCropController a;

            a(GameImageCropController r1) {
                this.a = r1;
            }

            @Override // com.yy.hiyo.channel.base.service.y.h
            public void a(@Nullable String r2, int r3, @Nullable String r4, @Nullable Exception r5) {
                com.yy.base.logger.m.d("GameImageCropController", "updateRoomAvatar error channelId: " + r2 + ", errorCode: " + r3 + ", tips: " + r4, new Object[0]);
                GameImageCropWindow r6 = GameImageCropController.uO(this.a);
                if (r6 == null) goto L5;
                r6.Jc();
            L5:
                ToastUtils.n(GameImageCropController.tO(this.a), x0.k(R.string.upload_failed));
            }

            @Override // com.yy.hiyo.channel.base.service.y.h
            public void onSuccess(@Nullable String r4) {
                com.yy.base.logger.m.l("GameImageCropController", "updateRoomAvatar onSuccess url: " + r4, new Object[0]);
                GameImageCropWindow r5 = GameImageCropController.uO(this.a);
                if (r5 == null) goto L5;
                r5.Kc();
            L5:
                Context r0 = GameImageCropController.tO(this.a);
                Intrinsics.checkNotNullExpressionValue(r0, "mContext");
                String r1 = x0.k(R.string.upload_success);
                Intrinsics.checkNotNullExpressionValue(r1, "getString(R.string.upload_success)");
                new com.yy.appbase.ui.dialog.g(r0, r1).show();
                this.a.sendMessage(com.yy.framework.core.d.HIDE_UPLOADE_BUTTON);
                this.a.onCancel();
            }
        }

        b(GameImageCropController r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r2, int r3, @Nullable Exception r4) {
            com.yy.base.logger.m.d("GameImageCropController", "uploadFile,onFailure,errorCode=" + r3 + ",exception=" + r4, new Object[0]);
            GameImageCropWindow r5 = GameImageCropController.uO(this.a);
            if (r5 == null) goto L6;
            r5.Jc();
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r5) {
            if (r5 == null) goto L4;
            String r6 = r5.mUrl;
        L5:
            if (r6 != null) goto L7;
            r6 = "";
        L7:
            boolean r1 = false;
            com.yy.base.logger.m.l("GameImageCropController", "uploadFile imgUrl: " + r6, new Object[0]);
            if (r6.length() != 0) goto L10;
            r1 = true;
        L10:
            if (r1 == false) goto L13;
            ToastUtils.n(GameImageCropController.tO(this.a), x0.k(R.string.upload_failed));
            return;
        L13:
            com.yy.hiyo.channel.base.service.j r0 = ((com.yy.hiyo.channel.base.l) ServiceManagerProxy.getService(com.yy.hiyo.channel.base.l.class)).T0();
            if (r0 == null) goto L19;
            y r2 = r0.x();
            if (r2 == null) goto L20;
            r2.D5(r6, new a(this.a));
            return;
        L20:
            return;
        L19:
            return;
        L4:
            r6 = null;
            goto L5
        }
    }

    static {
        c = new a(null);
    }

    public GameImageCropController(@NotNull com.yy.framework.core.m r2) {
        Intrinsics.checkNotNullParameter(r2, "env");
        super(r2);
        this.b = kotlin.k.b(GameImageCropController$service$2.INSTANCE);
    }

    public static final /* synthetic */ Context tO(GameImageCropController r0) {
        return r0.mContext;
    }

    public static final /* synthetic */ GameImageCropWindow uO(GameImageCropController r0) {
        return r0.a;
    }

    private final com.yy.hiyo.channel.base.l vO() {
        return (com.yy.hiyo.channel.base.l) this.b.getValue();
    }

    private final void wO(File r7) {
        String r0 = w1.L(r7.getAbsolutePath());
        if (r0 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == false) goto L11;
        r0 = ".jpg";
    L11:
        ((com.yy.appbase.service.y) ServiceManagerProxy.getService(com.yy.appbase.service.y.class)).bf("cavatar/" + com.yy.appbase.account.b.n() + '_' + (System.currentTimeMillis() / ((long) 1000)) + r0, r7.getAbsolutePath(), new b(this));
        return;
    L5:
        if (r0.length() == 0) goto L8;
        r1 = false;
        goto L9
    }

    @Override // com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.j
    public boolean Sj() {
        com.yy.hiyo.channel.base.service.j r0 = vO().T0();
        if (r0 == null) goto L11;
        y r1 = r0.x();
        if (r1 == null) goto L11;
        ChannelDetailInfo r2 = r1.a1();
        if (r2 == null) goto L11;
        ChannelInfo r3 = r2.baseInfo;
        if (r3 == null) goto L11;
        String r4 = r3.roomAvatar;
    L13:
        return !TextUtils.isEmpty(r4);
    L11:
        r4 = null;
        goto L13
    }

    @Override // com.yy.framework.core.k, com.yy.framework.core.b
    public /* bridge */ /* synthetic */ com.yy.base.bridge.c getDialogLinkManager() {
        return getDialogLinkManager();
    }

    @Override // com.yy.framework.core.k, com.yy.framework.core.b
    @NotNull
    public com.yy.framework.core.ui.dialog.frame.h getDialogLinkManager() {
        com.yy.framework.core.ui.dialog.frame.h r0 = this.mDialogLinkManager;
        Intrinsics.checkNotNullExpressionValue(r0, "mDialogLinkManager");
        return r0;
    }

    @Override // com.yy.framework.core.b
    public void handleMessage(@Nullable Message r4) {
        super.handleMessage(r4);
        if (r4 == null) goto L5;
        Integer r0 = Integer.valueOf(r4.what);
    L6:
        int r1 = com.yy.framework.core.d.SHOW_GAME_IMAGE_CROP_WINDOW;
        if (r0 != null) goto L10;
        return;
    L10:
        if (r0.intValue() != r1) goto L15;
        Object r5 = r4.obj;
        if ((r5 instanceof Bitmap) == false) goto L16;
        Intrinsics.f(r5, "null cannot be cast to non-null type android.graphics.Bitmap");
        Context r2 = getEnvironment().getContext();
        Intrinsics.checkNotNullExpressionValue(r2, "environment.context");
        GameImageCropWindow r3 = new GameImageCropWindow(r2, (Bitmap) r5, this);
        this.a = r3;
        this.mWindowMgr.r(r3, true);
        return;
    L16:
        return;
    L15:
        return;
    L5:
        r0 = null;
        goto L6
    }

    @Override // com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.j
    public void ja(@Nullable File r4) {
        boolean r0 = true;
        if (r4 != null) goto L5;
    L7:
        r0 = false;
    L8:
        if (r0 == false) goto L10;
        wO(r4);
        return;
    L10:
        GameImageCropWindow r5 = this.a;
        if (r5 == null) goto L15;
        r5.Jc();
        return;
    L15:
        return;
    L5:
        if (r4.exists() != true) goto L7;
        goto L7
    }

    @Override // com.yy.hiyo.game.framework.module.common.comhandlers.share.imageshare.j
    public void onCancel() {
        this.mWindowMgr.p(true, this.a);
    }
}
