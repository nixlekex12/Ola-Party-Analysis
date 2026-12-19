package net.ihago.money.api.roomnotify;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Button extends AndroidMessage<Button, Builder> {
    public static final ProtoAdapter<Button> ADAPTER = null;
    public static final Parcelable.Creator<Button> CREATOR = null;
    public static final String DEFAULT_BTN_COLOR = "";
    public static final String DEFAULT_BTN_TXT = "";
    public static final String DEFAULT_JUMP_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String btn_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String btn_txt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String jump_url;

    public static final class Builder extends Message.Builder<Button, Builder> {
        public String btn_color;
        public String btn_txt;
        public String jump_url;

        public Builder() {
        }

        public Builder btn_color(String r1) {
            this.btn_color = r1;
            return this;
        }

        public Builder btn_txt(String r1) {
            this.btn_txt = r1;
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Button build() {
            return new Button(this.btn_txt, this.jump_url, this.btn_color, super.buildUnknownFields());
        }

        public Builder jump_url(String r1) {
            this.jump_url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Button> r0 = ProtoAdapter.newMessageAdapter(Button.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public Button(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public Button(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.btn_txt = r2;
        this.jump_url = r3;
        this.btn_color = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Button) == true) goto L8;
        return false;
    L8:
        Button r6 = (Button) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.btn_txt, r6.btn_txt) == false) goto L17;
        if (Internal.equals(this.jump_url, r6.jump_url) == false) goto L17;
        if (Internal.equals(this.btn_color, r6.btn_color) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.btn_txt;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.jump_url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.btn_color;
        if (r9 == null) goto L15;
        r3 = r9.hashCode();
    L15:
        int r10 = r8 + r3;
        this.hashCode = r10;
        return r10;
    L11:
        r7 = 0;
        goto L12
    L7:
        r4 = 0;
        goto L8
    L17:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.btn_txt = this.btn_txt;
        r0.jump_url = this.jump_url;
        r0.btn_color = this.btn_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
