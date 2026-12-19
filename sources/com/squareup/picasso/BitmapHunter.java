package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.NetworkInfo;
import com.yy.base.taskexecutor.hook.f;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import okio.BufferedSource;
import okio.Okio;
import okio.Segment;
import okio.Source;

/* JADX INFO: loaded from: classes4.dex */
class BitmapHunter implements Runnable {
    private static final Object DECODE_LOCK = null;
    private static final RequestHandler ERRORING_HANDLER = null;
    private static final ThreadLocal<StringBuilder> NAME_BUILDER = null;
    private static final AtomicInteger SEQUENCE_GENERATOR = null;
    Action action;
    List<Action> actions;
    final Cache cache;
    final Request data;
    final Dispatcher dispatcher;
    Exception exception;
    int exifOrientation;
    Future<?> future;
    final String key;
    Picasso.LoadedFrom loadedFrom;
    final int memoryPolicy;
    int networkPolicy;
    final Picasso picasso;
    Picasso.Priority priority;
    final RequestHandler requestHandler;
    Bitmap result;
    int retryCount;
    final int sequence;
    final Stats stats;

    static {
        DECODE_LOCK = new Object();
        NAME_BUILDER = new AnonymousClass1();
        SEQUENCE_GENERATOR = new AtomicInteger();
        ERRORING_HANDLER = new AnonymousClass2();
    }

    BitmapHunter(Picasso r2, Dispatcher r3, Cache r4, Stats r5, Action r6, RequestHandler r7) {
        this.sequence = SEQUENCE_GENERATOR.incrementAndGet();
        this.picasso = r2;
        this.dispatcher = r3;
        this.cache = r4;
        this.stats = r5;
        this.action = r6;
        this.key = r6.getKey();
        this.data = r6.getRequest();
        this.priority = r6.getPriority();
        this.memoryPolicy = r6.getMemoryPolicy();
        this.networkPolicy = r6.getNetworkPolicy();
        this.requestHandler = r7;
        this.retryCount = r7.getRetryCount();
    }

    static Bitmap applyCustomTransformations(List<Transformation> r6, Bitmap r7) {
        int r0 = r6.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L27;
        final Transformation r2 = r6.get(r1);
        Bitmap r4 = r2.transform(r7);     // Catch: RuntimeException -> L24
        if (r4 == null) goto L7;
        if (r4 == r7) goto L15;
    L18:
        if (r4 == r7) goto L23;
        if (r7.isRecycled() == true) goto L23;
        Picasso.HANDLER.post(new AnonymousClass6(r2));
        return null;
    L23:
        r1 = r1 + 1;
        r7 = r4;
        goto L3
    L15:
        if (r7.isRecycled() == false) goto L18;
        Picasso.HANDLER.post(new AnonymousClass5(r2));
        return null;
    L7:
        final StringBuilder r8 = new StringBuilder();
        r8.append("Transformation ");
        r8.append(r2.key());
        r8.append(" returned null after ");
        r8.append(r1);
        r8.append(" previous transformation(s).\n\nTransformation list:\n");
        Iterator<Transformation> r9 = r6.iterator();
    L9:
        if (r9.hasNext() == false) goto L11;
        r8.append(r9.next().key());
        r8.append('\n');
        goto L9
    L11:
        Picasso.HANDLER.post(new AnonymousClass4(r8));
        return null;
    L24:
        e = move-exception;
        Picasso.HANDLER.post(new AnonymousClass3(r2, e));
        return null;
    L27:
        return r7;
    }

    private Picasso.Priority computeNewPriority() {
        Picasso.Priority r0 = Picasso.Priority.LOW;
        List<Action> r1 = this.actions;
        boolean r2 = true;
        int r3 = 0;
        if (r1 != null) goto L5;
    L7:
        boolean r4 = false;
    L8:
        Action r5 = this.action;
        if (r5 != null) goto L13;
        if (r4 == true) goto L13;
        r2 = false;
    L13:
        if (r2 == true) goto L15;
        return r0;
    L15:
        if (r5 == null) goto L17;
        r0 = r5.getPriority();
    L17:
        if (r4 == false) goto L24;
        int r6 = this.actions.size();
    L19:
        if (r3 >= r6) goto L24;
        Picasso.Priority r7 = this.actions.get(r3).getPriority();
        if (r7.ordinal() <= r0.ordinal()) goto L23;
        r0 = r7;
    L23:
        r3 = r3 + 1;
    L24:
        return r0;
    L5:
        if (r1.isEmpty() == true) goto L7;
        r4 = true;
        goto L8
    }

