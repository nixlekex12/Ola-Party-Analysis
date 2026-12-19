package com.facebook.share.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class ShareMessengerURLActionButton extends ShareMessengerActionButton {

    @JvmField
    @NotNull
    public static final Parcelable.Creator<ShareMessengerURLActionButton> CREATOR = null;

    @NotNull
    public static final c Companion = null;

    @Nullable
    private final Uri fallbackUrl;
    private final boolean isMessengerExtensionURL;
    private final boolean shouldHideWebviewShareButton;

    @Nullable
    private final Uri url;

    @Nullable
    private final WebviewHeightRatio webviewHeightRatio;

    @Metadata
    public static final enum WebviewHeightRatio extends Enum<WebviewHeightRatio> {
        private static final /* synthetic */ WebviewHeightRatio[] $VALUES = null;
        public static final WebviewHeightRatio WebviewHeightRatioCompact = null;
        public static final WebviewHeightRatio WebviewHeightRatioFull = null;
        public static final WebviewHeightRatio WebviewHeightRatioTall = null;

        private static final /* synthetic */ WebviewHeightRatio[] $values() {
            return new WebviewHeightRatio[]{WebviewHeightRatioFull, WebviewHeightRatioTall, WebviewHeightRatioCompact};
        }

        static {
            WebviewHeightRatioFull = new WebviewHeightRatio("WebviewHeightRatioFull", 0);
            WebviewHeightRatioTall = new WebviewHeightRatio("WebviewHeightRatioTall", 1);
            WebviewHeightRatioCompact = new WebviewHeightRatio("WebviewHeightRatioCompact", 2);
            $VALUES = $values();
        }

        private WebviewHeightRatio(String r1, int r2) {
            super(r1, r2);
        }

        public static WebviewHeightRatio valueOf(String r1) {
            Intrinsics.checkNotNullParameter(r1, "value");
            return (WebviewHeightRatio) Enum.valueOf(WebviewHeightRatio.class, r1);
        }

        public static WebviewHeightRatio[] values() {
            WebviewHeightRatio[] r0 = $VALUES;
            return (WebviewHeightRatio[]) Arrays.copyOf(r0, r0.length);
        }
    }

    @Metadata
    public static final class a extends ShareMessengerActionButton.a<ShareMessengerURLActionButton, a> {
    }

    @Metadata
    public static final class b implements Parcelable.Creator<ShareMessengerURLActionButton> {
        b() {
        }

        @NotNull
        public ShareMessengerURLActionButton a(@NotNull Parcel r2) {
            Intrinsics.checkNotNullParameter(r2, "parcel");
            return new ShareMessengerURLActionButton(r2);
        }

        @NotNull
        public ShareMessengerURLActionButton[] b(int r1) {
            return new ShareMessengerURLActionButton[r1];
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareMessengerURLActionButton createFromParcel(Parcel r1) {
            return a(r1);
        }

        @Override // android.os.Parcelable.Creator
        public /* bridge */ /* synthetic */ ShareMessengerURLActionButton[] newArray(int r1) {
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

    public ShareMessengerURLActionButton(@NotNull Parcel r4) {
        Intrinsics.checkNotNullParameter(r4, "parcel");
        super(r4);
        this.url = (Uri) r4.readParcelable(Uri.class.getClassLoader());
        boolean r1 = true;
        if (r4.readByte() == 0) goto L5;
        boolean r0 = true;
    L6:
        this.isMessengerExtensionURL = r0;
        this.fallbackUrl = (Uri) r4.readParcelable(Uri.class.getClassLoader());
        this.webviewHeightRatio = (WebviewHeightRatio) r4.readSerializable();
        if (r4.readByte() != 0) goto L10;
        r1 = false;
    L10:
        this.shouldHideWebviewShareButton = r1;
        return;
    L5:
        r0 = false;
        goto L6
    }

    private ShareMessengerURLActionButton(a r1) {
        super(r1);
        throw null;
    }

    public /* synthetic */ ShareMessengerURLActionButton(a r1, DefaultConstructorMarker r2) {
        this(r1);
    }

    @Nullable
    public final Uri getFallbackUrl() {
        return this.fallbackUrl;
    }

    @Deprecated
    public final boolean getIsMessengerExtensionURL() {
        return this.isMessengerExtensionURL;
    }

    public final boolean getShouldHideWebviewShareButton() {
        return this.shouldHideWebviewShareButton;
    }

    @Nullable
    public final Uri getUrl() {
        return this.url;
    }

    @Nullable
    public final WebviewHeightRatio getWebviewHeightRatio() {
        return this.webviewHeightRatio;
    }

    public final boolean isMessengerExtensionURL() {
        return this.isMessengerExtensionURL;
    }

    @Override // com.facebook.share.model.ShareMessengerActionButton, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "dest");
        super.writeToParcel(r2, r3);
        r2.writeParcelable(this.url, 0);
        r2.writeByte(this.isMessengerExtensionURL ? 1 : 0);
        r2.writeParcelable(this.fallbackUrl, 0);
        r2.writeSerializable(this.webviewHeightRatio);
        r2.writeByte(this.isMessengerExtensionURL ? 1 : 0);
    }
}
