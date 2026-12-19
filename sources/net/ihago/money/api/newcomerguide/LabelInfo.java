package net.ihago.money.api.newcomerguide;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LabelInfo extends AndroidMessage<LabelInfo, Builder> {
    public static final ProtoAdapter<LabelInfo> ADAPTER = null;
    public static final Parcelable.Creator<LabelInfo> CREATOR = null;
    public static final String DEFAULT_LABEL_ICON = "";
    public static final Long DEFAULT_LABEL_ID = null;
    public static final String DEFAULT_LABEL_TEXT = "";
    public static final String DEFAULT_TEXT_COLOR = "";
    public static final String DEFAULT_TOAST_MSG = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String label_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long label_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String label_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String text_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String toast_msg;

    public static final class Builder extends Message.Builder<LabelInfo, Builder> {
        public String label_icon;
        public long label_id;
        public String label_text;
        public String text_color;
        public String toast_msg;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LabelInfo build() {
            return new LabelInfo(Long.valueOf(this.label_id), this.label_icon, this.label_text, this.toast_msg, this.text_color, super.buildUnknownFields());
        }

        public Builder label_icon(String r1) {
            this.label_icon = r1;
            return this;
        }

        public Builder label_id(Long r3) {
            this.label_id = r3.longValue();
            return this;
        }

        public Builder label_text(String r1) {
            this.label_text = r1;
            return this;
        }

        public Builder text_color(String r1) {
            this.text_color = r1;
            return this;
        }

        public Builder toast_msg(String r1) {
            this.toast_msg = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LabelInfo> r0 = ProtoAdapter.newMessageAdapter(LabelInfo.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_LABEL_ID = 0L;
    }

    public LabelInfo(Long r8, String r9, String r10, String r11, String r12) {
        this(r8, r9, r10, r11, r12, ByteString.EMPTY);
    }

    public LabelInfo(Long r2, String r3, String r4, String r5, String r6, ByteString r7) {
        super(ADAPTER, r7);
        this.label_id = r2;
        this.label_icon = r3;
        this.label_text = r4;
        this.toast_msg = r5;
        this.text_color = r6;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LabelInfo) == true) goto L8;
        return false;
    L8:
        LabelInfo r6 = (LabelInfo) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L21:
        return false;
    L11:
        if (Internal.equals(this.label_id, r6.label_id) == false) goto L21;
        if (Internal.equals(this.label_icon, r6.label_icon) == false) goto L21;
        if (Internal.equals(this.label_text, r6.label_text) == false) goto L21;
        if (Internal.equals(this.toast_msg, r6.toast_msg) == false) goto L21;
        if (Internal.equals(this.text_color, r6.text_color) == false) goto L21;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L25;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.label_id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.label_icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.label_text;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.toast_msg;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.text_color;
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
        r0.label_id = this.label_id.longValue();
        r0.label_icon = this.label_icon;
        r0.label_text = this.label_text;
        r0.toast_msg = this.toast_msg;
        r0.text_color = this.text_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
