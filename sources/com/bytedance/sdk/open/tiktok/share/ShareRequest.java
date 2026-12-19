package com.bytedance.sdk.open.tiktok.share;

import com.bytedance.sdk.open.tiktok.base.IMediaObject;
import com.bytedance.sdk.open.tiktok.base.ImageObject;
import com.bytedance.sdk.open.tiktok.base.MediaContent;
import com.bytedance.sdk.open.tiktok.base.VideoObject;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ShareRequest {
    private Share.Request shareRequest;

    /* JADX INFO: renamed from: com.bytedance.sdk.open.tiktok.share.ShareRequest$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$bytedance$sdk$open$tiktok$share$ShareRequest$MediaType = null;

        static {
            int[] r0 = new int[MediaType.values().length];
            $SwitchMap$com$bytedance$sdk$open$tiktok$share$ShareRequest$MediaType = r0;
            r0[MediaType.IMAGE.ordinal()] = 1;     // Catch: NoSuchFieldError -> L6
        L8:
            $SwitchMap$com$bytedance$sdk$open$tiktok$share$ShareRequest$MediaType[MediaType.VIDEO.ordinal()] = 2;     // Catch: NoSuchFieldError -> L7
            return;
        }
    }

    public static class Builder {
        private List<String> hashtags;
        private List<String> mediaPaths;
        private MediaType mediaType;

        private Builder() {
        }

        /* synthetic */ Builder(AnonymousClass1 r1) {
            this();
        }

        public ShareRequest build() {
            if (this.mediaType == null) goto L22;
            if (this.mediaPaths == null) goto L20;
            Share.Request r0 = new Share.Request();
            int r1 = AnonymousClass1.$SwitchMap$com$bytedance$sdk$open$tiktok$share$ShareRequest$MediaType[this.mediaType.ordinal()];
            if (r1 != 1) goto L9;
            ImageObject r2 = new ImageObject();
            r2.mImagePaths = new ArrayList(this.mediaPaths);
            IMediaObject r3 = r2;
        L14:
            MediaContent r4 = new MediaContent();
            r4.mMediaObject = r3;
            r0.mMediaContent = r4;
            if (this.hashtags == null) goto L18;
            r0.mHashTagList = new ArrayList(this.hashtags);
        L18:
            return new ShareRequest(r0, null);
        L9:
            if (r1 != 2) goto L12;
            VideoObject r5 = new VideoObject();
            r5.mVideoPaths = new ArrayList(this.mediaPaths);
            r3 = r5;
            goto L14
        L12:
            throw new IllegalStateException("Unsupported media type");
        L20:
            throw new IllegalStateException("Share request must specify media paths");
        L22:
            throw new IllegalStateException("Share request must specify media type");
        }

        public Builder hashtags(List<String> r1) {
            this.hashtags = r1;
            return this;
        }

        public Builder mediaPaths(List<String> r1) {
            this.mediaPaths = r1;
            return this;
        }

        public Builder mediaType(MediaType r1) {
            this.mediaType = r1;
            return this;
        }
    }

    public static final enum MediaType extends Enum<MediaType> {
        private static final /* synthetic */ MediaType[] $VALUES = null;
        public static final MediaType IMAGE = null;
        public static final MediaType VIDEO = null;

        static {
            MediaType r0 = new MediaType("IMAGE", 0);
            IMAGE = r0;
            MediaType r1 = new MediaType("VIDEO", 1);
            VIDEO = r1;
            $VALUES = new MediaType[]{r0, r1};
        }

        private MediaType(String r1, int r2) {
            super(r1, r2);
        }

        public static MediaType valueOf(String r1) {
            return (MediaType) Enum.valueOf(MediaType.class, r1);
        }

        public static MediaType[] values() {
            return (MediaType[]) $VALUES.clone();
        }
    }

    private ShareRequest(Share.Request r1) {
        this.shareRequest = r1;
    }

    /* synthetic */ ShareRequest(Share.Request r1, AnonymousClass1 r2) {
        this(r1);
    }

    public static Builder builder() {
        return new Builder(null);
    }

    public Share.Request getShareRequest() {
        return this.shareRequest;
    }
}
