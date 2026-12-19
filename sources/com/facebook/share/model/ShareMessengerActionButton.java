package com.facebook.share.model;

import android.os.Parcel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public abstract class ShareMessengerActionButton implements ShareModel {

    @Nullable
    private final String title;

    @Metadata
    public static abstract class a<M extends ShareMessengerActionButton, B extends a<M, B>> {
        @Nullable
        public abstract String a();
    }

    public ShareMessengerActionButton(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        this.title = r2.readString();
    }

    protected ShareMessengerActionButton(@NotNull a<?, ?> r2) {
        Intrinsics.checkNotNullParameter(r2, "builder");
        this.title = r2.a();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r1, int r2) {
        Intrinsics.checkNotNullParameter(r1, "dest");
        r1.writeString(this.title);
    }
}
