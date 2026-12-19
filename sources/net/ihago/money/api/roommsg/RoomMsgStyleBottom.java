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
public final class RoomMsgStyleBottom extends AndroidMessage<RoomMsgStyleBottom, Builder> {
    public static final ProtoAdapter<RoomMsgStyleBottom> ADAPTER = null;
    public static final Parcelable.Creator<RoomMsgStyleBottom> CREATOR = null;
    public static final String DEFAULT_BODY = "";
    public static final String DEFAULT_BOTTOM_TXT = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String body;

    @WireField(adapter = "net.ihago.money.api.roommsg.Resource#ADAPTER", tag = 6)
    public final Resource bottom_res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String bottom_txt;

    @WireField(adapter = "net.ihago.money.api.roommsg.Button#ADAPTER", tag = 10)
    public final Button button;

    @WireField(adapter = "net.ihago.money.api.roommsg.Resource#ADAPTER", tag = 1)
    public final Resource left_res;

    @WireField(adapter = "net.ihago.money.api.roommsg.RichTxt#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<RichTxt> rich_txts;

    @WireField(adapter = "net.ihago.money.api.roommsg.Resource#ADAPTER", tag = 5)
    public final Resource right_res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String title;

    public static final class Builder extends Message.Builder<RoomMsgStyleBottom, Builder> {
        public String body;
        public Resource bottom_res;
        public String bottom_txt;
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

        public Builder bottom_res(Resource r1) {
            this.bottom_res = r1;
            return this;
        }

        public Builder bottom_txt(String r1) {
            this.bottom_txt = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public RoomMsgStyleBottom build() {
            return new RoomMsgStyleBottom(this.left_res, this.title, this.body, this.rich_txts, this.right_res, this.bottom_res, this.bottom_txt, this.button, super.buildUnknownFields());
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
        ProtoAdapter<RoomMsgStyleBottom> r0 = ProtoAdapter.newMessageAdapter(RoomMsgStyleBottom.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public RoomMsgStyleBottom(Resource r11, String r12, String r13, List<RichTxt> r14, Resource r15, Resource r16, String r17, Button r18) {
        this(r11, r12, r13, r14, r15, r16, r17, r18, ByteString.EMPTY);
    }

    public RoomMsgStyleBottom(Resource r2, String r3, String r4, List<RichTxt> r5, Resource r6, Resource r7, String r8, Button r9, ByteString r10) {
        super(ADAPTER, r10);
        this.left_res = r2;
        this.title = r3;
        this.body = r4;
        this.rich_txts = Internal.immutableCopyOf("rich_txts", r5);
        this.right_res = r6;
        this.bottom_res = r7;
        this.bottom_txt = r8;
        this.button = r9;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof RoomMsgStyleBottom) == true) goto L8;
        return false;
    L8:
        RoomMsgStyleBottom r6 = (RoomMsgStyleBottom) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L27:
        return false;
    L11:
        if (Internal.equals(this.left_res, r6.left_res) == false) goto L27;
        if (Internal.equals(this.title, r6.title) == false) goto L27;
        if (Internal.equals(this.body, r6.body) == false) goto L27;
        if (this.rich_txts.equals(r6.rich_txts) == false) goto L27;
        if (Internal.equals(this.right_res, r6.right_res) == false) goto L27;
        if (Internal.equals(this.bottom_res, r6.bottom_res) == false) goto L27;
        if (Internal.equals(this.bottom_txt, r6.bottom_txt) == false) goto L27;
        if (Internal.equals(this.button, r6.button) == false) goto L27;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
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
        Resource r15 = this.bottom_res;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.bottom_txt;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Button r21 = this.button;
        if (r21 == null) goto L31;
        r3 = r21.hashCode();
    L31:
        int r22 = r20 + r3;
        this.hashCode = r22;
        return r22;
    L27:
        r19 = 0;
        goto L28
    L23:
        r16 = 0;
        goto L24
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
    L33:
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
        r0.bottom_res = this.bottom_res;
        r0.bottom_txt = this.bottom_txt;
        r0.button = this.button;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
