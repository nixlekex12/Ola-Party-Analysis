package net.ihago.channel.srv.callact;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomAct extends AndroidMessage<RoomAct, Builder> {
    public static final ProtoAdapter<RoomAct> ADAPTER = null;
    public static final Parcelable.Creator<RoomAct> CREATOR = null;
    public static final String DEFAULT_CID = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.channel.srv.callact.ActDetail#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ActDetail> act_details;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String cid;

    public static final class Builder extends Message.Builder<RoomAct, Builder> {
        public List<ActDetail> act_details;
        public String cid;

        public Builder() {
            this.act_details = Internal.newMutableList();
        }

        public Builder act_details(List<ActDetail> r1) {
            Internal.checkElementsNotNull(r1);
            this.act_details = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomAct build() {
            return new RoomAct(this.cid, this.act_details, super.buildUnknownFields());
        }

        public Builder cid(String r1) {
            this.cid = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomAct> r0 = ProtoAdapter.newMessageAdapter(RoomAct.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RoomAct(String r2, List<ActDetail> r3) {
        this(r2, r3, ByteString.EMPTY);
    }

    public RoomAct(String r2, List<ActDetail> r3, ByteString r4) {
        super(ADAPTER, r4);
        this.cid = r2;
        this.act_details = Internal.immutableCopyOf("act_details", r3);
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomAct) == true) goto L8;
        return false;
    L8:
        RoomAct r6 = (RoomAct) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L15:
        return false;
    L11:
        if (Internal.equals(this.cid, r6.cid) == false) goto L15;
        if (this.act_details.equals(r6.act_details) == false) goto L15;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L10;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.cid;
        if (r2 == null) goto L7;
        int r3 = r2.hashCode();
    L8:
        int r4 = ((r1 + r3) * 37) + this.act_details.hashCode();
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
        r0.cid = this.cid;
        r0.act_details = Internal.copyOf(this.act_details);
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
