package net.ihago.money.api.appconfigcenter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomBannersConfigReq extends AndroidMessage<GetRoomBannersConfigReq, Builder> {
    public static final ProtoAdapter<GetRoomBannersConfigReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomBannersConfigReq> CREATOR = null;
    public static final Long DEFAULT_SEQUENCE = null;
    public static final Long DEFAULT_VERSION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public final Map<String, String> extras;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 1)
    public final Long sequence;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 2)
    public final Long version;

    public static final class Builder extends Message.Builder<GetRoomBannersConfigReq, Builder> {
        public Map<String, String> extras;
        public long sequence;
        public long version;

        public Builder() {
            this.extras = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomBannersConfigReq build() {
            return new GetRoomBannersConfigReq(Long.valueOf(this.sequence), Long.valueOf(this.version), this.extras, super.buildUnknownFields());
        }

        public Builder extras(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.extras = r1;
            return this;
        }

        public Builder sequence(Long r3) {
            this.sequence = r3.longValue();
            return this;
        }

        public Builder version(Long r3) {
            this.version = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomBannersConfigReq> r0 = ProtoAdapter.newMessageAdapter(GetRoomBannersConfigReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_SEQUENCE = 0L;
        DEFAULT_VERSION = 0L;
    }

    public GetRoomBannersConfigReq(Long r2, Long r3, Map<String, String> r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public GetRoomBannersConfigReq(Long r2, Long r3, Map<String, String> r4, ByteString r5) {
        super(ADAPTER, r5);
        this.sequence = r2;
        this.version = r3;
        this.extras = Internal.immutableCopyOf("extras", r4);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomBannersConfigReq) == true) goto L8;
        return false;
    L8:
        GetRoomBannersConfigReq r6 = (GetRoomBannersConfigReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.sequence, r6.sequence) == false) goto L17;
        if (Internal.equals(this.version, r6.version) == false) goto L17;
        if (this.extras.equals(r6.extras) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.sequence;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Long r6 = this.version;
        if (r6 == null) goto L11;
        r3 = r6.hashCode();
    L11:
        int r7 = ((r5 + r3) * 37) + this.extras.hashCode();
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
        r0.sequence = this.sequence.longValue();
        r0.version = this.version.longValue();
        r0.extras = Internal.copyOf(this.extras);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
