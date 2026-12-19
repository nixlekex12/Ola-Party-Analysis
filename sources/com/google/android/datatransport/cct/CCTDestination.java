package com.google.android.datatransport.cct;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.runtime.EncodedDestination;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes2.dex */
public final class CCTDestination implements EncodedDestination {
    private static final String DEFAULT_API_KEY = null;
    static final String DEFAULT_END_POINT = null;
    public static final CCTDestination INSTANCE = null;
    static final String LEGACY_END_POINT = null;
    public static final CCTDestination LEGACY_INSTANCE = null;
    private static final Set<Encoding> SUPPORTED_ENCODINGS = null;

    @Nullable
    private final String apiKey;

    @NonNull
    private final String endPoint;

    static {
        String r0 = StringMerger.mergeStrings("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        DEFAULT_END_POINT = r0;
        String r1 = StringMerger.mergeStrings("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        LEGACY_END_POINT = r1;
        String r2 = StringMerger.mergeStrings("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        DEFAULT_API_KEY = r2;
        SUPPORTED_ENCODINGS = Collections.unmodifiableSet(new HashSet(Arrays.asList(new Encoding[]{Encoding.of("proto"), Encoding.of("json")})));
        INSTANCE = new CCTDestination(r0, null);
        LEGACY_INSTANCE = new CCTDestination(r1, r2);
    }

    public CCTDestination(@NonNull String r1, @Nullable String r2) {
        this.endPoint = r1;
        this.apiKey = r2;
    }

    @NonNull
    static String decodeExtras(@NonNull byte[] r2) {
        return new String(r2, Charset.forName("UTF-8"));
    }

    @NonNull
    static byte[] encodeString(@NonNull String r1) {
        return r1.getBytes(Charset.forName("UTF-8"));
    }

    @NonNull
    public static CCTDestination fromByteArray(@NonNull byte[] r3) {
        String r0 = new String(r3, Charset.forName("UTF-8"));
        if (r0.startsWith("1$") == false) goto L18;
        String[] r1 = r0.substring(2).split(Pattern.quote("\\"), 2);
        if (r1.length != 2) goto L16;
        String r4 = r1[0];
        if (r4.isEmpty() == true) goto L14;
        String r2 = r1[1];
        if (r2.isEmpty() == false) goto L12;
        r2 = null;
    L12:
        return new CCTDestination(r4, r2);
    L14:
        throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
    L16:
        throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
    L18:
        throw new IllegalArgumentException("Version marker missing from extras");
    }

    @Nullable
    public byte[] asByteArray() {
        String r0 = this.apiKey;
        if (r0 == null) goto L5;
    L8:
        Object[] r1 = new Object[4];
        r1[0] = "1$";
        r1[1] = this.endPoint;
        r1[2] = "\\";
        if (r0 != null) goto L11;
        r0 = "";
    L11:
        r1[3] = r0;
        return String.format("%s%s%s%s", r1).getBytes(Charset.forName("UTF-8"));
    L5:
        if (this.endPoint != null) goto L8;
        return null;
    }

    @Nullable
    public String getAPIKey() {
        return this.apiKey;
    }

    @NonNull
    public String getEndPoint() {
        return this.endPoint;
    }

    @Override // com.google.android.datatransport.runtime.Destination
    @Nullable
    public byte[] getExtras() {
        return asByteArray();
    }

    @Override // com.google.android.datatransport.runtime.Destination
    @NonNull
    public String getName() {
        return "cct";
    }

    @Override // com.google.android.datatransport.runtime.EncodedDestination
    public Set<Encoding> getSupportedEncodings() {
        return SUPPORTED_ENCODINGS;
    }
}
