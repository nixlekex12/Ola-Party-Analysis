package com.applovin.impl.sdk;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinTargetingData;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class AppLovinTargetingDataImpl implements AppLovinTargetingData {
    private AppLovinTargetingData.Gender a;
    private AppLovinTargetingData.AdContentRating b;
    private Integer c;
    private String d;
    private String e;
    private List f;
    private List g;
    private final Map h;
    private final Map i;

    public static class BuilderImpl implements AppLovinTargetingData.Builder {
        private AppLovinTargetingData.Gender a;
        private AppLovinTargetingData.AdContentRating b;
        private Integer c;
        private String d;
        private String e;
        private List f;
        private List g;
        private final Map h;

        public BuilderImpl() {
            this.h = new HashMap();
        }

        static /* synthetic */ AppLovinTargetingData.Gender a(BuilderImpl r0) {
            return r0.a;
        }

        private void a(String r2, String r3) {
            if (TextUtils.isEmpty(r2) == false) goto L6;
            return;
        L6:
            if (StringUtils.isValidString(r3) == false) goto L8;
            this.h.put(r2, r3);
            return;
        L8:
            this.h.remove(r2);
        }

        static /* synthetic */ AppLovinTargetingData.AdContentRating b(BuilderImpl r0) {
            return r0.b;
        }

        static /* synthetic */ Integer c(BuilderImpl r0) {
            return r0.c;
        }

        static /* synthetic */ String d(BuilderImpl r0) {
            return r0.d;
        }

        static /* synthetic */ String e(BuilderImpl r0) {
            return r0.e;
        }

        static /* synthetic */ List f(BuilderImpl r0) {
            return r0.f;
        }

        static /* synthetic */ List g(BuilderImpl r0) {
            return r0.g;
        }

        static /* synthetic */ Map h(BuilderImpl r0) {
            return r0.h;
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        public AppLovinTargetingData build() {
            return new AppLovinTargetingDataImpl(this, null);
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        @Nullable
        public String getEmail() {
            return this.d;
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        @Nullable
        public AppLovinTargetingData.Gender getGender() {
            return this.a;
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        @Nullable
        public List<String> getInterests() {
            return this.g;
        }

        public Map<String, String> getJsonData() {
            return this.h;
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        @Nullable
        public List<String> getKeywords() {
            return this.f;
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        @Nullable
        public AppLovinTargetingData.AdContentRating getMaximumAdContentRating() {
            return this.b;
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        @Nullable
        public String getPhoneNumber() {
            return this.e;
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        @Nullable
        public Integer getYearOfBirth() {
            return this.c;
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        public AppLovinTargetingData.Builder setEmail(@Nullable String r3) {
            if (r3 == null) goto L4;
            String r0 = StringUtils.toFullSHA1Hash(r3.toLowerCase(Locale.getDefault()).trim());
        L5:
            a("email", r0);
            this.d = r3;
            return this;
        L4:
            r0 = r3;
            goto L5
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        public AppLovinTargetingData.Builder setGender(@Nullable AppLovinTargetingData.Gender r3) {
            if (r3 != null) goto L4;
        L12:
            String r0 = null;
        L13:
            a("gender", r0);
            this.a = r3;
            return this;
        L4:
            if (r3 != AppLovinTargetingData.Gender.FEMALE) goto L7;
            r0 = "F";
            goto L13
        L7:
            if (r3 != AppLovinTargetingData.Gender.MALE) goto L10;
            r0 = "M";
            goto L13
        L10:
            if (r3 != AppLovinTargetingData.Gender.OTHER) goto L12;
            r0 = "O";
            goto L13
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        public AppLovinTargetingData.Builder setInterests(@Nullable List<String> r3) {
            if (r3 != null) goto L4;
            String r0 = null;
        L5:
            a("interests", r0);
            this.g = r3;
            return this;
        L4:
            r0 = CollectionUtils.implode(r3, r3.size());
            goto L5
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        public AppLovinTargetingData.Builder setKeywords(@Nullable List<String> r3) {
            if (r3 != null) goto L4;
            String r0 = null;
        L5:
            a("keywords", r0);
            this.f = r3;
            return this;
        L4:
            r0 = CollectionUtils.implode(r3, r3.size());
            goto L5
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        public AppLovinTargetingData.Builder setMaximumAdContentRating(@Nullable AppLovinTargetingData.AdContentRating r3) {
            if (r3 != null) goto L4;
        L7:
            String r0 = null;
        L8:
            a("maximum_ad_content_rating", r0);
            this.b = r3;
            return this;
        L4:
            if (r3 == AppLovinTargetingData.AdContentRating.NONE) goto L7;
            r0 = Integer.toString(r3.ordinal());
            goto L8
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        public AppLovinTargetingData.Builder setPhoneNumber(@Nullable String r3) {
            if (r3 == null) goto L4;
            String r0 = StringUtils.toFullSHA1Hash(r3.replaceAll("[^0-9]", ""));
        L5:
            a("phone_number", r0);
            this.e = r3;
            return this;
        L4:
            r0 = r3;
            goto L5
        }

        @Override // com.applovin.sdk.AppLovinTargetingData.Builder
        public AppLovinTargetingData.Builder setYearOfBirth(@Nullable Integer r3) {
            if (r3 != null) goto L4;
            String r0 = null;
        L5:
            a("year_of_birth", r0);
            this.c = r3;
            return this;
        L4:
            r0 = Integer.toString(r3.intValue());
            goto L5
        }
    }

    static /* synthetic */ class a {
    }

    @Deprecated
    protected AppLovinTargetingDataImpl() {
        this.h = Collections.synchronizedMap(new HashMap());
        this.i = new HashMap();
    }

    private AppLovinTargetingDataImpl(BuilderImpl r2) {
        this.h = Collections.synchronizedMap(new HashMap());
        this.a = BuilderImpl.a(r2);
        this.b = BuilderImpl.b(r2);
        this.c = BuilderImpl.c(r2);
        this.d = BuilderImpl.d(r2);
        this.e = BuilderImpl.e(r2);
        this.f = BuilderImpl.f(r2);
        this.g = BuilderImpl.g(r2);
        this.i = BuilderImpl.h(r2);
    }

    /* synthetic */ AppLovinTargetingDataImpl(BuilderImpl r1, a r2) {
        this(r1);
    }

    private void a(String r2, String r3) {
        if (TextUtils.isEmpty(r2) == false) goto L6;
        return;
    L6:
        if (StringUtils.isValidString(r3) == false) goto L8;
        this.h.put(r2, r3);
        return;
    L8:
        this.h.remove(r2);
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void clearAll() {
        this.h.clear();
        this.c = null;
        this.a = null;
        this.b = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
    }

    @Deprecated
    public Map<String, String> getAllData() {
        Map r0 = this.h;
        monitor-enter(r0);
        HashMap r1 = new HashMap(this.h);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r1;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    @Nullable
    public String getEmail() {
        return this.d;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    @Nullable
    public AppLovinTargetingData.Gender getGender() {
        return this.a;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    @Nullable
    public List<String> getInterests() {
        return this.g;
    }

    public Map<String, String> getJsonData() {
        return this.i;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    @Nullable
    public List<String> getKeywords() {
        return this.f;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    @Nullable
    public AppLovinTargetingData.AdContentRating getMaximumAdContentRating() {
        return this.b;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    @Nullable
    public String getPhoneNumber() {
        return this.e;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    @Nullable
    public Integer getYearOfBirth() {
        return this.c;
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setEmail(@Nullable String r3) {
        if (r3 == null) goto L4;
        String r0 = StringUtils.toFullSHA1Hash(r3.toLowerCase().trim());
    L5:
        a("email", r0);
        this.d = r3;
        return;
    L4:
        r0 = r3;
        goto L5
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setGender(@Nullable AppLovinTargetingData.Gender r3) {
        if (r3 != null) goto L4;
    L12:
        String r0 = null;
    L13:
        a("gender", r0);
        this.a = r3;
        return;
    L4:
        if (r3 != AppLovinTargetingData.Gender.FEMALE) goto L7;
        r0 = "F";
        goto L13
    L7:
        if (r3 != AppLovinTargetingData.Gender.MALE) goto L10;
        r0 = "M";
        goto L13
    L10:
        if (r3 != AppLovinTargetingData.Gender.OTHER) goto L12;
        r0 = "O";
        goto L13
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setInterests(@Nullable List<String> r3) {
        if (r3 != null) goto L4;
        String r0 = null;
    L5:
        a("interests", r0);
        this.g = r3;
        return;
    L4:
        r0 = CollectionUtils.implode(r3, r3.size());
        goto L5
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setKeywords(@Nullable List<String> r3) {
        if (r3 != null) goto L4;
        String r0 = null;
    L5:
        a("keywords", r0);
        this.f = r3;
        return;
    L4:
        r0 = CollectionUtils.implode(r3, r3.size());
        goto L5
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setMaximumAdContentRating(@Nullable AppLovinTargetingData.AdContentRating r3) {
        if (r3 != null) goto L4;
    L7:
        String r0 = null;
    L8:
        a("maximum_ad_content_rating", r0);
        this.b = r3;
        return;
    L4:
        if (r3 == AppLovinTargetingData.AdContentRating.NONE) goto L7;
        r0 = Integer.toString(r3.ordinal());
        goto L8
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setPhoneNumber(@Nullable String r3) {
        if (r3 == null) goto L4;
        String r0 = StringUtils.toFullSHA1Hash(r3.replaceAll("[^0-9]", ""));
    L5:
        a("phone_number", r0);
        this.e = r3;
        return;
    L4:
        r0 = r3;
        goto L5
    }

    @Override // com.applovin.sdk.AppLovinTargetingData
    public void setYearOfBirth(@Nullable Integer r3) {
        if (r3 != null) goto L4;
        String r0 = null;
    L5:
        a("year_of_birth", r0);
        this.c = r3;
        return;
    L4:
        r0 = Integer.toString(r3.intValue());
        goto L5
    }

    public String toString() {
        return "AppLovinTargetingDataImpl{gender=" + this.a + ", maximumAdContentRating=" + this.b + ", yearOfBirth=" + this.c + ", email='" + this.d + "', phoneNumber='" + this.e + "', keywords=" + this.f + ", interests=" + this.g + ", parameters=" + this.i + "}";
    }
}
