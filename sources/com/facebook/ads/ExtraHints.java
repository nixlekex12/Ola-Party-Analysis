package com.facebook.ads;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@Deprecated
public class ExtraHints {
    private static final String HINTS_JSON_KEY = "hints";
    private static final int KEYWORDS_MAX_COUNT = 5;
    private static final String KEYWORD_SEPARATOR = ";";
    private final String mHintsSerialized;

    @Nullable
    private final String mMediationData;

    @Keep
    @Deprecated
    public static class Builder {
        private HashMap<HintType, String> mHints;
        private String mMediationData;

        public Builder() {
            this.mHints = new HashMap();
        }

        public ExtraHints build() {
            return new ExtraHints(this.mHints, this.mMediationData, null);
        }

        public Builder contentUrl(String r3) {
            if (r3 != null) goto L4;
            return this;
        L4:
            this.mHints.put(HintType.CONTENT_URL, r3);
            return this;
        }

        public Builder extraData(String r3) {
            if (r3 != null) goto L4;
            return this;
        L4:
            this.mHints.put(HintType.EXTRA_DATA, r3);
            return this;
        }

        @Deprecated
        public Builder keywords(List<Keyword> r1) {
            return this;
        }

        public Builder mediationData(String r2) {
            if (TextUtils.isEmpty(r2) == false) goto L5;
            return this;
        L5:
            this.mMediationData = r2;
            return this;
        }
    }

    public static final enum HintType extends Enum<HintType> {
        private static final /* synthetic */ HintType[] $VALUES = null;
        public static final HintType CONTENT_URL = null;
        public static final HintType EXTRA_DATA = null;

        @Deprecated
        public static final HintType KEYWORDS = null;
        private String mKey;

        static {
            HintType r0 = new HintType("KEYWORDS", 0, "keywords");
            KEYWORDS = r0;
            HintType r1 = new HintType("CONTENT_URL", 1, "content_url");
            CONTENT_URL = r1;
            HintType r3 = new HintType("EXTRA_DATA", 2, "extra_data");
            EXTRA_DATA = r3;
            $VALUES = new HintType[]{r0, r1, r3};
        }

        private HintType(String r1, int r2, String r3) {
            super(r1, r2);
            this.mKey = r3;
        }

        static /* synthetic */ String access$000(HintType r0) {
            return r0.mKey;
        }

        public static HintType valueOf(String r1) {
            return (HintType) Enum.valueOf(HintType.class, r1);
        }

        public static HintType[] values() {
            return (HintType[]) $VALUES.clone();
        }
    }

    @Keep
    @Deprecated
    public static final enum Keyword extends Enum<Keyword> {
        private static final /* synthetic */ Keyword[] $VALUES = null;
        public static final Keyword ACCESSORIES = null;
        public static final Keyword ART_HISTORY = null;
        public static final Keyword AUTOMOTIVE = null;
        public static final Keyword BEAUTY = null;
        public static final Keyword BIOLOGY = null;
        public static final Keyword BOARD_GAMES = null;
        public static final Keyword BUSINESS_SOFTWARE = null;
        public static final Keyword BUYING_SELLING_HOMES = null;
        public static final Keyword CATS = null;
        public static final Keyword CELEBRITIES = null;
        public static final Keyword CLOTHING = null;
        public static final Keyword COMIC_BOOKS = null;
        public static final Keyword DESKTOP_VIDEO = null;
        public static final Keyword DOGS = null;
        public static final Keyword EDUCATION = null;
        public static final Keyword EMAIL = null;
        public static final Keyword ENTERTAINMENT = null;
        public static final Keyword FAMILY_PARENTING = null;
        public static final Keyword FASHION = null;
        public static final Keyword FINE_ART = null;
        public static final Keyword FOOD_DRINK = null;
        public static final Keyword FRENCH_CUISINE = null;
        public static final Keyword GOVERNMENT = null;
        public static final Keyword HEALTH_FITNESS = null;
        public static final Keyword HOBBIES = null;
        public static final Keyword HOME_GARDEN = null;
        public static final Keyword HUMOR = null;
        public static final Keyword INTERNET_TECHNOLOGY = null;
        public static final Keyword LARGE_ANIMALS = null;
        public static final Keyword LAW = null;
        public static final Keyword LEGAL_ISSUES = null;
        public static final Keyword LITERATURE = null;
        public static final Keyword MARKETING = null;
        public static final Keyword MOVIES = null;
        public static final Keyword MUSIC = null;
        public static final Keyword NEWS = null;
        public static final Keyword PERSONAL_FINANCE = null;
        public static final Keyword PETS = null;
        public static final Keyword PHOTOGRAPHY = null;
        public static final Keyword POLITICS = null;
        public static final Keyword REAL_ESTATE = null;
        public static final Keyword ROLEPLAYING_GAMES = null;
        public static final Keyword SCIENCE = null;
        public static final Keyword SHOPPING = null;
        public static final Keyword SOCIETY = null;
        public static final Keyword SPORTS = null;
        public static final Keyword TECHNOLOGY = null;
        public static final Keyword TELEVISION = null;
        public static final Keyword TRAVEL = null;
        public static final Keyword VIDEO_COMPUTER_GAMES = null;
        private String mKeyword;

