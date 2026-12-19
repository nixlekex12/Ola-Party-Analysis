package com.alibaba.sdk.android.oss.common.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.MimeTypeMap;
import com.alibaba.sdk.android.oss.common.OSSConstants;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.auth.HmacSHA1Signature;
import com.alibaba.sdk.android.oss.common.auth.OSSCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSCustomSignerCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSFederationCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSFederationToken;
import com.alibaba.sdk.android.oss.common.auth.OSSPlainTextAKSKCredentialProvider;
import com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider;
import com.alibaba.sdk.android.oss.exception.InconsistentException;
import com.alibaba.sdk.android.oss.internal.RequestMessage;
import com.alibaba.sdk.android.oss.model.CopyObjectRequest;
import com.alibaba.sdk.android.oss.model.CreateBucketRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketLifecycleRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketLoggingRequest;
import com.alibaba.sdk.android.oss.model.DeleteBucketRequest;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectRequest;
import com.alibaba.sdk.android.oss.model.GetBucketACLRequest;
import com.alibaba.sdk.android.oss.model.GetBucketInfoRequest;
import com.alibaba.sdk.android.oss.model.GetBucketLifecycleRequest;
import com.alibaba.sdk.android.oss.model.GetBucketLoggingRequest;
import com.alibaba.sdk.android.oss.model.GetBucketRefererRequest;
import com.alibaba.sdk.android.oss.model.ListBucketsRequest;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsRequest;
import com.alibaba.sdk.android.oss.model.ListObjectsRequest;
import com.alibaba.sdk.android.oss.model.OSSRequest;
import com.alibaba.sdk.android.oss.model.ObjectMetadata;
import com.alibaba.sdk.android.oss.model.PartETag;
import com.alibaba.sdk.android.oss.model.PutBucketLifecycleRequest;
import com.alibaba.sdk.android.oss.model.PutBucketLoggingRequest;
import com.alibaba.sdk.android.oss.model.PutBucketRefererRequest;
import com.huawei.hms.framework.common.ContainerUtils;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class OSSUtils {
    private static final List<String> SIGNED_PARAMTERS = null;

    private static final enum MetadataDirective extends Enum<MetadataDirective> {
        private static final /* synthetic */ MetadataDirective[] $VALUES = null;
        public static final MetadataDirective COPY = null;
        public static final MetadataDirective REPLACE = null;
        private final String directiveAsString;

        static {
            MetadataDirective r0 = new MetadataDirective("COPY", 0, "COPY");
            COPY = r0;
            MetadataDirective r1 = new MetadataDirective("REPLACE", 1, "REPLACE");
            REPLACE = r1;
            $VALUES = new MetadataDirective[]{r0, r1};
        }

        private MetadataDirective(String r1, int r2, String r3) {
            super(r1, r2);
            this.directiveAsString = r3;
        }

        public static MetadataDirective valueOf(String r1) {
            return (MetadataDirective) Enum.valueOf(MetadataDirective.class, r1);
        }

        public static MetadataDirective[] values() {
            return (MetadataDirective[]) $VALUES.clone();
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.directiveAsString;
        }
    }

    static {
        SIGNED_PARAMTERS = Arrays.asList(new String[]{"bucketInfo", "acl", "uploads", "location", "cors", "logging", "website", "referer", "lifecycle", "delete", "append", "uploadId", "partNumber", "security-token", "position", "response-cache-control", "response-content-disposition", "response-content-encoding", "response-content-language", "response-content-type", "response-expires", "x-oss-process", "sequential", "symlink", "restore"});
    }

    public OSSUtils() {
    }

    public static void addDateHeader(Map<String, String> r0, String r1, Date r2) {
        if (r2 == null) goto L5;
        r0.put(r1, DateUtil.formatRfc822Date(r2));
        return;
    }

    public static void addHeader(Map<String, String> r0, String r1, String r2) {
        if (r2 == null) goto L5;
        r0.put(r1, r2);
        return;
    }

    public static void addStringListHeader(Map<String, String> r1, String r2, List<String> r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (r3.isEmpty() == true) goto L8;
        r1.put(r2, join(r3));
        return;
    }

    public static void assertTrue(boolean r0, String r1) {
        if (r0 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(r1);
    }

    public static String buildBaseLogInfo(Context r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("=====[device info]=====\n");
        r0.append("[INFO]: android_version：" + Build.VERSION.RELEASE + "\n");
        r0.append("[INFO]: mobile_model：" + Build.MODEL + "\n");
        String r1 = getOperatorName(r5);
        if (TextUtils.isEmpty(r1) == true) goto L5;
        r0.append("[INFO]: operator_name：" + r1 + "\n");
    L5:
        NetworkInfo r6 = ((ConnectivityManager) r5.getSystemService("connectivity")).getActiveNetworkInfo();
        if (r6 != null) goto L8;
    L10:
        String r2 = "unconnected";
        String r7 = "unknown";
    L11:
        r0.append("[INFO]: network_state：" + r2 + "\n");
        StringBuilder r3 = new StringBuilder();
        r3.append("[INFO]: network_type：");
        r3.append(r7);
        r0.append(r3.toString());
        return r0.toString();
    L8:
        if (r6.getState() != NetworkInfo.State.CONNECTED) goto L10;
        r7 = r6.getTypeName() + " ";
        r2 = "connected";
        goto L11
    }

    public static String buildCanonicalString(RequestMessage r10) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r10.getMethod().toString() + "\n");
        Map r1 = r10.getHeaders();
        TreeMap r3 = new TreeMap();
        if (r1 == null) goto L20;
        Iterator r2 = r1.entrySet().iterator();
    L6:
        if (r2.hasNext() == false) goto L20;
        Map.Entry r7 = (Map.Entry) r2.next();
        if (r7.getKey() == null) goto L6;
        String r8 = ((String) r7.getKey()).toLowerCase();
        if (r8.equals("Content-Type".toLowerCase()) == true) goto L18;
        if (r8.equals("Content-MD5".toLowerCase()) == true) goto L18;
        if (r8.equals("Date".toLowerCase()) == true) goto L18;
        if (r8.startsWith("x-oss-") == false) goto L6;
    L18:
        r3.put(r8, ((String) r7.getValue()).trim());
    L20:
        if (r3.containsKey("Content-Type".toLowerCase()) == true) goto L23;
        r3.put("Content-Type".toLowerCase(), "");
    L23:
        if (r3.containsKey("Content-MD5".toLowerCase()) == true) goto L25;
        r3.put("Content-MD5".toLowerCase(), "");
    L25:
        Iterator r4 = r3.entrySet().iterator();
    L27:
        if (r4.hasNext() == false) goto L32;
        Map.Entry r5 = (Map.Entry) r4.next();
        String r6 = (String) r5.getKey();
        Object r9 = r5.getValue();
        if (r6.startsWith("x-oss-") == false) goto L31;
        r0.append(r6);
        r0.append(':');
    L31:
        r0.append(r9);
        r0.append("\n");
        goto L27
    L32:
        r0.append(buildCanonicalizedResource(r10.getBucketName(), r10.getObjectKey(), r10.getParameters()));
        return r0.toString();
    }

    public static String buildCanonicalizedResource(String r2, String r3, Map<String, String> r4) {
        String r0 = "/";
        if (r2 != null) goto L6;
        if (r3 != null) goto L6;
    L10:
        return buildCanonicalizedResource(r0, r4);
    L6:
        if (r3 != null) goto L8;
        r0 = "/" + r2 + "/";
        goto L10
    L8:
        r0 = "/" + r2 + "/" + r3;
        goto L10
    }

    public static String buildCanonicalizedResource(String r6, Map<String, String> r7) {
        StringBuilder r0 = new StringBuilder();
        r0.append(r6);
        if (r7 == null) goto L15;
        String[] r8 = (String[]) r7.keySet().toArray(new String[r7.size()]);
        Arrays.sort(r8);
        char r1 = '?';
        int r2 = r8.length;
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L15;
        String r4 = r8[r3];
        if (SIGNED_PARAMTERS.contains(r4) == false) goto L13;
        r0.append(r1);
        r0.append(r4);
        String r5 = r7.get(r4);
        if (isEmptyString(r5) == true) goto L12;
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(r5);
    L12:
        r1 = '&';
    L13:
        r3 = r3 + 1;
    L15:
        return r0.toString();
    }

    public static String buildImagePersistentBody(String r3, String r4, String r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("x-oss-process=");
        if (r5.startsWith("image/") == true) goto L6;
        r0.append("image/");
    L6:
        r0.append(r5);
        r0.append("|sys/");
        if (TextUtils.isEmpty(r3) == false) goto L9;
    L11:
        String r6 = r0.toString();
        OSSLog.logDebug("ImagePersistent body : " + r6);
        return r6;
    L9:
        if (TextUtils.isEmpty(r4) == true) goto L11;
        String r7 = Base64.encodeToString(r3.getBytes(), 2);
        String r8 = Base64.encodeToString(r4.getBytes(), 2);
        r0.append("saveas,o_");
        r0.append(r8);
        r0.append(",b_");
        r0.append(r7);
        goto L11
    }

    public static String buildTriggerCallbackBody(Map<String, String> r3, Map<String, String> r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("x-oss-process=trigger/callback,callback_");
        if (r3 != null) goto L5;
    L7:
        r0.append(",callback-var_");
        if (r4 == null) goto L13;
        if (r4.size() <= 0) goto L13;
        r0.append(Base64.encodeToString(new JSONObject(r4).toString().getBytes(), 2));
    L13:
        return r0.toString();
    L5:
        if (r3.size() <= 0) goto L7;
        r0.append(Base64.encodeToString(new JSONObject(r3).toString().getBytes(), 2));
        goto L7
    }

    public static String buildXMLFromPartEtagList(List<PartETag> r4) {
        StringBuilder r0 = new StringBuilder();
        r0.append("<CompleteMultipartUpload>\n");
        Iterator<PartETag> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        PartETag r1 = r5.next();
        r0.append("<Part>\n");
        r0.append("<PartNumber>" + r1.getPartNumber() + "</PartNumber>\n");
        r0.append("<ETag>" + r1.getETag() + "</ETag>\n");
        r0.append("</Part>\n");
        goto L4
    L6:
        r0.append("</CompleteMultipartUpload>\n");
        return r0.toString();
    }

    public static void checkChecksum(Long r1, Long r2, String r3) throws InconsistentException {
        if (r1 == null) goto L9;
        if (r2 != null) goto L5;
        return;
    L5:
        if (r1.equals(r2) == false) goto L8;
        return;
    L8:
        throw new InconsistentException(r1, r2, r3);
    }

    public static boolean checkParamRange(long r2, long r4, boolean r6, long r7, boolean r9) {
        if (r6 == false) goto L11;
        if (r9 == false) goto L11;
        if (r4 <= r2) goto L8;
    L10:
        return false;
    L8:
        if (r2 > r7) goto L10;
        return true;
    L11:
        if (r6 == false) goto L19;
        if (r9 == true) goto L19;
        if (r4 <= r2) goto L16;
    L18:
        return false;
    L16:
        if (r2 >= r7) goto L18;
        return true;
    L19:
        if (r6 == true) goto L28;
        if (r9 == true) goto L28;
        if (r4 < r2) goto L24;
    L26:
        return false;
    L24:
        if (r2 >= r7) goto L26;
        return true;
    L28:
        if (r4 < r2) goto L30;
    L32:
        return false;
    L30:
        if (r2 > r7) goto L32;
        return true;
    }

    public static String determineContentType(String r2, String r3, String r4) {
        if (r2 == null) goto L4;
        return r2;
    L4:
        MimeTypeMap r5 = MimeTypeMap.getSingleton();
        if (r3 == null) goto L9;
        String r6 = r5.getMimeTypeFromExtension(r3.substring(r3.lastIndexOf(46) + 1));
        if (r6 == null) goto L9;
        return r6;
    L9:
        if (r4 == null) goto L13;
        String r7 = r5.getMimeTypeFromExtension(r4.substring(r4.lastIndexOf(46) + 1));
        if (r7 == null) goto L15;
        return r7;
    L15:
        return "application/octet-stream";
    L13:
        return "application/octet-stream";
    }

    public static boolean doesBucketNameValid(OSSRequest r0) {
        if ((r0 instanceof ListBucketsRequest) == false) goto L6;
        return false;
    L6:
        return true;
    }

    public static boolean doesRequestNeedObjectKey(OSSRequest r2) {
        if ((r2 instanceof ListObjectsRequest) == false) goto L5;
        return false;
    L5:
        if ((r2 instanceof ListBucketsRequest) == false) goto L7;
        return false;
    L7:
        if ((r2 instanceof CreateBucketRequest) == false) goto L9;
        return false;
    L9:
        if ((r2 instanceof DeleteBucketRequest) == false) goto L11;
        return false;
    L11:
        if ((r2 instanceof GetBucketInfoRequest) == false) goto L13;
        return false;
    L13:
        if ((r2 instanceof GetBucketACLRequest) == false) goto L15;
        return false;
    L15:
        if ((r2 instanceof DeleteMultipleObjectRequest) == false) goto L17;
        return false;
    L17:
        if ((r2 instanceof ListMultipartUploadsRequest) == false) goto L19;
        return false;
    L19:
        if ((r2 instanceof GetBucketRefererRequest) == false) goto L21;
        return false;
    L21:
        if ((r2 instanceof PutBucketRefererRequest) == true) goto L49;
        boolean r0 = r2 instanceof PutBucketLoggingRequest;
        if (r0 == true) goto L50;
        boolean r1 = r2 instanceof GetBucketLoggingRequest;
        if (r1 == true) goto L51;
        if (r0 == true) goto L52;
        if (r1 == false) goto L29;
        return false;
    L29:
        if ((r2 instanceof DeleteBucketLoggingRequest) == false) goto L31;
        return false;
    L31:
        if ((r2 instanceof PutBucketLifecycleRequest) == false) goto L33;
        return false;
    L33:
        if ((r2 instanceof GetBucketLifecycleRequest) == false) goto L35;
        return false;
    L35:
        if ((r2 instanceof DeleteBucketLifecycleRequest) == true) goto L57;
        return true;
    L57:
        return false;
    L52:
        return false;
    L51:
        return false;
    L50:
        return false;
    L49:
        return false;
    }

    public static void ensureBucketNameValid(String r1) {
        if (validateBucketName(r1) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("The bucket name is invalid. \nA bucket name must: \n1) be comprised of lower-case characters, numbers or dash(-); \n2) start with lower case or numbers; \n3) be between 3-63 characters long. ");
    }

    public static void ensureObjectKeyValid(String r1) {
        if (validateObjectKey(r1) == false) goto L6;
        return;
    L6:
        throw new IllegalArgumentException("The object key is invalid. \nAn object name should be: \n1) between 1 - 1023 bytes long when encoded as UTF-8 \n2) cannot contain LF or CR or unsupported chars in XML1.0, \n3) cannot begin with \"/\" or \"\\\".");
    }

    public static void ensureRequestValid(OSSRequest r1, RequestMessage r2) {
        if (doesBucketNameValid(r1) == false) goto L6;
        ensureBucketNameValid(r2.getBucketName());
    L6:
        if (doesRequestNeedObjectKey(r1) == false) goto L9;
        ensureObjectKeyValid(r2.getObjectKey());
    L9:
        if ((r1 instanceof CopyObjectRequest) == false) goto L12;
        ensureObjectKeyValid(((CopyObjectRequest) r1).getDestinationKey());
        return;
    }

    private static String getOperatorName(Context r1) {
        String r2 = ((TelephonyManager) r1.getSystemService("phone")).getSimOperator();
        if (r2 != null) goto L5;
        return "";
    L5:
        if (r2.equals("46000") == false) goto L7;
    L15:
        return "CMCC";
    L7:
        if (r2.equals("46002") == true) goto L15;
        if (r2.equals("46001") == false) goto L13;
        return "CUCC";
    L13:
        if (r2.equals("46003") == false) goto L19;
        return "CTCC";
    L19:
        return r2;
    }

    public static boolean isCname(String r6) {
        String[] r0 = OSSConstants.DEFAULT_CNAME_EXCLUDE_LIST;
        int r1 = r0.length;
        int r3 = 0;
    L3:
        if (r3 >= r1) goto L8;
        String r4 = r0[r3];
        if (r6.toLowerCase().endsWith(r4) == true) goto L6;
        r3 = r3 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    public static boolean isEmptyString(String r0) {
        return TextUtils.isEmpty(r0);
    }

    public static boolean isInCustomCnameExcludeList(String r1, List<String> r2) {
        Iterator<String> r3 = r2.iterator();
    L4:
        if (r3.hasNext() == false) goto L9;
        if (r1.endsWith(r3.next().toLowerCase()) == false) goto L4;
        return true;
    L9:
        return false;
    }

    public static boolean isOssOriginHost(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L5;
        return false;
    L5:
        String[] r0 = OSSConstants.OSS_ORIGN_HOST;
        int r2 = r0.length;
        int r3 = 0;
    L6:
        if (r3 >= r2) goto L12;
        String r4 = r0[r3];
        if (r6.toLowerCase().endsWith(r4) == true) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    public static boolean isValidateIP(String r2) throws Exception {
        if (r2 == null) goto L11;
        if (r2.equals(InetAddress.getByName(r2).getHostAddress()) == false) goto L9;
        return true;
    L9:
        return false;
    L11:
        throw new Exception("host is null");
    }

    public static String join(List<String> r3) {
        StringBuilder r0 = new StringBuilder();
        Iterator<String> r4 = r3.iterator();
        boolean r1 = true;
    L4:
        if (r4.hasNext() == false) goto L10;
        String r2 = r4.next();
        if (r1 == true) goto L8;
        r0.append(", ");
    L8:
        r0.append(r2);
        r1 = false;
        goto L4
    L10:
        return r0.toString();
    }

    public static String paramToQueryString(Map<String, String> r4, String r5) {
        if (r4 != null) goto L4;
        return null;
    L4:
        if (r4.isEmpty() == true) goto L23;
        StringBuilder r0 = new StringBuilder();
        boolean r1 = true;
        Iterator<Map.Entry<String, String>> r6 = r4.entrySet().iterator();
    L8:
        if (r6.hasNext() == false) goto L17;
        Map.Entry<String, String> r2 = r6.next();
        String r3 = r2.getKey();
        String r7 = r2.getValue();
        if (r1 == true) goto L12;
        r0.append(ContainerUtils.FIELD_DELIMITER);
    L12:
        r0.append(HttpUtil.urlEncode(r3, r5));
        if (isEmptyString(r7) == true) goto L15;
        r0.append(ContainerUtils.KEY_VALUE_DELIMITER);
        r0.append(HttpUtil.urlEncode(r7, r5));
    L15:
        r1 = false;
        goto L8
    L17:
        return r0.toString();
    L23:
        return null;
    }

    public static void populateCopyObjectHeaders(CopyObjectRequest r3, Map<String, String> r4) {
        r4.put("x-oss-copy-source", "/" + r3.getSourceBucketName() + "/" + HttpUtil.urlEncode(r3.getSourceKey(), "utf-8"));
        addDateHeader(r4, "x-oss-copy-source-if-modified-since", r3.getModifiedSinceConstraint());
        addDateHeader(r4, "x-oss-copy-source-if-unmodified-since", r3.getUnmodifiedSinceConstraint());
        addStringListHeader(r4, "x-oss-copy-source-if-match", r3.getMatchingETagConstraints());
        addStringListHeader(r4, "x-oss-copy-source-if-none-match", r3.getNonmatchingEtagConstraints());
        addHeader(r4, "x-oss-server-side-encryption", r3.getServerSideEncryption());
        ObjectMetadata r5 = r3.getNewObjectMetadata();
        if (r5 == null) goto L5;
        r4.put("x-oss-metadata-directive", MetadataDirective.REPLACE.toString());
        populateRequestMetadata(r4, r5);
    L5:
        removeHeader(r4, "Content-Length");
    }

    public static void populateListBucketRequestParameters(ListBucketsRequest r2, Map<String, String> r3) {
        if (r2.getPrefix() == null) goto L6;
        r3.put("prefix", r2.getPrefix());
    L6:
        if (r2.getMarker() == null) goto L9;
        r3.put("marker", r2.getMarker());
    L9:
        if (r2.getMaxKeys() == null) goto L12;
        r3.put("max-keys", Integer.toString(r2.getMaxKeys().intValue()));
        return;
    }

    public static void populateListMultipartUploadsRequestParameters(ListMultipartUploadsRequest r2, Map<String, String> r3) {
        if (r2.getDelimiter() == null) goto L6;
        r3.put("delimiter", r2.getDelimiter());
    L6:
        if (r2.getMaxUploads() == null) goto L9;
        r3.put("max-uploads", Integer.toString(r2.getMaxUploads().intValue()));
    L9:
        if (r2.getKeyMarker() == null) goto L12;
        r3.put("key-marker", r2.getKeyMarker());
    L12:
        if (r2.getPrefix() == null) goto L15;
        r3.put("prefix", r2.getPrefix());
    L15:
        if (r2.getUploadIdMarker() == null) goto L18;
        r3.put("upload-id-marker", r2.getUploadIdMarker());
    L18:
        if (r2.getEncodingType() == null) goto L21;
        r3.put("encoding-type", r2.getEncodingType());
        return;
    }

    public static void populateListObjectsRequestParameters(ListObjectsRequest r2, Map<String, String> r3) {
        if (r2.getPrefix() == null) goto L6;
        r3.put("prefix", r2.getPrefix());
    L6:
        if (r2.getMarker() == null) goto L9;
        r3.put("marker", r2.getMarker());
    L9:
        if (r2.getDelimiter() == null) goto L12;
        r3.put("delimiter", r2.getDelimiter());
    L12:
        if (r2.getMaxKeys() == null) goto L15;
        r3.put("max-keys", Integer.toString(r2.getMaxKeys().intValue()));
    L15:
        if (r2.getEncodingType() == null) goto L18;
        r3.put("encoding-type", r2.getEncodingType());
        return;
    }

    public static String populateMapToBase64JsonString(Map<String, String> r1) {
        return Base64.encodeToString(new JSONObject(r1).toString().getBytes(), 2);
    }

    public static void populateRequestMetadata(Map<String, String> r3, ObjectMetadata r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        Map<String, Object> r0 = r4.getRawMetadata();
        if (r0 == null) goto L10;
        Iterator<Map.Entry<String, Object>> r1 = r0.entrySet().iterator();
    L8:
        if (r1.hasNext() == false) goto L10;
        Map.Entry<String, Object> r2 = r1.next();
        r3.put(r2.getKey(), r2.getValue().toString());
    L10:
        Map<String, String> r5 = r4.getUserMetadata();
        if (r5 == null) goto L21;
        Iterator<Map.Entry<String, String>> r6 = r5.entrySet().iterator();
    L14:
        if (r6.hasNext() == false) goto L26;
        Map.Entry<String, String> r7 = r6.next();
        String r8 = r7.getKey();
        String r9 = r7.getValue();
        if (r8 == null) goto L18;
        r8 = r8.trim();
    L18:
        if (r9 == null) goto L20;
        r9 = r9.trim();
    L20:
        r3.put(r8, r9);
        goto L14
    L26:
        return;
    }

    public static void removeHeader(Map<String, String> r1, String r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (r1.containsKey(r2) == false) goto L8;
        r1.remove(r2);
        return;
    }

    public static String sign(String r1, String r2, String r3) {
        return "OSS " + r1 + ":" + new HmacSHA1Signature().computeSignature(r2, r3).trim();
    L5:
        e = move-exception;
        throw new IllegalStateException("Compute signature failed!", e);
    }

    public static void signRequest(RequestMessage r6) throws Exception {
        OSSLog.logDebug("signRequest start");
        if (r6.isAuthorizationRequired() == true) goto L6;
        return;
    L6:
        if (r6.getCredentialProvider() == null) goto L34;
        OSSCredentialProvider r0 = r6.getCredentialProvider();
        OSSFederationToken r1 = null;
        boolean r2 = r0 instanceof OSSFederationCredentialProvider;
        if (r2 == false) goto L15;
        r1 = ((OSSFederationCredentialProvider) r0).getValidFederationToken();
        if (r1 != null) goto L17;
        OSSLog.logError("Can't get a federation token");
        throw new IOException("Can't get a federation token");
    L17:
        r6.getHeaders().put("x-oss-security-token", r1.getSecurityToken());
    L18:
        String r3 = buildCanonicalString(r6);
        OSSLog.logDebug("get contentToSign");
        if (r2 == false) goto L21;
    L30:
        String r4 = sign(r1.getTempAK(), r1.getTempSK(), r3);
    L31:
        OSSLog.logDebug("signed content: " + r3 + "   \n ---------   signature: " + r4, false);
        OSSLog.logDebug("get signature");
        r6.getHeaders().put("Authorization", r4);
        return;
    L21:
        if ((r0 instanceof OSSStsTokenCredentialProvider) == true) goto L30;
        if ((r0 instanceof OSSPlainTextAKSKCredentialProvider) == false) goto L27;
        OSSPlainTextAKSKCredentialProvider r5 = (OSSPlainTextAKSKCredentialProvider) r0;
        r4 = sign(r5.getAccessKeyId(), r5.getAccessKeySecret(), r3);
        goto L31
    L27:
        if ((r0 instanceof OSSCustomSignerCredentialProvider) == false) goto L29;
        r4 = ((OSSCustomSignerCredentialProvider) r0).signContent(r3);
        goto L31
    L29:
        r4 = "---initValue---";
        goto L31
    L15:
        if ((r0 instanceof OSSStsTokenCredentialProvider) == false) goto L18;
        r1 = r0.getFederationToken();
        goto L17
    L34:
        throw new IllegalStateException("当前CredentialProvider为空！！！\n1. 请检查您是否在初始化OSSService时设置CredentialProvider;\n2. 如果您bucket为公共权限，请确认获取到Bucket后已经调用Bucket中接口声明ACL;");
    }

    public static boolean validateBucketName(String r1) {
        if (r1 != null) goto L6;
        return false;
    L6:
        return r1.matches("^[a-z0-9][a-z0-9\\-]{1,61}[a-z0-9]$");
    }

    public static boolean validateObjectKey(String r5) {
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5.length() > 0) goto L8;
    L26:
        return false;
    L8:
        if (r5.length() > 1023) goto L26;
        r5.getBytes("utf-8");     // Catch: UnsupportedEncodingException -> L27
        char[] r6 = r5.toCharArray();
        char r1 = r6[0];
        if (r1 == '/') goto L26;
        if (r1 == '\\') goto L26;
        int r2 = r6.length;
        int r3 = 0;
    L17:
        if (r3 >= r2) goto L24;
        char r4 = r6[r3];
        if (r4 == '\t') goto L23;
        if (r4 >= ' ') goto L23;
        return false;
    L23:
        r3 = r3 + 1;
        goto L17
    L24:
        return true;
    }
}