    static Bitmap decodeStream(Source r6, Request r7) throws IOException {
        BufferedSource r8 = Okio.buffer(r6);
        boolean r0 = Utils.isWebPFile(r8);
        boolean r1 = r7.purgeable;
        BitmapFactory.Options r2 = RequestHandler.createBitmapOptions(r7);
        boolean r3 = RequestHandler.requiresInSampleSize(r2);
        if (r0 == true) goto L12;
        InputStream r9 = r8.inputStream();
        if (r3 == false) goto L7;
        MarkableInputStream r4 = new MarkableInputStream(r9);
        r4.allowMarksToExpire(false);
        long r5 = r4.savePosition(Segment.SHARE_MINIMUM);
        BitmapFactory.decodeStream(r4, null, r2);
        RequestHandler.calculateInSampleSize(r7.targetWidth, r7.targetHeight, r2, r7);
        r4.reset(r5);
        r4.allowMarksToExpire(true);
        r9 = r4;
    L7:
        Bitmap r10 = BitmapFactory.decodeStream(r9, null, r2);
        if (r10 == null) goto L11;
        return r10;
    L11:
        throw new IOException("Failed to decode stream.");
    L12:
        byte[] r11 = r8.readByteArray();
        if (r3 == false) goto L16;
        BitmapFactory.decodeByteArray(r11, 0, r11.length, r2);
        RequestHandler.calculateInSampleSize(r7.targetWidth, r7.targetHeight, r2, r7);
    L16:
        return BitmapFactory.decodeByteArray(r11, 0, r11.length, r2);
    }

    static BitmapHunter forRequest(Picasso r12, Dispatcher r13, Cache r14, Stats r15, Action r16) {
        Request r0 = r16.getRequest();
        List<RequestHandler> r1 = r12.getRequestHandlers();
        int r2 = r1.size();
        int r3 = 0;
    L3:
        if (r3 >= r2) goto L10;
        RequestHandler r11 = r1.get(r3);
        if (r11.canHandleRequest(r0) == true) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        return new BitmapHunter(r12, r13, r14, r15, r16, r11);
    L10:
        return new BitmapHunter(r12, r13, r14, r15, r16, ERRORING_HANDLER);
    }

    static int getExifRotation(int r0) {
        switch(r0) {
            case 3: goto L6;
            case 4: goto L6;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L4;
            case 8: goto L4;
            default: goto L3;
        };
    L3:
        return 0;
    L4:
        return 270;
    L5:
        return 90;
    L6:
        return 180;
    }

    static int getExifTranslation(int r1) {
        if (r1 != 2) goto L5;
    L11:
        return -1;
    L5:
        if (r1 == 7) goto L11;
        if (r1 == 4) goto L11;
        if (r1 == 5) goto L11;
        return 1;
    }

    private static boolean shouldResize(boolean r0, int r1, int r2, int r3, int r4) {
        if (r0 == false) goto L9;
        if (r3 == 0) goto L5;
        if (r1 > r3) goto L9;
    L5:
        if (r4 == 0) goto L8;
        if (r2 > r4) goto L9;
    L8:
        return false;
    L9:
        return true;
    }

