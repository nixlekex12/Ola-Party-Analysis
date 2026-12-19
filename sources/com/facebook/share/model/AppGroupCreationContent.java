package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class AppGroupCreationContent implements ShareModel {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<AppGroupCreationContent> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final AppGroupPrivacy appGroupPrivacy;

    @Nullable
    private final String description;

    @Nullable
    private final String name;

    @Metadata
    public static final enum AppGroupPrivacy extends Enum<AppGroupPrivacy> {
        private static final /* synthetic */ AppGroupPrivacy[] $VALUES = null;
        public static final AppGroupPrivacy Closed = null;
        public static final AppGroupPrivacy Open = null;

        private static final /* synthetic */ AppGroupPrivacy[] $values() {
            return new AppGroupPrivacy[]{Open, Closed};
        }

        static {
            Open = new AppGroupPrivacy("Open", 0);
            Closed = new AppGroupPrivacy("Closed", 1);
            $VALUES = $values();
        }

        private AppGroupPrivacy(String r1, int r2) {
            super(r1, r2);
        }

        public static AppGroupPrivacy valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (AppGroupPrivacy) Enum.valueOf(AppGroupPrivacy.class, r1);
        }

        public static AppGroupPrivacy[] values() {
            AppGroupPrivacy[] r0 = $VALUES;
            return (AppGroupPrivacy[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final class a {
    }

    @Metadata
    public static final class b implements Parcelable.Creator<AppGroupCreationContent> {
        b() {
        }

        @Nullable
        public AppGroupCreationContent a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new AppGroupCreationContent(r2);
        }

        @NotNull
        public AppGroupCreationContent[] b(int r1) {
            return new AppGroupCreationContent[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ AppGroupCreationContent createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ AppGroupCreationContent[] newArray(int r1) {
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

    public AppGroupCreationContent(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        this.name = r2.readString();
        this.description = r2.readString();
        this.appGroupPrivacy = (AppGroupPrivacy) r2.readSerializable();
    }

    private AppGroupCreationContent(a r1) {
        throw null;
    }

    public /* synthetic */ AppGroupCreationContent(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final AppGroupPrivacy getAppGroupPrivacy() {
        return this.appGroupPrivacy;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "out");
        r1.writeString(this.name);
        r1.writeString(this.description);
        r1.writeSerializable(this.appGroupPrivacy);
    }
}
