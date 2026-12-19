package net.ihago.share.api.promoter;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* JADX INFO: loaded from: classes11.dex */
public final class EntryItem extends AndroidMessage<EntryItem, Builder> {
    public static final ProtoAdapter<EntryItem> ADAPTER = null;
    public static final Parcelable.Creator<EntryItem> CREATOR = null;
    public static final String DEFAULT_ID = "";
    public static final String DEFAULT_L_ICON = "";
    public static final String DEFAULT_L_TEXT = "";
    public static final String DEFAULT_L_URL = "";
    public static final Boolean DEFAULT_RED = null;
    public static final String DEFAULT_R_ICON = "";
    public static final String DEFAULT_R_TEXT = "";
    public static final String DEFAULT_R_URL = "";
    public static final String DEFAULT_TIPS_ICON = "";
    public static final String DEFAULT_TIPS_TEXT = "";
    private static final long serialVersionUID = 0;
    private boolean __isDefaultInstance;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String l_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String l_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String l_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String r_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String r_text;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String r_url;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 7)
    public final Boolean red;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final String tips_icon;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final String tips_text;

    public static final class Builder extends Message.Builder<EntryItem, Builder> {
        public String id;
        public String l_icon;
        public String l_text;
        public String l_url;
        public String r_icon;
        public String r_text;
        public String r_url;
        public boolean red;
        public String tips_icon;
        public String tips_text;

        public Builder() {
        }

        @Override // com.squareup.wire.Message.Builder
        public /* bridge */ /* synthetic */ Message build() {
            return build();
        }

        @Override // com.squareup.wire.Message.Builder
        public EntryItem build() {
            return new EntryItem(this.l_icon, this.l_text, this.l_url, this.r_icon, this.r_text, this.r_url, Boolean.valueOf(this.red), this.id, this.tips_text, this.tips_icon, super.buildUnknownFields());
        }

        public Builder id(String r1) {
            this.id = r1;
            return this;
        }

        public Builder l_icon(String r1) {
            this.l_icon = r1;
            return this;
        }

        public Builder l_text(String r1) {
            this.l_text = r1;
            return this;
        }

        public Builder l_url(String r1) {
            this.l_url = r1;
            return this;
        }

        public Builder r_icon(String r1) {
            this.r_icon = r1;
            return this;
        }

        public Builder r_text(String r1) {
            this.r_text = r1;
            return this;
        }

        public Builder r_url(String r1) {
            this.r_url = r1;
            return this;
        }

        public Builder red(Boolean r1) {
            this.red = r1.booleanValue();
            return this;
        }

        public Builder tips_icon(String r1) {
            this.tips_icon = r1;
            return this;
        }

        public Builder tips_text(String r1) {
            this.tips_text = r1;
            return this;
        }
    }

    static {
        ProtoAdapter<EntryItem> r0 = ProtoAdapter.newMessageAdapter(EntryItem.class);
        ADAPTER = r0;
        CREATOR = AndroidMessage.newCreator(r0);
        DEFAULT_RED = Boolean.FALSE;
    }

    public EntryItem(String r13, String r14, String r15, String r16, String r17, String r18, Boolean r19, String r20, String r21, String r22) {
        this(r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, ByteString.EMPTY);
    }

    public EntryItem(String r2, String r3, String r4, String r5, String r6, String r7, Boolean r8, String r9, String r10, String r11, ByteString r12) {
        super(ADAPTER, r12);
        this.l_icon = r2;
        this.l_text = r3;
        this.l_url = r4;
        this.r_icon = r5;
        this.r_text = r6;
        this.r_url = r7;
        this.red = r8;
        this.id = r9;
        this.tips_text = r10;
        this.tips_icon = r11;
    }

    public final boolean __isDefaultInstance() {
        return this.__isDefaultInstance;
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof EntryItem) == true) goto L8;
        return false;
    L8:
        EntryItem r6 = (EntryItem) r5;
        if (unknownFields().equals(r6.unknownFields()) == true) goto L11;
    L31:
        return false;
    L11:
        if (Internal.equals(this.l_icon, r6.l_icon) == false) goto L31;
        if (Internal.equals(this.l_text, r6.l_text) == false) goto L31;
        if (Internal.equals(this.l_url, r6.l_url) == false) goto L31;
        if (Internal.equals(this.r_icon, r6.r_icon) == false) goto L31;
        if (Internal.equals(this.r_text, r6.r_text) == false) goto L31;
        if (Internal.equals(this.r_url, r6.r_url) == false) goto L31;
        if (Internal.equals(this.red, r6.red) == false) goto L31;
        if (Internal.equals(this.id, r6.id) == false) goto L31;
        if (Internal.equals(this.tips_text, r6.tips_text) == false) goto L31;
        if (Internal.equals(this.tips_icon, r6.tips_icon) == false) goto L31;
        return true;
    }

    public int hashCode() {
        int r0 = this.hashCode;
        if (r0 != 0) goto L45;
        int r1 = unknownFields().hashCode() * 37;
        String r2 = this.l_icon;
        int r3 = 0;
        if (r2 == null) goto L7;
        int r4 = r2.hashCode();
    L8:
        int r5 = (r1 + r4) * 37;
        String r6 = this.l_text;
        if (r6 == null) goto L11;
        int r7 = r6.hashCode();
    L12:
        int r8 = (r5 + r7) * 37;
        String r9 = this.l_url;
        if (r9 == null) goto L15;
        int r10 = r9.hashCode();
    L16:
        int r11 = (r8 + r10) * 37;
        String r12 = this.r_icon;
        if (r12 == null) goto L19;
        int r13 = r12.hashCode();
    L20:
        int r14 = (r11 + r13) * 37;
        String r15 = this.r_text;
        if (r15 == null) goto L23;
        int r16 = r15.hashCode();
    L24:
        int r17 = (r14 + r16) * 37;
        String r18 = this.r_url;
        if (r18 == null) goto L27;
        int r19 = r18.hashCode();
    L28:
        int r20 = (r17 + r19) * 37;
        Boolean r21 = this.red;
        if (r21 == null) goto L31;
        int r22 = r21.hashCode();
    L32:
        int r23 = (r20 + r22) * 37;
        String r24 = this.id;
        if (r24 == null) goto L35;
        int r25 = r24.hashCode();
    L36:
        int r26 = (r23 + r25) * 37;
        String r27 = this.tips_text;
        if (r27 == null) goto L39;
        int r28 = r27.hashCode();
    L40:
        int r29 = (r26 + r28) * 37;
        String r30 = this.tips_icon;
        if (r30 == null) goto L43;
        r3 = r30.hashCode();
    L43:
        int r31 = r29 + r3;
        this.hashCode = r31;
        return r31;
    L39:
        r28 = 0;
        goto L40
    L35:
        r25 = 0;
        goto L36
    L31:
        r22 = 0;
        goto L32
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
    L45:
        return r0;
    }

    @Override // com.squareup.wire.Message
    public /* bridge */ /* synthetic */ Message.Builder newBuilder() {
        return newBuilder();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder r0 = new Builder();
        r0.l_icon = this.l_icon;
        r0.l_text = this.l_text;
        r0.l_url = this.l_url;
        r0.r_icon = this.r_icon;
        r0.r_text = this.r_text;
        r0.r_url = this.r_url;
        r0.red = this.red.booleanValue();
        r0.id = this.id;
        r0.tips_text = this.tips_text;
        r0.tips_icon = this.tips_icon;
        r0.addUnknownFields(unknownFields());
        return r0;
    }
}
