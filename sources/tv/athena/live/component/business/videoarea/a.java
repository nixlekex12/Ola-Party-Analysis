package tv.athena.live.component.business.videoarea;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import tv.athena.live.api.videoarea.LivePublishPlayType;
import tv.athena.live.api.videoarea.VideoAreaComponentApi;
import tv.athena.live.api.videoarea.VideoPositionWrapper;

/* JADX INFO: loaded from: classes12.dex */
@Metadata
public final class a implements VideoAreaComponentApi {
    private final VideoAreaComponent a;

    public a(@NotNull VideoAreaComponent r2) {
        Intrinsics.g(r2, "mComponent");
        this.a = r2;
    }

    @Override // tv.athena.live.api.videoarea.VideoAreaComponentApi
    public void addMultiVideo(@NotNull String r2, @NotNull String r3, int r4) {
        Intrinsics.g(r2, "sid");
        Intrinsics.g(r3, "remoteUid");
        c r0 = this.a.f();
        if (r0 == null) goto L6;
        r0.startMultiRemotePreview(r2, r3, r4);
        return;
    }

    @Override // tv.athena.live.api.videoarea.VideoAreaComponentApi
    public void addVideo(@NotNull String r2, @NotNull String r3, @NotNull ViewGroup r4) {
        Intrinsics.g(r2, "sid");
        Intrinsics.g(r3, "remoteUid");
        Intrinsics.g(r4, "viewContainer");
        c r0 = this.a.f();
        if (r0 == null) goto L6;
        r0.k(r2, r3, r4);
        return;
    }

    @Override // tv.athena.live.api.videoarea.VideoAreaComponentApi, tv.athena.live.base.arch.b
    @NotNull
    public Class<? extends tv.athena.live.base.arch.b> getApiKey() {
        return VideoAreaComponentApi.class;
    }

    @Override // tv.athena.live.api.videoarea.VideoAreaComponentApi
    public void removeMultiVideo(@NotNull String r2, @NotNull String r3, int r4) {
        Intrinsics.g(r2, "sid");
        Intrinsics.g(r3, "remoteUid");
        c r0 = this.a.f();
        if (r0 == null) goto L6;
        r0.l(r2, r3, r4);
        return;
    }

    @Override // tv.athena.live.api.videoarea.VideoAreaComponentApi
    public void removeVideo(@NotNull String r2, @NotNull String r3) {
        Intrinsics.g(r2, "sid");
        Intrinsics.g(r3, "remoteUid");
        c r0 = this.a.f();
        if (r0 == null) goto L6;
        r0.m(r2, r3);
        return;
    }

    @Override // tv.athena.live.api.videoarea.VideoAreaComponentApi
    public void switchVideoContainer(@NotNull String r2, @NotNull String r3, @NotNull ViewGroup r4) {
        Intrinsics.g(r2, "sid");
        Intrinsics.g(r3, "remoteUid");
        Intrinsics.g(r4, "viewContainer");
        c r0 = this.a.f();
        if (r0 == null) goto L6;
        r0.n(r2, r3, r4);
        return;
    }

    @Override // tv.athena.live.api.videoarea.VideoAreaComponentApi
    public void updateMultiVideoViewLayoutParam(@NotNull ArrayList<VideoPositionWrapper> r2, @Nullable VideoPositionWrapper r3, @Nullable Bitmap r4, @Nullable ViewGroup r5) {
        Intrinsics.g(r2, "videoPositionWrappers");
        c r0 = this.a.f();
        if (r0 == null) goto L6;
        r0.updateMultiVideoViewLayoutParam(r2, r3, r4, r5);
        return;
    }

    @Override // tv.athena.live.api.videoarea.VideoAreaComponentApi
    public void updateVideoEncoderConfig(@NotNull LivePublishPlayType r2) {
        Intrinsics.g(r2, "livePublishPlayType");
        c r0 = this.a.f();
        if (r0 == null) goto L6;
        r0.updateVideoEncoderConfig(r2);
        return;
    }
}
