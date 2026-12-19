package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetFamilyTimeMembersReq extends AndroidMessage<GetFamilyTimeMembersReq, Builder> {
    public static final ProtoAdapter<GetFamilyTimeMembersReq> ADAPTER = null;
    public static final Parcelable.Creator<GetFamilyTimeMembersReq> CREATOR = null;
    public static final String DEFAULT_END_DATE = "";
    public static final String DEFAULT_FID = "";
    public static final Long DEFAULT_SEQUENCE = null;
    public static final String DEFAULT_START_DATE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String end_date;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String fid;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String start_date;

    public static final class Builder extends Message.Builder<GetFamilyTimeMembersReq, Builder> {
        public String end_date;
        public String fid;
        public long sequence;
        public String start_date;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetFamilyTimeMembersReq build() {
            return new GetFamilyTimeMembersReq(Long.valueOf(this.sequence), this.fid, this.start_date, this.end_date, super.buildUnknownFields());
        }

        public Builder end_date(String r1) {
            this.end_date = r1;
            return this;
        }

        public Builder fid(String r1) {
            this.fid = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder start_date(String r1) {
            this.start_date = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetFamilyTimeMembersReq> r0 = ProtoAdapter.newMessageAdapter(GetFamilyTimeMembersReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
    }

    public GetFamilyTimeMembersReq(Long r7, String r8, String r9, String r10) {
        this(r7, r8, r9, r10, ByteString.EMPTY);
    }

    public GetFamilyTimeMembersReq(Long r2, String r3, String r4, String r5, ByteString r6) {
        super(ADAPTER, r6);
        this.sequence = r2;
        this.fid = r3;
        this.start_date = r4;
        this.end_date = r5;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetFamilyTimeMembersReq) == true) goto L8;
        return false;
    L8:
        GetFamilyTimeMembersReq r6 = (GetFamilyTimeMembersReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L19:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L19;
        if (Internal.equals(this.fid, r6.fid) == false) goto L19;
        if (Internal.equals(this.start_date, r6.start_date) == false) goto L19;
        if (Internal.equals(this.end_date, r6.end_date) == false) goto L19;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L21;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.fid;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.start_date;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.end_date;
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
        r0.sequence = this.sequence.longValue();
        r0.fid = this.fid;
        r0.start_date = this.start_date;
        r0.end_date = this.end_date;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
