package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class ServerGetActInfoReq extends AndroidMessage<ServerGetActInfoReq, Builder> {
    public static final ProtoAdapter<ServerGetActInfoReq> ADAPTER = null;
    public static final Parcelable.Creator<ServerGetActInfoReq> CREATOR = null;
    public static final Long DEFAULT_REGION = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> actId;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long region;

    public static final class Builder extends Message.Builder<ServerGetActInfoReq, Builder> {
        public List<String> actId;
        public long region;

        public Builder() {
            this.actId = Internal.newMutableList();
        }

        public Builder actId(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.actId = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public ServerGetActInfoReq build() {
            return new ServerGetActInfoReq(this.actId, Long.valueOf(this.region), super.buildUnknownFields());
        }

        public Builder region(Long r3) {
            this.region = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<ServerGetActInfoReq> r0 = ProtoAdapter.newMessageAdapter(ServerGetActInfoReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_REGION = 0L;
    }

    public ServerGetActInfoReq(List<String> r2, Long r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public ServerGetActInfoReq(List<String> r2, Long r3, ByteString r4) {
        super(ADAPTER, r4);
        this.actId = Internal.immutableCopyOf("actId", r2);
        this.region = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ServerGetActInfoReq) == true) goto L8;
        return false;
    L8:
        ServerGetActInfoReq r6 = (ServerGetActInfoReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.actId.equals(r6.actId) == false) goto L15;
        if (Internal.equals(this.region, r6.region) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.actId.hashCode()) * 37;
        Long r2 = this.region;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = r1 + r3;
        this.hashCode = r4;
        return r4;
    L7:
        r3 = 0;
        goto L8
    L10:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.actId = Internal.copyOf(this.actId);
        r0.region = this.region.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
