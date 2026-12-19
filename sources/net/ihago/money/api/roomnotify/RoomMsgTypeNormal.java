package net.ihago.money.api.roomnotify;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class RoomMsgTypeNormal extends AndroidMessage<RoomMsgTypeNormal, Builder> {
    public static final ProtoAdapter<RoomMsgTypeNormal> ADAPTER = null;
    public static final Parcelable.Creator<RoomMsgTypeNormal> CREATOR = null;
    public static final String DEFAULT_BODY = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String body;

    @WireField(adapter = "net.ihago.money.api.roomnotify.Button#ADAPTER", tag = 10)
    public final Button button;

    @WireField(adapter = "net.ihago.money.api.roomnotify.Resource#ADAPTER", tag = 1)
    public final Resource left_res;

    @WireField(adapter = "net.ihago.money.api.roomnotify.RichTxt#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<RichTxt> rich_txts;

    @WireField(adapter = "net.ihago.money.api.roomnotify.Resource#ADAPTER", tag = 5)
    public final Resource right_res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String title;

    public static final class Builder extends Message.Builder<RoomMsgTypeNormal, Builder> {
        public String body;
        public Button button;
        public Resource left_res;
        public List<RichTxt> rich_txts;
        public Resource right_res;
        public String title;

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
        public RoomMsgTypeNormal build() {
            return new RoomMsgTypeNormal(this.left_res, this.title, this.body, this.rich_txts, this.right_res, this.button, super.buildUnknownFields());
        }

        public Builder button(Button r1) {
            this.button = r1;
            return this;
        }

        public Builder left_res(Resource r1) {
            this.left_res = r1;
            return this;
        }

        public Builder rich_txts(List<RichTxt> r1) {
            Internal.checkElementsNotNull(r1);
            this.rich_txts = r1;
            return this;
        }

        public Builder right_res(Resource r1) {
            this.right_res = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<RoomMsgTypeNormal> r0 = ProtoAdapter.newMessageAdapter(RoomMsgTypeNormal.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RoomMsgTypeNormal(Resource r9, String r10, String r11, List<RichTxt> r12, Resource r13, Button r14) {
        this(r9, r10, r11, r12, r13, r14, ByteString.EMPTY);
    }

    public RoomMsgTypeNormal(Resource r2, String r3, String r4, List<RichTxt> r5, Resource r6, Button r7, ByteString r8) {
        super(ADAPTER, r8);
        this.left_res = r2;
        this.title = r3;
        this.body = r4;
        this.rich_txts = Internal.immutableCopyOf("rich_txts", r5);
        this.right_res = r6;
        this.button = r7;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomMsgTypeNormal) == true) goto L8;
        return false;
    L8:
        RoomMsgTypeNormal r6 = (RoomMsgTypeNormal) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L23:
        return false;
    L11:
        if (Internal.equals(this.left_res, r6.left_res) == false) goto L23;
        if (Internal.equals(this.title, r6.title) == false) goto L23;
        if (Internal.equals(this.body, r6.body) == false) goto L23;
        if (this.rich_txts.equals(r6.rich_txts) == false) goto L23;
        if (Internal.equals(this.right_res, r6.right_res) == false) goto L23;
        if (Internal.equals(this.button, r6.button) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Resource r2 = this.left_res;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.title;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.body;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.rich_txts.hashCode()) * 37;
        Resource r12 = this.right_res;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Button r15 = this.button;
        if (r15 == null) goto L23;
        r3 = r15.hashCode();
    L23:
        int r16 = r14 + r3;
        this.hashCode = r16;
        return r16;
    L19:
        r13 = 0;
        goto L20
    L15:
        r10 = 0;
        goto L16
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L25:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.left_res = this.left_res;
        r0.title = this.title;
        r0.body = this.body;
        r0.rich_txts = Internal.copyOf(this.rich_txts);
        r0.right_res = this.right_res;
        r0.button = this.button;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
