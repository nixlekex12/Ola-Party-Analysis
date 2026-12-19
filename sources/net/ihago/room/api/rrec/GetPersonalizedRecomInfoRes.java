package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetPersonalizedRecomInfoRes extends AndroidMessage<GetPersonalizedRecomInfoRes, Builder> {
    public static final ProtoAdapter<GetPersonalizedRecomInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetPersonalizedRecomInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_IS_DISPLAY_SWITCH = null;
    public static final Boolean DEFAULT_RECOM_STATUS = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean is_display_switch;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 11)
    public final Boolean recom_status;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetPersonalizedRecomInfoRes, Builder> {
        public boolean is_display_switch;
        public boolean recom_status;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetPersonalizedRecomInfoRes build() {
            return new GetPersonalizedRecomInfoRes(this.result, Boolean.valueOf(this.is_display_switch), Boolean.valueOf(this.recom_status), super.buildUnknownFields());
        }

        public Builder is_display_switch(Boolean r1) {
            this.is_display_switch = r1.booleanValue();
            return this;
        }

        public Builder recom_status(Boolean r1) {
            this.recom_status = r1.booleanValue();
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetPersonalizedRecomInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetPersonalizedRecomInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        Boolean r1 = Boolean.FALSE;
        DEFAULT_IS_DISPLAY_SWITCH = r1;
        DEFAULT_RECOM_STATUS = r1;
    }

    public GetPersonalizedRecomInfoRes(Result r2, Boolean r3, Boolean r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetPersonalizedRecomInfoRes(Result r2, Boolean r3, Boolean r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.is_display_switch = r3;
        this.recom_status = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetPersonalizedRecomInfoRes) == true) goto L8;
        return false;
    L8:
        GetPersonalizedRecomInfoRes r6 = (GetPersonalizedRecomInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.is_display_switch, r6.is_display_switch) == false) goto L17;
        if (Internal.equals(this.recom_status, r6.recom_status) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_display_switch;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        Boolean r9 = this.recom_status;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.result = this.result;
        r0.is_display_switch = this.is_display_switch.booleanValue();
        r0.recom_status = this.recom_status.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
