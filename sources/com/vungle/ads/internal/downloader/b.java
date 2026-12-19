package com.vungle.ads.internal.downloader;

import com.vungle.ads.AnalyticsClient;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.executor.VungleThreadPoolExecutor;
import com.vungle.ads.internal.task.e;
import com.vungle.ads.internal.util.o;
import com.vungle.ads.internal.util.p;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.h;
import okhttp3.Cache;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.RealResponseBody;
import okio.GzipSource;
import okio.Okio;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata
public final class b implements Downloader {

    @NotNull
    public static final a Companion = null;

    @NotNull
    private final VungleThreadPoolExecutor downloadExecutor;

    @NotNull
    private OkHttpClient okHttpClient;

    @NotNull
    private final p pathProvider;

    @NotNull
    private final List<DownloadRequest> transitioning;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.vungle.ads.internal.downloader.b$b, reason: collision with other inner class name */
    @Metadata
    public static final class C0679b extends e {
        final /* synthetic */ AssetDownloadListener $downloadListener;
        final /* synthetic */ DownloadRequest $downloadRequest;
        final /* synthetic */ b this$0;

        C0679b(b r1, DownloadRequest r2, AssetDownloadListener r3) {
            this.this$0 = r1;
            this.$downloadRequest = r2;
            this.$downloadListener = r3;
        }

        @Override // com.vungle.ads.internal.task.e
        public int getPriority() {
            return this.$downloadRequest.getPriority();
        }

        @Override // java.lang.Runnable
        public void run() {
            b.access$launchRequest(this.this$0, this.$downloadRequest, this.$downloadListener);
        }
    }

    static {
        Companion = new a(null);
    }

