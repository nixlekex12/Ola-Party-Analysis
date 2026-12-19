package net.ihago.money.api.familymall;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntryInfoRes extends AndroidMessage<GetEntryInfoRes, Builder> {
    public static final ProtoAdapter<GetEntryInfoRes> ADAPTER = null;
    public static final Parcelable.Creator<GetEntryInfoRes> CREATOR = null;
    public static final Boolean DEFAULT_RED_POINT = null;
    public static final String DEFAULT_RED_POINT_VER = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public final Boolean red_point;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public final String red_point_ver;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<GetEntryInfoRes, Builder> {
        public boolean red_point;
        public String red_point_ver;
        public Result result;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntryInfoRes build() {
            return new GetEntryInfoRes(this.result, Boolean.valueOf(this.red_point), this.red_point_ver, super.buildUnknownFields());
        }

        public Builder red_point(Boolean r1) {
            this.red_point = r1.booleanValue();
            return this;
        }

        public Builder red_point_ver(String r1) {
            this.red_point_ver = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntryInfoRes> r0 = ProtoAdapter.newMessageAdapter(GetEntryInfoRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RED_POINT = Boolean.FALSE;
    }

    public GetEntryInfoRes(Result r2, Boolean r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetEntryInfoRes(Result r2, Boolean r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.red_point = r3;
        this.red_point_ver = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntryInfoRes) == true) goto L8;
        return false;
    L8:
        GetEntryInfoRes r6 = (GetEntryInfoRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (Internal.equals(this.red_point, r6.red_point) == false) goto L17;
        if (Internal.equals(this.red_point_ver, r6.red_point_ver) == false) goto L17;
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
        Boolean r6 = this.red_point;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.red_point_ver;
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
        r0.red_point = this.red_point.booleanValue();
        r0.red_point_ver = this.red_point_ver;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
