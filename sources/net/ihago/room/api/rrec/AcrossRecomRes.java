package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import common.Result;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AcrossRecomRes extends AndroidMessage<AcrossRecomRes, Builder> {
    public static final ProtoAdapter<AcrossRecomRes> ADAPTER = null;
    public static final Parcelable.Creator<AcrossRecomRes> CREATOR = null;
    public static final Integer DEFAULT_ACROSS_RECOM_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public final Integer across_recom_type;

    @WireField(adapter = "net.ihago.room.api.rrec.RoomTabItem#ADAPTER", label = WireField.Label.REPEATED, tag = 10)
    public final List<RoomTabItem> channels;

    @WireField(adapter = "common.Result#ADAPTER", tag = 1)
    public final Result result;

    public static final class Builder extends Message.Builder<AcrossRecomRes, Builder> {
        public int across_recom_type;
        public List<RoomTabItem> channels;
        public Result result;

        public Builder() {
            this.channels = Internal.newMutableList();
        }

        public Builder across_recom_type(Integer r1) {
            this.across_recom_type = r1.intValue();
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AcrossRecomRes build() {
            return new AcrossRecomRes(this.result, this.channels, Integer.valueOf(this.across_recom_type), super.buildUnknownFields());
        }

        public Builder channels(List<RoomTabItem> r1) {
            Internal.checkElementsNotNull(r1);
            this.channels = r1;
            return this;
        }

        public Builder result(Result r1) {
            this.result = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<AcrossRecomRes> r0 = ProtoAdapter.newMessageAdapter(AcrossRecomRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ACROSS_RECOM_TYPE = 0;
    }

    public AcrossRecomRes(Result r2, List<RoomTabItem> r3, Integer r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public AcrossRecomRes(Result r2, List<RoomTabItem> r3, Integer r4, ByteString r5) {
        super(ADAPTER, r5);
        this.result = r2;
        this.channels = Internal.immutableCopyOf("channels", r3);
        this.across_recom_type = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AcrossRecomRes) == true) goto L8;
        return false;
    L8:
        AcrossRecomRes r6 = (AcrossRecomRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.result, r6.result) == false) goto L17;
        if (this.channels.equals(r6.channels) == false) goto L17;
        if (Internal.equals(this.across_recom_type, r6.across_recom_type) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Result r2 = this.result;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.channels.hashCode()) * 37;
        Integer r6 = this.across_recom_type;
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
        r0.result = this.result;
        r0.channels = Internal.copyOf(this.channels);
        r0.across_recom_type = this.across_recom_type.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
