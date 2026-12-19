package com.google.android.gms.ads.nativead;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.RemoteException;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.MediaContent;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.client.zzba;
import com.google.android.gms.ads.internal.client.zzep;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbeg;
import com.google.android.gms.internal.ads.zzbep;
import com.google.android.gms.internal.ads.zzbhz;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeAdView extends FrameLayout {

    @NotOnlyInitialized
    private final FrameLayout zza;

    @Nullable
    @NotOnlyInitialized
    private final zzbhz zzb;

    public NativeAdView(@NonNull Context r1) {
        super(r1);
        this.zza = zzd(r1);
        this.zzb = zze();
    }

    public NativeAdView(@NonNull Context r1, @NonNull AttributeSet r2) {
        super(r1, r2);
        this.zza = zzd(r1);
        this.zzb = zze();
    }

    public NativeAdView(@NonNull Context r1, @NonNull AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.zza = zzd(r1);
        this.zzb = zze();
    }

    @TargetApi(21)
    public NativeAdView(@NonNull Context r1, @NonNull AttributeSet r2, int r3, int r4) {
        super(r1, r2, r3, r4);
        this.zza = zzd(r1);
        this.zzb = zze();
    }

    private final FrameLayout zzd(Context r3) {
        FrameLayout r0 = new FrameLayout(r3);
        r0.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(r0);
        return r0;
    }

    @Nullable
    @RequiresNonNull
    private final zzbhz zze() {
        if (isInEditMode() == false) goto L6;
        return null;
    L6:
        FrameLayout r0 = this.zza;
        return zzay.zza().zzh(r0.getContext(), this, r0);
    }

    private final void zzf(String r2, @Nullable View r3) {
        zzbhz r0 = this.zzb;
        if (r0 != null) goto L10;
        return;
    L10:
        r0.zzdv(r2, ObjectWrapper.wrap(r3));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        zzm.zzh("Unable to call setAssetView on delegate", e);
    }

    @Override // android.view.ViewGroup
    public final void addView(@NonNull View r1, int r2, @NonNull ViewGroup.LayoutParams r3) {
        super.addView(r1, r2, r3);
        super.bringChildToFront(this.zza);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void bringChildToFront(@NonNull View r2) {
        super.bringChildToFront(r2);
        FrameLayout r0 = this.zza;
        if (r0 == r2) goto L6;
        super.bringChildToFront(r0);
        return;
    }

    public void destroy() {
        zzbhz r0 = this.zzb;
        if (r0 != null) goto L10;
        return;
    L10:
        r0.zzc();     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        zzm.zzh("Unable to destroy native ad view", e);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(@NonNull MotionEvent r3) {
        if (this.zzb == null) goto L11;
        zzbeg r0 = zzbep.zzlA;
        if (((Boolean) zzba.zzc().zza(r0)).booleanValue() == false) goto L11;
        this.zzb.zzd(ObjectWrapper.wrap(r3));     // Catch: RemoteException -> L8
    L8:
        e = move-exception;
        zzm.zzh("Unable to call handleTouchEvent on delegate", e);
    L11:
        return super.dispatchTouchEvent(r3);
    }

    @Nullable
    public AdChoicesView getAdChoicesView() {
        View r0 = zza("3011");
        if ((r0 instanceof AdChoicesView) == true) goto L5;
        return null;
    L5:
        return (AdChoicesView) r0;
    }

    @Nullable
    public final View getAdvertiserView() {
        return zza("3005");
    }

    @Nullable
    public final View getBodyView() {
        return zza("3004");
    }

    @Nullable
    public final View getCallToActionView() {
        return zza("3002");
    }

    @Nullable
    public final View getHeadlineView() {
        return zza("3001");
    }

    @Nullable
    public final View getIconView() {
        return zza("3003");
    }

    @Nullable
    public final View getImageView() {
        return zza("3008");
    }

    @Nullable
    public final MediaView getMediaView() {
        View r0 = zza("3010");
        if ((r0 instanceof MediaView) == true) goto L5;
        if (r0 == null) goto L10;
        zzm.zze("View is not an instance of MediaView");
        return null;
    L10:
        return null;
    L5:
        return (MediaView) r0;
    }

    @Nullable
    public final View getPriceView() {
        return zza("3007");
    }

    @Nullable
    public final View getStarRatingView() {
        return zza("3009");
    }

    @Nullable
    public final View getStoreView() {
        return zza("3006");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(@NonNull View r2, int r3) {
        super.onVisibilityChanged(r2, r3);
        zzbhz r0 = this.zzb;
        if (r0 != null) goto L10;
        return;
    L10:
        r0.zze(ObjectWrapper.wrap(r2), r3);     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        zzm.zzh("Unable to call onVisibilityChanged on delegate", e);
    }

    @Override // android.view.ViewGroup
    public final void removeAllViews() {
        super.removeAllViews();
        super.addView(this.zza);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(@NonNull View r2) {
        if (this.zza != r2) goto L5;
        return;
    L5:
        super.removeView(r2);
    }

    public void setAdChoicesView(@Nullable AdChoicesView r2) {
        zzf("3011", r2);
    }

    public final void setAdvertiserView(@Nullable View r2) {
        zzf("3005", r2);
    }

    public final void setBodyView(@Nullable View r2) {
        zzf("3004", r2);
    }

    public final void setCallToActionView(@Nullable View r2) {
        zzf("3002", r2);
    }

    public final void setClickConfirmingView(@Nullable View r2) {
        zzbhz r0 = this.zzb;
        if (r0 != null) goto L10;
        return;
    L10:
        r0.zzdw(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        zzm.zzh("Unable to call setClickConfirmingView on delegate", e);
    }

    public final void setHeadlineView(@Nullable View r2) {
        zzf("3001", r2);
    }

    public final void setIconView(@Nullable View r2) {
        zzf("3003", r2);
    }

    public final void setImageView(@Nullable View r2) {
        zzf("3008", r2);
    }

    public final void setMediaView(@Nullable MediaView r2) {
        zzf("3010", r2);
        if (r2 != null) goto L5;
        return;
    L5:
        r2.zza(new zzb(this));
        r2.zzb(new zzc(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.android.gms.dynamic.IObjectWrapper, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void setNativeAd(@NonNull NativeAd r2) {
        zzbhz r0 = this.zzb;
        if (r0 != 0) goto L10;
        return;
    L10:
        r0.zzdz(r2.zza());     // Catch: RemoteException -> L7
        return;
    L7:
        e = move-exception;
        zzm.zzh("Unable to call setNativeAd on delegate", e);
    }

    public final void setPriceView(@Nullable View r2) {
        zzf("3007", r2);
    }

    public final void setStarRatingView(@Nullable View r2) {
        zzf("3009", r2);
    }

    public final void setStoreView(@Nullable View r2) {
        zzf("3006", r2);
    }

    @Nullable
    protected final View zza(@NonNull String r3) {
        zzbhz r0 = this.zzb;
        if (r0 != null) goto L11;
    L10:
        return null;
    L11:
        IObjectWrapper r4 = r0.zzb(r3);     // Catch: RemoteException -> L8
        if (r4 == null) goto L10;
        return (View) ObjectWrapper.unwrap(r4);
    L8:
        e = move-exception;
        zzm.zzh("Unable to call getAssetView on delegate", e);
        goto L10
    }

    final /* synthetic */ void zzb(MediaContent r3) {
        zzbhz r0 = this.zzb;
        if (r0 != null) goto L17;
        return;
    L17:
    L14:
        e = move-exception;
        zzm.zzh("Unable to call setMediaContent on delegate", e);
        return;
    L6:
        if ((r3 instanceof zzep) == false) goto L9;
        r0.zzdx(((zzep) r3).zzc());     // Catch: RemoteException -> L14
        return;
    L9:
        if (r3 != null) goto L12;
        r0.zzdx(null);     // Catch: RemoteException -> L14
        return;
    L12:
        zzm.zze("Use MediaContent provided by NativeAd.getMediaContent");     // Catch: RemoteException -> L14
    }

    final /* synthetic */ void zzc(ImageView.ScaleType r2) {
        zzbhz r0 = this.zzb;
        if (r0 == null) goto L14;
        if (r2 == null) goto L13;
        r0.zzdy(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L8
        return;
    L8:
        e = move-exception;
        zzm.zzh("Unable to call setMediaViewImageScaleType on delegate", e);
        return;
    L13:
        return;
    }
}
