package com.facebook.share.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class ShareCameraEffectContent extends ShareContent<ShareCameraEffectContent, a> {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ShareCameraEffectContent> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private CameraEffectArguments arguments;

    @Nullable
    private String effectId;

    @Nullable
    private CameraEffectTextures textures;

    @Metadata
    public static final class a extends ShareContent.a<ShareCameraEffectContent, a> {
    }

    @Metadata
    public static final class b implements Parcelable.Creator<ShareCameraEffectContent> {
        b() {
        }

        @NotNull
        public ShareCameraEffectContent a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new ShareCameraEffectContent(r2);
        }

        @NotNull
        public ShareCameraEffectContent[] b(int r1) {
            return new ShareCameraEffectContent[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareCameraEffectContent createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareCameraEffectContent[] newArray(int r1) {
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

    public ShareCameraEffectContent(@NotNull Parcel r2) {
        Intrinsics.checkNotNullParameter(r2, "parcel");
        super(r2);
        this.effectId = r2.readString();
        this.arguments = new CameraEffectArguments.a().c(r2).a();
        this.textures = new CameraEffectTextures.a().c(r2).a();
    }

    private ShareCameraEffectContent(a r1) {
        super(r1);
        throw null;
    }

    public /* synthetic */ ShareCameraEffectContent(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Nullable
    public final CameraEffectArguments getArguments() {
        return this.arguments;
    }

    @Nullable
    public final String getEffectId() {
        return this.effectId;
    }

    @Nullable
    public final CameraEffectTextures getTextures() {
        return this.textures;
    }

    @Override // com.facebook.share.model.ShareContent, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "out");
        super.writeToParcel(r2, r3);
        r2.writeString(this.effectId);
        r2.writeParcelable(this.arguments, 0);
        r2.writeParcelable(this.textures, 0);
    }
}
