package com.facebook.share.model;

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
public final class CameraEffectArguments implements ShareModel {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<CameraEffectArguments> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final Bundle params;

    @Metadata
    public static final class a {

        @NotNull
        private final Bundle a;

        public a() {
            this.a = new Bundle();
        }

        @NotNull
        public CameraEffectArguments a() {
            return new CameraEffectArguments(this, null);
        }

        @NotNull
        public final Bundle b() {
            return this.a;
        }

        @NotNull
        public final a c(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return d((CameraEffectArguments) r2.readParcelable(CameraEffectArguments.class.getClassLoader()));
        }

        @NotNull
        public a d(@Nullable CameraEffectArguments r2) {
            if (r2 == null) goto L4;
            this.a.putAll(CameraEffectArguments.access$getParams$p(r2));
        L4:
            return this;
        }
    }

    @Metadata
    public static final class b implements Parcelable.Creator<CameraEffectArguments> {
        b() {
        }

        @NotNull
        public CameraEffectArguments a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new CameraEffectArguments(r2);
        }

        @NotNull
        public CameraEffectArguments[] b(int r1) {
            return new CameraEffectArguments[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ CameraEffectArguments createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ CameraEffectArguments[] newArray(int r1) {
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

    public CameraEffectArguments(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        this.params = r2.readBundle(CameraEffectArguments.class.getClassLoader());
    }

    private CameraEffectArguments(a r1) {
        this.params = r1.b();
    }

    public /* synthetic */ CameraEffectArguments(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    public static final /* synthetic */ Bundle access$getParams$p(CameraEffectArguments r0) {
        return r0.params;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final Object get(@Nullable String r2) {
        Bundle r0 = this.params;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.get(r2);
    }

    @Nullable
    public final String getString(@Nullable String r2) {
        Bundle r0 = this.params;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getString(r2);
    }

    @Nullable
    public final String[] getStringArray(@Nullable String r2) {
        Bundle r0 = this.params;
        if (r0 != null) goto L6;
        return null;
    L6:
        return r0.getStringArray(r2);
    }

    @NotNull
    public final Set<String> keySet() {
        Bundle r0 = this.params;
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
        r1.writeBundle(this.params);
    }
}
