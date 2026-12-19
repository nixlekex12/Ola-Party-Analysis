package com.facebook.share.model;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.s0;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class CameraEffectTextures implements ShareModel {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<CameraEffectTextures> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final Bundle textures;

    @Metadata
    public static final class a {

        @NotNull
        private final Bundle a;

        public a() {
            this.a = new Bundle();
        }

        @NotNull
        public CameraEffectTextures a() {
            return new CameraEffectTextures(this, null);
        }

        @NotNull
        public final Bundle b() {
            return this.a;
        }

        @NotNull
        public final a c(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return d((CameraEffectTextures) r2.readParcelable(CameraEffectTextures.class.getClassLoader()));
        }

        @NotNull
        public a d(@Nullable CameraEffectTextures r2) {
            if (r2 == null) goto L4;
            this.a.putAll(CameraEffectTextures.access$getTextures$p(r2));
        L4:
            return this;
        }
    }

    @Metadata
    public static final class b implements Parcelable.Creator<CameraEffectTextures> {
        b() {
        }

        @NotNull
        public CameraEffectTextures a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new CameraEffectTextures(r2);
        }

        @NotNull
        public CameraEffectTextures[] b(int r1) {
            return new CameraEffectTextures[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ CameraEffectTextures createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ CameraEffectTextures[] newArray(int r1) {
            return b(r1);
        }
    }

    @Metadata
    public static final class c {
        private c() {
        }

        public /* synthetic */ c(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        Companion = new c(null);
        CREATOR = new b();
    }

    public CameraEffectTextures(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        this.textures = r2.readBundle(CameraEffectTextures.class.getClassLoader());
    }

    private CameraEffectTextures(a r1) {
        this.textures = r1.b();
    }

    public /* synthetic */ CameraEffectTextures(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ Bundle access$getTextures$p(CameraEffectTextures r0) {
        return r0.textures;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Object get(@Nullable String r2) {
        Bundle r0 = this.textures;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get(r2);
    }

    @Nullable
    public final Bitmap getTextureBitmap(@Nullable String r3) {
        Bundle r0 = this.textures;
        if (r0 != null) goto L5;
        Object r4 = null;
    L7:
        if ((r4 instanceof Bitmap) == true) goto L9;
        return null;
    L9:
        return (Bitmap) r4;
    L5:
        r4 = r0.get(r3);
        goto L7
    }

    @Nullable
    public final Uri getTextureUri(@Nullable String r3) {
        Bundle r0 = this.textures;
        if (r0 != null) goto L5;
        Object r4 = null;
    L7:
        if ((r4 instanceof Uri) == true) goto L9;
        return null;
    L9:
        return (Uri) r4;
    L5:
        r4 = r0.get(r3);
        goto L7
    }

    @NotNull
    public final Set<String> keySet() {
        Bundle r0 = this.textures;
        if (r0 != null) goto L5;
        Set<String> r1 = null;
    L6:
        if (r1 == null) goto L8;
        return r1;
    L8:
        return s0.d();
    L5:
        r1 = r0.keySet();
        goto L6
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "out");
        r1.writeBundle(this.textures);
    }
}
