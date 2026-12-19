package com.yy.hiyo.mixmodule.feedback;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import com.hiyo.grace.Grace;
import com.hiyo.grace.r1;
import com.hiyo.kmm.feedback.ExceptionType;
import com.hiyo.kmm.feedback.FeedbackException;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.http.HttpUtil;
import com.yy.appbase.unifyconfig.config.BackupHostConfig;
import com.yy.base.taskexecutor.u;
import com.yy.base.utils.SystemUtils;
import com.yy.base.utils.ToastUtils;
import com.yy.base.utils.d1;
import com.yy.base.utils.w1;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.FeedbackUploader;
import com.yy.hiyo.mixmodule.feedback.request.uploadUtil.UploadRequestInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.j0;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class FeedbackProxyManager {

    @NotNull
    public static final a c = null;

    @Nullable
    private static FeedbackProxyManager d;

    @NotNull
    private final AtomicBoolean a;

    @NotNull
    private final b b;

    private static final class FeedbackSdkImpl implements b {

        @NotNull
        public static final a e = null;
        private int a;

        @NotNull
        private final AtomicBoolean b;
        private final long c;

        @NotNull
        private final kotlin.j d;

        public static final class a {
            private a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker r1) {
                this();
            }
        }

        public static final class b implements com.hiyo.kmm.feedback.g {
            b() {
            }

            public static /* synthetic */ void b(Function0 r0) {
                d(r0);
            }

            public static /* synthetic */ void c(Function0 r0) {
                e(r0);
            }

            private static final void d(Function0 r1) {
                Intrinsics.checkNotNullParameter(r1, "$tmp0");
                r1.invoke();
            }

            private static final void e(Function0 r1) {
                Intrinsics.checkNotNullParameter(r1, "$tmp0");
                r1.invoke();
            }

            @Override // com.hiyo.kmm.feedback.g
            public void a(long r4, @NotNull final Function0<Unit> r6) {
                Intrinsics.checkNotNullParameter(r6, "task");
                if (r4 <= 0) goto L5;
                u.r(new l(r6), r4);
                return;
            L5:
                u.q(new m(r6));
            }
        }

        public static final class c implements com.hiyo.kmm.feedback.i {
            c() {
            }

            @Override // com.hiyo.kmm.feedback.i
            public void debug(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
                Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
            }

            @Override // com.hiyo.kmm.feedback.i
            public void error(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
                Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
                com.yy.base.logger.m.d(r2, r3, new Object[0]);
            }

            @Override // com.hiyo.kmm.feedback.i
            public void info(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
                Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
                com.yy.base.logger.m.l(r2, r3, new Object[0]);
            }

            @Override // com.hiyo.kmm.feedback.i
            public void warn(@NotNull String r2, @NotNull String r3) {
                Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
                Intrinsics.checkNotNullParameter(r3, CrashHianalyticsData.MESSAGE);
                com.yy.base.logger.m.w(r2, r3, new Object[0]);
            }
        }

        public static final class d implements com.hiyo.kmm.feedback.h {
            final /* synthetic */ FeedbackSdkImpl a;

            public static final class a implements com.hiyo.grace.h<String> {
                final /* synthetic */ kotlin.jvm.functions.n<Boolean, Integer, Throwable, Unit> a;
                final /* synthetic */ Ref$IntRef b;

                /* JADX WARN: Multi-variable type inference failed */
                a(kotlin.jvm.functions.n<? super Boolean, ? super Integer, ? super Throwable, Unit> r1, Ref$IntRef r2) {
                    this.a = r1;
                    this.b = r2;
                }

                @Override // com.hiyo.grace.h
                public void onFailure(@Nullable com.hiyo.grace.g<String> r3, @Nullable Throwable r4) {
                    this.b.element += com.yy.base.utils.network.g.s(r4);
                    this.a.invoke(Boolean.FALSE, Integer.valueOf(this.b.element), r4);
                }

                @Override // com.hiyo.grace.h
                public void onResponse(@Nullable com.hiyo.grace.g<String> r3, @Nullable r1<String> r4) {
                    this.a.invoke(Boolean.TRUE, 0, null);
                }
            }

            d(FeedbackSdkImpl r1) {
                this.a = r1;
            }

            @Override // com.hiyo.kmm.feedback.h
            public void a(@NotNull String r4, @NotNull String r5, @NotNull Map<String, String> r6, @NotNull kotlin.jvm.functions.n<? super Boolean, ? super Integer, ? super Throwable, Unit> r7) {
                Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.URL);
                Intrinsics.checkNotNullParameter(r5, "filePath");
                Intrinsics.checkNotNullParameter(r6, "partList");
                Intrinsics.checkNotNullParameter(r7, "callback");
                if (r5.length() <= 0) goto L5;
                boolean r0 = true;
            L6:
                if (r0 == false) goto L8;
                File r1 = new File(r5);
            L9:
                Ref$IntRef r8 = new Ref$IntRef();
                r8.element = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
                if (r1 != null) goto L12;
            L14:
                HttpUtil.postFile().newGrace(FeedbackSdkImpl.d(this.a)).url(r4).parts(r6).connectTimeout(FeedbackSdkImpl.e(this.a)).readTimeout(FeedbackSdkImpl.e(this.a)).writeTimeout(FeedbackSdkImpl.e(this.a)).header(j0.e(new Pair("country", SystemUtils.e()))).file(r1, "file").execute(new a(r7, r8));
                return;
            L12:
                if (w1.j0(r1.getAbsolutePath()) == false) goto L14;
                r8.element = 0;
                goto L14
            L8:
                r1 = null;
                goto L9
            L5:
                r0 = false;
                goto L6
            }
        }

        public static final class e implements com.hiyo.kmm.feedback.d {
            final /* synthetic */ FeedbackUploader.i a;

            public /* synthetic */ class a {
                public static final /* synthetic */ int[] a = null;

                static {
                    int[] r0 = new int[ExceptionType.values().length];
                    r0[ExceptionType.Uninitialized.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
                L11:
                    r0[ExceptionType.PostError.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
                L15:
                    r0[ExceptionType.UncaughtException.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
                L6:
                    a = r0;
                }
            }

            e(FeedbackUploader.i r1) {
                this.a = r1;
            }

            public static /* synthetic */ void b(FeedbackUploader.i r0) {
                e(r0);
            }

            public static /* synthetic */ void c(FeedbackException r0, FeedbackUploader.i r1) {
                d(r0, r1);
            }

            private static final void d(FeedbackException r3, FeedbackUploader.i r4) {
                Intrinsics.checkNotNullParameter(r3, "$exception");
                Intrinsics.checkNotNullParameter(r4, "$this_toFeedbackCallback");
                ExceptionType r5 = r3.getExceptionType();
                int r6 = a.a[r5.ordinal()];
                if (r6 != 1) goto L5;
                r4.onError(-1, "Uninitialized");
                return;
            L5:
                if (r6 == 2) goto L9;
                if (r6 != 3) goto L14;
                r4.onError(4, "");
                return;
            L14:
                return;
            L9:
                r4.onError(3, "");
            }

            private static final void e(FeedbackUploader.i r1) {
                Intrinsics.checkNotNullParameter(r1, "$this_toFeedbackCallback");
                r1.success();
            }

            @Override // com.hiyo.kmm.feedback.d
            public void a(@NotNull final FeedbackException r4) {
                Intrinsics.checkNotNullParameter(r4, "exception");
                com.yy.base.logger.m.w("FeedbackSdkImpl", "onError: exception = " + r4, new Object[0]);
                final FeedbackUploader.i r0 = this.a;
                u.W(new n(r4, r0));
            }

            @Override // com.hiyo.kmm.feedback.d
            public void onSuccess() {
                final FeedbackUploader.i r0 = this.a;
                u.W(new o(r0));
            }
        }

        static {
            e = new a(null);
        }

        public FeedbackSdkImpl() {
            if (com.yy.base.g.f == false) goto L5;
            int r0 = 6;
        L6:
            this.a = r0;
            this.b = new AtomicBoolean(false);
            this.c = d1.n("key_feedback_timeout", 0);
            this.d = kotlin.k.a(LazyThreadSafetyMode.SYNCHRONIZED, new FeedbackProxyManager$FeedbackSdkImpl$graceClient$2(this));
            return;
        L5:
            r0 = 3;
            goto L6
        }

        public static final /* synthetic */ Grace d(FeedbackSdkImpl r0) {
            return r0.g();
        }

        public static final /* synthetic */ long e(FeedbackSdkImpl r2) {
            return r2.c;
        }

        private final void f() {
            boolean r1 = false;
            if (this.b.compareAndSet(false, true) == false) goto L13;
            String r0 = "https://imobfeedback-report.olaparty.com/userFeedbackSec";
            String r3 = BackupHostConfig.h("FeedBack");
            if (r3 != null) goto L7;
        L11:
            Context r2 = com.yy.base.g.b;
            Intrinsics.checkNotNullExpressionValue(r2, "sApplicationContext");
            com.hiyo.kmm.feedback.j.b(r2, com.yy.base.utils.filestorage.b.l().i("feedback"), new com.hiyo.kmm.feedback.e.a("HagoParty-android").e((((long) this.a) * 1024) * 1024).f(r0).b(new b()).d(new c()).c(new d(this)).a());
            return;
        L7:
            if (r3.length() <= 0) goto L9;
            r1 = true;
        L9:
            if (r1 == false) goto L11;
            r0 = r3;
            goto L11
        }

        private final Grace g() {
            return (Grace) this.d.getValue();
        }

        private final File h() {
            File[] r0 = new File(com.yy.base.utils.filestorage.b.l().d(false, CrashHianalyticsData.EVENT_ID_CRASH).getAbsolutePath()).listFiles();
            if (r0 != null) goto L5;
            return null;
        L5:
            if (r0.length != 0) goto L7;
            boolean r3 = true;
        L8:
            if (r3 == true) goto L36;
            ArrayList r4 = new ArrayList();
            int r5 = r0.length;
            int r6 = 0;
        L11:
            if (r6 >= r5) goto L17;
            File r7 = r0[r6];
            String r8 = r7.getName();
            Intrinsics.checkNotNullExpressionValue(r8, "f.name");
            if (kotlin.text.h.y(r8, ".dmp", false, 2, null) == false) goto L15;
            r4.add(r7);
        L15:
            r6 = r6 + 1;
            goto L11
        L17:
            if (r4.isEmpty() == true) goto L37;
            Object r1 = r4.get(0);
            Intrinsics.checkNotNullExpressionValue(r1, "dumpFiles[0]");
            File r2 = (File) r1;
            Iterator r9 = r4.iterator();
        L21:
            if (r9.hasNext() == false) goto L26;
            File r10 = (File) r9.next();
            if (r10.lastModified() <= r2.lastModified()) goto L21;
            Intrinsics.checkNotNullExpressionValue(r10, "file");
            r2 = r10;
            goto L21
        L26:
            return r2;
        L37:
            return null;
        L36:
            return null;
        L7:
            r3 = false;
            goto L8
        }

        private final com.hiyo.kmm.feedback.d i(FeedbackUploader.i r2) {
            return new e(r2);
        }

        private final String j() {
            return com.yy.base.utils.filestorage.b.l().d(true, com.yy.base.env.b.a).getAbsolutePath() + File.separator + "uncaught_exception.txt";
        }

        @Override // com.yy.hiyo.mixmodule.feedback.FeedbackProxyManager.b
        public void a(@Nullable UploadRequestInfo r6, @Nullable FeedbackUploader.i r7) {
            if (r6 != null) goto L6;
            if (r7 == null) goto L41;
            r7.onError(-1, "requestInfo cannot be null");
            return;
        L41:
            return;
        L6:
            f();
            ArrayList r0 = new ArrayList();
            if (CommonExtensionsKt.k(r6.perfPath) == false) goto L11;
            File r1 = new File(r6.perfPath);
            if (r1.exists() == false) goto L11;
            String r2 = r1.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(r2, "perfFile.absolutePath");
            r0.add(r2);
        L11:
            File r3 = new File(j());
            if (r3.exists() == false) goto L14;
            String r4 = r3.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(r4, "uncaughtExceptionFile.absolutePath");
            r0.add(r4);
        L14:
            File r5 = h();
            if (r5 != null) goto L17;
        L19:
            com.hiyo.kmm.feedback.k.a r8 = new com.hiyo.kmm.feedback.k.a();
            String r9 = r6.mFeedbackMsg;
            String r10 = "";
            if (r9 != null) goto L22;
            r9 = "";
        L22:
            com.hiyo.kmm.feedback.k.a r11 = r8.f(r9);
            String r12 = r6.mContactInfo;
            if (r12 != null) goto L25;
            r12 = "";
        L25:
            com.hiyo.kmm.feedback.k.a r13 = r11.e(r12);
            String r14 = r6.mImagePath;
            if (r14 != null) goto L28;
            r14 = "";
        L28:
            com.hiyo.kmm.feedback.k.a r15 = r13.h(r14);
            String r16 = r6.mVideoPath;
            if (r16 != null) goto L31;
            r16 = "";
        L31:
            com.hiyo.kmm.feedback.k.a r17 = r15.n(r16);
            String r18 = r6.uid;
            if (r18 == null) goto L35;
            r10 = r18;
        L35:
            com.hiyo.kmm.feedback.k.a r19 = r17.m(r10).a(r0);
            float r20 = r6.mUploadSizeMB;
            float r21 = Segment.SHARE_MINIMUM;
            long r22 = 1000;
            com.hiyo.kmm.feedback.k.a r23 = r19.l((long) ((r20 * r21) * r21)).j(r6.mLogStartTime * r22).i(r6.mLogEndTime * r22);
            String r24 = com.yy.base.utils.a.d(com.yy.base.g.b);
            Intrinsics.checkNotNullExpressionValue(r24, "getChannelID(RuntimeContext.sApplicationContext)");
            com.hiyo.kmm.feedback.k r25 = r23.k(r24).g(new d(r6)).c(d1.g("key_feedback_asyncUploadZip", true)).b(d1.g("key_feedback_allowReduceZip", true)).d();
            if (r7 == null) goto L38;
            com.hiyo.kmm.feedback.d r26 = i(r7);
        L39:
            com.hiyo.kmm.feedback.j.c(r25, r26);
            return;
        L38:
            r26 = null;
            goto L39
        L17:
            if (r5.exists() == false) goto L19;
            String r27 = r5.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(r27, "crashDumpFile.absolutePath");
            r0.add(r27);
            goto L19
        }

        @Override // com.yy.hiyo.mixmodule.feedback.FeedbackProxyManager.b
        public int b() {
            return this.a;
        }

        @Override // com.yy.hiyo.mixmodule.feedback.FeedbackProxyManager.b
        public void c(int r1) {
            this.a = r1;
        }

        @Override // com.yy.hiyo.mixmodule.feedback.FeedbackProxyManager.b
        public void initialize() {
            f();
        }

        @NotNull
        public String toString() {
            return "FeedbackSdkImpl";
        }
    }

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }

        @JvmStatic
        @NotNull
        public final synchronized FeedbackProxyManager a() {
            monitor-enter(this);
            FeedbackProxyManager r0 = FeedbackProxyManager.a();     // Catch: Throwable -> L8
            if (r0 != null) goto L6;
            r0 = new FeedbackProxyManager();     // Catch: Throwable -> L8
            FeedbackProxyManager.b(r0);     // Catch: Throwable -> L8
        L6:
            monitor-exit(this);
            return r0;
        L8:
            th = move-exception;
            throw th;
        }
    }

    private interface b {
        void a(@Nullable UploadRequestInfo r1, @Nullable FeedbackUploader.i r2);

        int b();

        void c(int r1);

        void initialize();
    }

    private static final class c implements b {
        public c() {
        }

        @Override // com.yy.hiyo.mixmodule.feedback.FeedbackProxyManager.b
        public void a(@Nullable UploadRequestInfo r2, @Nullable FeedbackUploader.i r3) {
            FeedbackUploader.u().H(r2, r3);
        }

        @Override // com.yy.hiyo.mixmodule.feedback.FeedbackProxyManager.b
        public int b() {
            return FeedbackUploader.u().y();
        }

        @Override // com.yy.hiyo.mixmodule.feedback.FeedbackProxyManager.b
        public void c(int r2) {
            FeedbackUploader.u().M(r2);
        }

        @Override // com.yy.hiyo.mixmodule.feedback.FeedbackProxyManager.b
        public void initialize() {
        }

        @NotNull
        public String toString() {
            return "FeedbackOriginalImpl";
        }
    }

    @SourceDebugExtension
    private static final class d implements com.hiyo.kmm.feedback.f {

        @NotNull
        private final UploadRequestInfo a;

        @NotNull
        private final com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a b;
        private volatile long c;

        @Nullable
        private volatile File d;

        public d(@NotNull UploadRequestInfo r12) {
            Intrinsics.checkNotNullParameter(r12, "requestInfo");
            this.a = r12;
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r2 = com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.c.a("feedback4");
            this.b = r2;
            String r4 = r12.toString();
            Intrinsics.checkNotNullExpressionValue(r4, "requestInfo.toString()");
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.h(r2, "begin", r4, 5, 0, 0, 0, 56, null);
        }

        private final long i() {
            StatFs r1 = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return ((long) r1.getAvailableBlocks()) * r1.getBlockSize();
        }

        @Override // com.hiyo.kmm.feedback.f
        public void a(boolean r23, @NotNull String r24) {
            Intrinsics.checkNotNullParameter(r24, "zipFilePath");
            if (r23 == true) goto L5;
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r3 = this.b;
            String r5 = this.a.toString();
            Intrinsics.checkNotNullExpressionValue(r5, "requestInfo.toString()");
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.h(r3, "compress error", r5, 90, 0, 0, 0, 56, null);
            return;
        L5:
            File r4 = new File(r24);
            if (r4.exists() == false) goto L10;
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r6 = this.b;
            String r7 = this.a.toString();
            Intrinsics.checkNotNullExpressionValue(r7, "requestInfo.toString()");
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.h(r6, "compress file exist", r7, 100, 0, 0, 0, 56, null);
            float r1 = this.a.mUploadSizeMB;
            float r8 = Segment.SHARE_MINIMUM;
            if (r4.length() <= ((r1 * r8) * r8)) goto L13;
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r9 = this.b;
            String r10 = this.a.toString();
            Intrinsics.checkNotNullExpressionValue(r10, "requestInfo.toString()");
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.h(r9, "compress file oversize", r10, 110, (int) r4.length(), 0, 0, 48, null);
            return;
        L13:
            return;
        L10:
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r13 = this.b;
            String r15 = this.a.toString();
            Intrinsics.checkNotNullExpressionValue(r15, "requestInfo.toString()");
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.h(r13, "compress file not exist", r15, 120, 0, 0, 0, 56, null);
        }

        @Override // com.hiyo.kmm.feedback.f
        public void b(@NotNull String r11) {
            Intrinsics.checkNotNullParameter(r11, "uploadFilePath");
            this.c = System.currentTimeMillis();
            File r0 = new File(r11);
            String r12 = "networkName: [" + com.yy.base.utils.network.g.F(com.yy.base.g.b) + ']';
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.h(this.b, "begin upload", "" + r0 + " ## " + this.a + " ## " + r12, 130, (int) r0.length(), 0, 0, 48, null);
        }

        @Override // com.hiyo.kmm.feedback.f
        public void c(@NotNull List<String> r12) {
            Intrinsics.checkNotNullParameter(r12, "fileList");
            float r0 = this.a.mUploadSizeMB;
            float r1 = Segment.SHARE_MINIMUM;
            if (i() > ((r0 * r1) * r1)) goto L5;
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r2 = this.b;
            String r3 = this.a.toString();
            Intrinsics.checkNotNullExpressionValue(r3, "requestInfo.toString()");
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.h(r2, "no space", r3, 50, 0, 0, 0, 56, null);
        L5:
            ArrayList r4 = new ArrayList(kotlin.collections.r.w(r12, 10));
            Iterator<T> r13 = r12.iterator();
        L7:
            if (r13.hasNext() == false) goto L9;
            r4.add(new File((String) r13.next()));
            goto L7
        L9:
            StringBuilder r14 = new StringBuilder();
            Iterator r5 = r4.iterator();
        L11:
            if (r5.hasNext() == false) goto L13;
            r14.append(((File) r5.next()).getName());
            r14.append(',');
            goto L11
        L13:
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r6 = this.b;
            String r7 = r14.toString();
            Intrinsics.checkNotNullExpressionValue(r7, "desLogFilesStringBuilder.toString()");
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.h(r6, "tobe compress file", r7, 80, 0, 0, 0, 56, null);
        }

        @Override // com.hiyo.kmm.feedback.f
        public void d(boolean r21, int r22, @Nullable Throwable r23) {
            String r1 = "networkName: [" + com.yy.base.utils.network.g.F(com.yy.base.g.b) + ']';
            if (r21 == true) goto L9;
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r5 = this.b;
            String r7 = "" + this.d + " ## " + this.a + " ## " + r1;
            File r2 = this.d;
            if (r2 == null) goto L7;
            int r10 = (int) r2.length();
        L8:
            r5.c("upload file to platform", r7, r23, 180, r10, (int) (System.currentTimeMillis() - this.c), -1);
            return;
        L7:
            r10 = 0;
            goto L8
        L9:
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r13 = this.b;
            String r15 = "" + this.d + " ## " + this.a + " ## " + r1;
            File r3 = this.d;
            if (r3 == null) goto L12;
            int r17 = (int) r3.length();
        L13:
            r13.g("upload file to platform", r15, 190, r17, (int) (System.currentTimeMillis() - this.c), -1);
            return;
        L12:
            r17 = 0;
            goto L13
        }

        @Override // com.hiyo.kmm.feedback.f
        public void e(@NotNull List<String> r12) {
            Intrinsics.checkNotNullParameter(r12, "fileList");
            ArrayList r0 = new ArrayList(kotlin.collections.r.w(r12, 10));
            Iterator<T> r13 = r12.iterator();
        L4:
            if (r13.hasNext() == false) goto L6;
            r0.add(new File((String) r13.next()));
            goto L4
        L6:
            StringBuilder r14 = new StringBuilder();
            Iterator r1 = r0.iterator();
        L8:
            if (r1.hasNext() == false) goto L10;
            r14.append(((File) r1.next()).getName());
            r14.append(',');
            goto L8
        L10:
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.h(this.b, "log file", r14 + " ## " + this.a, 40, 0, 0, 0, 56, null);
        }

        @Override // com.hiyo.kmm.feedback.f
        public void f(@NotNull String r12) {
            Intrinsics.checkNotNullParameter(r12, "uploadFilePath");
            File r0 = new File(r12);
            this.d = r0;
            String r13 = "networkName: [" + com.yy.base.utils.network.g.F(com.yy.base.g.b) + ']';
            if (r0.exists() == false) goto L5;
            int r8 = 0;
        L6:
            this.b.g("upload file", "" + r0 + " ## " + this.a + " ## " + r13, 150, (int) r0.length(), (int) (System.currentTimeMillis() - this.c), r8);
            return;
        L5:
            r8 = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
            goto L6
        }

        @Override // com.hiyo.kmm.feedback.f
        public void g(boolean r21, int r22, @Nullable Throwable r23) {
            String r1 = "networkName: [" + com.yy.base.utils.network.g.F(com.yy.base.g.b) + ']';
            if (r21 == true) goto L9;
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r5 = this.b;
            String r7 = "" + this.d + " ## " + this.a + " ## " + r1;
            File r2 = this.d;
            if (r2 == null) goto L7;
            int r10 = (int) r2.length();
        L8:
            r5.c("upload log to platform", r7, r23, 160, r10, (int) (System.currentTimeMillis() - this.c), -1);
            return;
        L7:
            r10 = 0;
            goto L8
        L9:
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r13 = this.b;
            String r15 = "" + this.d + " ## " + this.a + " ## " + r1;
            File r3 = this.d;
            if (r3 == null) goto L12;
            int r17 = (int) r3.length();
        L13:
            r13.g("upload log to platform", r15, 170, r17, (int) (System.currentTimeMillis() - this.c), -1);
            return;
        L12:
            r17 = 0;
            goto L13
        }

        @Override // com.hiyo.kmm.feedback.f
        public void h(@NotNull List<String> r12) {
            Intrinsics.checkNotNullParameter(r12, "fileList");
            ArrayList r0 = new ArrayList(kotlin.collections.r.w(r12, 10));
            Iterator<T> r13 = r12.iterator();
        L4:
            if (r13.hasNext() == false) goto L6;
            r0.add(new File((String) r13.next()));
            goto L4
        L6:
            StringBuilder r14 = new StringBuilder();
            Iterator r1 = r0.iterator();
        L8:
            if (r1.hasNext() == false) goto L10;
            r14.append(((File) r1.next()).getName());
            r14.append(',');
            goto L8
        L10:
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.h(this.b, "img and dump", r14 + " ## " + this.a, 30, 0, 0, 0, 56, null);
        }

        @Override // com.hiyo.kmm.feedback.f
        public void onStart() {
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a r0 = this.b;
            String r2 = this.a.toString();
            Intrinsics.checkNotNullExpressionValue(r2, "requestInfo.toString()");
            com.yy.hiyo.mixmodule.feedback.request.uploadUtil.uploadlog.a.h(r0, "begin transaction", r2, 10, 0, 0, 0, 56, null);
        }
    }

    static {
        c = new a(null);
    }

    public FeedbackProxyManager() {
        AtomicBoolean r0 = new AtomicBoolean(com.yy.base.utils.g.e());
        this.a = r0;
        r0.set(d1.g("key_feedback_enable_sdk", true));
        com.yy.base.logger.m.l("FeedbackProxyManager", "enableSdk: " + r0.get(), new Object[0]);
        if (r0.get() == false) goto L5;
        b r1 = new FeedbackSdkImpl();
    L6:
        this.b = r1;
        return;
    L5:
        r1 = new c();
        goto L6
    }

    public static final /* synthetic */ FeedbackProxyManager a() {
        return d;
    }

    public static final /* synthetic */ void b(FeedbackProxyManager r0) {
        d = r0;
    }

    @JvmStatic
    @NotNull
    public static final synchronized FeedbackProxyManager d() {
        monitor-enter(FeedbackProxyManager.class);
        FeedbackProxyManager r1 = c.a();     // Catch: Throwable -> L7
        monitor-exit(FeedbackProxyManager.class);
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    public final void c() {
        com.yy.base.logger.m.l("FeedbackProxyManager", "afterStartupFiveSecond: feedbackImpl = " + this.b, new Object[0]);
        this.b.initialize();
    }

    public final int e() {
        return this.b.b();
    }

    public final void f(@Nullable UploadRequestInfo r4, @Nullable FeedbackUploader.i r5) {
        com.yy.base.logger.m.l("FeedbackProxyManager", "reportFeedback", new Object[0]);
        if (com.yy.base.utils.g.e() == false) goto L9;
        StringBuilder r0 = new StringBuilder();
        r0.append("当前反馈使用 ");
        if (this.a.get() == false) goto L7;
        String r1 = "SDK 实现";
    L8:
        r0.append(r1);
        ToastUtils.r(r0.toString());
        goto L9
    L7:
        r1 = "原生实现";
    L9:
        this.b.a(r4, r5);
    }

    public final void g(int r4) {
        com.yy.base.logger.m.l("FeedbackProxyManager", "setUploadFileSizeMaxLimit " + r4, new Object[0]);
        this.b.c(r4);
    }
}
