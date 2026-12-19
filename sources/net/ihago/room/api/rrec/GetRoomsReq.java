package net.ihago.room.api.rrec;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class GetRoomsReq extends AndroidMessage<GetRoomsReq, Builder> {
    public static final ProtoAdapter<GetRoomsReq> ADAPTER = null;
    public static final Parcelable.Creator<GetRoomsReq> CREATOR = null;
    public static final Integer DEFAULT_TAB = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> rids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer tab;

    public static final class Builder extends Message.Builder<GetRoomsReq, Builder> {
        public List<String> rids;
        public int tab;

        public Builder() {
            this.rids = Internal.newMutableList();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public GetRoomsReq build() {
            return new GetRoomsReq(this.rids, Integer.valueOf(this.tab), super.buildUnknownFields());
        }

        public Builder rids(List<String> r1) {
            Internal.checkElementsNotNull(r1);
            this.rids = r1;
            return this;
        }

        public Builder tab(Integer r1) {
            this.tab = r1.intValue();
            return this;
        }
    }

    static {
        ProtoAdapter<GetRoomsReq> r0 = ProtoAdapter.newMessageAdapter(GetRoomsReq.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TAB = 0;
    }

    public GetRoomsReq(List<String> r2, Integer r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public GetRoomsReq(List<String> r2, Integer r3, ByteString r4) {
        super(ADAPTER, r4);
        this.rids = Internal.immutableCopyOf("rids", r2);
        this.tab = r3;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof GetRoomsReq) == true) goto L8;
        return false;
    L8:
        GetRoomsReq r6 = (GetRoomsReq) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (this.rids.equals(r6.rids) == false) goto L15;
        if (Internal.equals(this.tab, r6.tab) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = ((unknownFields().hashCode() * 37) + this.rids.hashCode()) * 37;
        Integer r2 = this.tab;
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
        r0.rids = Internal.copyOf(this.rids);
        r0.tab = this.tab.intValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
