package com.squareup.picasso;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import android.widget.RemoteViews;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class RequestCreator {
    private static final AtomicInteger nextId = null;
    private final Request.Builder data;
    private boolean deferred;
    private Drawable errorDrawable;
    private int errorResId;
    private int memoryPolicy;
    private int networkPolicy;
    private boolean noFade;
    private final Picasso picasso;
    private Drawable placeholderDrawable;
    private int placeholderResId;
    private boolean setPlaceholder;
    private Object tag;

    static {
        nextId = new AtomicInteger();
    }

    @VisibleForTesting
    RequestCreator() {
        this.setPlaceholder = true;
        this.data = new Request.Builder(null, 0, null);
    }

    RequestCreator(Picasso r2, Uri r3, int r4) {
        this.setPlaceholder = true;
        if (r2.shutdown == true) goto L7;
        this.picasso = r2;
        this.data = new Request.Builder(r3, r4, r2.defaultBitmapConfig);
        return;
    L7:
        throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
    }

    private Request createRequest(long r8) {
        int r0 = nextId.getAndIncrement();
        Request r1 = this.data.build();
        r1.id = r0;
        r1.started = r8;
        boolean r2 = this.picasso.loggingEnabled;
        if (r2 == false) goto L5;
        Utils.log("Main", "created", r1.plainId(), r1.toString());
    L5:
        Request r4 = this.picasso.transformRequest(r1);
        if (r4 == r1) goto L10;
        r4.id = r0;
        r4.started = r8;
        if (r2 == false) goto L10;
        Utils.log("Main", "changed", r4.logId(), "into " + r4);
    L10:
        return r4;
    }

    private Drawable getPlaceholderDrawable() {
        int r0 = this.placeholderResId;
        if (r0 == 0) goto L7;
        return this.picasso.context.getDrawable(r0);
    L7:
        return this.placeholderDrawable;
    }

    private void performRemoteViewInto(RemoteViewsAction r3) {
        if (MemoryPolicy.shouldReadFromMemoryCache(this.memoryPolicy) == false) goto L8;
        Bitmap r0 = this.picasso.quickMemoryCacheCheck(r3.getKey());
        if (r0 == null) goto L8;
        r3.complete(r0, Picasso.LoadedFrom.MEMORY);
        return;
    L8:
        int r1 = this.placeholderResId;
        if (r1 == 0) goto L11;
        r3.setImageResource(r1);
    L11:
        this.picasso.enqueueAndSubmit(r3);
    }

    public RequestCreator centerCrop() {
        this.data.centerCrop(17);
        return this;
    }

    public RequestCreator centerCrop(int r2) {
        this.data.centerCrop(r2);
        return this;
    }

    public RequestCreator centerInside() {
        this.data.centerInside();
        return this;
    }

    RequestCreator clearTag() {
        this.tag = null;
        return this;
    }

    public RequestCreator config(@NonNull Bitmap.Config r2) {
        this.data.config(r2);
        return this;
    }

    public RequestCreator error(@DrawableRes int r2) {
        if (r2 == 0) goto L10;
        if (this.errorDrawable != null) goto L8;
        this.errorResId = r2;
        return this;
    L8:
        throw new IllegalStateException("Error image already set.");
    L10:
        throw new IllegalArgumentException("Error image resource invalid.");
    }

    public RequestCreator error(@NonNull Drawable r2) {
        if (r2 == null) goto L10;
        if (this.errorResId != 0) goto L8;
        this.errorDrawable = r2;
        return this;
    L8:
        throw new IllegalStateException("Error image already set.");
    L10:
        throw new IllegalArgumentException("Error image may not be null.");
    }

    public void fetch() {
        fetch(null);
    }

    public void fetch(@Nullable Callback r13) {
        long r0 = System.nanoTime();
        if (this.deferred == true) goto L22;
        if (this.data.hasImage() == true) goto L7;
        return;
    L7:
        if (this.data.hasPriority() == true) goto L9;
        this.data.priority(Picasso.Priority.LOW);
    L9:
        Request r6 = createRequest(r0);
        String r10 = Utils.createKey(r6, new StringBuilder());
        if (MemoryPolicy.shouldReadFromMemoryCache(this.memoryPolicy) == true) goto L12;
    L19:
        this.picasso.submit(new FetchAction(this.picasso, r6, this.memoryPolicy, this.networkPolicy, this.tag, r10, r13));
        return;
    L12:
        if (this.picasso.quickMemoryCacheCheck(r10) == null) goto L19;
        if (this.picasso.loggingEnabled == false) goto L16;
        Utils.log("Main", "completed", r6.plainId(), "from " + Picasso.LoadedFrom.MEMORY);
    L16:
        if (r13 == null) goto L23;
        r13.onSuccess();
        return;
    L23:
        return;
    L22:
        throw new IllegalStateException("Fit cannot be used with fetch.");
    }

    public RequestCreator fit() {
        this.deferred = true;
        return this;
    }

    public Bitmap get() throws IOException {
        long r0 = System.nanoTime();
        Utils.checkNotMain();
        if (this.deferred == true) goto L11;
        if (this.data.hasImage() == true) goto L8;
        return null;
    L8:
        Request r3 = createRequest(r0);
        String r7 = Utils.createKey(r3, new StringBuilder());
        GetAction r1 = new GetAction(this.picasso, r3, this.memoryPolicy, this.networkPolicy, this.tag, r7);
        Picasso r2 = this.picasso;
        return BitmapHunter.forRequest(r2, r2.dispatcher, r2.cache, r2.stats, r1).hunt();
    L11:
        throw new IllegalStateException("Fit cannot be used with get.");
    }

    Object getTag() {
        return this.tag;
    }

    public void into(ImageView r2) {
        into(r2, null);
    }

    public void into(ImageView r16, Callback r17) {
        long r1 = System.nanoTime();
        Utils.checkMain();
        if (r16 == null) goto L42;
        if (this.data.hasImage() == true) goto L11;
        this.picasso.cancelRequest(r16);
        if (this.setPlaceholder == false) goto L43;
        PicassoDrawable.setPlaceholder(r16, getPlaceholderDrawable());
        return;
    L43:
        return;
    L11:
        if (this.deferred == true) goto L13;
    L26:
        Request r7 = createRequest(r1);
        String r9 = Utils.createKey(r7);
        if (MemoryPolicy.shouldReadFromMemoryCache(this.memoryPolicy) == false) goto L37;
        Bitmap r4 = this.picasso.quickMemoryCacheCheck(r9);
        if (r4 == null) goto L37;
        this.picasso.cancelRequest(r16);
        Picasso r2 = this.picasso;
        Context r3 = r2.context;
        Picasso.LoadedFrom r8 = Picasso.LoadedFrom.MEMORY;
        PicassoDrawable.setBitmap(r16, r3, r4, r8, this.noFade, r2.indicatorsEnabled);
        if (this.picasso.loggingEnabled == false) goto L33;
        Utils.log("Main", "completed", r7.plainId(), "from " + r8);
    L33:
        if (r17 == null) goto L44;
        r17.onSuccess();
        return;
    L44:
        return;
    L37:
        if (this.setPlaceholder == false) goto L39;
        PicassoDrawable.setPlaceholder(r16, getPlaceholderDrawable());
    L39:
        this.picasso.enqueueAndSubmit(new ImageViewAction(this.picasso, r16, r7, this.memoryPolicy, this.networkPolicy, this.errorResId, this.errorDrawable, r9, this.tag, r17, this.noFade));
        return;
    L13:
        if (this.data.hasSize() == true) goto L25;
        int r5 = r16.getWidth();
        int r6 = r16.getHeight();
        if (r5 == 0) goto L20;
        if (r6 == 0) goto L20;
        this.data.resize(r5, r6);
    L20:
        if (this.setPlaceholder == false) goto L22;
        PicassoDrawable.setPlaceholder(r16, getPlaceholderDrawable());
    L22:
        this.picasso.defer(r16, new DeferredRequestCreator(this, r16, r17));
        return;
    L25:
        throw new IllegalStateException("Fit cannot be used with resize.");
    L42:
        throw new IllegalArgumentException("Target must not be null.");
    }

    public void into(@NonNull RemoteViews r7, @IdRes int r8, int r9, @NonNull Notification r10) {
        into(r7, r8, r9, r10, null);
    }

    public void into(@NonNull RemoteViews r8, @IdRes int r9, int r10, @NonNull Notification r11, @Nullable String r12) {
        into(r8, r9, r10, r11, r12, null);
    }

    public void into(@NonNull RemoteViews r18, @IdRes int r19, int r20, @NonNull Notification r21, @Nullable String r22, Callback r23) {
        long r1 = System.nanoTime();
        if (r18 == null) goto L22;
        if (r21 == null) goto L20;
        if (this.deferred == true) goto L18;
        if (this.placeholderDrawable != null) goto L16;
        if (this.placeholderResId != 0) goto L16;
        if (this.errorDrawable != null) goto L16;
        Request r5 = createRequest(r1);
        String r13 = Utils.createKey(r5, new StringBuilder());
        performRemoteViewInto(new RemoteViewsAction.NotificationAction(this.picasso, r5, r18, r19, r20, r21, r22, this.memoryPolicy, this.networkPolicy, r13, this.tag, this.errorResId, r23));
        return;
    L16:
        throw new IllegalArgumentException("Cannot use placeholder or error drawables with remote views.");
    L18:
        throw new IllegalStateException("Fit cannot be used with RemoteViews.");
    L20:
        throw new IllegalArgumentException("Notification must not be null.");
    L22:
        throw new IllegalArgumentException("RemoteViews must not be null.");
    }

    public void into(@NonNull RemoteViews r2, @IdRes int r3, @NonNull int[] r4) {
        into(r2, r3, r4, null);
    }

    public void into(@NonNull RemoteViews r16, @IdRes int r17, @NonNull int[] r18, Callback r19) {
        long r1 = System.nanoTime();
        if (r16 == null) goto L22;
        if (r18 == null) goto L20;
        if (this.deferred == true) goto L18;
        if (this.placeholderDrawable != null) goto L16;
        if (this.placeholderResId != 0) goto L16;
        if (this.errorDrawable != null) goto L16;
        Request r5 = createRequest(r1);
        String r11 = Utils.createKey(r5, new StringBuilder());
        performRemoteViewInto(new RemoteViewsAction.AppWidgetAction(this.picasso, r5, r16, r17, r18, this.memoryPolicy, this.networkPolicy, r11, this.tag, this.errorResId, r19));
        return;
    L16:
        throw new IllegalArgumentException("Cannot use placeholder or error drawables with remote views.");
    L18:
        throw new IllegalStateException("Fit cannot be used with remote views.");
    L20:
        throw new IllegalArgumentException("appWidgetIds must not be null.");
    L22:
        throw new IllegalArgumentException("remoteViews must not be null.");
    }

    public void into(@NonNull Target r15) {
        long r0 = System.nanoTime();
        Utils.checkMain();
        if (r15 == null) goto L27;
        if (this.deferred == true) goto L25;
        Drawable r3 = null;
        if (this.data.hasImage() == true) goto L13;
        this.picasso.cancelRequest(r15);
        if (this.setPlaceholder == false) goto L11;
        r3 = getPlaceholderDrawable();
    L11:
        r15.onPrepareLoad(r3);
        return;
    L13:
        Request r7 = createRequest(r0);
        String r11 = Utils.createKey(r7);
        if (MemoryPolicy.shouldReadFromMemoryCache(this.memoryPolicy) == false) goto L20;
        Bitmap r1 = this.picasso.quickMemoryCacheCheck(r11);
        if (r1 == null) goto L20;
        this.picasso.cancelRequest(r15);
        r15.onBitmapLoaded(r1, Picasso.LoadedFrom.MEMORY);
        return;
    L20:
        if (this.setPlaceholder == false) goto L22;
        r3 = getPlaceholderDrawable();
    L22:
        r15.onPrepareLoad(r3);
        TargetAction r2 = new TargetAction(this.picasso, r15, r7, this.memoryPolicy, this.networkPolicy, this.errorDrawable, r11, this.tag, this.errorResId);
        this.picasso.enqueueAndSubmit(r2);
        return;
    L25:
        throw new IllegalStateException("Fit cannot be used with a Target.");
    L27:
        throw new IllegalArgumentException("Target must not be null.");
    }

    public RequestCreator memoryPolicy(@NonNull MemoryPolicy r5, @NonNull MemoryPolicy... r6) {
        if (r5 == null) goto L19;
        int r1 = this.memoryPolicy;
        this.memoryPolicy = r5.index | r1;
        if (r6 == null) goto L17;
        if (r6.length <= 0) goto L15;
        int r7 = r6.length;
        int r2 = 0;
    L9:
        if (r2 >= r7) goto L15;
        MemoryPolicy r3 = r6[r2];
        if (r3 == null) goto L14;
        int r4 = this.memoryPolicy;
        this.memoryPolicy = r3.index | r4;
        r2 = r2 + 1;
        goto L9
    L14:
        throw new IllegalArgumentException("Memory policy cannot be null.");
    L15:
        return this;
    L17:
        throw new IllegalArgumentException("Memory policy cannot be null.");
    L19:
        throw new IllegalArgumentException("Memory policy cannot be null.");
    }

    public RequestCreator networkPolicy(@NonNull NetworkPolicy r5, @NonNull NetworkPolicy... r6) {
        if (r5 == null) goto L19;
        int r1 = this.networkPolicy;
        this.networkPolicy = r5.index | r1;
        if (r6 == null) goto L17;
        if (r6.length <= 0) goto L15;
        int r7 = r6.length;
        int r2 = 0;
    L9:
        if (r2 >= r7) goto L15;
        NetworkPolicy r3 = r6[r2];
        if (r3 == null) goto L14;
        int r4 = this.networkPolicy;
        this.networkPolicy = r3.index | r4;
        r2 = r2 + 1;
        goto L9
    L14:
        throw new IllegalArgumentException("Network policy cannot be null.");
    L15:
        return this;
    L17:
        throw new IllegalArgumentException("Network policy cannot be null.");
    L19:
        throw new IllegalArgumentException("Network policy cannot be null.");
    }

    public RequestCreator noFade() {
        this.noFade = true;
        return this;
    }

    public RequestCreator noPlaceholder() {
        if (this.placeholderResId != 0) goto L11;
        if (this.placeholderDrawable != null) goto L9;
        this.setPlaceholder = false;
        return this;
    L9:
        throw new IllegalStateException("Placeholder image already set.");
    L11:
        throw new IllegalStateException("Placeholder resource already set.");
    }

    public RequestCreator onlyScaleDown() {
        this.data.onlyScaleDown();
        return this;
    }

    public RequestCreator placeholder(@DrawableRes int r2) {
        if (this.setPlaceholder == false) goto L14;
        if (r2 == 0) goto L12;
        if (this.placeholderDrawable != null) goto L10;
        this.placeholderResId = r2;
        return this;
    L10:
        throw new IllegalStateException("Placeholder image already set.");
    L12:
        throw new IllegalArgumentException("Placeholder image resource invalid.");
    L14:
        throw new IllegalStateException("Already explicitly declared as no placeholder.");
    }

    public RequestCreator placeholder(@NonNull Drawable r2) {
        if (this.setPlaceholder == false) goto L11;
        if (this.placeholderResId != 0) goto L9;
        this.placeholderDrawable = r2;
        return this;
    L9:
        throw new IllegalStateException("Placeholder image already set.");
    L11:
        throw new IllegalStateException("Already explicitly declared as no placeholder.");
    }

    public RequestCreator priority(@NonNull Picasso.Priority r2) {
        this.data.priority(r2);
        return this;
    }

    public RequestCreator purgeable() {
        this.data.purgeable();
        return this;
    }

    public RequestCreator resize(int r2, int r3) {
        this.data.resize(r2, r3);
        return this;
    }

    public RequestCreator resizeDimen(int r2, int r3) {
        Resources r0 = this.picasso.context.getResources();
        return resize(r0.getDimensionPixelSize(r2), r0.getDimensionPixelSize(r3));
    }

    public RequestCreator rotate(float r2) {
        this.data.rotate(r2);
        return this;
    }

    public RequestCreator rotate(float r2, float r3, float r4) {
        this.data.rotate(r2, r3, r4);
        return this;
    }

    public RequestCreator stableKey(@NonNull String r2) {
        this.data.stableKey(r2);
        return this;
    }

    public RequestCreator tag(@NonNull Object r2) {
        if (r2 == null) goto L10;
        if (this.tag != null) goto L8;
        this.tag = r2;
        return this;
    L8:
        throw new IllegalStateException("Tag already set.");
    L10:
        throw new IllegalArgumentException("Tag invalid.");
    }

    public RequestCreator transform(@NonNull Transformation r2) {
        this.data.transform(r2);
        return this;
    }

    public RequestCreator transform(@NonNull List<? extends Transformation> r2) {
        this.data.transform(r2);
        return this;
    }

    RequestCreator unfit() {
        this.deferred = false;
        return this;
    }
}
