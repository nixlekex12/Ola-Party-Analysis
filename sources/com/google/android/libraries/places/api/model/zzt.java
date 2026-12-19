package com.google.android.libraries.places.api.model;

import android.net.Uri;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
abstract class zzt extends Place {
    private final Place.BooleanPlaceAttributeValue zzA;
    private final Place.BooleanPlaceAttributeValue zzB;
    private final Place.BooleanPlaceAttributeValue zzC;
    private final List zzD;
    private final Integer zzE;
    private final Integer zzF;
    private final LatLngBounds zzG;
    private final Uri zzH;
    private final Place.BooleanPlaceAttributeValue zzI;
    private final String zza;
    private final AddressComponents zzb;
    private final List zzc;
    private final Place.BusinessStatus zzd;
    private final Place.BooleanPlaceAttributeValue zze;
    private final OpeningHours zzf;
    private final Place.BooleanPlaceAttributeValue zzg;
    private final Place.BooleanPlaceAttributeValue zzh;
    private final Integer zzi;
    private final String zzj;
    private final String zzk;
    private final LatLng zzl;
    private final String zzm;
    private final OpeningHours zzn;
    private final String zzo;
    private final List zzp;
    private final PlusCode zzq;
    private final Integer zzr;
    private final Double zzs;
    private final Place.BooleanPlaceAttributeValue zzt;
    private final List zzu;
    private final Place.BooleanPlaceAttributeValue zzv;
    private final Place.BooleanPlaceAttributeValue zzw;
    private final Place.BooleanPlaceAttributeValue zzx;
    private final Place.BooleanPlaceAttributeValue zzy;
    private final Place.BooleanPlaceAttributeValue zzz;

    zzt(@Nullable String r16, @Nullable AddressComponents r17, @Nullable List r18, @Nullable Place.BusinessStatus r19, Place.BooleanPlaceAttributeValue r20, @Nullable OpeningHours r21, Place.BooleanPlaceAttributeValue r22, Place.BooleanPlaceAttributeValue r23, @Nullable Integer r24, @Nullable String r25, @Nullable String r26, @Nullable LatLng r27, @Nullable String r28, @Nullable OpeningHours r29, @Nullable String r30, @Nullable List r31, @Nullable PlusCode r32, @Nullable Integer r33, @Nullable Double r34, Place.BooleanPlaceAttributeValue r35, @Nullable List r36, Place.BooleanPlaceAttributeValue r37, Place.BooleanPlaceAttributeValue r38, Place.BooleanPlaceAttributeValue r39, Place.BooleanPlaceAttributeValue r40, Place.BooleanPlaceAttributeValue r41, Place.BooleanPlaceAttributeValue r42, Place.BooleanPlaceAttributeValue r43, Place.BooleanPlaceAttributeValue r44, @Nullable List r45, @Nullable Integer r46, @Nullable Integer r47, @Nullable LatLngBounds r48, @Nullable Uri r49, Place.BooleanPlaceAttributeValue r50) {
        this.zza = r16;
        this.zzb = r17;
        this.zzc = r18;
        this.zzd = r19;
        if (r20 == null) goto L55;
        this.zze = r20;
        this.zzf = r21;
        if (r22 == null) goto L53;
        this.zzg = r22;
        if (r23 == null) goto L51;
        this.zzh = r23;
        this.zzi = r24;
        this.zzj = r25;
        this.zzk = r26;
        this.zzl = r27;
        this.zzm = r28;
        this.zzn = r29;
        this.zzo = r30;
        this.zzp = r31;
        this.zzq = r32;
        this.zzr = r33;
        this.zzs = r34;
        if (r35 == null) goto L49;
        this.zzt = r35;
        this.zzu = r36;
        if (r37 == null) goto L47;
        this.zzv = r37;
        if (r38 == null) goto L45;
        this.zzw = r38;
        if (r39 == null) goto L43;
        this.zzx = r39;
        if (r40 == null) goto L41;
        this.zzy = r40;
        if (r41 == null) goto L39;
        this.zzz = r41;
        if (r42 == null) goto L37;
        this.zzA = r42;
        if (r43 == null) goto L35;
        this.zzB = r43;
        if (r44 == null) goto L33;
        this.zzC = r44;
        this.zzD = r45;
        this.zzE = r46;
        this.zzF = r47;
        this.zzG = r48;
        this.zzH = r49;
        if (r50 == null) goto L31;
        this.zzI = r50;
        return;
    L31:
        throw new NullPointerException("Null wheelchairAccessibleEntrance");
    L33:
        throw new NullPointerException("Null takeout");
    L35:
        throw new NullPointerException("Null servesWine");
    L37:
        throw new NullPointerException("Null servesVegetarianFood");
    L39:
        throw new NullPointerException("Null servesLunch");
    L41:
        throw new NullPointerException("Null servesDinner");
    L43:
        throw new NullPointerException("Null servesBrunch");
    L45:
        throw new NullPointerException("Null servesBreakfast");
    L47:
        throw new NullPointerException("Null servesBeer");
    L49:
        throw new NullPointerException("Null reservable");
    L51:
        throw new NullPointerException("Null dineIn");
    L53:
        throw new NullPointerException("Null delivery");
    L55:
        throw new NullPointerException("Null curbsidePickup");
    }

