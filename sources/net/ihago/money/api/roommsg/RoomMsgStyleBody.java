package net.ihago.money.api.roommsg;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomMsgStyleBody extends AndroidMessage<RoomMsgStyleBody, Builder> {
    public static final ProtoAdapter<RoomMsgStyleBody> ADAPTER = null;
    public static final Parcelable.Creator<RoomMsgStyleBody> CREATOR = null;
    public static final String DEFAULT_BODY = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String body;

    @WireField(adapter = "net.ihago.money.api.roommsg.Button#ADAPTER", tag = 10)
    public final Button button;

    @WireField(adapter = "net.ihago.money.api.roommsg.RichTxt#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<RichTxt> rich_txts;

    public static final class Builder extends Message.Builder<RoomMsgStyleBody, Builder> {
        public String body;
        public Button button;
        public List<RichTxt> rich_txts;

        public Builder() {
            this.rich_txts = Internal.newMutableList();
        }

        public Builder body(String r1) {
            this.body = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomMsgStyleBody build() {
            return new RoomMsgStyleBody(this.body, this.rich_txts, this.button, super.buildUnknownFields());
        }

        public Builder button(Button r1) {
            this.button = r1;
            return this;
        }

        public Builder rich_txts(List<RichTxt> r1) {
            Internal.checkElementsNotNull(r1);
            this.rich_txts = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomMsgStyleBody> r0 = ProtoAdapter.newMessageAdapter(RoomMsgStyleBody.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RoomMsgStyleBody(String r2, List<RichTxt> r3, Button r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public RoomMsgStyleBody(String r2, List<RichTxt> r3, Button r4, ByteString r5) {
        super(ADAPTER, r5);
        this.body = r2;
        this.rich_txts = Internal.immutableCopyOf("rich_txts", r3);
        this.button = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomMsgStyleBody) == true) goto L8;
        return false;
    L8:
        RoomMsgStyleBody r6 = (RoomMsgStyleBody) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.body, r6.body) == false) goto L17;
        if (this.rich_txts.equals(r6.rich_txts) == false) goto L17;
        if (Internal.equals(this.button, r6.button) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.body;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.rich_txts.hashCode()) * 37;
        Button r6 = this.button;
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
        r0.body = this.body;
        r0.rich_txts = Internal.copyOf(this.rich_txts);
        r0.button = this.button;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
