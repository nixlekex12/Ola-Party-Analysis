package com.yy.hiyo.channel.component.videochat;

import android.graphics.Bitmap;
import com.bumptech.glide.load.DataSource;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.base.imageloader.g;
import com.yy.base.imageloader.k;
import com.yy.base.logger.m;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.hiyo.channel.cbase.context.BaseChannelPresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.IPublicScreenModulePresenter;
import com.yy.hiyo.channel.cbase.publicscreen.callback.j;
import com.yy.hiyo.channel.cbase.publicscreen.msg.VideoMsg;
import com.yy.hiyo.channel.component.bottombar.BottomPresenter;
import com.yy.hiyo.im.base.ImFileType;
import com.yy.hiyo.im.base.i;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class VideoChatPresenter extends BaseChannelPresenter<com.yy.hiyo.channel.cbase.c, com.yy.hiyo.channel.cbase.context.c<com.yy.hiyo.channel.cbase.c>> {

    @NotNull
    public static final a h = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    public static final class b implements g.d {
        final /* synthetic */ VideoChatPresenter a;
        final /* synthetic */ com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a b;

        b(VideoChatPresenter r1, com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r2) {
            this.a = r1;
            this.b = r2;
        }

        public static /* synthetic */ void a(VideoChatPresenter r0, Bitmap r1, com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r2) {
            b(r0, r1, r2);
        }

        private static final void b(VideoChatPresenter r3, Bitmap r4, com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r5) {
            Intrinsics.checkNotNullParameter(r3, "this$0");
            Intrinsics.checkNotNullParameter(r5, "$info");
            m.l("VoiceChatPresenter", "handleLocalVideoSelectedBack", new Object[0]);
            String r0 = VideoChatPresenter.jf(r3);
            VideoChatPresenter.kf(r3, r0, r4);
            r5.c(r0);
            VideoChatPresenter.mf(r3, r5);
        }

        @Override // com.hiyo.hgimage.api.g
        public void onLoadFailed(@NotNull Exception r2) {
            Intrinsics.checkNotNullParameter(r2, "e");
        }

        @Override // com.yy.base.imageloader.g.d
        public void onResourceReady(@Nullable final Bitmap r4) {
            if (r4 == null) goto L5;
            final VideoChatPresenter r0 = this.a;
            final com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1 = this.b;
            u.q(new com.yy.hiyo.channel.component.videochat.a(r0, r4, r1));
            return;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.yy.base.imageloader.g.d
        public /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.a(this, r1, r2, r3);
        }

        @Override // com.hiyo.hgimage.api.g
        public /* bridge */ /* synthetic */ void onResourceReady(Bitmap r1, boolean r2, DataSource r3) {
            k.b(this, r1, r2, r3);
        }
    }

    public static final class c implements i.a {
        final /* synthetic */ VideoMsg a;
        final /* synthetic */ VideoChatPresenter b;

        c(VideoMsg r1, VideoChatPresenter r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.im.base.i.a
        public void a(@NotNull String r2, int r3, @Nullable Exception r4) {
            Intrinsics.checkNotNullParameter(r2, "path");
            m.d("VoiceChatPresenter", "code: " + r3 + ", " + r4, new Object[0]);
            VideoMsg r5 = this.a;
            if (r5 == null) goto L7;
            r5.setMsgState(2);
            return;
        }

        @Override // com.yy.hiyo.im.base.i.a
        public void b(@NotNull String r4, @Nullable String r5) {
            Intrinsics.checkNotNullParameter(r4, "path");
            VideoMsg r6 = this.a;
            if (r6 == null) goto L14;
            VideoChatPresenter r0 = this.b;
            r6.getSections().get(0).setContent(r5);
            r6.setVideoUrl(r5);
            r6.setDataChange(new Object());
            if (r0.getMvpContext() != 0) goto L7;
            return;
        L7:
            if (((com.yy.hiyo.channel.cbase.context.c) r0.getMvpContext()).isDestroy() == false) goto L9;
            return;
        L9:
            if (r6.getMsgState() == 3) goto L17;
            j r7 = ((IPublicScreenModulePresenter) r0.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r7 == null) goto L18;
            r7.U3(r6);
            return;
        L18:
            return;
        L17:
            return;
        }

        @Override // com.yy.hiyo.im.base.i.a
        public void c(@NotNull String r2) {
            Intrinsics.checkNotNullParameter(r2, "path");
        }
    }

    public static final class d implements i.a {

        @Nullable
        private VideoMsg a;
        final /* synthetic */ VideoChatPresenter b;
        final /* synthetic */ com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a c;

        d(VideoChatPresenter r1, com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r2) {
            this.b = r1;
            this.c = r2;
        }

        @Override // com.yy.hiyo.im.base.i.a
        public void a(@NotNull String r2, int r3, @Nullable Exception r4) {
            Intrinsics.checkNotNullParameter(r2, "path");
            m.d("VoiceChatPresenter", "code: " + r3 + ", " + r4, new Object[0]);
            VideoMsg r5 = this.a;
            if (r5 == null) goto L7;
            r5.setMsgState(2);
            return;
        }

        @Override // com.yy.hiyo.im.base.i.a
        public void b(@NotNull String r6, @Nullable String r7) {
            Intrinsics.checkNotNullParameter(r6, "path");
            VideoMsg r8 = this.a;
            if (r8 == null) goto L13;
            VideoChatPresenter r0 = this.b;
            com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1 = this.c;
            JSONObject r2 = com.yy.base.utils.json.a.f(r8.getSections().get(0).getExtention());     // Catch: JSONException -> L7
            r2.putOpt("coverUrl", r7);     // Catch: JSONException -> L7
            r8.getSections().get(0).setExtention(r2.toString());     // Catch: JSONException -> L7
        L9:
            r8.setCoverUrl(r7);
            r8.setDataChange(new Object());
            VideoChatPresenter.lf(r0, r1.b, r8);
            return;
        L7:
            e = move-exception;
            e.printStackTrace();
            goto L9
        }

        @Override // com.yy.hiyo.im.base.i.a
        public void c(@NotNull String r11) {
            Intrinsics.checkNotNullParameter(r11, "path");
            com.yy.hiyo.channel.cbase.publicscreen.callback.g r0 = ((com.yy.hiyo.channel.cbase.publicscreen.c) ServiceManagerProxy.getService(com.yy.hiyo.channel.cbase.publicscreen.c.class)).i8();
            String r1 = this.b.getChannel().e();
            int r2 = this.b.getChannel().t3().d4();
            com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r12 = this.c;
            String r3 = r12.b;
            String r4 = r12.a();
            com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r13 = this.c;
            this.a = r0.c0(r1, r2, r3, r4, "", r13.c, r13.d, r13.e);
            if (this.b.getMvpContext() != 0) goto L5;
            return;
        L5:
            if (((com.yy.hiyo.channel.cbase.context.c) this.b.getMvpContext()).isDestroy() == true) goto L15;
            VideoMsg r14 = this.a;
            if (r14 == null) goto L10;
            r14.setMsgState(0);
        L10:
            j r15 = ((IPublicScreenModulePresenter) this.b.getPresenter(IPublicScreenModulePresenter.class)).pf();
            if (r15 == null) goto L16;
            VideoMsg r5 = this.a;
            Intrinsics.e(r5);
            r15.b8(r5);
            return;
        L16:
            return;
        }
    }

    static {
        h = new a(null);
    }

    public VideoChatPresenter() {
    }

    public static final /* synthetic */ String jf(VideoChatPresenter r0) {
        return r0.nf();
    }

    public static final /* synthetic */ void kf(VideoChatPresenter r0, String r1, Bitmap r2) {
        r0.pf(r1, r2);
    }

    public static final /* synthetic */ void lf(VideoChatPresenter r0, String r1, VideoMsg r2) {
        r0.rf(r1, r2);
    }

    public static final /* synthetic */ void mf(VideoChatPresenter r0, com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1) {
        r0.sf(r1);
    }

    private final String nf() {
        long r0 = System.currentTimeMillis();
        StringBuilder r2 = new StringBuilder();
        r2.append(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext().getCacheDir().getAbsolutePath());
        String r3 = File.separator;
        r2.append(r3);
        r2.append("channel");
        r2.append(r3);
        r2.append("image");
        r2.append(r3);
        r2.append(r0);
        r2.append(".jpg");
        String r1 = r2.toString();
        if (new File(r1).exists() == true) goto L5;
        w1.y(r1);
    L5:
        return r1;
    }

    private final void pf(String r4, Bitmap r5) {
        BufferedOutputStream r1 = new BufferedOutputStream(new FileOutputStream(new File(r4)));     // Catch: IOException -> L5
        r5.compress(Bitmap.CompressFormat.JPEG, 100, r1);     // Catch: IOException -> L5
        r1.flush();     // Catch: IOException -> L5
        r1.close();     // Catch: IOException -> L5
        m.l("VoiceChatPresenter", "saveBitmapFile finish path: " + r4, new Object[0]);     // Catch: IOException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    private final void rf(String r4, VideoMsg r5) {
        i.a.c(ImFileType.Video, r4, new c(r5, this));
    }

    private final void sf(com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r5) {
        i.a.c(ImFileType.Image, r5.a(), new d(this, r5));
    }

    public final void qf(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r4) {
        Intrinsics.checkNotNullParameter(r4, "info");
        if (((BottomPresenter) getPresenter(BottomPresenter.class)).Xf() == false) goto L6;
        return;
    L6:
        if (r.e(r4.a()) == false) goto L8;
        g.H(((com.yy.hiyo.channel.cbase.context.c) getMvpContext()).getContext(), r4.b, new b(this, r4));
        return;
    L8:
        sf(r4);
    }
}