    static Bitmap transformResult(Request r26, Bitmap r27, int r28) {
        int r1 = r27.getWidth();
        int r2 = r27.getHeight();
        boolean r3 = r26.onlyScaleDown;
        Matrix r9 = new Matrix();
        if (r26.needsMatrixTransform() == true) goto L7;
        if (r28 != 0) goto L7;
        int r4 = r1;
        int r5 = r2;
        Matrix r0 = r9;
    L88:
        int r7 = r4;
        int r8 = r5;
        int r6 = 0;
        int r10 = 0;
    L89:
        Bitmap r11 = Bitmap.createBitmap(r27, r6, r10, r7, r8, r0, true);
        if (r11 == r27) goto L93;
        r27.recycle();
        return r11;
    L93:
        return r27;
    L7:
        int r12 = r26.targetWidth;
        int r13 = r26.targetHeight;
        float r14 = r26.rotationDegrees;
        if (r14 == 0.0f) goto L13;
        double r15 = r14;
        double r16 = Math.cos(Math.toRadians(r15));
        double r17 = Math.sin(Math.toRadians(r15));
        if (r26.hasRotationPivot == false) goto L12;
        r9.setRotate(r14, r26.rotationPivotX, r26.rotationPivotY);
        float r18 = r26.rotationPivotX;
        double r19 = 1.0d - r16;
        float r20 = r26.rotationPivotY;
        double r21 = (((double) r18) * r19) + (((double) r20) * r17);
        double r22 = (((double) r20) * r19) - (((double) r18) * r17);
        int r23 = r26.targetWidth;
        double r110 = (((double) r23) * r16) + r21;
        double r24 = (((double) r23) * r17) + r22;
        int r25 = r26.targetHeight;
        double r29 = (r21 + (((double) r23) * r16)) - (((double) r25) * r17);
        double r30 = ((((double) r23) * r17) + r22) + (((double) r25) * r16);
        double r31 = r21 - (((double) r25) * r17);
        double r32 = (((double) r25) * r16) + r22;
        double r33 = Math.max(r31, Math.max(r29, Math.max(r21, r110)));
        double r34 = Math.min(r31, Math.min(r29, Math.min(r21, r110)));
        double r111 = Math.max(r32, Math.max(r30, Math.max(r22, r24)));
        double r35 = Math.min(r32, Math.min(r30, Math.min(r22, r24)));
        r12 = (int) Math.floor(r33 - r34);
        r13 = (int) Math.floor(r111 - r35);
        r0 = r9;
    L14:
        if (r28 == 0) goto L26;
        int r36 = getExifRotation(r28);
        int r37 = getExifTranslation(r28);
        if (r36 == 0) goto L23;
        r0.preRotate(r36);
        if (r36 != 90) goto L20;
    L21:
        int r210 = r13;
        r13 = r12;
        r12 = r210;
        goto L23
    L20:
        if (r36 == 270) goto L21;
    L23:
        if (r37 == 1) goto L26;
        r0.postScale(r37, 1.0f);
    L26:
        if (r26.centerCrop == false) goto L58;
        if (r12 == 0) goto L29;
        int r38 = r1;
        float r39 = r12 / r38;
        int r40 = r2;
    L30:
        if (r13 == 0) goto L32;
        float r41 = r13;
        float r42 = r40;
    L33:
        float r43 = r41 / r42;
        if (r39 <= r43) goto L44;
        int r44 = (int) Math.ceil(r40 * (r43 / r39));
        int r45 = r26.centerCropGravity;
        if ((r45 & 48) != 48) goto L39;
        int r46 = 0;
    L42:
        float r47 = r13 / r44;
        int r48 = r44;
        int r211 = 0;
        int r49 = r46;
        int r50 = r38;
    L55:
        if (shouldResize(r3, r38, r40, r12, r13) == false) goto L57;
        r0.preScale(r39, r47);
    L57:
        r10 = r49;
        r8 = r48;
        r6 = r211;
        r7 = r50;
        goto L89
    L39:
        if ((r45 & 80) != 80) goto L41;
        r46 = r40 - r44;
        goto L42
    L41:
        r46 = (r40 - r44) / 2;
        goto L42
    L44:
        if (r39 >= r43) goto L53;
        int r51 = (int) Math.ceil(r38 * (r39 / r43));
        int r52 = r26.centerCropGravity;
        if ((r52 & 3) != 3) goto L49;
        int r53 = 0;
    L52:
        r211 = r53;
        r50 = r51;
        r48 = r40;
        r39 = r12 / r51;
        r47 = r43;
        r49 = 0;
        goto L55
    L49:
        if ((r52 & 5) != 5) goto L51;
        r53 = r38 - r51;
        goto L52
    L51:
        r53 = (r38 - r51) / 2;
        goto L52
    L53:
        r50 = r38;
        r48 = r40;
        r39 = r43;
        r47 = r39;
        r49 = 0;
        r211 = 0;
        goto L55
    L32:
        r41 = r12;
        r42 = r38;
        goto L33
    L29:
        r38 = r1;
        r40 = r2;
        r39 = r13 / r40;
        goto L30
    L58:
        r5 = r2;
        r4 = r1;
        if (r26.centerInside == false) goto L74;
        if (r12 == 0) goto L62;
        float r54 = r12;
        float r55 = r4;
    L63:
        float r56 = r54 / r55;
        if (r13 == 0) goto L66;
        float r57 = r13;
        float r58 = r5;
    L67:
        float r59 = r57 / r58;
        if (r56 < r59) goto L72;
        r56 = r59;
    L72:
        if (shouldResize(r3, r4, r5, r12, r13) == false) goto L88;
        r0.preScale(r56, r56);
        goto L88
    L66:
        r57 = r12;
        r58 = r4;
        goto L67
    L62:
        r54 = r13;
        r55 = r5;
        goto L63
    L74:
        if (r12 != 0) goto L76;
        if (r13 == 0) goto L88;
    L76:
        if (r12 != r4) goto L78;
        if (r13 == r5) goto L88;
    L78:
        if (r12 == 0) goto L80;
        float r60 = r12;
        float r61 = r4;
    L81:
        float r62 = r60 / r61;
        if (r13 == 0) goto L84;
        float r63 = r13;
        float r64 = r5;
    L85:
        float r65 = r63 / r64;
        if (shouldResize(r3, r4, r5, r12, r13) == false) goto L88;
        r0.preScale(r62, r65);
        goto L88
    L84:
        r63 = r12;
        r64 = r4;
        goto L85
    L80:
        r60 = r13;
        r61 = r5;
        goto L81
    L12:
        r0 = r9;
        r0.setRotate(r14);
        int r66 = r26.targetWidth;
        double r67 = ((double) r66) * r16;
        double r68 = ((double) r66) * r17;
        int r69 = r26.targetHeight;
        double r70 = (((double) r66) * r16) - (((double) r69) * r17);
        double r112 = (((double) r66) * r17) + (((double) r69) * r16);
        double r71 = -(((double) r69) * r17);
        double r72 = ((double) r69) * r16;
        double r73 = Math.max(r71, Math.max(r70, Math.max(0.0d, r67)));
        double r74 = Math.min(r71, Math.min(r70, Math.min(0.0d, r67)));
        double r75 = Math.max(r72, Math.max(r112, Math.max(0.0d, r68)));
        double r76 = Math.min(r72, Math.min(r112, Math.min(0.0d, r68)));
        int r77 = (int) Math.floor(r73 - r74);
        r13 = (int) Math.floor(r75 - r76);
        r12 = r77;
        goto L14
    L13:
        r0 = r9;
        goto L14
    }

