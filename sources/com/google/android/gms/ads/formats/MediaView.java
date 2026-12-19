package com.google.android.gms.ads.formats;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.MediaContent;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class MediaView extends FrameLayout {
    private MediaContent zza;
    private ImageView.ScaleType zzb;

    public MediaView(@NonNull Context r1) {
        super(r1);
    }

    public MediaView(@NonNull Context r1, @NonNull AttributeSet r2) {
        super(r1, r2);
    }

    public MediaView(@NonNull Context r1, @NonNull AttributeSet r2, int r3) {
        super(r1, r2, r3);
    }

    @TargetApi(21)
    public MediaView(@NonNull Context r1, @NonNull AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
    }

    public void setImageScaleType(@NonNull ImageView.ScaleType r1) {
        this.zzb = r1;
    }

    public void setMediaContent(@NonNull MediaContent r1) {
        this.zza = r1;
    }
}
