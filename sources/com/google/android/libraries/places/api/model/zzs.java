package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzs extends Place.Builder {
    private Place.BooleanPlaceAttributeValue zzA;
    private Place.BooleanPlaceAttributeValue zzB;
    private Place.BooleanPlaceAttributeValue zzC;
    private List zzD;
    private Integer zzE;
    private Integer zzF;
    private LatLngBounds zzG;
    private Uri zzH;
    private Place.BooleanPlaceAttributeValue zzI;
    private String zza;
    private AddressComponents zzb;
    private List zzc;
    private Place.BusinessStatus zzd;
    private Place.BooleanPlaceAttributeValue zze;
    private OpeningHours zzf;
    private Place.BooleanPlaceAttributeValue zzg;
    private Place.BooleanPlaceAttributeValue zzh;
    private Integer zzi;
    private String zzj;
    private String zzk;
    private LatLng zzl;
    private String zzm;
    private OpeningHours zzn;
    private String zzo;
    private List zzp;
    private PlusCode zzq;
    private Integer zzr;
    private Double zzs;
    private Place.BooleanPlaceAttributeValue zzt;
    private List zzu;
    private Place.BooleanPlaceAttributeValue zzv;
    private Place.BooleanPlaceAttributeValue zzw;
    private Place.BooleanPlaceAttributeValue zzx;
    private Place.BooleanPlaceAttributeValue zzy;
    private Place.BooleanPlaceAttributeValue zzz;

    zzs() {
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final String getAddress() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final AddressComponents getAddressComponents() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final List<String> getAttributions() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final Place.BusinessStatus getBusinessStatus() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getCurbsidePickup() {
        Place.BooleanPlaceAttributeValue r0 = this.zze;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"curbsidePickup\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final OpeningHours getCurrentOpeningHours() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getDelivery() {
        Place.BooleanPlaceAttributeValue r0 = this.zzg;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"delivery\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getDineIn() {
        Place.BooleanPlaceAttributeValue r0 = this.zzh;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"dineIn\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final Integer getIconBackgroundColor() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final String getIconUrl() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final String getId() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final LatLng getLatLng() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final String getName() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final OpeningHours getOpeningHours() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final String getPhoneNumber() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final List<PhotoMetadata> getPhotoMetadatas() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final PlusCode getPlusCode() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final Integer getPriceLevel() {
        return this.zzr;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final Double getRating() {
        return this.zzs;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getReservable() {
        Place.BooleanPlaceAttributeValue r0 = this.zzt;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"reservable\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final List<OpeningHours> getSecondaryOpeningHours() {
        return this.zzu;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesBeer() {
        Place.BooleanPlaceAttributeValue r0 = this.zzv;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"servesBeer\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesBreakfast() {
        Place.BooleanPlaceAttributeValue r0 = this.zzw;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"servesBreakfast\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesBrunch() {
        Place.BooleanPlaceAttributeValue r0 = this.zzx;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"servesBrunch\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesDinner() {
        Place.BooleanPlaceAttributeValue r0 = this.zzy;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"servesDinner\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesLunch() {
        Place.BooleanPlaceAttributeValue r0 = this.zzz;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"servesLunch\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesVegetarianFood() {
        Place.BooleanPlaceAttributeValue r0 = this.zzA;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"servesVegetarianFood\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getServesWine() {
        Place.BooleanPlaceAttributeValue r0 = this.zzB;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"servesWine\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getTakeout() {
        Place.BooleanPlaceAttributeValue r0 = this.zzC;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"takeout\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final List<Place.Type> getTypes() {
        return this.zzD;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final Integer getUserRatingsTotal() {
        return this.zzE;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final Integer getUtcOffsetMinutes() {
        return this.zzF;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final LatLngBounds getViewport() {
        return this.zzG;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    @Nullable
    public final Uri getWebsiteUri() {
        return this.zzH;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.BooleanPlaceAttributeValue getWheelchairAccessibleEntrance() {
        Place.BooleanPlaceAttributeValue r0 = this.zzI;
        if (r0 == null) goto L6;
        return r0;
    L6:
        throw new IllegalStateException("Property \"wheelchairAccessibleEntrance\" has not been set");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setAddress(@Nullable String r1) {
        this.zza = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setAddressComponents(@Nullable AddressComponents r1) {
        this.zzb = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setAttributions(@Nullable List<String> r1) {
        this.zzc = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setBusinessStatus(@Nullable Place.BusinessStatus r1) {
        this.zzd = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setCurbsidePickup(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zze = r2;
        return this;
    L6:
        throw new NullPointerException("Null curbsidePickup");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setCurrentOpeningHours(@Nullable OpeningHours r1) {
        this.zzf = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setDelivery(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zzg = r2;
        return this;
    L6:
        throw new NullPointerException("Null delivery");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setDineIn(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zzh = r2;
        return this;
    L6:
        throw new NullPointerException("Null dineIn");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setIconBackgroundColor(@Nullable Integer r1) {
        this.zzi = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setIconUrl(@Nullable String r1) {
        this.zzj = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setId(@Nullable String r1) {
        this.zzk = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setLatLng(@Nullable LatLng r1) {
        this.zzl = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setName(@Nullable String r1) {
        this.zzm = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setOpeningHours(@Nullable OpeningHours r1) {
        this.zzn = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPhoneNumber(@Nullable String r1) {
        this.zzo = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPhotoMetadatas(@Nullable List<PhotoMetadata> r1) {
        this.zzp = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPlusCode(@Nullable PlusCode r1) {
        this.zzq = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setPriceLevel(@Nullable Integer r1) {
        this.zzr = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setRating(@Nullable Double r1) {
        this.zzs = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setReservable(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zzt = r2;
        return this;
    L6:
        throw new NullPointerException("Null reservable");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setSecondaryOpeningHours(@Nullable List<OpeningHours> r1) {
        this.zzu = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesBeer(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zzv = r2;
        return this;
    L6:
        throw new NullPointerException("Null servesBeer");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesBreakfast(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zzw = r2;
        return this;
    L6:
        throw new NullPointerException("Null servesBreakfast");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesBrunch(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zzx = r2;
        return this;
    L6:
        throw new NullPointerException("Null servesBrunch");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesDinner(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zzy = r2;
        return this;
    L6:
        throw new NullPointerException("Null servesDinner");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesLunch(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zzz = r2;
        return this;
    L6:
        throw new NullPointerException("Null servesLunch");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesVegetarianFood(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zzA = r2;
        return this;
    L6:
        throw new NullPointerException("Null servesVegetarianFood");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setServesWine(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zzB = r2;
        return this;
    L6:
        throw new NullPointerException("Null servesWine");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setTakeout(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zzC = r2;
        return this;
    L6:
        throw new NullPointerException("Null takeout");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setTypes(@Nullable List<Place.Type> r1) {
        this.zzD = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setUserRatingsTotal(@Nullable Integer r1) {
        this.zzE = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setUtcOffsetMinutes(@Nullable Integer r1) {
        this.zzF = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setViewport(@Nullable LatLngBounds r1) {
        this.zzG = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setWebsiteUri(@Nullable Uri r1) {
        this.zzH = r1;
        return this;
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    public final Place.Builder setWheelchairAccessibleEntrance(Place.BooleanPlaceAttributeValue r2) {
        if (r2 == null) goto L6;
        this.zzI = r2;
        return this;
    L6:
        throw new NullPointerException("Null wheelchairAccessibleEntrance");
    }

    @Override // com.google.android.libraries.places.api.model.Place.Builder
    final Place zza() {
        Place.BooleanPlaceAttributeValue r6 = this.zze;
        if (r6 == null) goto L31;
        Place.BooleanPlaceAttributeValue r8 = this.zzg;
        if (r8 == null) goto L31;
        Place.BooleanPlaceAttributeValue r9 = this.zzh;
        if (r9 == null) goto L31;
        Place.BooleanPlaceAttributeValue r15 = this.zzt;
        if (r15 == null) goto L31;
        Place.BooleanPlaceAttributeValue r14 = this.zzv;
        if (r14 == null) goto L31;
        Place.BooleanPlaceAttributeValue r13 = this.zzw;
        if (r13 == null) goto L31;
        Place.BooleanPlaceAttributeValue r12 = this.zzx;
        if (r12 == null) goto L31;
        Place.BooleanPlaceAttributeValue r11 = this.zzy;
        if (r11 == null) goto L31;
        Place.BooleanPlaceAttributeValue r10 = this.zzz;
        if (r10 == null) goto L31;
        Place.BooleanPlaceAttributeValue r7 = this.zzA;
        if (r7 == null) goto L31;
        Place.BooleanPlaceAttributeValue r5 = this.zzB;
        if (r5 == null) goto L31;
        Place.BooleanPlaceAttributeValue r4 = this.zzC;
        if (r4 == null) goto L31;
        Place.BooleanPlaceAttributeValue r3 = this.zzI;
        if (r3 == null) goto L31;
        return new zzay(this.zza, this.zzb, this.zzc, this.zzd, r6, this.zzf, r8, r9, this.zzi, this.zzj, this.zzk, this.zzl, this.zzm, this.zzn, this.zzo, this.zzp, this.zzq, this.zzr, this.zzs, r15, this.zzu, r14, r13, r12, r11, r10, r7, r5, r4, this.zzD, this.zzE, this.zzF, this.zzG, this.zzH, r3);
    L31:
        StringBuilder r1 = new StringBuilder();
        if (this.zze != null) goto L35;
        r1.append(" curbsidePickup");
    L35:
        if (this.zzg != null) goto L38;
        r1.append(" delivery");
    L38:
        if (this.zzh != null) goto L41;
        r1.append(" dineIn");
    L41:
        if (this.zzt != null) goto L44;
        r1.append(" reservable");
    L44:
        if (this.zzv != null) goto L47;
        r1.append(" servesBeer");
    L47:
        if (this.zzw != null) goto L50;
        r1.append(" servesBreakfast");
    L50:
        if (this.zzx != null) goto L53;
        r1.append(" servesBrunch");
    L53:
        if (this.zzy != null) goto L56;
        r1.append(" servesDinner");
    L56:
        if (this.zzz != null) goto L59;
        r1.append(" servesLunch");
    L59:
        if (this.zzA != null) goto L62;
        r1.append(" servesVegetarianFood");
    L62:
        if (this.zzB != null) goto L65;
        r1.append(" servesWine");
    L65:
        if (this.zzC != null) goto L68;
        r1.append(" takeout");
    L68:
        if (this.zzI != null) goto L71;
        r1.append(" wheelchairAccessibleEntrance");
    L71:
        throw new IllegalStateException("Missing required properties:".concat(r1.toString()));
    }
}
