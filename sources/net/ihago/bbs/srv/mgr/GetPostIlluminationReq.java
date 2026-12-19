package net.ihago.bbs.srv.mgr;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes10.dex */
public final class GetPostIlluminationReq extends AndroidMessage<GetPostIlluminationReq, Builder> {
    public static final ProtoAdapter<GetPostIlluminationReq> ADAPTER = null;
    public static final Parcelable.Creator<GetPostIlluminationReq> CREATOR = null;
    public static final String DEFAULT_COUNTRY_CODE = "";
    public static final Integer DEFAULT_HOUR = null;
    public static final String DEFAULT_POST_ID = "";
    public static final Long DEFAULT_UID = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String country_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer hour;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String post_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long uid;

    public static final class Builder extends Message.Builder<GetPostIlluminationReq, Builder> {
        public String country_code;
        public int hour;
        public String post_id;
        public long uid;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPostIlluminationReq build() {
            return new GetPostIlluminationReq(Long.valueOf(this.uid), this.post_id, Integer.valueOf(this.hour), this.country_code, super.buildUnknownFields());
        }

        public Builder country_code(String r1) {
            this.country_code = r1;
            return this;
        }

        public Builder hour(Integer r1) {
            this.hour = r1.intValue();
            return this;
        }

        public Builder post_id(String r1) {
            this.post_id = r1;
            return this;
        }

        public Builder uid(Long r3) {
            this.uid = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetPostIlluminationReq> r0 = ProtoAdapter.newMessageAdapter(GetPostIlluminationReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_UID = 0L;
        DEFAULT_HOUR = 0;
    }

    public GetPostIlluminationReq(Long r7, String r8, Integer r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetPostIlluminationReq(Long r2, String r3, Integer r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.uid = r2;
        this.post_id = r3;
        this.hour = r4;
        this.country_code = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPostIlluminationReq) == true) goto L8;
        return false;
    L8:
        GetPostIlluminationReq r6 = (GetPostIlluminationReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.uid, r6.uid) == false) goto L19;
        if (Internal.equals(this.post_id, r6.post_id) == false) goto L19;
        if (Internal.equals(this.hour, r6.hour) == false) goto L19;
        if (Internal.equals(this.country_code, r6.country_code) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.uid;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.post_id;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Integer r9 = this.hour;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.country_code;
        if (r12 == null) goto L19;
        r3 = r12.hashCode();
    L19:
        int r13 = r11 + r3;
        this.hashCode = r13;
        return r13;
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L21:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.uid = this.uid.longValue();
        r0.post_id = this.post_id;
        r0.hour = this.hour.intValue();
        r0.country_code = this.country_code;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
