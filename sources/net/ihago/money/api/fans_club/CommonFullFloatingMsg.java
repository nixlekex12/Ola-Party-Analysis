package net.ihago.money.api.fans_club;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class CommonFullFloatingMsg extends AndroidMessage<CommonFullFloatingMsg, Builder> {
    public static final ProtoAdapter<CommonFullFloatingMsg> ADAPTER = null;
    public static final Parcelable.Creator<CommonFullFloatingMsg> CREATOR = null;
    public static final String DEFAULT_BTN_TEXT = "";
    public static final String DEFAULT_CONTENT = "";
    public static final String DEFAULT_EXT = "";
    public static final String DEFAULT_ICON = "";
    public static final String DEFAULT_JUMP_URL = "";
    public static final String DEFAULT_TITLE = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "net.ihago.money.api.fans_club.Anchor#ADAPTER", tag = 1)
    public final Anchor anchor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String btn_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String jump_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String title;

    public static final class Builder extends Message.Builder<CommonFullFloatingMsg, Builder> {
        public Anchor anchor;
        public String btn_text;
        public String content;
        public String ext;
        public String icon;
        public String jump_url;
        public String title;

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
        public CommonFullFloatingMsg build() {
            return new CommonFullFloatingMsg(this.anchor, this.icon, this.title, this.content, this.btn_text, this.jump_url, this.ext, super.buildUnknownFields());
        }

        public Builder content(String r1) {
            this.content = r1;
            return this;
        }

        public Builder ext(String r1) {
            this.ext = r1;
            return this;
        }

        public Builder icon(String r1) {
            this.icon = r1;
            return this;
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }

        public Builder title(String r1) {
            this.title = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<CommonFullFloatingMsg> r0 = ProtoAdapter.newMessageAdapter(CommonFullFloatingMsg.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public CommonFullFloatingMsg(Anchor r10, String r11, String r12, String r13, String r14, String r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public CommonFullFloatingMsg(Anchor r2, String r3, String r4, String r5, String r6, String r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.anchor = r2;
        this.icon = r3;
        this.title = r4;
        this.content = r5;
        this.btn_text = r6;
        this.jump_url = r7;
        this.ext = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof CommonFullFloatingMsg) == true) goto L8;
        return false;
    L8:
        CommonFullFloatingMsg r6 = (CommonFullFloatingMsg) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.anchor, r6.anchor) == false) goto L25;
        if (Internal.equals(this.icon, r6.icon) == false) goto L25;
        if (Internal.equals(this.title, r6.title) == false) goto L25;
        if (Internal.equals(this.content, r6.content) == false) goto L25;
        if (Internal.equals(this.btn_text, r6.btn_text) == false) goto L25;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L25;
        if (Internal.equals(this.ext, r6.ext) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Anchor r2 = this.anchor;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.title;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.content;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.btn_text;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.jump_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.ext;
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
        r0.anchor = this.anchor;
        r0.icon = this.icon;
        r0.title = this.title;
        r0.content = this.content;
        r0.btn_text = this.btn_text;
        r0.jump_url = this.jump_url;
        r0.ext = this.ext;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
