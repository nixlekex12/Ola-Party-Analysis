package net.ihago.omega.api.stickies;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireEnum;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class Sticky extends AndroidMessage<Sticky, Builder> {
    public static final ProtoAdapter<Sticky> ADAPTER = null;
    public static final Parcelable.Creator<Sticky> CREATOR = null;
    public static final Align DEFAULT_ALIGN = null;
    public static final Integer DEFAULT_ID = null;
    public static final String DEFAULT_POSITION = "";
    public static final Long DEFAULT_SEQ_ID = null;
    public static final String DEFAULT_TEXT = "";
    public static final String DEFAULT_URL = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;
    private int _align_value;

    @WireField(adapter = "net.ihago.omega.api.stickies.Sticky$Align#ADAPTER", tag = 5)
    public final Align align;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String position;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long seq_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String url;

    public static final enum Align extends Enum<Align> implements WireEnum {
        private static final /* synthetic */ Align[] $VALUES = null;
        public static final ProtoAdapter<Align> ADAPTER = null;
        public static final Align CENTER = null;
        public static final Align RIGHT = null;
        public static final Align UNRECOGNIZED = null;
        private final int value;

        static {
            Align r0 = new Align("CENTER", 0, 0);
            CENTER = r0;
            Align r1 = new Align("RIGHT", 1, 1);
            RIGHT = r1;
            Align r3 = new Align("UNRECOGNIZED", 2, -1);
            UNRECOGNIZED = r3;
            $VALUES = new Align[]{r0, r1, r3};
            ADAPTER = ProtoAdapter.newEnumAdapter(Align.class);
        }

        private Align(String r1, int r2, int r3) {
            super(r1, r2);
            this.value = r3;
        }

        public static Align fromValue(int r1) {
            if (r1 == 0) goto L10;
            if (r1 == 1) goto L8;
            return UNRECOGNIZED;
        L8:
            return RIGHT;
        L10:
            return CENTER;
        }

        public static Align valueOf(String r1) {
            return (Align) Enum.valueOf(Align.class, r1);
        }

        public static Align[] values() {
            return (Align[]) $VALUES.clone();
        }

        @Override // com.squareup.wire.WireEnum
        public int getValue() {
            return this.value;
        }
    }

    public static final class Builder extends Message.Builder<Sticky, Builder> {
        private int _align_value;
        public Align align;
        public int id;
        public String position;
        public long seq_id;
        public String text;
        public String url;

        public Builder() {
        }

        static /* synthetic */ int access$002(Builder r0, int r1) {
            r0._align_value = r1;
            return r1;
        }

        public Builder align(Align r2) {
            this.align = r2;
            if (r2 == Align.UNRECOGNIZED) goto L5;
            this._align_value = r2.getValue();
        L5:
            return this;
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public Sticky build() {
            return new Sticky(Integer.valueOf(this.id), this.url, this.text, this.position, this.align, this._align_value, Long.valueOf(this.seq_id), super.buildUnknownFields());
        }

        public Builder id(Integer r1) {
            this.id = r1.intValue();
            return this;
        }

        public Builder position(String r1) {
            this.position = r1;
            return this;
        }

        public Builder seq_id(Long r3) {
            this.seq_id = r3.longValue();
            return this;
        }

        public Builder text(String r1) {
            this.text = r1;
            return this;
        }

        public Builder url(String r1) {
            this.url = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<Sticky> r0 = ProtoAdapter.newMessageAdapter(Sticky.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_ID = 0;
        DEFAULT_ALIGN = Align.CENTER;
        DEFAULT_SEQ_ID = 0L;
    }

    public Sticky(Integer r10, String r11, String r12, String r13, Align r14, int r15, Long r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public Sticky(Integer r2, String r3, String r4, String r5, Align r6, int r7, Long r8, ByteString r9) {
        super(ADAPTER, r9);
        DEFAULT_ALIGN.getValue();
        this.id = r2;
        this.url = r3;
        this.text = r4;
        this.position = r5;
        this.align = r6;
        this._align_value = r7;
        this.seq_id = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof Sticky) == true) goto L8;
        return false;
    L8:
        Sticky r6 = (Sticky) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.id, r6.id) == false) goto L25;
        if (Internal.equals(this.url, r6.url) == false) goto L25;
        if (Internal.equals(this.text, r6.text) == false) goto L25;
        if (Internal.equals(this.position, r6.position) == false) goto L25;
        if (Internal.equals(this.align, r6.align) == false) goto L25;
        if (Internal.equals(Integer.valueOf(this._align_value), Integer.valueOf(r6._align_value)) == false) goto L25;
        if (Internal.equals(this.seq_id, r6.seq_id) == false) goto L25;
        return true;
    }

    public final int getAlignValue() {
        return this._align_value;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L29;
        int r1 = unknownFields().hashCode() * 37;
        Integer r2 = this.id;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.url;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.text;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.position;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Align r15 = this.align;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (((r14 + r16) * 37) + this._align_value) * 37;
        Long r18 = this.seq_id;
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
        r0.id = this.id.intValue();
        r0.url = this.url;
        r0.text = this.text;
        r0.position = this.position;
        r0.align = this.align;
        Builder.access$002(r0, this._align_value);
        r0.seq_id = this.seq_id.longValue();
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
