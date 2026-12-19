package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.ColorInt;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.libraries.places.internal.zziy;
import com.google.android.libraries.places.internal.zzjd;
import com.google.android.libraries.places.internal.zzjq;
import com.google.android.libraries.places.internal.zzkc;
import com.google.auto.value.AutoValue;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Iterator;
import java.util.List;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes3.dex */
@AutoValue
public abstract class Place implements Parcelable {

    public static final enum BooleanPlaceAttributeValue extends Enum<BooleanPlaceAttributeValue> implements Parcelable {

        @RecentlyNonNull
        public static final Parcelable.Creator<BooleanPlaceAttributeValue> CREATOR = null;

        @RecentlyNonNull
        public static final BooleanPlaceAttributeValue FALSE = null;

        @RecentlyNonNull
        public static final BooleanPlaceAttributeValue TRUE = null;

        @RecentlyNonNull
        public static final BooleanPlaceAttributeValue UNKNOWN = null;
        private static final /* synthetic */ BooleanPlaceAttributeValue[] zza = null;

        static {
            BooleanPlaceAttributeValue r0 = new BooleanPlaceAttributeValue(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
            UNKNOWN = r0;
            BooleanPlaceAttributeValue r1 = new BooleanPlaceAttributeValue("TRUE", 1);
            TRUE = r1;
            BooleanPlaceAttributeValue r3 = new BooleanPlaceAttributeValue("FALSE", 2);
            FALSE = r3;
            zza = new BooleanPlaceAttributeValue[]{r0, r1, r3};
            CREATOR = new zzbr();
        }

        private BooleanPlaceAttributeValue(String r1, int r2) {
            super(r1, r2);
        }

        @RecentlyNonNull
        public static BooleanPlaceAttributeValue valueOf(@RecentlyNonNull String r1) {
            return (BooleanPlaceAttributeValue) Enum.valueOf(BooleanPlaceAttributeValue.class, r1);
        }

        @RecentlyNonNull
        public static BooleanPlaceAttributeValue[] values() {
            return (BooleanPlaceAttributeValue[]) zza.clone();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel r1, int r2) {
            r1.writeString(name());
        }
    }

    @AutoValue.Builder
    public static abstract class Builder {
        public Builder() {
        }

        @RecentlyNonNull
        public Place build() {
            Place r0 = zza();
            List<String> r1 = r0.getAttributions();
            if (r1 == null) goto L8;
            Iterator<String> r3 = r1.iterator();
        L6:
            if (r3.hasNext() == false) goto L8;
            zziy.zzk(!TextUtils.isEmpty(r3.next()), "Attributions must not contain null or empty values.");
        L8:
            Integer r4 = r0.getPriceLevel();
            if (r4 == null) goto L11;
            zziy.zzm(zzkc.zzb(0, 4).zzd(r4), "Price Level must not be out-of-range: %s to %s, but was: %s.", 0, 4, r4);
        L11:
            Double r5 = r0.getRating();
            if (r5 == null) goto L14;
            Double r6 = Double.valueOf(1.0d);
            Double r7 = Double.valueOf(5.0d);
            zziy.zzm(zzkc.zzb(r6, r7).zzd(r5), "Rating must not be out-of-range: %s to %s, but was: %s.", r6, r7, r5);
        L14:
            Integer r8 = r0.getUserRatingsTotal();
            if (r8 != null) goto L17;
        L21:
            if (r1 == null) goto L23;
            setAttributions(zzjq.zzj(r1));
        L23:
            List<PhotoMetadata> r2 = r0.getPhotoMetadatas();
            if (r2 == null) goto L26;
            setPhotoMetadatas(zzjq.zzj(r2));
        L26:
            List<Type> r9 = r0.getTypes();
            if (r9 == null) goto L29;
            setTypes(zzjq.zzj(r9));
        L29:
            List<OpeningHours> r10 = r0.getSecondaryOpeningHours();
            if (r10 == null) goto L33;
            setSecondaryOpeningHours(zzjq.zzj(r10));
        L33:
            return zza();
        L17:
            if (zzkc.zza(0).zzd(r8) == true) goto L21;
            throw new IllegalStateException(zzjd.zza("User Ratings Total must not be < 0, but was: %s.", new Object[]{r8}));
        }

        @RecentlyNullable
        public abstract String getAddress();

        @RecentlyNullable
        public abstract AddressComponents getAddressComponents();

        @RecentlyNullable
        public abstract List<String> getAttributions();

        @RecentlyNullable
        public abstract BusinessStatus getBusinessStatus();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getCurbsidePickup();

        @RecentlyNullable
        public abstract OpeningHours getCurrentOpeningHours();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getDelivery();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getDineIn();

        @RecentlyNullable
        @ColorInt
        public abstract Integer getIconBackgroundColor();

        @RecentlyNullable
        public abstract String getIconUrl();

        @RecentlyNullable
        public abstract String getId();

        @RecentlyNullable
        public abstract LatLng getLatLng();

        @RecentlyNullable
        public abstract String getName();

        @RecentlyNullable
        public abstract OpeningHours getOpeningHours();

        @RecentlyNullable
        public abstract String getPhoneNumber();

        @RecentlyNullable
        public abstract List<PhotoMetadata> getPhotoMetadatas();

        @RecentlyNullable
        public abstract PlusCode getPlusCode();

        @IntRange
        @RecentlyNullable
        public abstract Integer getPriceLevel();

        @RecentlyNullable
        @FloatRange
        public abstract Double getRating();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getReservable();

        @RecentlyNullable
        public abstract List<OpeningHours> getSecondaryOpeningHours();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesBeer();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesBreakfast();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesBrunch();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesDinner();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesLunch();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesVegetarianFood();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getServesWine();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getTakeout();

        @RecentlyNullable
        public abstract List<Type> getTypes();

        @IntRange
        @RecentlyNullable
        public abstract Integer getUserRatingsTotal();

        @RecentlyNullable
        public abstract Integer getUtcOffsetMinutes();

