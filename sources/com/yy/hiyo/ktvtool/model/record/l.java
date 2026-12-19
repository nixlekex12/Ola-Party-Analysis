package com.yy.hiyo.ktvtool.model.record;

import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.live.party.R;
import com.yy.appbase.service.ServiceManagerProxy;
import com.yy.appbase.service.oos.UploadObjectRequest;
import com.yy.appbase.service.y;
import com.yy.appbase.ui.dialog.m0;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.n0;
import com.yy.base.utils.r;
import com.yy.base.utils.w1;
import com.yy.hiyo.bbs.base.bean.postinfo.BasePostInfo;
import com.yy.hiyo.channel.base.service.t0;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVMusicInfo;
import com.yy.hiyo.channel.cbase.module.ktv.bean.KTVRoomSongInfo;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.e0;
import net.ihago.bbs.srv.mgr.ECode;
import net.ihago.bbs.srv.mgr.GetKTVDraftListRes;
import net.ihago.bbs.srv.mgr.GetKTVDraftNumRes;
import net.ihago.bbs.srv.mgr.KTVDraft;
import net.ihago.bbs.srv.mgr.SaveKTVDraftRes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class l {

    @NotNull
    public static final l a = null;

    @Nullable
    private static m0 b;

    @Nullable
    private static com.yy.framework.core.ui.dialog.frame.h c;

    @NotNull
    private static final ArrayList<downloader.c> d = null;
    private static int e;

    public interface a {
        void a(boolean r1);
    }

    public interface b {
        void onError(int r1);

        void onSuccess(@NotNull String r1, @NotNull String r2);
    }

    public static final class c implements downloader.e {
        final /* synthetic */ Context a;
        final /* synthetic */ String b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;
        final /* synthetic */ KTVDraft e;
        final /* synthetic */ com.yy.appbase.common.b<BasePostInfo, Integer> f;

        c(Context r1, String r2, String r3, String r4, KTVDraft r5, com.yy.appbase.common.b<BasePostInfo, Integer> r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // downloader.e
        public /* synthetic */ void a(downloader.c r1, long r2, long r4, byte[] r6) {
            downloader.d.b(this, r1, r2, r4, r6);
        }

        @Override // downloader.e
        public void b(@Nullable downloader.c r1) {
        }

        @Override // downloader.e
        public void c(@Nullable downloader.c r1, long r2, long r4) {
        }

        @Override // downloader.e
        public void d(@Nullable downloader.c r2, int r3, @Nullable String r4) {
            l r5 = l.a;
            e0.a(r5.q()).remove(r2);
            StringBuilder r6 = new StringBuilder();
            r6.append("downERROR: ");
            if (r2 == null) goto L5;
            String r7 = r2.h();
        L6:
            r6.append(r7);
            com.yy.base.logger.m.b("KTVWorksUtils", r6.toString(), new Object[0]);
            if (r5.q().size() != 0) goto L13;
            com.yy.framework.core.ui.dialog.frame.h r8 = r5.m();
            if (r8 == null) goto L11;
            r8.a();
        L11:
            ToastUtils.l(this.a, R.string.short_tips_load_more_failed);
            return;
        L13:
            return;
        L5:
            r7 = null;
            goto L6
        }

        @Override // downloader.e
        public /* synthetic */ void e(downloader.c r1) {
            downloader.d.a(this, r1);
        }

        @Override // downloader.e
        public void f(@Nullable downloader.c r11) {
            StringBuilder r0 = new StringBuilder();
            r0.append("downFinish: ");
            if (r11 == null) goto L5;
            String r1 = r11.h();
        L6:
            r0.append(r1);
            com.yy.base.logger.m.b("KTVWorksUtils", r0.toString(), new Object[0]);
            l r3 = l.a;
            e0.a(r3.q()).remove(r11);
            if (r3.q().size() != 0) goto L13;
            com.yy.framework.core.ui.dialog.frame.h r12 = r3.m();
            if (r12 == null) goto L11;
            r12.a();
        L11:
            Context r4 = this.a;
            String r5 = this.b;
            String r6 = this.c;
            String r7 = this.d;
            Intrinsics.checkNotNullExpressionValue(r7, "lyricUrl");
            r3.e(r4, r5, r6, r7, this.e, this.f);
            return;
        L13:
            return;
        L5:
            r1 = null;
            goto L6
        }
    }

    public static final class d implements com.yy.hiyo.ktvtool.base.callback.d<GetKTVDraftListRes> {
        final /* synthetic */ com.yy.appbase.common.b<List<KTVDraft>, String> a;

        d(com.yy.appbase.common.b<List<KTVDraft>, String> r1) {
            this.a = r1;
        }

        public void a(@NotNull GetKTVDraftListRes r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            com.yy.appbase.common.b<List<KTVDraft>, String> r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess(r2.drafts);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r1, @Nullable String r2) {
            com.yy.appbase.common.b<List<KTVDraft>, String> r3 = this.a;
            if (r3 == null) goto L6;
            r3.a(r2);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(GetKTVDraftListRes r1) {
            a(r1);
        }
    }

    public static final class e implements com.yy.hiyo.ktvtool.base.callback.d<GetKTVDraftNumRes> {
        final /* synthetic */ com.yy.appbase.common.b<Long, String> a;

        e(com.yy.appbase.common.b<Long, String> r1) {
            this.a = r1;
        }

        public void a(@NotNull GetKTVDraftNumRes r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            com.yy.appbase.common.b<Long, String> r0 = this.a;
            if (r0 == null) goto L6;
            r0.onSuccess(r2.num);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r1, @Nullable String r2) {
            com.yy.appbase.common.b<Long, String> r3 = this.a;
            if (r3 == null) goto L6;
            r3.a(r2);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(GetKTVDraftNumRes r1) {
            a(r1);
        }
    }

    public static final class f implements com.yy.hiyo.camera.base.ablum_select.listener.a {
        final /* synthetic */ KTVMusicInfo a;
        final /* synthetic */ com.yy.appbase.common.b<BasePostInfo, Integer> b;

        f(KTVMusicInfo r1, com.yy.appbase.common.b<BasePostInfo, Integer> r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void E7(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r4) {
            Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
            l r0 = l.a;
            r0.v(0);
            ToastUtils.l(com.yy.base.g.b, R.string.tips_post_publish_status_sending);
            ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.camera.base.a.class)).Zq();
            KTVMusicInfo r1 = this.a;
            Intrinsics.checkNotNullExpressionValue(r1, "ktvMusicInfo");
            r0.w(r4, r1, this.b);
        }

        @Override // com.yy.appbase.service.callback.m
        public void L5(@Nullable String r1) {
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void V5() {
            ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.camera.base.a.class)).Zq();
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void W9(@NotNull com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r1) {
            com.yy.hiyo.camera.base.ablum_select.listener.a.C1193a.a(this, r1);
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void d8(int r1) {
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void i9(@NotNull List<com.yy.base.image.compress.a> r2) {
            Intrinsics.checkNotNullParameter(r2, "infos");
        }

        @Override // com.yy.appbase.service.callback.m
        public /* synthetic */ void j8() {
            com.yy.appbase.service.callback.l.b(this);
        }

        @Override // com.yy.appbase.service.callback.m
        public void onBackPress() {
            ((com.yy.hiyo.camera.base.a) ServiceManagerProxy.c().U(com.yy.hiyo.camera.base.a.class)).Zq();
        }

        @Override // com.yy.hiyo.camera.base.ablum_select.listener.a
        public void p4(@NotNull List<String> r2) {
            Intrinsics.checkNotNullParameter(r2, "paths");
        }
    }

    public static final class g implements com.yy.hiyo.ktvtool.base.callback.d<SaveKTVDraftRes> {
        final /* synthetic */ com.yy.appbase.common.b<String, String> a;
        final /* synthetic */ String b;

        g(com.yy.appbase.common.b<String, String> r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        public void a(@NotNull SaveKTVDraftRes r2) {
            Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
            com.yy.appbase.common.b<String, String> r3 = this.a;
            if (r3 == null) goto L6;
            r3.onSuccess(this.b);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public void onError(int r1, @Nullable String r2) {
            com.yy.appbase.common.b<String, String> r3 = this.a;
            if (r3 == null) goto L6;
            r3.a(r2);
            return;
        }

        @Override // com.yy.hiyo.ktvtool.base.callback.d
        public /* bridge */ /* synthetic */ void onSuccess(SaveKTVDraftRes r1) {
            a(r1);
        }
    }

    public static final class h extends com.yy.hiyo.ktvtool.model.record.c.a {
        final /* synthetic */ KTVMusicInfo b;
        final /* synthetic */ com.yy.appbase.common.b<BasePostInfo, Integer> c;
        final /* synthetic */ com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a d;

        public static final class a implements com.yy.appbase.common.b<BasePostInfo, Integer> {
            final /* synthetic */ com.yy.appbase.common.b<BasePostInfo, Integer> a;
            final /* synthetic */ com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a b;
            final /* synthetic */ KTVMusicInfo c;

            a(com.yy.appbase.common.b<BasePostInfo, Integer> r1, com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r2, KTVMusicInfo r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }

            @Override // com.yy.appbase.common.b
            public /* bridge */ /* synthetic */ void a(Integer r1) {
                b(r1.intValue());
            }

            public void b(int r5) {
                com.yy.base.logger.m.l("KTVWorksUtils", "publishKtvPost onError: " + r5, new Object[0]);
                int r0 = ECode.E_CODE_SENSITIVE.getValue();
                int r1 = R.string.publish_failed;
                if (r5 != r0) goto L7;
            L4:
                Context r2 = com.yy.base.g.b;
            L5:
                ToastUtils.l(r2, r1);
            L17:
                com.yy.appbase.common.b<BasePostInfo, Integer> r3 = this.a;
                if (r3 == null) goto L21;
                r3.a(Integer.valueOf(r5));
                return;
            L21:
                return;
            L7:
                if (r5 != ECode.E_CODE_SYNC_TO_CHANNEL_NO_PERMISSION.getValue()) goto L9;
                r2 = com.yy.base.g.b;
                r1 = R.string.tips_no_permission_share_post_to_channel;
                goto L5
            L9:
                l r4 = l.a;
                r4.v(r4.r() + 1);
                if (r4.r() > 3) goto L4;
                com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r6 = this.b;
                if (r6 == null) goto L17;
                KTVMusicInfo r7 = this.c;
                if (r7 == null) goto L17;
                r4.w(r6, r7, this.a);
                goto L17
            }

            public void c(@Nullable BasePostInfo r4) {
                if (r4 == null) goto L7;
                com.yy.base.logger.m.l("KTVWorksUtils", "postinfo: " + r4, new Object[0]);
                ToastUtils.l(com.yy.base.g.b, R.string.btn_ktv_record_complete_publish_bbs_succ);
                com.yy.appbase.common.b<BasePostInfo, Integer> r0 = this.a;
                if (r0 == null) goto L8;
                r0.onSuccess(r4);
                return;
            L8:
                return;
            }

            @Override // com.yy.appbase.common.b
            public /* bridge */ /* synthetic */ void onSuccess(BasePostInfo r1) {
                c(r1);
            }
        }

        h(KTVMusicInfo r1, com.yy.appbase.common.b<BasePostInfo, Integer> r2, com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r3) {
            this.b = r1;
            this.c = r2;
            this.d = r3;
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void a(Integer r1) {
            g(r1.intValue());
        }

        public void g(int r4) {
            com.yy.base.logger.m.l("KTVWorksUtils", "publishFile onError: " + r4, new Object[0]);
            l r5 = l.a;
            r5.v(r5.r() + 1);
            if (r5.r() <= 3) goto L5;
            ToastUtils.l(com.yy.base.g.b, R.string.publish_failed);
            return;
        L5:
            com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r0 = this.d;
            if (r0 == null) goto L12;
            KTVMusicInfo r1 = this.b;
            if (r1 == null) goto L13;
            r5.w(r0, r1, this.c);
            return;
        L13:
            return;
        }

        public void h(@NotNull com.yy.hiyo.ktvtool.model.record.c.b r6) {
            Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.DATA);
            com.yy.base.logger.m.l("KTVWorksUtils", "uploadsuccess===: " + r6.d() + ' ' + r6.e(), new Object[0]);
            com.yy.hiyo.ktvtool.model.record.c r0 = com.yy.hiyo.ktvtool.model.record.c.a;
            KTVMusicInfo r1 = this.b;
            r0.j(r6, r1, new a(this.c, this.d, r1));
        }

        @Override // com.yy.appbase.common.b
        public /* bridge */ /* synthetic */ void onSuccess(com.yy.hiyo.ktvtool.model.record.c.b r1) {
            h(r1);
        }
    }

    public static final class i implements com.yy.appbase.service.oos.b {
        final /* synthetic */ b a;
        final /* synthetic */ String b;

        i(b r1, String r2) {
            this.a = r1;
            this.b = r2;
        }

        @Override // com.yy.appbase.service.oos.b
        public void b(@NotNull UploadObjectRequest r2, int r3, @NotNull Exception r4) {
            Intrinsics.checkNotNullParameter(r2, "request");
            Intrinsics.checkNotNullParameter(r4, "exception");
            com.yy.base.logger.m.d("KTVWorksUtils", "publishFile error: " + r3, new Object[0]);
            b r5 = this.a;
            if (r5 == null) goto L6;
            r5.onError(r3);
            return;
        }

        @Override // com.yy.appbase.service.oos.b
        public /* synthetic */ boolean c() {
            return com.yy.appbase.service.oos.a.a(this);
        }

        @Override // com.yy.appbase.service.oos.b
        public void d(@NotNull UploadObjectRequest r3) {
            Intrinsics.checkNotNullParameter(r3, "request");
            b r0 = this.a;
            if (r0 == null) goto L6;
            String r4 = r3.mUrl;
            Intrinsics.checkNotNullExpressionValue(r4, "request.mUrl");
            r0.onSuccess(r4, this.b);
            return;
        }
    }

    static {
        a = new l();
        d = new ArrayList();
    }

    private l() {
    }

    public static /* synthetic */ void a(String r0) {
        k(r0);
    }

    public static /* synthetic */ void b(String r0, a r1) {
        i(r0, r1);
    }

    public static /* synthetic */ void c(DialogInterface r0) {
        g(r0);
    }

    public static /* synthetic */ void d(String r0, b r1) {
        z(r0, r1);
    }

    private static final void g(DialogInterface r2) {
        com.yy.base.logger.m.l("KTVWorksUtils", "download cancel", new Object[0]);
        a.l();
    }

    private static final void i(String r4, a r5) {
        Intrinsics.checkNotNullParameter(r4, "$srcPath");
        Intrinsics.checkNotNullParameter(r5, "$listener");
        String r6 = w1.N(new File(r4), 1000);     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r6, "getFileMD5String(File(srcPath), 1000L)");     // Catch: Throwable -> L11
        if (TextUtils.isEmpty(r6) == false) goto L7;
        r5.a(false);     // Catch: Throwable -> L11
        return;
    L7:
        String r7 = r6.toLowerCase();     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r7, "this as java.lang.String).toLowerCase()");     // Catch: Throwable -> L11
        if (new File(com.yy.hiyo.ktvtool.model.downloader.a.a.g() + r7 + ".aac").exists() == false) goto L13;
        r5.a(true);     // Catch: Throwable -> L11
        return;
    L13:
        r5.a(false);
        return;
    L11:
        th = move-exception;
        com.yy.base.logger.m.e("KTVWorksUtils", th);
        goto L13
    }

    private static final void k(String r3) {
        Intrinsics.checkNotNullParameter(r3, "$srcPath");
        String r0 = w1.N(new File(r3), 1000);     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r0, "getFileMD5String(File(srcPath), 1000L)");     // Catch: Throwable -> L11
        if (TextUtils.isEmpty(r0) == false) goto L6;
        return;
    L6:
        String r1 = r0.toLowerCase();     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r1, "this as java.lang.String).toLowerCase()");     // Catch: Throwable -> L11
        String r2 = com.yy.hiyo.ktvtool.model.downloader.a.a.g() + r1 + ".aac";     // Catch: Throwable -> L11
        File r4 = new File(r3);     // Catch: Throwable -> L11
        File r5 = new File(r2);     // Catch: Throwable -> L11
        File r6 = r5.getParentFile();     // Catch: Throwable -> L11
        Intrinsics.checkNotNullExpressionValue(r6, "dstFile.parentFile");     // Catch: Throwable -> L11
        if (r6.exists() == true) goto L9;
        r6.mkdirs();     // Catch: Throwable -> L11
    L9:
        w1.s(r4, r5);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        com.yy.base.logger.m.e("KTVWorksUtils", th);
    }

    private final void l() {
        ArrayList<downloader.c> r0 = d;
        if (r0.size() <= 0) goto L16;
        Iterator<T> r1 = r0.iterator();     // Catch: Exception -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        ((downloader.c) r1.next()).a();     // Catch: Exception -> L10
        goto L6
    L8:
        d.clear();     // Catch: Exception -> L10
        return;
    L10:
        e = move-exception;
        e.printStackTrace();
        return;
    }

    private final String n(String r4, String r5) {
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

    private final void s(String r3, KTVDraft r4, com.yy.appbase.common.b<BasePostInfo, Integer> r5) {
        KTVMusicInfo r6 = KTVMusicInfo.newBuilder().N(r4.song_id).P(r4.song_name).J(r4.lyric_url).B();
        com.yy.hiyo.ktvtool.model.record.c r0 = com.yy.hiyo.ktvtool.model.record.c.a;
        Intrinsics.checkNotNullExpressionValue(r6, "ktvMusicInfo");
        r0.f(r3, r6, new f(r6, r5));
        com.yy.hiyo.channel.base.l r7 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);
        if (r7 == null) goto L7;
        com.yy.hiyo.channel.base.service.j r8 = r7.T0();
        if (r8 == null) goto L7;
        String r9 = r8.e();
    L9:
        if (r.e(r9) == true) goto L12;
        t(false);
        return;
    L12:
        return;
    L7:
        r9 = null;
        goto L9
    }

    private final void x(String r5, String r6, String r7, String r8, downloader.e r9) {
        ArrayList<downloader.c> r0 = d;
        r0.clear();
        boolean r2 = true;
        boolean r1 = !new File(r5).exists();
        if (new File(r6).exists() == false) goto L5;
    L7:
        r2 = false;
    L8:
        if (r1 == false) goto L10;
        downloader.c r10 = new downloader.c.a(r7, r5).a();
        Intrinsics.checkNotNullExpressionValue(r10, "Builder(audioUrl,\n      …lRecordAudioPath).build()");
        r10.j(r9);
        r0.add(r10);
        r10.k();
    L10:
        if (r2 == true) goto L12;
        return;
    L12:
        if (TextUtils.isEmpty(r6) == true) goto L16;
        downloader.c r11 = new downloader.c.a(r8, r6).a();
        Intrinsics.checkNotNullExpressionValue(r11, "Builder(lyricUrl,\n      …  localLyricPath).build()");
        r11.j(r9);
        r0.add(r11);
        r11.k();
        return;
    L16:
        return;
    L5:
        if (TextUtils.isEmpty(r8) == true) goto L7;
        goto L7
    }

    private static final void z(String r3, b r4) {
        Intrinsics.checkNotNullParameter(r3, "$path");
        String r0 = a.n("bbs/ktv/", r3);
        ((y) ServiceManagerProxy.c().U(y.class)).bf(r0, r3, new i(r4, r3));
    }

    public final void e(@NotNull Context r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull KTVDraft r8, @Nullable com.yy.appbase.common.b<BasePostInfo, Integer> r9) {
        Intrinsics.checkNotNullParameter(r4, "context");
        Intrinsics.checkNotNullParameter(r5, "localRecordAudioPath");
        Intrinsics.checkNotNullParameter(r6, "localLyricPath");
        Intrinsics.checkNotNullParameter(r7, "lyricUrl");
        Intrinsics.checkNotNullParameter(r8, RemoteMessageConst.DATA);
        boolean r1 = true;
        boolean r0 = !new File(r5).exists();
        if (new File(r6).exists() == false) goto L5;
    L7:
        r1 = false;
    L8:
        if (r0 == true) goto L11;
        if (r1 == true) goto L11;
        s(r5, r8, r9);
        return;
    L11:
        ToastUtils.l(r4, R.string.short_tips_load_more_failed);
        return;
    L5:
        if (TextUtils.isEmpty(r7) == true) goto L7;
        goto L7
    }

    public final void f(@NotNull Context r13, @NotNull KTVDraft r14, @Nullable com.yy.appbase.common.b<BasePostInfo, Integer> r15) {
        Intrinsics.checkNotNullParameter(r13, "context");
        Intrinsics.checkNotNullParameter(r14, RemoteMessageConst.DATA);
        String r0 = r14.lyric_url;
        String r8 = r14.audio_url;
        String r1 = w1.O(r8);
        StringBuilder r2 = new StringBuilder();
        com.yy.hiyo.ktvtool.model.downloader.a r3 = com.yy.hiyo.ktvtool.model.downloader.a.a;
        r2.append(r3.g());
        r2.append(r1);
        String r9 = r2.toString();
        String r4 = r14.song_id;
        Intrinsics.checkNotNullExpressionValue(r4, "data.song_id");
        Intrinsics.checkNotNullExpressionValue(r0, "lyricUrl");
        String r10 = r3.f(r4, r0);
        com.yy.base.logger.m.l("KTVWorksUtils", "localAudioPath: " + r9 + ",  localLyricPath: " + r10, new Object[0]);
        boolean r5 = new File(r9).exists() ^ true;
        if (new File(r10).exists() == false) goto L5;
    L7:
        boolean r6 = false;
    L8:
        if (r5 == true) goto L12;
        if (r6 == true) goto L12;
        s(r9, r14, r15);
        return;
    L12:
        if (b != null) goto L15;
        m0 r7 = new m0("", true, false, null);
        b = r7;
        r7.g(new j());
    L15:
        if (c != null) goto L17;
        c = new com.yy.framework.core.ui.dialog.frame.h(r13);
    L17:
        com.yy.framework.core.ui.dialog.frame.h r11 = c;
        if (r11 == null) goto L20;
        m0 r12 = b;
        Intrinsics.e(r12);
        r11.x(r12);
    L20:
        Intrinsics.checkNotNullExpressionValue(r8, "audioUrl");
        x(r9, r10, r8, r0, new c(r13, r9, r10, r0, r14, r15));
        return;
    L5:
        if (TextUtils.isEmpty(r0) == true) goto L7;
        r6 = true;
        goto L8
    }

    public final void h(@NotNull final String r2, @NotNull final a r3) {
        Intrinsics.checkNotNullParameter(r2, "srcPath");
        Intrinsics.checkNotNullParameter(r3, "listener");
        u.q(new com.yy.hiyo.ktvtool.model.record.h(r2, r3));
    }

    public final void j(@NotNull final String r2) {
        Intrinsics.checkNotNullParameter(r2, "srcPath");
        u.q(new k(r2));
    }

    @Nullable
    public final com.yy.framework.core.ui.dialog.frame.h m() {
        return c;
    }

    public final void o(@Nullable com.yy.appbase.common.b<List<KTVDraft>, String> r4) {
        com.yy.base.logger.m.l("KTVWorksUtils", "getKtvWorksList", new Object[0]);
        com.yy.hiyo.ktvtool.service.c.n().f(new d(r4));
    }

    public final void p(@Nullable com.yy.appbase.common.b<Long, String> r4) {
        com.yy.base.logger.m.l("KTVWorksUtils", "getKtvWorksNum", new Object[0]);
        com.yy.hiyo.ktvtool.service.c.n().g(new e(r4));
    }

    @NotNull
    public final ArrayList<downloader.c> q() {
        return d;
    }

    public final int r() {
        return e;
    }

    public final void t(boolean r11) {
        com.yy.hiyo.channel.base.l r0 = (com.yy.hiyo.channel.base.l) ServiceManagerProxy.c().U(com.yy.hiyo.channel.base.l.class);
        if (r0 == null) goto L5;
        com.yy.hiyo.channel.base.service.j r1 = r0.T0();
    L6:
        if (r1 == null) goto L8;
        String r2 = r1.e();
    L9:
        if (r2 != null) goto L12;
        r2 = "";
    L12:
        if (TextUtils.isEmpty(r2) == true) goto L25;
        int r3 = 1;
        Intrinsics.e(r1);
        if (r1.T2().w5(com.yy.appbase.account.b.n()) == false) goto L16;
        r3 = 2;
    L16:
        long r5 = r1.T2().H(com.yy.appbase.account.b.n());
        com.yy.base.logger.m.l("KTVWorksUtils", "cur status= " + r5, new Object[0]);
        if (com.yy.hiyo.channel.base.e0.f(r5) == false) goto L21;
        if (r11 == true) goto L21;
        t0 r12 = r1.D3();
        Intrinsics.checkNotNullExpressionValue(r12, "channel!!.mediaService");
        t0.a.a(r12, r3, null, 2, null);
        com.yy.base.logger.m.l("KTVWorksUtils", "operLocalMic CLOSE MIC", new Object[0]);
        return;
    L21:
        if (com.yy.hiyo.channel.base.e0.d(r5) == false) goto L27;
        if (r11 == false) goto L28;
        t0 r13 = r1.D3();
        Intrinsics.checkNotNullExpressionValue(r13, "channel!!.mediaService");
        t0.a.b(r13, r3, null, 2, null);
        com.yy.base.logger.m.l("KTVWorksUtils", "operLocalMic OPEN MIC", new Object[0]);
        return;
    L28:
        return;
    L27:
        return;
    L25:
        return;
    L8:
        r2 = null;
        goto L9
    L5:
        r1 = null;
        goto L6
    }

    public final void u(@NotNull String r10, @NotNull String r11, @NotNull String r12, @Nullable String r13, @NotNull KTVRoomSongInfo r14, @Nullable com.yy.appbase.common.b<String, String> r15) {
        Intrinsics.checkNotNullParameter(r10, "digest");
        Intrinsics.checkNotNullParameter(r11, "audioLocalPath");
        Intrinsics.checkNotNullParameter(r12, "audioUrl");
        Intrinsics.checkNotNullParameter(r14, "songInfo");
        com.yy.base.logger.m.l("KTVWorksUtils", "saveKtvWorks audioUrl: " + r12, new Object[0]);
        com.yy.hiyo.ktvtool.service.c.n().w(r10, r12, r13, r14, new g(r15, r11));
    }

    public final void v(int r1) {
        e = r1;
    }

    public final void w(@Nullable com.yy.appbase.ablum_select.mulitablumselect.internal.entity.a r3, @NotNull KTVMusicInfo r4, @Nullable com.yy.appbase.common.b<BasePostInfo, Integer> r5) {
        Intrinsics.checkNotNullParameter(r4, "ktvMusicInfo");
        com.yy.hiyo.ktvtool.model.record.c r0 = com.yy.hiyo.ktvtool.model.record.c.a;
        Intrinsics.e(r3);
        r0.l(r3, new h(r4, r5, r3));
    }

    public final void y(@NotNull final String r4, @Nullable final b r5) {
        Intrinsics.checkNotNullParameter(r4, "path");
        com.yy.base.logger.m.l("KTVWorksUtils", "publishFile path: " + r4, new Object[0]);
        u.q(new com.yy.hiyo.ktvtool.model.record.i(r4, r5));
    }
}