    public b(@NotNull VungleThreadPoolExecutor r8, @NotNull p r9) {
        Intrinsics.checkNotNullParameter(r8, "downloadExecutor");
        Intrinsics.checkNotNullParameter(r9, "pathProvider");
        this.downloadExecutor = r8;
        this.pathProvider = r9;
        this.transitioning = new ArrayList();
        OkHttpClient.Builder r10 = new OkHttpClient.Builder();
        TimeUnit r0 = TimeUnit.SECONDS;
        OkHttpClient.Builder r11 = r10.readTimeout(30, r0).connectTimeout(30, r0).cache(null).followRedirects(true).followSslRedirects(true);
        ConfigManager r1 = ConfigManager.INSTANCE;
        if (r1.isCleverCacheEnabled() == false) goto L8;
        long r2 = r1.getCleverCacheDiskSize();
        int r3 = r1.getCleverCacheDiskPercentage();
        String r4 = r9.getCleverCacheDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r4, "pathProvider.getCleverCacheDir().absolutePath");
        long r5 = Math.min(r2, (r9.getAvailableBytes(r4) * ((long) r3)) / ((long) 100));
        if (r5 <= 0) goto L7;
        r11.cache(new Cache(r9.getCleverCacheDir(), r5));
        goto L8
    L7:
        o.Companion.w("AssetDownloader", "cache disk capacity size <=0, no clever cache active.");
    L8:
        this.okHttpClient = r11.build();
    }

    public static /* synthetic */ void a(b r0, DownloadRequest r1, AssetDownloadListener r2) {
        m103download$lambda0(r0, r1, r2);
    }

    public static final /* synthetic */ void access$launchRequest(b r0, DownloadRequest r1, AssetDownloadListener r2) {
        r0.launchRequest(r1, r2);
    }

    private final boolean checkSpaceAvailable() {
        p r0 = this.pathProvider;
        String r1 = r0.getVungleDir().getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(r1, "pathProvider.getVungleDir().absolutePath");
        long r2 = r0.getAvailableBytes(r1);
        if (r2 >= 20971520) goto L6;
        AnalyticsClient.logError$vungle_ads_release$default(AnalyticsClient.INSTANCE, 126, "Insufficient space " + r2, null, null, null, 28, null);
        return false;
    L6:
        return true;
    }

    private final ResponseBody decodeGzipIfNeeded(Response r7) {
        ResponseBody r0 = r7.body();
        if (h.z("gzip", Response.header$default(r7, "Content-Encoding", null, 2, null), true) == false) goto L7;
        if (r0 == null) goto L8;
        GzipSource r1 = new GzipSource(r0.source());
        return new RealResponseBody(Response.header$default(r7, "Content-Type", null, 2, null), -1, Okio.buffer(r1));
    L8:
        return r0;
    L7:
        return r0;
    }

    private final void deliverError(DownloadRequest r1, AssetDownloadListener r2, AssetDownloadListener.DownloadError r3) {
        if (r2 == null) goto L5;
        r2.onError(r3, r1);
        return;
    }

    private final void deliverSuccess(File r4, DownloadRequest r5, AssetDownloadListener r6) {
        o.Companion.d("AssetDownloader", "On success " + r5);
        if (r6 == null) goto L6;
        r6.onSuccess(r4, r5);
        return;
    }

    /* JADX INFO: renamed from: download$lambda-0, reason: not valid java name */
    private static final void m103download$lambda0(b r4, DownloadRequest r5, AssetDownloadListener r6) {
        Intrinsics.checkNotNullParameter(r4, "this$0");
        r4.deliverError(r5, r6, new AssetDownloadListener.DownloadError(-1, new OutOfMemory("Cannot complete " + r5 + " : Out of Memory"), AssetDownloadListener.DownloadError.ErrorReason.Companion.getINTERNAL_ERROR()));
    }

    private final boolean isValidUrl(String r4) {
        if (r4 != null) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L11;
        return false;
    L11:
        if (HttpUrl.Companion.parse(r4) == null) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (r4.length() == 0) goto L8;
        r2 = false;
        goto L9
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 17781. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    private final void launchRequest(com.vungle.ads.internal.downloader.DownloadRequest r40, com.vungle.ads.internal.downloader.AssetDownloadListener r41) {
        /*  JADX ERROR: Simple mode code generation failed
            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0042: CONSTRUCTOR (r3v66 ?? I:java.lang.StringBuilder) =  A[DECLARE_VAR, MD:():void (c)] call: java.lang.StringBuilder.<init>():void type: CONSTRUCTOR in method: com.vungle.ads.internal.downloader.b.launchRequest(com.vungle.ads.internal.downloader.DownloadRequest, com.vungle.ads.internal.downloader.AssetDownloadListener):void, file: classes4.dex
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
            	at jadx.core.codegen.MethodGen.generateSimpleCode(MethodGen.java:348)
            	at jadx.core.codegen.MethodGen.addSimpleMethodCode(MethodGen.java:316)
            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:279)
            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(Unknown Source)
            	at java.base/java.util.ArrayList.forEach(Unknown Source)
            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(Unknown Source)
            	at java.base/java.util.stream.Sink$ChainedReference.end(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline$7$1FlatMap.end(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.copyInto(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.wrapAndCopyInto(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.evaluateSequential(Unknown Source)
            	at java.base/java.util.stream.AbstractPipeline.evaluate(Unknown Source)
            	at java.base/java.util.stream.ReferencePipeline.forEach(Unknown Source)
            	at jadx.core.codegen.ClassGen.addInnerClsAndMethods(ClassGen.java:295)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:284)
            	at jadx.core.codegen.ClassGen.addClassBody(ClassGen.java:268)
            	at jadx.core.codegen.ClassGen.addClassCode(ClassGen.java:160)
            	at jadx.core.codegen.ClassGen.makeClass(ClassGen.java:104)
            	at jadx.core.codegen.CodeGen.wrapCodeGen(CodeGen.java:45)
            	at jadx.core.codegen.CodeGen.generateJavaCode(CodeGen.java:34)
            	at jadx.core.codegen.CodeGen.generate(CodeGen.java:22)
            	at jadx.core.ProcessClass.process(ProcessClass.java:89)
            	at jadx.core.ProcessClass.generateCode(ProcessClass.java:127)
            	at jadx.core.dex.nodes.ClassNode.generateClassCode(ClassNode.java:414)
            	at jadx.core.dex.nodes.ClassNode.decompile(ClassNode.java:402)
            	at jadx.core.dex.nodes.ClassNode.getCode(ClassNode.java:352)
            Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.ArgType.getPrimitiveType()" because "type" is null
            	at jadx.core.codegen.ClassGen.useType(ClassGen.java:564)
            	at jadx.core.codegen.InsnGen.useType(InsnGen.java:269)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:166)
            	at jadx.core.codegen.InsnGen.declareVar(InsnGen.java:159)
            	at jadx.core.codegen.InsnGen.assignVar(InsnGen.java:152)
            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:299)
            	... 31 more
            */
        /*
            Method dump skipped, instruction units count: 1778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.downloader.b.launchRequest(com.vungle.ads.internal.downloader.DownloadRequest, com.vungle.ads.internal.downloader.AssetDownloadListener):void");
    }

    @Override // com.vungle.ads.internal.downloader.Downloader
    public void cancel(@Nullable DownloadRequest r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r2.isCancelled() == true) goto L9;
        r2.cancel();
        return;
    }

    @Override // com.vungle.ads.internal.downloader.Downloader
    public void cancelAll() {
        Iterator<T> r0 = this.transitioning.iterator();
    L4:
        if (r0.hasNext() == false) goto L6;
        cancel((DownloadRequest) r0.next());
        goto L4
    L6:
        this.transitioning.clear();
    }

    @Override // com.vungle.ads.internal.downloader.Downloader
    public void download(@Nullable final DownloadRequest r4, @Nullable final AssetDownloadListener r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        this.transitioning.add(r4);
        this.downloadExecutor.execute(new C0679b(this, r4, r5), new com.vungle.ads.internal.downloader.a(this, r4, r5));
    }
}