    public final boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Place) == false) goto L189;
        Place r6 = (Place) r5;
        String r1 = this.zza;
        if (r1 != null) goto L13;
        if (r6.getAddress() != null) goto L189;
    L14:
        AddressComponents r2 = this.zzb;
        if (r2 != null) goto L20;
        if (r6.getAddressComponents() != null) goto L189;
    L21:
        List r3 = this.zzc;
        if (r3 != null) goto L27;
        if (r6.getAttributions() != null) goto L189;
    L28:
        Place.BusinessStatus r4 = this.zzd;
        if (r4 != null) goto L34;
        if (r6.getBusinessStatus() != null) goto L189;
    L36:
        if (this.zze.equals(r6.getCurbsidePickup()) == false) goto L189;
        OpeningHours r7 = this.zzf;
        if (r7 != null) goto L43;
        if (r6.getCurrentOpeningHours() != null) goto L189;
    L45:
        if (this.zzg.equals(r6.getDelivery()) == false) goto L189;
        if (this.zzh.equals(r6.getDineIn()) == false) goto L189;
        Integer r8 = this.zzi;
        if (r8 != null) goto L54;
        if (r6.getIconBackgroundColor() != null) goto L189;
    L55:
        String r9 = this.zzj;
        if (r9 != null) goto L61;
        if (r6.getIconUrl() != null) goto L189;
    L62:
        String r10 = this.zzk;
        if (r10 != null) goto L68;
        if (r6.getId() != null) goto L189;
    L69:
        LatLng r11 = this.zzl;
        if (r11 != null) goto L75;
        if (r6.getLatLng() != null) goto L189;
    L76:
        String r12 = this.zzm;
        if (r12 != null) goto L82;
        if (r6.getName() != null) goto L189;
    L83:
        OpeningHours r13 = this.zzn;
        if (r13 != null) goto L89;
        if (r6.getOpeningHours() != null) goto L189;
    L90:
        String r14 = this.zzo;
        if (r14 != null) goto L96;
        if (r6.getPhoneNumber() != null) goto L189;
    L97:
        List r15 = this.zzp;
        if (r15 != null) goto L103;
        if (r6.getPhotoMetadatas() != null) goto L189;
    L104:
        PlusCode r16 = this.zzq;
        if (r16 != null) goto L110;
        if (r6.getPlusCode() != null) goto L189;
    L111:
        Integer r17 = this.zzr;
        if (r17 != null) goto L117;
        if (r6.getPriceLevel() != null) goto L189;
    L118:
        Double r18 = this.zzs;
        if (r18 != null) goto L124;
        if (r6.getRating() != null) goto L189;
    L126:
        if (this.zzt.equals(r6.getReservable()) == false) goto L189;
        List r19 = this.zzu;
        if (r19 != null) goto L133;
        if (r6.getSecondaryOpeningHours() != null) goto L189;
    L135:
        if (this.zzv.equals(r6.getServesBeer()) == false) goto L189;
        if (this.zzw.equals(r6.getServesBreakfast()) == false) goto L189;
        if (this.zzx.equals(r6.getServesBrunch()) == false) goto L189;
        if (this.zzy.equals(r6.getServesDinner()) == false) goto L189;
        if (this.zzz.equals(r6.getServesLunch()) == false) goto L189;
        if (this.zzA.equals(r6.getServesVegetarianFood()) == false) goto L189;
        if (this.zzB.equals(r6.getServesWine()) == false) goto L189;
        if (this.zzC.equals(r6.getTakeout()) == false) goto L189;
        List r20 = this.zzD;
        if (r20 != null) goto L156;
        if (r6.getTypes() != null) goto L189;
    L157:
        Integer r21 = this.zzE;
        if (r21 != null) goto L163;
        if (r6.getUserRatingsTotal() != null) goto L189;
    L164:
        Integer r22 = this.zzF;
        if (r22 != null) goto L170;
        if (r6.getUtcOffsetMinutes() != null) goto L189;
    L171:
        LatLngBounds r23 = this.zzG;
        if (r23 != null) goto L177;
        if (r6.getViewport() != null) goto L189;
    L178:
        Uri r24 = this.zzH;
        if (r24 != null) goto L184;
        if (r6.getWebsiteUri() != null) goto L189;
    L187:
        if (this.zzI.equals(r6.getWheelchairAccessibleEntrance()) == false) goto L189;
        return true;
    L184:
        if (r24.equals(r6.getWebsiteUri()) == true) goto L187;
    L177:
        if (r23.equals(r6.getViewport()) == false) goto L189;
    L170:
        if (r22.equals(r6.getUtcOffsetMinutes()) == false) goto L189;
    L163:
        if (r21.equals(r6.getUserRatingsTotal()) == false) goto L189;
    L156:
        if (r20.equals(r6.getTypes()) == false) goto L189;
    L133:
        if (r19.equals(r6.getSecondaryOpeningHours()) == false) goto L189;
    L124:
        if (r18.equals(r6.getRating()) == false) goto L189;
    L117:
        if (r17.equals(r6.getPriceLevel()) == false) goto L189;
    L110:
        if (r16.equals(r6.getPlusCode()) == false) goto L189;
    L103:
        if (r15.equals(r6.getPhotoMetadatas()) == false) goto L189;
    L96:
        if (r14.equals(r6.getPhoneNumber()) == false) goto L189;
    L89:
        if (r13.equals(r6.getOpeningHours()) == false) goto L189;
    L82:
        if (r12.equals(r6.getName()) == false) goto L189;
    L75:
        if (r11.equals(r6.getLatLng()) == false) goto L189;
    L68:
        if (r10.equals(r6.getId()) == false) goto L189;
    L61:
        if (r9.equals(r6.getIconUrl()) == false) goto L189;
    L54:
        if (r8.equals(r6.getIconBackgroundColor()) == false) goto L189;
    L43:
        if (r7.equals(r6.getCurrentOpeningHours()) == false) goto L189;
    L34:
        if (r4.equals(r6.getBusinessStatus()) == false) goto L189;
    L27:
        if (r3.equals(r6.getAttributions()) == false) goto L189;
    L20:
        if (r2.equals(r6.getAddressComponents()) == false) goto L189;
    L13:
        if (r1.equals(r6.getAddress()) == true) goto L14;
    L189:
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public String getAddress() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public AddressComponents getAddressComponents() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public List<String> getAttributions() {
        return this.zzc;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public Place.BusinessStatus getBusinessStatus() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getCurbsidePickup() {
        return this.zze;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public OpeningHours getCurrentOpeningHours() {
        return this.zzf;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getDelivery() {
        return this.zzg;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getDineIn() {
        return this.zzh;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    @ColorInt
    public Integer getIconBackgroundColor() {
        return this.zzi;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public String getIconUrl() {
        return this.zzj;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public String getId() {
        return this.zzk;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public LatLng getLatLng() {
        return this.zzl;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public String getName() {
        return this.zzm;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public OpeningHours getOpeningHours() {
        return this.zzn;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public String getPhoneNumber() {
        return this.zzo;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public List<PhotoMetadata> getPhotoMetadatas() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public PlusCode getPlusCode() {
        return this.zzq;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @IntRange
    @Nullable
    public Integer getPriceLevel() {
        return this.zzr;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    @FloatRange
    public Double getRating() {
        return this.zzs;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getReservable() {
        return this.zzt;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public List<OpeningHours> getSecondaryOpeningHours() {
        return this.zzu;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesBeer() {
        return this.zzv;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesBreakfast() {
        return this.zzw;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesBrunch() {
        return this.zzx;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesDinner() {
        return this.zzy;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesLunch() {
        return this.zzz;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesVegetarianFood() {
        return this.zzA;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getServesWine() {
        return this.zzB;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getTakeout() {
        return this.zzC;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public List<Place.Type> getTypes() {
        return this.zzD;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @IntRange
    @Nullable
    public Integer getUserRatingsTotal() {
        return this.zzE;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public Integer getUtcOffsetMinutes() {
        return this.zzF;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public LatLngBounds getViewport() {
        return this.zzG;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    @Nullable
    public Uri getWebsiteUri() {
        return this.zzH;
    }

    @Override // com.google.android.libraries.places.api.model.Place
    public Place.BooleanPlaceAttributeValue getWheelchairAccessibleEntrance() {
        return this.zzI;
    }

    public final int hashCode() {
        String r0 = this.zza;
        int r1 = 0;
        if (r0 != null) goto L5;
        int r2 = 0;
    L6:
        AddressComponents r3 = this.zzb;
        if (r3 != null) goto L9;
        int r4 = 0;
    L10:
        int r5 = r2 ^ 1000003;
        List r6 = this.zzc;
        if (r6 != null) goto L13;
        int r7 = 0;
    L14:
        int r8 = ((((r5 * 1000003) ^ r4) * 1000003) ^ r7) * 1000003;
        Place.BusinessStatus r9 = this.zzd;
        if (r9 != null) goto L17;
        int r10 = 0;
    L18:
        int r11 = (((r8 ^ r10) * 1000003) ^ this.zze.hashCode()) * 1000003;
        OpeningHours r12 = this.zzf;
        if (r12 != null) goto L21;
        int r13 = 0;
    L22:
        int r14 = (((((r11 ^ r13) * 1000003) ^ this.zzg.hashCode()) * 1000003) ^ this.zzh.hashCode()) * 1000003;
        Integer r15 = this.zzi;
        if (r15 != null) goto L25;
        int r16 = 0;
    L26:
        int r17 = (r14 ^ r16) * 1000003;
        String r18 = this.zzj;
        if (r18 != null) goto L29;
        int r19 = 0;
    L30:
        int r20 = (r17 ^ r19) * 1000003;
        String r21 = this.zzk;
        if (r21 != null) goto L33;
        int r22 = 0;
    L34:
        int r23 = (r20 ^ r22) * 1000003;
        LatLng r24 = this.zzl;
        if (r24 != null) goto L37;
        int r25 = 0;
    L38:
        int r26 = (r23 ^ r25) * 1000003;
        String r27 = this.zzm;
        if (r27 != null) goto L41;
        int r28 = 0;
    L42:
        int r29 = (r26 ^ r28) * 1000003;
        OpeningHours r30 = this.zzn;
        if (r30 != null) goto L45;
        int r31 = 0;
    L46:
        int r32 = (r29 ^ r31) * 1000003;
        String r33 = this.zzo;
        if (r33 != null) goto L49;
        int r34 = 0;
    L50:
        int r35 = (r32 ^ r34) * 1000003;
        List r36 = this.zzp;
        if (r36 != null) goto L53;
        int r37 = 0;
    L54:
        int r38 = (r35 ^ r37) * 1000003;
        PlusCode r39 = this.zzq;
        if (r39 != null) goto L57;
        int r40 = 0;
    L58:
        int r41 = (r38 ^ r40) * 1000003;
        Integer r42 = this.zzr;
        if (r42 != null) goto L61;
        int r43 = 0;
    L62:
        int r44 = (r41 ^ r43) * 1000003;
        Double r45 = this.zzs;
        if (r45 != null) goto L65;
        int r46 = 0;
    L66:
        int r47 = (((r44 ^ r46) * 1000003) ^ this.zzt.hashCode()) * 1000003;
        List r48 = this.zzu;
        if (r48 != null) goto L69;
        int r49 = 0;
    L70:
        int r50 = (((((((((((((((((r47 ^ r49) * 1000003) ^ this.zzv.hashCode()) * 1000003) ^ this.zzw.hashCode()) * 1000003) ^ this.zzx.hashCode()) * 1000003) ^ this.zzy.hashCode()) * 1000003) ^ this.zzz.hashCode()) * 1000003) ^ this.zzA.hashCode()) * 1000003) ^ this.zzB.hashCode()) * 1000003) ^ this.zzC.hashCode()) * 1000003;
        List r51 = this.zzD;
        if (r51 != null) goto L73;
        int r52 = 0;
    L74:
        int r53 = (r50 ^ r52) * 1000003;
        Integer r54 = this.zzE;
        if (r54 != null) goto L77;
        int r55 = 0;
    L78:
        int r56 = (r53 ^ r55) * 1000003;
        Integer r57 = this.zzF;
        if (r57 != null) goto L81;
        int r58 = 0;
    L82:
        int r59 = (r56 ^ r58) * 1000003;
        LatLngBounds r60 = this.zzG;
        if (r60 != null) goto L85;
        int r61 = 0;
    L86:
        int r62 = (r59 ^ r61) * 1000003;
        Uri r63 = this.zzH;
        if (r63 == null) goto L91;
        r1 = r63.hashCode();
    L91:
        return ((r62 ^ r1) * 1000003) ^ this.zzI.hashCode();
    L85:
        r61 = r60.hashCode();
        goto L86
    L81:
        r58 = r57.hashCode();
        goto L82
    L77:
        r55 = r54.hashCode();
        goto L78
    L73:
        r52 = r51.hashCode();
        goto L74
    L69:
        r49 = r48.hashCode();
        goto L70
    L65:
        r46 = r45.hashCode();
        goto L66
    L61:
        r43 = r42.hashCode();
        goto L62
    L57:
        r40 = r39.hashCode();
        goto L58
    L53:
        r37 = r36.hashCode();
        goto L54
    L49:
        r34 = r33.hashCode();
        goto L50
    L45:
        r31 = r30.hashCode();
        goto L46
    L41:
        r28 = r27.hashCode();
        goto L42
    L37:
        r25 = r24.hashCode();
        goto L38
    L33:
        r22 = r21.hashCode();
        goto L34
    L29:
        r19 = r18.hashCode();
        goto L30
    L25:
        r16 = r15.hashCode();
        goto L26
    L21:
        r13 = r12.hashCode();
        goto L22
    L17:
        r10 = r9.hashCode();
        goto L18
    L13:
        r7 = r6.hashCode();
        goto L14
    L9:
        r4 = r3.hashCode();
        goto L10
    L5:
        r2 = r0.hashCode();
        goto L6
    }

    public final String toString() {
        return "Place{address=" + this.zza + ", addressComponents=" + String.valueOf(this.zzb) + ", attributions=" + String.valueOf(this.zzc) + ", businessStatus=" + String.valueOf(this.zzd) + ", curbsidePickup=" + this.zze.toString() + ", currentOpeningHours=" + String.valueOf(this.zzf) + ", delivery=" + this.zzg.toString() + ", dineIn=" + this.zzh.toString() + ", iconBackgroundColor=" + this.zzi + ", iconUrl=" + this.zzj + ", id=" + this.zzk + ", latLng=" + String.valueOf(this.zzl) + ", name=" + this.zzm + ", openingHours=" + String.valueOf(this.zzn) + ", phoneNumber=" + this.zzo + ", photoMetadatas=" + String.valueOf(this.zzp) + ", plusCode=" + String.valueOf(this.zzq) + ", priceLevel=" + this.zzr + ", rating=" + this.zzs + ", reservable=" + this.zzt.toString() + ", secondaryOpeningHours=" + String.valueOf(this.zzu) + ", servesBeer=" + this.zzv.toString() + ", servesBreakfast=" + this.zzw.toString() + ", servesBrunch=" + this.zzx.toString() + ", servesDinner=" + this.zzy.toString() + ", servesLunch=" + this.zzz.toString() + ", servesVegetarianFood=" + this.zzA.toString() + ", servesWine=" + this.zzB.toString() + ", takeout=" + this.zzC.toString() + ", types=" + String.valueOf(this.zzD) + ", userRatingsTotal=" + this.zzE + ", utcOffsetMinutes=" + this.zzF + ", viewport=" + String.valueOf(this.zzG) + ", websiteUri=" + String.valueOf(this.zzH) + ", wheelchairAccessibleEntrance=" + this.zzI.toString() + "}";
    }
}
