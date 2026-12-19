package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommonFloatingMsg extends AndroidMessage<CommonFloatingMsg, Builder> {
    public static final ProtoAdapter<CommonFloatingMsg> ADAPTER = null;
    public static final Parcelable.Creator<CommonFloatingMsg> CREATOR = null;
    public static final String DEFAULT_BTN_TEXT = "";
    public static final String DEFAULT_CONTENT = "";
    public static final String DEFAULT_EXT = "";
    public static final String DEFAULT_JUMP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.fans_club.Anchor#ADAPTER", tag = 1)
    public final Anchor anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String btn_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String jump_url;

    public static final class Builder extends Message.Builder<CommonFloatingMsg, Builder> {
        public Anchor anchor;
        public String btn_text;
        public String content;
        public String ext;
        public String jump_url;

        public Builder() {
        }

        public Builder anchor(Anchor r1) {
            this.anchor = r1;
            return this;
        }

        public Builder btn_text(String r1) {
            this.btn_text = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public CommonFloatingMsg build() {
            return new CommonFloatingMsg(this.anchor, this.content, this.btn_text, this.jump_url, this.ext, super.buildUnknownFields());
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder ext(String r1) {
            this.ext = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CommonFloatingMsg> r0 = ProtoAdapter.newMessageAdapter(CommonFloatingMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CommonFloatingMsg(Anchor r8, String r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public CommonFloatingMsg(Anchor r2, String r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.anchor = r2;
        this.content = r3;
        this.btn_text = r4;
        this.jump_url = r5;
        this.ext = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommonFloatingMsg) == true) goto L8;
        return false;
    L8:
        CommonFloatingMsg r6 = (CommonFloatingMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.anchor, r6.anchor) == false) goto L21;
        if (Internal.equals(this.content, r6.content) == false) goto L21;
        if (Internal.equals(this.btn_text, r6.btn_text) == false) goto L21;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L21;
        if (Internal.equals(this.ext, r6.ext) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Anchor r2 = this.anchor;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.content;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.btn_text;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.jump_url;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.ext;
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
        r0.anchor = this.anchor;
        r0.content = this.content;
        r0.btn_text = this.btn_text;
        r0.jump_url = this.jump_url;
        r0.ext = this.ext;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
