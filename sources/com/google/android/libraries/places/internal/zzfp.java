package com.google.android.libraries.places.internal;

import android.graphics.Color;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.places.api.model.AddressComponent;
import com.google.android.libraries.places.api.model.AddressComponents;
import com.google.android.libraries.places.api.model.DayOfWeek;
import com.google.android.libraries.places.api.model.LocalDate;
import com.google.android.libraries.places.api.model.LocalTime;
import com.google.android.libraries.places.api.model.OpeningHours;
import com.google.android.libraries.places.api.model.Period;
import com.google.android.libraries.places.api.model.PhotoMetadata;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.model.PlusCode;
import com.google.android.libraries.places.api.model.SpecialDay;
import com.google.android.libraries.places.api.model.TimeOfWeek;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class zzfp {
    private static final zzjt zza = null;
    private static final zzjt zzb = null;
    private static final zzjt zzc = null;

    static {
        zzjs r0 = new zzjs();
        r0.zza("OPERATIONAL", Place.BusinessStatus.OPERATIONAL);
        r0.zza("CLOSED_TEMPORARILY", Place.BusinessStatus.CLOSED_TEMPORARILY);
        r0.zza("CLOSED_PERMANENTLY", Place.BusinessStatus.CLOSED_PERMANENTLY);
        zza = r0.zzb();
        zzjs r1 = new zzjs();
        r1.zza("accounting", Place.Type.ACCOUNTING);
        r1.zza("administrative_area_level_1", Place.Type.ADMINISTRATIVE_AREA_LEVEL_1);
        r1.zza("administrative_area_level_2", Place.Type.ADMINISTRATIVE_AREA_LEVEL_2);
        r1.zza("administrative_area_level_3", Place.Type.ADMINISTRATIVE_AREA_LEVEL_3);
        r1.zza("administrative_area_level_4", Place.Type.ADMINISTRATIVE_AREA_LEVEL_4);
        r1.zza("administrative_area_level_5", Place.Type.ADMINISTRATIVE_AREA_LEVEL_5);
        r1.zza("airport", Place.Type.AIRPORT);
        r1.zza("amusement_park", Place.Type.AMUSEMENT_PARK);
        r1.zza("aquarium", Place.Type.AQUARIUM);
        r1.zza("archipelago", Place.Type.ARCHIPELAGO);
        r1.zza("art_gallery", Place.Type.ART_GALLERY);
        r1.zza("atm", Place.Type.ATM);
        r1.zza("bakery", Place.Type.BAKERY);
        r1.zza("bank", Place.Type.BANK);
        r1.zza("bar", Place.Type.BAR);
        r1.zza("beauty_salon", Place.Type.BEAUTY_SALON);
        r1.zza("bicycle_store", Place.Type.BICYCLE_STORE);
        r1.zza("book_store", Place.Type.BOOK_STORE);
        r1.zza("bowling_alley", Place.Type.BOWLING_ALLEY);
        r1.zza("bus_station", Place.Type.BUS_STATION);
        r1.zza("cafe", Place.Type.CAFE);
        r1.zza("campground", Place.Type.CAMPGROUND);
        r1.zza("car_dealer", Place.Type.CAR_DEALER);
        r1.zza("car_rental", Place.Type.CAR_RENTAL);
        r1.zza("car_repair", Place.Type.CAR_REPAIR);
        r1.zza("car_wash", Place.Type.CAR_WASH);
        r1.zza("casino", Place.Type.CASINO);
        r1.zza("cemetery", Place.Type.CEMETERY);
        r1.zza("church", Place.Type.CHURCH);
        r1.zza("city_hall", Place.Type.CITY_HALL);
        r1.zza("clothing_store", Place.Type.CLOTHING_STORE);
        r1.zza("colloquial_area", Place.Type.COLLOQUIAL_AREA);
        r1.zza("continent", Place.Type.CONTINENT);
        r1.zza("convenience_store", Place.Type.CONVENIENCE_STORE);
        r1.zza("country", Place.Type.COUNTRY);
        r1.zza("courthouse", Place.Type.COURTHOUSE);
        r1.zza("dentist", Place.Type.DENTIST);
        r1.zza("department_store", Place.Type.DEPARTMENT_STORE);
        r1.zza("doctor", Place.Type.DOCTOR);
        r1.zza("drugstore", Place.Type.DRUGSTORE);
        r1.zza("electrician", Place.Type.ELECTRICIAN);
        r1.zza("electronics_store", Place.Type.ELECTRONICS_STORE);
        r1.zza("embassy", Place.Type.EMBASSY);
        r1.zza("establishment", Place.Type.ESTABLISHMENT);
        r1.zza("finance", Place.Type.FINANCE);
        r1.zza("fire_station", Place.Type.FIRE_STATION);
        r1.zza("floor", Place.Type.FLOOR);
        r1.zza("florist", Place.Type.FLORIST);
        r1.zza("food", Place.Type.FOOD);
        r1.zza("funeral_home", Place.Type.FUNERAL_HOME);
        r1.zza("furniture_store", Place.Type.FURNITURE_STORE);
        r1.zza("gas_station", Place.Type.GAS_STATION);
        r1.zza("general_contractor", Place.Type.GENERAL_CONTRACTOR);
        r1.zza("geocode", Place.Type.GEOCODE);
        r1.zza("grocery_or_supermarket", Place.Type.GROCERY_OR_SUPERMARKET);
        r1.zza("gym", Place.Type.GYM);
        r1.zza("hair_care", Place.Type.HAIR_CARE);
        r1.zza("hardware_store", Place.Type.HARDWARE_STORE);
        r1.zza("health", Place.Type.HEALTH);
        r1.zza("hindu_temple", Place.Type.HINDU_TEMPLE);
        r1.zza("home_goods_store", Place.Type.HOME_GOODS_STORE);
        r1.zza("hospital", Place.Type.HOSPITAL);
        r1.zza("insurance_agency", Place.Type.INSURANCE_AGENCY);
        r1.zza("intersection", Place.Type.INTERSECTION);
        r1.zza("jewelry_store", Place.Type.JEWELRY_STORE);
        r1.zza("laundry", Place.Type.LAUNDRY);
        r1.zza("lawyer", Place.Type.LAWYER);
        r1.zza("library", Place.Type.LIBRARY);
        r1.zza("light_rail_station", Place.Type.LIGHT_RAIL_STATION);
        r1.zza("liquor_store", Place.Type.LIQUOR_STORE);
        r1.zza("local_government_office", Place.Type.LOCAL_GOVERNMENT_OFFICE);
        r1.zza("locality", Place.Type.LOCALITY);
        r1.zza("locksmith", Place.Type.LOCKSMITH);
        r1.zza("lodging", Place.Type.LODGING);
        r1.zza("meal_delivery", Place.Type.MEAL_DELIVERY);
        r1.zza("meal_takeaway", Place.Type.MEAL_TAKEAWAY);
        r1.zza("mosque", Place.Type.MOSQUE);
        r1.zza("movie_rental", Place.Type.MOVIE_RENTAL);
        r1.zza("movie_theater", Place.Type.MOVIE_THEATER);
        r1.zza("moving_company", Place.Type.MOVING_COMPANY);
        r1.zza("museum", Place.Type.MUSEUM);
        r1.zza("natural_feature", Place.Type.NATURAL_FEATURE);
        r1.zza("neighborhood", Place.Type.NEIGHBORHOOD);
        r1.zza("night_club", Place.Type.NIGHT_CLUB);
        r1.zza("painter", Place.Type.PAINTER);
        r1.zza("park", Place.Type.PARK);
        r1.zza("parking", Place.Type.PARKING);
        r1.zza("pet_store", Place.Type.PET_STORE);
        r1.zza("pharmacy", Place.Type.PHARMACY);
        r1.zza("physiotherapist", Place.Type.PHYSIOTHERAPIST);
        r1.zza("place_of_worship", Place.Type.PLACE_OF_WORSHIP);
        r1.zza("plumber", Place.Type.PLUMBER);
        r1.zza("plus_code", Place.Type.PLUS_CODE);
        r1.zza("point_of_interest", Place.Type.POINT_OF_INTEREST);
        r1.zza("police", Place.Type.POLICE);
        r1.zza("political", Place.Type.POLITICAL);
        r1.zza("post_box", Place.Type.POST_BOX);
        r1.zza("post_office", Place.Type.POST_OFFICE);
        r1.zza("postal_code_prefix", Place.Type.POSTAL_CODE_PREFIX);
        r1.zza("postal_code_suffix", Place.Type.POSTAL_CODE_SUFFIX);
        r1.zza("postal_code", Place.Type.POSTAL_CODE);
        r1.zza("postal_town", Place.Type.POSTAL_TOWN);
        r1.zza("premise", Place.Type.PREMISE);
        r1.zza("primary_school", Place.Type.PRIMARY_SCHOOL);
        r1.zza("real_estate_agency", Place.Type.REAL_ESTATE_AGENCY);
        r1.zza("restaurant", Place.Type.RESTAURANT);
        r1.zza("roofing_contractor", Place.Type.ROOFING_CONTRACTOR);
        r1.zza("room", Place.Type.ROOM);
        r1.zza("route", Place.Type.ROUTE);
        r1.zza("rv_park", Place.Type.RV_PARK);
        r1.zza("school", Place.Type.SCHOOL);
        r1.zza("secondary_school", Place.Type.SECONDARY_SCHOOL);
        r1.zza("shoe_store", Place.Type.SHOE_STORE);
        r1.zza("shopping_mall", Place.Type.SHOPPING_MALL);
        r1.zza("spa", Place.Type.SPA);
        r1.zza("stadium", Place.Type.STADIUM);
        r1.zza("storage", Place.Type.STORAGE);
        r1.zza("store", Place.Type.STORE);
        r1.zza("street_address", Place.Type.STREET_ADDRESS);
        r1.zza("street_number", Place.Type.STREET_NUMBER);
        r1.zza("sublocality_level_1", Place.Type.SUBLOCALITY_LEVEL_1);
        r1.zza("sublocality_level_2", Place.Type.SUBLOCALITY_LEVEL_2);
        r1.zza("sublocality_level_3", Place.Type.SUBLOCALITY_LEVEL_3);
        r1.zza("sublocality_level_4", Place.Type.SUBLOCALITY_LEVEL_4);
        r1.zza("sublocality_level_5", Place.Type.SUBLOCALITY_LEVEL_5);
        r1.zza("sublocality", Place.Type.SUBLOCALITY);
        r1.zza("subpremise", Place.Type.SUBPREMISE);
        r1.zza("subway_station", Place.Type.SUBWAY_STATION);
        r1.zza("supermarket", Place.Type.SUPERMARKET);
        r1.zza("synagogue", Place.Type.SYNAGOGUE);
        r1.zza("taxi_stand", Place.Type.TAXI_STAND);
        r1.zza("tourist_attraction", Place.Type.TOURIST_ATTRACTION);
        r1.zza("town_square", Place.Type.TOWN_SQUARE);
        r1.zza("train_station", Place.Type.TRAIN_STATION);
        r1.zza("transit_station", Place.Type.TRANSIT_STATION);
        r1.zza("travel_agency", Place.Type.TRAVEL_AGENCY);
        r1.zza("university", Place.Type.UNIVERSITY);
        r1.zza("veterinary_care", Place.Type.VETERINARY_CARE);
        r1.zza("zoo", Place.Type.ZOO);
        zzb = r1.zzb();
        zzjs r2 = new zzjs();
        r2.zza("ACCESS", OpeningHours.HoursType.ACCESS);
        r2.zza("BREAKFAST", OpeningHours.HoursType.BREAKFAST);
        r2.zza("BRUNCH", OpeningHours.HoursType.BRUNCH);
        r2.zza("DELIVERY", OpeningHours.HoursType.DELIVERY);
        r2.zza("DINNER", OpeningHours.HoursType.DINNER);
        r2.zza("DRIVE_THROUGH", OpeningHours.HoursType.DRIVE_THROUGH);
        r2.zza("HAPPY_HOUR", OpeningHours.HoursType.HAPPY_HOUR);
        r2.zza("KITCHEN", OpeningHours.HoursType.KITCHEN);
        r2.zza("LUNCH", OpeningHours.HoursType.LUNCH);
        r2.zza("ONLINE_SERVICE_HOURS", OpeningHours.HoursType.ONLINE_SERVICE_HOURS);
        r2.zza("PICKUP", OpeningHours.HoursType.PICKUP);
        r2.zza("SENIOR_HOURS", OpeningHours.HoursType.SENIOR_HOURS);
        r2.zza("TAKEOUT", OpeningHours.HoursType.TAKEOUT);
        zzc = r2.zzb();
    }

    zzfp() {
    }

    @Nullable
    @VisibleForTesting
    static LocalDate zza(@Nullable String r5) {
        if (r5 != null) goto L11;
        return null;
    L11:
        return LocalDate.newInstance(Integer.parseInt(r5.substring(0, 4)), Integer.parseInt(r5.substring(5, 7)), Integer.parseInt(r5.substring(8, 10)));
    L6:
        e = move-exception;
        throw new IllegalArgumentException(String.format("Unable to convert %s to LocalDate; date should be in format YYYY-MM-DD.", new Object[]{r5}), e);
    }

    static Place.BooleanPlaceAttributeValue zzb(@Nullable Boolean r0) {
        if (r0 != null) goto L6;
        return Place.BooleanPlaceAttributeValue.UNKNOWN;
    L6:
        if (r0.booleanValue() == false) goto L10;
        return Place.BooleanPlaceAttributeValue.TRUE;
    L10:
        return Place.BooleanPlaceAttributeValue.FALSE;
    }

    @Nullable
    @VisibleForTesting
    static TimeOfWeek zzc(@Nullable zzfs.zzc.C0358zzc r8) {
        LocalDate r0 = null;
        if (r8 != null) goto L33;
        return null;
    L33:
        Integer r1 = r8.zzb();     // Catch: NullPointerException -> L28
        zziy.zzc(r1, "Unable to convert Pablo response to TimeOfWeek: The \"day\" field is missing.");     // Catch: NullPointerException -> L28
        String r2 = r8.zzd();     // Catch: NullPointerException -> L28
        zziy.zzc(r2, "Unable to convert Pablo response to TimeOfWeek: The \"time\" field is missing.");     // Catch: NullPointerException -> L28
        boolean r4 = true;
        String r3 = String.format("Unable to convert %s to LocalTime, must be of format \"hhmm\".", new Object[]{r2});     // Catch: NullPointerException -> L28
        if (r2.length() == 4) goto L8;
        r4 = false;
    L8:
        zziy.zze(r4, r3);     // Catch: NullPointerException -> L28
        LocalTime r5 = LocalTime.newInstance(Integer.parseInt(r2.substring(0, 2)), Integer.parseInt(r2.substring(2, 4)));     // Catch: NumberFormatException -> L25 NullPointerException -> L28
    L36:
        r0 = zza(r8.zzc());     // Catch: IllegalArgumentException -> L32 NullPointerException -> L28
    L13:
        switch(r1.intValue()) {
            case 0: goto L21;
            case 1: goto L20;
            case 2: goto L19;
            case 3: goto L18;
            case 4: goto L17;
            case 5: goto L16;
            case 6: goto L15;
            default: goto L24;
        };     // Catch: NullPointerException -> L28
    L15:
        DayOfWeek r6 = DayOfWeek.SATURDAY;     // Catch: NullPointerException -> L28
    L22:
        TimeOfWeek.Builder r7 = TimeOfWeek.builder(r6, r5);     // Catch: NullPointerException -> L28
        r7.setDate(r0);     // Catch: NullPointerException -> L28
        r7.setTruncated(Boolean.TRUE.equals(r8.zza()));     // Catch: NullPointerException -> L28
        return r7.build();
    L16:
        r6 = DayOfWeek.FRIDAY;     // Catch: NullPointerException -> L28
        goto L22
    L17:
        r6 = DayOfWeek.THURSDAY;     // Catch: NullPointerException -> L28
        goto L22
    L18:
        r6 = DayOfWeek.WEDNESDAY;     // Catch: NullPointerException -> L28
        goto L22
    L19:
        r6 = DayOfWeek.TUESDAY;     // Catch: NullPointerException -> L28
        goto L22
    L20:
        r6 = DayOfWeek.MONDAY;     // Catch: NullPointerException -> L28
        goto L22
    L21:
        r6 = DayOfWeek.SUNDAY;     // Catch: NullPointerException -> L28
        goto L22
    L24:
        throw new IllegalArgumentException("pabloDayOfWeek can only be an integer between 0 and 6");     // Catch: NullPointerException -> L28
    L25:
        e = move-exception;
        throw new IllegalArgumentException(r3, e);     // Catch: NullPointerException -> L28
    L28:
        e = move-exception;
        throw new IllegalArgumentException(e.getMessage(), e);
    }

    static List zzd(@Nullable List r0) {
        if (r0 == null) goto L5;
        return r0;
    L5:
        return new ArrayList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    static List zze(@Nullable List r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList();
        boolean r1 = false;
        zzko r6 = ((zzjq) r5).zzp(0);
    L7:
        if (r6.hasNext() == false) goto L12;
        String r2 = (String) r6.next();
        zzjt r3 = zzb;
        if (r3.containsKey(r2) == true) goto L10;
        r1 = true;
        goto L7
    L10:
        r0.add((Place.Type) r3.get(r2));
        goto L7
    L12:
        if (r1 == false) goto L14;
        r0.add(Place.Type.OTHER);
    L14:
        return r0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Place zzf(@Nullable zzfs r11, @Nullable List r12) throws ApiException {
        Place.Builder r0 = Place.builder();
        r0.setAttributions(r12);
        if (r11 == null) goto L96;
        zzjq r13 = r11.zze();
        ArrayList r2 = null;
        if (r13 != null) goto L7;
        AddressComponents r14 = null;
    L25:
        zzfs.zzb r3 = r11.zza();
        if (r3 == null) goto L35;
        LatLng r4 = zzh(r3.zza());
        zzfs.zzb.C0357zzb r5 = r3.zzb();
        if (r5 != null) goto L30;
    L29:
        LatLngBounds r6 = null;
    L36:
        String r7 = r11.zzF();
        if (r7 == null) goto L39;
        Uri r8 = Uri.parse(r7);
    L40:
        String r9 = r11.zzB();
        if (r9 == null) goto L43;
        String r10 = r9.concat(".png");
    L44:
        String r15 = r11.zzA();
        if (r15 != null) goto L97;
    L49:
        Integer r16 = null;
    L50:
        r0.setAddress(r11.zzz());
        r0.setAddressComponents(r14);
        r0.setBusinessStatus((Place.BusinessStatus) zza.getOrDefault(r11.zzy(), null));
        r0.setCurbsidePickup(zzb(r11.zzi()));
        r0.setCurrentOpeningHours(zzi(r11.zzb()));
        r0.setDelivery(zzb(r11.zzj()));
        r0.setDineIn(zzb(r11.zzk()));
        r0.setIconBackgroundColor(r16);
        r0.setIconUrl(r10);
        r0.setId(r11.zzE());
        r0.setLatLng(r4);
        r0.setName(r11.zzD());
        r0.setOpeningHours(zzi(r11.zzc()));
        r0.setPhoneNumber(r11.zzC());
        zzjq r17 = r11.zzf();
        if (r17 == null) goto L79;
        ArrayList r18 = new ArrayList();
        zzko r19 = r17.zzp(0);
    L54:
        if (r19.hasNext() == false) goto L80;
        zzfs.zzd r20 = (zzfs.zzd) r19.next();
        if (r20 != null) goto L58;
        PhotoMetadata r21 = null;
    L76:
        zzj(r18, r21);
        goto L54
    L58:
        String r22 = r20.zzd();
        if (TextUtils.isEmpty(r22) == true) goto L78;
        Integer r23 = r20.zzb();
        Integer r24 = r20.zzc();
        PhotoMetadata.Builder r25 = PhotoMetadata.builder(r22);
        zzjq r26 = r20.zza();
        if (r26 != null) goto L63;
    L66:
        String r27 = "";
    L67:
        r25.setAttributions(r27);
        if (r23 != null) goto L70;
        int r28 = 0;
    L71:
        r25.setHeight(r28);
        if (r24 != null) goto L74;
        int r29 = 0;
    L75:
        r25.setWidth(r29);
        r21 = r25.build();
        goto L76
    L74:
        r29 = r24.intValue();
        goto L75
    L70:
        r28 = r23.intValue();
        goto L71
    L63:
        if (r26.isEmpty() == true) goto L66;
        r27 = zzit.zzb(", ").zzc().zze(r26);
        goto L67
    L78:
        throw zzg("Photo reference not provided for a PhotoMetadata result.");
    L80:
        r0.setPhotoMetadatas(r18);
        zzfs.zze r110 = r11.zzd();
        if (r110 != null) goto L83;
        PlusCode r111 = null;
    L84:
        r0.setPlusCode(r111);
        r0.setPriceLevel(r11.zzv());
        r0.setRating(r11.zzu());
        r0.setReservable(zzb(r11.zzl()));
        zzjq r112 = r11.zzg();
        if (r112 == null) goto L94;
        ArrayList r30 = new ArrayList();
        zzko r113 = r112.zzp(0);
    L88:
        if (r113.hasNext() == false) goto L91;
        zzj(r30, zzi((zzfs.zzc) r113.next()));
        goto L88
    L91:
        if (r30.isEmpty() == true) goto L94;
        r2 = r30;
    L94:
        r0.setSecondaryOpeningHours(r2);
        r0.setServesBeer(zzb(r11.zzm()));
        r0.setServesBreakfast(zzb(r11.zzn()));
        r0.setServesBrunch(zzb(r11.zzn()));
        r0.setServesDinner(zzb(r11.zzo()));
        r0.setServesLunch(zzb(r11.zzp()));
        r0.setServesVegetarianFood(zzb(r11.zzq()));
        r0.setServesWine(zzb(r11.zzr()));
        r0.setTakeout(zzb(r11.zzs()));
        r0.setTypes(zze(r11.zzh()));
        r0.setUserRatingsTotal(r11.zzw());
        r0.setUtcOffsetMinutes(r11.zzx());
        r0.setViewport(r6);
        r0.setWebsiteUri(r8);
        r0.setWheelchairAccessibleEntrance(zzb(r11.zzt()));
        goto L96
    L83:
        PlusCode.Builder r31 = PlusCode.builder();
        r31.setCompoundCode(r110.zza());
        r31.setGlobalCode(r110.zzb());
        r111 = r31.build();
        goto L84
    L79:
        r18 = null;
        goto L80
    L97:
        r16 = Integer.valueOf(Color.parseColor(r15));     // Catch: IllegalArgumentException -> L48
    L43:
        r10 = null;
        goto L44
    L39:
        r8 = null;
        goto L40
    L30:
        LatLng r32 = zzh(r5.zzb());
        LatLng r33 = zzh(r5.zza());
        if (r32 == null) goto L29;
        if (r33 == null) goto L29;
        r6 = new LatLngBounds(r32, r33);
        goto L36
    L35:
        r4 = null;
        r6 = null;
        goto L36
    L7:
        ArrayList r34 = new ArrayList();
        zzko r114 = r13.zzp(0);
    L9:
        if (r114.hasNext() == false) goto L24;
        zzfs.zza r35 = (zzfs.zza) r114.next();
        if (r35 != null) goto L99;
        AddressComponent r36 = null;
    L18:
        zzj(r34, r36);
        goto L9
    L99:
        String r37 = r35.zzb();     // Catch: NullPointerException -> L19 Throwable -> L21
        r37.getClass();
        zzjq r38 = r35.zza();     // Catch: NullPointerException -> L19 Throwable -> L21
        r38.getClass();
        AddressComponent.Builder r39 = AddressComponent.builder(r37, r38);     // Catch: NullPointerException -> L19 Throwable -> L21
        r39.setShortName(r35.zzc());     // Catch: NullPointerException -> L19 Throwable -> L21
        r36 = r39.build();     // Catch: NullPointerException -> L19 Throwable -> L21
    L21:
        e = move-exception;
        throw zzg(String.format("AddressComponent not properly defined (%s).", new Object[]{e.getMessage()}));
    L24:
        r14 = AddressComponents.newInstance(r34);
    L96:
        return r0.build();
    }

    private static ApiException zzg(String r3) {
        return new ApiException(new Status(8, "Unexpected server error: ".concat(String.valueOf(r3))));
    }

    @Nullable
    private static LatLng zzh(@Nullable zzfs.zzb.zza r5) {
        if (r5 != null) goto L5;
        return null;
    L5:
        Double r1 = r5.zza();
        Double r6 = r5.zzb();
        if (r1 == null) goto L11;
        if (r6 != null) goto L10;
        return null;
    L10:
        return new LatLng(r1.doubleValue(), r6.doubleValue());
    L11:
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    private static OpeningHours zzi(@Nullable zzfs.zzc r8) {
        if (r8 == null) goto L29;
        OpeningHours.Builder r1 = OpeningHours.builder();
        zzjq r2 = r8.zza();
        if (r2 == null) goto L14;
        ArrayList r4 = new ArrayList();
        zzko r3 = r2.zzp(0);
    L8:
        if (r3.hasNext() == false) goto L15;
        zzfs.zzc.zza r5 = (zzfs.zzc.zza) r3.next();
        if (r5 == null) goto L12;
        Period.Builder r6 = Period.builder();
        r6.setOpen(zzc(r5.zzb()));
        r6.setClose(zzc(r5.zza()));
        Period r7 = r6.build();
    L13:
        zzj(r4, r7);
        goto L8
    L12:
        r7 = null;
    L15:
        r1.setPeriods(zzd(r4));
        r1.setWeekdayText(zzd(r8.zzc()));
        r1.setHoursType((OpeningHours.HoursType) zzc.getOrDefault(r8.zzd(), null));
        zzjq r9 = r8.zzb();
        ArrayList r10 = new ArrayList();
        if (r9 == null) goto L27;
        zzko r11 = r9.zzp(0);
    L19:
        if (r11.hasNext() == false) goto L27;
        zzfs.zzc.zzb r12 = (zzfs.zzc.zzb) r11.next();
        if (r12 != null) goto L31;
    L22:
        SpecialDay r13 = null;
    L26:
        zzj(r10, r13);
        goto L19
    L31:
        LocalDate r14 = zza(r12.zzb());     // Catch: Throwable -> L30
        r14.getClass();
        SpecialDay.Builder r15 = SpecialDay.builder(r14);     // Catch: Throwable -> L30 Throwable -> L30
        r15.setExceptional(Boolean.TRUE.equals(r12.zza()));     // Catch: Throwable -> L30 Throwable -> L30
        r13 = r15.build();     // Catch: Throwable -> L30 Throwable -> L30
    L27:
        r1.setSpecialDays(r10);
        return r1.build();
    L14:
        r4 = null;
        goto L15
    L29:
        return null;
    }

    private static boolean zzj(Collection r0, @Nullable Object r1) {
        if (r1 != null) goto L4;
        return false;
    L4:
        return r0.add(r1);
    }
}