    static void updateThreadName(Request r3) {
        String r4 = r3.getName();
        StringBuilder r0 = NAME_BUILDER.get();
        r0.ensureCapacity(r4.length() + 8);
        r0.replace(8, r0.length(), r4);
        Thread.currentThread().setName(f.f(r0.toString(), "\u200bcom.squareup.picasso.BitmapHunter"));
    }

    void attach(Action r8) {
        boolean r0 = this.picasso.loggingEnabled;
        Request r1 = r8.request;
        if (this.action != null) goto L16;
        this.action = r8;
        if (r0 == false) goto L25;
        List<Action> r9 = this.actions;
        if (r9 != null) goto L9;
    L12:
        String r10 = r1.logId();
        String r2 = "to empty hunter";
    L13:
        Utils.log("Hunter", "joined", r10, r2);
        return;
    L9:
        if (r9.isEmpty() == true) goto L12;
        r10 = r1.logId();
        r2 = Utils.getLogIdsForHunter(this, "to ");
        goto L13
    L25:
        return;
    L16:
        if (this.actions != null) goto L18;
        this.actions = new ArrayList(3);
    L18:
        this.actions.add(r8);
        if (r0 == false) goto L21;
        Utils.log("Hunter", "joined", r1.logId(), Utils.getLogIdsForHunter(this, "to "));
    L21:
        Picasso.Priority r11 = r8.getPriority();
        if (r11.ordinal() <= this.priority.ordinal()) goto L26;
        this.priority = r11;
        return;
    }

