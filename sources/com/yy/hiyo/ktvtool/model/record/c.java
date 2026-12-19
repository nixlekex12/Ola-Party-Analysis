package com.yy.hiyo.ktvtool.model.record;

import android.os.Bundle;
import android.text.TextUtils;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.n0;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.base.utils.x0;
import com.yy.hiyo.bbs.base.bean.o0;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.KtvSectionInfo;
import com.yy.hiyo.bbs.base.bean.sectioninfo.VideoSectionInfo;
import com.yy.hiyo.bbs.base.callback.p;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.bbs.srv.entity.EProduceMode;
import net.ihago.bbs.srv.entity.SourceType;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class c {

    @NotNull
    public static final c a = null;

    @NotNull
    private static com.yy.appbase.service.oos.b b;

    @Nullable
    private static a c;

    public static abstract class a implements com.yy.appbase.common.b<b, Integer> {

        @Nullable
        private b a;

        public a() {
        }

        private final boolean c() {
            b r0 = this.a;
            if (r0 == null) goto L6;
            String r1 = r0.d();
            if (r1 == null) goto L6;
        L8:
            return !r.e(r1);
        L6:
            r1 = "";
            goto L8
        }

        private final boolean f() {
            b r0 = this.a;
            if (r0 == null) goto L6;
            String r1 = r0.e();
            if (r1 == null) goto L6;
        L8:
            return !r.e(r1);
        L6:
            r1 = "";
            goto L8
        }

        public final void b(@NotNull b r2) {
            Intrinsics.checkNotNullParameter(r2, "initParam");
            this.a = r2;
        }

        @Nullable
        public final b d() {
            return this.a;
        }

        public final boolean e() {
            if (c() == true) goto L5;
        L7:
            return false;
        L5:
            if (f() == false) goto L7;
            return true;
        }
    }

    public static final class b {

        @Nullable
        private com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a a;

        @Nullable
        private String b;

        @Nullable
        private String c;

        @Nullable
        private String d;

        @Nullable
        private String e;

        public b() {
        }

        @Nullable
        public final com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a a() {
            return this.a;
        }

        @Nullable
        public final String b() {
            return this.c;
        }

        @Nullable
        public final String c() {
            return this.b;
        }

        @Nullable
        public final String d() {
            return this.e;
        }

        @Nullable
        public final String e() {
            return this.d;
        }

        public final void f(@Nullable com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1) {
            this.a = r1;
        }

        public final void g(@Nullable String r1) {
            this.c = r1;
        }

        public final void h(@Nullable String r1) {
            this.b = r1;
        }

        public final void i(@Nullable String r1) {
            this.e = r1;
        }

        public final void j(@Nullable String r1) {
            this.d = r1;
        }
    }

    /* JADX INFO: renamed from: com.yy.hiyo.ktvtool.model.record.c$c, reason: collision with other inner class name */
    public static final class C2003c implements com.yy.appbase.service.oos.b {
        final /* synthetic */ com.yy.appbase.common.b<String, Integer> a;

        C2003c(com.yy.appbase.common.b<String, Integer> r1) {
            this.a = r1;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@NotNull UploadObjectRequest r2, int r3, @NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r2, "request");
            Intrinsics.checkNotNullParameter(r4, "exception");
            com.yy.base.logger.m.d("KTVPostUtils", "publishFile error: " + r3, new Object[0]);
            com.yy.appbase.common.b<String, Integer> r5 = this.a;
            if (r5 == null) goto L6;
            r5.a(Integer.valueOf(r3));
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@NotNull UploadObjectRequest r2) {
            Intrinsics.checkNotNullParameter(r2, "request");
            com.yy.appbase.common.b<String, Integer> r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess(r2.mUrl);
            return;
        }
    }

    public static final class d implements p {
        final /* synthetic */ com.yy.appbase.common.b<BasePostInfo, Integer> a;

        d(com.yy.appbase.common.b<BasePostInfo, Integer> r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(com.yy.appbase.common.b r0, int r1) {
            e(r0, r1);
        }

        public static /* synthetic */ void d(com.yy.appbase.common.b r0, BasePostInfo r1) {
            f(r0, r1);
        }

        private static final void e(com.yy.appbase.common.b r0, int r1) {
            if (r0 == null) goto L5;
            r0.a(Integer.valueOf(r1));
            return;
        }

        private static final void f(com.yy.appbase.common.b r0, BasePostInfo r1) {
            if (r0 == null) goto L5;
            r0.onSuccess(r1);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.p
        public void a(@Nullable String r3, final int r4) {
            com.yy.base.logger.m.d("KTVPostUtils", "publishKtvPost fail code: " + r4, new Object[0]);
            final com.yy.appbase.common.b<BasePostInfo, Integer> r5 = this.a;
            u.W(new com.yy.hiyo.ktvtool.model.record.e(r5, r4));
        }

        @Override // com.yy.hiyo.bbs.base.callback.p
        public void b(@Nullable final BasePostInfo r4) {
            StringBuilder r0 = new StringBuilder();
            r0.append("publishKtvPost succ postid: ");
            if (r4 == null) goto L5;
            String r1 = r4.getPostId();
        L6:
            r0.append(r1);
            com.yy.base.logger.m.l("KTVPostUtils", r0.toString(), new Object[0]);
            final com.yy.appbase.common.b<BasePostInfo, Integer> r2 = this.a;
            u.W(new com.yy.hiyo.ktvtool.model.record.d(r2, r4));
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class e implements p {
        final /* synthetic */ com.yy.appbase.common.b<BasePostInfo, Integer> a;

        e(com.yy.appbase.common.b<BasePostInfo, Integer> r1) {
            this.a = r1;
        }

        public static /* synthetic */ void c(com.yy.appbase.common.b r0, BasePostInfo r1) {
            f(r0, r1);
        }

        public static /* synthetic */ void d(com.yy.appbase.common.b r0, int r1) {
            e(r0, r1);
        }

        private static final void e(com.yy.appbase.common.b r0, int r1) {
            if (r0 == null) goto L5;
            r0.a(Integer.valueOf(r1));
            return;
        }

        private static final void f(com.yy.appbase.common.b r0, BasePostInfo r1) {
            if (r0 == null) goto L5;
            r0.onSuccess(r1);
            return;
        }

        @Override // com.yy.hiyo.bbs.base.callback.p
        public void a(@Nullable String r3, final int r4) {
            com.yy.base.logger.m.d("KTVPostUtils", "publishKtvPost fail code: " + r4, new Object[0]);
            final com.yy.appbase.common.b<BasePostInfo, Integer> r5 = this.a;
            u.W(new g(r5, r4));
        }

        @Override // com.yy.hiyo.bbs.base.callback.p
        public void b(@Nullable final BasePostInfo r4) {
            StringBuilder r0 = new StringBuilder();
            r0.append("publishKtvPost videoinfo succ postid: ");
            if (r4 == null) goto L5;
            String r1 = r4.getPostId();
        L6:
            r0.append(r1);
            com.yy.base.logger.m.l("KTVPostUtils", r0.toString(), new Object[0]);
            final com.yy.appbase.common.b<BasePostInfo, Integer> r2 = this.a;
            u.W(new com.yy.hiyo.ktvtool.model.record.f(r2, r4));
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class f implements com.yy.appbase.service.oos.b {
        f() {
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@Nullable UploadObjectRequest r1, int r2, @Nullable Exception r3) {
            c r4 = c.a;
            a r5 = r4.e();
            if (r5 == null) goto L5;
            r5.a(Integer.valueOf(r2));
        L5:
            r4.k(null);
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@Nullable UploadObjectRequest r7) {
            if (r7 == null) goto L5;
            String r1 = r7.getObjectKey();
        L6:
            c r2 = c.a;
            a r3 = r2.e();
            if (r3 == null) goto L11;
            b r4 = r3.d();
            if (r4 == null) goto L11;
            String r5 = r4.b();
        L12:
            boolean r6 = false;
            if (Intrinsics.c(r1, r5) == false) goto L25;
            a r8 = r2.e();
            if (r8 == null) goto L17;
            b r9 = r8.d();
        L18:
            if (r9 == null) goto L24;
            if (r7 == null) goto L22;
            String r10 = r7.mUrl;
        L23:
            r9.i(r10);
            goto L24
        L22:
            r10 = null;
        L24:
            com.yy.base.logger.m.l("KTVPostUtils", "videocover success", new Object[0]);
            goto L25
        L17:
            r9 = null;
        L25:
            if (r7 == null) goto L27;
            String r11 = r7.getObjectKey();
        L28:
            a r12 = r2.e();
            if (r12 == null) goto L33;
            b r13 = r12.d();
            if (r13 == null) goto L33;
            String r14 = r13.c();
        L35:
            if (Intrinsics.c(r11, r14) == false) goto L47;
            a r15 = r2.e();
            if (r15 == null) goto L39;
            b r16 = r15.d();
        L40:
            if (r16 == null) goto L46;
            if (r7 == null) goto L44;
            String r17 = r7.mUrl;
        L45:
            r16.j(r17);
            goto L46
        L44:
            r17 = null;
        L46:
            com.yy.base.logger.m.l("KTVPostUtils", "videoFile success", new Object[0]);
            goto L47
        L39:
            r16 = null;
        L47:
            a r18 = r2.e();
            if (r18 != null) goto L50;
        L52:
            if (r6 == false) goto L62;
            a r19 = r2.e();
            if (r19 == null) goto L60;
            a r20 = r2.e();
            if (r20 == null) goto L58;
            b r21 = r20.d();
        L59:
            r19.onSuccess(r21);
            goto L60
        L58:
            r21 = null;
        L60:
            r2.k(null);
            return;
        L62:
            return;
        L50:
            if (r18.e() != true) goto L52;
            r6 = true;
        L33:
            r14 = null;
            goto L35
        L27:
            r11 = null;
        L11:
            r5 = null;
            goto L12
        L5:
            r1 = null;
            goto L6
        }
    }

    static {
        a = new c();
        b = new f();
    }

    private c() {
    }

    public static /* synthetic */ void a(com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r0, a r1) {
        m(r0, r1);
    }

    public static /* synthetic */ void b(String r0, com.yy.appbase.common.b r1) {
        h(r0, r1);
    }

    private final String c(String r4, String r5) {
        String r0 = w1.N(new File(r5), 1000);     // Catch: IOException -> L4
    L7:
        if (TextUtils.isEmpty(r0) == false) goto L10;
        r0 = com.yy.appbase.account.b.n() + '_' + n0.g(r5) + '_' + System.currentTimeMillis();
    L10:
        return r4 + r0 + ".aac";
    L4:
        e = move-exception;
        e.printStackTrace();
        r0 = null;
        goto L7
    }

    private final String d(String r8, String r9, String r10) {
        String r0 = w1.N(new File(r9), 1000);
        if (TextUtils.isEmpty(r0) == false) goto L5;
        r0 = com.yy.appbase.account.b.n() + '_' + n0.g(r9) + '_' + System.currentTimeMillis();
    L5:
        int r1 = kotlin.text.h.n0(r9, ".", 0, false, 6, null);
        if (r1 < 0) goto L9;
        r10 = r9.substring(r1);
        Intrinsics.checkNotNullExpressionValue(r10, "this as java.lang.String).substring(startIndex)");
    L9:
        return r8 + r0 + r10;
    }

    private static final void h(String r3, com.yy.appbase.common.b r4) {
        Intrinsics.checkNotNullParameter(r3, "$path");
        String r0 = a.c("bbs/ktv/", r3);
        ((y) ServiceManagerProxy.c().U(y.class)).bf(r0, r3, new C2003c(r4));
    }

    private static final void m(com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r6, a r7) {
        Intrinsics.checkNotNullParameter(r6, "$videoInfo");
        Intrinsics.checkNotNullParameter(r7, "$callback");
        c r1 = a;
        String r2 = r6.b;
        Intrinsics.checkNotNullExpressionValue(r2, "videoInfo.path");
        String r3 = r1.d("bbs/ktv/", r2, ".mp4");
        String r4 = r6.a();
        Intrinsics.e(r4);
        String r5 = r1.d("bbs/ktv/", r4, ".jpg");
        b r8 = new b();
        r8.f(r6);
        r8.h(r3);
        r8.g(r5);
        c = r7;
        if (r7 == null) goto L5;
        r7.b(r8);
    L5:
        ((y) ServiceManagerProxy.c().U(y.class)).bf(r3, r6.b, b);
        y r9 = (y) ServiceManagerProxy.c().U(y.class);
        String r10 = r6.a();
        Intrinsics.e(r10);
        r9.bf(r5, r10, b);
    }

    @Nullable
    public final a e() {
        return c;
    }

    public final void f(@NotNull String r11, @NotNull KTVMusicInfo r12, @NotNull com.yy.hiyo.camera.base.ablum_select.listener.a r13) {
        Intrinsics.checkNotNullParameter(r11, "audioUrl");
        Intrinsics.checkNotNullParameter(r12, "ktvMusicInfo");
        Intrinsics.checkNotNullParameter(r13, "callback");
        com.yy.hiyo.ktvtool.model.downloader.a r0 = com.yy.hiyo.ktvtool.model.downloader.a.a;
        String r1 = r12.getSongId();
        Intrinsics.checkNotNullExpressionValue(r1, "ktvMusicInfo.songId");
        String r2 = r12.getLyricUrl();
        Intrinsics.checkNotNullExpressionValue(r2, "ktvMusicInfo.lyricUrl");
        String r8 = r0.f(r1, r2);
        com.yy.base.logger.m.l("KTVPostUtils", "localyric = " + r8, new Object[0]);
        com.yy.hiyo.camera.base.a r4 = (com.yy.hiyo.camera.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.camera.base.a.class);
        if (r4 == null) goto L6;
        r4.tp(r12.getSongId(), r12.getSongName(), r11, r8, r13);
        return;
    }

    public final void g(@NotNull final String r4, @Nullable final com.yy.appbase.common.b<String, Integer> r5) {
        Intrinsics.checkNotNullParameter(r4, "path");
        com.yy.base.logger.m.l("KTVPostUtils", "publishFile path: " + r4, new Object[0]);
        u.q(new com.yy.hiyo.ktvtool.model.record.a(r4, r5));
    }

    public final void i(@NotNull String r5, @NotNull String r6, @Nullable String r7, @NotNull KTVRoomSongInfo r8, @NotNull String r9, @NotNull ArrayList<String> r10, @Nullable com.yy.appbase.common.b<BasePostInfo, Integer> r11) {
        Intrinsics.checkNotNullParameter(r5, "audioUrl");
        Intrinsics.checkNotNullParameter(r6, "txt");
        Intrinsics.checkNotNullParameter(r8, "currentSongInfo");
        Intrinsics.checkNotNullParameter(r9, "songId");
        Intrinsics.checkNotNullParameter(r10, "cidList");
        com.yy.base.logger.m.l("KTVPostUtils", "publishKtvPost audioUrl: " + r5, new Object[0]);
        if (r.e(r6) == false) goto L5;
        r6 = x0.l(R.string.tips_ktv_post_default_txt, new Object[]{r8.getSongName()});
        Intrinsics.checkNotNullExpressionValue(r6, "getString(R.string.tips_…currentSongInfo.songName)");
    L5:
        KtvSectionInfo r0 = new KtvSectionInfo();
        r0.setMCoverUrl(r8.getCoverImageUrl());
        r0.setMAudioUrl(r5);
        r0.setMSongId(r9);
        r0.setMSongName(r8.getSongName());
        r0.setMOriginSinger(r8.getOriginalSinger());
        r0.setMSingerAvatar(r8.getAvatar());
        r0.setMUid(Long.valueOf(r8.getUid()));
        r0.setMType(1);
        r0.setMStartPos(0L);
        r0.setMLyricUrl(r7);
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.g.class)).jO(o0.t.a().J(r6, null, 0).z(r0).G(1).d(r10).c(), new d(r11));
    }

    public final void j(@NotNull b r9, @NotNull KTVMusicInfo r10, @Nullable com.yy.appbase.common.b<BasePostInfo, Integer> r11) {
        Intrinsics.checkNotNullParameter(r9, "videoInfo");
        Intrinsics.checkNotNullParameter(r10, "ktvMusicInfo");
        com.yy.base.logger.m.l("KTVPostUtils", "publishKtvPost videoInfo:", new Object[0]);
        String r0 = x0.k(R.string.ktv_post_mtv_default);
        VideoSectionInfo r1 = new VideoSectionInfo();
        r1.setMUrl(r9.e());
        r1.setMWidth(576);
        r1.setMHeight(Integer.valueOf(Segment.SHARE_MINIMUM));
        com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r2 = r9.a();
        if (r2 == null) goto L5;
        Integer r3 = Integer.valueOf(r2.e);
    L6:
        r1.setMLength(r3);
        r1.setMSnap(r9.d());
        com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r4 = r9.a();
        if (r4 == null) goto L9;
        String r5 = Integer.valueOf(r4.g).toString();
    L10:
        r1.setMOriginRate(r5);
        com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r6 = r9.a();
        if (r6 == null) goto L13;
        String r7 = r6.h;
    L14:
        r1.setMVideoCodec(r7);
        com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r12 = r9.a();
        if (r12 == null) goto L17;
        Bundle r13 = r12.b();
    L18:
        if (r13 != null) goto L20;
    L22:
        o0.a r14 = o0.t.a();
        Intrinsics.checkNotNullExpressionValue(r0, "shareTxt");
        ((com.yy.hiyo.bbs.base.service.g) ServiceManagerProxy.c().U(com.yy.hiyo.bbs.base.service.g.class)).jO(r14.J(r0, null, 0).K(r1).G(SourceType.MTV.getValue()).D(EProduceMode.EProduceModeSelfie.getValue()).c(), new e(r11));
        return;
    L20:
        if (r13.getLong("VIDEOFROM", 0) != 8) goto L22;
        String r8 = r13.getString("SONGID");
        String r15 = r13.getString("SONGNAME");
        r1.setMMtvSongId(r8);
        r1.setMSongName(r15);
        goto L22
    L17:
        r13 = null;
        goto L18
    L13:
        r7 = null;
        goto L14
    L9:
        r5 = null;
        goto L10
    L5:
        r3 = null;
        goto L6
    }

    public final void k(@Nullable a r1) {
        c = r1;
    }

    public final void l(@NotNull final com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r2, @NotNull final a r3) {
        Intrinsics.checkNotNullParameter(r2, "videoInfo");
        Intrinsics.checkNotNullParameter(r3, "callback");
        u.q(new com.yy.hiyo.ktvtool.model.record.b(r2, r3));
    }
}
