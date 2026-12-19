package com.facebook.ads.internal.protocol;

import com.facebook.ads.AdError;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.support.api.entity.core.JosStatusCodes;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final enum AdErrorType extends Enum<AdErrorType> {
    public static byte[] A03;
    public static String[] A04;
    public static final /* synthetic */ AdErrorType[] A05 = null;
    public static final AdErrorType AD_ALREADY_STARTED = null;
    public static final AdErrorType AD_PRESENTATION_ERROR = null;
    public static final AdErrorType AD_REQUEST_FAILED = null;
    public static final AdErrorType AD_REQUEST_TIMEOUT = null;
    public static final AdErrorType API_NOT_SUPPORTED = null;
    public static final AdErrorType BID_IMPRESSION_MISMATCH = null;
    public static final AdErrorType BID_PAYLOAD_ERROR = null;
    public static final AdErrorType BROKEN_MEDIA_ERROR = null;
    public static final AdErrorType CACHE_FAILURE_ERROR = null;
    public static final AdErrorType CLEAR_TEXT_SUPPORT_NOT_ALLOWED = null;
    public static final AdErrorType DISABLED_APP = null;
    public static final AdErrorType ERROR_MESSAGE = null;
    public static final AdErrorType IMAGE_CACHE_ERROR = null;
    public static final AdErrorType INCORRECT_API_CALL_ERROR = null;
    public static final AdErrorType INCORRECT_STATE_ERROR = null;
    public static final AdErrorType INTERNAL_ERROR = null;
    public static final AdErrorType INTERSTITIAL_AD_TIMEOUT = null;
    public static final AdErrorType INTERSTITIAL_CONTROLLER_IS_NULL = null;
    public static final AdErrorType LOAD_AD_CALLED_MORE_THAN_ONCE = null;
    public static final AdErrorType LOAD_CALLED_WHILE_SHOWING_AD = null;
    public static final AdErrorType LOAD_TOO_FREQUENTLY = null;
    public static final AdErrorType MEDIATION_ERROR = null;
    public static final AdErrorType MISSING_DEPENDENCIES_ERROR = null;
    public static final AdErrorType NATIVE_AD_IS_NOT_LOADED = null;
    public static final AdErrorType NETWORK_ERROR = null;
    public static final AdErrorType NO_ADAPTER_ON_LOAD = null;
    public static final AdErrorType NO_ADAPTER_ON_START = null;
    public static final AdErrorType NO_AD_PLACEMENT = null;
    public static final AdErrorType NO_FILL = null;
    public static final AdErrorType NO_MEDIAVIEW_IN_NATIVEAD = null;
    public static final AdErrorType NO_MEDIAVIEW_IN_NATIVEBANNERAD = null;
    public static final AdErrorType PARSER_FAILURE = null;
    public static final AdErrorType REMOTE_ADS_SERVICE_ERROR = null;
    public static final AdErrorType RV_AD_TIMEOUT = null;
    public static final AdErrorType SERVER_ERROR = null;
    public static final AdErrorType START_BEFORE_INIT = null;
    public static final AdErrorType UNKNOWN_ERROR = null;
    public static final AdErrorType UNKNOWN_RESPONSE = null;
    public static final AdErrorType UNSUPPORTED_AD_ASSET_NATIVEAD = null;
    public static final AdErrorType WEB_VIEW_CACHE_FILE_WAS_DENIED = null;
    public static final AdErrorType WEB_VIEW_FAILED_TO_LOAD = null;
    public final int A00;
    public final String A01;
    public final boolean A02;

    public static String A00(int r2, int r3, int r4) {
        byte[] r5 = Arrays.copyOfRange(A03, r2, r2 + r3);
        int r1 = 0;
    L4:
        if (r1 >= r5.length) goto L7;
        r5[r1] = (byte) ((r5[r1] - r4) - 66);
        r1 = r1 + 1;
        goto L4
    L7:
        return new String(r5);
    }

    public static void A01() {
        A03 = new byte[]{-94, -91, -64, -94, -83, -77, -90, -94, -91, -70, -64, -76, -75, -94, -77, -75, -90, -91, -20, -17, 10, -5, -3, -16, -2, -16, -7, -1, -20, -1, -12, -6, -7, 10, -16, -3, -3, -6, -3, -115, -112, -85, -98, -111, -99, -95, -111, -97, -96, -85, -110, -115, -107, -104, -111, -112, -109, -106, -79, -92, -105, -93, -89, -105, -91, -90, -79, -90, -101, -97, -105, -95, -89, -90, -75, -60, -67, -45, -62, -61, -56, -45, -57, -55, -60, -60, -61, -58, -56, -71, -72, -79, -44, -112, -47, -36, -30, -43, -47, -44, -23, -112, -29, -28, -47, -30, -28, -43, -44, -39, -4, -72, -5, -7, 6, 6, 7, 12, -72, -6, -3, -72, 4, 7, -7, -4, -3, -4, -72, 15, 0, 1, 4, -3, -72, -6, -3, 1, 6, -1, -72, -4, 1, 11, 8, 4, -7, 17, -3, -4, -7, 28, -40, 27, 39, 45, 36, 28, -40, 38, 39, 44, -40, 26, 29, -40, 40, 42, 29, 43, 29, 38, 44, 29, 28, -11, 24, -44, 29, 39, -44, 34, 35, 40, -44, 32, 35, 21, 24, 25, 24, -30, -44, 1, 21, 31, 25, -44, 39, 41, 38, 25, -44, 40, 28, 21, 40, -44, 45, 35, 41, -44, 23, 21, 32, 32, -44, 32, 35, 21, 24, -11, 24, -36, -35, -44, 22, 25, 26, 35, 38, 25, -44, 38, 25, 27, 29, 39, 40, 25, 38, 10, 29, 25, 43, -6, 35, 38, -3, 34, 40, 25, 38, 21, 23, 40, 29, 35, 34, -36, -35, -51, -16, -84, 3, -19, -1, -84, -2, -15, -71, -8, -5, -19, -16, -15, -16, -84, 0, -5, -5, -84, -14, -2, -15, -3, 1, -15, -6, 0, -8, 5, -9, 26, 23, 38, 42, 27, 40, -42, 31, 41, -42, 36, 43, 34, 34, -42, 37, 36, 2, 37, 23, 26, -42, -9, 26, -110, -75, -78, -63, -59, -74, -61, 113, -70, -60, 113, -65, -58, -67, -67, 113, -64, -65, -92, -59, -78, -61, -59, 113, -110, -75, -97, -62, -47, 126, -79, -61, -48, -44, -57, -63, -61, 126, -50, -48, -51, -63, -61, -47, -47, 126, -61, -48, -48, -51, -48, -105, -58, -58, 118, -65, -55, 118, -70, -65, -55, -73, -72, -62, -69, -70, 118, -68, -56, -59, -61, 118, -61, -73, -63, -65, -60, -67, 118, -73, -70, 118, -56, -69, -57, -53, -69, -55, -54, -55, -72, -65, -70, -43, -65, -61, -58, -56, -69, -55, -55, -65, -59, -60, -43, -61, -65, -55, -61, -73, -54, -71, -66, -22, -15, -20, 7, -8, -23, 1, -12, -9, -23, -20, 7, -19, -6, -6, -9, -6, -29, -13, -16, -20, -26, -17, 0, -18, -26, -27, -22, -30, 0, -26, -13, -13, -16, -13, -114, -75, -80, 108, -68, -83, -59, -72, -69, -83, -80, 108, -80, -69, -79, -65, 108, -70, -69, -64, 108, -71, -83, -64, -81, -76, 108, -68, -72, -83, -81, -79, -71, -79, -70, -64, -24, -26, -24, -19, -22, 4, -21, -26, -18, -15, -6, -9, -22, 4, -22, -9, -9, -12, -9, -12, -3, -10, -14, 3, 16, 5, -10, 9, 5, 16, 4, 6, 1, 1, 0, 3, 5, 16, -1, 0, 5, 16, -14, -3, -3, 0, 8, -10, -11, -66, -61, -51, -69, -68, -58, -65, -66, -39, -69, -54, -54, -32, -19, -19, -22, -19, -6, -24, -32, -18, -18, -36, -30, -32, -106, -79, -77, -75, -78, -65, -65, -69, 112, -111, -76, -61, 112, -93, -108, -101, 112, -76, -75, -68, -71, -58, -75, -62, -55, 112, -62, -75, -61, -64, -65, -66, -61, -75, 112, -107, -62, -62, -65, -62, 112, -67, -75, -61, -61, -79, -73, -75, -49, -22, -20, -18, -21, -8, -8, -12, -87, -54, -19, -4, -87, -36, -51, -44, -87, -5, -18, -6, -2, -18, -4, -3, -87, -17, -8, -5, -87, -22, -19, -4, -87, -17, -22, -14, -11, -18, -19, -64, -37, -35, -33, -36, -23, -23, -27, -102, -69, -34, -19, -102, -51, -66, -59, -102, -20, -33, -21, -17, -33, -19, -18, -102, -32, -23, -20, -102, -37, -34, -19, -102, -18, -29, -25, -33, -34, -102, -23, -17, -18, -75, -48, -46, -44, -47, -34, -34, -38, -113, -80, -45, -30, -113, -62, -77, -70, -113, -31, -44, -29, -28, -31, -35, -44, -45, -113, -35, -34, -113, -48, -45, -113, -33, -37, -48, -46, -44, -36, -44, -35, -29, -30, -20, 7, 9, 11, 8, 21, 21, 17, -58, -25, 27, 10, 15, 11, 20, 9, 11, -58, -12, 11, 26, 29, 21, 24, 17, -58, -7, -22, -15, -58, 10, 21, 11, 25, 20, -51, 26, -58, 14, 7, 28, 11, -58, 7, 18, 18, -58, 24, 11, 23, 27, 15, 24, 11, 10, -58, 9, 18, 7, 25, 25, 11, 25, -44, -58, -10, 18, 11, 7, 25, 11, -46, -58, 9, 14, 11, 9, 17, -58, -14, 21, 13, -23, 7, 26, -58, 21, 27, 26, 22, 27, 26, -58, 12, 21, 24, -58, 26, 7, 13, -58, -53, 25, -44, -58, -7, 11, 11, -58, 19, 21, 24, 11, -32, -58, 14, 26, 26, 22, 25, -32, -43, -43, 10, 11, 28, 11, 18, 21, 22, 11, 24, 25, -44, 12, 7, 9, 11, 8, 21, 21, 17, -44, 9, 21, 19, -43, 10, 21, 9, 25, -43, 7, 27, 10, 15, 11, 20, 9, 11, -45, 20, 11, 26, 29, 21, 24, 17, -43, 7, 20, 10, 24, 21, 15, 10, -43, -58, -95, -68, -66, -64, -67, -54, -54, -58, 123, -100, -48, -65, -60, -64, -55, -66, -64, 123, -87, -64, -49, -46, -54, -51, -58, 123, -82, -97, -90, 123, -65, -54, -64, -50, -55, -126, -49, 123, -50, -48, -53, -53, -54, -51, -49, 123, -100, -55, -65, -51, -54, -60, -65, 123, -86, -82, 123, -47, -64, -51, -50, -60, -54, -55, -50, 123, -67, -64, -57, -54, -46, 123, -113, -119, -115, -35, 
        -8, 0, 3, -4, -5, -73, 11, 6, -73, -6, -8, -6, -1, -4, -73, 0, 4, -8, -2, -4, -79, -52, -44, -41, -48, -49, -117, -33, -38, -117, -41, -38, -52, -49, -117, -72, -48, -49, -44, -52, -117, -47, -38, -35, -117, -71, -52, -33, -44, -31, -48, -117, -84, -49, -106, -79, -71, -68, -75, -76, 112, -60, -65, 112, -64, -79, -62, -61, -75, 112, -106, -79, -77, -75, -78, -65, -65, -69, 112, -111, -76, -61, 112, -93, -108, -101, 112, -76, -75, -68, -71, -58, -75, -62, -55, 112, -62, -75, -61, -64, -65, -66, -61, -75, -96, -61, -58, -65, 122, -90, -55, -69, -66, 122, -64, -52, -55, -57, 122, -79, -65, -68, -80, -61, -65, -47, 122, -47, -69, -51, 122, -98, -65, -56, -61, -65, -66, 122, -64, -55, -52, 122, -99, -69, -67, -62, -65, -43, -39, -51, -45, -47, -21, -49, -51, -49, -44, -47, -21, -47, -34, -34, -37, -34, -73, -68, -79, -67, -64, -64, -77, -79, -62, -51, -81, -66, -73, -51, -79, -81, -70, -70, -51, -77, -64, -64, -67, -64, -98, -93, -104, -92, -89, -89, -102, -104, -87, -76, -88, -87, -106, -87, -102, -76, -102, -89, -89, -92, -89, -110, -105, -99, -114, -101, -105, -118, -107, -88, -114, -101, -101, -104, -101, 1, 6, 12, -3, 10, 11, 12, 1, 12, 1, -7, 4, 23, -7, -4, 23, 12, 1, 5, -3, 7, 13, 12, -75, -70, -64, -79, -66, -65, -64, -75, -64, -75, -83, -72, -53, -81, -69, -70, -64, -66, -69, -72, -72, -79, -66, -53, -75, -65, -53, -70, -63, -72, -72, -92, -55, 123, -54, -51, -65, -64, -51, 123, -49, -54, 123, -48, -50, -64, 123, -66, -68, -66, -61, -64, 123, -60, -55, 123, -95, -68, -66, -64, -67, -54, -54, -58, 123, -100, -48, -65, -60, -64, -55, -66, -64, 123, -87, -64, -49, -46, -54, -51, -58, 123, -82, -97, -90, 123, -44, -54, -48, 123, -50, -61, -54, -48, -57, -65, 123, -46, -61, -60, -49, -64, -57, -60, -50, -49, 123, -116, -115, -110, -119, -117, -119, -117, -119, -116, 123, -60, -55, 123, -44, -54, -48, -51, 123, -87, -64, -49, -46, -54, -51, -58, 123, -82, -64, -66, -48, -51, -60, -49, -44, 123, -98, -54, -55, -63, -60, -62, -48, -51, -68, -49, -60, -54, -55, -107, 101, -105, -65, -54, -56, -68, -60, -55, -120, -66, -54, -55, -63, -60, -62, 123, -66, -57, -64, -68, -51, -49, -64, -45, -49, -81, -51, -68, -63, -63, -60, -66, -85, -64, -51, -56, -60, -49, -49, -64, -65, -104, 125, -49, -51, -48, -64, 125, -103, 101, 123, 123, 123, 123, -105, -65, -54, -56, -68, -60, -55, 123, -60, -55, -66, -57, -48, -65, -64, -82, -48, -67, -65, -54, -56, -68, -60, -55, -50, -104, 125, -49, -51, -48, -64, 125, -103, -116, -115, -110, -119, -117, -119, -117, -119, -116, -105, -118, -65, -54, -56, -68, -60, -55, -103, 101, -105, -118, -65, -54, -56, -68, -60, -55, -120, -66, -54, -55, -63, -60, -62, -103, 101, -82, -64, -64, 123, -56, -54, -51, -64, -107, 123, -61, -49, -49, -53, -50, -107, -118, -118, -65, -64, -47, -64, -57, -54, -53, -64, -51, -50, -119, -63, -68, -66, -64, -67, -54, -54, -58, -119, -66, -54, -56, -118, -65, -54, -66, -50, -118, -68, -48, -65, -60, -64, -55, -66, -64, -120, -55, -64, -49, -46, -54, -51, -58, -118, -68, -55, -65, -51, -54, -60, -65, -120, -55, -64, -49, -46, -54, -51, -58, -120, -50, -64, -66, -48, -51, -60, -49, -44, -120, -66, -54, -55, -63, -60, -62, -67, -30, -24, -39, -26, -30, -43, -32, -108, -71, -26, -26, -29, -26, -103, -66, -60, -75, -62, -61, -60, -71, -60, -71, -79, -68, 112, -109, -65, -66, -60, -62, -65, -68, -68, -75, -62, 112, -71, -61, 112, -66, -59, -68, -68, 112, -61, -72, -65, -57, 112, -111, -76, -50, -13, -5, -26, -15, -18, -23, -91, -25, -18, -23, -91, -11, -26, -2, -15, -12, -26, -23, -27, -24, -38, -35, -8, -38, -35, -8, -36, -38, -27, -27, -34, -35, -8, -26, -24, -21, -34, -8, -19, -31, -38, -25, -8, -24, -25, -36, -34, 12, 15, 1, 4, 31, 3, 1, 12, 12, 5, 4, 31, 23, 8, 9, 12, 5, 31, 19, 8, 15, 23, 9, 14, 7, 31, 1, 4, -33, -30, -44, -41, -14, -25, -30, -30, -14, -39, -27, -40, -28, -24, -40, -31, -25, -33, -20, -90, -55, -69, -66, -101, -66, 122, -67, -69, -56, -56, -55, -50, 122, -68, -65, 122, -67, -69, -58, -58, -65, -66, 122, -57, -55, -52, -65, 122, -50, -62, -69, -56, 122, -55, -56, -67, -65, -98, -106, -107, -102, -110, -91, -102, -96, -97, -80, -106, -93, -93, -96, -93, -46, -50, -40, -40, -50, -45, -52, -28, -55, -54, -43, -54, -45, -55, -54, -45, -56, -50, -54, -40, -28, -54, -41, -41, -44, -41, -6, 18, 17, 22, 14, 3, 22, 18, 36, -51, 19, 28, 31, -51, 22, 16, 28, 27, -51, 22, 32, -51, 26, 22, 32, 32, 22, 27, 20, -51, 22, 27, -51, -5, 14, 33, 22, 35, 18, -17, 14, 27, 27, 18, 31, -18, 17, -102, -78, -79, -74, -82, -93, -74, -78, -60, 109, -74, -64, 109, -70, -74, -64, -64, -74, -69, -76, 109, -74, -69, 109, -101, -82, -63, -74, -61, -78, -114, -79, -83, -59, -60, -55, -63, -44, -55, -49, -50, -128, -91, -46, -46, -49, -46, -90, -103, -84, -95, -82, -99, -73, -103, -100, -73, -95, -85, -73, -90, -89, -84, -73, -92, -89, -103, -100, -99, -100, -12, -21, -6, -3, -11, -8, -15, 5, -21, -8, -8, -11, -8, -62, -61, -45, -75, -72, -75, -60, -56, -71, -58, -45, -61, -62, -45, -64, -61, -75, -72, -75, -74, -58, -88, -85, 
        -88, -73, -69, -84, -71, -58, -74, -75, -58, -70, -69, -88, -71, -69, -49, -48, -32, -62, -59, -32, -47, -51, -62, -60, -58, -50, -58, -49, -43, -61, -60, -44, -69, -66, -63, -63, -29, -28, -12, -30, -38, -39, -34, -42, -21, -34, -38, -20, -12, -34, -29, -12, -29, -42, -23, -34, -21, -38, -42, -39, -5, -4, 12, -6, -14, -15, -10, -18, 3, -10, -14, 4, 12, -10, -5, 12, -5, -18, 1, -10, 3, -14, -17, -18, -5, -5, -14, -1, -18, -15, -30, -7, 8, 11, 3, 6, -1, -76, -39, 6, 6, 3, 6, -10, 23, -56, -18, 17, 20, 20, -109, -124, -107, -106, -120, -107, -94, -119, -124, -116, -113, -104, -107, -120, -72, -38, -51, -120, -85, -55, -53, -48, -47, -42, -49, -120, -50, -55, -47, -44, -35, -38, -51, -27, -40, -32, -30, -25, -40, -14, -44, -41, -26, -14, -26, -40, -27, -23, -36, -42, -40, -14, -40, -27, -27, -30, -27, -99, -95, -86, -116, -113, -86, -97, -108, -104, -112, -102, -96, -97, -41, -55, -42, -38, -55, -42, -29, -55, -42, -42, -45, -42, 8, 9, -10, 7, 9, 20, -9, -6, -5, 4, 7, -6, 20, -2, 3, -2, 9, -13, 5, 18, 22, 5, 18, -64, -27, 18, 18, 15, 18, 14, 35, 39, 31, 41, 47, 46, -38, 38, 41, 27, 30, 35, 40, 33, -38, 3, 40, 46, 31, 44, 45, 46, 35, 46, 35, 27, 38, -38, -5, 30, 8, 29, 33, 25, 35, 41, 40, -44, 32, 35, 21, 24, 29, 34, 27, -44, 6, 25, 43, 21, 38, 24, 25, 24, -44, 10, 29, 24, 25, 35, -44, -11, 24, -82, -89, -92, -89, -88, -80, -89, -72, -98, -85, -85, -88, -85, -26, -33, -36, -33, -32, -24, -33, -16, -29, -42, -28, -31, -32, -33, -28, -42, -93, -100, -95, -93, -98, -98, -99, -96, -94, -109, -110, -83, -113, -110, -83, -113, -95, -95, -109, -94, -83, -100, -113, -94, -105, -92, -109, -113, -110, -54, -29, -32, -29, -28, -20, -29, -107, -69, -42, -40, -38, -41, -28, -28, -32, -107, -74, -39, -24, -107, -56, -71, -64, -107, -39, -38, -31, -34, -21, -38, -25, -18, -107, -25, -38, -24, -27, -28, -29, -24, -38, -107, -23, -18, -27, -38, -85, -103, -106, -77, -86, -99, -103, -85, -77, -105, -107, -105, -100, -103, -77, -102, -99, -96, -103, -77, -85, -107, -89, -77, -104, -103, -94, -99, -103, -104, 15, -3, -6, 23, 14, 1, -3, 15, 23, -2, -7, 1, 4, -3, -4, 23, 12, 7, 23, 4, 7, -7, -4, -70, -56, -59, -71, -52, -56, -38, -125, -55, -60, -52, -49, -56, -57, -125, -41, -46, -125, -49, -46, -60, -57, -15, 7, 13, -72, -5, -7, 6, -65, 12, -72, -5, -7, 4, 4, -72, -67, 11, -72, -2, 7, 10, -72, -7, -4, -72, -67, 11, 15, 37, 43, -42, 25, 23, 36, -35, 42, -42, 25, 23, 34, 34, -42, -37, 41, -42, 28, 37, 40, -42, 23, 26, -42, 31, 36, -42, 41, 42, 23, 42, 27, -42, -37, 41, -61, -56, -61, -50, -101, -66, 122, -57, -49, -51, -50, 122, -68, -65, 122, -67, -69, -58, -58, -65, -66, 122, -68, -65, -64, -55, -52, -65, 122, -51, -50, -69, -52, -50, -101, -66, -10, -17, -20, -17, -16, -8, -17, -95, -26, -13, -13, -16, -13, -9, -16, -11, -9, -14, -14, -15, -12, -10, -25, -26, -94, -10, -5, -14, -25, -94, -15, -24, -94, -29, -26, -94, -29, -11, -11, -25, -10, -11};
    }

    static {
        A04 = new String[]{"ovPjjuFE9om7OIefNXRfQwFL9PUdOP68", "Xxl4rLnj16XDfkQUiM3437m5W6qonc5R", "UVmnaLPTsQqsAUFvP4l9eFVdZ5Bnbi11", "1ZhKvMy3c0pCt", "Rh7YRMmCfK6BaL93vKCO6WgzdB7W", "p5EAmOIUOepdn0Id4WtjwtBc6P8vGfuC", "JnlGisJqZLjO7zfwdKKMw91nRUtIhmzE", "W9Yqfcw4l1PfnAsasbj5MfnOF9oeiem1"};
        A01();
        AdErrorType r3 = new AdErrorType(A00(2285, 13, 23), 0, -1, A00(2564, 13, 63), false);
        UNKNOWN_ERROR = r3;
        AdErrorType r4 = new AdErrorType(A00(1964, 13, 100), 1, 1000, A00(2090, 13, 82), true);
        NETWORK_ERROR = r4;
        AdErrorType r10 = new AdErrorType(A00(2029, 7, 51), 2, 1001, A00(2103, 7, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), true);
        NO_FILL = r10;
        AdErrorType r16 = new AdErrorType(A00(1749, 19, 81), 3, 1002, A00(261, 31, 74), true);
        LOAD_TOO_FREQUENTLY = r16;
        AdErrorType r17 = new AdErrorType(A00(550, 12, 56), 4, 1005, A00(368, 39, 20), true);
        DISABLED_APP = r17;
        AdErrorType r18 = new AdErrorType(A00(2180, 12, 66), 5, AdError.SERVER_ERROR_CODE, A00(2209, 12, 94), true);
        SERVER_ERROR = r18;
        AdErrorType r19 = new AdErrorType(A00(1209, 14, 7), 6, AdError.INTERNAL_ERROR_CODE, A00(1620, 14, 50), true);
        INTERNAL_ERROR = r19;
        AdErrorType r20 = new AdErrorType(A00(501, 19, 99), 7, AdError.CACHE_ERROR_CODE, A00(2124, 19, 38), true);
        CACHE_FAILURE_ERROR = r20;
        AdErrorType r21 = new AdErrorType(A00(2192, 17, 115), 8, 2005, A00(2528, 36, 24), true);
        START_BEFORE_INIT = r21;
        AdErrorType r27 = new AdErrorType(A00(2143, 24, 81), 9, AdError.REMOTE_ADS_SERVICE_ERROR, A00(343, 25, 28), true);
        REMOTE_ADS_SERVICE_ERROR = r27;
        AdErrorType r33 = new AdErrorType(A00(1223, 23, 118), 10, AdError.INTERSTITIAL_AD_TIMEOUT, A00(2221, 31, 120), true);
        INTERSTITIAL_AD_TIMEOUT = r33;
        AdErrorType r34 = new AdErrorType(A00(2167, 13, 9), 11, 2010, A00(2252, 33, 114), true);
        RV_AD_TIMEOUT = r34;
        AdErrorType r35 = new AdErrorType(A00(18, 21, LocationRequest.PRIORITY_NO_POWER), 12, 9001, A00(150, 25, 118), true);
        AD_PRESENTATION_ERROR = r35;
        AdErrorType r36 = new AdErrorType(A00(447, 18, 95), 13, AdError.BROKEN_MEDIA_ERROR_CODE, A00(1020, 34, 41), true);
        BROKEN_MEDIA_ERROR = r36;
        AdErrorType r37 = new AdErrorType(A00(39, 17, 10), 14, 1111, A00(623, 39, 71), false);
        AD_REQUEST_FAILED = r37;
        AdErrorType r38 = new AdErrorType(A00(56, 18, 16), 15, 1112, A00(662, 42, 56), false);
        AD_REQUEST_TIMEOUT = r38;
        AdErrorType r44 = new AdErrorType(A00(2110, 14, 1), 16, 1201, A00(1054, 50, 14), false);
        PARSER_FAILURE = r44;
        AdErrorType r45 = new AdErrorType(A00(2298, 16, 79), 17, 1202, A00(2343, 47, 51), false);
        UNKNOWN_RESPONSE = r45;
        AdErrorType r46 = new AdErrorType(A00(562, 13, 89), 18, 1203, A00(575, 48, 14), true);
        ERROR_MESSAGE = r46;
        AdErrorType r52 = new AdErrorType(A00(2014, 15, 63), 19, 1302, A00(704, 42, 45), false);
        NO_AD_PLACEMENT = r52;
        AdErrorType r53 = new AdErrorType(A00(1806, 15, 15), 20, AdError.MEDIATION_ERROR_CODE, A00(1926, 15, 30), true);
        MEDIATION_ERROR = r53;
        AdErrorType r54 = new AdErrorType(A00(407, 23, 52), 21, 4001, A00(465, 36, 10), true);
        BID_IMPRESSION_MISMATCH = r54;
        AdErrorType r55 = new AdErrorType(A00(430, 17, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY), 22, 4002, A00(1673, 19, 67), false);
        BID_PAYLOAD_ERROR = r55;
        AdErrorType r61 = new AdErrorType(A00(1977, 18, 50), 23, 5001, A00(292, 25, 116), false);
        NO_ADAPTER_ON_LOAD = r61;
        AdErrorType r67 = new AdErrorType(A00(1995, 19, 37), 24, 5002, A00(317, 26, 15), false);
        NO_ADAPTER_ON_START = r67;
        AdErrorType r68 = new AdErrorType(A00(1246, 31, 42), 25, 5003, A00(1634, 39, 14), false);
        INTERSTITIAL_CONTROLLER_IS_NULL = r68;
        AdErrorType r69 = new AdErrorType(A00(2420, 23, 118), 26, 5004, A00(2443, 22, 33), false);
        WEB_VIEW_FAILED_TO_LOAD = r69;
        AdErrorType r70 = new AdErrorType(A00(2390, 30, 18), 27, 5005, A00(1104, 43, 24), false);
        WEB_VIEW_CACHE_FILE_WAS_DENIED = r70;
        AdErrorType r71 = new AdErrorType(A00(2036, 24, 83), 28, 6001, A00(1894, 32, 11), true);
        NO_MEDIAVIEW_IN_NATIVEAD = r71;
        AdErrorType r72 = new AdErrorType(A00(2060, 30, 107), 29, 6002, A00(1847, 47, 107), true);
        NO_MEDIAVIEW_IN_NATIVEBANNERAD = r72;
        AdErrorType r78 = new AdErrorType(A00(2314, 29, 12), 30, 6003, A00(2577, 29, 64), true);
        UNSUPPORTED_AD_ASSET_NATIVEAD = r78;
        AdErrorType r84 = new AdErrorType(A00(0, 18, 31), 31, AdError.SHOW_CALLED_BEFORE_LOAD_ERROR_CODE, A00(91, 18, 46), true);
        AD_ALREADY_STARTED = r84;
        AdErrorType r85 = new AdErrorType(A00(1721, 28, 126), 32, AdError.LOAD_CALLED_WHILE_SHOWING_AD, A00(109, 41, 86), true);
        LOAD_CALLED_WHILE_SHOWING_AD = r85;
        AdErrorType r86 = new AdErrorType(A00(520, 30, 111), 33, AdError.CLEAR_TEXT_SUPPORT_NOT_ALLOWED, A00(1277, 343, 25), true);
        CLEAR_TEXT_SUPPORT_NOT_ALLOWED = r86;
        AdErrorType r87 = new AdErrorType(A00(1188, 21, 19), 34, AdError.INCORRECT_STATE_ERROR, A00(2492, 36, 116), true);
        INCORRECT_STATE_ERROR = r87;
        AdErrorType r88 = new AdErrorType(A00(1821, 26, 67), 35, AdError.MISSING_DEPENDENCIES_ERROR, A00(746, 178, 100), true);
        MISSING_DEPENDENCIES_ERROR = r88;
        AdErrorType r89 = new AdErrorType(A00(74, 17, 50), 36, AdError.API_NOT_SUPPORTED, A00(924, 75, 25), true);
        API_NOT_SUPPORTED = r89;
        AdErrorType r95 = new AdErrorType(A00(1941, 23, 22), 37, AdError.NATIVE_AD_IS_NOT_LOADED, A00(175, 86, 114), true);
        NATIVE_AD_IS_NOT_LOADED = r95;
        AdErrorType r96 = new AdErrorType(A00(1164, 24, 44), 38, 7008, A00(2465, 27, 86), true);
        INCORRECT_API_CALL_ERROR = r96;
        AdErrorType r97 = new AdErrorType(A00(1147, 17, 74), 39, JosStatusCodes.RTN_CODE_NO_SUPPORT_JOS, A00(999, 21, 85), false);
        IMAGE_CACHE_ERROR = r97;
        AdErrorType r98 = new AdErrorType(A00(1692, 29, 87), 40, JosStatusCodes.RNT_CODE_NO_JOS_INFO, A00(1768, 38, 24), true);
        LOAD_AD_CALLED_MORE_THAN_ONCE = r98;
        A05 = new AdErrorType[]{r3, r4, r10, r16, r17, r18, r19, r20, r21, r27, r33, r34, r35, r36, r37, r38, r44, r45, r46, r52, r53, r54, r55, r61, r67, r68, r69, r70, r71, r72, r78, r84, r85, r86, r87, r88, r89, r95, r96, r97, r98};
    }

    public AdErrorType(String r1, int r2, int r3, String r4, boolean r5) {
        super(r1, r2);
        this.A00 = r3;
        this.A01 = r4;
        this.A02 = r5;
    }

    public static AdErrorType adErrorTypeFromCode(int r1) {
        return adErrorTypeFromCode(r1, UNKNOWN_ERROR);
    }

    public static AdErrorType adErrorTypeFromCode(int r5, AdErrorType r6) {
        AdErrorType[] r4 = values();
        int r3 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r3) goto L8;
        AdErrorType r1 = r4[r2];
        if (r1.getErrorCode() == r5) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return r1;
    L8:
        return r6;
    }

    public String getDefaultErrorMessage() {
        return this.A01;
    }

    public int getErrorCode() {
        return this.A00;
    }

    public boolean isPublicError() {
        return this.A02;
    }

    public static AdErrorType valueOf(String r1) {
        return (AdErrorType) Enum.valueOf(AdErrorType.class, r1);
    }

    public static AdErrorType[] values() {
        AdErrorType[] r3 = (AdErrorType[]) A05.clone();
        String[] r2 = A04;
        String r1 = r2[5];
        String r4 = r2[2];
        if (r1.charAt(28) == r4.charAt(28)) goto L7;
        String[] r5 = A04;
        r5[5] = "pBNFHLUpC4jWXgNLm8u027UOuLKmSmpd";
        r5[2] = "gG1ZcsHEHMfNZyb2FxMGGthk6GnsPN8K";
        return r3;
    L7:
        throw new RuntimeException();
    }
}
