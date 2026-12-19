package net.ihago.money.api.giftguide;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class SendMsg extends AndroidMessage<SendMsg, Builder> {
    public static final ProtoAdapter<SendMsg> ADAPTER = null;
    public static final Parcelable.Creator<SendMsg> CREATOR = null;
    public static final String DEFAULT_BODY = "";
    public static final Long DEFAULT_EXPIRE_TIME = null;
    public static final Long DEFAULT_PROPS_ID = null;
    public static final String DEFAULT_SOURCE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.giftguide.Resource#ADAPTER", tag = 1)
    public final Resource bg_res;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String body;

    @WireField(adapter = "net.ihago.money.api.giftguide.Button#ADAPTER", tag = 10)
    public final Button button;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public final Long expire_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long props_id;

    @WireField(adapter = "net.ihago.money.api.giftguide.RichTxt#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<RichTxt> rich_txts;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String source;

    public static final class Builder extends Message.Builder<SendMsg, Builder> {
        public Resource bg_res;
        public String body;
        public Button button;
        public long expire_time;
        public long props_id;
        public List<RichTxt> rich_txts;
        public String source;

        public Builder() {
            this.rich_txts = Internal.newMutableList();
        }

        public Builder bg_res(Resource r1) {
            this.bg_res = r1;
            return this;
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
        public SendMsg build() {
            return new SendMsg(this.source, this.bg_res, this.body, this.rich_txts, Long.valueOf(this.props_id), this.button, Long.valueOf(this.expire_time), super.buildUnknownFields());
        }

        public Builder button(Button r1) {
            this.button = r1;
            return this;
        }

        public Builder expire_time(Long r3) {
            this.expire_time = r3.longValue();
            return this;
        }

        public Builder props_id(Long r3) {
            this.props_id = r3.longValue();
            return this;
        }

        public Builder rich_txts(List<RichTxt> r1) {
            Internal.checkElementsNotNull(r1);
            this.rich_txts = r1;
            return this;
        }

        public Builder source(String r1) {
            this.source = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<SendMsg> r0 = ProtoAdapter.newMessageAdapter(SendMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_PROPS_ID = 0L;
        DEFAULT_EXPIRE_TIME = 0L;
    }

    public SendMsg(String r10, Resource r11, String r12, List<RichTxt> r13, Long r14, Button r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public SendMsg(String r2, Resource r3, String r4, List<RichTxt> r5, Long r6, Button r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        this.source = r2;
        this.bg_res = r3;
        this.body = r4;
        this.rich_txts = Internal.immutableCopyOf("rich_txts", r5);
        this.props_id = r6;
        this.button = r7;
        this.expire_time = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof SendMsg) == true) goto L8;
        return false;
    L8:
        SendMsg r6 = (SendMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.source, r6.source) == false) goto L25;
        if (Internal.equals(this.bg_res, r6.bg_res) == false) goto L25;
        if (Internal.equals(this.body, r6.body) == false) goto L25;
        if (this.rich_txts.equals(r6.rich_txts) == false) goto L25;
        if (Internal.equals(this.props_id, r6.props_id) == false) goto L25;
        if (Internal.equals(this.button, r6.button) == false) goto L25;
        if (Internal.equals(this.expire_time, r6.expire_time) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.source;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        Resource r6 = this.bg_res;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.body;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (((r8 + r10) * 37) + this.rich_txts.hashCode()) * 37;
        Long r12 = this.props_id;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Button r15 = this.button;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.expire_time;
        if (r18 == null) goto L27;
        r3 = r18.hashCode();
    L27:
        int r19 = r17 + r3;
        this.hashCode = r19;
        return r19;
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
    L29:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.source = this.source;
        r0.bg_res = this.bg_res;
        r0.body = this.body;
        r0.rich_txts = Internal.copyOf(this.rich_txts);
        r0.props_id = this.props_id.longValue();
        r0.button = this.button;
        r0.expire_time = this.expire_time.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