    boolean cancel() {
        if (this.action != null) goto L14;
        List<Action> r0 = this.actions;
        if (r0 != null) goto L7;
    L8:
        Future<?> r1 = this.future;
        if (r1 != null) goto L11;
        return false;
    L11:
        if (r1.cancel(false) == false) goto L17;
        return true;
    L17:
        return false;
    L7:
        if (r0.isEmpty() == true) goto L8;
        return false;
    L14:
        return false;
    }

    void detach(Action r4) {
        if (this.action != r4) goto L5;
        this.action = null;
        boolean r0 = true;
    L9:
        if (r0 == false) goto L14;
        if (r4.getPriority() != this.priority) goto L14;
        this.priority = computeNewPriority();
    L14:
        if (this.picasso.loggingEnabled == false) goto L17;
        Utils.log("Hunter", "removed", r4.request.logId(), Utils.getLogIdsForHunter(this, "from "));
        return;
    L17:
        return;
    L5:
        List<Action> r1 = this.actions;
        if (r1 == null) goto L8;
        r0 = r1.remove(r4);
        goto L9
    L8:
        r0 = false;
        goto L9
    }

    Action getAction() {
        return this.action;
    }

    List<Action> getActions() {
        return this.actions;
    }

    Request getData() {
        return this.data;
    }

    Exception getException() {
        return this.exception;
    }

    String getKey() {
        return this.key;
    }

    Picasso.LoadedFrom getLoadedFrom() {
        return this.loadedFrom;
    }

    int getMemoryPolicy() {
        return this.memoryPolicy;
    }

    Picasso getPicasso() {
        return this.picasso;
    }

    Picasso.Priority getPriority() {
        return this.priority;
    }

    Bitmap getResult() {
        return this.result;
    }

    Bitmap hunt() throws IOException {
        if (MemoryPolicy.shouldReadFromMemoryCache(this.memoryPolicy) == false) goto L10;
        Bitmap r0 = this.cache.get(this.key);
        if (r0 == null) goto L12;
        this.stats.dispatchCacheHit();
        this.loadedFrom = Picasso.LoadedFrom.MEMORY;
        if (this.picasso.loggingEnabled == false) goto L9;
        Utils.log("Hunter", "decoded", this.data.logId(), "from cache");
    L9:
        return r0;
    L12:
        if (this.retryCount != 0) goto L14;
        int r1 = NetworkPolicy.OFFLINE.index;
    L15:
        this.networkPolicy = r1;
        RequestHandler.Result r2 = this.requestHandler.load(this.data, r1);
        if (r2 == null) goto L28;
        this.loadedFrom = r2.getLoadedFrom();
        this.exifOrientation = r2.getExifOrientation();
        r0 = r2.getBitmap();
        if (r0 != null) goto L28;
        Source r3 = r2.getSource();
        Bitmap r4 = decodeStream(r3, this.data);     // Catch: Throwable -> L25
        r3.close();     // Catch: IOException -> L23
    L24:
        r0 = r4;
    L25:
        th = move-exception;
        r3.close();     // Catch: IOException -> L57
    L27:
        throw th;
    L28:
        if (r0 != null) goto L30;
    L56:
        return r0;
    L30:
        if (this.picasso.loggingEnabled == false) goto L32;
        Utils.log("Hunter", "decoded", this.data.logId());
    L32:
        this.stats.dispatchBitmapDecoded(r0);
        if (this.data.needsTransformation() == false) goto L35;
    L36:
        Object r5 = DECODE_LOCK;
        monitor-enter(r5);
    L53:
        th = move-exception;
        throw th;
    L39:
        if (this.data.needsMatrixTransform() == false) goto L41;
    L42:
        r0 = transformResult(this.data, r0, this.exifOrientation);     // Catch: Throwable -> L53
        if (this.picasso.loggingEnabled == false) goto L46;
        Utils.log("Hunter", "transformed", this.data.logId());     // Catch: Throwable -> L53
    L46:
        if (this.data.hasCustomTransformations() == false) goto L50;
        r0 = applyCustomTransformations(this.data.transformations, r0);     // Catch: Throwable -> L53
        if (this.picasso.loggingEnabled == false) goto L50;
        Utils.log("Hunter", "transformed", this.data.logId(), "from custom transformations");     // Catch: Throwable -> L53
    L50:
        monitor-exit(r5);     // Catch: Throwable -> L53
        if (r0 == null) goto L56;
        this.stats.dispatchBitmapTransformed(r0);
        goto L56
    L41:
        if (this.exifOrientation == 0) goto L46;
    L35:
        if (this.exifOrientation == 0) goto L56;
    L14:
        r1 = this.networkPolicy;
        goto L15
    L10:
        r0 = null;
        goto L12
    }

