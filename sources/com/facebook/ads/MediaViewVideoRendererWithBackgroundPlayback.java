package com.facebook.ads;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.Keep;
import com.facebook.ads.internal.api.DefaultMediaViewVideoRendererApi;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class MediaViewVideoRendererWithBackgroundPlayback extends MediaViewVideoRenderer {
    private DefaultMediaViewVideoRendererApi mDefaultMediaViewVideoRendererApi;

    public MediaViewVideoRendererWithBackgroundPlayback(Context r1) {
        super(r1);
        initialize(r1);
    }

    public MediaViewVideoRendererWithBackgroundPlayback(Context r1, AttributeSet r2) {
        super(r1, r2);
        initialize(r1);
    }

    public MediaViewVideoRendererWithBackgroundPlayback(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        initialize(r1);
    }

    @TargetApi(21)
    public MediaViewVideoRendererWithBackgroundPlayback(Context r1, AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
        initialize(r1);
    }

    private void initialize(Context r4) {
        DefaultMediaViewVideoRendererApi r0 = DynamicLoaderFactory.makeLoader(r4).createDefaultMediaViewVideoRendererApi();
        this.mDefaultMediaViewVideoRendererApi = r0;
        r0.initialize(r4, this, getMediaViewVideoRendererApi(), 1);
    }

    @Override // com.facebook.ads.MediaViewVideoRenderer
    public void onPrepared() {
        super.onPrepared();
        this.mDefaultMediaViewVideoRendererApi.onPrepared();
    }

    @Override // com.facebook.ads.MediaViewVideoRenderer
    public boolean shouldAllowBackgroundPlayback() {
        return true;
    }
}
