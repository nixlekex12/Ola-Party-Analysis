package com.google.android.gms.ads.nativead;

import android.os.RemoteException;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.ads.internal.client.zzay;
import com.google.android.gms.ads.internal.util.client.zzm;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.internal.ads.zzbif;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeAdViewHolder {

    @NonNull
    public static final WeakHashMap zza = null;

    @NotOnlyInitialized
    private zzbif zzb;
    private WeakReference zzc;

    static {
        zza = new WeakHashMap();
    }

    public NativeAdViewHolder(@NonNull View r3, @NonNull Map<String, View> r4, @NonNull Map<String, View> r5) {
        Preconditions.checkNotNull(r3, "ContainerView must not be null");
        if ((r3 instanceof NativeAdView) == false) goto L6;
        zzm.zzg("The provided containerView is of type of NativeAdView, which cannot be usedwith NativeAdViewHolder.");
        return;
    L6:
        WeakHashMap r0 = zza;
        if (r0.get(r3) == null) goto L10;
        zzm.zzg("The provided containerView is already in use with another NativeAdViewHolder.");
        return;
    L10:
        r0.put(r3, this);
        this.zzc = new WeakReference(r3);
        HashMap r6 = zza(r4);
        HashMap r7 = zza(r5);
        this.zzb = zzay.zza().zzi(r3, r6, r7);
    }

    private static final HashMap zza(Map r1) {
        if (r1 != null) goto L6;
        return new HashMap();
    L6:
        return new HashMap(r1);
    }

    public final void setClickConfirmingView(@NonNull View r2) {
        this.zzb.zzb(ObjectWrapper.wrap(r2));     // Catch: RemoteException -> L4
        return;
    L4:
        e = move-exception;
        zzm.zzh("Unable to call setClickConfirmingView on delegate", e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.android.gms.dynamic.IObjectWrapper, java.lang.Object] */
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
    public void setNativeAd(@NonNull NativeAd r4) {
        ?? r5 = r4.zza();
        WeakReference r0 = this.zzc;
        if (r0 == null) goto L5;
        View r1 = (View) r0.get();
    L6:
        if (r1 != null) goto L9;
        zzm.zzj("NativeAdViewHolder.setNativeAd containerView doesn't exist, returning");
        return;
    L9:
        WeakHashMap r2 = zza;
        if (r2.containsKey(r1) == true) goto L12;
        r2.put(r1, this);
    L12:
        zzbif r3 = this.zzb;
        if (r3 == 0) goto L21;
        r3.zzc(r5);     // Catch: RemoteException -> L16
        return;
    L16:
        e = move-exception;
        zzm.zzh("Unable to call setNativeAd on delegate", e);
        return;
    L21:
        return;
    L5:
        r1 = null;
        goto L6
    }

    public void unregisterNativeAd() {
        zzbif r0 = this.zzb;
        if (r0 != null) goto L15;
    L8:
        WeakReference r1 = this.zzc;
        if (r1 == null) goto L11;
        View r2 = (View) r1.get();
    L12:
        if (r2 == null) goto L17;
        zza.remove(r2);
        return;
    L17:
        return;
    L11:
        r2 = null;
        goto L12
    L15:
        r0.zzd();     // Catch: RemoteException -> L6
    L6:
        e = move-exception;
        zzm.zzh("Unable to call unregisterNativeAd on delegate", e);
        goto L8
    }
}
