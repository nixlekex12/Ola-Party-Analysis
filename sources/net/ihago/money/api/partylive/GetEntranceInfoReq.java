package net.ihago.money.api.partylive;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetEntranceInfoReq extends AndroidMessage<GetEntranceInfoReq, Builder> {
    public static final ProtoAdapter<GetEntranceInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<GetEntranceInfoReq> CREATOR = null;
    public static final Boolean DEFAULT_IS_VIDEO_OPEN = null;
    public static final Integer DEFAULT_PLUGIN_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean is_video_open;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer plugin_type;

    public static final class Builder extends Message.Builder<GetEntranceInfoReq, Builder> {
        public boolean is_video_open;
        public int plugin_type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetEntranceInfoReq build() {
            return new GetEntranceInfoReq(Integer.valueOf(this.plugin_type), Boolean.valueOf(this.is_video_open), super.buildUnknownFields());
        }

        public Builder is_video_open(Boolean r1) {
            this.is_video_open = r1.booleanValue();
            return this;
        }

        public Builder plugin_type(Integer r1) {
            this.plugin_type = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetEntranceInfoReq> r0 = ProtoAdapter.newMessageAdapter(GetEntranceInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PLUGIN_TYPE = 0;
        DEFAULT_IS_VIDEO_OPEN = Boolean.FALSE;
    }

    public GetEntranceInfoReq(Integer r2, Boolean r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetEntranceInfoReq(Integer r2, Boolean r3, ByteString r4) {
        super(ADAPTER, r4);
        this.plugin_type = r2;
        this.is_video_open = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetEntranceInfoReq) == true) goto L8;
        return false;
    L8:
        GetEntranceInfoReq r6 = (GetEntranceInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.plugin_type, r6.plugin_type) == false) goto L15;
        if (Internal.equals(this.is_video_open, r6.is_video_open) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.plugin_type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Boolean r6 = this.is_video_open;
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
        r0.plugin_type = this.plugin_type.intValue();
        r0.is_video_open = this.is_video_open.booleanValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