        @RecentlyNullable
        public abstract LatLngBounds getViewport();

        @RecentlyNullable
        public abstract Uri getWebsiteUri();

        @RecentlyNonNull
        public abstract BooleanPlaceAttributeValue getWheelchairAccessibleEntrance();

        @RecentlyNonNull
        public abstract Builder setAddress(@Nullable String r1);

        @RecentlyNonNull
        public abstract Builder setAddressComponents(@Nullable AddressComponents r1);

        @RecentlyNonNull
        public abstract Builder setAttributions(@Nullable List<String> r1);

        @RecentlyNonNull
        public abstract Builder setBusinessStatus(@Nullable BusinessStatus r1);

        @RecentlyNonNull
        public abstract Builder setCurbsidePickup(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        @RecentlyNonNull
        public abstract Builder setCurrentOpeningHours(@Nullable OpeningHours r1);

        @RecentlyNonNull
        public abstract Builder setDelivery(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        @RecentlyNonNull
        public abstract Builder setDineIn(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        @RecentlyNonNull
        public abstract Builder setIconBackgroundColor(@Nullable Integer r1);

        @RecentlyNonNull
        public abstract Builder setIconUrl(@Nullable String r1);

        @RecentlyNonNull
        public abstract Builder setId(@Nullable String r1);

        @RecentlyNonNull
        public abstract Builder setLatLng(@Nullable LatLng r1);

        @RecentlyNonNull
        public abstract Builder setName(@Nullable String r1);

        @RecentlyNonNull
        public abstract Builder setOpeningHours(@Nullable OpeningHours r1);

        @RecentlyNonNull
        public abstract Builder setPhoneNumber(@Nullable String r1);

        @RecentlyNonNull
        public abstract Builder setPhotoMetadatas(@Nullable List<PhotoMetadata> r1);

        @RecentlyNonNull
        public abstract Builder setPlusCode(@Nullable PlusCode r1);

        @RecentlyNonNull
        public abstract Builder setPriceLevel(@IntRange @Nullable Integer r1);

        @RecentlyNonNull
        public abstract Builder setRating(@Nullable @FloatRange Double r1);

        @RecentlyNonNull
        public abstract Builder setReservable(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        @RecentlyNonNull
        public abstract Builder setSecondaryOpeningHours(@Nullable List<OpeningHours> r1);

        @RecentlyNonNull
        public abstract Builder setServesBeer(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        @RecentlyNonNull
        public abstract Builder setServesBreakfast(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        @RecentlyNonNull
        public abstract Builder setServesBrunch(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        @RecentlyNonNull
        public abstract Builder setServesDinner(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        @RecentlyNonNull
        public abstract Builder setServesLunch(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        @RecentlyNonNull
        public abstract Builder setServesVegetarianFood(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        @RecentlyNonNull
        public abstract Builder setServesWine(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        @RecentlyNonNull
        public abstract Builder setTakeout(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        @RecentlyNonNull
        public abstract Builder setTypes(@Nullable List<Type> r1);

        @RecentlyNonNull
        public abstract Builder setUserRatingsTotal(@IntRange @Nullable Integer r1);

        @RecentlyNonNull
        public abstract Builder setUtcOffsetMinutes(@Nullable Integer r1);

        @RecentlyNonNull
        public abstract Builder setViewport(@Nullable LatLngBounds r1);

        @RecentlyNonNull
        public abstract Builder setWebsiteUri(@Nullable Uri r1);

        @RecentlyNonNull
        public abstract Builder setWheelchairAccessibleEntrance(@RecentlyNonNull BooleanPlaceAttributeValue r1);

        abstract Place zza();
    }

    public static final enum BusinessStatus extends Enum<BusinessStatus> implements Parcelable {

        @RecentlyNonNull
        public static final BusinessStatus CLOSED_PERMANENTLY = null;

        @RecentlyNonNull
        public static final BusinessStatus CLOSED_TEMPORARILY = null;

        @RecentlyNonNull
        public static final Parcelable.Creator<BusinessStatus> CREATOR = null;

        @RecentlyNonNull
        public static final BusinessStatus OPERATIONAL = null;
        private static final /* synthetic */ BusinessStatus[] zza = null;

        static {
            BusinessStatus r0 = new BusinessStatus("OPERATIONAL", 0);
            OPERATIONAL = r0;
            BusinessStatus r1 = new BusinessStatus("CLOSED_TEMPORARILY", 1);
            CLOSED_TEMPORARILY = r1;
            BusinessStatus r3 = new BusinessStatus("CLOSED_PERMANENTLY", 2);
            CLOSED_PERMANENTLY = r3;
            zza = new BusinessStatus[]{r0, r1, r3};
            CREATOR = new zzbs();
        }

        private BusinessStatus(String r1, int r2) {
            super(r1, r2);
        }

        @RecentlyNonNull
        public static BusinessStatus valueOf(@RecentlyNonNull String r1) {
            return (BusinessStatus) Enum.valueOf(BusinessStatus.class, r1);
        }

        @RecentlyNonNull
        public static BusinessStatus[] values() {
            return (BusinessStatus[]) zza.clone();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel r1, int r2) {
            r1.writeString(name());
        }
    }

    public static final enum Field extends Enum<Field> implements Parcelable {

        @RecentlyNonNull
        public static final Field ADDRESS = null;

        @RecentlyNonNull
        public static final Field ADDRESS_COMPONENTS = null;

        @RecentlyNonNull
        public static final Field BUSINESS_STATUS = null;

        @RecentlyNonNull
        public static final Parcelable.Creator<Field> CREATOR = null;

        @RecentlyNonNull
        public static final Field CURBSIDE_PICKUP = null;

        @RecentlyNonNull
        public static final Field CURRENT_OPENING_HOURS = null;

        @RecentlyNonNull
        public static final Field DELIVERY = null;

        @RecentlyNonNull
        public static final Field DINE_IN = null;

        @RecentlyNonNull
        public static final Field ICON_BACKGROUND_COLOR = null;

        @RecentlyNonNull
        public static final Field ICON_URL = null;

        @RecentlyNonNull
        public static final Field ID = null;

        @RecentlyNonNull
        public static final Field LAT_LNG = null;

        @RecentlyNonNull
        public static final Field NAME = null;

        @RecentlyNonNull
        public static final Field OPENING_HOURS = null;

        @RecentlyNonNull
        public static final Field PHONE_NUMBER = null;

        @RecentlyNonNull
        public static final Field PHOTO_METADATAS = null;

        @RecentlyNonNull
        public static final Field PLUS_CODE = null;

        @RecentlyNonNull
        public static final Field PRICE_LEVEL = null;

        @RecentlyNonNull
        public static final Field RATING = null;

        @RecentlyNonNull
        public static final Field RESERVABLE = null;

        @RecentlyNonNull
        public static final Field SECONDARY_OPENING_HOURS = null;

        @RecentlyNonNull
        public static final Field SERVES_BEER = null;

        @RecentlyNonNull
        public static final Field SERVES_BREAKFAST = null;

        @RecentlyNonNull
        public static final Field SERVES_BRUNCH = null;

        @RecentlyNonNull
        public static final Field SERVES_DINNER = null;

        @RecentlyNonNull
        public static final Field SERVES_LUNCH = null;

        @RecentlyNonNull
        public static final Field SERVES_VEGETARIAN_FOOD = null;

        @RecentlyNonNull
        public static final Field SERVES_WINE = null;

        @RecentlyNonNull
        public static final Field TAKEOUT = null;

        @RecentlyNonNull
        public static final Field TYPES = null;

        @RecentlyNonNull
        public static final Field USER_RATINGS_TOTAL = null;

        @RecentlyNonNull
        public static final Field UTC_OFFSET = null;

        @RecentlyNonNull
        public static final Field VIEWPORT = null;

        @RecentlyNonNull
        public static final Field WEBSITE_URI = null;

        @RecentlyNonNull
        public static final Field WHEELCHAIR_ACCESSIBLE_ENTRANCE = null;
        private static final /* synthetic */ Field[] zza = null;

        static {
            Field r0 = new Field("ADDRESS", 0);
            ADDRESS = r0;
            Field r1 = new Field("ADDRESS_COMPONENTS", 1);
            ADDRESS_COMPONENTS = r1;
            Field r3 = new Field("BUSINESS_STATUS", 2);
            BUSINESS_STATUS = r3;
            Field r5 = new Field("CURBSIDE_PICKUP", 3);
            CURBSIDE_PICKUP = r5;
            Field r7 = new Field("CURRENT_OPENING_HOURS", 4);
            CURRENT_OPENING_HOURS = r7;
            Field r9 = new Field("DELIVERY", 5);
            DELIVERY = r9;
            Field r11 = new Field("DINE_IN", 6);
            DINE_IN = r11;
            Field r13 = new Field("ICON_BACKGROUND_COLOR", 7);
            ICON_BACKGROUND_COLOR = r13;
            Field r15 = new Field("ICON_URL", 8);
            ICON_URL = r15;
            Field r14 = new Field("ID", 9);
            ID = r14;
            Field r12 = new Field("LAT_LNG", 10);
            LAT_LNG = r12;
            Field r10 = new Field("NAME", 11);
            NAME = r10;
            Field r8 = new Field("OPENING_HOURS", 12);
            OPENING_HOURS = r8;
            Field r6 = new Field("PHONE_NUMBER", 13);
            PHONE_NUMBER = r6;
            Field r4 = new Field("PHOTO_METADATAS", 14);
            PHOTO_METADATAS = r4;
            Field r2 = new Field("PLUS_CODE", 15);
            PLUS_CODE = r2;
            Field r16 = new Field("PRICE_LEVEL", 16);
            PRICE_LEVEL = r16;
            Field r17 = new Field("RATING", 17);
            RATING = r17;
            Field r18 = new Field("RESERVABLE", 18);
            RESERVABLE = r18;
            Field r19 = new Field("SECONDARY_OPENING_HOURS", 19);
            SECONDARY_OPENING_HOURS = r19;
            Field r20 = new Field("SERVES_BEER", 20);
            SERVES_BEER = r20;
            Field r21 = new Field("SERVES_BREAKFAST", 21);
            SERVES_BREAKFAST = r21;
            Field r22 = new Field("SERVES_BRUNCH", 22);
            SERVES_BRUNCH = r22;
            Field r23 = new Field("SERVES_DINNER", 23);
            SERVES_DINNER = r23;
            Field r24 = new Field("SERVES_LUNCH", 24);
            SERVES_LUNCH = r24;
            Field r25 = new Field("SERVES_VEGETARIAN_FOOD", 25);
            SERVES_VEGETARIAN_FOOD = r25;
            Field r26 = new Field("SERVES_WINE", 26);
            SERVES_WINE = r26;
            Field r27 = new Field("TAKEOUT", 27);
            TAKEOUT = r27;
            Field r28 = new Field("TYPES", 28);
            TYPES = r28;
            Field r29 = new Field("USER_RATINGS_TOTAL", 29);
            USER_RATINGS_TOTAL = r29;
            Field r30 = new Field("UTC_OFFSET", 30);
            UTC_OFFSET = r30;
            Field r31 = new Field("VIEWPORT", 31);
            VIEWPORT = r31;
            Field r32 = new Field("WEBSITE_URI", 32);
            WEBSITE_URI = r32;
            Field r33 = new Field("WHEELCHAIR_ACCESSIBLE_ENTRANCE", 33);
            WHEELCHAIR_ACCESSIBLE_ENTRANCE = r33;
            zza = new Field[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33};
            CREATOR = new zzbt();
        }

        private Field(String r1, int r2) {
            super(r1, r2);
        }

        @RecentlyNonNull
        public static Field valueOf(@RecentlyNonNull String r1) {
            return (Field) Enum.valueOf(Field.class, r1);
        }

        @RecentlyNonNull
        public static Field[] values() {
            return (Field[]) zza.clone();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel r1, int r2) {
            r1.writeString(name());
        }
    }

    public static final enum Type extends Enum<Type> implements Parcelable {

        @RecentlyNonNull
        public static final Type ACCOUNTING = null;

        @RecentlyNonNull
        public static final Type ADMINISTRATIVE_AREA_LEVEL_1 = null;

        @RecentlyNonNull
        public static final Type ADMINISTRATIVE_AREA_LEVEL_2 = null;

        @RecentlyNonNull
        public static final Type ADMINISTRATIVE_AREA_LEVEL_3 = null;

        @RecentlyNonNull
        public static final Type ADMINISTRATIVE_AREA_LEVEL_4 = null;

        @RecentlyNonNull
        public static final Type ADMINISTRATIVE_AREA_LEVEL_5 = null;

        @RecentlyNonNull
        public static final Type AIRPORT = null;

        @RecentlyNonNull
        public static final Type AMUSEMENT_PARK = null;

        @RecentlyNonNull
        public static final Type AQUARIUM = null;

        @RecentlyNonNull
        public static final Type ARCHIPELAGO = null;

        @RecentlyNonNull
        public static final Type ART_GALLERY = null;

        @RecentlyNonNull
        public static final Type ATM = null;

        @RecentlyNonNull
        public static final Type BAKERY = null;

        @RecentlyNonNull
        public static final Type BANK = null;

        @RecentlyNonNull
        public static final Type BAR = null;

        @RecentlyNonNull
        public static final Type BEAUTY_SALON = null;

        @RecentlyNonNull
        public static final Type BICYCLE_STORE = null;

        @RecentlyNonNull
        public static final Type BOOK_STORE = null;

        @RecentlyNonNull
        public static final Type BOWLING_ALLEY = null;

        @RecentlyNonNull
        public static final Type BUS_STATION = null;

        @RecentlyNonNull
        public static final Type CAFE = null;

        @RecentlyNonNull
        public static final Type CAMPGROUND = null;

        @RecentlyNonNull
        public static final Type CAR_DEALER = null;

        @RecentlyNonNull
        public static final Type CAR_RENTAL = null;

        @RecentlyNonNull
        public static final Type CAR_REPAIR = null;

        @RecentlyNonNull
        public static final Type CAR_WASH = null;

        @RecentlyNonNull
        public static final Type CASINO = null;

        @RecentlyNonNull
        public static final Type CEMETERY = null;

        @RecentlyNonNull
        public static final Type CHURCH = null;

        @RecentlyNonNull
        public static final Type CITY_HALL = null;

        @RecentlyNonNull
        public static final Type CLOTHING_STORE = null;

        @RecentlyNonNull
        public static final Type COLLOQUIAL_AREA = null;

        @RecentlyNonNull
        public static final Type CONTINENT = null;

        @RecentlyNonNull
        public static final Type CONVENIENCE_STORE = null;

        @RecentlyNonNull
        public static final Type COUNTRY = null;

        @RecentlyNonNull
        public static final Type COURTHOUSE = null;

        @RecentlyNonNull
        public static final Parcelable.Creator<Type> CREATOR = null;

        @RecentlyNonNull
        public static final Type DENTIST = null;

        @RecentlyNonNull
        public static final Type DEPARTMENT_STORE = null;

        @RecentlyNonNull
        public static final Type DOCTOR = null;

        @RecentlyNonNull
        public static final Type DRUGSTORE = null;

        @RecentlyNonNull
        public static final Type ELECTRICIAN = null;

        @RecentlyNonNull
        public static final Type ELECTRONICS_STORE = null;

        @RecentlyNonNull
        public static final Type EMBASSY = null;

        @RecentlyNonNull
        public static final Type ESTABLISHMENT = null;

        @RecentlyNonNull
        public static final Type FINANCE = null;

        @RecentlyNonNull
        public static final Type FIRE_STATION = null;

        @RecentlyNonNull
        public static final Type FLOOR = null;

        @RecentlyNonNull
        public static final Type FLORIST = null;

        @RecentlyNonNull
        public static final Type FOOD = null;

        @RecentlyNonNull
        public static final Type FUNERAL_HOME = null;

        @RecentlyNonNull
        public static final Type FURNITURE_STORE = null;

        @RecentlyNonNull
        public static final Type GAS_STATION = null;

        @RecentlyNonNull
        public static final Type GENERAL_CONTRACTOR = null;

        @RecentlyNonNull
        public static final Type GEOCODE = null;

        @RecentlyNonNull
        public static final Type GROCERY_OR_SUPERMARKET = null;

        @RecentlyNonNull
        public static final Type GYM = null;

        @RecentlyNonNull
        public static final Type HAIR_CARE = null;

        @RecentlyNonNull
        public static final Type HARDWARE_STORE = null;

        @RecentlyNonNull
        public static final Type HEALTH = null;

        @RecentlyNonNull
        public static final Type HINDU_TEMPLE = null;

        @RecentlyNonNull
        public static final Type HOME_GOODS_STORE = null;

        @RecentlyNonNull
        public static final Type HOSPITAL = null;

        @RecentlyNonNull
        public static final Type INSURANCE_AGENCY = null;

        @RecentlyNonNull
        public static final Type INTERSECTION = null;

        @RecentlyNonNull
        public static final Type JEWELRY_STORE = null;

        @RecentlyNonNull
        public static final Type LAUNDRY = null;

        @RecentlyNonNull
        public static final Type LAWYER = null;

        @RecentlyNonNull
        public static final Type LIBRARY = null;

        @RecentlyNonNull
        public static final Type LIGHT_RAIL_STATION = null;

        @RecentlyNonNull
        public static final Type LIQUOR_STORE = null;

        @RecentlyNonNull
        public static final Type LOCALITY = null;

        @RecentlyNonNull
        public static final Type LOCAL_GOVERNMENT_OFFICE = null;

        @RecentlyNonNull
        public static final Type LOCKSMITH = null;

        @RecentlyNonNull
        public static final Type LODGING = null;

        @RecentlyNonNull
        public static final Type MEAL_DELIVERY = null;

        @RecentlyNonNull
        public static final Type MEAL_TAKEAWAY = null;

        @RecentlyNonNull
        public static final Type MOSQUE = null;

        @RecentlyNonNull
        public static final Type MOVIE_RENTAL = null;

        @RecentlyNonNull
        public static final Type MOVIE_THEATER = null;

        @RecentlyNonNull
        public static final Type MOVING_COMPANY = null;

        @RecentlyNonNull
        public static final Type MUSEUM = null;

        @RecentlyNonNull
        public static final Type NATURAL_FEATURE = null;

        @RecentlyNonNull
        public static final Type NEIGHBORHOOD = null;

        @RecentlyNonNull
        public static final Type NIGHT_CLUB = null;

        @RecentlyNonNull
        public static final Type OTHER = null;

        @RecentlyNonNull
        public static final Type PAINTER = null;

        @RecentlyNonNull
        public static final Type PARK = null;

        @RecentlyNonNull
        public static final Type PARKING = null;

        @RecentlyNonNull
        public static final Type PET_STORE = null;

        @RecentlyNonNull
        public static final Type PHARMACY = null;

        @RecentlyNonNull
        public static final Type PHYSIOTHERAPIST = null;

        @RecentlyNonNull
        public static final Type PLACE_OF_WORSHIP = null;

        @RecentlyNonNull
        public static final Type PLUMBER = null;

        @RecentlyNonNull
        public static final Type PLUS_CODE = null;

        @RecentlyNonNull
        public static final Type POINT_OF_INTEREST = null;

        @RecentlyNonNull
        public static final Type POLICE = null;

        @RecentlyNonNull
        public static final Type POLITICAL = null;

        @RecentlyNonNull
        public static final Type POSTAL_CODE = null;

        @RecentlyNonNull
        public static final Type POSTAL_CODE_PREFIX = null;

        @RecentlyNonNull
        public static final Type POSTAL_CODE_SUFFIX = null;

        @RecentlyNonNull
        public static final Type POSTAL_TOWN = null;

        @RecentlyNonNull
        public static final Type POST_BOX = null;

        @RecentlyNonNull
        public static final Type POST_OFFICE = null;

        @RecentlyNonNull
        public static final Type PREMISE = null;

        @RecentlyNonNull
        public static final Type PRIMARY_SCHOOL = null;

        @RecentlyNonNull
        public static final Type REAL_ESTATE_AGENCY = null;

        @RecentlyNonNull
        public static final Type RESTAURANT = null;

        @RecentlyNonNull
        public static final Type ROOFING_CONTRACTOR = null;

        @RecentlyNonNull
        public static final Type ROOM = null;

        @RecentlyNonNull
        public static final Type ROUTE = null;

        @RecentlyNonNull
        public static final Type RV_PARK = null;

        @RecentlyNonNull
        public static final Type SCHOOL = null;

        @RecentlyNonNull
        public static final Type SECONDARY_SCHOOL = null;

        @RecentlyNonNull
        public static final Type SHOE_STORE = null;

        @RecentlyNonNull
        public static final Type SHOPPING_MALL = null;

        @RecentlyNonNull
        public static final Type SPA = null;

        @RecentlyNonNull
        public static final Type STADIUM = null;

        @RecentlyNonNull
        public static final Type STORAGE = null;

        @RecentlyNonNull
        public static final Type STORE = null;

        @RecentlyNonNull
        public static final Type STREET_ADDRESS = null;

        @RecentlyNonNull
        public static final Type STREET_NUMBER = null;

        @RecentlyNonNull
        public static final Type SUBLOCALITY = null;

        @RecentlyNonNull
        public static final Type SUBLOCALITY_LEVEL_1 = null;

        @RecentlyNonNull
        public static final Type SUBLOCALITY_LEVEL_2 = null;

        @RecentlyNonNull
        public static final Type SUBLOCALITY_LEVEL_3 = null;

        @RecentlyNonNull
        public static final Type SUBLOCALITY_LEVEL_4 = null;

        @RecentlyNonNull
        public static final Type SUBLOCALITY_LEVEL_5 = null;

        @RecentlyNonNull
        public static final Type SUBPREMISE = null;

        @RecentlyNonNull
        public static final Type SUBWAY_STATION = null;

        @RecentlyNonNull
        public static final Type SUPERMARKET = null;

        @RecentlyNonNull
        public static final Type SYNAGOGUE = null;

        @RecentlyNonNull
        public static final Type TAXI_STAND = null;

        @RecentlyNonNull
        public static final Type TOURIST_ATTRACTION = null;

        @RecentlyNonNull
        public static final Type TOWN_SQUARE = null;

        @RecentlyNonNull
        public static final Type TRAIN_STATION = null;

        @RecentlyNonNull
        public static final Type TRANSIT_STATION = null;

        @RecentlyNonNull
        public static final Type TRAVEL_AGENCY = null;

        @RecentlyNonNull
        public static final Type UNIVERSITY = null;

        @RecentlyNonNull
        public static final Type VETERINARY_CARE = null;

        @RecentlyNonNull
        public static final Type ZOO = null;
        private static final /* synthetic */ Type[] zza = null;

        static {
            Type r0 = new Type("OTHER", 0);
            OTHER = r0;
            Type r1 = new Type("ACCOUNTING", 1);
            ACCOUNTING = r1;
            Type r3 = new Type("ADMINISTRATIVE_AREA_LEVEL_1", 2);
            ADMINISTRATIVE_AREA_LEVEL_1 = r3;
            Type r5 = new Type("ADMINISTRATIVE_AREA_LEVEL_2", 3);
            ADMINISTRATIVE_AREA_LEVEL_2 = r5;
            Type r7 = new Type("ADMINISTRATIVE_AREA_LEVEL_3", 4);
            ADMINISTRATIVE_AREA_LEVEL_3 = r7;
            Type r9 = new Type("ADMINISTRATIVE_AREA_LEVEL_4", 5);
            ADMINISTRATIVE_AREA_LEVEL_4 = r9;
            Type r11 = new Type("ADMINISTRATIVE_AREA_LEVEL_5", 6);
            ADMINISTRATIVE_AREA_LEVEL_5 = r11;
            Type r13 = new Type("AIRPORT", 7);
            AIRPORT = r13;
            Type r15 = new Type("AMUSEMENT_PARK", 8);
            AMUSEMENT_PARK = r15;
            Type r14 = new Type("AQUARIUM", 9);
            AQUARIUM = r14;
            Type r12 = new Type("ARCHIPELAGO", 10);
            ARCHIPELAGO = r12;
            Type r10 = new Type("ART_GALLERY", 11);
            ART_GALLERY = r10;
            Type r8 = new Type("ATM", 12);
            ATM = r8;
            Type r6 = new Type("BAKERY", 13);
            BAKERY = r6;
            Type r4 = new Type("BANK", 14);
            BANK = r4;
            Type r2 = new Type("BAR", 15);
            BAR = r2;
            Type r16 = new Type("BEAUTY_SALON", 16);
            BEAUTY_SALON = r16;
            Type r17 = new Type("BICYCLE_STORE", 17);
            BICYCLE_STORE = r17;
            Type r18 = new Type("BOOK_STORE", 18);
            BOOK_STORE = r18;
            Type r19 = new Type("BOWLING_ALLEY", 19);
            BOWLING_ALLEY = r19;
            Type r20 = new Type("BUS_STATION", 20);
            BUS_STATION = r20;
            Type r21 = new Type("CAFE", 21);
            CAFE = r21;
            Type r22 = new Type("CAMPGROUND", 22);
            CAMPGROUND = r22;
            Type r23 = new Type("CAR_DEALER", 23);
            CAR_DEALER = r23;
            Type r24 = new Type("CAR_RENTAL", 24);
            CAR_RENTAL = r24;
            Type r25 = new Type("CAR_REPAIR", 25);
            CAR_REPAIR = r25;
            Type r26 = new Type("CAR_WASH", 26);
            CAR_WASH = r26;
            Type r27 = new Type("CASINO", 27);
            CASINO = r27;
            Type r28 = new Type("CEMETERY", 28);
            CEMETERY = r28;
            Type r29 = new Type("CHURCH", 29);
            CHURCH = r29;
            Type r30 = new Type("CITY_HALL", 30);
            CITY_HALL = r30;
            Type r31 = new Type("CLOTHING_STORE", 31);
            CLOTHING_STORE = r31;
            Type r32 = new Type("COLLOQUIAL_AREA", 32);
            COLLOQUIAL_AREA = r32;
            Type r33 = new Type("CONTINENT", 33);
            CONTINENT = r33;
            Type r34 = new Type("CONVENIENCE_STORE", 34);
            CONVENIENCE_STORE = r34;
            Type r35 = new Type("COUNTRY", 35);
            COUNTRY = r35;
            Type r36 = new Type("COURTHOUSE", 36);
            COURTHOUSE = r36;
            Type r37 = new Type("DENTIST", 37);
            DENTIST = r37;
            Type r38 = new Type("DEPARTMENT_STORE", 38);
            DEPARTMENT_STORE = r38;
            Type r39 = new Type("DOCTOR", 39);
            DOCTOR = r39;
            Type r40 = new Type("DRUGSTORE", 40);
            DRUGSTORE = r40;
            Type r41 = new Type("ELECTRICIAN", 41);
            ELECTRICIAN = r41;
            Type r42 = new Type("ELECTRONICS_STORE", 42);
            ELECTRONICS_STORE = r42;
            Type r43 = new Type("EMBASSY", 43);
            EMBASSY = r43;
            Type r44 = new Type("ESTABLISHMENT", 44);
            ESTABLISHMENT = r44;
            Type r45 = new Type("FINANCE", 45);
            FINANCE = r45;
            Type r46 = new Type("FIRE_STATION", 46);
            FIRE_STATION = r46;
            Type r47 = new Type("FLOOR", 47);
            FLOOR = r47;
            Type r48 = new Type("FLORIST", 48);
            FLORIST = r48;
            Type r49 = new Type("FOOD", 49);
            FOOD = r49;
            Type r50 = new Type("FUNERAL_HOME", 50);
            FUNERAL_HOME = r50;
            Type r51 = new Type("FURNITURE_STORE", 51);
            FURNITURE_STORE = r51;
            Type r52 = new Type("GAS_STATION", 52);
            GAS_STATION = r52;
            Type r53 = new Type("GENERAL_CONTRACTOR", 53);
            GENERAL_CONTRACTOR = r53;
            Type r54 = new Type("GEOCODE", 54);
            GEOCODE = r54;
            Type r55 = new Type("GROCERY_OR_SUPERMARKET", 55);
            GROCERY_OR_SUPERMARKET = r55;
            Type r56 = new Type("GYM", 56);
            GYM = r56;
            Type r57 = new Type("HAIR_CARE", 57);
            HAIR_CARE = r57;
            Type r58 = new Type("HARDWARE_STORE", 58);
            HARDWARE_STORE = r58;
            Type r59 = new Type("HEALTH", 59);
            HEALTH = r59;
            Type r60 = new Type("HINDU_TEMPLE", 60);
            HINDU_TEMPLE = r60;
            Type r61 = new Type("HOME_GOODS_STORE", 61);
            HOME_GOODS_STORE = r61;
            Type r62 = new Type("HOSPITAL", 62);
            HOSPITAL = r62;
            Type r63 = new Type("INSURANCE_AGENCY", 63);
            INSURANCE_AGENCY = r63;
            Type r64 = new Type("INTERSECTION", 64);
            INTERSECTION = r64;
            Type r65 = new Type("JEWELRY_STORE", 65);
            JEWELRY_STORE = r65;
            Type r66 = new Type("LAUNDRY", 66);
            LAUNDRY = r66;
            Type r67 = new Type("LAWYER", 67);
            LAWYER = r67;
            Type r68 = new Type("LIBRARY", 68);
            LIBRARY = r68;
            Type r69 = new Type("LIGHT_RAIL_STATION", 69);
            LIGHT_RAIL_STATION = r69;
            Type r70 = new Type("LIQUOR_STORE", 70);
            LIQUOR_STORE = r70;
            Type r71 = new Type("LOCAL_GOVERNMENT_OFFICE", 71);
            LOCAL_GOVERNMENT_OFFICE = r71;
            Type r72 = new Type("LOCALITY", 72);
            LOCALITY = r72;
            Type r73 = new Type("LOCKSMITH", 73);
            LOCKSMITH = r73;
            Type r74 = new Type("LODGING", 74);
            LODGING = r74;
            Type r75 = new Type("MEAL_DELIVERY", 75);
            MEAL_DELIVERY = r75;
            Type r76 = new Type("MEAL_TAKEAWAY", 76);
            MEAL_TAKEAWAY = r76;
            Type r77 = new Type("MOSQUE", 77);
            MOSQUE = r77;
            Type r78 = new Type("MOVIE_RENTAL", 78);
            MOVIE_RENTAL = r78;
            Type r79 = new Type("MOVIE_THEATER", 79);
            MOVIE_THEATER = r79;
            Type r80 = new Type("MOVING_COMPANY", 80);
            MOVING_COMPANY = r80;
            Type r81 = new Type("MUSEUM", 81);
            MUSEUM = r81;
            Type r82 = new Type("NATURAL_FEATURE", 82);
            NATURAL_FEATURE = r82;
            Type r83 = new Type("NEIGHBORHOOD", 83);
            NEIGHBORHOOD = r83;
            Type r84 = new Type("NIGHT_CLUB", 84);
            NIGHT_CLUB = r84;
            Type r85 = new Type("PAINTER", 85);
            PAINTER = r85;
            Type r86 = new Type("PARK", 86);
            PARK = r86;
            Type r87 = new Type("PARKING", 87);
            PARKING = r87;
            Type r88 = new Type("PET_STORE", 88);
            PET_STORE = r88;
            Type r89 = new Type("PHARMACY", 89);
            PHARMACY = r89;
            Type r90 = new Type("PHYSIOTHERAPIST", 90);
            PHYSIOTHERAPIST = r90;
            Type r91 = new Type("PLACE_OF_WORSHIP", 91);
            PLACE_OF_WORSHIP = r91;
            Type r92 = new Type("PLUMBER", 92);
            PLUMBER = r92;
            Type r93 = new Type("PLUS_CODE", 93);
            PLUS_CODE = r93;
            Type r94 = new Type("POINT_OF_INTEREST", 94);
            POINT_OF_INTEREST = r94;
            Type r95 = new Type("POLICE", 95);
            POLICE = r95;
            Type r96 = new Type("POLITICAL", 96);
            POLITICAL = r96;
            Type r97 = new Type("POST_BOX", 97);
            POST_BOX = r97;
            Type r98 = new Type("POST_OFFICE", 98);
            POST_OFFICE = r98;
            Type r99 = new Type("POSTAL_CODE_PREFIX", 99);
            POSTAL_CODE_PREFIX = r99;
            Type r100 = new Type("POSTAL_CODE_SUFFIX", 100);
            POSTAL_CODE_SUFFIX = r100;
            Type r101 = new Type("POSTAL_CODE", 101);
            POSTAL_CODE = r101;
            Type r102 = new Type("POSTAL_TOWN", LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY);
            POSTAL_TOWN = r102;
            Type r103 = new Type("PREMISE", 103);
            PREMISE = r103;
            Type r104 = new Type("PRIMARY_SCHOOL", LocationRequest.PRIORITY_LOW_POWER);
            PRIMARY_SCHOOL = r104;
            Type r105 = new Type("REAL_ESTATE_AGENCY", LocationRequest.PRIORITY_NO_POWER);
            REAL_ESTATE_AGENCY = r105;
            Type r106 = new Type("RESTAURANT", 106);
            RESTAURANT = r106;
            Type r107 = new Type("ROOFING_CONTRACTOR", 107);
            ROOFING_CONTRACTOR = r107;
            Type r108 = new Type("ROOM", 108);
            ROOM = r108;
            Type r109 = new Type("ROUTE", 109);
            ROUTE = r109;
            Type r110 = new Type("RV_PARK", 110);
            RV_PARK = r110;
            Type r111 = new Type("SCHOOL", 111);
            SCHOOL = r111;
            Type r112 = new Type("SECONDARY_SCHOOL", 112);
            SECONDARY_SCHOOL = r112;
            Type r113 = new Type("SHOE_STORE", 113);
            SHOE_STORE = r113;
            Type r114 = new Type("SHOPPING_MALL", 114);
            SHOPPING_MALL = r114;
            Type r115 = new Type("SPA", 115);
            SPA = r115;
            Type r116 = new Type("STADIUM", 116);
            STADIUM = r116;
            Type r117 = new Type("STORAGE", 117);
            STORAGE = r117;
            Type r118 = new Type("STORE", 118);
            STORE = r118;
            Type r119 = new Type("STREET_ADDRESS", 119);
            STREET_ADDRESS = r119;
            Type r120 = new Type("STREET_NUMBER", 120);
            STREET_NUMBER = r120;
            Type r121 = new Type("SUBLOCALITY_LEVEL_1", 121);
            SUBLOCALITY_LEVEL_1 = r121;
            Type r122 = new Type("SUBLOCALITY_LEVEL_2", 122);
            SUBLOCALITY_LEVEL_2 = r122;
            Type r123 = new Type("SUBLOCALITY_LEVEL_3", 123);
            SUBLOCALITY_LEVEL_3 = r123;
            Type r124 = new Type("SUBLOCALITY_LEVEL_4", 124);
            SUBLOCALITY_LEVEL_4 = r124;
            Type r125 = new Type("SUBLOCALITY_LEVEL_5", 125);
            SUBLOCALITY_LEVEL_5 = r125;
            Type r126 = new Type("SUBLOCALITY", 126);
            SUBLOCALITY = r126;
            Type r127 = new Type("SUBPREMISE", 127);
            SUBPREMISE = r127;
            Type r128 = new Type("SUBWAY_STATION", TJ.FLAG_FORCESSE3);
            SUBWAY_STATION = r128;
            Type r129 = new Type("SUPERMARKET", 129);
            SUPERMARKET = r129;
            Type r130 = new Type("SYNAGOGUE", 130);
            SYNAGOGUE = r130;
            Type r131 = new Type("TAXI_STAND", 131);
            TAXI_STAND = r131;
            Type r132 = new Type("TOURIST_ATTRACTION", 132);
            TOURIST_ATTRACTION = r132;
            Type r133 = new Type("TOWN_SQUARE", 133);
            TOWN_SQUARE = r133;
            Type r134 = new Type("TRAIN_STATION", 134);
            TRAIN_STATION = r134;
            Type r135 = new Type("TRANSIT_STATION", 135);
            TRANSIT_STATION = r135;
            Type r136 = new Type("TRAVEL_AGENCY", 136);
            TRAVEL_AGENCY = r136;
            Type r137 = new Type("UNIVERSITY", 137);
            UNIVERSITY = r137;
            Type r138 = new Type("VETERINARY_CARE", 138);
            VETERINARY_CARE = r138;
            Type r139 = new Type("ZOO", 139);
            ZOO = r139;
            zza = new Type[]{r0, r1, r3, r5, r7, r9, r11, r13, r15, r14, r12, r10, r8, r6, r4, r2, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53, r54, r55, r56, r57, r58, r59, r60, r61, r62, r63, r64, r65, r66, r67, r68, r69, r70, r71, r72, r73, r74, r75, r76, r77, r78, r79, r80, r81, r82, r83, r84, r85, r86, r87, r88, r89, r90, r91, r92, r93, r94, r95, r96, r97, r98, r99, r100, r101, r102, r103, r104, r105, r106, r107, r108, r109, r110, r111, r112, r113, r114, r115, r116, r117, r118, r119, r120, r121, r122, r123, r124, r125, r126, r127, r128, r129, r130, r131, r132, r133, r134, r135, r136, r137, r138, r139};
            CREATOR = new zzbu();
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        @RecentlyNonNull
        public static Type valueOf(@RecentlyNonNull String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        @RecentlyNonNull
        public static Type[] values() {
            return (Type[]) zza.clone();
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel r1, int r2) {
            r1.writeString(name());
        }
    }

    public Place() {
    }

    @RecentlyNonNull
    public static Builder builder() {
        zzs r0 = new zzs();
        BooleanPlaceAttributeValue r1 = BooleanPlaceAttributeValue.UNKNOWN;
        r0.setCurbsidePickup(r1);
        r0.setDelivery(r1);
        r0.setDineIn(r1);
        r0.setReservable(r1);
        r0.setServesBeer(r1);
        r0.setServesBreakfast(r1);
        r0.setServesBrunch(r1);
        r0.setServesDinner(r1);
        r0.setServesLunch(r1);
        r0.setServesVegetarianFood(r1);
        r0.setServesWine(r1);
        r0.setTakeout(r1);
        r0.setWheelchairAccessibleEntrance(r1);
        return r0;
    }

    @RecentlyNullable
    public abstract String getAddress();

    @RecentlyNullable
    public abstract AddressComponents getAddressComponents();

    @RecentlyNullable
    public abstract List<String> getAttributions();

    @RecentlyNullable
    public abstract BusinessStatus getBusinessStatus();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getCurbsidePickup();

    @RecentlyNullable
    public abstract OpeningHours getCurrentOpeningHours();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getDelivery();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getDineIn();

    @RecentlyNullable
    @ColorInt
    public abstract Integer getIconBackgroundColor();

    @RecentlyNullable
    public abstract String getIconUrl();

    @RecentlyNullable
    public abstract String getId();

    @RecentlyNullable
    public abstract LatLng getLatLng();

    @RecentlyNullable
    public abstract String getName();

    @RecentlyNullable
    public abstract OpeningHours getOpeningHours();

    @RecentlyNullable
    public abstract String getPhoneNumber();

    @RecentlyNullable
    public abstract List<PhotoMetadata> getPhotoMetadatas();

    @RecentlyNullable
    public abstract PlusCode getPlusCode();

    @IntRange
    @RecentlyNullable
    public abstract Integer getPriceLevel();

    @RecentlyNullable
    @FloatRange
    public abstract Double getRating();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getReservable();

    @RecentlyNullable
    public abstract List<OpeningHours> getSecondaryOpeningHours();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesBeer();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesBreakfast();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesBrunch();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesDinner();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesLunch();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesVegetarianFood();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getServesWine();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getTakeout();

    @RecentlyNullable
    public abstract List<Type> getTypes();

    @IntRange
    @RecentlyNullable
    public abstract Integer getUserRatingsTotal();

    @RecentlyNullable
    public abstract Integer getUtcOffsetMinutes();

    @RecentlyNullable
    public abstract LatLngBounds getViewport();

    @RecentlyNullable
    public abstract Uri getWebsiteUri();

    @RecentlyNonNull
    public abstract BooleanPlaceAttributeValue getWheelchairAccessibleEntrance();

    @RecentlyNullable
    @Deprecated
    public Boolean isOpen() {
        return isOpen(System.currentTimeMillis());
    }

    @RecentlyNullable
    @Deprecated
    public Boolean isOpen(long r1) {
        return zzbq.zzb(this, r1);
    }
}
