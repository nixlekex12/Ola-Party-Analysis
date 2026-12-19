package com.facebook.share.internal;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final enum ShareDialogFeature extends Enum<ShareDialogFeature> implements com.facebook.internal.f {
    private static final /* synthetic */ ShareDialogFeature[] $VALUES = null;
    public static final ShareDialogFeature HASHTAG = null;
    public static final ShareDialogFeature LINK_SHARE_QUOTES = null;
    public static final ShareDialogFeature MULTIMEDIA = null;
    public static final ShareDialogFeature PHOTOS = null;
    public static final ShareDialogFeature SHARE_DIALOG = null;
    public static final ShareDialogFeature VIDEO = null;
    private final int minVersion;

    private static final /* synthetic */ ShareDialogFeature[] $values() {
        return new ShareDialogFeature[]{SHARE_DIALOG, PHOTOS, VIDEO, MULTIMEDIA, HASHTAG, LINK_SHARE_QUOTES};
    }

    static {
        SHARE_DIALOG = new ShareDialogFeature("SHARE_DIALOG", 0, 20130618);
        PHOTOS = new ShareDialogFeature("PHOTOS", 1, 20140204);
        VIDEO = new ShareDialogFeature("VIDEO", 2, 20141028);
        MULTIMEDIA = new ShareDialogFeature("MULTIMEDIA", 3, 20160327);
        HASHTAG = new ShareDialogFeature("HASHTAG", 4, 20160327);
        LINK_SHARE_QUOTES = new ShareDialogFeature("LINK_SHARE_QUOTES", 5, 20160327);
        $VALUES = $values();
    }

    private ShareDialogFeature(String r1, int r2, int r3) {
        super(r1, r2);
        this.minVersion = r3;
    }

    public static ShareDialogFeature valueOf(String r1) {
        Intrinsics.checkNotNullParameter(r1, "value");
        return (ShareDialogFeature) Enum.valueOf(ShareDialogFeature.class, r1);
    }

    public static ShareDialogFeature[] values() {
        ShareDialogFeature[] r0 = $VALUES;
        return (ShareDialogFeature[]) Arrays.copyOf(r0, r0.length);
    }

    @Override // com.facebook.internal.f
    @NotNull
    public String getAction() {
        return "com.facebook.platform.action.request.FEED_DIALOG";
    }

    @Override // com.facebook.internal.f
    public int getMinVersion() {
        return this.minVersion;
    }
}
