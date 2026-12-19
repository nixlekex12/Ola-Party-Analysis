package com.facebook.share.model;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import com.facebook.share.model.ShareMedia;
import com.facebook.share.model.ShareMedia.a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.r;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
@RestrictTo
public abstract class ShareMedia<M extends ShareMedia<M, B>, B extends a<M, B>> implements ShareModel {

    @NotNull
    private final Bundle params;

    @Metadata
    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type PHOTO = null;
        public static final Type VIDEO = null;

        private static final /* synthetic */ Type[] $values() {
            return new Type[]{PHOTO, VIDEO};
        }

        static {
            PHOTO = new Type("PHOTO", 0);
            VIDEO = new Type("VIDEO", 1);
            $VALUES = $values();
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            Type[] r0 = $VALUES;
            return (Type[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static abstract class a<M extends ShareMedia<M, B>, B extends a<M, B>> {

        @NotNull
        public static final C0335a b = null;

        @NotNull
        private Bundle a;

        /* JADX INFO: renamed from: com.facebook.share.model.ShareMedia$a$a, reason: collision with other inner class name */
        @Metadata
        public static final class C0335a {
            private C0335a() {
            }

            public /* synthetic */ C0335a(DefaultConstructorMarker r1) {
                this();
            }

            @JvmStatic
            @NotNull
            public final List<ShareMedia<?, ?>> a(@NotNull Parcel r6) {
                Intrinsics.checkNotNullParameter(r6, "parcel");
                Parcelable[] r7 = r6.readParcelableArray(ShareMedia.class.getClassLoader());
                if (r7 == null) goto L5;
                ArrayList r0 = new ArrayList();
                int r1 = r7.length;
                int r2 = 0;
            L7:
                if (r2 >= r1) goto L12;
                Parcelable r3 = r7[r2];
                if ((r3 instanceof ShareMedia) == false) goto L11;
                r0.add(r3);
            L11:
                r2 = r2 + 1;
                goto L7
            L12:
                return r0;
            L5:
                return r.m();
            }
        }

        static {
            b = new C0335a(null);
        }

        public a() {
            this.a = new Bundle();
        }

        @NotNull
        public final Bundle a() {
            return this.a;
        }

        @NotNull
        public B b(@Nullable M r1) {
            if (r1 != null) goto L5;
            return this;
        L5:
            return (B) c(ShareMedia.access$getParams$p(r1));
        }

        @Deprecated
        @NotNull
        public final B c(@NotNull Bundle r2) {
            Intrinsics.checkNotNullParameter(r2, "parameters");
            this.a.putAll(r2);
            return this;
        }
    }

    public ShareMedia(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        Bundle r3 = r2.readBundle(getClass().getClassLoader());
        if (r3 != null) goto L5;
        r3 = new Bundle();
    L5:
        this.params = r3;
    }

    protected ShareMedia(@NotNull a<M, B> r2) {
        Intrinsics.checkNotNullParameter(r2, "builder");
        this.params = new Bundle(r2.a());
    }

    public static final /* synthetic */ Bundle access$getParams$p(ShareMedia r0) {
        return r0.params;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @NotNull
    public abstract Type getMediaType();

    @Deprecated
    @NotNull
    public final Bundle getParameters() {
        return new Bundle(this.params);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "dest");
        r1.writeBundle(this.params);
    }
}
