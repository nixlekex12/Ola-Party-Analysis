package net.ihago.rec.srv.home;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import net.ihago.room.api.relationchainrrec.GetHomeChannelsRes;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SpecialTabContent extends AndroidMessage<SpecialTabContent, Builder> {
    public static final ProtoAdapter<SpecialTabContent> ADAPTER = null;
    public static final Parcelable.Creator<SpecialTabContent> CREATOR = null;
    public static final Long DEFAULT_RESTYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.room.api.relationchainrrec.GetHomeChannelsRes#ADAPTER", tag = 2)
    public final GetHomeChannelsRes getHomeChannelsRes;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long resType;

    public static final class Builder extends Message.Builder<SpecialTabContent, Builder> {
        public GetHomeChannelsRes getHomeChannelsRes;
        public long resType;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public SpecialTabContent build() {
            return new SpecialTabContent(Long.valueOf(this.resType), this.getHomeChannelsRes, super.buildUnknownFields());
        }

        public Builder getHomeChannelsRes(GetHomeChannelsRes r1) {
            this.getHomeChannelsRes = r1;
            return this;
        }

        public Builder resType(Long r3) {
            this.resType = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<SpecialTabContent> r0 = ProtoAdapter.newMessageAdapter(SpecialTabContent.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RESTYPE = 0L;
    }

    public SpecialTabContent(Long r2, GetHomeChannelsRes r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public SpecialTabContent(Long r2, GetHomeChannelsRes r3, ByteString r4) {
        super(ADAPTER, r4);
        this.resType = r2;
        this.getHomeChannelsRes = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SpecialTabContent) == true) goto L8;
        return false;
    L8:
        SpecialTabContent r6 = (SpecialTabContent) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.resType, r6.resType) == false) goto L15;
        if (Internal.equals(this.getHomeChannelsRes, r6.getHomeChannelsRes) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.resType;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        GetHomeChannelsRes r6 = this.getHomeChannelsRes;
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
        r0.resType = this.resType.longValue();
        r0.getHomeChannelsRes = this.getHomeChannelsRes;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