        static {
            Keyword r0 = new Keyword("ACCESSORIES", 0, "accessories");
            ACCESSORIES = r0;
            Keyword r1 = new Keyword("ART_HISTORY", 1, "art_history");
            ART_HISTORY = r1;
            Keyword r3 = new Keyword("AUTOMOTIVE", 2, "automotive");
            AUTOMOTIVE = r3;
            Keyword r5 = new Keyword("BEAUTY", 3, "beauty");
            BEAUTY = r5;
            Keyword r7 = new Keyword("BIOLOGY", 4, "biology");
            BIOLOGY = r7;
            Keyword r9 = new Keyword("BOARD_GAMES", 5, "board_games");
            BOARD_GAMES = r9;
            Keyword r11 = new Keyword("BUSINESS_SOFTWARE", 6, "business_software");
            BUSINESS_SOFTWARE = r11;
            Keyword r13 = new Keyword("BUYING_SELLING_HOMES", 7, "buying_selling_homes");
            BUYING_SELLING_HOMES = r13;
            Keyword r12 = new Keyword("CATS", 8, "cats");
            CATS = r12;
            Keyword r10 = new Keyword("CELEBRITIES", 9, "celebrities");
            CELEBRITIES = r10;
            Keyword r8 = new Keyword("CLOTHING", 10, "clothing");
            CLOTHING = r8;
            Keyword r6 = new Keyword("COMIC_BOOKS", 11, "comic_books");
            COMIC_BOOKS = r6;
            Keyword r4 = new Keyword("DESKTOP_VIDEO", 12, "desktop_video");
            DESKTOP_VIDEO = r4;
            Keyword r2 = new Keyword("DOGS", 13, "dogs");
            DOGS = r2;
            Keyword r14 = new Keyword("EDUCATION", 14, "education");
            EDUCATION = r14;
            Keyword r15 = new Keyword("EMAIL", 15, "email");
            EMAIL = r15;
            Keyword r16 = new Keyword("ENTERTAINMENT", 16, "entertainment");
            ENTERTAINMENT = r16;
            Keyword r17 = new Keyword("FAMILY_PARENTING", 17, "family_parenting");
            FAMILY_PARENTING = r17;
            Keyword r18 = new Keyword("FASHION", 18, "fashion");
            FASHION = r18;
            Keyword r19 = new Keyword("FINE_ART", 19, "fine_art");
            FINE_ART = r19;
            Keyword r20 = new Keyword("FOOD_DRINK", 20, "food_drink");
            FOOD_DRINK = r20;
            Keyword r21 = new Keyword("FRENCH_CUISINE", 21, "french_cuisine");
            FRENCH_CUISINE = r21;
            Keyword r22 = new Keyword("GOVERNMENT", 22, "government");
            GOVERNMENT = r22;
            Keyword r23 = new Keyword("HEALTH_FITNESS", 23, "health_fitness");
            HEALTH_FITNESS = r23;
            Keyword r24 = new Keyword("HOBBIES", 24, "hobbies");
            HOBBIES = r24;
            Keyword r25 = new Keyword("HOME_GARDEN", 25, "home_garden");
            HOME_GARDEN = r25;
            Keyword r26 = new Keyword("HUMOR", 26, "humor");
            HUMOR = r26;
            Keyword r27 = new Keyword("INTERNET_TECHNOLOGY", 27, "internet_technology");
            INTERNET_TECHNOLOGY = r27;
            Keyword r28 = new Keyword("LARGE_ANIMALS", 28, "large_animals");
            LARGE_ANIMALS = r28;
            Keyword r29 = new Keyword("LAW", 29, "law");
            LAW = r29;
            Keyword r30 = new Keyword("LEGAL_ISSUES", 30, "legal_issues");
            LEGAL_ISSUES = r30;
            Keyword r31 = new Keyword("LITERATURE", 31, "literature");
            LITERATURE = r31;
            Keyword r32 = new Keyword("MARKETING", 32, "marketing");
            MARKETING = r32;
            Keyword r33 = new Keyword("MOVIES", 33, "movies");
            MOVIES = r33;
            Keyword r34 = new Keyword("MUSIC", 34, "music");
            MUSIC = r34;
            Keyword r35 = new Keyword("NEWS", 35, "news");
            NEWS = r35;
            Keyword r36 = new Keyword("PERSONAL_FINANCE", 36, "personal_finance");
            PERSONAL_FINANCE = r36;
            Keyword r37 = new Keyword("PETS", 37, "pets");
            PETS = r37;
            Keyword r38 = new Keyword("PHOTOGRAPHY", 38, "photography");
            PHOTOGRAPHY = r38;
            Keyword r39 = new Keyword("POLITICS", 39, "politics");
            POLITICS = r39;
            Keyword r40 = new Keyword("REAL_ESTATE", 40, "real_estate");
            REAL_ESTATE = r40;
            Keyword r41 = new Keyword("ROLEPLAYING_GAMES", 41, "roleplaying_games");
            ROLEPLAYING_GAMES = r41;
            Keyword r42 = new Keyword("SCIENCE", 42, "science");
            SCIENCE = r42;
            Keyword r43 = new Keyword("SHOPPING", 43, "shopping");
            SHOPPING = r43;
            Keyword r44 = new Keyword("SOCIETY", 44, "society");
            SOCIETY = r44;
            Keyword r45 = new Keyword("SPORTS", 45, "sports");
            SPORTS = r45;
            Keyword r46 = new Keyword("TECHNOLOGY", 46, "technology");
            TECHNOLOGY = r46;
            Keyword r47 = new Keyword("TELEVISION", 47, "television");
            TELEVISION = r47;
            Keyword r48 = new Keyword("TRAVEL", 48, "travel");
            TRAVEL = r48;
            Keyword r49 = new Keyword("VIDEO_COMPUTER_GAMES", 49, "video_computer_games");
            VIDEO_COMPUTER_GAMES = r49;
            $VALUES = new Keyword[]{r0, r1, r3, r5, r7, r9, r11, r13, r12, r10, r8, r6, r4, r2, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49};
        }

