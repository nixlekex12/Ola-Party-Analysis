package net.ihago.money.api.newuserlabel;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Label extends AndroidMessage<Label, Builder> {
    public static final ProtoAdapter<Label> ADAPTER = null;
    public static final Parcelable.Creator<Label> CREATOR = null;
    public static final String DEFAULT_LABEL_URL = "";
    public static final String DEFAULT_TEXT_COLOR = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> label_content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String label_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String text_color;

    public static final class Builder extends Message.Builder<Label, Builder> {
        public Map<String, String> label_content;
        public String label_url;
        public String text_color;

        public Builder() {
            this.label_content = Internal.newMutableMap();
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Label build() {
            return new Label(this.label_url, this.label_content, this.text_color, super.buildUnknownFields());
        }

        public Builder label_content(Map<String, String> r1) {
            Internal.checkElementsNotNull(r1);
            this.label_content = r1;
            return this;
        }

        public Builder label_url(String r1) {
            this.label_url = r1;
            return this;
        }

        public Builder text_color(String r1) {
            this.text_color = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Label> r0 = ProtoAdapter.newMessageAdapter(Label.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public Label(String r2, Map<String, String> r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public Label(String r2, Map<String, String> r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.label_url = r2;
        this.label_content = Internal.immutableCopyOf("label_content", r3);
        this.text_color = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Label) == true) goto L8;
        return false;
    L8:
        Label r6 = (Label) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.label_url, r6.label_url) == false) goto L17;
        if (this.label_content.equals(r6.label_content) == false) goto L17;
        if (Internal.equals(this.text_color, r6.text_color) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L13;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.label_url;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (((r1 + r4) * 37) + this.label_content.hashCode()) * 37;
        String r6 = this.text_color;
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
        r0.label_url = this.label_url;
        r0.label_content = Internal.copyOf(this.label_content);
        r0.text_color = this.text_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
