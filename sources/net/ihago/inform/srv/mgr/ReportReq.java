package net.ihago.inform.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ReportReq extends AndroidMessage<ReportReq, Builder> {
    public static final ProtoAdapter<ReportReq> ADAPTER = null;
    public static final Parcelable.Creator<ReportReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_EXT = "";
    public static final String DEFAULT_ID = "";
    public static final Long DEFAULT_REPORT_T = null;
    public static final Integer DEFAULT_REPORT_TYPE = null;
    public static final String DEFAULT_SIGN = "";
    public static final String DEFAULT_TOKEN = "";
    public static final Long DEFAULT_T_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 12)
    public final List<String> audios;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 50)
    public final String ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 11)
    public final List<String> imgs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long report_t;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer report_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String sign;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long t_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public final List<String> texts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 51)
    public final String token;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 13)
    public final List<String> videos;

    public static final class Builder extends Message.Builder<ReportReq, Builder> {
        public List<String> audios;
        public String cid;
        public String ext;
        public String id;
        public List<String> imgs;
        public long report_t;
        public int report_type;
        public String sign;
        public long t_uid;
        public List<String> texts;
        public String token;
        public List<String> videos;

        public Builder() {
            this.texts = Internal.newMutableList();
            this.imgs = Internal.newMutableList();
            this.audios = Internal.newMutableList();
            this.videos = Internal.newMutableList();
        }

        public Builder audios(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.audios = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ReportReq build() {
            return new ReportReq(Integer.valueOf(this.report_type), Long.valueOf(this.t_uid), this.id, this.cid, Long.valueOf(this.report_t), this.sign, this.texts, this.imgs, this.audios, this.videos, this.ext, this.token, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder ext(String r1) {
            this.ext = r1;
            return this;
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder imgs(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.imgs = r1;
            return this;
        }

        public Builder report_t(Long r3) {
            this.report_t = r3.longValue();
            return this;
        }

        public Builder report_type(Integer r1) {
            this.report_type = r1.intValue();
            return this;
        }

        public Builder sign(String r1) {
            this.sign = r1;
            return this;
        }

        public Builder t_uid(Long r3) {
            this.t_uid = r3.longValue();
            return this;
        }

        public Builder texts(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.texts = r1;
            return this;
        }

        public Builder token(String r1) {
            this.token = r1;
            return this;
        }

        public Builder videos(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.videos = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<ReportReq> r0 = ProtoAdapter.newMessageAdapter(ReportReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REPORT_TYPE = 0;
        DEFAULT_T_UID = 0L;
        DEFAULT_REPORT_T = 0L;
    }

    public ReportReq(Integer r15, Long r16, String r17, String r18, Long r19, String r20, List<String> r21, List<String> r22, List<String> r23, List<String> r24, String r25, String r26) {
        this(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, ByteString.EMPTY);
    }

    public ReportReq(Integer r2, Long r3, String r4, String r5, Long r6, String r7, List<String> r8, List<String> r9, List<String> r10, List<String> r11, String r12, String r13, ByteString r14) {
        super(ADAPTER, r14);
        this.report_type = r2;
        this.t_uid = r3;
        this.id = r4;
        this.cid = r5;
        this.report_t = r6;
        this.sign = r7;
        this.texts = Internal.immutableCopyOf("texts", r8);
        this.imgs = Internal.immutableCopyOf("imgs", r9);
        this.audios = Internal.immutableCopyOf("audios", r10);
        this.videos = Internal.immutableCopyOf("videos", r11);
        this.ext = r12;
        this.token = r13;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ReportReq) == true) goto L8;
        return false;
    L8:
        ReportReq r6 = (ReportReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L35:
        return false;
    L11:
        if (Internal.equals(this.report_type, r6.report_type) == false) goto L35;
        if (Internal.equals(this.t_uid, r6.t_uid) == false) goto L35;
        if (Internal.equals(this.id, r6.id) == false) goto L35;
        if (Internal.equals(this.cid, r6.cid) == false) goto L35;
        if (Internal.equals(this.report_t, r6.report_t) == false) goto L35;
        if (Internal.equals(this.sign, r6.sign) == false) goto L35;
        if (this.texts.equals(r6.texts) == false) goto L35;
        if (this.imgs.equals(r6.imgs) == false) goto L35;
        if (this.audios.equals(r6.audios) == false) goto L35;
        if (this.videos.equals(r6.videos) == false) goto L35;
        if (Internal.equals(this.ext, r6.ext) == false) goto L35;
        if (Internal.equals(this.token, r6.token) == false) goto L35;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L37;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.report_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.t_uid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.id;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.cid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.report_t;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.sign;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (((((((((r17 + r19) * 37) + this.texts.hashCode()) * 37) + this.imgs.hashCode()) * 37) + this.audios.hashCode()) * 37) + this.videos.hashCode()) * 37;
        String r21 = this.ext;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.token;
        if (r24 == null) goto L35;
        r3 = r24.hashCode();
    L35:
        int r25 = r23 + r3;
        this.hashCode = r25;
        return r25;
    L31:
        r22 = 0;
        goto L32
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L37:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.report_type = this.report_type.intValue();
        r0.t_uid = this.t_uid.longValue();
        r0.id = this.id;
        r0.cid = this.cid;
        r0.report_t = this.report_t.longValue();
        r0.sign = this.sign;
        r0.texts = Internal.copyOf(this.texts);
        r0.imgs = Internal.copyOf(this.imgs);
        r0.audios = Internal.copyOf(this.audios);
        r0.videos = Internal.copyOf(this.videos);
        r0.ext = this.ext;
        r0.token = this.token;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
