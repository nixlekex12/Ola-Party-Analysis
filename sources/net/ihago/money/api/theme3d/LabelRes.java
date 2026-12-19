package net.ihago.money.api.theme3d;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class LabelRes extends AndroidMessage<LabelRes, Builder> {
    public static final ProtoAdapter<LabelRes> ADAPTER = null;
    public static final Parcelable.Creator<LabelRes> CREATOR = null;
    public static final String DEFAULT_LABEL = "";
    public static final String DEFAULT_START_COLOR = "";
    public static final String DEFAULT_STOP_COLOR = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String label;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String start_color;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String stop_color;

    public static final class Builder extends Message.Builder<LabelRes, Builder> {
        public String label;
        public String start_color;
        public String stop_color;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public LabelRes build() {
            return new LabelRes(this.label, this.start_color, this.stop_color, super.buildUnknownFields());
        }

        public Builder label(String r1) {
            this.label = r1;
            return this;
        }

        public Builder start_color(String r1) {
            this.start_color = r1;
            return this;
        }

        public Builder stop_color(String r1) {
            this.stop_color = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<LabelRes> r0 = ProtoAdapter.newMessageAdapter(LabelRes.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
    }

    public LabelRes(String r2, String r3, String r4) {
        this(r2, r3, r4, ByteString.EMPTY);
    }

    public LabelRes(String r2, String r3, String r4, ByteString r5) {
        super(ADAPTER, r5);
        this.label = r2;
        this.start_color = r3;
        this.stop_color = r4;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof LabelRes) == true) goto L8;
        return false;
    L8:
        LabelRes r6 = (LabelRes) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L17:
        return false;
    L11:
        if (Internal.equals(this.label, r6.label) == false) goto L17;
        if (Internal.equals(this.start_color, r6.start_color) == false) goto L17;
        if (Internal.equals(this.stop_color, r6.stop_color) == false) goto L17;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L17;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.label;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.start_color;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.stop_color;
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
        r0.label = this.label;
        r0.start_color = this.start_color;
        r0.stop_color = this.stop_color;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
