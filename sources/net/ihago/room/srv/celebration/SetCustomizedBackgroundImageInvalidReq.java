package net.ihago.room.srv.celebration;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SetCustomizedBackgroundImageInvalidReq extends AndroidMessage<SetCustomizedBackgroundImageInvalidReq, Builder> {
    public static final ProtoAdapter<SetCustomizedBackgroundImageInvalidReq> ADAPTER = null;
    public static final Parcelable.Creator<SetCustomizedBackgroundImageInvalidReq> CREATOR = null;
    public static final String DEFAULT_CID = "";
    public static final String DEFAULT_CONTENT = "";
    public static final Integer DEFAULT_PUNISH_CB_TYPE = null;
    public static final Long DEFAULT_PUNISH_UID = null;
    public static final String DEFAULT_REASON = "";
    public static final Long DEFAULT_REPORT_TIME = null;
    public static final Long DEFAULT_REPORT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String cid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer punish_cb_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long punish_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String reason;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public final Long report_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long report_uid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 2)
    public final List<String> serial;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 5)
    public final List<String> urls;

    public static final class Builder extends Message.Builder<SetCustomizedBackgroundImageInvalidReq, Builder> {
        public String cid;
        public String content;
        public int punish_cb_type;
        public long punish_uid;
        public String reason;
        public long report_time;
        public long report_uid;
        public List<String> serial;
        public List<String> urls;

        public Builder() {
            this.serial = Internal.newMutableList();
            this.urls = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SetCustomizedBackgroundImageInvalidReq build() {
            return new SetCustomizedBackgroundImageInvalidReq(Integer.valueOf(this.punish_cb_type), this.serial, this.reason, this.content, this.urls, Long.valueOf(this.report_uid), Long.valueOf(this.punish_uid), Long.valueOf(this.report_time), this.cid, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder punish_cb_type(Integer r1) {
            this.punish_cb_type = r1.intValue();
            return this;
        }

        public Builder punish_uid(Long r3) {
            this.punish_uid = r3.longValue();
            return this;
        }

        public Builder reason(String r1) {
            this.reason = r1;
            return this;
        }

        public Builder report_time(Long r3) {
            this.report_time = r3.longValue();
            return this;
        }

        public Builder report_uid(Long r3) {
            this.report_uid = r3.longValue();
            return this;
        }

        public Builder serial(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.serial = r1;
            return this;
        }

        public Builder urls(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.urls = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SetCustomizedBackgroundImageInvalidReq> r0 = ProtoAdapter.newMessageAdapter(SetCustomizedBackgroundImageInvalidReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PUNISH_CB_TYPE = 0;
        DEFAULT_REPORT_UID = 0L;
        DEFAULT_PUNISH_UID = 0L;
        DEFAULT_REPORT_TIME = 0L;
    }

    public SetCustomizedBackgroundImageInvalidReq(Integer r12, List<String> r13, String r14, String r15, List<String> r16, Long r17, Long r18, Long r19, String r20) {
        this(r12, r13, r14, r15, r16, r17, r18, r19, r20, ByteString.EMPTY);
    }

    public SetCustomizedBackgroundImageInvalidReq(Integer r2, List<String> r3, String r4, String r5, List<String> r6, Long r7, Long r8, Long r9, String r10, ByteString r11) {
        super(ADAPTER, r11);
        this.punish_cb_type = r2;
        this.serial = Internal.immutableCopyOf("serial", r3);
        this.reason = r4;
        this.content = r5;
        this.urls = Internal.immutableCopyOf("urls", r6);
        this.report_uid = r7;
        this.punish_uid = r8;
        this.report_time = r9;
        this.cid = r10;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SetCustomizedBackgroundImageInvalidReq) == true) goto L8;
        return false;
    L8:
        SetCustomizedBackgroundImageInvalidReq r6 = (SetCustomizedBackgroundImageInvalidReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L29:
        return false;
    L11:
        if (Internal.equals(this.punish_cb_type, r6.punish_cb_type) == false) goto L29;
        if (this.serial.equals(r6.serial) == false) goto L29;
        if (Internal.equals(this.reason, r6.reason) == false) goto L29;
        if (Internal.equals(this.content, r6.content) == false) goto L29;
        if (this.urls.equals(r6.urls) == false) goto L29;
        if (Internal.equals(this.report_uid, r6.report_uid) == false) goto L29;
        if (Internal.equals(this.punish_uid, r6.punish_uid) == false) goto L29;
        if (Internal.equals(this.report_time, r6.report_time) == false) goto L29;
        if (Internal.equals(this.cid, r6.cid) == false) goto L29;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.punish_cb_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.serial.hashCode()) * 37;
        String r6 = this.reason;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.content;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.urls.hashCode()) * 37;
        Long r12 = this.report_uid;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.punish_uid;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.report_time;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.cid;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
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
    L33:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.punish_cb_type = this.punish_cb_type.intValue();
        r0.serial = Internal.copyOf(this.serial);
        r0.reason = this.reason;
        r0.content = this.content;
        r0.urls = Internal.copyOf(this.urls);
        r0.report_uid = this.report_uid.longValue();
        r0.punish_uid = this.punish_uid.longValue();
        r0.report_time = this.report_time.longValue();
        r0.cid = this.cid;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
