package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class Request {
    private static final long TOO_LONG_LOG = 0;
    public final boolean centerCrop;
    public final int centerCropGravity;
    public final boolean centerInside;
    public final Bitmap.Config config;
    public final boolean hasRotationPivot;
    int id;
    int networkPolicy;
    public final boolean onlyScaleDown;
    public final Picasso.Priority priority;
    public final boolean purgeable;
    public final int resourceId;
    public final float rotationDegrees;
    public final float rotationPivotX;
    public final float rotationPivotY;
    public final String stableKey;
    long started;
    public final int targetHeight;
    public final int targetWidth;
    public final List<Transformation> transformations;
    public final Uri uri;

    /* JADX INFO: renamed from: com.squareup.picasso.Request$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder {
        private boolean centerCrop;
        private int centerCropGravity;
        private boolean centerInside;
        private Bitmap.Config config;
        private boolean hasRotationPivot;
        private boolean onlyScaleDown;
        private Picasso.Priority priority;
        private boolean purgeable;
        private int resourceId;
        private float rotationDegrees;
        private float rotationPivotX;
        private float rotationPivotY;
        private String stableKey;
        private int targetHeight;
        private int targetWidth;
        private List<Transformation> transformations;
        private Uri uri;

        public Builder(@DrawableRes int r1) {
            setResourceId(r1);
        }

        public Builder(@NonNull Uri r1) {
            setUri(r1);
        }

        Builder(Uri r1, int r2, Bitmap.Config r3) {
            this.uri = r1;
            this.resourceId = r2;
            this.config = r3;
        }

        private Builder(Request r3) {
            this.uri = r3.uri;
            this.resourceId = r3.resourceId;
            this.stableKey = r3.stableKey;
            this.targetWidth = r3.targetWidth;
            this.targetHeight = r3.targetHeight;
            this.centerCrop = r3.centerCrop;
            this.centerInside = r3.centerInside;
            this.centerCropGravity = r3.centerCropGravity;
            this.rotationDegrees = r3.rotationDegrees;
            this.rotationPivotX = r3.rotationPivotX;
            this.rotationPivotY = r3.rotationPivotY;
            this.hasRotationPivot = r3.hasRotationPivot;
            this.purgeable = r3.purgeable;
            this.onlyScaleDown = r3.onlyScaleDown;
            if (r3.transformations == null) goto L5;
            this.transformations = new ArrayList(r3.transformations);
        L5:
            this.config = r3.config;
            this.priority = r3.priority;
        }

        /* synthetic */ Builder(Request r1, AnonymousClass1 r2) {
            this(r1);
        }

        public Request build() {
            boolean r1 = this.centerInside;
            if (r1 == false) goto L10;
            if (this.centerCrop == false) goto L10;
            throw new IllegalStateException("Center crop and center inside can not be used together.");
        L10:
            if (this.centerCrop == true) goto L12;
        L18:
            if (r1 == false) goto L27;
            if (this.targetWidth != 0) goto L27;
            if (this.targetHeight != 0) goto L27;
            throw new IllegalStateException("Center inside requires calling resize with positive width and height.");
        L27:
            if (this.priority != null) goto L30;
            this.priority = Picasso.Priority.NORMAL;
        L30:
            return new Request(this.uri, this.resourceId, this.stableKey, this.transformations, this.targetWidth, this.targetHeight, this.centerCrop, this.centerInside, this.centerCropGravity, this.onlyScaleDown, this.rotationDegrees, this.rotationPivotX, this.rotationPivotY, this.hasRotationPivot, this.purgeable, this.config, this.priority, null);
        L12:
            if (this.targetWidth != 0) goto L18;
            if (this.targetHeight != 0) goto L18;
            throw new IllegalStateException("Center crop requires calling resize with positive width and height.");
        }

        public Builder centerCrop() {
            return centerCrop(17);
        }

        public Builder centerCrop(int r2) {
            if (this.centerInside == true) goto L7;
            this.centerCrop = true;
            this.centerCropGravity = r2;
            return this;
        L7:
            throw new IllegalStateException("Center crop can not be used after calling centerInside");
        }

        public Builder centerInside() {
            if (this.centerCrop == true) goto L7;
            this.centerInside = true;
            return this;
        L7:
            throw new IllegalStateException("Center inside can not be used after calling centerCrop");
        }

        public Builder clearCenterCrop() {
            this.centerCrop = false;
            this.centerCropGravity = 17;
            return this;
        }

        public Builder clearCenterInside() {
            this.centerInside = false;
            return this;
        }

        public Builder clearOnlyScaleDown() {
            this.onlyScaleDown = false;
            return this;
        }

        public Builder clearResize() {
            this.targetWidth = 0;
            this.targetHeight = 0;
            this.centerCrop = false;
            this.centerInside = false;
            return this;
        }

        public Builder clearRotation() {
            this.rotationDegrees = 0.0f;
            this.rotationPivotX = 0.0f;
            this.rotationPivotY = 0.0f;
            this.hasRotationPivot = false;
            return this;
        }

        public Builder config(@NonNull Bitmap.Config r2) {
            if (r2 == null) goto L6;
            this.config = r2;
            return this;
        L6:
            throw new IllegalArgumentException("config == null");
        }

        boolean hasImage() {
            if (this.uri == null) goto L5;
        L8:
            return true;
        L5:
            if (this.resourceId != 0) goto L8;
            return false;
        }

        boolean hasPriority() {
            if (this.priority == null) goto L5;
            return true;
        L5:
            return false;
        }

        boolean hasSize() {
            if (this.targetWidth == 0) goto L5;
        L8:
            return true;
        L5:
            if (this.targetHeight != 0) goto L8;
            return false;
        }

        public Builder onlyScaleDown() {
            if (this.targetHeight == 0) goto L5;
        L9:
            this.onlyScaleDown = true;
            return this;
        L5:
            if (this.targetWidth != 0) goto L9;
            throw new IllegalStateException("onlyScaleDown can not be applied without resize");
        }

        public Builder priority(@NonNull Picasso.Priority r2) {
            if (r2 == null) goto L10;
            if (this.priority != null) goto L8;
            this.priority = r2;
            return this;
        L8:
            throw new IllegalStateException("Priority already set.");
        L10:
            throw new IllegalArgumentException("Priority invalid.");
        }

        public Builder purgeable() {
            this.purgeable = true;
            return this;
        }

        public Builder resize(@Px int r1, @Px int r2) {
            if (r1 < 0) goto L14;
            if (r2 < 0) goto L12;
            if (r2 != 0) goto L9;
            if (r1 != 0) goto L9;
            throw new IllegalArgumentException("At least one dimension has to be positive number.");
        L9:
            this.targetWidth = r1;
            this.targetHeight = r2;
            return this;
        L12:
            throw new IllegalArgumentException("Height must be positive number or 0.");
        L14:
            throw new IllegalArgumentException("Width must be positive number or 0.");
        }

        public Builder rotate(float r1) {
            this.rotationDegrees = r1;
            return this;
        }

        public Builder rotate(float r1, float r2, float r3) {
            this.rotationDegrees = r1;
            this.rotationPivotX = r2;
            this.rotationPivotY = r3;
            this.hasRotationPivot = true;
            return this;
        }

        public Builder setResourceId(@DrawableRes int r2) {
            if (r2 == 0) goto L6;
            this.resourceId = r2;
            this.uri = null;
            return this;
        L6:
            throw new IllegalArgumentException("Image resource ID may not be 0.");
        }

        public Builder setUri(@NonNull Uri r2) {
            if (r2 == null) goto L6;
            this.uri = r2;
            this.resourceId = 0;
            return this;
        L6:
            throw new IllegalArgumentException("Image URI may not be null.");
        }

        public Builder stableKey(@Nullable String r1) {
            this.stableKey = r1;
            return this;
        }

        public Builder transform(@NonNull Transformation r3) {
            if (r3 == null) goto L13;
            if (r3.key() == null) goto L11;
            if (this.transformations != null) goto L8;
            this.transformations = new ArrayList(2);
        L8:
            this.transformations.add(r3);
            return this;
        L11:
            throw new IllegalArgumentException("Transformation key must not be null.");
        L13:
            throw new IllegalArgumentException("Transformation must not be null.");
        }

        public Builder transform(@NonNull List<? extends Transformation> r4) {
            if (r4 == null) goto L8;
            int r0 = 0;
            int r1 = r4.size();
        L4:
            if (r0 >= r1) goto L6;
            transform(r4.get(r0));
            r0 = r0 + 1;
            goto L4
        L6:
            return this;
        L8:
            throw new IllegalArgumentException("Transformation list must not be null.");
        }
    }

    static {
        TOO_LONG_LOG = TimeUnit.SECONDS.toNanos(5);
    }

    private Request(Uri r3, int r4, String r5, List<Transformation> r6, int r7, int r8, boolean r9, boolean r10, int r11, boolean r12, float r13, float r14, float r15, boolean r16, boolean r17, Bitmap.Config r18, Picasso.Priority r19) {
        this.uri = r3;
        this.resourceId = r4;
        this.stableKey = r5;
        if (r6 != null) goto L5;
        List<Transformation> r1 = null;
    L6:
        this.transformations = r1;
        this.targetWidth = r7;
        this.targetHeight = r8;
        this.centerCrop = r9;
        this.centerInside = r10;
        this.centerCropGravity = r11;
        this.onlyScaleDown = r12;
        this.rotationDegrees = r13;
        this.rotationPivotX = r14;
        this.rotationPivotY = r15;
        this.hasRotationPivot = r16;
        this.purgeable = r17;
        this.config = r18;
        this.priority = r19;
        return;
    L5:
        r1 = Collections.unmodifiableList(r6);
        goto L6
    }

    /* synthetic */ Request(Uri r1, int r2, String r3, List r4, int r5, int r6, boolean r7, boolean r8, int r9, boolean r10, float r11, float r12, float r13, boolean r14, boolean r15, Bitmap.Config r16, Picasso.Priority r17, AnonymousClass1 r18) {
        this(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17);
    }

    public Builder buildUpon() {
        return new Builder(this, null);
    }

    String getName() {
        Uri r0 = this.uri;
        if (r0 == null) goto L7;
        return String.valueOf(r0.getPath());
    L7:
        return Integer.toHexString(this.resourceId);
    }

    boolean hasCustomTransformations() {
        if (this.transformations == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean hasSize() {
        if (this.targetWidth == 0) goto L5;
    L8:
        return true;
    L5:
        if (this.targetHeight != 0) goto L8;
        return false;
    }

    String logId() {
        long r0 = System.nanoTime() - this.started;
        if (r0 <= TOO_LONG_LOG) goto L7;
        StringBuilder r2 = new StringBuilder();
        r2.append(plainId());
        r2.append('+');
        r2.append(TimeUnit.NANOSECONDS.toSeconds(r0));
        r2.append('s');
    L6:
        return r2.toString();
    L7:
        r2 = new StringBuilder();
        r2.append(plainId());
        r2.append('+');
        r2.append(TimeUnit.NANOSECONDS.toMillis(r0));
        r2.append("ms");
        goto L6
    }

    boolean needsMatrixTransform() {
        if (hasSize() == false) goto L5;
    L8:
        return true;
    L5:
        if (this.rotationDegrees != 0.0f) goto L8;
        return false;
    }

    boolean needsTransformation() {
        if (needsMatrixTransform() == false) goto L5;
    L8:
        return true;
    L5:
        if (hasCustomTransformations() == true) goto L8;
        return false;
    }

    String plainId() {
        return "[R" + this.id + ']';
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder("Request{");
        int r1 = this.resourceId;
        if (r1 <= 0) goto L5;
        r0.append(r1);
    L6:
        List<Transformation> r2 = this.transformations;
        if (r2 == null) goto L15;
        if (r2.isEmpty() == true) goto L15;
        Iterator<Transformation> r3 = this.transformations.iterator();
    L12:
        if (r3.hasNext() == false) goto L15;
        Transformation r4 = r3.next();
        r0.append(' ');
        r0.append(r4.key());
    L15:
        if (this.stableKey == null) goto L18;
        r0.append(" stableKey(");
        r0.append(this.stableKey);
        r0.append(')');
    L18:
        if (this.targetWidth <= 0) goto L21;
        r0.append(" resize(");
        r0.append(this.targetWidth);
        r0.append(',');
        r0.append(this.targetHeight);
        r0.append(')');
    L21:
        if (this.centerCrop == false) goto L24;
        r0.append(" centerCrop");
    L24:
        if (this.centerInside == false) goto L27;
        r0.append(" centerInside");
    L27:
        if (this.rotationDegrees == 0.0f) goto L33;
        r0.append(" rotation(");
        r0.append(this.rotationDegrees);
        if (this.hasRotationPivot == false) goto L31;
        r0.append(" @ ");
        r0.append(this.rotationPivotX);
        r0.append(',');
        r0.append(this.rotationPivotY);
    L31:
        r0.append(')');
    L33:
        if (this.purgeable == false) goto L36;
        r0.append(" purgeable");
    L36:
        if (this.config == null) goto L38;
        r0.append(' ');
        r0.append(this.config);
    L38:
        r0.append('}');
        return r0.toString();
    L5:
        r0.append(this.uri);
        goto L6
    }
}
