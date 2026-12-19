package net.ihago.show.api.pk;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class AnchorEntrance extends AndroidMessage<AnchorEntrance, Builder> {
    public static final ProtoAdapter<AnchorEntrance> ADAPTER = null;
    public static final Parcelable.Creator<AnchorEntrance> CREATOR = null;
    public static final Long DEFAULT_COMPLETE = null;
    public static final String DEFAULT_ENTRY_ICON = "";
    public static final String DEFAULT_ENTRY_JUMP = "";
    public static final String DEFAULT_GRAY_ICON = "";
    public static final String DEFAULT_LANG_TXT = "";
    public static final Long DEFAULT_TARGET = null;
    public static final Long DEFAULT_TYPE = null;
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long complete;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String entry_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String entry_jump;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String gray_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String lang_txt;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long target;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long type;

    public static final class Builder extends Message.Builder<AnchorEntrance, Builder> {
        public long complete;
        public String entry_icon;
        public String entry_jump;
        public String gray_icon;
        public String lang_txt;
        public long target;
        public long type;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public AnchorEntrance build() {
            return new AnchorEntrance(Long.valueOf(this.type), this.entry_icon, this.entry_jump, this.lang_txt, Long.valueOf(this.target), Long.valueOf(this.complete), this.gray_icon, super.buildUnknownFields());
        }

        public Builder complete(Long r3) {
            this.complete = r3.longValue();
            return this;
        }

        public Builder entry_icon(String r1) {
            this.entry_icon = r1;
            return this;
        }

        public Builder entry_jump(String r1) {
            this.entry_jump = r1;
            return this;
        }

        public Builder gray_icon(String r1) {
            this.gray_icon = r1;
            return this;
        }

        public Builder lang_txt(String r1) {
            this.lang_txt = r1;
            return this;
        }

        public Builder target(Long r3) {
            this.target = r3.longValue();
            return this;
        }

        public Builder type(Long r3) {
            this.type = r3.longValue();
            return this;
        }
    }

    static {
        ProtoAdapter<AnchorEntrance> r0 = ProtoAdapter.newMessageAdapter(AnchorEntrance.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_TYPE = 0L;
        DEFAULT_TARGET = 0L;
        DEFAULT_COMPLETE = 0L;
    }

    public AnchorEntrance(Long r10, String r11, String r12, String r13, Long r14, Long r15, String r16) {
        this(r10, r11, r12, r13, r14, r15, r16, ByteString.EMPTY);
    }

    public AnchorEntrance(Long r2, String r3, String r4, String r5, Long r6, Long r7, String r8, ByteString r9) {
        super(ADAPTER, r9);
        this.type = r2;
        this.entry_icon = r3;
        this.entry_jump = r4;
        this.lang_txt = r5;
        this.target = r6;
        this.complete = r7;
        this.gray_icon = r8;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof AnchorEntrance) == true) goto L8;
        return false;
    L8:
        AnchorEntrance r6 = (AnchorEntrance) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L25:
        return false;
    L11:
        if (Internal.equals(this.type, r6.type) == false) goto L25;
        if (Internal.equals(this.entry_icon, r6.entry_icon) == false) goto L25;
        if (Internal.equals(this.entry_jump, r6.entry_jump) == false) goto L25;
        if (Internal.equals(this.lang_txt, r6.lang_txt) == false) goto L25;
        if (Internal.equals(this.target, r6.target) == false) goto L25;
        if (Internal.equals(this.complete, r6.complete) == false) goto L25;
        if (Internal.equals(this.gray_icon, r6.gray_icon) == false) goto L25;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L33;
        int r1 = unknownFields().hashCode() * 37;
        Long r2 = this.type;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.entry_icon;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.entry_jump;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.lang_txt;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        Long r15 = this.target;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        Long r18 = this.complete;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        String r21 = this.gray_icon;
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
        r0.type = this.type.longValue();
        r0.entry_icon = this.entry_icon;
        r0.entry_jump = this.entry_jump;
        r0.lang_txt = this.lang_txt;
        r0.target = this.target.longValue();
        r0.complete = this.complete.longValue();
        r0.gray_icon = this.gray_icon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
