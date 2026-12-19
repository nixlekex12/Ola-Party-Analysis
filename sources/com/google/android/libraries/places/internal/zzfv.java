package com.google.android.libraries.places.internal;

import android.text.TextUtils;
import com.google.android.libraries.places.api.model.Place;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfv {
    private static final zzjt zza = null;

    static {
        zzjs r0 = new zzjs();
        r0.zza(Place.Field.ADDRESS, "formatted_address");
        r0.zza(Place.Field.ADDRESS_COMPONENTS, "address_components");
        r0.zza(Place.Field.BUSINESS_STATUS, "business_status");
        r0.zza(Place.Field.CURBSIDE_PICKUP, "curbside_pickup");
        r0.zza(Place.Field.CURRENT_OPENING_HOURS, "current_opening_hours");
        r0.zza(Place.Field.DELIVERY, "delivery");
        r0.zza(Place.Field.DINE_IN, "dine_in");
        r0.zza(Place.Field.ICON_BACKGROUND_COLOR, "icon_background_color");
        r0.zza(Place.Field.ICON_URL, "icon_mask_base_uri");
        r0.zza(Place.Field.ID, "place_id");
        r0.zza(Place.Field.LAT_LNG, "geometry/location");
        r0.zza(Place.Field.NAME, "name");
        r0.zza(Place.Field.OPENING_HOURS, "opening_hours");
        r0.zza(Place.Field.PHONE_NUMBER, "international_phone_number");
        r0.zza(Place.Field.PHOTO_METADATAS, "photos");
        r0.zza(Place.Field.PLUS_CODE, "plus_code");
        r0.zza(Place.Field.PRICE_LEVEL, "price_level");
        r0.zza(Place.Field.RATING, "rating");
        r0.zza(Place.Field.RESERVABLE, "reservable");
        r0.zza(Place.Field.SECONDARY_OPENING_HOURS, "secondary_opening_hours");
        r0.zza(Place.Field.SERVES_BEER, "serves_beer");
        r0.zza(Place.Field.SERVES_BREAKFAST, "serves_breakfast");
        r0.zza(Place.Field.SERVES_BRUNCH, "serves_brunch");
        r0.zza(Place.Field.SERVES_DINNER, "serves_dinner");
        r0.zza(Place.Field.SERVES_LUNCH, "serves_lunch");
        r0.zza(Place.Field.SERVES_VEGETARIAN_FOOD, "serves_vegetarian_food");
        r0.zza(Place.Field.SERVES_WINE, "serves_wine");
        r0.zza(Place.Field.TAKEOUT, "takeout");
        r0.zza(Place.Field.TYPES, "types");
        r0.zza(Place.Field.USER_RATINGS_TOTAL, "user_ratings_total");
        r0.zza(Place.Field.UTC_OFFSET, "utc_offset");
        r0.zza(Place.Field.VIEWPORT, "geometry/viewport");
        r0.zza(Place.Field.WEBSITE_URI, "website");
        r0.zza(Place.Field.WHEELCHAIR_ACCESSIBLE_ENTRANCE, "wheelchair_accessible_entrance");
        zza = r0.zzb();
    }

    public static String zza(List r3) {
        StringBuilder r0 = new StringBuilder();
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L12;
        Place.Field r1 = (Place.Field) r4.next();
        String r2 = (String) zza.get(r1);
        if (TextUtils.isEmpty(r2) == true) goto L4;
        if (r0.length() <= 0) goto L10;
        r0.append(",");
    L10:
        r0.append(r2);
        goto L4
    L12:
        return r0.toString();
    }

    public static List zzb(List r3) {
        ArrayList r0 = new ArrayList(r3.size());
        Iterator r4 = r3.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        Place.Field r1 = (Place.Field) r4.next();
        String r2 = (String) zza.get(r1);
        if (r2 == null) goto L4;
        r0.add(r2);
        goto L4
    L8:
        return r0;
    }
}