    boolean isCancelled() {
        Future<?> r0 = this.future;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isCancelled() == false) goto L7;
        return true;
    }

    @Override // java.lang.Runnable
    public void run() {
        updateThreadName(this.data);     // Catch: Throwable -> L11 Exception -> L13 OutOfMemoryError -> L16 IOException -> L18 NetworkRequestHandler.ResponseException -> L21
        if (this.picasso.loggingEnabled == false) goto L6;
        Utils.log("Hunter", "executing", Utils.getLogIdsForHunter(this));     // Catch: Throwable -> L11 Exception -> L13 OutOfMemoryError -> L16 IOException -> L18 NetworkRequestHandler.ResponseException -> L21
    L6:
        Bitmap r2 = hunt();     // Catch: Throwable -> L11 Exception -> L13 OutOfMemoryError -> L16 IOException -> L18 NetworkRequestHandler.ResponseException -> L21
        this.result = r2;     // Catch: Throwable -> L11 Exception -> L13 OutOfMemoryError -> L16 IOException -> L18 NetworkRequestHandler.ResponseException -> L21
        if (r2 != null) goto L9;
        this.dispatcher.dispatchFailed(this);     // Catch: Throwable -> L11 Exception -> L13 OutOfMemoryError -> L16 IOException -> L18 NetworkRequestHandler.ResponseException -> L21
    L20:
        Thread.currentThread().setName(f.f("Picasso-Idle", "\u200bcom.squareup.picasso.BitmapHunter"));
        return;
    L9:
        this.dispatcher.dispatchComplete(this);     // Catch: Throwable -> L11 Exception -> L13 OutOfMemoryError -> L16 IOException -> L18 NetworkRequestHandler.ResponseException -> L21
    L11:
        th = move-exception;
        Thread.currentThread().setName(f.f("Picasso-Idle", "\u200bcom.squareup.picasso.BitmapHunter"));
        throw th;
    L21:
        e = move-exception;
        if (NetworkPolicy.isOfflineOnly(e.networkPolicy) == true) goto L25;
    L26:
        this.exception = e;     // Catch: Throwable -> L11
    L27:
        Dispatcher r3 = this.dispatcher;     // Catch: Throwable -> L11
    L15:
        r3.dispatchFailed(this);     // Catch: Throwable -> L11
        goto L20
    L25:
        if (e.code == 504) goto L27;
    L13:
        e = move-exception;
        this.exception = e;     // Catch: Throwable -> L11
        r3 = this.dispatcher;     // Catch: Throwable -> L11
    L18:
        e = move-exception;
        this.exception = e;     // Catch: Throwable -> L11
        this.dispatcher.dispatchRetry(this);     // Catch: Throwable -> L11
    L16:
        e = move-exception;
        StringWriter r4 = new StringWriter();     // Catch: Throwable -> L11
        this.stats.createSnapshot().dump(new PrintWriter(r4));     // Catch: Throwable -> L11
        this.exception = new RuntimeException(r4.toString(), e);     // Catch: Throwable -> L11
        r3 = this.dispatcher;     // Catch: Throwable -> L11
        goto L15
    }

    boolean shouldRetry(boolean r5, NetworkInfo r6) {
        int r0 = this.retryCount;
        if (r0 <= 0) goto L5;
        boolean r3 = true;
    L6:
        if (r3 == true) goto L8;
        return false;
    L8:
        this.retryCount = r0 - 1;
        return this.requestHandler.shouldRetry(r5, r6);
    L5:
        r3 = false;
        goto L6
    }

    boolean supportsReplay() {
        return this.requestHandler.supportsReplay();
    }
}
