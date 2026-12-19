package net.ihago.money.api.family;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetWeeklyRanksReq extends AndroidMessage<GetWeeklyRanksReq, Builder> {
    public static final ProtoAdapter<GetWeeklyRanksReq> ADAPTER = null;
    public static final Parcelable.Creator<GetWeeklyRanksReq> CREATOR = null;
    public static final String DEFAULT_AREA = "";
    public static final String DEFAULT_MONDAY_DATE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String area;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String monday_date;

    public static final class Builder extends Message.Builder<GetWeeklyRanksReq, Builder> {
        public String area;
        public String monday_date;

        public Builder() {
        }

        public Builder area(String r1) {
            this.area = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetWeeklyRanksReq build() {
            return new GetWeeklyRanksReq(this.monday_date, this.area, super.buildUnknownFields());
        }

        public Builder monday_date(String r1) {
            this.monday_date = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetWeeklyRanksReq> r0 = ProtoAdapter.newMessageAdapter(GetWeeklyRanksReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public GetWeeklyRanksReq(String r2, String r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetWeeklyRanksReq(String r2, String r3, ByteString r4) {
        super(ADAPTER, r4);
        this.monday_date = r2;
        this.area = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetWeeklyRanksReq) == true) goto L8;
        return false;
    L8:
        GetWeeklyRanksReq r6 = (GetWeeklyRanksReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.monday_date, r6.monday_date) == false) goto L15;
        if (Internal.equals(this.area, r6.area) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.monday_date;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.area;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = r5 + r3;
        this.hashCode = r7;
        return r7;
    L7:
        r4 = 0;
        goto L8
    L13:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.monday_date = this.monday_date;
        r0.area = this.area;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
