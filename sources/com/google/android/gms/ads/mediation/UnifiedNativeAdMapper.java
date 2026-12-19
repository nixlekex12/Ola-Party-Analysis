package com.google.android.gms.ads.mediation;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.VideoController;
import com.google.android.gms.ads.formats.NativeAd;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class UnifiedNativeAdMapper {
    private String zza;
    private List zzb;
    private String zzc;
    private NativeAd.Image zzd;
    private String zze;
    private String zzf;
    private Double zzg;
    private String zzh;
    private String zzi;
    private VideoController zzj;
    private boolean zzk;
    private View zzl;
    private View zzm;
    private Object zzn;
    private Bundle zzo;
    private boolean zzp;
    private boolean zzq;
    private float zzr;

    public UnifiedNativeAdMapper() {
        this.zzo = new Bundle();
    }

    @NonNull
    public View getAdChoicesContent() {
        return this.zzl;
    }

    @NonNull
    public final String getAdvertiser() {
        return this.zzf;
    }

    @NonNull
    public final String getBody() {
        return this.zzc;
    }

    @NonNull
    public final String getCallToAction() {
        return this.zze;
    }

    public float getCurrentTime() {
        return 0.0f;
    }

    public float getDuration() {
        return 0.0f;
    }

    @NonNull
    public final Bundle getExtras() {
        return this.zzo;
    }

    @NonNull
    public final String getHeadline() {
        return this.zza;
    }

    @NonNull
    public final NativeAd.Image getIcon() {
        return this.zzd;
    }

    @NonNull
    public final List<NativeAd.Image> getImages() {
        return this.zzb;
    }

    public float getMediaContentAspectRatio() {
        return this.zzr;
    }

    public final boolean getOverrideClickHandling() {
        return this.zzq;
    }

    public final boolean getOverrideImpressionRecording() {
        return this.zzp;
    }

    @NonNull
    public final String getPrice() {
        return this.zzi;
    }

    @NonNull
    public final Double getStarRating() {
        return this.zzg;
    }

    @NonNull
    public final String getStore() {
        return this.zzh;
    }

    public void handleClick(@NonNull View r1) {
    }

    public boolean hasVideoContent() {
        return this.zzk;
    }

    public void recordImpression() {
    }

    public void setAdChoicesContent(@NonNull View r1) {
        this.zzl = r1;
    }

    public final void setAdvertiser(@NonNull String r1) {
        this.zzf = r1;
    }

    public final void setBody(@NonNull String r1) {
        this.zzc = r1;
    }

    public final void setCallToAction(@NonNull String r1) {
        this.zze = r1;
    }

    public final void setExtras(@NonNull Bundle r1) {
        this.zzo = r1;
    }

    public void setHasVideoContent(boolean r1) {
        this.zzk = r1;
    }

    public final void setHeadline(@NonNull String r1) {
        this.zza = r1;
    }

    public final void setIcon(@NonNull NativeAd.Image r1) {
        this.zzd = r1;
    }

    public final void setImages(@NonNull List<NativeAd.Image> r1) {
        this.zzb = r1;
    }

    public void setMediaContentAspectRatio(float r1) {
        this.zzr = r1;
    }

    public void setMediaView(@NonNull View r1) {
        this.zzm = r1;
    }

    public final void setOverrideClickHandling(boolean r1) {
        this.zzq = r1;
    }

    public final void setOverrideImpressionRecording(boolean r1) {
        this.zzp = r1;
    }

    public final void setPrice(@NonNull String r1) {
        this.zzi = r1;
    }

    public final void setStarRating(@NonNull Double r1) {
        this.zzg = r1;
    }

    public final void setStore(@NonNull String r1) {
        this.zzh = r1;
    }

    public void trackViews(@NonNull View r1, @NonNull Map<String, View> r2, @NonNull Map<String, View> r3) {
    }

    public void untrackView(@NonNull View r1) {
    }

    @NonNull
    public final View zza() {
        return this.zzm;
    }

    @NonNull
    public final VideoController zzb() {
        return this.zzj;
    }

    @NonNull
    public final Object zzc() {
        return this.zzn;
    }

    public final void zzd(@NonNull Object r1) {
        this.zzn = r1;
    }

    public final void zze(@NonNull VideoController r1) {
        this.zzj = r1;
    }
}