        private Keyword(String r1, int r2, String r3) {
            super(r1, r2);
            this.mKeyword = r3;
        }

        public static Keyword valueOf(String r1) {
            return (Keyword) Enum.valueOf(Keyword.class, r1);
        }

        public static Keyword[] values() {
            return (Keyword[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
    }

    private ExtraHints(HashMap<HintType, String> r4, @Nullable String r5) {
        this.mMediationData = r5;
        JSONObject r6 = new JSONObject();
        JSONObject r0 = new JSONObject();
        Iterator<Map.Entry<HintType, String>> r7 = r4.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L15;
        Map.Entry<HintType, String> r1 = r7.next();
        r0.put(HintType.access$000(r1.getKey()), r1.getValue());     // Catch: JSONException -> L8
        goto L4
    L15:
        r6.put(HINTS_JSON_KEY, r0);     // Catch: JSONException -> L12
    L10:
        this.mHintsSerialized = r6.toString();
    }

    /* synthetic */ ExtraHints(HashMap r1, String r2, a r3) {
        this(r1, r2);
    }

    private static String join(List<String> r2) {
        StringBuilder r0 = new StringBuilder();
        Iterator<String> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L7;
        r0.append(r3.next());
        r0.append(KEYWORD_SEPARATOR);
        goto L4
    L7:
        return r0.toString();
    }

    public String getHints() {
        return this.mHintsSerialized;
    }

    @Nullable
    public String getMediationData() {
        return this.mMediationData;
    }
}
