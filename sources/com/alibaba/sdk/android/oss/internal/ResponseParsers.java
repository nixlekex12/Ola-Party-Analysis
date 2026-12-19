package com.alibaba.sdk.android.oss.internal;

import android.text.TextUtils;
import android.util.Xml;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.utils.CRC64;
import com.alibaba.sdk.android.oss.common.utils.DateUtil;
import com.alibaba.sdk.android.oss.common.utils.OSSUtils;
import com.alibaba.sdk.android.oss.model.AbortMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.AppendObjectResult;
import com.alibaba.sdk.android.oss.model.BucketLifecycleRule;
import com.alibaba.sdk.android.oss.model.CompleteMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.CopyObjectResult;
import com.alibaba.sdk.android.oss.model.CreateBucketResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketLifecycleResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketLoggingResult;
import com.alibaba.sdk.android.oss.model.DeleteBucketResult;
import com.alibaba.sdk.android.oss.model.DeleteMultipleObjectResult;
import com.alibaba.sdk.android.oss.model.DeleteObjectResult;
import com.alibaba.sdk.android.oss.model.GetBucketACLResult;
import com.alibaba.sdk.android.oss.model.GetBucketInfoResult;
import com.alibaba.sdk.android.oss.model.GetBucketLifecycleResult;
import com.alibaba.sdk.android.oss.model.GetBucketLoggingResult;
import com.alibaba.sdk.android.oss.model.GetBucketRefererResult;
import com.alibaba.sdk.android.oss.model.GetObjectACLResult;
import com.alibaba.sdk.android.oss.model.GetObjectResult;
import com.alibaba.sdk.android.oss.model.GetSymlinkResult;
import com.alibaba.sdk.android.oss.model.HeadObjectResult;
import com.alibaba.sdk.android.oss.model.ImagePersistResult;
import com.alibaba.sdk.android.oss.model.InitiateMultipartUploadResult;
import com.alibaba.sdk.android.oss.model.ListBucketsResult;
import com.alibaba.sdk.android.oss.model.ListMultipartUploadsResult;
import com.alibaba.sdk.android.oss.model.ListObjectsResult;
import com.alibaba.sdk.android.oss.model.ListPartsResult;
import com.alibaba.sdk.android.oss.model.OSSBucketSummary;
import com.alibaba.sdk.android.oss.model.OSSObjectSummary;
import com.alibaba.sdk.android.oss.model.OSSResult;
import com.alibaba.sdk.android.oss.model.ObjectMetadata;
import com.alibaba.sdk.android.oss.model.Owner;
import com.alibaba.sdk.android.oss.model.PartSummary;
import com.alibaba.sdk.android.oss.model.PutBucketLifecycleResult;
import com.alibaba.sdk.android.oss.model.PutBucketLoggingResult;
import com.alibaba.sdk.android.oss.model.PutBucketRefererResult;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.alibaba.sdk.android.oss.model.PutSymlinkResult;
import com.alibaba.sdk.android.oss.model.RestoreObjectResult;
import com.alibaba.sdk.android.oss.model.TriggerCallbackResult;
import com.alibaba.sdk.android.oss.model.UploadPartResult;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class ResponseParsers {

    public static final class AbortMultipartUploadResponseParser extends AbstractResponseParser<AbortMultipartUploadResult> {
        public AbortMultipartUploadResponseParser() {
        }

        public AbortMultipartUploadResult parseData(ResponseMessage r1, AbortMultipartUploadResult r2) throws Exception {
            return r2;
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (AbortMultipartUploadResult) r2);
        }
    }

    public static final class AppendObjectResponseParser extends AbstractResponseParser<AppendObjectResult> {
        public AppendObjectResponseParser() {
        }

        public AppendObjectResult parseData(ResponseMessage r3, AppendObjectResult r4) throws IOException {
            String r0 = (String) r3.getHeaders().get("x-oss-next-append-position");
            if (r0 == null) goto L5;
            r4.setNextPosition(Long.valueOf(r0));
        L5:
            r4.setObjectCRC64((String) r3.getHeaders().get("x-oss-hash-crc64ecma"));
            return r4;
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (AppendObjectResult) r2);
        }
    }

    public static final class CompleteMultipartUploadResponseParser extends AbstractResponseParser<CompleteMultipartUploadResult> {
        public CompleteMultipartUploadResponseParser() {
        }

        public CompleteMultipartUploadResult parseData(ResponseMessage r3, CompleteMultipartUploadResult r4) throws Exception {
            if (((String) r3.getHeaders().get("Content-Type")).equals("application/xml") == true) goto L9;
            String r5 = r3.getResponse().body().string();
            if (TextUtils.isEmpty(r5) == true) goto L10;
            r4.setServerCallbackReturnBody(r5);
            return r4;
        L10:
            return r4;
        L9:
            return ResponseParsers.access$1100(r3.getContent(), r4);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (CompleteMultipartUploadResult) r2);
        }
    }

    public static final class CopyObjectResponseParser extends AbstractResponseParser<CopyObjectResult> {
        public CopyObjectResponseParser() {
        }

        public CopyObjectResult parseData(ResponseMessage r1, CopyObjectResult r2) throws Exception {
            return ResponseParsers.access$100(r1.getContent(), r2);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (CopyObjectResult) r2);
        }
    }

    public static final class CreateBucketResponseParser extends AbstractResponseParser<CreateBucketResult> {
        public CreateBucketResponseParser() {
        }

        public CreateBucketResult parseData(ResponseMessage r2, CreateBucketResult r3) throws Exception {
            if (r3.getResponseHeader().containsKey("Location") == false) goto L5;
            r3.bucketLocation = r3.getResponseHeader().get("Location");
        L5:
            return r3;
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (CreateBucketResult) r2);
        }
    }

    public static final class DeleteBucketLifecycleResponseParser extends AbstractResponseParser<DeleteBucketLifecycleResult> {
        public DeleteBucketLifecycleResponseParser() {
        }

        public DeleteBucketLifecycleResult parseData(ResponseMessage r1, DeleteBucketLifecycleResult r2) throws Exception {
            return r2;
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (DeleteBucketLifecycleResult) r2);
        }
    }

    public static final class DeleteBucketLoggingResponseParser extends AbstractResponseParser<DeleteBucketLoggingResult> {
        public DeleteBucketLoggingResponseParser() {
        }

        public DeleteBucketLoggingResult parseData(ResponseMessage r1, DeleteBucketLoggingResult r2) throws Exception {
            return r2;
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (DeleteBucketLoggingResult) r2);
        }
    }

    public static final class DeleteBucketResponseParser extends AbstractResponseParser<DeleteBucketResult> {
        public DeleteBucketResponseParser() {
        }

        public DeleteBucketResult parseData(ResponseMessage r1, DeleteBucketResult r2) throws Exception {
            return r2;
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (DeleteBucketResult) r2);
        }
    }

    public static final class DeleteMultipleObjectResponseParser extends AbstractResponseParser<DeleteMultipleObjectResult> {
        public DeleteMultipleObjectResponseParser() {
        }

        DeleteMultipleObjectResult parseData(ResponseMessage r1, DeleteMultipleObjectResult r2) throws Exception {
            return ResponseParsers.access$700(r1.getContent(), r2);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (DeleteMultipleObjectResult) r2);
        }
    }

    public static final class DeleteObjectResponseParser extends AbstractResponseParser<DeleteObjectResult> {
        public DeleteObjectResponseParser() {
        }

        public DeleteObjectResult parseData(ResponseMessage r1, DeleteObjectResult r2) throws Exception {
            return r2;
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (DeleteObjectResult) r2);
        }
    }

    public static final class GetBucketACLResponseParser extends AbstractResponseParser<GetBucketACLResult> {
        public GetBucketACLResponseParser() {
        }

        public GetBucketACLResult parseData(ResponseMessage r1, GetBucketACLResult r2) throws Exception {
            return ResponseParsers.access$300(r1.getContent(), r2);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (GetBucketACLResult) r2);
        }
    }

    public static final class GetBucketInfoResponseParser extends AbstractResponseParser<GetBucketInfoResult> {
        public GetBucketInfoResponseParser() {
        }

        public GetBucketInfoResult parseData(ResponseMessage r1, GetBucketInfoResult r2) throws Exception {
            return ResponseParsers.access$200(r1.getContent(), r2);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (GetBucketInfoResult) r2);
        }
    }

    public static final class GetBucketLifecycleResponseParser extends AbstractResponseParser<GetBucketLifecycleResult> {
        public GetBucketLifecycleResponseParser() {
        }

        public GetBucketLifecycleResult parseData(ResponseMessage r1, GetBucketLifecycleResult r2) throws Exception {
            return ResponseParsers.access$600(r1.getContent(), r2);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (GetBucketLifecycleResult) r2);
        }
    }

    public static final class GetBucketLoggingResponseParser extends AbstractResponseParser<GetBucketLoggingResult> {
        public GetBucketLoggingResponseParser() {
        }

        public GetBucketLoggingResult parseData(ResponseMessage r1, GetBucketLoggingResult r2) throws Exception {
            return ResponseParsers.access$500(r1.getContent(), r2);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (GetBucketLoggingResult) r2);
        }
    }

    public static final class GetBucketRefererResponseParser extends AbstractResponseParser<GetBucketRefererResult> {
        public GetBucketRefererResponseParser() {
        }

        public GetBucketRefererResult parseData(ResponseMessage r1, GetBucketRefererResult r2) throws Exception {
            return ResponseParsers.access$400(r1.getContent(), r2);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (GetBucketRefererResult) r2);
        }
    }

    public static final class GetObjectACLResponseParser extends AbstractResponseParser<GetObjectACLResult> {
        public GetObjectACLResponseParser() {
        }

        GetObjectACLResult parseData(ResponseMessage r1, GetObjectACLResult r2) throws Exception {
            return ResponseParsers.access$000(r1.getContent(), r2);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (GetObjectACLResult) r2);
        }
    }

    public static final class GetObjectResponseParser extends AbstractResponseParser<GetObjectResult> {
        public GetObjectResponseParser() {
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public boolean needCloseResponse() {
            return false;
        }

        public GetObjectResult parseData(ResponseMessage r10, GetObjectResult r11) throws Exception {
            r11.setMetadata(ResponseParsers.parseObjectMetadata(r11.getResponseHeader()));
            r11.setContentLength(r10.getContentLength());
            if (r10.getRequest().isCheckCRC64() == false) goto L5;
            r11.setObjectContent(new CheckCRC64DownloadInputStream(r10.getContent(), new CRC64(), r10.getContentLength(), r11.getServerCRC().longValue(), r11.getRequestId()));
        L6:
            return r11;
        L5:
            r11.setObjectContent(r10.getContent());
            goto L6
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (GetObjectResult) r2);
        }
    }

    public static final class GetSymlinkResponseParser extends AbstractResponseParser<GetSymlinkResult> {
        public GetSymlinkResponseParser() {
        }

        GetSymlinkResult parseData(ResponseMessage r2, GetSymlinkResult r3) throws Exception {
            r3.setTargetObjectName((String) r2.getHeaders().get("x-oss-symlink-target"));
            return r3;
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (GetSymlinkResult) r2);
        }
    }

    public static final class HeadObjectResponseParser extends AbstractResponseParser<HeadObjectResult> {
        public HeadObjectResponseParser() {
        }

        public HeadObjectResult parseData(ResponseMessage r1, HeadObjectResult r2) throws Exception {
            r2.setMetadata(ResponseParsers.parseObjectMetadata(r2.getResponseHeader()));
            return r2;
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (HeadObjectResult) r2);
        }
    }

    public static final class ImagePersistResponseParser extends AbstractResponseParser<ImagePersistResult> {
        public ImagePersistResponseParser() {
        }

        public ImagePersistResult parseData(ResponseMessage r1, ImagePersistResult r2) throws Exception {
            return r2;
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (ImagePersistResult) r2);
        }
    }

    public static final class InitMultipartResponseParser extends AbstractResponseParser<InitiateMultipartUploadResult> {
        public InitMultipartResponseParser() {
        }

        public InitiateMultipartUploadResult parseData(ResponseMessage r1, InitiateMultipartUploadResult r2) throws Exception {
            return ResponseParsers.access$1000(r1.getContent(), r2);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (InitiateMultipartUploadResult) r2);
        }
    }

    public static final class ListBucketResponseParser extends AbstractResponseParser<ListBucketsResult> {
        public ListBucketResponseParser() {
        }

        ListBucketsResult parseData(ResponseMessage r1, ListBucketsResult r2) throws Exception {
            return ResponseParsers.access$900(r1.getContent(), r2);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (ListBucketsResult) r2);
        }
    }

    public static final class ListMultipartUploadsResponseParser extends AbstractResponseParser<ListMultipartUploadsResult> {
        public ListMultipartUploadsResponseParser() {
        }

        public ListMultipartUploadsResult parseData(ResponseMessage r1, ListMultipartUploadsResult r2) throws Exception {
            return r2.parseData(r1);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (ListMultipartUploadsResult) r2);
        }
    }

    public static final class ListObjectsResponseParser extends AbstractResponseParser<ListObjectsResult> {
        public ListObjectsResponseParser() {
        }

        public ListObjectsResult parseData(ResponseMessage r1, ListObjectsResult r2) throws Exception {
            return ResponseParsers.access$800(r1.getContent(), r2);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (ListObjectsResult) r2);
        }
    }

    public static final class ListPartsResponseParser extends AbstractResponseParser<ListPartsResult> {
        public ListPartsResponseParser() {
        }

        public ListPartsResult parseData(ResponseMessage r1, ListPartsResult r2) throws Exception {
            return ResponseParsers.access$1200(r1.getContent(), r2);
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (ListPartsResult) r2);
        }
    }

    public static final class PutBucketLifecycleResponseParser extends AbstractResponseParser<PutBucketLifecycleResult> {
        public PutBucketLifecycleResponseParser() {
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (PutBucketLifecycleResult) r2);
        }

        public PutBucketLifecycleResult parseData(ResponseMessage r1, PutBucketLifecycleResult r2) throws Exception {
            return r2;
        }
    }

    public static final class PutBucketLoggingResponseParser extends AbstractResponseParser<PutBucketLoggingResult> {
        public PutBucketLoggingResponseParser() {
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (PutBucketLoggingResult) r2);
        }

        public PutBucketLoggingResult parseData(ResponseMessage r1, PutBucketLoggingResult r2) throws Exception {
            return r2;
        }
    }

    public static final class PutBucketRefererResponseParser extends AbstractResponseParser<PutBucketRefererResult> {
        public PutBucketRefererResponseParser() {
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (PutBucketRefererResult) r2);
        }

        public PutBucketRefererResult parseData(ResponseMessage r1, PutBucketRefererResult r2) throws Exception {
            return r2;
        }
    }

    public static final class PutObjectResponseParser extends AbstractResponseParser<PutObjectResult> {
        public PutObjectResponseParser() {
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (PutObjectResult) r2);
        }

        public PutObjectResult parseData(ResponseMessage r3, PutObjectResult r4) throws IOException {
            r4.setETag(ResponseParsers.trimQuotes((String) r3.getHeaders().get("ETag")));
            String r5 = r3.getResponse().body().string();
            if (TextUtils.isEmpty(r5) == true) goto L5;
            r4.setServerCallbackReturnBody(r5);
        L5:
            return r4;
        }
    }

    public static final class PutSymlinkResponseParser extends AbstractResponseParser<PutSymlinkResult> {
        public PutSymlinkResponseParser() {
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (PutSymlinkResult) r2);
        }

        PutSymlinkResult parseData(ResponseMessage r1, PutSymlinkResult r2) throws Exception {
            return r2;
        }
    }

    public static final class RestoreObjectResponseParser extends AbstractResponseParser<RestoreObjectResult> {
        public RestoreObjectResponseParser() {
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (RestoreObjectResult) r2);
        }

        RestoreObjectResult parseData(ResponseMessage r1, RestoreObjectResult r2) throws Exception {
            return r2;
        }
    }

    public static final class TriggerCallbackResponseParser extends AbstractResponseParser<TriggerCallbackResult> {
        public TriggerCallbackResponseParser() {
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (TriggerCallbackResult) r2);
        }

        public TriggerCallbackResult parseData(ResponseMessage r2, TriggerCallbackResult r3) throws Exception {
            String r4 = r2.getResponse().body().string();
            if (TextUtils.isEmpty(r4) == true) goto L5;
            r3.setServerCallbackReturnBody(r4);
        L5:
            return r3;
        }
    }

    public static final class UploadPartResponseParser extends AbstractResponseParser<UploadPartResult> {
        public UploadPartResponseParser() {
        }

        @Override // com.alibaba.sdk.android.oss.internal.AbstractResponseParser
        public /* bridge */ /* synthetic */ OSSResult parseData(ResponseMessage r1, OSSResult r2) throws Exception {
            return parseData(r1, (UploadPartResult) r2);
        }

        public UploadPartResult parseData(ResponseMessage r2, UploadPartResult r3) throws Exception {
            r3.setETag(ResponseParsers.trimQuotes((String) r2.getHeaders().get("ETag")));
            return r3;
        }
    }

    public ResponseParsers() {
    }

    static /* synthetic */ GetObjectACLResult access$000(InputStream r0, GetObjectACLResult r1) throws Exception {
        return parseGetObjectACLResponse(r0, r1);
    }

    static /* synthetic */ CopyObjectResult access$100(InputStream r0, CopyObjectResult r1) throws Exception {
        return parseCopyObjectResponseXML(r0, r1);
    }

    static /* synthetic */ InitiateMultipartUploadResult access$1000(InputStream r0, InitiateMultipartUploadResult r1) throws Exception {
        return parseInitMultipartResponseXML(r0, r1);
    }

    static /* synthetic */ CompleteMultipartUploadResult access$1100(InputStream r0, CompleteMultipartUploadResult r1) throws Exception {
        return parseCompleteMultipartUploadResponseXML(r0, r1);
    }

    static /* synthetic */ ListPartsResult access$1200(InputStream r0, ListPartsResult r1) throws Exception {
        return parseListPartsResponseXML(r0, r1);
    }

    static /* synthetic */ GetBucketInfoResult access$200(InputStream r0, GetBucketInfoResult r1) throws Exception {
        return parseGetBucketInfoResponse(r0, r1);
    }

    static /* synthetic */ GetBucketACLResult access$300(InputStream r0, GetBucketACLResult r1) throws Exception {
        return parseGetBucketACLResponse(r0, r1);
    }

    static /* synthetic */ GetBucketRefererResult access$400(InputStream r0, GetBucketRefererResult r1) throws Exception {
        return parseGetBucketRefererResponse(r0, r1);
    }

    static /* synthetic */ GetBucketLoggingResult access$500(InputStream r0, GetBucketLoggingResult r1) throws Exception {
        return parseGetBucketLoggingResponse(r0, r1);
    }

    static /* synthetic */ GetBucketLifecycleResult access$600(InputStream r0, GetBucketLifecycleResult r1) throws Exception {
        return parseGetBucketLifecycleResponse(r0, r1);
    }

    static /* synthetic */ DeleteMultipleObjectResult access$700(InputStream r0, DeleteMultipleObjectResult r1) throws Exception {
        return parseDeleteMultipleObjectResponse(r0, r1);
    }

    static /* synthetic */ ListObjectsResult access$800(InputStream r0, ListObjectsResult r1) throws Exception {
        return parseObjectListResponse(r0, r1);
    }

    static /* synthetic */ ListBucketsResult access$900(InputStream r0, ListBucketsResult r1) throws Exception {
        return parseBucketListResponse(r0, r1);
    }

    private static ListBucketsResult parseBucketListResponse(InputStream r4, ListBucketsResult r5) throws Exception {
        r5.clearBucketList();
        XmlPullParser r0 = Xml.newPullParser();
        r0.setInput(r4, "utf-8");
        int r6 = r0.getEventType();
        OSSBucketSummary r1 = null;
    L4:
        if (r6 == 1) goto L72;
        if (r6 != 2) goto L8;
        String r7 = r0.getName();
        if (r7 != null) goto L18;
    L69:
        r6 = r0.next();
        if (r6 != 4) goto L4;
        r6 = r0.next();
        goto L4
    L18:
        if ("Prefix".equals(r7) == false) goto L21;
        r5.setPrefix(r0.nextText());
        goto L69
    L21:
        if ("Marker".equals(r7) == false) goto L24;
        r5.setMarker(r0.nextText());
        goto L69
    L24:
        if ("MaxKeys".equals(r7) == false) goto L29;
        String r8 = r0.nextText();
        if (r8 == null) goto L69;
        r5.setMaxKeys(Integer.valueOf(r8).intValue());
        goto L69
    L29:
        if ("IsTruncated".equals(r7) == false) goto L34;
        String r9 = r0.nextText();
        if (r9 == null) goto L69;
        r5.setTruncated(Boolean.valueOf(r9).booleanValue());
        goto L69
    L34:
        if ("NextMarker".equals(r7) == false) goto L37;
        r5.setNextMarker(r0.nextText());
        goto L69
    L37:
        if ("ID".equals(r7) == false) goto L40;
        r5.setOwnerId(r0.nextText());
        goto L69
    L40:
        if ("DisplayName".equals(r7) == false) goto L43;
        r5.setOwnerDisplayName(r0.nextText());
        goto L69
    L43:
        if ("Bucket".equals(r7) == false) goto L46;
        r1 = new OSSBucketSummary();
        goto L69
    L46:
        if ("CreationDate".equals(r7) == false) goto L50;
        if (r1 == null) goto L69;
        r1.createDate = DateUtil.parseIso8601Date(r0.nextText());
        goto L69
    L50:
        if ("ExtranetEndpoint".equals(r7) == false) goto L54;
        if (r1 == null) goto L69;
        r1.extranetEndpoint = r0.nextText();
        goto L69
    L54:
        if ("IntranetEndpoint".equals(r7) == false) goto L58;
        if (r1 == null) goto L69;
        r1.intranetEndpoint = r0.nextText();
        goto L69
    L58:
        if ("Location".equals(r7) == false) goto L62;
        if (r1 == null) goto L69;
        r1.location = r0.nextText();
        goto L69
    L62:
        if ("Name".equals(r7) == false) goto L66;
        if (r1 == null) goto L69;
        r1.name = r0.nextText();
        goto L69
    L66:
        if ("StorageClass".equals(r7) == false) goto L69;
        if (r1 == null) goto L69;
        r1.storageClass = r0.nextText();
        goto L69
    L8:
        if (r6 != 3) goto L69;
        if ("Bucket".equals(r0.getName()) == false) goto L69;
        if (r1 == null) goto L69;
        r5.addBucket(r1);
        goto L69
    L72:
        return r5;
    }

    private static CompleteMultipartUploadResult parseCompleteMultipartUploadResponseXML(InputStream r2, CompleteMultipartUploadResult r3) throws Exception {
        XmlPullParser r0 = Xml.newPullParser();
        r0.setInput(r2, "utf-8");
        int r4 = r0.getEventType();
    L4:
        if (r4 == 1) goto L23;
        if (r4 != 2) goto L20;
        String r5 = r0.getName();
        if ("Location".equals(r5) == false) goto L12;
        r3.setLocation(r0.nextText());
        goto L20
    L12:
        if ("Bucket".equals(r5) == false) goto L15;
        r3.setBucketName(r0.nextText());
        goto L20
    L15:
        if ("Key".equals(r5) == false) goto L18;
        r3.setObjectKey(r0.nextText());
        goto L20
    L18:
        if ("ETag".equals(r5) == false) goto L20;
        r3.setETag(r0.nextText());
    L20:
        r4 = r0.next();
        if (r4 != 4) goto L4;
        r4 = r0.next();
        goto L4
    L23:
        return r3;
    }

    private static CopyObjectResult parseCopyObjectResponseXML(InputStream r2, CopyObjectResult r3) throws Exception {
        XmlPullParser r0 = Xml.newPullParser();
        r0.setInput(r2, "utf-8");
        int r4 = r0.getEventType();
    L4:
        if (r4 == 1) goto L17;
        if (r4 != 2) goto L14;
        String r5 = r0.getName();
        if ("LastModified".equals(r5) == false) goto L12;
        r3.setLastModified(DateUtil.parseIso8601Date(r0.nextText()));
        goto L14
    L12:
        if ("ETag".equals(r5) == false) goto L14;
        r3.setEtag(r0.nextText());
    L14:
        r4 = r0.next();
        if (r4 != 4) goto L4;
        r4 = r0.next();
        goto L4
    L17:
        return r3;
    }

    private static DeleteMultipleObjectResult parseDeleteMultipleObjectResponse(InputStream r2, DeleteMultipleObjectResult r3) throws Exception {
        XmlPullParser r0 = Xml.newPullParser();
        r0.setInput(r2, "utf-8");
        int r4 = r0.getEventType();
    L4:
        if (r4 == 1) goto L14;
        if (r4 == 2) goto L9;
    L11:
        r4 = r0.next();
        if (r4 != 4) goto L4;
        r4 = r0.next();
        goto L4
    L9:
        if ("Key".equals(r0.getName()) == false) goto L11;
        r3.addDeletedObject(r0.nextText());
        goto L11
    L14:
        return r3;
    }

    private static GetBucketACLResult parseGetBucketACLResponse(InputStream r2, GetBucketACLResult r3) throws Exception {
        XmlPullParser r0 = Xml.newPullParser();
        r0.setInput(r2, "utf-8");
        int r4 = r0.getEventType();
    L4:
        if (r4 == 1) goto L20;
        if (r4 != 2) goto L17;
        String r5 = r0.getName();
        if ("Grant".equals(r5) == false) goto L12;
        r3.setBucketACL(r0.nextText());
        goto L17
    L12:
        if ("ID".equals(r5) == false) goto L15;
        r3.setBucketOwnerID(r0.nextText());
        goto L17
    L15:
        if ("DisplayName".equals(r5) == false) goto L17;
        r3.setBucketOwner(r0.nextText());
    L17:
        r4 = r0.next();
        if (r4 != 4) goto L4;
        r4 = r0.next();
        goto L4
    L20:
        return r3;
    }

    private static GetBucketInfoResult parseGetBucketInfoResponse(InputStream r6, GetBucketInfoResult r7) throws Exception {
        XmlPullParser r0 = Xml.newPullParser();
        r0.setInput(r6, "utf-8");
        int r8 = r0.getEventType();
        OSSBucketSummary r1 = null;
        Owner r2 = null;
    L4:
        if (r8 == 1) goto L69;
        if (r8 != 2) goto L8;
        String r9 = r0.getName();
        if (r9 != null) goto L25;
    L66:
        r8 = r0.next();
        if (r8 != 4) goto L4;
        r8 = r0.next();
        goto L4
    L25:
        if ("Owner".equals(r9) == false) goto L28;
        r2 = new Owner();
        goto L66
    L28:
        if ("ID".equals(r9) == false) goto L32;
        if (r2 == null) goto L66;
        r2.setId(r0.nextText());
        goto L66
    L32:
        if ("DisplayName".equals(r9) == false) goto L36;
        if (r2 == null) goto L66;
        r2.setDisplayName(r0.nextText());
        goto L66
    L36:
        if ("Bucket".equals(r9) == false) goto L39;
        r1 = new OSSBucketSummary();
        goto L66
    L39:
        if ("CreationDate".equals(r9) == false) goto L43;
        if (r1 == null) goto L66;
        r1.createDate = DateUtil.parseIso8601Date(r0.nextText());
        goto L66
    L43:
        if ("ExtranetEndpoint".equals(r9) == false) goto L47;
        if (r1 == null) goto L66;
        r1.extranetEndpoint = r0.nextText();
        goto L66
    L47:
        if ("IntranetEndpoint".equals(r9) == false) goto L51;
        if (r1 == null) goto L66;
        r1.intranetEndpoint = r0.nextText();
        goto L66
    L51:
        if ("Location".equals(r9) == false) goto L55;
        if (r1 == null) goto L66;
        r1.location = r0.nextText();
        goto L66
    L55:
        if ("Name".equals(r9) == false) goto L59;
        if (r1 == null) goto L66;
        r1.name = r0.nextText();
        goto L66
    L59:
        if ("StorageClass".equals(r9) == false) goto L63;
        if (r1 == null) goto L66;
        r1.storageClass = r0.nextText();
        goto L66
    L63:
        if ("Grant".equals(r9) == false) goto L66;
        if (r1 == null) goto L66;
        r1.setAcl(r0.nextText());
        goto L66
    L8:
        if (r8 != 3) goto L66;
        String r10 = r0.getName();
        if (r10 == null) goto L66;
        if ("Bucket".equals(r10) == false) goto L18;
        if (r1 == null) goto L66;
        r7.setBucket(r1);
        goto L66
    L18:
        if ("Owner".equals(r10) == false) goto L66;
        if (r1 == null) goto L66;
        r1.owner = r2;
        goto L66
    L69:
        return r7;
    }

    private static GetBucketLifecycleResult parseGetBucketLifecycleResponse(InputStream r16, GetBucketLifecycleResult r17) throws Exception {
        XmlPullParser r1 = Xml.newPullParser();
        r1.setInput(r16, "utf-8");
        int r2 = r1.getEventType();
        BucketLifecycleRule r5 = null;
        boolean r6 = false;
        boolean r7 = false;
        boolean r8 = false;
        String r9 = null;
        String r10 = null;
        String r11 = null;
    L4:
        if (r2 == 1) goto L92;
        if (r2 != 2) goto L8;
        String r3 = r1.getName();
        if ("Rule".equals(r3) == false) goto L27;
        r5 = new BucketLifecycleRule();
    L89:
        r2 = r1.next();
        if (r2 != 4) goto L4;
        r2 = r1.next();
        goto L4
    L27:
        if ("ID".equals(r3) == false) goto L30;
        r5.setIdentifier(r1.nextText());
        goto L89
    L30:
        if ("Prefix".equals(r3) == false) goto L33;
        r5.setPrefix(r1.nextText());
        goto L89
    L33:
        if ("Status".equals(r3) == false) goto L39;
        if ("Enabled".equals(r1.nextText()) == false) goto L37;
        r5.setStatus(true);
        goto L89
    L37:
        r5.setStatus(false);
        goto L89
    L39:
        if ("Expiration".equals(r3) == false) goto L42;
        r6 = true;
        goto L89
    L42:
        if ("AbortMultipartUpload".equals(r3) == false) goto L45;
        r7 = true;
        goto L89
    L45:
        if ("Transition".equals(r3) == false) goto L48;
        r8 = true;
        goto L89
    L48:
        if ("Days".equals(r3) == false) goto L64;
        r9 = r1.nextText();
        if (r5 == null) goto L89;
        if (r6 == false) goto L53;
        r5.setDays(r9);
        goto L89
    L53:
        if (r7 == false) goto L55;
        r5.setMultipartDays(r9);
        goto L89
    L55:
        if (r8 == false) goto L89;
        if (r11 == null) goto L89;
        if ("IA".equals(r11) == false) goto L61;
        r5.setIADays(r9);
        goto L89
    L61:
        if ("Archive".equals(r11) == false) goto L89;
        r5.setArchiveDays(r9);
        goto L89
    L64:
        if ("Date".equals(r3) == false) goto L80;
        r10 = r1.nextText();
        if (r5 == null) goto L89;
        if (r6 == false) goto L69;
        r5.setExpireDate(r10);
        goto L89
    L69:
        if (r7 == false) goto L71;
        r5.setMultipartExpireDate(r10);
        goto L89
    L71:
        if (r8 == false) goto L89;
        if (r11 == null) goto L89;
        if ("IA".equals(r11) == false) goto L77;
    L75:
        r5.setIAExpireDate(r10);
        goto L89
    L77:
        if ("Archive".equals(r11) == false) goto L89;
    L78:
        r5.setArchiveExpireDate(r10);
        goto L89
    L80:
        if ("StorageClass".equals(r3) == false) goto L89;
        r11 = r1.nextText();
        if (r5 == null) goto L89;
        if ("IA".equals(r11) == false) goto L87;
        r5.setIADays(r9);
        goto L75
    L87:
        if ("Archive".equals(r11) == false) goto L89;
        r5.setArchiveDays(r10);
        goto L78
    L8:
        if (r2 != 3) goto L89;
        String r4 = r1.getName();
        if ("Rule".equals(r4) == false) goto L14;
        r17.addLifecycleRule(r5);
        goto L89
    L14:
        if ("Expiration".equals(r4) == false) goto L17;
        r6 = false;
        goto L89
    L17:
        if ("AbortMultipartUpload".equals(r4) == false) goto L20;
        r7 = false;
        goto L89
    L20:
        if ("Transition".equals(r4) == false) goto L89;
        r8 = false;
        r9 = null;
        r10 = null;
        r11 = null;
        goto L89
    L92:
        return r17;
    }

    private static GetBucketLoggingResult parseGetBucketLoggingResponse(InputStream r3, GetBucketLoggingResult r4) throws Exception {
        XmlPullParser r0 = Xml.newPullParser();
        r0.setInput(r3, "utf-8");
        int r5 = r0.getEventType();
    L4:
        if (r5 == 1) goto L20;
        if (r5 != 2) goto L17;
        String r6 = r0.getName();
        if ("LoggingEnabled".equals(r6) == false) goto L12;
        r4.setLoggingEnabled(true);
        goto L17
    L12:
        if ("TargetBucket".equals(r6) == false) goto L15;
        r4.setTargetBucketName(r0.nextText());
        goto L17
    L15:
        if ("TargetPrefix".equals(r6) == false) goto L17;
        r4.setTargetPrefix(r0.nextText());
    L17:
        r5 = r0.next();
        if (r5 != 4) goto L4;
        r5 = r0.next();
        goto L4
    L20:
        return r4;
    }

    private static GetBucketRefererResult parseGetBucketRefererResponse(InputStream r2, GetBucketRefererResult r3) throws Exception {
        XmlPullParser r0 = Xml.newPullParser();
        r0.setInput(r2, "utf-8");
        int r4 = r0.getEventType();
    L4:
        if (r4 == 1) goto L14;
        if (r4 == 2) goto L9;
    L11:
        r4 = r0.next();
        if (r4 != 4) goto L4;
        r4 = r0.next();
        goto L4
    L9:
        if ("Referer".equals(r0.getName()) == false) goto L11;
        r3.addReferer(r0.nextText());
        goto L11
    L14:
        return r3;
    }

    private static GetObjectACLResult parseGetObjectACLResponse(InputStream r2, GetObjectACLResult r3) throws Exception {
        XmlPullParser r0 = Xml.newPullParser();
        r0.setInput(r2, "utf-8");
        int r4 = r0.getEventType();
    L4:
        if (r4 == 1) goto L20;
        if (r4 != 2) goto L17;
        String r5 = r0.getName();
        if ("Grant".equals(r5) == false) goto L12;
        r3.setObjectACL(r0.nextText());
        goto L17
    L12:
        if ("ID".equals(r5) == false) goto L15;
        r3.setObjectOwnerID(r0.nextText());
        goto L17
    L15:
        if ("DisplayName".equals(r5) == false) goto L17;
        r3.setObjectOwner(r0.nextText());
    L17:
        r4 = r0.next();
        if (r4 != 4) goto L4;
        r4 = r0.next();
        goto L4
    L20:
        return r3;
    }

    private static InitiateMultipartUploadResult parseInitMultipartResponseXML(InputStream r2, InitiateMultipartUploadResult r3) throws Exception {
        XmlPullParser r0 = Xml.newPullParser();
        r0.setInput(r2, "utf-8");
        int r4 = r0.getEventType();
    L4:
        if (r4 == 1) goto L20;
        if (r4 != 2) goto L17;
        String r5 = r0.getName();
        if ("Bucket".equals(r5) == false) goto L12;
        r3.setBucketName(r0.nextText());
        goto L17
    L12:
        if ("Key".equals(r5) == false) goto L15;
        r3.setObjectKey(r0.nextText());
        goto L17
    L15:
        if ("UploadId".equals(r5) == false) goto L17;
        r3.setUploadId(r0.nextText());
    L17:
        r4 = r0.next();
        if (r4 != 4) goto L4;
        r4 = r0.next();
        goto L4
    L20:
        return r3;
    }

    private static ListPartsResult parseListPartsResponseXML(InputStream r5, ListPartsResult r6) throws Exception {
        ArrayList r0 = new ArrayList();
        XmlPullParser r1 = Xml.newPullParser();
        r1.setInput(r5, "utf-8");
        int r7 = r1.getEventType();
        PartSummary r2 = null;
    L4:
        if (r7 == 1) goto L68;
        if (r7 != 2) goto L8;
        String r8 = r1.getName();
        if ("Bucket".equals(r8) == false) goto L17;
        r6.setBucketName(r1.nextText());
    L64:
        r7 = r1.next();
        if (r7 != 4) goto L4;
        r7 = r1.next();
        goto L4
    L17:
        if ("Key".equals(r8) == false) goto L20;
        r6.setKey(r1.nextText());
        goto L64
    L20:
        if ("UploadId".equals(r8) == false) goto L23;
        r6.setUploadId(r1.nextText());
        goto L64
    L23:
        if ("PartNumberMarker".equals(r8) == false) goto L28;
        String r9 = r1.nextText();
        if (OSSUtils.isEmptyString(r9) == true) goto L64;
        r6.setPartNumberMarker(Integer.parseInt(r9));
        goto L64
    L28:
        if ("NextPartNumberMarker".equals(r8) == false) goto L33;
        String r10 = r1.nextText();
        if (OSSUtils.isEmptyString(r10) == true) goto L64;
        r6.setNextPartNumberMarker(Integer.parseInt(r10));
        goto L64
    L33:
        if ("MaxParts".equals(r8) == false) goto L38;
        String r11 = r1.nextText();
        if (OSSUtils.isEmptyString(r11) == true) goto L64;
        r6.setMaxParts(Integer.parseInt(r11));
        goto L64
    L38:
        if ("IsTruncated".equals(r8) == false) goto L43;
        String r12 = r1.nextText();
        if (OSSUtils.isEmptyString(r12) == true) goto L64;
        r6.setTruncated(Boolean.valueOf(r12).booleanValue());
        goto L64
    L43:
        if ("StorageClass".equals(r8) == false) goto L46;
        r6.setStorageClass(r1.nextText());
        goto L64
    L46:
        if ("Part".equals(r8) == false) goto L49;
        r2 = new PartSummary();
        goto L64
    L49:
        if ("PartNumber".equals(r8) == false) goto L54;
        String r13 = r1.nextText();
        if (OSSUtils.isEmptyString(r13) == true) goto L64;
        r2.setPartNumber(Integer.valueOf(r13).intValue());
        goto L64
    L54:
        if ("LastModified".equals(r8) == false) goto L57;
        r2.setLastModified(DateUtil.parseIso8601Date(r1.nextText()));
        goto L64
    L57:
        if ("ETag".equals(r8) == false) goto L60;
        r2.setETag(r1.nextText());
        goto L64
    L60:
        if ("Size".equals(r8) == false) goto L64;
        String r14 = r1.nextText();
        if (OSSUtils.isEmptyString(r14) == true) goto L64;
        r2.setSize(Long.valueOf(r14).longValue());
        goto L64
    L8:
        if (r7 != 3) goto L64;
        if ("Part".equals(r1.getName()) == false) goto L64;
        r0.add(r2);
        goto L64
    L68:
        if (r0.size() <= 0) goto L70;
        r6.setParts(r0);
    L70:
        return r6;
    }

    private static ListObjectsResult parseObjectListResponse(InputStream r10, ListObjectsResult r11) throws Exception {
        r11.clearCommonPrefixes();
        r11.clearObjectSummaries();
        XmlPullParser r0 = Xml.newPullParser();
        r0.setInput(r10, "utf-8");
        int r12 = r0.getEventType();
        Owner r2 = null;
        OSSObjectSummary r3 = null;
        boolean r4 = false;
    L4:
        if (r12 == 1) goto L92;
        if (r12 != 2) goto L8;
        String r13 = r0.getName();
        if ("Name".equals(r13) == false) goto L25;
        r11.setBucketName(r0.nextText());
    L89:
        r12 = r0.next();
        if (r12 != 4) goto L4;
        r12 = r0.next();
        goto L4
    L25:
        if ("Prefix".equals(r13) == false) goto L33;
        String r14 = r0.nextText();
        if (r4 == true) goto L29;
        r11.setPrefix(r14);
        goto L89
    L29:
        if (OSSUtils.isEmptyString(r14) == true) goto L89;
        r11.addCommonPrefix(r14);
        goto L89
    L33:
        if ("Marker".equals(r13) == false) goto L36;
        r11.setMarker(r0.nextText());
        goto L89
    L36:
        if ("Delimiter".equals(r13) == false) goto L39;
        r11.setDelimiter(r0.nextText());
        goto L89
    L39:
        if ("EncodingType".equals(r13) == false) goto L42;
        r11.setEncodingType(r0.nextText());
        goto L89
    L42:
        if ("MaxKeys".equals(r13) == false) goto L47;
        String r15 = r0.nextText();
        if (OSSUtils.isEmptyString(r15) == true) goto L89;
        r11.setMaxKeys(Integer.valueOf(r15).intValue());
        goto L89
    L47:
        if ("NextMarker".equals(r13) == false) goto L50;
        r11.setNextMarker(r0.nextText());
        goto L89
    L50:
        if ("IsTruncated".equals(r13) == false) goto L55;
        String r16 = r0.nextText();
        if (OSSUtils.isEmptyString(r16) == true) goto L89;
        r11.setTruncated(Boolean.valueOf(r16).booleanValue());
        goto L89
    L55:
        if ("Contents".equals(r13) == false) goto L58;
        r3 = new OSSObjectSummary();
        goto L89
    L58:
        if ("Key".equals(r13) == false) goto L61;
        r3.setKey(r0.nextText());
        goto L89
    L61:
        if ("LastModified".equals(r13) == false) goto L64;
        r3.setLastModified(DateUtil.parseIso8601Date(r0.nextText()));
        goto L89
    L64:
        if ("Size".equals(r13) == false) goto L69;
        String r17 = r0.nextText();
        if (OSSUtils.isEmptyString(r17) == true) goto L89;
        r3.setSize(Long.valueOf(r17).longValue());
        goto L89
    L69:
        if ("ETag".equals(r13) == false) goto L72;
        r3.setETag(r0.nextText());
        goto L89
    L72:
        if ("Type".equals(r13) == false) goto L75;
        r3.setType(r0.nextText());
        goto L89
    L75:
        if ("StorageClass".equals(r13) == false) goto L78;
        r3.setStorageClass(r0.nextText());
        goto L89
    L78:
        if ("Owner".equals(r13) == false) goto L81;
        r2 = new Owner();
        goto L89
    L81:
        if ("ID".equals(r13) == false) goto L84;
        r2.setId(r0.nextText());
        goto L89
    L84:
        if ("DisplayName".equals(r13) == false) goto L87;
        r2.setDisplayName(r0.nextText());
        goto L89
    L87:
        if ("CommonPrefixes".equals(r13) == false) goto L89;
        r4 = true;
        goto L89
    L8:
        if (r12 != 3) goto L89;
        String r18 = r0.getName();
        if ("Owner".equals(r0.getName()) == false) goto L15;
        if (r2 == null) goto L89;
        r3.setOwner(r2);
        goto L89
    L15:
        if ("Contents".equals(r18) == false) goto L19;
        if (r3 == null) goto L89;
        r3.setBucketName(r11.getBucketName());
        r11.addObjectSummary(r3);
        goto L89
    L19:
        if ("CommonPrefixes".equals(r18) == false) goto L89;
        r4 = false;
        goto L89
    L92:
        return r11;
    }

    public static ObjectMetadata parseObjectMetadata(Map<String, String> r4) throws Exception {
        ObjectMetadata r0 = new ObjectMetadata();     // Catch: Exception -> L28
        Iterator<String> r1 = r4.keySet().iterator();     // Catch: Exception -> L28
    L4:
        if (r1.hasNext() == false) goto L27;
        String r2 = r1.next();     // Catch: Exception -> L28
        if (r2.indexOf("x-oss-meta-") >= 0) goto L7;
        if (r2.equalsIgnoreCase("Last-Modified") == false) goto L11;
    L31:
        r0.setHeader(r2, DateUtil.parseRfc822Date(r4.get(r2)));     // Catch: ParseException -> L24 Exception -> L28
    L24:
        e = move-exception;
        throw new IOException(e.getMessage(), e);     // Catch: Exception -> L28
    L11:
        if (r2.equalsIgnoreCase("Date") == true) goto L31;
        if (r2.equalsIgnoreCase("Content-Length") == false) goto L18;
        Object r3 = Long.valueOf(r4.get(r2));     // Catch: Exception -> L28
    L16:
        r0.setHeader(r2, r3);     // Catch: Exception -> L28
        goto L4
    L18:
        if (r2.equalsIgnoreCase("ETag") == false) goto L20;
        r3 = trimQuotes(r4.get(r2));     // Catch: Exception -> L28
        goto L16
    L20:
        r3 = r4.get(r2);     // Catch: Exception -> L28
        goto L16
    L7:
        r0.addUserMetadata(r2, r4.get(r2));     // Catch: Exception -> L28
        goto L4
    L27:
        return r0;
    L28:
        e = move-exception;
        throw new IOException(e.getMessage(), e);
    }

    public static ServiceException parseResponseErrorXML(ResponseMessage r10, boolean r11) throws ClientException {
        int r1 = r10.getStatusCode();
        String r0 = r10.getResponse().header("x-oss-request-id");
        String r2 = null;
        if (r11 == false) goto L47;
        String r4 = r0;
        String r12 = null;
        String r3 = null;
        String r5 = null;
        String r6 = null;
        String r7 = null;
    L40:
        ServiceException r13 = new ServiceException(r1, r2, r3, r4, r5, r6);
        if (TextUtils.isEmpty(r7) == true) goto L44;
        r13.setPartEtag(r7);
    L44:
        if (TextUtils.isEmpty(r12) == true) goto L46;
        r13.setPartNumber(r12);
    L46:
        return r13;
    L47:
        String r14 = r10.getResponse().body().string();     // Catch: XmlPullParserException -> L33 IOException -> L36
        OSSLog.logDebug("errorMessage  ：  \n " + r14);     // Catch: XmlPullParserException -> L33 IOException -> L36
        ByteArrayInputStream r15 = new ByteArrayInputStream(r14.getBytes());     // Catch: XmlPullParserException -> L33 IOException -> L36
        XmlPullParser r8 = Xml.newPullParser();     // Catch: XmlPullParserException -> L33 IOException -> L36
        r8.setInput(r15, "utf-8");     // Catch: XmlPullParserException -> L33 IOException -> L36
        int r16 = r8.getEventType();     // Catch: XmlPullParserException -> L33 IOException -> L36
        String r9 = null;
        r5 = null;
        String r17 = null;
        r7 = null;
    L6:
        if (r16 == 1) goto L32;
        if (r16 == 2) goto L11;
    L28:
        r16 = r8.next();     // Catch: XmlPullParserException -> L33 IOException -> L36
        if (r16 != 4) goto L6;
        r16 = r8.next();     // Catch: XmlPullParserException -> L33 IOException -> L36
        goto L6
    L11:
        if ("Code".equals(r8.getName()) == false) goto L14;
        r2 = r8.nextText();     // Catch: XmlPullParserException -> L33 IOException -> L36
        goto L28
    L14:
        if ("Message".equals(r8.getName()) == false) goto L17;
        r9 = r8.nextText();     // Catch: XmlPullParserException -> L33 IOException -> L36
        goto L28
    L17:
        if ("RequestId".equals(r8.getName()) == false) goto L20;
        r0 = r8.nextText();     // Catch: XmlPullParserException -> L33 IOException -> L36
        goto L28
    L20:
        if ("HostId".equals(r8.getName()) == false) goto L23;
        r5 = r8.nextText();     // Catch: XmlPullParserException -> L33 IOException -> L36
        goto L28
    L23:
        if ("PartNumber".equals(r8.getName()) == false) goto L26;
        r17 = r8.nextText();     // Catch: XmlPullParserException -> L33 IOException -> L36
        goto L28
    L26:
        if ("PartEtag".equals(r8.getName()) == false) goto L28;
        r7 = r8.nextText();     // Catch: XmlPullParserException -> L33 IOException -> L36
        goto L28
    L32:
        r3 = r2;
        r2 = r9;
        r4 = r0;
        String r18 = r17;
        r6 = r14;
        r12 = r18;
    L36:
        e = move-exception;
        throw new ClientException(e);
    L33:
        e = move-exception;
        throw new ClientException(e);
    }

    public static String trimQuotes(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r4 = r3.trim();
        if (r4.startsWith("\"") == false) goto L9;
        r4 = r4.substring(1);
    L9:
        if (r4.endsWith("\"") == true) goto L11;
        return r4;
    L11:
        return r4.substring(0, r4.length() - 1);
    }
}
